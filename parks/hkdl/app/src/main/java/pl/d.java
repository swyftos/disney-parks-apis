package pl;

import android.content.Context;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import jl.FulfillmentLocationDisplayModel;
import jl.SectionDisplayModel;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljl/a;", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "d", "(Ljl/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFulfillmentLocationSectionComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FulfillmentLocationSectionComposable.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/FulfillmentLocationSectionComposableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,70:1\n75#2:71\n1282#3,6:72\n1282#3,6:112\n87#4,6:78\n94#4:121\n80#5,6:84\n87#5,3:99\n90#5,2:108\n94#5:120\n391#6,9:90\n400#6:110\n401#6,2:118\n4360#7,6:102\n113#8:111\n*S KotlinDebug\n*F\n+ 1 FulfillmentLocationSectionComposable.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/FulfillmentLocationSectionComposableKt\n*L\n30#1:71\n34#1:72,6\n50#1:112,6\n31#1:78,6\n31#1:121\n31#1:84,6\n31#1:99,3\n31#1:108,2\n31#1:120\n31#1:90,9\n31#1:110\n31#1:118,2\n31#1:102,6\n48#1:111\n*E\n"})
public final class d {
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x015b  */
    /* JADX WARN: Code duplicated, block: B:53:0x019c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void d(final FulfillmentLocationDisplayModel fulfillmentLocationDisplayModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        Object objO;
        Composer.a aVar;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO2;
        Intrinsics.checkNotNullParameter(fulfillmentLocationDisplayModel, "<this>");
        Composer composerD = composer.D(596747999);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(fulfillmentLocationDisplayModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 1;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(596747999, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.Composable (FulfillmentLocationSectionComposable.kt:27)");
                }
                Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                Modifier modifierH = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: pl.a
                        public final Object invoke(Object obj) {
                            return d.e((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null);
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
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
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                Modifier.a aVar3 = Modifier.a;
                IconTitleKt.IconTitle(g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), new IconTitleDisplayModel(ViewKt.localize(context, "my_exp.title.delivery.text"), 0, 0, Integer.valueOf(zk.b.d), 0, bl.a.MY_EXP_TITLE_DELIVERY.getValue(), (String) null, 86, (DefaultConstructorMarker) null), composerD, 6);
                j3.a(g3.i(aVar3, u3.h.h(16)), composerD, 6);
                Modifier modifierH2 = g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: pl.b
                        public final Object invoke(Object obj) {
                            return d.f((d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                ln0.x0.i(d3.u.f(modifierH2, false, (Function1) objO2, 1, (Object) null), new SectionDisplayModel(fulfillmentLocationDisplayModel.getPickUpLocation() + fulfillmentLocationDisplayModel.getFulfillmentLocation(), null, null, null, null, null, 62, null), composerD, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.g(fulfillmentLocationDisplayModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(596747999, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.Composable (FulfillmentLocationSectionComposable.kt:27)");
            }
            Context context2 = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            Modifier modifierH3 = g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: pl.a
                    public final Object invoke(Object obj) {
                        return d.e((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = d3.u.f(modifierH3, false, (Function1) objO, 1, (Object) null);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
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
            q3.b(composerA, d0VarA2, aVar4.e());
            q3.b(composerA, c0VarI2, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            Modifier.a aVar5 = Modifier.a;
            IconTitleKt.IconTitle(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), new IconTitleDisplayModel(ViewKt.localize(context2, "my_exp.title.delivery.text"), 0, 0, Integer.valueOf(zk.b.d), 0, bl.a.MY_EXP_TITLE_DELIVERY.getValue(), (String) null, 86, (DefaultConstructorMarker) null), composerD, 6);
            j3.a(g3.i(aVar5, u3.h.h(16)), composerD, 6);
            Modifier modifierH4 = g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: pl.b
                    public final Object invoke(Object obj) {
                        return d.f((d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            ln0.x0.i(d3.u.f(modifierH4, false, (Function1) objO2, 1, (Object) null), new SectionDisplayModel(fulfillmentLocationDisplayModel.getPickUpLocation() + fulfillmentLocationDisplayModel.getFulfillmentLocation(), null, null, null, null, null, 62, null), composerD, 0);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(fulfillmentLocationDisplayModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_DELIVERY_CONTAINER.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_DELIVERY_FULFILLMENT_LOCATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(FulfillmentLocationDisplayModel fulfillmentLocationDisplayModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        d(fulfillmentLocationDisplayModel, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
