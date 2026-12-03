package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.b;
import p028jb.d;
import p028jb.e;
import p028jb.f;
import p028jb.m;
import p028jb.n;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p044ob.c;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmb/b;", "Ljb/f;", "desc", "Lnb/L;", "b", "(Lmb/b;Ljb/f;)Lnb/L;", "Lob/c;", "module", "a", "(Ljb/f;Lob/c;)Ljb/f;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class M {
    public static final f a(f fVar, c module) {
        f fVarA;
        C1346t.f(fVar, "<this>");
        C1346t.f(module, "module");
        if (!C1346t.a(fVar.getKind(), m.a.a)) {
            return fVar.getIsInline() ? a(fVar.g(0), module) : fVar;
        }
        f fVarB = b.b(module, fVar);
        return (fVarB == null || (fVarA = a(fVarB, module)) == null) ? fVar : fVarA;
    }

    public static final L b(AbstractC1415b abstractC1415b, f desc) {
        C1346t.f(abstractC1415b, "<this>");
        C1346t.f(desc, "desc");
        m kind = desc.getKind();
        if (kind instanceof d) {
            return L.POLY_OBJ;
        }
        if (C1346t.a(kind, n.b.a)) {
            return L.LIST;
        }
        if (!C1346t.a(kind, n.c.a)) {
            return L.OBJ;
        }
        f fVarA = a(desc.g(0), abstractC1415b.getSerializersModule());
        m kind2 = fVarA.getKind();
        if ((kind2 instanceof e) || C1346t.a(kind2, m.b.a)) {
            return L.MAP;
        }
        if (abstractC1415b.getConfiguration().getAllowStructuredMapKeys()) {
            return L.LIST;
        }
        throw r.c(fVarA);
    }
}
