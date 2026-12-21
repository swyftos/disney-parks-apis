package androidx.view;

import android.view.View;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: androidx.activity.H, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/activity/E;", "onBackPressedDispatcherOwner", "Lza/G;", "a", "(Landroid/view/View;Landroidx/activity/E;)V", "activity_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C2240H {
    public static final void a(View view, E onBackPressedDispatcherOwner) {
        C4448t.f(view, "<this>");
        C4448t.f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
