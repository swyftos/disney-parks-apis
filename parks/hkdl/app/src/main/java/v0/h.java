package v0;

import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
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
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g2;
import p008k1.h2;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.o1;
import p008k1.q3;
import u2.d0;
import u2.r;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0088\u0001\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022Q\u0010\u0010\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001ab\u0010\u0015\u001a\u00020\u00142Q\u0010\u0010\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0005H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lk1/g2;", "Lv0/j;", "providableCompositionLocal", "Lkotlin/Function3;", "Lr0/g;", "Lkotlin/ParameterName;", "name", "session", "Lv0/i;", "dataProvider", "Lkotlin/Function0;", "Lu2/r;", "anchorLayoutCoordinates", "", "contextMenu", "content", "c", "(Landroidx/compose/ui/Modifier;Lk1/g2;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lv0/c;", "i", "(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;I)Lv0/c;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,160:1\n1282#2,6:161\n1282#2,6:167\n1282#2,6:173\n85#3:179\n117#3,2:180\n66#4,5:182\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n82#1:161,6\n108#1:167,6\n109#1:173,6\n82#1:179\n82#1:180,2\n109#1:182,5\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,160:1\n1282#2,6:161\n1282#2,6:204\n70#3:167\n67#3,9:168\n77#3:213\n80#4,6:177\n87#4,3:192\n90#4,2:201\n94#4:212\n391#5,9:183\n400#5:203\n401#5,2:210\n4360#6,6:195\n85#7,5:214\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2\n*L\n90#1:161,6\n93#1:204,6\n88#1:167\n88#1:168,9\n88#1:213\n88#1:177,6\n88#1:192,3\n88#1:201,2\n88#1:212\n88#1:183,9\n88#1:203\n88#1:210,2\n88#1:195,6\n93#1:214,5\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f22258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1<r> f22259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f22260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f22261d;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, o1<r> o1Var, Function2<? super Composer, ? super Integer, Unit> function2, c cVar) {
            this.f22258a = modifier;
            this.f22259b = o1Var;
            this.f22260c = function2;
            this.f22261d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(o1 o1Var, r rVar) {
            h.e(o1Var, rVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public static final r e(o1 o1Var) throws KotlinNothingValueException {
            r rVarD = h.d(o1Var);
            if (rVarD != null) {
                return rVarD;
            }
            f0.e.d("Required value was null.");
            throw new KotlinNothingValueException();
        }

        public final void c(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(274270255, i6, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            Modifier modifier = this.f22258a;
            final o1<r> o1Var = this.f22259b;
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new Function1() { // from class: v0.f
                    public final Object invoke(Object obj) {
                        return h.a.d(o1Var, (r) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = o.a(modifier, (Function1) objO);
            Function2<Composer, Integer, Unit> function2 = this.f22260c;
            c cVar = this.f22261d;
            final o1<r> o1Var2 = this.f22259b;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = new Function0() { // from class: v0.g
                    public final Object invoke() {
                        return h.a.e(o1Var2);
                    }
                };
                composer.I(objO2);
            }
            cVar.d((Function0) objO2, composer, 6);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"v0/h$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n1#1,69:1\n109#2:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22262a;

        public b(c cVar) {
            this.f22262a = cVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f22262a.h();
        }
    }

    public static final void c(final Modifier modifier, final g2<j> g2Var, final Function5<? super r0.g, ? super i, ? super Function0<? extends r>, ? super Composer, ? super Integer, Unit> function5, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-714464401);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(g2Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i7 & 1171) != 1170, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-714464401, i7, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = androidx.compose.runtime.d0.h(null, androidx.compose.runtime.d0.j());
                composerD.I(objO);
            }
            c cVarI = i(function5, composerD, (i7 >> 6) & 14);
            b0.c(g2Var.d(cVarI), s1.v.e(274270255, true, new a(modifier, (o1) objO, function2, cVarI), composerD, 54), composerD, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: v0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.f(modifier, g2Var, function5, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r d(o1<r> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(o1<r> o1Var, r rVar) {
        o1Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Modifier modifier, g2 g2Var, Function5 function5, Function2 function2, int i6, Composer composer, int i7) {
        c(modifier, g2Var, function5, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final c i(Function5<? super r0.g, ? super i, ? super Function0<? extends r>, ? super Composer, ? super Integer, Unit> function5, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(100861460, i6, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
        }
        boolean z6 = (((i6 & 14) ^ 6) > 4 && composer.changed(function5)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new c(function5);
            composer.I(objO);
        }
        final c cVar = (c) objO;
        boolean zChanged = composer.changed(cVar);
        Object objO2 = composer.O();
        if (zChanged || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: v0.d
                public final Object invoke(Object obj) {
                    return h.j(cVar, (n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(cVar, (Function1) objO2, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 j(c cVar, n0 n0Var) {
        return new b(cVar);
    }
}
