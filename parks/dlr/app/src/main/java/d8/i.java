package d8;

import j7.r0;

/* JADX INFO: loaded from: classes13.dex */
public final class i implements r0 {
    public static final i b = new i(true);
    public static final i c = new i(false);
    public final boolean a;

    private i(boolean z) {
        this.a = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("IncorrectFragmentation{expected=");
        sb.append(!this.a);
        sb.append("}");
        return sb.toString();
    }
}
