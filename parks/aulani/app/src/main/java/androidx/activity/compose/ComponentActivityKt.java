package androidx.activity.compose;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\b\t¢\u0006\u0002\u0010\n\u001a\f\u0010\u000b\u001a\u00020\u0003*\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"DefaultActivityContentLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "setContent", "", "Landroidx/activity/ComponentActivity;", "parent", "Landroidx/compose/runtime/CompositionContext;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "setOwners", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ComponentActivityKt {
    private static final ViewGroup.LayoutParams DefaultActivityContentLayoutParams = null;

    public static /* synthetic */ void setContent$default(ComponentActivity r0, CompositionContext r1, Function2 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = null;
    L5:
        setContent(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void setContent(ComponentActivity r7, CompositionContext r8, Function2<? super Composer, ? super Integer, Unit> r9) {
        ComposeView r0 = ((ViewGroup) r7.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        if ((r0 instanceof ComposeView) == false) goto L5;
        ComposeView r1 = r0;
    L6:
        if (r1 == null) goto L9;
        r1.setParentCompositionContext(r8);
        r1.setContent(r9);
        return;
    L9:
        View r2 = new ComposeView((Context) r7, null, 0, 6, null);
        r2.setParentCompositionContext(r8);
        r2.setContent(r9);
        setOwners(r7);
        r7.setContentView(r2, DefaultActivityContentLayoutParams);
        return;
    L5:
        r1 = null;
        goto L6
    }

    static {
        DefaultActivityContentLayoutParams = new ViewGroup.LayoutParams(-2, -2);
    }

    private static final void setOwners(ComponentActivity r2) {
        View r0 = r2.getWindow().getDecorView();
        if (ViewTreeLifecycleOwner.get(r0) != null) goto L6;
        ViewTreeLifecycleOwner.set(r0, r2);
    L6:
        if (ViewTreeViewModelStoreOwner.get(r0) != null) goto L9;
        ViewTreeViewModelStoreOwner.set(r0, r2);
    L9:
        if (ViewTreeSavedStateRegistryOwner.get(r0) != null) goto L12;
        ViewTreeSavedStateRegistryOwner.set(r0, r2);
        return;
    }
}
