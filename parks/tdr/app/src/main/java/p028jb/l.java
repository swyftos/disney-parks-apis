package p028jb;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;
import p035lb.O0;
import p079za.G;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000f2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "serialName", "", "Ljb/f;", "typeParameters", "Lkotlin/Function1;", "Ljb/a;", "Lza/G;", "builderAction", "c", "(Ljava/lang/String;[Ljb/f;LKa/l;)Ljb/f;", "Ljb/e;", "kind", "b", "(Ljava/lang/String;Ljb/e;)Ljb/f;", "Ljb/m;", "builder", "d", "(Ljava/lang/String;Ljb/m;[Ljb/f;LKa/l;)Ljb/f;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l {
    public static final f b(String serialName, e kind) {
        C1346t.f(serialName, "serialName");
        C1346t.f(kind, "kind");
        if (s.i0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return O0.a(serialName, kind);
    }

    public static final f c(String serialName, f[] typeParameters, Ka.l<? super a, G> builderAction) {
        C1346t.f(serialName, "serialName");
        C1346t.f(typeParameters, "typeParameters");
        C1346t.f(builderAction, "builderAction");
        if (s.i0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a(serialName);
        builderAction.invoke(aVar);
        return new i(serialName, n.a.a, aVar.f().size(), C1314j.l0(typeParameters), aVar);
    }

    public static final f d(String serialName, m kind, f[] typeParameters, Ka.l<? super a, G> builder) {
        C1346t.f(serialName, "serialName");
        C1346t.f(kind, "kind");
        C1346t.f(typeParameters, "typeParameters");
        C1346t.f(builder, "builder");
        if (s.i0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (C1346t.a(kind, n.a.a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a aVar = new a(serialName);
        builder.invoke(aVar);
        return new i(serialName, kind, aVar.f().size(), C1314j.l0(typeParameters), aVar);
    }

    public static /* synthetic */ f e(String str, m mVar, f[] fVarArr, Ka.l lVar, int i, Object obj) {
        if ((i & 8) != 0) {
            lVar = new Ka.l() { // from class: jb.k
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return l.f((a) obj2);
                }
            };
        }
        return d(str, mVar, fVarArr, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(a aVar) {
        C1346t.f(aVar, "<this>");
        return G.a;
    }
}
