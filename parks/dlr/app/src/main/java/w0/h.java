package w0;

import androidx.compose.foundation.layout.q;
import androidx.compose.ui.layout.o;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.j4;
import p008n1.v0;
import p008n1.w;
import p008n1.w0;
import p008n1.w2;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x2.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0088\u0001\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022Q\u0010\u0010\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001ab\u0010\u0015\u001a\u00020\u00142Q\u0010\u0010\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0005H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Ln1/w2;", "Lw0/j;", "providableCompositionLocal", "Lkotlin/Function3;", "Ls0/g;", "Lkotlin/ParameterName;", "name", "session", "Lw0/i;", "dataProvider", "Lkotlin/Function0;", "Lx2/r;", "anchorLayoutCoordinates", "", "contextMenu", "content", "c", "(Landroidx/compose/ui/e;Ln1/w2;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lw0/c;", "i", "(Lkotlin/jvm/functions/Function5;Ln1/m;I)Lw0/c;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,160:1\n1282#2,6:161\n1282#2,6:167\n1282#2,6:173\n85#3:179\n117#3,2:180\n66#4,5:182\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n82#1:161,6\n108#1:167,6\n109#1:173,6\n82#1:179\n82#1:180,2\n109#1:182,5\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,160:1\n1282#2,6:161\n1282#2,6:204\n70#3:167\n67#3,9:168\n77#3:213\n80#4,6:177\n87#4,3:192\n90#4,2:201\n94#4:212\n391#5,9:183\n400#5:203\n401#5,2:210\n4360#6,6:195\n85#7,5:214\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2\n*L\n90#1:161,6\n93#1:204,6\n88#1:167\n88#1:168,9\n88#1:213\n88#1:177,6\n88#1:192,3\n88#1:201,2\n88#1:212\n88#1:183,9\n88#1:203\n88#1:210,2\n88#1:195,6\n93#1:214,5\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<r> f22621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f22622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f22623d;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.e eVar, b2<r> b2Var, Function2<? super p008n1.m, ? super Integer, Unit> function2, c cVar) {
            this.f22620a = eVar;
            this.f22621b = b2Var;
            this.f22622c = function2;
            this.f22623d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(b2 b2Var, r rVar) {
            h.e(b2Var, rVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public static final r e(b2 b2Var) throws KotlinNothingValueException {
            r rVarD = h.d(b2Var);
            if (rVarD != null) {
                return rVarD;
            }
            g0.e.d("Required value was null.");
            throw new KotlinNothingValueException();
        }

        public final void c(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(274270255, i6, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            androidx.compose.ui.e eVar = this.f22620a;
            final b2<r> b2Var = this.f22621b;
            Object objN = mVar.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = new Function1() { // from class: w0.f
                    public final Object invoke(Object obj) {
                        return h.a.d(b2Var, (r) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = o.a(eVar, (Function1) objN);
            Function2<p008n1.m, Integer, Unit> function2 = this.f22622c;
            c cVar = this.f22623d;
            final b2<r> b2Var2 = this.f22621b;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = new Function0() { // from class: w0.g
                    public final Object invoke() {
                        return h.a.e(b2Var2);
                    }
                };
                mVar.G(objN2);
            }
            cVar.d((Function0) objN2, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w0/h$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n1#1,69:1\n109#2:70\n*E\n"})
    public static final class b implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22624a;

        public b(c cVar) {
            this.f22624a = cVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f22624a.h();
        }
    }

    public static final void c(@NotNull final androidx.compose.ui.e eVar, @NotNull final w2<j> w2Var, @NotNull final Function5<? super s0.g, ? super i, ? super Function0<? extends r>, ? super p008n1.m, ? super Integer, Unit> function5, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-714464401);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(w2Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i7 & 1171) != 1170, i7 & 1)) {
            if (w.P()) {
                w.Y(-714464401, i7, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = j4.h(null, j4.j());
                mVarA.G(objN);
            }
            c cVarI = i(function5, mVarA, (i7 >> 6) & 14);
            h0.c(w2Var.d(cVarI), v.e(274270255, true, new a(eVar, (b2) objN, function2, cVarI), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.f(eVar, w2Var, function5, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r d(b2<r> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b2<r> b2Var, r rVar) {
        b2Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.ui.e eVar, w2 w2Var, Function5 function5, Function2 function2, int i6, p008n1.m mVar, int i7) {
        c(eVar, w2Var, function5, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final c i(@NotNull Function5<? super s0.g, ? super i, ? super Function0<? extends r>, ? super p008n1.m, ? super Integer, Unit> function5, @Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(100861460, i6, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
        }
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(function5)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = new c(function5);
            mVar.G(objN);
        }
        final c cVar = (c) objN;
        boolean zChanged = mVar.changed(cVar);
        Object objN2 = mVar.N();
        if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: w0.d
                public final Object invoke(Object obj) {
                    return h.j(cVar, (w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(cVar, (Function1) objN2, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 j(c cVar, w0 w0Var) {
        return new b(cVar);
    }
}
