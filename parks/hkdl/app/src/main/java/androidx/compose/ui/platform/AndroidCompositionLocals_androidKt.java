package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.runtime.Composer;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\" \u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\" \u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b)\u0010\u0019\" \u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0019¨\u00060²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "", "content", "a", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", "Lb3/f;", "n", "(Landroid/content/Context;Landroidx/compose/runtime/Composer;I)Lb3/f;", "Landroid/content/res/Configuration;", "configuration", "Lb3/c;", "m", "(Landroid/content/Context;Landroid/content/res/Configuration;Landroidx/compose/runtime/Composer;I)Lb3/c;", "", "name", "", "l", "(Ljava/lang/String;)Ljava/lang/Void;", "Lk1/g2;", "Lk1/g2;", "f", "()Lk1/g2;", "LocalConfiguration", "b", "g", "LocalContext", "Landroid/content/res/Resources;", "c", "j", "LocalResources", "d", "h", "LocalImageVectorCache", "e", "i", "LocalResourceIdCache", "Landroid/view/View;", "k", "LocalView", "Landroidx/lifecycle/e0;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,214:1\n1282#2,6:215\n1282#2,6:221\n1282#2,6:227\n1282#2,6:233\n1282#2,6:239\n1282#2,6:245\n1282#2,6:252\n1282#2,6:258\n1282#2,6:264\n1282#2,6:270\n1282#2,3:276\n1285#2,3:280\n1282#2,6:283\n1282#2,6:289\n75#3:251\n1#4:279\n85#5:295\n117#5,2:296\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n*L\n105#1:215,6\n107#1:221,6\n109#1:227,6\n116#1:233,6\n119#1:239,6\n121#1:245,6\n152#1:252,6\n153#1:258,6\n169#1:264,6\n182#1:270,6\n183#1:276,3\n183#1:280,3\n186#1:283,6\n204#1:289,6\n132#1:251\n105#1:295\n105#1:296,2\n*E\n"})
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p008k1.g2<Configuration> f5539a = p008k1.b0.h(null, a.f5545a, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p008k1.g2<Context> f5540b = p008k1.b0.j(b.f5546a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p008k1.g2<Resources> f5541c = p008k1.b0.i(e.f5549a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p008k1.g2<b3.c> f5542d = p008k1.b0.j(c.f5547a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p008k1.g2<b3.f> f5543e = p008k1.b0.j(d.f5548a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p008k1.g2<View> f5544f = p008k1.b0.j(f.f5550a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/res/Configuration;", "a", "()Landroid/content/res/Configuration;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<Configuration> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5545a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5546a = new b();

        b() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalContext");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lb3/c;", "a", "()Lb3/c;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function0<b3.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f5547a = new c();

        c() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b3.c invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lb3/f;", "a", "()Lb3/f;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function0<b3.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5548a = new d();

        d() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b3.f invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalResourceIdCache");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/y;", "Landroid/content/res/Resources;", "a", "(Lk1/y;)Landroid/content/res/Resources;"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<p008k1.y, Resources> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f5549a = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Resources invoke(p008k1.y yVar) {
            yVar.a(AndroidCompositionLocals_androidKt.f());
            return ((Context) yVar.a(AndroidCompositionLocals_androidKt.g())).getResources();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5550a = new f();

        f() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() throws KotlinNothingValueException {
            AndroidCompositionLocals_androidKt.l("LocalView");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/Configuration;", "it", "", "a", "(Landroid/content/res/Configuration;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<Configuration, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p008k1.o1<Configuration> f5551a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(p008k1.o1<Configuration> o1Var) {
            super(1);
            this.f5551a = o1Var;
        }

        public final void a(Configuration configuration) {
            AndroidCompositionLocals_androidKt.c(this.f5551a, new Configuration(configuration));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Configuration) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n119#1:215,5\n*E\n"})
    static final class h extends Lambda implements Function1<p008k1.n0, p008k1.m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j1 f5552a;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$h$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n1#1,69:1\n119#2:70\n*E\n"})
        public static final class a implements p008k1.m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j1 f5553a;

            public a(j1 j1Var) {
                this.f5553a = j1Var;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f5553a.d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(j1 j1Var) {
            super(1);
            this.f5552a = j1Var;
        }

        public final p008k1.m0 invoke(p008k1.n0 n0Var) {
            return new a(this.f5552a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f5554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f5555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f5556c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(AndroidComposeView androidComposeView, m0 m0Var, Function2<? super Composer, ? super Integer, Unit> function2) {
            super(2);
            this.f5554a = androidComposeView;
            this.f5555b = m0Var;
            this.f5556c = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1059770793, i6, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
            }
            g1.a(this.f5554a, this.f5555b, this.f5556c, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f5557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f5558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f5559c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(AndroidComposeView androidComposeView, Function2<? super Composer, ? super Integer, Unit> function2, int i6) {
            super(2);
            this.f5557a = androidComposeView;
            this.f5558b = function2;
            this.f5559c = i6;
        }

        public final void a(Composer composer, int i6) {
            AndroidCompositionLocals_androidKt.a(this.f5557a, this.f5558b, composer, p008k1.k2.a(this.f5559c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n206#1:215,5\n*E\n"})
    static final class k extends Lambda implements Function1<p008k1.n0, p008k1.m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f5561b;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$k$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n1#1,69:1\n206#2:70\n*E\n"})
        public static final class a implements p008k1.m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f5562a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f5563b;

            public a(Context context, l lVar) {
                this.f5562a = context;
                this.f5563b = lVar;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f5562a.getApplicationContext().unregisterComponentCallbacks(this.f5563b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, l lVar) {
            super(1);
            this.f5560a = context;
            this.f5561b = lVar;
        }

        public final p008k1.m0 invoke(p008k1.n0 n0Var) {
            this.f5560a.getApplicationContext().registerComponentCallbacks(this.f5561b);
            return new a(this.f5560a, this.f5561b);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$l", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "configuration", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Configuration f5564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b3.c f5565b;

        l(Configuration configuration, b3.c cVar) {
            this.f5564a = configuration;
            this.f5565b = cVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f5565b.c(this.f5564a.updateFrom(configuration));
            this.f5564a.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        @Deprecated(message = "This callback is superseded by onTrimMemory")
        public void onLowMemory() {
            this.f5565b.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f5565b.a();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,214:1\n66#2,5:215\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n171#1:215,5\n*E\n"})
    static final class m extends Lambda implements Function1<p008k1.n0, p008k1.m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f5567b;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$m$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n1#1,69:1\n171#2:70\n*E\n"})
        public static final class a implements p008k1.m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f5568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f5569b;

            public a(Context context, n nVar) {
                this.f5568a = context;
                this.f5569b = nVar;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f5568a.getApplicationContext().unregisterComponentCallbacks(this.f5569b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, n nVar) {
            super(1);
            this.f5566a = context;
            this.f5567b = nVar;
        }

        public final p008k1.m0 invoke(p008k1.n0 n0Var) {
            this.f5566a.getApplicationContext().registerComponentCallbacks(this.f5567b);
            return new a(this.f5566a, this.f5567b);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$n", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b3.f f5570a;

        n(b3.f fVar) {
            this.f5570a = fVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            this.f5570a.a();
        }

        @Override // android.content.ComponentCallbacks
        @Deprecated(message = "This callback is superseded by onTrimMemory")
        public void onLowMemory() {
            this.f5570a.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f5570a.a();
        }
    }

    public static final void a(AndroidComposeView androidComposeView, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
        int i7;
        Composer composerD = composer.D(-520299287);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(androidComposeView) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-520299287, i7, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            Context context = androidComposeView.getContext();
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = androidx.compose.runtime.k0.d(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                composerD.I(objO);
            }
            p008k1.o1 o1Var = (p008k1.o1) objO;
            Object objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = new g(o1Var);
                composerD.I(objO2);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) objO2);
            Object objO3 = composerD.O();
            if (objO3 == companion.a()) {
                objO3 = new m0(context);
                composerD.I(objO3);
            }
            m0 m0Var = (m0) objO3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objO4 = composerD.O();
            if (objO4 == companion.a()) {
                objO4 = l1.b(androidComposeView, viewTreeOwners.getSavedStateRegistryOwner());
                composerD.I(objO4);
            }
            j1 j1Var = (j1) objO4;
            Unit unit = Unit.INSTANCE;
            boolean zR = composerD.R(j1Var);
            Object objO5 = composerD.O();
            if (zR || objO5 == companion.a()) {
                objO5 = new h(j1Var);
                composerD.I(objO5);
            }
            p008k1.Function0.c(unit, (Function1) objO5, composerD, 6);
            Object objO6 = composerD.O();
            if (objO6 == companion.a()) {
                objO6 = r1.f5900a.a(context) ? new h1(androidComposeView.getView()) : new h2();
                composerD.I(objO6);
            }
            p008k1.b0.d(new p008k1.h2[]{f5539a.d(b(o1Var)), f5540b.d(context), q5.p.c().d(viewTreeOwners.getLifecycleOwner()), h9.b.c().d(viewTreeOwners.getSavedStateRegistryOwner()), u1.w.g().d(j1Var), f5544f.d(androidComposeView.getView()), f5542d.d(m(context, b(o1Var), composerD, 0)), f5543e.d(n(context, composerD, 0)), g1.n().d(Boolean.valueOf(((Boolean) composerD.p(g1.o())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), g1.j().d((l2.a) objO6)}, s1.v.e(1059770793, true, new i(androidComposeView, m0Var, function2), composerD, 54), composerD, p008k1.h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new j(androidComposeView, function2, i6));
        }
    }

    private static final Configuration b(p008k1.o1<Configuration> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(p008k1.o1<Configuration> o1Var, Configuration configuration) {
        o1Var.setValue(configuration);
    }

    public static final p008k1.g2<Configuration> f() {
        return f5539a;
    }

    public static final p008k1.g2<Context> g() {
        return f5540b;
    }

    public static final p008k1.g2<androidx.p001lifecycle.e0> getLocalLifecycleOwner() {
        return q5.p.c();
    }

    public static final p008k1.g2<b3.c> h() {
        return f5542d;
    }

    public static final p008k1.g2<b3.f> i() {
        return f5543e;
    }

    public static final p008k1.g2<Resources> j() {
        return f5541c;
    }

    public static final p008k1.g2<View> k() {
        return f5544f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void l(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final b3.c m(Context context, Configuration configuration, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-485908294, i6, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = new b3.c();
            composer.I(objO);
        }
        b3.c cVar = (b3.c) objO;
        Object objO2 = composer.O();
        Object obj = objO2;
        if (objO2 == companion.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            composer.I(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objO3 = composer.O();
        if (objO3 == companion.a()) {
            objO3 = new l(configuration3, cVar);
            composer.I(objO3);
        }
        l lVar = (l) objO3;
        boolean zR = composer.R(context);
        Object objO4 = composer.O();
        if (zR || objO4 == companion.a()) {
            objO4 = new k(context, lVar);
            composer.I(objO4);
        }
        p008k1.Function0.c(cVar, (Function1) objO4, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return cVar;
    }

    private static final b3.f n(Context context, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1348507246, i6, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = new b3.f();
            composer.I(objO);
        }
        b3.f fVar = (b3.f) objO;
        Object objO2 = composer.O();
        if (objO2 == companion.a()) {
            objO2 = new n(fVar);
            composer.I(objO2);
        }
        n nVar = (n) objO2;
        boolean zR = composer.R(context);
        Object objO3 = composer.O();
        if (zR || objO3 == companion.a()) {
            objO3 = new m(context, nVar);
            composer.I(objO3);
        }
        p008k1.Function0.c(fVar, (Function1) objO3, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return fVar;
    }
}
