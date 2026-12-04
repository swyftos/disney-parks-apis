package p041nb;

import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p025ib.a;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1346t;
import p038mb.i;
import p079za.B;
import p079za.E;
import p079za.x;
import p079za.z;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0007¨\u0006\n"}, d2 = {"", "Ljb/f;", "a", "Ljava/util/Set;", "unsignedNumberDescriptors", "", "b", "(Ljb/f;)Z", "isUnsignedNumber", "isUnquotedLiteral", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class F {
    private static final Set<f> a = U.g(a.G(z.INSTANCE).getDescriptor(), a.H(B.INSTANCE).getDescriptor(), a.F(x.INSTANCE).getDescriptor(), a.I(E.INSTANCE).getDescriptor());

    public static final boolean a(f fVar) {
        C1346t.f(fVar, "<this>");
        return fVar.getIsInline() && C1346t.a(fVar, i.h());
    }

    public static final boolean b(f fVar) {
        C1346t.f(fVar, "<this>");
        return fVar.getIsInline() && a.contains(fVar);
    }
}
