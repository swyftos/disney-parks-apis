package androidx.compose.foundation.layout;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0001\u0015B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010$\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0017\u0010'\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010)\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R\u0017\u00104\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b%\u00103R\u0017\u00107\u001a\u0002018\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00103R\u0017\u00109\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b8\u00103R\u0017\u0010;\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b:\u0010/R\u0017\u0010>\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010/R\u0017\u0010A\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010/R\u0017\u0010D\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bB\u0010-\u001a\u0004\bC\u0010/R\u0017\u0010G\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bE\u0010-\u001a\u0004\bF\u0010/R\u0017\u0010J\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\bI\u0010/R\u0017\u0010M\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bK\u0010-\u001a\u0004\bL\u0010/R\u001d\u0010T\u001a\u00020N8\u0006¢\u0006\u0012\n\u0004\bO\u0010P\u0012\u0004\bR\u0010S\u001a\u0004\b\u001c\u0010QR\u0016\u0010W\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006]"}, d2 = {"Landroidx/compose/foundation/layout/w3;", "", "Landroidx/core/view/l1;", "insets", "Landroid/view/View;", "view", "<init>", "(Landroidx/core/view/l1;Landroid/view/View;)V", "", "j", "(Landroid/view/View;)V", "b", "windowInsets", "", "types", "k", "(Landroidx/core/view/l1;I)V", "m", "(Landroidx/core/view/l1;)V", "n", "Landroidx/compose/foundation/layout/f;", "a", "Landroidx/compose/foundation/layout/f;", "getCaptionBar", "()Landroidx/compose/foundation/layout/f;", "captionBar", "d", "displayCutout", "c", "e", "ime", "getMandatorySystemGestures", "mandatorySystemGestures", "f", "navigationBars", "h", "statusBars", "g", "i", "systemBars", "getSystemGestures", "systemGestures", "getTappableElement", "tappableElement", "Landroidx/compose/foundation/layout/s3;", "Landroidx/compose/foundation/layout/s3;", "getWaterfall", "()Landroidx/compose/foundation/layout/s3;", "waterfall", "Landroidx/compose/foundation/layout/u3;", "Landroidx/compose/foundation/layout/u3;", "()Landroidx/compose/foundation/layout/u3;", "safeDrawing", "l", "getSafeGestures", "safeGestures", "getSafeContent", "safeContent", "getCaptionBarIgnoringVisibility", "captionBarIgnoringVisibility", "o", "getNavigationBarsIgnoringVisibility", "navigationBarsIgnoringVisibility", "p", "getStatusBarsIgnoringVisibility", "statusBarsIgnoringVisibility", "q", "getSystemBarsIgnoringVisibility", "systemBarsIgnoringVisibility", "r", "getTappableElementIgnoringVisibility", "tappableElementIgnoringVisibility", "s", "getImeAnimationTarget", "imeAnimationTarget", "t", "getImeAnimationSource", "imeAnimationSource", "", "u", "Z", "()Z", "getConsumes$annotations", "()V", "consumes", "v", "I", "accessCount", "Landroidx/compose/foundation/layout/o1;", "w", "Landroidx/compose/foundation/layout/o1;", "insetsListener", "x", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class w3 {
    private static boolean A;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f3821y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    private static final WeakHashMap<View, w3> f3822z = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f captionBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f displayCutout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f ime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f mandatorySystemGestures;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f navigationBars;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f statusBars;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f systemBars;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f systemGestures;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f tappableElement;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 waterfall;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 safeDrawing;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 safeGestures;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 safeContent;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 captionBarIgnoringVisibility;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 navigationBarsIgnoringVisibility;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 statusBarsIgnoringVisibility;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 systemBarsIgnoringVisibility;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 tappableElementIgnoringVisibility;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 imeAnimationTarget;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s3 imeAnimationSource;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final boolean consumes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int accessCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o1 insetsListener;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.w3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/w3$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/foundation/layout/w3;", "f", "(Landroid/view/View;)Landroidx/compose/foundation/layout/w3;", "Landroidx/core/view/l1;", "windowInsets", "", "type", "", "name", "Landroidx/compose/foundation/layout/f;", "g", "(Landroidx/core/view/l1;ILjava/lang/String;)Landroidx/compose/foundation/layout/f;", "Landroidx/compose/foundation/layout/s3;", "h", "(Landroidx/core/view/l1;ILjava/lang/String;)Landroidx/compose/foundation/layout/s3;", "d", "(Ln1/m;I)Landroidx/compose/foundation/layout/w3;", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "", "testInsets", "Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,698:1\n75#2:699\n1282#3,6:700\n381#4,7:706\n1#5:713\n66#6,5:714\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n551#1:699\n554#1:700,6\n566#1:706,7\n556#1:714,5\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.w3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/foundation/layout/w3$a$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n1#1,69:1\n556#2:70\n*E\n"})
        public static final class C0036a implements p008n1.v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w3 f3846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f3847b;

            public C0036a(w3 w3Var, View view) {
                this.f3846a = w3Var;
                this.f3847b = view;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f3846a.b(this.f3847b);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p008n1.v0 e(w3 w3Var, View view, p008n1.w0 w0Var) {
            w3Var.j(view);
            return new C0036a(w3Var, view);
        }

        private final w3 f(View view) {
            w3 w3Var;
            synchronized (w3.f3822z) {
                try {
                    WeakHashMap weakHashMap = w3.f3822z;
                    Object w3Var2 = weakHashMap.get(view);
                    if (w3Var2 == null) {
                        androidx.core.view.l1 l1Var = null;
                        w3Var2 = new w3(l1Var, view, l1Var);
                        weakHashMap.put(view, w3Var2);
                    }
                    w3Var = (w3) w3Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return w3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f g(androidx.core.view.l1 windowInsets, int type, String name) {
            f fVar = new f(type, name);
            if (windowInsets != null) {
                fVar.i(windowInsets, type);
            }
            return fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final s3 h(androidx.core.view.l1 windowInsets, int type, String name) {
            m4.e eVarH;
            if (windowInsets == null || (eVarH = windowInsets.h(type)) == null) {
                eVarH = m4.e.f18720e;
            }
            return c4.a(eVarH, name);
        }

        @NotNull
        public final w3 d(@Nullable p008n1.m mVar, int i6) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1366542614, i6, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:549)");
            }
            final View view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
            final w3 w3VarF = f(view);
            boolean zP = mVar.P(w3VarF) | mVar.P(view);
            Object objN = mVar.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: androidx.compose.foundation.layout.v3
                    public final Object invoke(Object obj) {
                        return w3.Companion.e(w3VarF, view, (p008n1.w0) obj);
                    }
                };
                mVar.G(objN);
            }
            Function0.c(w3VarF, (Function1) objN, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return w3VarF;
        }

        private Companion() {
        }
    }

    public /* synthetic */ w3(androidx.core.view.l1 l1Var, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(l1Var, view);
    }

    public static /* synthetic */ void l(w3 w3Var, androidx.core.view.l1 l1Var, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        w3Var.k(l1Var, i6);
    }

    public final void b(@NotNull View view) {
        int i6 = this.accessCount - 1;
        this.accessCount = i6;
        if (i6 == 0) {
            androidx.core.view.r0.A0(view, null);
            androidx.core.view.r0.J0(view, null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getConsumes() {
        return this.consumes;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final f getDisplayCutout() {
        return this.displayCutout;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final f getIme() {
        return this.ime;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final f getNavigationBars() {
        return this.navigationBars;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final u3 getSafeDrawing() {
        return this.safeDrawing;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final f getStatusBars() {
        return this.statusBars;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final f getSystemBars() {
        return this.systemBars;
    }

    public final void j(@NotNull View view) {
        if (this.accessCount == 0) {
            androidx.core.view.r0.A0(view, this.insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            androidx.core.view.r0.J0(view, this.insetsListener);
        }
        this.accessCount++;
    }

    public final void k(@NotNull androidx.core.view.l1 windowInsets, int types) {
        if (A) {
            WindowInsets windowInsetsE = windowInsets.E();
            Intrinsics.checkNotNull(windowInsetsE);
            windowInsets = androidx.core.view.l1.F(windowInsetsE);
        }
        this.captionBar.i(windowInsets, types);
        this.ime.i(windowInsets, types);
        this.displayCutout.i(windowInsets, types);
        this.navigationBars.i(windowInsets, types);
        this.statusBars.i(windowInsets, types);
        this.systemBars.i(windowInsets, types);
        this.systemGestures.i(windowInsets, types);
        this.tappableElement.i(windowInsets, types);
        this.mandatorySystemGestures.i(windowInsets, types);
        if (types == 0) {
            this.captionBarIgnoringVisibility.f(c4.i(windowInsets.h(androidx.core.view.l1.r.b())));
            this.navigationBarsIgnoringVisibility.f(c4.i(windowInsets.h(androidx.core.view.l1.r.g())));
            this.statusBarsIgnoringVisibility.f(c4.i(windowInsets.h(androidx.core.view.l1.r.h())));
            this.systemBarsIgnoringVisibility.f(c4.i(windowInsets.h(androidx.core.view.l1.r.i())));
            this.tappableElementIgnoringVisibility.f(c4.i(windowInsets.h(androidx.core.view.l1.r.k())));
            androidx.core.view.k kVarF = windowInsets.f();
            if (kVarF != null) {
                this.waterfall.f(c4.i(kVarF.f()));
            }
        }
        androidx.compose.runtime.snapshots.g.INSTANCE.m();
    }

    public final void m(@NotNull androidx.core.view.l1 windowInsets) {
        this.imeAnimationSource.f(c4.i(windowInsets.g(androidx.core.view.l1.r.d())));
    }

    public final void n(@NotNull androidx.core.view.l1 windowInsets) {
        this.imeAnimationTarget.f(c4.i(windowInsets.g(androidx.core.view.l1.r.d())));
    }

    private w3(androidx.core.view.l1 l1Var, View view) {
        androidx.core.view.k kVarF;
        m4.e eVarF;
        Companion companion = INSTANCE;
        this.captionBar = companion.g(l1Var, androidx.core.view.l1.r.b(), "captionBar");
        f fVarG = companion.g(l1Var, androidx.core.view.l1.r.c(), "displayCutout");
        this.displayCutout = fVarG;
        f fVarG2 = companion.g(l1Var, androidx.core.view.l1.r.d(), "ime");
        this.ime = fVarG2;
        f fVarG3 = companion.g(l1Var, androidx.core.view.l1.r.f(), "mandatorySystemGestures");
        this.mandatorySystemGestures = fVarG3;
        this.navigationBars = companion.g(l1Var, androidx.core.view.l1.r.g(), "navigationBars");
        this.statusBars = companion.g(l1Var, androidx.core.view.l1.r.h(), "statusBars");
        f fVarG4 = companion.g(l1Var, androidx.core.view.l1.r.i(), "systemBars");
        this.systemBars = fVarG4;
        f fVarG5 = companion.g(l1Var, androidx.core.view.l1.r.j(), "systemGestures");
        this.systemGestures = fVarG5;
        f fVarG6 = companion.g(l1Var, androidx.core.view.l1.r.k(), "tappableElement");
        this.tappableElement = fVarG6;
        s3 s3VarA = c4.a((l1Var == null || (kVarF = l1Var.f()) == null || (eVarF = kVarF.f()) == null) ? m4.e.f18720e : eVarF, "waterfall");
        this.waterfall = s3VarA;
        u3 u3VarJ = x3.j(x3.j(fVarG4, fVarG2), fVarG);
        this.safeDrawing = u3VarJ;
        u3 u3VarJ2 = x3.j(x3.j(x3.j(fVarG6, fVarG3), fVarG5), s3VarA);
        this.safeGestures = u3VarJ2;
        this.safeContent = x3.j(u3VarJ, u3VarJ2);
        this.captionBarIgnoringVisibility = companion.h(l1Var, androidx.core.view.l1.r.b(), "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = companion.h(l1Var, androidx.core.view.l1.r.g(), "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = companion.h(l1Var, androidx.core.view.l1.r.h(), "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = companion.h(l1Var, androidx.core.view.l1.r.i(), "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = companion.h(l1Var, androidx.core.view.l1.r.k(), "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = companion.h(l1Var, androidx.core.view.l1.r.d(), "imeAnimationTarget");
        this.imeAnimationSource = companion.h(l1Var, androidx.core.view.l1.r.d(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(b2.l.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : !h0.isWindowInsetsDefaultPassThroughEnabled;
        this.insetsListener = new o1(this);
    }
}
