package df0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class b implements v {
    private final String a;

    public b(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((b) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public String toString() {
        return "CommentEvent(" + this.a + ")";
    }
}
