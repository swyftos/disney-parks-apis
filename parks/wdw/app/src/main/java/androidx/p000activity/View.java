package androidx.p000activity;

import b5.b;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.activity.a1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/activity/v0;", "onBackPressedDispatcherOwner", "", "b", "(Landroid/view/View;Landroidx/activity/v0;)V", "a", "(Landroid/view/View;)Landroidx/activity/v0;", "activity"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ViewTreeOnBackPressedDispatcherOwner")
public final class View {
    @JvmName(name = "get")
    @Nullable
    public static final v0 a(@NotNull android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(w0.view_tree_on_back_pressed_dispatcher_owner);
            v0 v0Var = tag instanceof v0 ? (v0) tag : null;
            if (v0Var != null) {
                return v0Var;
            }
            Object objA = b.a(view);
            view = objA instanceof android.view.View ? (android.view.View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@NotNull android.view.View view, @NotNull v0 v0Var) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(v0Var, "onBackPressedDispatcherOwner");
        view.setTag(w0.view_tree_on_back_pressed_dispatcher_owner, v0Var);
    }
}
