package hf0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class n {
    public final a a;

    public enum a {
        COMPLETED,
        ERROR
    }

    public n(a aVar) {
        this.a = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a == ((n) obj).a;
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }
}
