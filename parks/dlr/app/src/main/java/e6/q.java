package e6;

import h6.q0;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public class q {
    private static final String c = q0.F0(0);
    private static final String d = q0.F0(1);
    public final String a;
    public final String b;

    public q(String str, String str2) {
        this.a = q0.X0(str);
        this.b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (Objects.equals(this.a, qVar.a) && Objects.equals(this.b, qVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
