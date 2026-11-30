package ym;

import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.d3;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.lifecycle.d0;
import androidx.lifecycle.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lym/f;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "i2", "W1", "f2", "g2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "onStart", "onResume", "onPause", "onDestroy", "Lym/h;", "viewModel", "Lym/h;", "Lym/a;", "lifecycleObserver", "Lym/a;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "", "isInitialized", "Z", "onStartCalled", "Lum/a;", "liveChatAnalytics", "Lum/a;", "c2", "()Lum/a;", "setLiveChatAnalytics", "(Lum/a;)V", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSalesForceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceActivity.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,299:1\n1282#2,6:300\n161#3,8:306\n*S KotlinDebug\n*F\n+ 1 SalesForceActivity.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceActivity\n*L\n236#1:300,6\n263#1:306,8\n*E\n"})
public final class f extends com.disney.wdpro.support.activities.f {
    private ComposeView composeView;
    private boolean isInitialized;
    private a lifecycleObserver;
    private boolean onStartCalled;
    private h viewModel;
    public static final int $stable = 8;

    @JvmField
    public static final String TRACKING_PAGE_LOAD_TIME = "LiveChatLoadTime";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.aligator.d.values().length];
            try {
                iArr[com.disney.wdpro.aligator.d.FOUNDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.aligator.d.STACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void W1() {
        if (getType() == com.disney.wdpro.aligator.d.FOUNDATION) {
            View view = this.composeView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("composeView");
                view = null;
            }
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final View view2 = (View) parent;
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ym.b
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        f.Y1(view2, this);
                    }
                });
            }
            q0.y0(getBottomBar(), new c0() { // from class: ym.c
                public final k1 b(View view3, k1 k1Var) {
                    return f.Z1(view3, k1Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(View view, f fVar) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getRootView().getHeight();
        int i = height - rect.bottom;
        FrameLayout bottomBar = fVar.getBottomBar();
        if (i > ((double) height) * 0.15d) {
            bottomBar.animate().alpha(0.0f);
            bottomBar.setVisibility(8);
        } else {
            bottomBar.animate().alpha(1.0f);
            bottomBar.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 Z1(View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), k1Var.g(k1.r.g()).d);
        return k1Var;
    }

    private final void f2() {
        h hVar = this.viewModel;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            hVar = null;
        }
        hVar.H();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g2() {
        this.crashHelper.trackTimedActionStart(TRACKING_PAGE_LOAD_TIME, null);
    }

    private final void i2() {
        AbstractComposeView abstractComposeView = this.composeView;
        if (abstractComposeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            abstractComposeView = null;
        }
        abstractComposeView.setViewCompositionStrategy(d3.d.b);
        abstractComposeView.setContent(v.c(1807818671, true, new Function2() { // from class: ym.d
            public final Object invoke(Object obj, Object obj2) {
                return f.j2(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j2(final f fVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1807818671, i, -1, "com.disney.wdpro.async_messaging.salesforce.SalesForceActivity.setupComposeContent.<anonymous>.<anonymous> (SalesForceActivity.kt:235)");
            }
            h hVar = fVar.viewModel;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                hVar = null;
            }
            boolean zR = composer.R(fVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: ym.e
                    public final Object invoke() {
                        return f.l2(this.a);
                    }
                };
                composer.I(objO);
            }
            hVar.F((Function0) objO, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l2(f fVar) {
        fVar.f2();
        return Unit.INSTANCE;
    }

    public final um.a c2() {
        Intrinsics.throwUninitializedPropertyAccessException("liveChatAnalytics");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getLayoutResourceId() throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return tm.b.activity_sales_force_foundation;
        }
        if (i == 2) {
            return tm.b.activity_sales_force_stack;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        g2();
        getDelegate().O(1);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.async_messaging.di.LiveChatComponentProvider");
        ((vm.b) application).a();
        throw null;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        try {
            u lifecycle = getLifecycle();
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleObserver");
            lifecycle.d((d0) null);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        c2();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        c2();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        this.onStartCalled = true;
        W1();
        if (this.isInitialized) {
            i2();
        }
    }
}
