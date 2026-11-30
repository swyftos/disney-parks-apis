package td0;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b {
    private final sd0.b a;
    private final sd0.b b;
    private final sd0.c c;

    b(sd0.b bVar, sd0.b bVar2, sd0.c cVar) {
        this.a = bVar;
        this.b = bVar2;
        this.c = cVar;
    }

    sd0.c a() {
        return this.c;
    }

    sd0.b b() {
        return this.a;
    }

    sd0.b c() {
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
        sd0.c cVar = this.c;
        sb.append(cVar == null ? SafeJsonPrimitive.NULL_STRING : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
