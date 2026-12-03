package androidx.p005lifecycle;

import android.view.View;
import androidx.p005lifecycle.viewmodel.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: renamed from: androidx.lifecycle.P, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeViewModelStoreOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/N;", "viewModelStoreOwner", "Lza/G;", "a", "(Landroid/view/View;Landroidx/lifecycle/N;)V", "lifecycle-viewmodel_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C0854P {
    public static final void a(View view, N n5) {
        t.f(view, "<this>");
        view.setTag(R$id.view_tree_view_model_store_owner, n5);
    }
}
