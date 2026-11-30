package bf0;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes36.dex */
final class b {
    private final af0.b a;
    private final af0.b b;
    private final af0.c c;

    b(af0.b bVar, af0.b bVar2, af0.c cVar) {
        this.a = bVar;
        this.b = bVar2;
        this.c = cVar;
    }

    af0.c a() {
        return this.c;
    }

    af0.b b() {
        return this.a;
    }

    af0.b c() {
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
        af0.c cVar = this.c;
        sb.append(cVar == null ? CommonNewRelicUtils.NULL_STRING : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
