package org.jose4j.json.internal.json_simple.parser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ParseException extends Exception {
    private static final long serialVersionUID = -7880698968187728547L;
    private int errorType;
    private int position;
    private Object unexpectedObject;

    public ParseException(int i, int i2, Object obj) {
        this.position = i;
        this.errorType = i2;
        this.unexpectedObject = obj;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        int i = this.errorType;
        if (i == 0) {
            sb.append("Unexpected character (");
            sb.append(this.unexpectedObject);
            sb.append(") at position ");
            sb.append(this.position);
            sb.append(".");
        } else if (i == 1) {
            sb.append("Unexpected token ");
            sb.append(this.unexpectedObject);
            sb.append(" at position ");
            sb.append(this.position);
            sb.append(".");
        } else if (i == 2) {
            sb.append("Unexpected exception at position ");
            sb.append(this.position);
            sb.append(": ");
            sb.append(this.unexpectedObject);
        } else {
            sb.append("Unknown error at position ");
            sb.append(this.position);
            sb.append(".");
        }
        return sb.toString();
    }
}
