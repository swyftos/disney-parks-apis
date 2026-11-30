package sy;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lsy/h;", "model", "Lkotlin/Function1;", "", "", "onPrimaryButton", "c", "(Lsy/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorExpiredOffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorExpiredOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorExpiredOfferKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:155\n1282#2,6:203\n1282#2,6:211\n1282#2,6:223\n87#3,6:122\n87#3:161\n84#3,9:162\n94#3:220\n94#3:233\n80#4,6:128\n87#4,3:143\n90#4,2:152\n80#4,6:171\n87#4,3:186\n90#4,2:195\n94#4:219\n94#4:232\n391#5,9:134\n400#5:154\n391#5,9:177\n400#5:197\n401#5,2:217\n401#5,2:230\n4360#6,6:146\n4360#6,6:189\n113#7:198\n113#7:199\n113#7:200\n113#7:201\n113#7:202\n113#7:209\n113#7:210\n113#7:221\n113#7:222\n113#7:229\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorExpiredOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorExpiredOfferKt\n*L\n47#1:116,6\n58#1:155,6\n75#1:203,6\n84#1:211,6\n96#1:223,6\n49#1:122,6\n56#1:161\n56#1:162,9\n56#1:220\n49#1:233\n49#1:128,6\n49#1:143,3\n49#1:152,2\n56#1:171,6\n56#1:186,3\n56#1:195,2\n56#1:219\n49#1:232\n49#1:134,9\n49#1:154\n56#1:177,9\n56#1:197\n56#1:217,2\n49#1:230,2\n49#1:146,6\n56#1:189,6\n62#1:198\n63#1:199\n64#1:200\n68#1:201\n74#1:202\n77#1:209\n83#1:210\n93#1:221\n94#1:222\n100#1:229\n*E\n"})
public final class c {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void c(final h hVar, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super String, Unit> function2;
        boolean z;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO;
        Composer composerD = composer.D(-112584135);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(hVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: sy.a
                            public final Object invoke(Object obj) {
                                return c.d((String) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function1) objO;
                } else {
                    function3 = function2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-112584135, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOffer (MobileOrderArrivalWindowErrorExpiredOffer.kt:47)");
                }
                Modifier modifierD = androidx.compose.foundation.h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null);
                d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                f0 f0Var = f0.a;
                composerD.v(192606232);
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2(hVar, function3, i, i2) { // from class: sy.b
                    public final /* synthetic */ Function1 a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;

                    {
                        this.a = function3;
                        this.b = i;
                        this.c = i2;
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        return c.e(null, this.a, this.b, this.c, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function1;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: sy.a
                        public final Object invoke(Object obj) {
                            return c.d((String) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function3 = (Function1) objO;
            } else {
                function3 = function2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-112584135, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOffer (MobileOrderArrivalWindowErrorExpiredOffer.kt:47)");
            }
            Modifier modifierD2 = androidx.compose.foundation.h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null);
            d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD2);
            w2.g.a aVar2 = w2.g.y0;
            function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA2, aVar2.e());
            q3.b(composerA, c0VarI2, aVar2.g());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar2.f());
            f0 f0Var2 = f0.a;
            composerD.v(192606232);
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2(hVar, function3, i, i2) { // from class: sy.b
                public final /* synthetic */ Function1 a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.a = function3;
                    this.b = i;
                    this.c = i2;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return c.e(null, this.a, this.b, this.c, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(h hVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        c(hVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
