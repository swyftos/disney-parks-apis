package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: renamed from: androidx.activity.H, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/activity/E;", "onBackPressedDispatcherOwner", "Lza/G;", "a", "(Landroid/view/View;Landroidx/activity/E;)V", "activity_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C0767H {
    public static final void a(View view, E e5) {
        t.f(view, "<this>");
        t.f(e5, "onBackPressedDispatcherOwner");
        view.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, e5);
    }
}
