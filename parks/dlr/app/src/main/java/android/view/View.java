package android.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: android.view.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)I", "curtains_release"}, k = 2, mv = {1, 4, 1})
public final class View {
    public static final int a(@NotNull android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return JavaViewSpy.windowAttachCount(view);
    }
}
