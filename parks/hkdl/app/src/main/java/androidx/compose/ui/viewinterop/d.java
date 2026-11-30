package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.p001lifecycle.e0;
import com.baidu.location.LocationConst;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.q3;
import p008k1.t;
import q5.p;
import u1.w;
import w2.j0;
import w2.m2;
import w2.r1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\b%8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroid/view/View;", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Landroidx/compose/ui/Modifier;", "modifier", "", "update", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "onReset", "onRelease", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "Lw2/j0;", "d", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "Lk1/q3;", "", "compositeKeyHash", "Lu3/d;", "density", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lg9/j;", "savedStateRegistryOwner", "Lu3/t;", "layoutDirection", "Lk1/c0;", "compositionLocalMap", "g", "(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;ILu3/d;Landroidx/lifecycle/e0;Lg9/j;Lu3/t;Lk1/c0;)V", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "f", "(Lw2/j0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "NoOpUpdate", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,392:1\n75#2:393\n75#2:394\n75#2:395\n75#2:396\n75#2:419\n75#2:420\n75#2:421\n316#3,11:397\n282#3,11:408\n1282#4,6:422\n4360#5,6:428\n91#6,5:434\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n203#1:393\n204#1:394\n211#1:395\n212#1:396\n255#1:419\n257#1:420\n258#1:421\n215#1:397,11\n233#1:408,11\n260#1:422,6\n294#1:428,6\n300#1:434,5\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1<View, Unit> f6127a = h.f6145a;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f6129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function2, int i6, int i7) {
            super(2);
            this.f6128a = function1;
            this.f6129b = modifier;
            this.f6130c = function2;
            this.f6131d = i6;
            this.f6132e = i7;
        }

        public final void a(Composer composer, int i6) {
            d.a(this.f6128a, this.f6129b, this.f6130c, composer, k2.a(this.f6131d | 1), this.f6132e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lw2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6133a = new b();

        b() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            d.f(j0Var).setResetBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lw2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f6134a = new c();

        c() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            d.f(j0Var).setUpdateBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lw2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0076d<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0076d f6135a = new C0076d();

        C0076d() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            d.f(j0Var).setReleaseBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lw2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class e<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f6136a = new e();

        e() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            d.f(j0Var).setUpdateBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lw2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class f<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f6137a = new f();

        f() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            d.f(j0Var).setReleaseBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f6139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f6143f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f6144g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function2, Function1<? super T, Unit> function3, Function1<? super T, Unit> function4, int i6, int i7) {
            super(2);
            this.f6138a = function1;
            this.f6139b = modifier;
            this.f6140c = function2;
            this.f6141d = function3;
            this.f6142e = function4;
            this.f6143f = i6;
            this.f6144g = i7;
        }

        public final void a(Composer composer, int i6) {
            d.b(this.f6138a, this.f6139b, this.f6140c, this.f6141d, this.f6142e, composer, k2.a(this.f6143f | 1), this.f6144g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "", "a", "(Landroid/view/View;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f6145a = new h();

        h() {
            super(1);
        }

        public final void a(View view) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw2/j0;", "a", "()Lw2/j0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f6148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u1.t f6149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f6151f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, Function1<? super Context, ? extends T> function1, t tVar, u1.t tVar2, int i6, View view) {
            super(0);
            this.f6146a = context;
            this.f6147b = function1;
            this.f6148c = tVar;
            this.f6149d = tVar2;
            this.f6150e = i6;
            this.f6151f = view;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 invoke() {
            Context context = this.f6146a;
            Function1<Context, T> function1 = this.f6147b;
            t tVar = this.f6148c;
            u1.t tVar2 = this.f6149d;
            int i6 = this.f6150e;
            KeyEvent.Callback callback = this.f6151f;
            Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new ViewFactoryHolder(context, function1, tVar, tVar2, i6, (r1) callback).getLayoutNode();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/j0;", "Landroidx/compose/ui/Modifier;", "it", "", "a", "(Lw2/j0;Landroidx/compose/ui/Modifier;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function2<j0, Modifier, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f6152a = new j();

        j() {
            super(2);
        }

        public final void a(j0 j0Var, Modifier modifier) {
            d.f(j0Var).setModifier(modifier);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Modifier) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/j0;", "Lu3/d;", "it", "", "a", "(Lw2/j0;Lu3/d;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function2<j0, u3.d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f6153a = new k();

        k() {
            super(2);
        }

        public final void a(j0 j0Var, u3.d dVar) {
            d.f(j0Var).setDensity(dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (u3.d) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/j0;", "Landroidx/lifecycle/e0;", "it", "", "a", "(Lw2/j0;Landroidx/lifecycle/e0;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends Lambda implements Function2<j0, e0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f6154a = new l();

        l() {
            super(2);
        }

        public final void a(j0 j0Var, e0 e0Var) {
            d.f(j0Var).setLifecycleOwner(e0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (e0) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/j0;", "Lg9/j;", "it", "", "a", "(Lw2/j0;Lg9/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function2<j0, g9.j, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f6155a = new m();

        m() {
            super(2);
        }

        public final void a(j0 j0Var, g9.j jVar) {
            d.f(j0Var).setSavedStateRegistryOwner(jVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (g9.j) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/j0;", "Lu3/t;", "it", "", "a", "(Lw2/j0;Lu3/t;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function2<j0, u3.t, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f6156a = new n();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f6157a;

            static {
                int[] iArr = new int[u3.t.values().length];
                try {
                    iArr[u3.t.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[u3.t.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6157a = iArr;
            }
        }

        n() {
            super(2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(j0 j0Var, u3.t tVar) throws NoWhenBranchMatchedException, KotlinNothingValueException {
            ViewFactoryHolder viewFactoryHolderF = d.f(j0Var);
            int i6 = a.f6157a[tVar.ordinal()];
            int i7 = 1;
            if (i6 == 1) {
                i7 = 0;
            } else if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            viewFactoryHolderF.setLayoutDirection(i7);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException, KotlinNothingValueException {
            a((j0) obj, (u3.t) obj2);
            return Unit.INSTANCE;
        }
    }

    public static final <T extends View> void a(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function2, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        Function1<? super T, Unit> function3;
        Composer composerD = composer.D(-1783766393);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function1) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(modifier) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            Function1<? super T, Unit> function4 = i10 != 0 ? f6127a : function2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1783766393, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)");
            }
            b(function1, modifier3, null, f6127a, function4, composerD, (i8 & 14) | 3072 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (57344 & (i8 << 6)), 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            function3 = function4;
        } else {
            composerD.r();
            modifier2 = modifier;
            function3 = function2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new a(function1, modifier2, function3, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:90:0x016c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x0190  */
    /* JADX WARN: Code duplicated, block: B:97:0x0196  */
    public static final <T extends View> void b(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function2, Function1<? super T, Unit> function3, Function1<? super T, Unit> function4, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        Function1<? super T, Unit> function5;
        int i10;
        int i11;
        Function1<? super T, Unit> function6;
        int i12;
        int i13;
        Function1<? super T, Unit> function7;
        int i14;
        boolean z6;
        Modifier modifier3;
        Function1<? super T, Unit> function8;
        Function1<? super T, Unit> function9;
        d3 d3VarF;
        int iHashCode;
        Modifier modifierE;
        u3.d dVar;
        u3.t tVar;
        c0 c0VarI;
        e0 e0Var;
        g9.j jVar;
        Function0<j0> function0D;
        Function0<j0> function0D2;
        Composer composerD = composer.D(-180024211);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function1) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        function6 = function3;
                        if (composerD.R(function6)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            function7 = function4;
                            if (composerD.R(function7)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i8 & 9363) != 9362) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i15 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i9 != 0) {
                                function5 = null;
                            }
                            if (i11 != 0) {
                                function6 = f6127a;
                            }
                            if (i13 != 0) {
                                function7 = f6127a;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                            }
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                            dVar = (u3.d) composerD.p(g1.f());
                            tVar = (u3.t) composerD.p(g1.l());
                            c0VarI = composerD.i();
                            e0Var = (e0) composerD.p(p.c());
                            jVar = (g9.j) composerD.p(h9.b.c());
                            if (function5 != null) {
                                composerD.v(1313943160);
                                function0D2 = d(function1, composerD, i8 & 14);
                                if (!(composerD.E() instanceof m2)) {
                                    p008k1.g.d();
                                }
                                composerD.n();
                                if (composerD.getInserting()) {
                                    composerD.V(function0D2);
                                } else {
                                    composerD.j();
                                }
                                Composer composerA = q3.a(composerD);
                                g(composerA, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                                q3.b(composerA, function5, b.f6133a);
                                q3.b(composerA, function7, c.f6134a);
                                q3.b(composerA, function6, C0076d.f6135a);
                                composerD.l();
                                composerD.t();
                            } else {
                                composerD.v(1314800527);
                                function0D = d(function1, composerD, i8 & 14);
                                if (!(composerD.E() instanceof m2)) {
                                    p008k1.g.d();
                                }
                                composerD.G();
                                if (composerD.getInserting()) {
                                    composerD.V(function0D);
                                } else {
                                    composerD.j();
                                }
                                Composer composerA2 = q3.a(composerD);
                                g(composerA2, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                                q3.b(composerA2, function7, e.f6136a);
                                q3.b(composerA2, function6, f.f6137a);
                                composerD.l();
                                composerD.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        function8 = function5;
                        function9 = function7;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    function7 = function4;
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6127a;
                        }
                        if (i13 != 0) {
                            function7 = f6127a;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                        dVar = (u3.d) composerD.p(g1.f());
                        tVar = (u3.t) composerD.p(g1.l());
                        c0VarI = composerD.i();
                        e0Var = (e0) composerD.p(p.c());
                        jVar = (g9.j) composerD.p(h9.b.c());
                        if (function5 != null) {
                            composerD.v(1313943160);
                            function0D2 = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0D2);
                            } else {
                                composerD.j();
                            }
                            Composer composerA3 = q3.a(composerD);
                            g(composerA3, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA3, function5, b.f6133a);
                            q3.b(composerA3, function7, c.f6134a);
                            q3.b(composerA3, function6, C0076d.f6135a);
                            composerD.l();
                            composerD.t();
                        } else {
                            composerD.v(1314800527);
                            function0D = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.G();
                            if (composerD.getInserting()) {
                                composerD.V(function0D);
                            } else {
                                composerD.j();
                            }
                            Composer composerA4 = q3.a(composerD);
                            g(composerA4, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA4, function7, e.f6136a);
                            q3.b(composerA4, function6, f.f6137a);
                            composerD.l();
                            composerD.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    function8 = function5;
                    function9 = function7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 3072;
                function6 = function3;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6127a;
                        }
                        if (i13 != 0) {
                            function7 = f6127a;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                        dVar = (u3.d) composerD.p(g1.f());
                        tVar = (u3.t) composerD.p(g1.l());
                        c0VarI = composerD.i();
                        e0Var = (e0) composerD.p(p.c());
                        jVar = (g9.j) composerD.p(h9.b.c());
                        if (function5 != null) {
                            composerD.v(1313943160);
                            function0D2 = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0D2);
                            } else {
                                composerD.j();
                            }
                            Composer composerA5 = q3.a(composerD);
                            g(composerA5, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA5, function5, b.f6133a);
                            q3.b(composerA5, function7, c.f6134a);
                            q3.b(composerA5, function6, C0076d.f6135a);
                            composerD.l();
                            composerD.t();
                        } else {
                            composerD.v(1314800527);
                            function0D = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.G();
                            if (composerD.getInserting()) {
                                composerD.V(function0D);
                            } else {
                                composerD.j();
                            }
                            Composer composerA6 = q3.a(composerD);
                            g(composerA6, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA6, function7, e.f6136a);
                            q3.b(composerA6, function6, f.f6137a);
                            composerD.l();
                            composerD.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    function8 = function5;
                    function9 = function7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA7 = q3.a(composerD);
                        g(composerA7, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA7, function5, b.f6133a);
                        q3.b(composerA7, function7, c.f6134a);
                        q3.b(composerA7, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA8 = q3.a(composerD);
                        g(composerA8, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA8, function7, e.f6136a);
                        q3.b(composerA8, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 384;
            function5 = function2;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function3;
                    if (composerD.R(function6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6127a;
                        }
                        if (i13 != 0) {
                            function7 = f6127a;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                        dVar = (u3.d) composerD.p(g1.f());
                        tVar = (u3.t) composerD.p(g1.l());
                        c0VarI = composerD.i();
                        e0Var = (e0) composerD.p(p.c());
                        jVar = (g9.j) composerD.p(h9.b.c());
                        if (function5 != null) {
                            composerD.v(1313943160);
                            function0D2 = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0D2);
                            } else {
                                composerD.j();
                            }
                            Composer composerA9 = q3.a(composerD);
                            g(composerA9, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA9, function5, b.f6133a);
                            q3.b(composerA9, function7, c.f6134a);
                            q3.b(composerA9, function6, C0076d.f6135a);
                            composerD.l();
                            composerD.t();
                        } else {
                            composerD.v(1314800527);
                            function0D = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.G();
                            if (composerD.getInserting()) {
                                composerD.V(function0D);
                            } else {
                                composerD.j();
                            }
                            Composer composerA10 = q3.a(composerD);
                            g(composerA10, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA10, function7, e.f6136a);
                            q3.b(composerA10, function6, f.f6137a);
                            composerD.l();
                            composerD.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    function8 = function5;
                    function9 = function7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA11 = q3.a(composerD);
                        g(composerA11, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA11, function5, b.f6133a);
                        q3.b(composerA11, function7, c.f6134a);
                        q3.b(composerA11, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA12 = q3.a(composerD);
                        g(composerA12, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA12, function7, e.f6136a);
                        q3.b(composerA12, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 3072;
            function6 = function3;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA13 = q3.a(composerD);
                        g(composerA13, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA13, function5, b.f6133a);
                        q3.b(composerA13, function7, c.f6134a);
                        q3.b(composerA13, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA14 = q3.a(composerD);
                        g(composerA14, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA14, function7, e.f6136a);
                        q3.b(composerA14, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6127a;
                }
                if (i13 != 0) {
                    function7 = f6127a;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                dVar = (u3.d) composerD.p(g1.f());
                tVar = (u3.t) composerD.p(g1.l());
                c0VarI = composerD.i();
                e0Var = (e0) composerD.p(p.c());
                jVar = (g9.j) composerD.p(h9.b.c());
                if (function5 != null) {
                    composerD.v(1313943160);
                    function0D2 = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0D2);
                    } else {
                        composerD.j();
                    }
                    Composer composerA15 = q3.a(composerD);
                    g(composerA15, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA15, function5, b.f6133a);
                    q3.b(composerA15, function7, c.f6134a);
                    q3.b(composerA15, function6, C0076d.f6135a);
                    composerD.l();
                    composerD.t();
                } else {
                    composerD.v(1314800527);
                    function0D = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.G();
                    if (composerD.getInserting()) {
                        composerD.V(function0D);
                    } else {
                        composerD.j();
                    }
                    Composer composerA16 = q3.a(composerD);
                    g(composerA16, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA16, function7, e.f6136a);
                    q3.b(composerA16, function6, f.f6137a);
                    composerD.l();
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function8 = function5;
            function9 = function7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function5 = function2;
                if (composerD.R(function5)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function3;
                    if (composerD.R(function6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (composerD.R(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6127a;
                        }
                        if (i13 != 0) {
                            function7 = f6127a;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                        dVar = (u3.d) composerD.p(g1.f());
                        tVar = (u3.t) composerD.p(g1.l());
                        c0VarI = composerD.i();
                        e0Var = (e0) composerD.p(p.c());
                        jVar = (g9.j) composerD.p(h9.b.c());
                        if (function5 != null) {
                            composerD.v(1313943160);
                            function0D2 = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0D2);
                            } else {
                                composerD.j();
                            }
                            Composer composerA17 = q3.a(composerD);
                            g(composerA17, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA17, function5, b.f6133a);
                            q3.b(composerA17, function7, c.f6134a);
                            q3.b(composerA17, function6, C0076d.f6135a);
                            composerD.l();
                            composerD.t();
                        } else {
                            composerD.v(1314800527);
                            function0D = d(function1, composerD, i8 & 14);
                            if (!(composerD.E() instanceof m2)) {
                                p008k1.g.d();
                            }
                            composerD.G();
                            if (composerD.getInserting()) {
                                composerD.V(function0D);
                            } else {
                                composerD.j();
                            }
                            Composer composerA18 = q3.a(composerD);
                            g(composerA18, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                            q3.b(composerA18, function7, e.f6136a);
                            q3.b(composerA18, function6, f.f6137a);
                            composerD.l();
                            composerD.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    function8 = function5;
                    function9 = function7;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA19 = q3.a(composerD);
                        g(composerA19, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA19, function5, b.f6133a);
                        q3.b(composerA19, function7, c.f6134a);
                        q3.b(composerA19, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA110 = q3.a(composerD);
                        g(composerA110, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA110, function7, e.f6136a);
                        q3.b(composerA110, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 3072;
            function6 = function3;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA111 = q3.a(composerD);
                        g(composerA111, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA111, function5, b.f6133a);
                        q3.b(composerA111, function7, c.f6134a);
                        q3.b(composerA111, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA112 = q3.a(composerD);
                        g(composerA112, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA112, function7, e.f6136a);
                        q3.b(composerA112, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6127a;
                }
                if (i13 != 0) {
                    function7 = f6127a;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                dVar = (u3.d) composerD.p(g1.f());
                tVar = (u3.t) composerD.p(g1.l());
                c0VarI = composerD.i();
                e0Var = (e0) composerD.p(p.c());
                jVar = (g9.j) composerD.p(h9.b.c());
                if (function5 != null) {
                    composerD.v(1313943160);
                    function0D2 = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0D2);
                    } else {
                        composerD.j();
                    }
                    Composer composerA113 = q3.a(composerD);
                    g(composerA113, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA113, function5, b.f6133a);
                    q3.b(composerA113, function7, c.f6134a);
                    q3.b(composerA113, function6, C0076d.f6135a);
                    composerD.l();
                    composerD.t();
                } else {
                    composerD.v(1314800527);
                    function0D = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.G();
                    if (composerD.getInserting()) {
                        composerD.V(function0D);
                    } else {
                        composerD.j();
                    }
                    Composer composerA114 = q3.a(composerD);
                    g(composerA114, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA114, function7, e.f6136a);
                    q3.b(composerA114, function6, f.f6137a);
                    composerD.l();
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function8 = function5;
            function9 = function7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 384;
        function5 = function2;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function6 = function3;
                if (composerD.R(function6)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (composerD.R(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6127a;
                    }
                    if (i13 != 0) {
                        function7 = f6127a;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                    dVar = (u3.d) composerD.p(g1.f());
                    tVar = (u3.t) composerD.p(g1.l());
                    c0VarI = composerD.i();
                    e0Var = (e0) composerD.p(p.c());
                    jVar = (g9.j) composerD.p(h9.b.c());
                    if (function5 != null) {
                        composerD.v(1313943160);
                        function0D2 = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0D2);
                        } else {
                            composerD.j();
                        }
                        Composer composerA115 = q3.a(composerD);
                        g(composerA115, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA115, function5, b.f6133a);
                        q3.b(composerA115, function7, c.f6134a);
                        q3.b(composerA115, function6, C0076d.f6135a);
                        composerD.l();
                        composerD.t();
                    } else {
                        composerD.v(1314800527);
                        function0D = d(function1, composerD, i8 & 14);
                        if (!(composerD.E() instanceof m2)) {
                            p008k1.g.d();
                        }
                        composerD.G();
                        if (composerD.getInserting()) {
                            composerD.V(function0D);
                        } else {
                            composerD.j();
                        }
                        Composer composerA116 = q3.a(composerD);
                        g(composerA116, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                        q3.b(composerA116, function7, e.f6136a);
                        q3.b(composerA116, function6, f.f6137a);
                        composerD.l();
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function8 = function5;
                function9 = function7;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6127a;
                }
                if (i13 != 0) {
                    function7 = f6127a;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                dVar = (u3.d) composerD.p(g1.f());
                tVar = (u3.t) composerD.p(g1.l());
                c0VarI = composerD.i();
                e0Var = (e0) composerD.p(p.c());
                jVar = (g9.j) composerD.p(h9.b.c());
                if (function5 != null) {
                    composerD.v(1313943160);
                    function0D2 = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0D2);
                    } else {
                        composerD.j();
                    }
                    Composer composerA117 = q3.a(composerD);
                    g(composerA117, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA117, function5, b.f6133a);
                    q3.b(composerA117, function7, c.f6134a);
                    q3.b(composerA117, function6, C0076d.f6135a);
                    composerD.l();
                    composerD.t();
                } else {
                    composerD.v(1314800527);
                    function0D = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.G();
                    if (composerD.getInserting()) {
                        composerD.V(function0D);
                    } else {
                        composerD.j();
                    }
                    Composer composerA118 = q3.a(composerD);
                    g(composerA118, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA118, function7, e.f6136a);
                    q3.b(composerA118, function6, f.f6137a);
                    composerD.l();
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function8 = function5;
            function9 = function7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 3072;
        function6 = function3;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                function7 = function4;
                if (composerD.R(function7)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6127a;
                }
                if (i13 != 0) {
                    function7 = f6127a;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
                dVar = (u3.d) composerD.p(g1.f());
                tVar = (u3.t) composerD.p(g1.l());
                c0VarI = composerD.i();
                e0Var = (e0) composerD.p(p.c());
                jVar = (g9.j) composerD.p(h9.b.c());
                if (function5 != null) {
                    composerD.v(1313943160);
                    function0D2 = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0D2);
                    } else {
                        composerD.j();
                    }
                    Composer composerA119 = q3.a(composerD);
                    g(composerA119, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA119, function5, b.f6133a);
                    q3.b(composerA119, function7, c.f6134a);
                    q3.b(composerA119, function6, C0076d.f6135a);
                    composerD.l();
                    composerD.t();
                } else {
                    composerD.v(1314800527);
                    function0D = d(function1, composerD, i8 & 14);
                    if (!(composerD.E() instanceof m2)) {
                        p008k1.g.d();
                    }
                    composerD.G();
                    if (composerD.getInserting()) {
                        composerD.V(function0D);
                    } else {
                        composerD.j();
                    }
                    Composer composerA1110 = q3.a(composerD);
                    g(composerA1110, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                    q3.b(composerA1110, function7, e.f6136a);
                    q3.b(composerA1110, function6, f.f6137a);
                    composerD.l();
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function8 = function5;
            function9 = function7;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 24576;
        function7 = function4;
        if ((i8 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i15 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function5 = null;
            }
            if (i11 != 0) {
                function6 = f6127a;
            }
            if (i13 != 0) {
                function7 = f6127a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
            }
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            modifierE = androidx.compose.ui.c.e(composerD, androidx.compose.ui.viewinterop.e.e(modifier3));
            dVar = (u3.d) composerD.p(g1.f());
            tVar = (u3.t) composerD.p(g1.l());
            c0VarI = composerD.i();
            e0Var = (e0) composerD.p(p.c());
            jVar = (g9.j) composerD.p(h9.b.c());
            if (function5 != null) {
                composerD.v(1313943160);
                function0D2 = d(function1, composerD, i8 & 14);
                if (!(composerD.E() instanceof m2)) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0D2);
                } else {
                    composerD.j();
                }
                Composer composerA1111 = q3.a(composerD);
                g(composerA1111, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                q3.b(composerA1111, function5, b.f6133a);
                q3.b(composerA1111, function7, c.f6134a);
                q3.b(composerA1111, function6, C0076d.f6135a);
                composerD.l();
                composerD.t();
            } else {
                composerD.v(1314800527);
                function0D = d(function1, composerD, i8 & 14);
                if (!(composerD.E() instanceof m2)) {
                    p008k1.g.d();
                }
                composerD.G();
                if (composerD.getInserting()) {
                    composerD.V(function0D);
                } else {
                    composerD.j();
                }
                Composer composerA1112 = q3.a(composerD);
                g(composerA1112, modifierE, iHashCode, dVar, e0Var, jVar, tVar, c0VarI);
                q3.b(composerA1112, function7, e.f6136a);
                q3.b(composerA1112, function6, f.f6137a);
                composerD.l();
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        function8 = function5;
        function9 = function7;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new g(function1, modifier3, function8, function6, function9, i6, i7));
        }
    }

    private static final <T extends View> Function0<j0> d(Function1<? super Context, ? extends T> function1, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2030558801, i6, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)");
        }
        int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        t tVarE = p008k1.g.e(composer, 0);
        u1.t tVar = (u1.t) composer.p(w.g());
        View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
        boolean zR = composer.R(context) | ((((i6 & 14) ^ 6) > 4 && composer.changed(function1)) || (i6 & 6) == 4) | composer.R(tVarE) | composer.R(tVar) | composer.z(iHashCode) | composer.R(view);
        Object objO = composer.O();
        if (zR || objO == Composer.INSTANCE.a()) {
            Object iVar = new i(context, function1, tVarE, tVar, iHashCode, view);
            composer.I(iVar);
            objO = iVar;
        }
        Function0<j0> function0 = (Function0) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return function0;
    }

    public static final Function1<View, Unit> e() {
        return f6127a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final <T extends View> ViewFactoryHolder<T> f(j0 j0Var) throws KotlinNothingValueException {
        AndroidViewHolder interopViewFactoryHolder = j0Var.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder != null) {
            return (ViewFactoryHolder) interopViewFactoryHolder;
        }
        t2.a.c("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private static final <T extends View> void g(Composer composer, Modifier modifier, int i6, u3.d dVar, e0 e0Var, g9.j jVar, u3.t tVar, c0 c0Var) {
        w2.g.Companion companion = w2.g.INSTANCE;
        q3.b(composer, c0Var, companion.g());
        q3.b(composer, modifier, j.f6152a);
        q3.b(composer, dVar, k.f6153a);
        q3.b(composer, e0Var, l.f6154a);
        q3.b(composer, jVar, m.f6155a);
        q3.b(composer, tVar, n.f6156a);
        Function2<w2.g, Integer, Unit> function2B = companion.b();
        if (composer.getInserting() || !Intrinsics.areEqual(composer.O(), Integer.valueOf(i6))) {
            composer.I(Integer.valueOf(i6));
            composer.e(Integer.valueOf(i6), function2B);
        }
    }
}
