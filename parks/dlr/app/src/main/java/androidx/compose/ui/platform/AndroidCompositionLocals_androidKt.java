package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\" \u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\" \u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b)\u0010\u0019\" \u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0019¨\u00060²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "", "content", "a", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroid/content/Context;", "context", "Le3/f;", "n", "(Landroid/content/Context;Ln1/m;I)Le3/f;", "Landroid/content/res/Configuration;", "configuration", "Le3/c;", "m", "(Landroid/content/Context;Landroid/content/res/Configuration;Ln1/m;I)Le3/c;", "", "name", "", "l", "(Ljava/lang/String;)Ljava/lang/Void;", "Ln1/w2;", "Ln1/w2;", "f", "()Ln1/w2;", "LocalConfiguration", "b", "g", "LocalContext", "Landroid/content/res/Resources;", "c", "j", "LocalResources", "d", "h", "LocalImageVectorCache", "e", "i", "LocalResourceIdCache", "Landroid/view/View;", "k", "LocalView", "Landroidx/lifecycle/e0;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,214:1\n1282#2,6:215\n1282#2,6:221\n1282#2,6:227\n1282#2,6:233\n1282#2,6:239\n1282#2,6:245\n1282#2,6:252\n1282#2,6:258\n1282#2,6:264\n1282#2,6:270\n1282#2,3:276\n1285#2,3:280\n1282#2,6:283\n1282#2,6:289\n75#3:251\n1#4:279\n85#5:295\n117#5,2:296\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n*L\n105#1:215,6\n107#1:221,6\n109#1:227,6\n116#1:233,6\n119#1:239,6\n121#1:245,6\n152#1:252,6\n153#1:258,6\n169#1:264,6\n182#1:270,6\n183#1:276,3\n183#1:280,3\n186#1:283,6\n204#1:289,6\n132#1:251\n105#1:295\n105#1:296,2\n*E\n"})
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<Configuration> f5593a = p008n1.h0.h(null, a.f5599l, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<Context> f5594b = p008n1.h0.j(b.f5600l);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<Resources> f5595c = p008n1.h0.i(e.f5603l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<e3.c> f5596d = p008n1.h0.j(c.f5601l);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<e3.f> f5597e = p008n1.h0.j(d.f5602l);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final p008n1.w2<View> f5598f = p008n1.h0.j(f.f5604l);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/res/Configuration;", "f", "()Landroid/content/res/Configuration;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<Configuration> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5599l = new a();

        a() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/Context;", "f", "()Landroid/content/Context;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f5600l = new b();

        b() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Context invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalContext");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Le3/c;", "f", "()Le3/c;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function0<e3.c> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f5601l = new c();

        c() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final e3.c invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Le3/f;", "f", "()Le3/f;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function0<e3.f> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f5602l = new d();

        d() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final e3.f invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalResourceIdCache");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/e0;", "Landroid/content/res/Resources;", "a", "(Ln1/e0;)Landroid/content/res/Resources;"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<p008n1.e0, Resources> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f5603l = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Resources invoke(p008n1.e0 e0Var) {
            e0Var.a(AndroidCompositionLocals_androidKt.f());
            return ((Context) e0Var.a(AndroidCompositionLocals_androidKt.g())).getResources();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/View;", "f", "()Landroid/view/View;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<View> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f5604l = new f();

        f() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final View invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalView");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/Configuration;", "it", "", "a", "(Landroid/content/res/Configuration;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<Configuration, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p008n1.b2<Configuration> f5605l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(p008n1.b2<Configuration> b2Var) {
            super(1);
            this.f5605l = b2Var;
        }

        public final void a(Configuration configuration) {
            AndroidCompositionLocals_androidKt.c(this.f5605l, new Configuration(configuration));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Configuration) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n119#1:215,5\n*E\n"})
    static final class h extends Lambda implements Function1<p008n1.w0, p008n1.v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j1 f5606l;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$h$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n1#1,69:1\n119#2:70\n*E\n"})
        public static final class a implements p008n1.v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j1 f5607a;

            public a(j1 j1Var) {
                this.f5607a = j1Var;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f5607a.c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(j1 j1Var) {
            super(1);
            this.f5606l = j1Var;
        }

        public final p008n1.v0 invoke(p008n1.w0 w0Var) {
            return new a(this.f5606l);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f5608l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m0 f5609p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f5610q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(AndroidComposeView androidComposeView, m0 m0Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            super(2);
            this.f5608l = androidComposeView;
            this.f5609p = m0Var;
            this.f5610q = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1059770793, i6, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
            }
            g1.a(this.f5608l, this.f5609p, this.f5610q, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f5611l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f5612p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f5613q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(AndroidComposeView androidComposeView, Function2<? super p008n1.m, ? super Integer, Unit> function2, int i6) {
            super(2);
            this.f5611l = androidComposeView;
            this.f5612p = function2;
            this.f5613q = i6;
        }

        public final void a(p008n1.m mVar, int i6) {
            AndroidCompositionLocals_androidKt.a(this.f5611l, this.f5612p, mVar, p008n1.b3.a(this.f5613q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n206#1:215,5\n*E\n"})
    static final class k extends Lambda implements Function1<p008n1.w0, p008n1.v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Context f5614l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l f5615p;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$k$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n1#1,69:1\n206#2:70\n*E\n"})
        public static final class a implements p008n1.v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f5616a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f5617b;

            public a(Context context, l lVar) {
                this.f5616a = context;
                this.f5617b = lVar;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f5616a.getApplicationContext().unregisterComponentCallbacks(this.f5617b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, l lVar) {
            super(1);
            this.f5614l = context;
            this.f5615p = lVar;
        }

        public final p008n1.v0 invoke(p008n1.w0 w0Var) {
            this.f5614l.getApplicationContext().registerComponentCallbacks(this.f5615p);
            return new a(this.f5614l, this.f5615p);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$l", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "configuration", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Configuration f5618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e3.c f5619b;

        l(Configuration configuration, e3.c cVar) {
            this.f5618a = configuration;
            this.f5619b = cVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f5619b.c(this.f5618a.updateFrom(configuration));
            this.f5618a.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        @Deprecated(message = "This callback is superseded by onTrimMemory")
        public void onLowMemory() {
            this.f5619b.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f5619b.a();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n171#1:215,5\n*E\n"})
    static final class m extends Lambda implements Function1<p008n1.w0, p008n1.v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Context f5620l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n f5621p;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$m$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n1#1,69:1\n171#2:70\n*E\n"})
        public static final class a implements p008n1.v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f5622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f5623b;

            public a(Context context, n nVar) {
                this.f5622a = context;
                this.f5623b = nVar;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f5622a.getApplicationContext().unregisterComponentCallbacks(this.f5623b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, n nVar) {
            super(1);
            this.f5620l = context;
            this.f5621p = nVar;
        }

        public final p008n1.v0 invoke(p008n1.w0 w0Var) {
            this.f5620l.getApplicationContext().registerComponentCallbacks(this.f5621p);
            return new a(this.f5620l, this.f5621p);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$n", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e3.f f5624a;

        n(e3.f fVar) {
            this.f5624a = fVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            this.f5624a.a();
        }

        @Override // android.content.ComponentCallbacks
        @Deprecated(message = "This callback is superseded by onTrimMemory")
        public void onLowMemory() {
            this.f5624a.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f5624a.a();
        }
    }

    public static final void a(@NotNull AndroidComposeView androidComposeView, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-520299287);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(androidComposeView) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-520299287, i7, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            Context context = androidComposeView.getContext();
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                mVarA.G(objN);
            }
            p008n1.b2 b2Var = (p008n1.b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = new g(b2Var);
                mVarA.G(objN2);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) objN2);
            Object objN3 = mVarA.N();
            if (objN3 == companion.a()) {
                objN3 = new m0(context);
                mVarA.G(objN3);
            }
            m0 m0Var = (m0) objN3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objN4 = mVarA.N();
            if (objN4 == companion.a()) {
                objN4 = l1.b(androidComposeView, viewTreeOwners.getSavedStateRegistryOwner());
                mVarA.G(objN4);
            }
            j1 j1Var = (j1) objN4;
            Unit unit = Unit.INSTANCE;
            boolean zP = mVarA.P(j1Var);
            Object objN5 = mVarA.N();
            if (zP || objN5 == companion.a()) {
                objN5 = new h(j1Var);
                mVarA.G(objN5);
            }
            p008n1.Function0.c(unit, (Function1) objN5, mVarA, 6);
            Object objN6 = mVarA.N();
            if (objN6 == companion.a()) {
                objN6 = r1.f5950a.a(context) ? new h1(androidComposeView.getView()) : new j2();
                mVarA.G(objN6);
            }
            p008n1.h0.d(new p008n1.x2[]{f5593a.d(b(b2Var)), f5594b.d(context), w5.s.c().d(viewTreeOwners.getLifecycleOwner()), o9.b.c().d(viewTreeOwners.getSavedStateRegistryOwner()), x1.w.g().d(j1Var), f5598f.d(androidComposeView.getView()), f5596d.d(m(context, b(b2Var), mVarA, 0)), f5597e.d(n(context, mVarA, 0)), g1.n().d(Boolean.valueOf(((Boolean) mVarA.l(g1.o())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), g1.j().d((o2.a) objN6)}, v1.v.e(1059770793, true, new i(androidComposeView, m0Var, function2), mVarA, 54), mVarA, p008n1.x2.f19849i | 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        p008n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new j(androidComposeView, function2, i6));
        }
    }

    private static final Configuration b(p008n1.b2<Configuration> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(p008n1.b2<Configuration> b2Var, Configuration configuration) {
        b2Var.setValue(configuration);
    }

    @NotNull
    public static final p008n1.w2<Configuration> f() {
        return f5593a;
    }

    @NotNull
    public static final p008n1.w2<Context> g() {
        return f5594b;
    }

    @NotNull
    public static final p008n1.w2<androidx.lifecycle.e0> getLocalLifecycleOwner() {
        return w5.s.c();
    }

    @NotNull
    public static final p008n1.w2<e3.c> h() {
        return f5596d;
    }

    @NotNull
    public static final p008n1.w2<e3.f> i() {
        return f5597e;
    }

    @NotNull
    public static final p008n1.w2<Resources> j() {
        return f5595c;
    }

    @NotNull
    public static final p008n1.w2<View> k() {
        return f5598f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void l(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final e3.c m(Context context, Configuration configuration, p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-485908294, i6, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            objN = new e3.c();
            mVar.G(objN);
        }
        e3.c cVar = (e3.c) objN;
        Object objN2 = mVar.N();
        Object obj = objN2;
        if (objN2 == companion.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            mVar.G(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objN3 = mVar.N();
        if (objN3 == companion.a()) {
            objN3 = new l(configuration3, cVar);
            mVar.G(objN3);
        }
        l lVar = (l) objN3;
        boolean zP = mVar.P(context);
        Object objN4 = mVar.N();
        if (zP || objN4 == companion.a()) {
            objN4 = new k(context, lVar);
            mVar.G(objN4);
        }
        p008n1.Function0.c(cVar, (Function1) objN4, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return cVar;
    }

    private static final e3.f n(Context context, p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1348507246, i6, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            objN = new e3.f();
            mVar.G(objN);
        }
        e3.f fVar = (e3.f) objN;
        Object objN2 = mVar.N();
        if (objN2 == companion.a()) {
            objN2 = new n(fVar);
            mVar.G(objN2);
        }
        n nVar = (n) objN2;
        boolean zP = mVar.P(context);
        Object objN3 = mVar.N();
        if (zP || objN3 == companion.a()) {
            objN3 = new m(context, nVar);
            mVar.G(objN3);
        }
        p008n1.Function0.c(fVar, (Function1) objN3, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVar;
    }
}
