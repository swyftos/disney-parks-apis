package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Llb/o0;", "Llb/Z0;", "", "<init>", "()V", "Ljb/f;", "", "index", "h0", "(Ljb/f;I)Ljava/lang/String;", "nestedName", "i0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "g0", "parentName", "childName", "f0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "j0", "()Ljava/lang/String;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1392o0 extends Z0<String> {
    protected abstract String f0(String parentName, String childName);

    protected String g0(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return descriptor.e(index);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final String a0(f fVar, int i) {
        C1346t.f(fVar, "<this>");
        return i0(g0(fVar, i));
    }

    protected final String i0(String nestedName) {
        C1346t.f(nestedName, "nestedName");
        String strZ = Z();
        if (strZ == null) {
            strZ = "";
        }
        return f0(strZ, nestedName);
    }

    protected final String j0() {
        return b0().isEmpty() ? "$" : C1321q.v0(b0(), ".", "$.", null, 0, null, null, 60, null);
    }
}
