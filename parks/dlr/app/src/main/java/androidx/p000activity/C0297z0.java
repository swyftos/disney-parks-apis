package androidx.p000activity;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.activity.z0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Landroidx/activity/k0;", "fullyDrawnReporterOwner", "", "a", "(Landroid/view/View;Landroidx/activity/k0;)V", "activity"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ViewTreeFullyDrawnReporterOwner")
public final class C0297z0 {
    @JvmName(name = "set")
    public static final void a(@NotNull View view, @NotNull k0 k0Var) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(k0Var, "fullyDrawnReporterOwner");
        view.setTag(w0.f821a, k0Var);
    }
}
