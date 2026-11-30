package kp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends Exception {
    private static final long serialVersionUID = -7880698968187728547L;
    private int a;
    private Object b;
    private int c;

    public c(int i, int i2, Object obj) {
        this.c = i;
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        int i = this.a;
        if (i == 0) {
            sb.append("Unexpected character (");
            sb.append(this.b);
            sb.append(") at position ");
            sb.append(this.c);
            sb.append(".");
        } else if (i == 1) {
            sb.append("Unexpected token ");
            sb.append(this.b);
            sb.append(" at position ");
            sb.append(this.c);
            sb.append(".");
        } else if (i != 2) {
            sb.append("Unknown error at position ");
            sb.append(this.c);
            sb.append(".");
        } else {
            sb.append("Unexpected exception at position ");
            sb.append(this.c);
            sb.append(": ");
            sb.append(this.b);
        }
        return sb.toString();
    }
}
