function encode(value) {
    return encodeURIComponent(value);
}

function buildQuery(data) {
    const fields = ["id", "name", "department", "email"];
    const params = [];

    for (let i = 0; i < fields.length; i += 1) {
        const key = fields[i];
        if (data[key] !== undefined && data[key] !== null && data[key] !== "") {
            params.push(encode(key) + "=" + encode(String(data[key])));
        }
    }

    return params.join("&");
}

function parseBody(body) {
    if (!body || body.trim() === "") {
        return {};
    }

    try {
        return JSON.parse(body);
    } catch (error) {
        let normalized = body.trim();
        if (normalized.startsWith("\"") && normalized.endsWith("\"")) {
            normalized = normalized.slice(1, -1);
        }
        normalized = normalized
            .replace(/\\"/g, "\"")
            .replace(/\\\\/g, "\\")
            .replace(/\\:/g, ":")
            .replace(/\\,/g, ",")
            .replace(/\:/g, ":")
            .replace(/\,/g, ",");
        try {
            return JSON.parse(normalized);
        } catch (innerError) {
            const trimmed = normalized.trim();
            if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
                const obj = {};
                const inner = trimmed.slice(1, -1);
                const pairs = inner.split(",");
                for (let i = 0; i < pairs.length; i += 1) {
                    const pair = pairs[i].trim();
                    if (!pair) {
                        continue;
                    }
                    const parts = pair.split(":");
                    const rawKey = (parts.shift() || "").trim();
                    const rawValue = parts.join(":").trim();
                    const key = rawKey.replace(/^['\"]|['\"]$/g, "");
                    if (!key) {
                        continue;
                    }
                    const value = rawValue.replace(/^['\"]|['\"]$/g, "");
                    obj[key] = value;
                }
                return obj;
            }
            throw innerError;
        }
    }
}

function handle(r) {
    if (r.method !== "POST") {
        r.return(405, "Only POST is supported\n");
        return;
    }

    const body = r.requestText || r.requestBody || "";
    let data;
    try {
        data = parseBody(body);
    } catch (error) {
        r.return(400, "Invalid JSON body\n");
        return;
    }

    const query = buildQuery(data);
    const options = { method: "GET" };
    if (query) {
        options.args = query;
    }

    r.subrequest("/_endpoint1_get", options, function (reply) {
        r.status = reply.status;
        const contentType = reply.headersOut["Content-Type"] || "application/json";
        r.headersOut["Content-Type"] = contentType;
        const payload = reply.responseText || reply.responseBody || "";
        r.return(reply.status, payload);
    });
}

export default { handle };
