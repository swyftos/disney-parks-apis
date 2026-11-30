package ne0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class b {
    private final me0.b a;
    private final me0.b b;
    private final me0.c c;

    b(me0.b bVar, me0.b bVar2, me0.c cVar) {
        this.a = bVar;
        this.b = bVar2;
        this.c = cVar;
    }

    me0.c a() {
        return this.c;
    }

    me0.b b() {
        return this.a;
    }

    me0.b c() {
        return this.b;
    }

    boolean d() {
        return this.b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && Objects.equals(this.c, bVar.c);
    }

    public int hashCode() {
        return Objects.hashCode(this.c) ^ (Objects.hashCode(this.a) ^ Objects.hashCode(this.b));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        sb.append(this.a);
        sb.append(" , ");
        sb.append(this.b);
        sb.append(" : ");
        me0.c cVar = this.c;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
