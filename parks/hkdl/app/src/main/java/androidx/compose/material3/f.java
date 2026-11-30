package androidx.compose.material3;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.material3.f;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.p1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.window.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p005g1.ai;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import u3.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lg1/ai;", "k", "(Landroidx/compose/runtime/Composer;I)Lg1/ai;", "Lkotlin/Function0;", "", "block", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material3/b;", "anchorType", "", "alwaysFocusable", "Landroidx/compose/ui/window/r;", "l", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/window/r;", "Landroid/view/View;", "view", "Lu3/d;", "density", "onKeyboardVisibilityChange", "f", "(Landroid/view/View;Lu3/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lu3/p;", "j", "(Landroid/view/View;)Lu3/p;", "a11yServicesEnabled", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,132:1\n75#2:133\n75#2:134\n75#2:141\n75#2:142\n1282#3,6:135\n1282#3,6:143\n85#4:149\n66#5,5:150\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n*L\n42#1:133\n43#1:134\n49#1:141\n50#1:142\n44#1:135,6\n89#1:143,6\n59#1:149\n123#1:150,5\n*E\n"})
public final class f {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0005R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/material3/f$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "b", "()V", "c", "Landroid/view/View;", "p0", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "onGlobalLayout", "a", "", "Z", "isListeningToGlobalLayout", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isListeningToGlobalLayout;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4441c;

        a(View view, Function0<Unit> function0) {
            this.f4440b = view;
            this.f4441c = function0;
            view.addOnAttachStateChangeListener(this);
            b();
        }

        private final void b() {
            if (this.isListeningToGlobalLayout || !this.f4440b.isAttachedToWindow()) {
                return;
            }
            this.f4440b.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = true;
        }

        private final void c() {
            if (this.isListeningToGlobalLayout) {
                this.f4440b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.isListeningToGlobalLayout = false;
            }
        }

        public final void a() {
            c();
            this.f4440b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f4441c.invoke();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View p6) {
            b();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View p6) {
            c();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/material3/f$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n*L\n1#1,69:1\n123#2:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f4442a;

        public b(a aVar) {
            this.f4442a = aVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f4442a.a();
        }
    }

    public static final void d(final Function0<Unit> function0, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1646555525);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1646555525, i7, -1, "androidx.compose.material3.OnPlatformWindowBoundsChange (ExposedDropdownMenu.android.kt:47)");
            }
            f((View) composerD.p(AndroidCompositionLocals_androidKt.k()), (u3.d) composerD.p(g1.f()), function0, composerD, (i7 << 6) & 896);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.v6
                public final Object invoke(Object obj, Object obj2) {
                    return f.e(function0, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function0 function0, int i6, Composer composer, int i7) {
        d(function0, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void f(final View view, final u3.d dVar, final Function0<Unit> function0, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1319522472);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(view) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(dVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function0) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1319522472, i7, -1, "androidx.compose.material3.SoftKeyboardListener (ExposedDropdownMenu.android.kt:85)");
            }
            boolean zR = composerD.R(view) | ((i7 & 896) == 256);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.w6
                    public final Object invoke(Object obj) {
                        return f.g(view, function0, (n0) obj);
                    }
                };
                composerD.I(objO);
            }
            p008k1.Function0.b(view, dVar, (Function1) objO, composerD, i7 & 126);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.x6
                public final Object invoke(Object obj, Object obj2) {
                    return f.h(view, dVar, function0, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 g(View view, Function0 function0, n0 n0Var) {
        return new b(new a(view, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(View view, u3.d dVar, Function0 function0, int i6, Composer composer, int i7) {
        f(view, dVar, function0, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p j(View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return p1.d(rect);
    }

    public static final ai k(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(703324275, i6, -1, "androidx.compose.material3.platformWindowBoundsCalculator (ExposedDropdownMenu.android.kt:40)");
        }
        Object obj = (Configuration) composer.p(AndroidCompositionLocals_androidKt.f());
        View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
        boolean zChanged = composer.changed(obj) | composer.changed(view);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new ai(view);
            composer.I(objO);
        }
        ai aiVar = (ai) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return aiVar;
    }

    public static final r l(String str, boolean z6, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(895018515, i6, -1, "androidx.compose.material3.popupPropertiesForAnchorType (ExposedDropdownMenu.android.kt:57)");
        }
        n3<Boolean> n3VarN = h1.h.n(false, false, false, composer, 0, 7);
        int i7 = !m(n3VarN) ? 393248 : 393216;
        androidx.compose.material3.b.Companion companion = androidx.compose.material3.b.INSTANCE;
        if ((androidx.compose.material3.b.g(str, companion.a()) || (androidx.compose.material3.b.g(str, companion.c()) && !m(n3VarN))) && !z6) {
            i7 |= 8;
        }
        r rVar = new r(i7, false, false, false, false, false, 62, (DefaultConstructorMarker) null);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return rVar;
    }

    private static final boolean m(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }
}
