package kp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e {
    public int a;
    public Object b;

    public e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        switch (this.a) {
            case -1:
                sb.append("END OF FILE");
                break;
            case 0:
                sb.append("VALUE(");
                sb.append(this.b);
                sb.append(")");
                break;
            case 1:
                sb.append("LEFT BRACE({)");
                break;
            case 2:
                sb.append("RIGHT BRACE(})");
                break;
            case 3:
                sb.append("LEFT SQUARE([)");
                break;
            case 4:
                sb.append("RIGHT SQUARE(])");
                break;
            case 5:
                sb.append("COMMA(,)");
                break;
            case 6:
                sb.append("COLON(:)");
                break;
        }
        return sb.toString();
    }
}
