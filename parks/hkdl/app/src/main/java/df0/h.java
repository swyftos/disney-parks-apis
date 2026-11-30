package df0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class h implements v {
    private final w a;
    private final n b;

    public h(w wVar) {
        this(wVar, null);
    }

    public w a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((h) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public String toString() {
        return "FaultEvent(" + this.a + ")";
    }

    public h(w wVar, n nVar) {
        this.a = wVar;
        this.b = nVar;
    }
}
