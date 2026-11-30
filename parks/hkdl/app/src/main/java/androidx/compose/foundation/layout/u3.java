package androidx.compose.foundation.layout;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0001\u0015B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010$\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0017\u0010'\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010)\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R\u0017\u00104\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b%\u00103R\u0017\u00107\u001a\u0002018\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00103R\u0017\u00109\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b8\u00103R\u0017\u0010;\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b:\u0010/R\u0017\u0010>\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010/R\u0017\u0010A\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010/R\u0017\u0010D\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bB\u0010-\u001a\u0004\bC\u0010/R\u0017\u0010G\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bE\u0010-\u001a\u0004\bF\u0010/R\u0017\u0010J\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\bI\u0010/R\u0017\u0010M\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bK\u0010-\u001a\u0004\bL\u0010/R\u001d\u0010T\u001a\u00020N8\u0006¢\u0006\u0012\n\u0004\bO\u0010P\u0012\u0004\bR\u0010S\u001a\u0004\b\u001c\u0010QR\u0016\u0010W\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006]"}, d2 = {"Landroidx/compose/foundation/layout/u3;", "", "Landroidx/core/view/k1;", "insets", "Landroid/view/View;", "view", "<init>", "(Landroidx/core/view/k1;Landroid/view/View;)V", "", "j", "(Landroid/view/View;)V", "b", "windowInsets", "", "types", "k", "(Landroidx/core/view/k1;I)V", "m", "(Landroidx/core/view/k1;)V", "n", "Landroidx/compose/foundation/layout/e;", "a", "Landroidx/compose/foundation/layout/e;", "getCaptionBar", "()Landroidx/compose/foundation/layout/e;", "captionBar", "d", "displayCutout", "c", "e", "ime", "getMandatorySystemGestures", "mandatorySystemGestures", "f", "navigationBars", "h", "statusBars", "g", "i", "systemBars", "getSystemGestures", "systemGestures", "getTappableElement", "tappableElement", "Landroidx/compose/foundation/layout/q3;", "Landroidx/compose/foundation/layout/q3;", "getWaterfall", "()Landroidx/compose/foundation/layout/q3;", "waterfall", "Landroidx/compose/foundation/layout/s3;", "Landroidx/compose/foundation/layout/s3;", "()Landroidx/compose/foundation/layout/s3;", "safeDrawing", "l", "getSafeGestures", "safeGestures", "getSafeContent", "safeContent", "getCaptionBarIgnoringVisibility", "captionBarIgnoringVisibility", "o", "getNavigationBarsIgnoringVisibility", "navigationBarsIgnoringVisibility", "p", "getStatusBarsIgnoringVisibility", "statusBarsIgnoringVisibility", "q", "getSystemBarsIgnoringVisibility", "systemBarsIgnoringVisibility", "r", "getTappableElementIgnoringVisibility", "tappableElementIgnoringVisibility", "s", "getImeAnimationTarget", "imeAnimationTarget", "t", "getImeAnimationSource", "imeAnimationSource", "", "u", "Z", "()Z", "getConsumes$annotations", "()V", "consumes", "v", "I", "accessCount", "Landroidx/compose/foundation/layout/n1;", "w", "Landroidx/compose/foundation/layout/n1;", "insetsListener", "x", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u3 {
    private static boolean A;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f3622y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final WeakHashMap<View, u3> f3623z = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e captionBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e displayCutout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e ime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e mandatorySystemGestures;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e navigationBars;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e statusBars;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final e systemBars;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final e systemGestures;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final e tappableElement;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final q3 waterfall;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final s3 safeDrawing;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final s3 safeGestures;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final s3 safeContent;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final q3 captionBarIgnoringVisibility;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final q3 navigationBarsIgnoringVisibility;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final q3 statusBarsIgnoringVisibility;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final q3 systemBarsIgnoringVisibility;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final q3 tappableElementIgnoringVisibility;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final q3 imeAnimationTarget;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final q3 imeAnimationSource;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean consumes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int accessCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final n1 insetsListener;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.u3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/u3$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/foundation/layout/u3;", "f", "(Landroid/view/View;)Landroidx/compose/foundation/layout/u3;", "Landroidx/core/view/k1;", "windowInsets", "", "type", "", "name", "Landroidx/compose/foundation/layout/e;", "g", "(Landroidx/core/view/k1;ILjava/lang/String;)Landroidx/compose/foundation/layout/e;", "Landroidx/compose/foundation/layout/q3;", "h", "(Landroidx/core/view/k1;ILjava/lang/String;)Landroidx/compose/foundation/layout/q3;", "d", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/u3;", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "", "testInsets", "Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,698:1\n75#2:699\n1282#3,6:700\n381#4,7:706\n1#5:713\n66#6,5:714\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n551#1:699\n554#1:700,6\n566#1:706,7\n556#1:714,5\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.u3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/foundation/layout/u3$a$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n1#1,69:1\n556#2:70\n*E\n"})
        public static final class C0039a implements p008k1.m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u3 f3647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f3648b;

            public C0039a(u3 u3Var, View view) {
                this.f3647a = u3Var;
                this.f3648b = view;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f3647a.b(this.f3648b);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p008k1.m0 e(u3 u3Var, View view, p008k1.n0 n0Var) {
            u3Var.j(view);
            return new C0039a(u3Var, view);
        }

        private final u3 f(View view) {
            u3 u3Var;
            synchronized (u3.f3623z) {
                try {
                    WeakHashMap weakHashMap = u3.f3623z;
                    Object u3Var2 = weakHashMap.get(view);
                    if (u3Var2 == null) {
                        androidx.core.view.k1 k1Var = null;
                        u3Var2 = new u3(k1Var, view, k1Var);
                        weakHashMap.put(view, u3Var2);
                    }
                    u3Var = (u3) u3Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return u3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final e g(androidx.core.view.k1 windowInsets, int type, String name) {
            e eVar = new e(type, name);
            if (windowInsets != null) {
                eVar.h(windowInsets, type);
            }
            return eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final q3 h(androidx.core.view.k1 windowInsets, int type, String name) {
            i4.e eVarH;
            if (windowInsets == null || (eVarH = windowInsets.h(type)) == null) {
                eVarH = i4.e.f17352e;
            }
            return a4.a(eVarH, name);
        }

        public final u3 d(Composer composer, int i6) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1366542614, i6, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:549)");
            }
            final View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
            final u3 u3VarF = f(view);
            boolean zR = composer.R(u3VarF) | composer.R(view);
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: androidx.compose.foundation.layout.t3
                    public final Object invoke(Object obj) {
                        return u3.Companion.e(u3VarF, view, (p008k1.n0) obj);
                    }
                };
                composer.I(objO);
            }
            Function0.c(u3VarF, (Function1) objO, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return u3VarF;
        }

        private Companion() {
        }
    }

    public /* synthetic */ u3(androidx.core.view.k1 k1Var, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(k1Var, view);
    }

    public static /* synthetic */ void l(u3 u3Var, androidx.core.view.k1 k1Var, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        u3Var.k(k1Var, i6);
    }

    public final void b(View view) {
        int i6 = this.accessCount - 1;
        this.accessCount = i6;
        if (i6 == 0) {
            androidx.core.view.q0.y0(view, null);
            androidx.core.view.q0.G0(view, null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getConsumes() {
        return this.consumes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final e getDisplayCutout() {
        return this.displayCutout;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final e getIme() {
        return this.ime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final e getNavigationBars() {
        return this.navigationBars;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final s3 getSafeDrawing() {
        return this.safeDrawing;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final e getStatusBars() {
        return this.statusBars;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final e getSystemBars() {
        return this.systemBars;
    }

    public final void j(View view) {
        if (this.accessCount == 0) {
            androidx.core.view.q0.y0(view, this.insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            androidx.core.view.q0.G0(view, this.insetsListener);
        }
        this.accessCount++;
    }

    public final void k(androidx.core.view.k1 windowInsets, int types) {
        if (A) {
            WindowInsets windowInsetsD = windowInsets.D();
            Intrinsics.checkNotNull(windowInsetsD);
            windowInsets = androidx.core.view.k1.E(windowInsetsD);
        }
        this.captionBar.h(windowInsets, types);
        this.ime.h(windowInsets, types);
        this.displayCutout.h(windowInsets, types);
        this.navigationBars.h(windowInsets, types);
        this.statusBars.h(windowInsets, types);
        this.systemBars.h(windowInsets, types);
        this.systemGestures.h(windowInsets, types);
        this.tappableElement.h(windowInsets, types);
        this.mandatorySystemGestures.h(windowInsets, types);
        if (types == 0) {
            this.captionBarIgnoringVisibility.f(a4.g(windowInsets.h(androidx.core.view.k1.r.b())));
            this.navigationBarsIgnoringVisibility.f(a4.g(windowInsets.h(androidx.core.view.k1.r.g())));
            this.statusBarsIgnoringVisibility.f(a4.g(windowInsets.h(androidx.core.view.k1.r.h())));
            this.systemBarsIgnoringVisibility.f(a4.g(windowInsets.h(androidx.core.view.k1.r.i())));
            this.tappableElementIgnoringVisibility.f(a4.g(windowInsets.h(androidx.core.view.k1.r.k())));
            androidx.core.view.k kVarF = windowInsets.f();
            if (kVarF != null) {
                this.waterfall.f(a4.g(kVarF.f()));
            }
        }
        androidx.compose.runtime.snapshots.g.INSTANCE.m();
    }

    public final void m(androidx.core.view.k1 windowInsets) {
        this.imeAnimationSource.f(a4.g(windowInsets.g(androidx.core.view.k1.r.d())));
    }

    public final void n(androidx.core.view.k1 windowInsets) {
        this.imeAnimationTarget.f(a4.g(windowInsets.g(androidx.core.view.k1.r.d())));
    }

    private u3(androidx.core.view.k1 k1Var, View view) {
        androidx.core.view.k kVarF;
        i4.e eVarF;
        Companion companion = INSTANCE;
        this.captionBar = companion.g(k1Var, androidx.core.view.k1.r.b(), "captionBar");
        e eVarG = companion.g(k1Var, androidx.core.view.k1.r.c(), "displayCutout");
        this.displayCutout = eVarG;
        e eVarG2 = companion.g(k1Var, androidx.core.view.k1.r.d(), "ime");
        this.ime = eVarG2;
        e eVarG3 = companion.g(k1Var, androidx.core.view.k1.r.f(), "mandatorySystemGestures");
        this.mandatorySystemGestures = eVarG3;
        this.navigationBars = companion.g(k1Var, androidx.core.view.k1.r.g(), "navigationBars");
        this.statusBars = companion.g(k1Var, androidx.core.view.k1.r.h(), "statusBars");
        e eVarG4 = companion.g(k1Var, androidx.core.view.k1.r.i(), "systemBars");
        this.systemBars = eVarG4;
        e eVarG5 = companion.g(k1Var, androidx.core.view.k1.r.j(), "systemGestures");
        this.systemGestures = eVarG5;
        e eVarG6 = companion.g(k1Var, androidx.core.view.k1.r.k(), "tappableElement");
        this.tappableElement = eVarG6;
        q3 q3VarA = a4.a((k1Var == null || (kVarF = k1Var.f()) == null || (eVarF = kVarF.f()) == null) ? i4.e.f17352e : eVarF, "waterfall");
        this.waterfall = q3VarA;
        s3 s3VarK = v3.k(v3.k(eVarG4, eVarG2), eVarG);
        this.safeDrawing = s3VarK;
        s3 s3VarK2 = v3.k(v3.k(v3.k(eVarG6, eVarG3), eVarG5), q3VarA);
        this.safeGestures = s3VarK2;
        this.safeContent = v3.k(s3VarK, s3VarK2);
        this.captionBarIgnoringVisibility = companion.h(k1Var, androidx.core.view.k1.r.b(), "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = companion.h(k1Var, androidx.core.view.k1.r.g(), "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = companion.h(k1Var, androidx.core.view.k1.r.h(), "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = companion.h(k1Var, androidx.core.view.k1.r.i(), "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = companion.h(k1Var, androidx.core.view.k1.r.k(), "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = companion.h(k1Var, androidx.core.view.k1.r.d(), "imeAnimationTarget");
        this.imeAnimationSource = companion.h(k1Var, androidx.core.view.k1.r.d(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(y1.l.I) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : !g0.isWindowInsetsDefaultPassThroughEnabled;
        this.insetsListener = new n1(this);
    }
}
