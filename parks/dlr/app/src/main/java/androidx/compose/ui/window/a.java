package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import p008n1.y;
import p008n1.z4;
import x2.c0;
import x2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/j;", "properties", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "c", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "currentContent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,705:1\n75#2:706\n75#2:707\n75#2:708\n1282#3,6:709\n1282#3,6:715\n1282#3,6:721\n1282#3,6:727\n1282#3,6:733\n1282#3,6:739\n80#4,6:745\n87#4,3:760\n90#4,2:769\n94#4:774\n391#5,9:751\n400#5,3:771\n4360#6,6:763\n85#7:775\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n*L\n201#1:706\n202#1:707\n203#1:708\n206#1:709,6\n208#1:715,6\n217#1:721,6\n219#1:727,6\n226#1:733,6\n667#1:739,6\n667#1:745,6\n667#1:760,3\n667#1:769,2\n667#1:774\n667#1:751,9\n667#1:771,3\n667#1:763,6\n205#1:775\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.ui.window.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1", f = "AndroidDialog.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0073a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f6286o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l f6287p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0073a(l lVar, Continuation<? super C0073a> continuation) {
            super(2, continuation);
            this.f6287p = lVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0073a(this.f6287p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f6286o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f6287p.show();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,705:1\n66#2,5:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n*L\n220#1:706,5\n*E\n"})
    static final class b extends Lambda implements Function1<w0, v0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ l f6288l;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/a$b$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n*L\n1#1,69:1\n221#2,3:70\n*E\n"})
        public static final class C0074a implements v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f6289a;

            public C0074a(l lVar) {
                this.f6289a = lVar;
            }

            @Override // p008n1.v0
            public void dispose() {
                this.f6289a.dismiss();
                this.f6289a.g();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(1);
            this.f6288l = lVar;
        }

        public final v0 invoke(w0 w0Var) {
            return new C0074a(this.f6288l);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ l f6290l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6291p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f6292q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x3.t f6293r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l lVar, Function0<Unit> function0, j jVar, x3.t tVar) {
            super(0);
            this.f6290l = lVar;
            this.f6291p = function0;
            this.f6292q = jVar;
            this.f6293r = tVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m51invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m51invoke() throws NoWhenBranchMatchedException {
            this.f6290l.k(this.f6291p, this.f6292q, this.f6293r);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6294l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f6295p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6296q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f6297r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f6298s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<Unit> function0, j jVar, Function2<? super p008n1.m, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6294l = function0;
            this.f6295p = jVar;
            this.f6296q = function2;
            this.f6297r = i6;
            this.f6298s = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            a.a(this.f6294l, this.f6295p, this.f6296q, mVar, b3.a(this.f6297r | 1), this.f6298s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,705:1\n1282#2,6:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n*L\n212#1:706,6\n*E\n"})
    static final class e extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v4<Function2<p008n1.m, Integer, Unit>> f6299l;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$e$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg3/g0;", "", "invoke", "(Lg3/g0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class C0075a extends Lambda implements Function1<g0, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0075a f6300l = new C0075a();

            C0075a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(g0 g0Var) {
                d0.j(g0Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
            super(2);
            this.f6299l = v4Var;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(346960332, i6, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:211)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = C0075a.f6300l;
                mVar.G(objN);
            }
            a.c(u.f(companion, false, (Function1) objN, 1, null), a.b(this.f6299l), mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f6301l = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,705:1\n151#2,2:706\n35#2,5:708\n153#2:713\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n*L\n671#1:706,2\n671#1:708,5\n671#1:713\n*E\n"})
    static final class g implements x2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f6302a = new g();

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$g$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,705:1\n35#2,5:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n*L\n681#1:706,5\n*E\n"})
        static final class C0076a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ List<v> f6303l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0076a(List<? extends v> list) {
                super(1);
                this.f6303l = list;
            }

            public final void a(v.a aVar) {
                List<v> list = this.f6303l;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    v.a.Q(aVar, list.get(i6), 0, 0, 0.0f, 4, null);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        g() {
        }

        @Override // x2.d0
        public final e0 c(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iN = 0;
            int iM = 0;
            for (int i6 = 0; i6 < size; i6++) {
                v vVarU0 = list.get(i6).u0(j6);
                iN = Math.max(iN, vVarU0.getWidth());
                iM = Math.max(iM, vVarU0.getHeight());
                arrayList.add(vVarU0);
            }
            if (list.isEmpty()) {
                iN = x3.b.n(j6);
                iM = x3.b.m(j6);
            }
            return androidx.compose.ui.layout.m.s1(mVar, iN, iM, null, new C0076a(arrayList), 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f6304l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6305p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f6306q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f6307r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(androidx.compose.ui.e eVar, Function2<? super p008n1.m, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6304l = eVar;
            this.f6305p = function2;
            this.f6306q = i6;
            this.f6307r = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            a.c(this.f6304l, this.f6305p, mVar, b3.a(this.f6306q | 1), this.f6307r);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Code duplicated, block: B:72:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:81:0x0187  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void a(@NotNull Function0<Unit> function0, @Nullable j jVar, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        j jVar2;
        int i9;
        int i10;
        boolean z5;
        j jVar3;
        w3 w3VarC;
        View view;
        x3.d dVar;
        x3.t tVar;
        y yVarE;
        v4 v4VarO;
        Object objN;
        p008n1.m.Companion companion;
        UUID uuid;
        boolean zChanged;
        Object objN2;
        l lVar;
        boolean zP;
        Object objN3;
        boolean zP2;
        Object objN4;
        boolean z6;
        boolean zW;
        Object objN5;
        p008n1.m mVarA = mVar.A(826668973);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                jVar2 = jVar;
                i8 |= mVarA.changed(jVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA.P(function2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i8;
            if ((i10 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i10 & 1)) {
                if (i11 != 0) {
                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    jVar3 = jVar2;
                }
                if (w.P()) {
                    w.Y(826668973, i10, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:199)");
                }
                view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                dVar = (x3.d) mVarA.l(g1.f());
                tVar = (x3.t) mVarA.l(g1.l());
                yVarE = p008n1.h.e(mVarA, 0);
                v4VarO = j4.o(function2, mVarA, (i10 >> 6) & 14);
                Object[] objArr = new Object[0];
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = f.f6301l;
                    mVarA.G(objN);
                }
                uuid = (UUID) x1.h.g(objArr, (Function0) objN, mVarA, 48);
                zChanged = mVarA.changed(view) | mVarA.changed(dVar);
                objN2 = mVarA.N();
                if (zChanged || objN2 == companion.a()) {
                    l lVar2 = new l(function0, jVar3, view, tVar, dVar, uuid);
                    lVar2.h(yVarE, v1.v.c(346960332, true, new e(v4VarO)));
                    mVarA.G(lVar2);
                    objN2 = lVar2;
                }
                lVar = (l) objN2;
                Unit unit = Unit.INSTANCE;
                zP = mVarA.P(lVar);
                objN3 = mVarA.N();
                if (zP || objN3 == companion.a()) {
                    objN3 = new C0073a(lVar, null);
                    mVarA.G(objN3);
                }
                p008n1.Function0.g(unit, (Function2) objN3, mVarA, 6);
                zP2 = mVarA.P(lVar);
                objN4 = mVarA.N();
                if (zP2 || objN4 == companion.a()) {
                    objN4 = new b(lVar);
                    mVarA.G(objN4);
                }
                p008n1.Function0.c(lVar, (Function1) objN4, mVarA, 0);
                boolean zP3 = mVarA.P(lVar);
                if ((i10 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zW = zP3 | z6 | ((i10 & 112) == 32) | mVarA.w(tVar.ordinal());
                objN5 = mVarA.N();
                if (zW || objN5 == companion.a()) {
                    objN5 = new c(lVar, function0, jVar3, tVar);
                    mVarA.G(objN5);
                }
                p008n1.Function0.i((Function0) objN5, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new d(function0, jVar3, function2, i6, i7));
            }
        }
        i8 |= 48;
        jVar2 = jVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA.P(function2)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i8;
        if ((i10 & 147) != 146) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i10 & 1)) {
            if (i11 != 0) {
                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                jVar3 = jVar2;
            }
            if (w.P()) {
                w.Y(826668973, i10, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:199)");
            }
            view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
            dVar = (x3.d) mVarA.l(g1.f());
            tVar = (x3.t) mVarA.l(g1.l());
            yVarE = p008n1.h.e(mVarA, 0);
            v4VarO = j4.o(function2, mVarA, (i10 >> 6) & 14);
            Object[] objArr2 = new Object[0];
            objN = mVarA.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = f.f6301l;
                mVarA.G(objN);
            }
            uuid = (UUID) x1.h.g(objArr2, (Function0) objN, mVarA, 48);
            zChanged = mVarA.changed(view) | mVarA.changed(dVar);
            objN2 = mVarA.N();
            if (zChanged) {
                l lVar3 = new l(function0, jVar3, view, tVar, dVar, uuid);
                lVar3.h(yVarE, v1.v.c(346960332, true, new e(v4VarO)));
                mVarA.G(lVar3);
                objN2 = lVar3;
            } else {
                l lVar4 = new l(function0, jVar3, view, tVar, dVar, uuid);
                lVar4.h(yVarE, v1.v.c(346960332, true, new e(v4VarO)));
                mVarA.G(lVar4);
                objN2 = lVar4;
            }
            lVar = (l) objN2;
            Unit unit2 = Unit.INSTANCE;
            zP = mVarA.P(lVar);
            objN3 = mVarA.N();
            if (zP) {
                objN3 = new C0073a(lVar, null);
                mVarA.G(objN3);
            } else {
                objN3 = new C0073a(lVar, null);
                mVarA.G(objN3);
            }
            p008n1.Function0.g(unit2, (Function2) objN3, mVarA, 6);
            zP2 = mVarA.P(lVar);
            objN4 = mVarA.N();
            if (zP2) {
                objN4 = new b(lVar);
                mVarA.G(objN4);
            } else {
                objN4 = new b(lVar);
                mVarA.G(objN4);
            }
            p008n1.Function0.c(lVar, (Function1) objN4, mVarA, 0);
            boolean zP4 = mVarA.P(lVar);
            if ((i10 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zW = zP4 | z6 | ((i10 & 112) == 32) | mVarA.w(tVar.ordinal());
            objN5 = mVarA.N();
            if (zW) {
                objN5 = new c(lVar, function0, jVar3, tVar);
                mVarA.G(objN5);
            } else {
                objN5 = new c(lVar, function0, jVar3, tVar);
                mVarA.G(objN5);
            }
            p008n1.Function0.i((Function0) objN5, mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            jVar3 = jVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new d(function0, jVar3, function2, i6, i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<p008n1.m, Integer, Unit> b(v4<? extends Function2<? super p008n1.m, ? super Integer, Unit>> v4Var) {
        return v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(androidx.compose.ui.e eVar, Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, int i6, int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(1090521195);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (w.P()) {
                w.Y(1090521195, i8, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:665)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = g.f6302a;
                mVarA.G(objN);
            }
            x2.d0 d0Var = (x2.d0) objN;
            int i10 = ((i8 >> 3) & 14) | 384 | ((i8 << 3) & 112);
            int iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            int i11 = ((i10 << 6) & 896) | 6;
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            function2.invoke(mVarA, Integer.valueOf((i11 >> 6) & 14));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new h(eVar, function2, i6, i7));
        }
    }
}
