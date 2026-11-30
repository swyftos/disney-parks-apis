package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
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
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import p008k1.q3;
import u2.c0;
import u2.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/j;", "properties", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "currentContent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,705:1\n75#2:706\n75#2:707\n75#2:708\n1282#3,6:709\n1282#3,6:715\n1282#3,6:721\n1282#3,6:727\n1282#3,6:733\n1282#3,6:739\n80#4,6:745\n87#4,3:760\n90#4,2:769\n94#4:774\n391#5,9:751\n400#5,3:771\n4360#6,6:763\n85#7:775\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n*L\n201#1:706\n202#1:707\n203#1:708\n206#1:709,6\n208#1:715,6\n217#1:721,6\n219#1:727,6\n226#1:733,6\n667#1:739,6\n667#1:745,6\n667#1:760,3\n667#1:769,2\n667#1:774\n667#1:751,9\n667#1:771,3\n667#1:763,6\n205#1:775\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.ui.window.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1", f = "AndroidDialog.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0077a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f6207j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l f6208k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0077a(l lVar, Continuation<? super C0077a> continuation) {
            super(2, continuation);
            this.f6208k = lVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0077a(this.f6208k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f6207j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f6208k.show();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,705:1\n66#2,5:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n*L\n220#1:706,5\n*E\n"})
    static final class b extends Lambda implements Function1<n0, m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f6209a;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/a$b$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$2$1\n*L\n1#1,69:1\n221#2,3:70\n*E\n"})
        public static final class C0078a implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f6210a;

            public C0078a(l lVar) {
                this.f6210a = lVar;
            }

            @Override // p008k1.m0
            public void dispose() {
                this.f6210a.dismiss();
                this.f6210a.m();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(1);
            this.f6209a = lVar;
        }

        public final m0 invoke(n0 n0Var) {
            return new C0078a(this.f6209a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f6211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f6213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u3.t f6214d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l lVar, Function0<Unit> function0, j jVar, u3.t tVar) {
            super(0);
            this.f6211a = lVar;
            this.f6212b = function0;
            this.f6213c = jVar;
            this.f6214d = tVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m47invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m47invoke() throws NoWhenBranchMatchedException {
            this.f6211a.q(this.f6212b, this.f6213c, this.f6214d);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f6215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f6216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f6217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6219e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function0<Unit> function0, j jVar, Function2<? super Composer, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6215a = function0;
            this.f6216b = jVar;
            this.f6217c = function2;
            this.f6218d = i6;
            this.f6219e = i7;
        }

        public final void a(Composer composer, int i6) {
            a.a(this.f6215a, this.f6216b, this.f6217c, composer, k2.a(this.f6218d | 1), this.f6219e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,705:1\n1282#2,6:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n*L\n212#1:706,6\n*E\n"})
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Function2<Composer, Integer, Unit>> f6220a;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$e$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld3/f0;", "", "invoke", "(Ld3/f0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class C0079a extends Lambda implements Function1<f0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0079a f6221a = new C0079a();

            C0079a() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(f0 f0Var) {
                d0.i(f0Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
            super(2);
            this.f6220a = n3Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(346960332, i6, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:211)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = C0079a.f6221a;
                composer.I(objO);
            }
            a.c(u.f(companion, false, (Function1) objO, 1, null), a.b(this.f6220a), composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f6222a = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,705:1\n151#2,2:706\n35#2,5:708\n153#2:713\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n*L\n671#1:706,2\n671#1:708,5\n671#1:713\n*E\n"})
    static final class g implements u2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f6223a = new g();

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$g$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,705:1\n35#2,5:706\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n*L\n681#1:706,5\n*E\n"})
        static final class C0080a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<v> f6224a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0080a(List<? extends v> list) {
                super(1);
                this.f6224a = list;
            }

            public final void a(v.a aVar) {
                List<v> list = this.f6224a;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    v.a.R(aVar, list.get(i6), 0, 0, 0.0f, 4, null);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        g() {
        }

        @Override // u2.d0
        public final e0 e(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iN = 0;
            int iM = 0;
            for (int i6 = 0; i6 < size; i6++) {
                v vVarN0 = list.get(i6).n0(j6);
                iN = Math.max(iN, vVarN0.getWidth());
                iM = Math.max(iM, vVarN0.getHeight());
                arrayList.add(vVarN0);
            }
            if (list.isEmpty()) {
                iN = u3.b.n(j6);
                iM = u3.b.m(j6);
            }
            return androidx.compose.ui.layout.m.q1(mVar, iN, iM, null, new C0080a(arrayList), 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f6225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f6226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6228d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, int i6, int i7) {
            super(2);
            this.f6225a = modifier;
            this.f6226b = function2;
            this.f6227c = i6;
            this.f6228d = i7;
        }

        public final void a(Composer composer, int i6) {
            a.c(this.f6225a, this.f6226b, composer, k2.a(this.f6227c | 1), this.f6228d);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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
    public static final void a(Function0<Unit> function0, j jVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7) {
        int i8;
        j jVar2;
        int i9;
        int i10;
        boolean z6;
        j jVar3;
        d3 d3VarF;
        View view;
        u3.d dVar;
        u3.t tVar;
        p008k1.t tVarE;
        n3 n3VarO;
        Object objO;
        Composer.Companion companion;
        UUID uuid;
        boolean zChanged;
        Object objO2;
        l lVar;
        boolean zR;
        Object objO3;
        boolean zR2;
        Object objO4;
        boolean z7;
        boolean z8;
        Object objO5;
        Composer composerD = composer.D(826668973);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                jVar2 = jVar;
                i8 |= composerD.changed(jVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.R(function2)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i8;
            if ((i10 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i11 != 0) {
                    jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    jVar3 = jVar2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(826668973, i10, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:199)");
                }
                view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
                dVar = (u3.d) composerD.p(g1.f());
                tVar = (u3.t) composerD.p(g1.l());
                tVarE = p008k1.g.e(composerD, 0);
                n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i10 >> 6) & 14);
                Object[] objArr = new Object[0];
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = f.f6222a;
                    composerD.I(objO);
                }
                uuid = (UUID) u1.h.g(objArr, (Function0) objO, composerD, 48);
                zChanged = composerD.changed(view) | composerD.changed(dVar);
                objO2 = composerD.O();
                if (zChanged || objO2 == companion.a()) {
                    l lVar2 = new l(function0, jVar3, view, tVar, dVar, uuid);
                    lVar2.n(tVarE, s1.v.c(346960332, true, new e(n3VarO)));
                    composerD.I(lVar2);
                    objO2 = lVar2;
                }
                lVar = (l) objO2;
                Unit unit = Unit.INSTANCE;
                zR = composerD.R(lVar);
                objO3 = composerD.O();
                if (zR || objO3 == companion.a()) {
                    objO3 = new C0077a(lVar, null);
                    composerD.I(objO3);
                }
                p008k1.Function0.g(unit, (Function2) objO3, composerD, 6);
                zR2 = composerD.R(lVar);
                objO4 = composerD.O();
                if (zR2 || objO4 == companion.a()) {
                    objO4 = new b(lVar);
                    composerD.I(objO4);
                }
                p008k1.Function0.c(lVar, (Function1) objO4, composerD, 0);
                boolean zR3 = composerD.R(lVar);
                if ((i10 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zR3 | z7 | ((i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | composerD.z(tVar.ordinal());
                objO5 = composerD.O();
                if (z8 || objO5 == companion.a()) {
                    objO5 = new c(lVar, function0, jVar3, tVar);
                    composerD.I(objO5);
                }
                p008k1.Function0.i((Function0) objO5, composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new d(function0, jVar3, function2, i6, i7));
            }
        }
        i8 |= 48;
        jVar2 = jVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.R(function2)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i8;
        if ((i10 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i10 & 1)) {
            if (i11 != 0) {
                jVar3 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                jVar3 = jVar2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(826668973, i10, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:199)");
            }
            view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
            dVar = (u3.d) composerD.p(g1.f());
            tVar = (u3.t) composerD.p(g1.l());
            tVarE = p008k1.g.e(composerD, 0);
            n3VarO = androidx.compose.runtime.d0.o(function2, composerD, (i10 >> 6) & 14);
            Object[] objArr2 = new Object[0];
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = f.f6222a;
                composerD.I(objO);
            }
            uuid = (UUID) u1.h.g(objArr2, (Function0) objO, composerD, 48);
            zChanged = composerD.changed(view) | composerD.changed(dVar);
            objO2 = composerD.O();
            if (zChanged) {
                l lVar3 = new l(function0, jVar3, view, tVar, dVar, uuid);
                lVar3.n(tVarE, s1.v.c(346960332, true, new e(n3VarO)));
                composerD.I(lVar3);
                objO2 = lVar3;
            } else {
                l lVar4 = new l(function0, jVar3, view, tVar, dVar, uuid);
                lVar4.n(tVarE, s1.v.c(346960332, true, new e(n3VarO)));
                composerD.I(lVar4);
                objO2 = lVar4;
            }
            lVar = (l) objO2;
            Unit unit2 = Unit.INSTANCE;
            zR = composerD.R(lVar);
            objO3 = composerD.O();
            if (zR) {
                objO3 = new C0077a(lVar, null);
                composerD.I(objO3);
            } else {
                objO3 = new C0077a(lVar, null);
                composerD.I(objO3);
            }
            p008k1.Function0.g(unit2, (Function2) objO3, composerD, 6);
            zR2 = composerD.R(lVar);
            objO4 = composerD.O();
            if (zR2) {
                objO4 = new b(lVar);
                composerD.I(objO4);
            } else {
                objO4 = new b(lVar);
                composerD.I(objO4);
            }
            p008k1.Function0.c(lVar, (Function1) objO4, composerD, 0);
            boolean zR4 = composerD.R(lVar);
            if ((i10 & 14) == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zR4 | z7 | ((i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | composerD.z(tVar.ordinal());
            objO5 = composerD.O();
            if (z8) {
                objO5 = new c(lVar, function0, jVar3, tVar);
                composerD.I(objO5);
            } else {
                objO5 = new c(lVar, function0, jVar3, tVar);
                composerD.I(objO5);
            }
            p008k1.Function0.i((Function0) objO5, composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            jVar3 = jVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new d(function0, jVar3, function2, i6, i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<Composer, Integer, Unit> b(n3<? extends Function2<? super Composer, ? super Integer, Unit>> n3Var) {
        return n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7) {
        int i8;
        Composer composerD = composer.D(1090521195);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1090521195, i8, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:665)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = g.f6223a;
                composerD.I(objO);
            }
            u2.d0 d0Var = (u2.d0) objO;
            int i10 = ((i8 >> 3) & 14) | 384 | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            int iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            int i11 = ((i10 << 6) & 896) | 6;
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0Var, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            function2.invoke(composerD, Integer.valueOf((i11 >> 6) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new h(modifier, function2, i6, i7));
        }
    }
}
