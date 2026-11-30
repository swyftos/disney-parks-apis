package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import p008n1.z4;
import x2.w0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u000f\u001a8\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function2;", "Lx2/w0;", "Lx3/b;", "Lx2/e0;", "Lkotlin/ExtensionFunctionType;", "measurePolicy", "", "a", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/layout/g0;", "state", "b", "(Landroidx/compose/ui/layout/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "androidx/compose/ui/layout/f0$a", "Landroidx/compose/ui/layout/f0$a;", "ReusedSlotId", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1351:1\n1282#2,6:1352\n1282#2,6:1375\n316#3,9:1358\n325#3,2:1373\n4360#4,6:1367\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n*L\n95#1:1352,6\n143#1:1375,6\n131#1:1358,9\n131#1:1373,2\n139#1:1367,6\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final a f5357a = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/layout/f0$a", "", "", "toString", "()Ljava/lang/String;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        a() {
        }

        public String toString() {
            return "ReusedSlotId";
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f5358l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<w0, x3.b, x2.e0> f5359p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f5360q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f5361r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.e eVar, Function2<? super w0, ? super x3.b, ? extends x2.e0> function2, int i6, int i7) {
            super(2);
            this.f5358l = eVar;
            this.f5359p = function2;
            this.f5360q = i6;
            this.f5361r = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            f0.a(this.f5358l, this.f5359p, mVar, b3.a(this.f5360q | 1), this.f5361r);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ g0 f5362l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g0 g0Var) {
            super(0);
            this.f5362l = g0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m19invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m19invoke() {
            this.f5362l.e();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ g0 f5363l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f5364p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<w0, x3.b, x2.e0> f5365q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f5366r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f5367s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(g0 g0Var, androidx.compose.ui.e eVar, Function2<? super w0, ? super x3.b, ? extends x2.e0> function2, int i6, int i7) {
            super(2);
            this.f5363l = g0Var;
            this.f5364p = eVar;
            this.f5365q = function2;
            this.f5366r = i6;
            this.f5367s = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            f0.b(this.f5363l, this.f5364p, this.f5365q, mVar, b3.a(this.f5366r | 1), this.f5367s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@Nullable androidx.compose.ui.e eVar, @NotNull Function2<? super w0, ? super x3.b, ? extends x2.e0> function2, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        Function2<? super w0, ? super x3.b, ? extends x2.e0> function3;
        p008n1.m mVarA = mVar.A(-1298353104);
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
            androidx.compose.ui.e eVar2 = eVar;
            if (p008n1.w.P()) {
                p008n1.w.Y(-1298353104, i8, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:92)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new g0();
                mVarA.G(objN);
            }
            function3 = function2;
            b((g0) objN, eVar2, function3, mVarA, (i8 << 3) & 1008, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar = eVar2;
        } else {
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new b(eVar, function3, i6, i7));
        }
    }

    public static final void b(@NotNull g0 g0Var, @Nullable androidx.compose.ui.e eVar, @NotNull Function2<? super w0, ? super x3.b, ? extends x2.e0> function2, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(-511989831);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(g0Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-511989831, i8, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:125)");
            }
            int iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
            p008n1.y yVarE = p008n1.h.e(mVarA, 0);
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            p008n1.i0 i0VarF = mVarA.f();
            Function0<z2.j0> function0A = z2.j0.INSTANCE.a();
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
            z4.b(mVarA2, g0Var, g0Var.h());
            z4.b(mVarA2, yVarE, g0Var.f());
            z4.b(mVarA2, function2, g0Var.g());
            z2.g.Companion companion = z2.g.INSTANCE;
            z4.b(mVarA2, i0VarF, companion.g());
            z4.b(mVarA2, eVarE, companion.f());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            mVarA.i();
            if (mVarA.b()) {
                mVarA.s(-1259216055);
                mVarA.q();
            } else {
                mVarA.s(-1259274676);
                boolean zP = mVarA.P(g0Var);
                Object objN = mVarA.N();
                if (zP || objN == p008n1.m.INSTANCE.a()) {
                    objN = new c(g0Var);
                    mVarA.G(objN);
                }
                p008n1.Function0.i((Function0) objN, mVarA, 0);
                mVarA.q();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        androidx.compose.ui.e eVar2 = eVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new d(g0Var, eVar2, function2, i6, i7));
        }
    }
}
