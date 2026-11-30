package x5;

import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f23177c = t0.F0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f23178d = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23180b;

    public q(String str, String str2) {
        this.f23179a = t0.X0(str);
        this.f23180b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (Objects.equals(this.f23179a, qVar.f23179a) && Objects.equals(this.f23180b, qVar.f23180b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f23180b.hashCode() * 31;
        String str = this.f23179a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
