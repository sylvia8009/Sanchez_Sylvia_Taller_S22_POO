import json, re, sys
raw = sys.stdin.read().strip()
if not raw:
    print(json.dumps({"decision": "allow"})); sys.exit(0)
payload = json.loads(raw)
args = payload.get("toolCall", payload).get("args", {})
if not str(args.get("path", "")).endswith(".java"):
    print(json.dumps({"decision": "allow"})); sys.exit(0)
texto = str(args.get("replacement", "")) + "\n" + str(args.get("content", ""))
if re.search(r"catch\s*\([^)]*\)\s*\{\s*\}", texto):
    print(json.dumps({"decision": "deny", "reason": "Bloque catch vacio prohibido"})); sys.exit(0)
if re.search(r"throw\s+new\s+Exception\s*\(", texto):
    print(json.dumps({"decision": "deny", "reason": "Prohibido throw new Exception generico"})); sys.exit(0)
if re.search(r"catch\s*\(\s*(Throwable|Error)\b", texto):
    print(json.dumps({"decision": "deny", "reason": "Prohibido capturar Throwable o Error"})); sys.exit(0)
print(json.dumps({"decision": "allow"}))
