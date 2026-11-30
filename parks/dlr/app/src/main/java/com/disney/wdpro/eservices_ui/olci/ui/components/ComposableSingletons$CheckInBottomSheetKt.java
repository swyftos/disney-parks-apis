package com.disney.wdpro.eservices_ui.olci.ui.components;

import i1.gd;
import i1.id;
import i1.jb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInBottomSheet.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,132:1\n113#2:133\n1282#3,6:134\n*S KotlinDebug\n*F\n+ 1 CheckInBottomSheet.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInBottomSheetKt\n*L\n50#1:133\n125#1:134,6\n*E\n"})
public final class ComposableSingletons$CheckInBottomSheetKt {

    @NotNull
    public static final ComposableSingletons$CheckInBottomSheetKt INSTANCE = new ComposableSingletons$CheckInBottomSheetKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1907982538 = v1.v.c(1907982538, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.h5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInBottomSheetKt.lambda_1907982538$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-733450170, reason: not valid java name */
    @NotNull
    private static Function3<androidx.compose.foundation.layout.s2, n1.m, Integer, Unit> f3lambda$733450170 = v1.v.c(-733450170, false, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i5
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CheckInBottomSheetKt.lambda__733450170$lambda$0((androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1835442423 = v1.v.c(1835442423, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInBottomSheetKt.lambda_1835442423$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1835442423$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1835442423, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInBottomSheetKt.lambda$1835442423.<anonymous> (CheckInBottomSheet.kt:119)");
            }
            jb.f((androidx.compose.ui.e) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (androidx.compose.foundation.layout.u3) null, f3lambda$733450170, mVar, 805306368, 511);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1907982538$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1907982538, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInBottomSheetKt.lambda$1907982538.<anonymous> (CheckInBottomSheet.kt:49)");
            }
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(androidx.compose.ui.e.a, x3.h.h(32)), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__733450170$lambda$0(androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = (mVar.changed(s2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-733450170, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInBottomSheetKt.lambda$-733450170.<anonymous> (CheckInBottomSheet.kt:120)");
            }
            gd gdVarD = i1.p0.d(id.Expanded, (Function1) null, false, mVar, 6, 6);
            List listListOf = CollectionsKt.listOf(new String[]{"United States", "Canada", "United Kingdom"});
            androidx.compose.ui.e eVarL = androidx.compose.foundation.layout.p2.l(androidx.compose.ui.e.a, s2Var);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k5
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInBottomSheetKt.lambda__733450170$lambda$0$0$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            CheckInBottomSheetKt.CheckInBottomSheet(listListOf, (Function1) objN, eVarL, gdVarD, "United States", mVar, 24630, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__733450170$lambda$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-733450170$resort_olci_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.s2, n1.m, Integer, Unit> m305getLambda$733450170$resort_olci_release() {
        return f3lambda$733450170;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1835442423$resort_olci_release() {
        return lambda$1835442423;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1907982538$resort_olci_release() {
        return lambda$1907982538;
    }
}
