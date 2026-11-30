package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.lifecycle.e0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.i0;
import p008n1.w;
import p008n1.w3;
import p008n1.y;
import p008n1.z4;
import w5.s;
import x1.t;
import z2.j0;
import z2.m2;
import z2.r1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\b%8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroid/view/View;", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Landroidx/compose/ui/e;", "modifier", "", "update", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "onReset", "onRelease", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Lkotlin/Function0;", "Lz2/j0;", "d", "(Lkotlin/jvm/functions/Function1;Ln1/m;I)Lkotlin/jvm/functions/Function0;", "Ln1/z4;", "", "compositeKeyHash", "Lx3/d;", "density", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Ln9/j;", "savedStateRegistryOwner", "Lx3/t;", "layoutDirection", "Ln1/i0;", "compositionLocalMap", "g", "(Ln1/m;Landroidx/compose/ui/e;ILx3/d;Landroidx/lifecycle/e0;Ln9/j;Lx3/t;Ln1/i0;)V", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "f", "(Lz2/j0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "NoOpUpdate", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,392:1\n75#2:393\n75#2:394\n75#2:395\n75#2:396\n75#2:419\n75#2:420\n75#2:421\n316#3,11:397\n282#3,11:408\n1282#4,6:422\n4360#5,6:428\n91#6,5:434\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n203#1:393\n204#1:394\n211#1:395\n212#1:396\n255#1:419\n257#1:420\n258#1:421\n215#1:397,11\n233#1:408,11\n260#1:422,6\n294#1:428,6\n300#1:434,5\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function1<View, Unit> f6206a = h.f6224l;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6207l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f6208p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6209q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f6210r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f6211s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Context, ? extends T> function1, androidx.compose.ui.e eVar, Function1<? super T, Unit> function2, int i6, int i7) {
            super(2);
            this.f6207l = function1;
            this.f6208p = eVar;
            this.f6209q = function2;
            this.f6210r = i6;
            this.f6211s = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            o.b(this.f6207l, this.f6208p, this.f6209q, mVar, b3.a(this.f6210r | 1), this.f6211s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lz2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f6212l = new b();

        b() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            o.f(j0Var).setResetBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lz2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f6213l = new c();

        c() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            o.f(j0Var).setUpdateBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lz2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class d<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f6214l = new d();

        d() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            o.f(j0Var).setReleaseBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lz2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class e<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f6215l = new e();

        e() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            o.f(j0Var).setUpdateBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Lz2/j0;", "Lkotlin/Function1;", "", "it", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
    static final class f<T> extends Lambda implements Function2<j0, Function1<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f6216l = new f();

        f() {
            super(2);
        }

        public final void a(j0 j0Var, Function1<? super T, Unit> function1) {
            o.f(j0Var).setReleaseBlock(function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6217l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f6218p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6219q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6220r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f6221s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f6222t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f6223u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Context, ? extends T> function1, androidx.compose.ui.e eVar, Function1<? super T, Unit> function2, Function1<? super T, Unit> function3, Function1<? super T, Unit> function4, int i6, int i7) {
            super(2);
            this.f6217l = function1;
            this.f6218p = eVar;
            this.f6219q = function2;
            this.f6220r = function3;
            this.f6221s = function4;
            this.f6222t = i6;
            this.f6223u = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            o.a(this.f6217l, this.f6218p, this.f6219q, this.f6220r, this.f6221s, mVar, b3.a(this.f6222t | 1), this.f6223u);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "", "a", "(Landroid/view/View;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f6224l = new h();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz2/j0;", "f", "()Lz2/j0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function0<j0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Context f6225l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<Context, T> f6226p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ y f6227q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ t f6228r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f6229s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ View f6230t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Context context, Function1<? super Context, ? extends T> function1, y yVar, t tVar, int i6, View view) {
            super(0);
            this.f6225l = context;
            this.f6226p = function1;
            this.f6227q = yVar;
            this.f6228r = tVar;
            this.f6229s = i6;
            this.f6230t = view;
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final j0 invoke() {
            Context context = this.f6225l;
            Function1<Context, T> function1 = this.f6226p;
            y yVar = this.f6227q;
            t tVar = this.f6228r;
            int i6 = this.f6229s;
            KeyEvent.Callback callback = this.f6230t;
            Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new ViewFactoryHolder(context, function1, yVar, tVar, i6, (r1) callback).getLayoutNode();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Landroidx/compose/ui/e;", "it", "", "a", "(Lz2/j0;Landroidx/compose/ui/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function2<j0, androidx.compose.ui.e, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final j f6231l = new j();

        j() {
            super(2);
        }

        public final void a(j0 j0Var, androidx.compose.ui.e eVar) {
            o.f(j0Var).setModifier(eVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (androidx.compose.ui.e) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Lx3/d;", "it", "", "a", "(Lz2/j0;Lx3/d;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function2<j0, x3.d, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final k f6232l = new k();

        k() {
            super(2);
        }

        public final void a(j0 j0Var, x3.d dVar) {
            o.f(j0Var).setDensity(dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (x3.d) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Landroidx/lifecycle/e0;", "it", "", "a", "(Lz2/j0;Landroidx/lifecycle/e0;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends Lambda implements Function2<j0, e0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final l f6233l = new l();

        l() {
            super(2);
        }

        public final void a(j0 j0Var, e0 e0Var) {
            o.f(j0Var).setLifecycleOwner(e0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (e0) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Ln9/j;", "it", "", "a", "(Lz2/j0;Ln9/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function2<j0, n9.j, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final m f6234l = new m();

        m() {
            super(2);
        }

        public final void a(j0 j0Var, n9.j jVar) {
            o.f(j0Var).setSavedStateRegistryOwner(jVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((j0) obj, (n9.j) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Lx3/t;", "it", "", "a", "(Lz2/j0;Lx3/t;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function2<j0, x3.t, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final n f6235l = new n();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f6236a;

            static {
                int[] iArr = new int[x3.t.values().length];
                try {
                    iArr[x3.t.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[x3.t.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6236a = iArr;
            }
        }

        n() {
            super(2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(j0 j0Var, x3.t tVar) throws NoWhenBranchMatchedException, KotlinNothingValueException {
            ViewFactoryHolder viewFactoryHolderF = o.f(j0Var);
            int i6 = a.f6236a[tVar.ordinal()];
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
            a((j0) obj, (x3.t) obj2);
            return Unit.INSTANCE;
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
    public static final <T extends View> void a(@NotNull Function1<? super Context, ? extends T> function1, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super T, Unit> function2, @Nullable Function1<? super T, Unit> function3, @Nullable Function1<? super T, Unit> function4, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        Function1<? super T, Unit> function5;
        int i10;
        int i11;
        Function1<? super T, Unit> function6;
        int i12;
        int i13;
        Function1<? super T, Unit> function7;
        int i14;
        boolean z5;
        androidx.compose.ui.e eVar3;
        Function1<? super T, Unit> function8;
        Function1<? super T, Unit> function9;
        w3 w3VarC;
        int iHashCode;
        androidx.compose.ui.e eVarE;
        x3.d dVar;
        x3.t tVar;
        i0 i0VarF;
        e0 e0Var;
        n9.j jVar;
        Function0<j0> function0D;
        Function0<j0> function0D2;
        p008n1.m mVarA = mVar.A(-180024211);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function1) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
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
                        if (mVarA.P(function6)) {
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
                            if (mVarA.P(function7)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i8 & 9363) != 9362) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i15 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i9 != 0) {
                                function5 = null;
                            }
                            if (i11 != 0) {
                                function6 = f6206a;
                            }
                            if (i13 != 0) {
                                function7 = f6206a;
                            }
                            if (w.P()) {
                                w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                            }
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                            eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                            dVar = (x3.d) mVarA.l(g1.f());
                            tVar = (x3.t) mVarA.l(g1.l());
                            i0VarF = mVarA.f();
                            e0Var = (e0) mVarA.l(s.c());
                            jVar = (n9.j) mVarA.l(o9.b.c());
                            if (function5 != null) {
                                mVarA.s(1313943160);
                                function0D2 = d(function1, mVarA, i8 & 14);
                                if (!(mVarA.B() instanceof m2)) {
                                    p008n1.h.d();
                                }
                                mVarA.k();
                                if (mVarA.getInserting()) {
                                    mVarA.T(function0D2);
                                } else {
                                    mVarA.g();
                                }
                                p008n1.m mVarA2 = z4.a(mVarA);
                                g(mVarA2, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                                z4.b(mVarA2, function5, b.f6212l);
                                z4.b(mVarA2, function7, c.f6213l);
                                z4.b(mVarA2, function6, d.f6214l);
                                mVarA.i();
                                mVarA.q();
                            } else {
                                mVarA.s(1314800527);
                                function0D = d(function1, mVarA, i8 & 14);
                                if (!(mVarA.B() instanceof m2)) {
                                    p008n1.h.d();
                                }
                                mVarA.D();
                                if (mVarA.getInserting()) {
                                    mVarA.T(function0D);
                                } else {
                                    mVarA.g();
                                }
                                p008n1.m mVarA3 = z4.a(mVarA);
                                g(mVarA3, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                                z4.b(mVarA3, function7, e.f6215l);
                                z4.b(mVarA3, function6, f.f6216l);
                                mVarA.i();
                                mVarA.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        function9 = function7;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    function7 = function4;
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6206a;
                        }
                        if (i13 != 0) {
                            function7 = f6206a;
                        }
                        if (w.P()) {
                            w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                        eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                        dVar = (x3.d) mVarA.l(g1.f());
                        tVar = (x3.t) mVarA.l(g1.l());
                        i0VarF = mVarA.f();
                        e0Var = (e0) mVarA.l(s.c());
                        jVar = (n9.j) mVarA.l(o9.b.c());
                        if (function5 != null) {
                            mVarA.s(1313943160);
                            function0D2 = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.k();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D2);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA4 = z4.a(mVarA);
                            g(mVarA4, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA4, function5, b.f6212l);
                            z4.b(mVarA4, function7, c.f6213l);
                            z4.b(mVarA4, function6, d.f6214l);
                            mVarA.i();
                            mVarA.q();
                        } else {
                            mVarA.s(1314800527);
                            function0D = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.D();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA5 = z4.a(mVarA);
                            g(mVarA5, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA5, function7, e.f6215l);
                            z4.b(mVarA5, function6, f.f6216l);
                            mVarA.i();
                            mVarA.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    function9 = function7;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 3072;
                function6 = function3;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function7 = function4;
                        if (mVarA.P(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6206a;
                        }
                        if (i13 != 0) {
                            function7 = f6206a;
                        }
                        if (w.P()) {
                            w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                        eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                        dVar = (x3.d) mVarA.l(g1.f());
                        tVar = (x3.t) mVarA.l(g1.l());
                        i0VarF = mVarA.f();
                        e0Var = (e0) mVarA.l(s.c());
                        jVar = (n9.j) mVarA.l(o9.b.c());
                        if (function5 != null) {
                            mVarA.s(1313943160);
                            function0D2 = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.k();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D2);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA6 = z4.a(mVarA);
                            g(mVarA6, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA6, function5, b.f6212l);
                            z4.b(mVarA6, function7, c.f6213l);
                            z4.b(mVarA6, function6, d.f6214l);
                            mVarA.i();
                            mVarA.q();
                        } else {
                            mVarA.s(1314800527);
                            function0D = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.D();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA7 = z4.a(mVarA);
                            g(mVarA7, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA7, function7, e.f6215l);
                            z4.b(mVarA7, function6, f.f6216l);
                            mVarA.i();
                            mVarA.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    function9 = function7;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA8 = z4.a(mVarA);
                        g(mVarA8, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA8, function5, b.f6212l);
                        z4.b(mVarA8, function7, c.f6213l);
                        z4.b(mVarA8, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA9 = z4.a(mVarA);
                        g(mVarA9, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA9, function7, e.f6215l);
                        z4.b(mVarA9, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 384;
            function5 = function2;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function3;
                    if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6206a;
                        }
                        if (i13 != 0) {
                            function7 = f6206a;
                        }
                        if (w.P()) {
                            w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                        eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                        dVar = (x3.d) mVarA.l(g1.f());
                        tVar = (x3.t) mVarA.l(g1.l());
                        i0VarF = mVarA.f();
                        e0Var = (e0) mVarA.l(s.c());
                        jVar = (n9.j) mVarA.l(o9.b.c());
                        if (function5 != null) {
                            mVarA.s(1313943160);
                            function0D2 = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.k();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D2);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA10 = z4.a(mVarA);
                            g(mVarA10, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA10, function5, b.f6212l);
                            z4.b(mVarA10, function7, c.f6213l);
                            z4.b(mVarA10, function6, d.f6214l);
                            mVarA.i();
                            mVarA.q();
                        } else {
                            mVarA.s(1314800527);
                            function0D = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.D();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA11 = z4.a(mVarA);
                            g(mVarA11, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA11, function7, e.f6215l);
                            z4.b(mVarA11, function6, f.f6216l);
                            mVarA.i();
                            mVarA.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    function9 = function7;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA12 = z4.a(mVarA);
                        g(mVarA12, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA12, function5, b.f6212l);
                        z4.b(mVarA12, function7, c.f6213l);
                        z4.b(mVarA12, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA13 = z4.a(mVarA);
                        g(mVarA13, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA13, function7, e.f6215l);
                        z4.b(mVarA13, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 3072;
            function6 = function3;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA14 = z4.a(mVarA);
                        g(mVarA14, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA14, function5, b.f6212l);
                        z4.b(mVarA14, function7, c.f6213l);
                        z4.b(mVarA14, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA15 = z4.a(mVarA);
                        g(mVarA15, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA15, function7, e.f6215l);
                        z4.b(mVarA15, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6206a;
                }
                if (i13 != 0) {
                    function7 = f6206a;
                }
                if (w.P()) {
                    w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                dVar = (x3.d) mVarA.l(g1.f());
                tVar = (x3.t) mVarA.l(g1.l());
                i0VarF = mVarA.f();
                e0Var = (e0) mVarA.l(s.c());
                jVar = (n9.j) mVarA.l(o9.b.c());
                if (function5 != null) {
                    mVarA.s(1313943160);
                    function0D2 = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D2);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA16 = z4.a(mVarA);
                    g(mVarA16, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA16, function5, b.f6212l);
                    z4.b(mVarA16, function7, c.f6213l);
                    z4.b(mVarA16, function6, d.f6214l);
                    mVarA.i();
                    mVarA.q();
                } else {
                    mVarA.s(1314800527);
                    function0D = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.D();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA17 = z4.a(mVarA);
                    g(mVarA17, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA17, function7, e.f6215l);
                    z4.b(mVarA17, function6, f.f6216l);
                    mVarA.i();
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            function8 = function5;
            function9 = function7;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function5 = function2;
                if (mVarA.P(function5)) {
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
                    if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = f6206a;
                        }
                        if (i13 != 0) {
                            function7 = f6206a;
                        }
                        if (w.P()) {
                            w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                        }
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                        eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                        dVar = (x3.d) mVarA.l(g1.f());
                        tVar = (x3.t) mVarA.l(g1.l());
                        i0VarF = mVarA.f();
                        e0Var = (e0) mVarA.l(s.c());
                        jVar = (n9.j) mVarA.l(o9.b.c());
                        if (function5 != null) {
                            mVarA.s(1313943160);
                            function0D2 = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.k();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D2);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA18 = z4.a(mVarA);
                            g(mVarA18, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA18, function5, b.f6212l);
                            z4.b(mVarA18, function7, c.f6213l);
                            z4.b(mVarA18, function6, d.f6214l);
                            mVarA.i();
                            mVarA.q();
                        } else {
                            mVarA.s(1314800527);
                            function0D = d(function1, mVarA, i8 & 14);
                            if (!(mVarA.B() instanceof m2)) {
                                p008n1.h.d();
                            }
                            mVarA.D();
                            if (mVarA.getInserting()) {
                                mVarA.T(function0D);
                            } else {
                                mVarA.g();
                            }
                            p008n1.m mVarA19 = z4.a(mVarA);
                            g(mVarA19, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                            z4.b(mVarA19, function7, e.f6215l);
                            z4.b(mVarA19, function6, f.f6216l);
                            mVarA.i();
                            mVarA.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    function9 = function7;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                    }
                }
                i8 |= 24576;
                function7 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA110 = z4.a(mVarA);
                        g(mVarA110, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA110, function5, b.f6212l);
                        z4.b(mVarA110, function7, c.f6213l);
                        z4.b(mVarA110, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA111 = z4.a(mVarA);
                        g(mVarA111, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA111, function7, e.f6215l);
                        z4.b(mVarA111, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 3072;
            function6 = function3;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA112 = z4.a(mVarA);
                        g(mVarA112, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA112, function5, b.f6212l);
                        z4.b(mVarA112, function7, c.f6213l);
                        z4.b(mVarA112, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA113 = z4.a(mVarA);
                        g(mVarA113, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA113, function7, e.f6215l);
                        z4.b(mVarA113, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6206a;
                }
                if (i13 != 0) {
                    function7 = f6206a;
                }
                if (w.P()) {
                    w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                dVar = (x3.d) mVarA.l(g1.f());
                tVar = (x3.t) mVarA.l(g1.l());
                i0VarF = mVarA.f();
                e0Var = (e0) mVarA.l(s.c());
                jVar = (n9.j) mVarA.l(o9.b.c());
                if (function5 != null) {
                    mVarA.s(1313943160);
                    function0D2 = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D2);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA114 = z4.a(mVarA);
                    g(mVarA114, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA114, function5, b.f6212l);
                    z4.b(mVarA114, function7, c.f6213l);
                    z4.b(mVarA114, function6, d.f6214l);
                    mVarA.i();
                    mVarA.q();
                } else {
                    mVarA.s(1314800527);
                    function0D = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.D();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA115 = z4.a(mVarA);
                    g(mVarA115, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA115, function7, e.f6215l);
                    z4.b(mVarA115, function6, f.f6216l);
                    mVarA.i();
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            function8 = function5;
            function9 = function7;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 384;
        function5 = function2;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function6 = function3;
                if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = f6206a;
                    }
                    if (i13 != 0) {
                        function7 = f6206a;
                    }
                    if (w.P()) {
                        w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                    }
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                    eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                    dVar = (x3.d) mVarA.l(g1.f());
                    tVar = (x3.t) mVarA.l(g1.l());
                    i0VarF = mVarA.f();
                    e0Var = (e0) mVarA.l(s.c());
                    jVar = (n9.j) mVarA.l(o9.b.c());
                    if (function5 != null) {
                        mVarA.s(1313943160);
                        function0D2 = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D2);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA116 = z4.a(mVarA);
                        g(mVarA116, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA116, function5, b.f6212l);
                        z4.b(mVarA116, function7, c.f6213l);
                        z4.b(mVarA116, function6, d.f6214l);
                        mVarA.i();
                        mVarA.q();
                    } else {
                        mVarA.s(1314800527);
                        function0D = d(function1, mVarA, i8 & 14);
                        if (!(mVarA.B() instanceof m2)) {
                            p008n1.h.d();
                        }
                        mVarA.D();
                        if (mVarA.getInserting()) {
                            mVarA.T(function0D);
                        } else {
                            mVarA.g();
                        }
                        p008n1.m mVarA117 = z4.a(mVarA);
                        g(mVarA117, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                        z4.b(mVarA117, function7, e.f6215l);
                        z4.b(mVarA117, function6, f.f6216l);
                        mVarA.i();
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                function8 = function5;
                function9 = function7;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
                }
            }
            i8 |= 24576;
            function7 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6206a;
                }
                if (i13 != 0) {
                    function7 = f6206a;
                }
                if (w.P()) {
                    w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                dVar = (x3.d) mVarA.l(g1.f());
                tVar = (x3.t) mVarA.l(g1.l());
                i0VarF = mVarA.f();
                e0Var = (e0) mVarA.l(s.c());
                jVar = (n9.j) mVarA.l(o9.b.c());
                if (function5 != null) {
                    mVarA.s(1313943160);
                    function0D2 = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D2);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA118 = z4.a(mVarA);
                    g(mVarA118, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA118, function5, b.f6212l);
                    z4.b(mVarA118, function7, c.f6213l);
                    z4.b(mVarA118, function6, d.f6214l);
                    mVarA.i();
                    mVarA.q();
                } else {
                    mVarA.s(1314800527);
                    function0D = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.D();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA119 = z4.a(mVarA);
                    g(mVarA119, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA119, function7, e.f6215l);
                    z4.b(mVarA119, function6, f.f6216l);
                    mVarA.i();
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            function8 = function5;
            function9 = function7;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 3072;
        function6 = function3;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                function7 = function4;
                if (mVarA.P(function7)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = f6206a;
                }
                if (i13 != 0) {
                    function7 = f6206a;
                }
                if (w.P()) {
                    w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
                }
                iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
                dVar = (x3.d) mVarA.l(g1.f());
                tVar = (x3.t) mVarA.l(g1.l());
                i0VarF = mVarA.f();
                e0Var = (e0) mVarA.l(s.c());
                jVar = (n9.j) mVarA.l(o9.b.c());
                if (function5 != null) {
                    mVarA.s(1313943160);
                    function0D2 = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D2);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA1110 = z4.a(mVarA);
                    g(mVarA1110, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA1110, function5, b.f6212l);
                    z4.b(mVarA1110, function7, c.f6213l);
                    z4.b(mVarA1110, function6, d.f6214l);
                    mVarA.i();
                    mVarA.q();
                } else {
                    mVarA.s(1314800527);
                    function0D = d(function1, mVarA, i8 & 14);
                    if (!(mVarA.B() instanceof m2)) {
                        p008n1.h.d();
                    }
                    mVarA.D();
                    if (mVarA.getInserting()) {
                        mVarA.T(function0D);
                    } else {
                        mVarA.g();
                    }
                    p008n1.m mVarA1111 = z4.a(mVarA);
                    g(mVarA1111, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                    z4.b(mVarA1111, function7, e.f6215l);
                    z4.b(mVarA1111, function6, f.f6216l);
                    mVarA.i();
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            function8 = function5;
            function9 = function7;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
            }
        }
        i8 |= 24576;
        function7 = function4;
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i15 != 0) {
                eVar3 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (i9 != 0) {
                function5 = null;
            }
            if (i11 != 0) {
                function6 = f6206a;
            }
            if (i13 != 0) {
                function7 = f6206a;
            }
            if (w.P()) {
                w.Y(-180024211, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)");
            }
            iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
            eVarE = androidx.compose.ui.c.e(mVarA, p.e(eVar3));
            dVar = (x3.d) mVarA.l(g1.f());
            tVar = (x3.t) mVarA.l(g1.l());
            i0VarF = mVarA.f();
            e0Var = (e0) mVarA.l(s.c());
            jVar = (n9.j) mVarA.l(o9.b.c());
            if (function5 != null) {
                mVarA.s(1313943160);
                function0D2 = d(function1, mVarA, i8 & 14);
                if (!(mVarA.B() instanceof m2)) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0D2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA1112 = z4.a(mVarA);
                g(mVarA1112, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                z4.b(mVarA1112, function5, b.f6212l);
                z4.b(mVarA1112, function7, c.f6213l);
                z4.b(mVarA1112, function6, d.f6214l);
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(1314800527);
                function0D = d(function1, mVarA, i8 & 14);
                if (!(mVarA.B() instanceof m2)) {
                    p008n1.h.d();
                }
                mVarA.D();
                if (mVarA.getInserting()) {
                    mVarA.T(function0D);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA1113 = z4.a(mVarA);
                g(mVarA1113, eVarE, iHashCode, dVar, e0Var, jVar, tVar, i0VarF);
                z4.b(mVarA1113, function7, e.f6215l);
                z4.b(mVarA1113, function6, f.f6216l);
                mVarA.i();
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        function8 = function5;
        function9 = function7;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new g(function1, eVar3, function8, function6, function9, i6, i7));
        }
    }

    public static final <T extends View> void b(@NotNull Function1<? super Context, ? extends T> function1, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super T, Unit> function2, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        Function1<? super T, Unit> function3;
        p008n1.m mVarA = mVar.A(-1783766393);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function1) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVar3 = eVar;
            Function1<? super T, Unit> function4 = i10 != 0 ? f6206a : function2;
            if (w.P()) {
                w.Y(-1783766393, i8, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)");
            }
            a(function1, eVar3, null, f6206a, function4, mVarA, (i8 & 14) | 3072 | (i8 & 112) | (57344 & (i8 << 6)), 4);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
            function3 = function4;
        } else {
            mVarA.n();
            eVar2 = eVar;
            function3 = function2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new a(function1, eVar2, function3, i6, i7));
        }
    }

    private static final <T extends View> Function0<j0> d(Function1<? super Context, ? extends T> function1, p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(2030558801, i6, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)");
        }
        int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
        Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        y yVarE = p008n1.h.e(mVar, 0);
        t tVar = (t) mVar.l(x1.w.g());
        View view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
        boolean zP = mVar.P(context) | ((((i6 & 14) ^ 6) > 4 && mVar.changed(function1)) || (i6 & 6) == 4) | mVar.P(yVarE) | mVar.P(tVar) | mVar.w(iHashCode) | mVar.P(view);
        Object objN = mVar.N();
        if (zP || objN == p008n1.m.INSTANCE.a()) {
            Object iVar = new i(context, function1, yVarE, tVar, iHashCode, view);
            mVar.G(iVar);
            objN = iVar;
        }
        Function0<j0> function0 = (Function0) objN;
        if (w.P()) {
            w.X();
        }
        return function0;
    }

    @NotNull
    public static final Function1<View, Unit> e() {
        return f6206a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final <T extends View> ViewFactoryHolder<T> f(j0 j0Var) throws KotlinNothingValueException {
        AndroidViewHolder interopViewFactoryHolder = j0Var.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder != null) {
            return (ViewFactoryHolder) interopViewFactoryHolder;
        }
        w2.a.c("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private static final <T extends View> void g(p008n1.m mVar, androidx.compose.ui.e eVar, int i6, x3.d dVar, e0 e0Var, n9.j jVar, x3.t tVar, i0 i0Var) {
        z2.g.Companion companion = z2.g.INSTANCE;
        z4.b(mVar, i0Var, companion.g());
        z4.b(mVar, eVar, j.f6231l);
        z4.b(mVar, dVar, k.f6232l);
        z4.b(mVar, e0Var, l.f6233l);
        z4.b(mVar, jVar, m.f6234l);
        z4.b(mVar, tVar, n.f6235l);
        Function2<z2.g, Integer, Unit> function2B = companion.b();
        if (mVar.getInserting() || !Intrinsics.areEqual(mVar.N(), Integer.valueOf(i6))) {
            mVar.G(Integer.valueOf(i6));
            mVar.c(Integer.valueOf(i6), function2B);
        }
    }
}
