package rb;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "Lrb/x;", "a", "(Landroid/view/View;)Lrb/x;", "requestManager", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewTargetRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewTargetRequestManager.kt\ncoil3/request/ViewTargetRequestManagerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class y {
    public static final x a(View view) {
        x xVar;
        Object tag = view.getTag(db.a.a);
        x xVar2 = tag instanceof x ? (x) tag : null;
        if (xVar2 != null) {
            return xVar2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(db.a.a);
                xVar = tag2 instanceof x ? (x) tag2 : null;
                if (xVar == null) {
                    xVar = new x(view);
                    view.addOnAttachStateChangeListener(xVar);
                    view.setTag(db.a.a, xVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }
}
