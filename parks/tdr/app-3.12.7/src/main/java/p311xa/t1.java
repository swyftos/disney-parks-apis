package p311xa;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;

/* JADX INFO: compiled from: ViewGroupExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroid/view/ViewGroup;", "Lza/G;", "b", "(Landroid/view/ViewGroup;)V", "", "a", "(Landroid/view/ViewGroup;)Z", "hasVisibleChild", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t1 {
    public static final boolean a(ViewGroup viewGroup) {
        C4448t.f(viewGroup, "<this>");
        Iterator<View> it = W.a(viewGroup).iterator();
        while (it.hasNext()) {
            if (it.next().getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public static final void b(ViewGroup viewGroup) {
        C4448t.f(viewGroup, "<this>");
        viewGroup.setVisibility(a(viewGroup) ? 0 : 8);
    }
}
