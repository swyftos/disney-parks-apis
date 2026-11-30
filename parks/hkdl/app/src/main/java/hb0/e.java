package hb0;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class e extends i {
    private final Integer b;
    private final Map c;

    /* synthetic */ e(Integer num, Map map, d dVar) {
        this.b = num;
        this.c = map;
    }

    @Override // hb0.i
    public final Integer a() {
        return this.b;
    }

    @Override // hb0.i
    public final Map b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            Integer num = this.b;
            if (num != null ? num.equals(iVar.a()) : iVar.a() == null) {
                if (this.c.equals(iVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.b;
        return this.c.hashCode() ^ (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.c) + "}";
    }
}
