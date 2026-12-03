package p028jb;

import Qa.d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p035lb.Q0;
import p044ob.c;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"$\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lob/c;", "Ljb/f;", "descriptor", "b", "(Lob/c;Ljb/f;)Ljb/f;", "LQa/d;", "context", "c", "(Ljb/f;LQa/d;)Ljb/f;", "a", "(Ljb/f;)LQa/d;", "getCapturedKClass$annotations", "(Ljb/f;)V", "capturedKClass", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {
    public static final d<?> a(f fVar) {
        C1346t.f(fVar, "<this>");
        if (fVar instanceof ContextDescriptor) {
            return ((ContextDescriptor) fVar).kClass;
        }
        if (fVar instanceof Q0) {
            return a(((Q0) fVar).getOriginal());
        }
        return null;
    }

    public static final f b(c cVar, f descriptor) {
        p022hb.b bVarB;
        C1346t.f(cVar, "<this>");
        C1346t.f(descriptor, "descriptor");
        d<?> dVarA = a(descriptor);
        if (dVarA == null || (bVarB = c.b(cVar, dVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarB.getDescriptor();
    }

    public static final f c(f fVar, d<?> context) {
        C1346t.f(fVar, "<this>");
        C1346t.f(context, "context");
        return new ContextDescriptor(fVar, context);
    }
}
