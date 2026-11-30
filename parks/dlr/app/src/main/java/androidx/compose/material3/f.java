package androidx.compose.material3;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.material3.f;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.ij;
import p008n1.b3;
import p008n1.m;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Li1/ij;", "k", "(Ln1/m;I)Li1/ij;", "Lkotlin/Function0;", "", "block", "d", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Landroidx/compose/material3/b;", "anchorType", "", "alwaysFocusable", "Landroidx/compose/ui/window/r;", "l", "(Ljava/lang/String;ZLn1/m;I)Landroidx/compose/ui/window/r;", "Landroid/view/View;", "view", "Lx3/d;", "density", "onKeyboardVisibilityChange", "f", "(Landroid/view/View;Lx3/d;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lx3/p;", "j", "(Landroid/view/View;)Lx3/p;", "a11yServicesEnabled", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,132:1\n75#2:133\n75#2:134\n75#2:141\n75#2:142\n1282#3,6:135\n1282#3,6:143\n85#4:149\n66#5,5:150\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n*L\n42#1:133\n43#1:134\n49#1:141\n50#1:142\n44#1:135,6\n89#1:143,6\n59#1:149\n123#1:150,5\n*E\n"})
public final class f {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0005R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/material3/f$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "b", "()V", "c", "Landroid/view/View;", "p0", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "onGlobalLayout", "a", "", "Z", "isListeningToGlobalLayout", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isListeningToGlobalLayout;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4694c;

        a(View view, Function0<Unit> function0) {
            this.f4693b = view;
            this.f4694c = function0;
            view.addOnAttachStateChangeListener(this);
            b();
        }

        private final void b() {
            if (this.isListeningToGlobalLayout || !this.f4693b.isAttachedToWindow()) {
                return;
            }
            this.f4693b.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = true;
        }

        private final void c() {
            if (this.isListeningToGlobalLayout) {
                this.f4693b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.isListeningToGlobalLayout = false;
            }
        }

        public final void a() {
            c();
            this.f4693b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f4694c.invoke();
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/material3/f$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ExposedDropdownMenu.android.kt\nandroidx/compose/material3/ExposedDropdownMenu_androidKt\n*L\n1#1,69:1\n123#2:70\n*E\n"})
    public static final class b implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f4695a;

        public b(a aVar) {
            this.f4695a = aVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f4695a.a();
        }
    }

    public static final void d(@NotNull final Function0<Unit> function0, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1646555525);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(-1646555525, i7, -1, "androidx.compose.material3.OnPlatformWindowBoundsChange (ExposedDropdownMenu.android.kt:47)");
            }
            f((View) mVarA.l(AndroidCompositionLocals_androidKt.k()), (x3.d) mVarA.l(g1.f()), function0, mVarA, (i7 << 6) & 896);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.z6
                public final Object invoke(Object obj, Object obj2) {
                    return f.e(function0, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function0 function0, int i6, p008n1.m mVar, int i7) {
        d(function0, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void f(final View view, final x3.d dVar, final Function0<Unit> function0, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1319522472);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(view) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(dVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(-1319522472, i7, -1, "androidx.compose.material3.SoftKeyboardListener (ExposedDropdownMenu.android.kt:85)");
            }
            boolean zP = mVarA.P(view) | ((i7 & 896) == 256);
            Object objN = mVarA.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.a7
                    public final Object invoke(Object obj) {
                        return f.g(view, function0, (w0) obj);
                    }
                };
                mVarA.G(objN);
            }
            p008n1.Function0.b(view, dVar, (Function1) objN, mVarA, i7 & 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.b7
                public final Object invoke(Object obj, Object obj2) {
                    return f.h(view, dVar, function0, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 g(View view, Function0 function0, w0 w0Var) {
        return new b(new a(view, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(View view, x3.d dVar, Function0 function0, int i6, p008n1.m mVar, int i7) {
        f(view, dVar, function0, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.p j(View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return p1.d(rect);
    }

    @NotNull
    public static final ij k(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(703324275, i6, -1, "androidx.compose.material3.platformWindowBoundsCalculator (ExposedDropdownMenu.android.kt:40)");
        }
        Object obj = (Configuration) mVar.l(AndroidCompositionLocals_androidKt.f());
        View view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
        boolean zChanged = mVar.changed(obj) | mVar.changed(view);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = new ij(view);
            mVar.G(objN);
        }
        ij ijVar = (ij) objN;
        if (w.P()) {
            w.X();
        }
        return ijVar;
    }

    @NotNull
    public static final r l(@NotNull String str, boolean z5, @Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(895018515, i6, -1, "androidx.compose.material3.popupPropertiesForAnchorType (ExposedDropdownMenu.android.kt:57)");
        }
        v4<Boolean> v4VarN = j1.h.n(false, false, false, mVar, 0, 7);
        int i7 = !m(v4VarN) ? 393248 : 393216;
        androidx.compose.material3.b.Companion companion = androidx.compose.material3.b.INSTANCE;
        if ((androidx.compose.material3.b.g(str, companion.a()) || (androidx.compose.material3.b.g(str, companion.c()) && !m(v4VarN))) && !z5) {
            i7 |= 8;
        }
        r rVar = new r(i7, false, false, false, false, false, 62, (DefaultConstructorMarker) null);
        if (w.P()) {
            w.X();
        }
        return rVar;
    }

    private static final boolean m(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }
}
