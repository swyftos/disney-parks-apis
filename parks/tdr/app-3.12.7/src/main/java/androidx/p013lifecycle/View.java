package androidx.p013lifecycle;

import androidx.p013lifecycle.runtime.R$id;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: androidx.lifecycle.O, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ViewTreeLifecycleOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/m;", "lifecycleOwner", "Lza/G;", "a", "(Landroid/view/View;Landroidx/lifecycle/m;)V", "lifecycle-runtime_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class View {
    public static final void a(android.view.View view, InterfaceC2340m interfaceC2340m) {
        C4448t.f(view, "<this>");
        view.setTag(R$id.view_tree_lifecycle_owner, interfaceC2340m);
    }
}
