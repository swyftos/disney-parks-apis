package p003d;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.p000activity.s;
import androidx.p001lifecycle.C0328z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p008k1.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/activity/s;", "Lk1/t;", "parent", "Lkotlin/Function0;", "", "content", "a", "(Landroidx/activity/s;Lk1/t;Lkotlin/jvm/functions/Function2;)V", "c", "(Landroidx/activity/s;)V", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultActivityContentLayoutParams", "activity-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f11623a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(s sVar, t tVar, Function2<? super Composer, ? super Integer, Unit> function2) {
        View childAt = ((ViewGroup) sVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(tVar);
            composeView.setContent(function2);
            return;
        }
        ComposeView composeView2 = new ComposeView(sVar, null, 0, 6, null);
        composeView2.setParentCompositionContext(tVar);
        composeView2.setContent(function2);
        c(sVar);
        sVar.setContentView(composeView2, f11623a);
    }

    public static /* synthetic */ void b(s sVar, t tVar, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            tVar = null;
        }
        a(sVar, tVar, function2);
    }

    private static final void c(s sVar) {
        View decorView = sVar.getWindow().getDecorView();
        if (androidx.p001lifecycle.View.a(decorView) == null) {
            androidx.p001lifecycle.View.b(decorView, sVar);
        }
        if (C0328z1.a(decorView) == null) {
            C0328z1.b(decorView, sVar);
        }
        if (g9.n.a(decorView) == null) {
            g9.n.b(decorView, sVar);
        }
    }
}
