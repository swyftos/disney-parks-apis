package com.disney.wdpro.eservices_ui.olci.ui.navigation;

import a0.h0;
import androidx.compose.animation.d;
import androidx.compose.animation.f;
import androidx.compose.animation.h;
import androidx.compose.ui.e;
import androidx.compose.ui.window.j;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInArguments;
import com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigationKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAddressScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInConfirmationAlertViewHostKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCardScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPetPolicyScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInTermsAndConditionsScreenKt;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.f0;
import u8.l2;
import u8.q1;
import u8.v1;
import u8.y1;
import v1.v;
import w8.t;
import w8.t0;
import w8.u;
import z.b;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aV\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "checkInArguments", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onNavigateToUrl", "Lkotlin/Function0;", "exitCheckIn", "onSuccessCheckIn", "CheckInNavigation", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCheckInNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInNavigation.kt\ncom/disney/wdpro/eservices_ui/olci/ui/navigation/CheckInNavigationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,194:1\n1282#2,6:195\n1282#2,6:201\n1282#2,6:207\n1282#2,6:213\n1282#2,6:219\n1282#2,6:225\n1282#2,6:231\n1282#2,6:237\n1282#2,6:243\n1282#2,6:249\n1282#2,6:255\n1282#2,6:261\n*S KotlinDebug\n*F\n+ 1 CheckInNavigation.kt\ncom/disney/wdpro/eservices_ui/olci/ui/navigation/CheckInNavigationKt\n*L\n33#1:195,6\n38#1:201,6\n45#1:207,6\n52#1:213,6\n55#1:219,6\n58#1:225,6\n49#1:231,6\n42#1:237,6\n70#1:243,6\n61#1:249,6\n64#1:255,6\n143#1:261,6\n*E\n"})
public final class CheckInNavigationKt {
    public static final void CheckInNavigation(@NotNull final CheckInArguments checkInArguments, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        final v1 v1Var;
        Intrinsics.checkNotNullParameter(checkInArguments, "checkInArguments");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToUrl");
        Intrinsics.checkNotNullParameter(function0, "exitCheckIn");
        Intrinsics.checkNotNullParameter(function2, "onSuccessCheckIn");
        m mVarA = mVar.A(-2016837116);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInArguments) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(-2016837116, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation (CheckInNavigation.kt:30)");
            }
            final v1 v1VarA = u.a(new l2[0], mVarA, 0);
            boolean zP = mVarA.P(v1VarA);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: bo.i
                    public final Object invoke() {
                        return CheckInNavigationKt.CheckInNavigation$lambda$0$0(v1VarA);
                    }
                };
                mVarA.G(objN);
            }
            final Function0 function3 = (Function0) objN;
            boolean zP2 = ((i2 & 14) == 4) | mVarA.P(v1VarA) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | mVarA.changed(function3);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == m.a.a()) {
                v1Var = v1VarA;
                Function1 function4 = new Function1() { // from class: bo.j
                    public final Object invoke(Object obj) {
                        return CheckInNavigationKt.CheckInNavigation$lambda$1$0(checkInArguments, v1Var, function1, function0, function2, function3, (q1) obj);
                    }
                };
                mVarA.G(function4);
                objN2 = function4;
            } else {
                v1Var = v1VarA;
            }
            mVar2 = mVarA;
            t0.v(v1Var, "CheckIn", (e) null, (b2.e) null, (String) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objN2, mVar2, 0, 0, 1020);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: bo.k
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInNavigationKt.CheckInNavigation$lambda$2(checkInArguments, function1, function0, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$0$0(v1 v1Var) {
        if (v1Var.z() != null) {
            NavigationController.popBackStack(v1Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0(final CheckInArguments checkInArguments, final v1 v1Var, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        t.d(q1Var, "CheckIn", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v.c(-1457437183, true, new Function4() { // from class: bo.m
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0(checkInArguments, v1Var, function1, function0, function2, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        t.g(q1Var, "CheckInConfirmationDialog", (List) null, (List) null, (j) null, v.c(-1267580738, true, new Function3() { // from class: bo.y
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$1(function3, function0, (u8.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 14, (Object) null);
        t.d(q1Var, "CheckInTermsAndConditions", (List) null, (List) null, new Function1() { // from class: bo.j0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$2((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.k0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$3((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-1459981526, true, new Function4() { // from class: bo.l0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$4(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "AddressCard", (List) null, (List) null, new Function1() { // from class: bo.m0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$5((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.n0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$6((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-1594564215, true, new Function4() { // from class: bo.o0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$7(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "CreditCard", (List) null, (List) null, new Function1() { // from class: bo.p0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$8((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.q0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$9((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-1729146904, true, new Function4() { // from class: bo.n
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$10(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "CheckInResortMessagingScreen", (List) null, (List) null, new Function1() { // from class: bo.o
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$11((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.p
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$12((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-1863729593, true, new Function4() { // from class: bo.q
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$13(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "CheckInRoomRequestScreen", (List) null, (List) null, new Function1() { // from class: bo.r
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$14((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.s
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$15((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-1998312282, true, new Function4() { // from class: bo.t
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$16(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "PetPolicyCard", (List) null, (List) null, new Function1() { // from class: bo.u
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$17((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.v
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$18((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(-2132894971, true, new Function4() { // from class: bo.x
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$19(function3, v1Var, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "PetPolicyTermsAndConditions", (List) null, (List) null, new Function1() { // from class: bo.z
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$20((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.a0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$21((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(2027489636, true, new Function4() { // from class: bo.b0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$22(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "PinsScreen", (List) null, (List) null, new Function1() { // from class: bo.c0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$23((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.d0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$24((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(1892906947, true, new Function4() { // from class: bo.e0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$25(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        t.d(q1Var, "ArrivalTime", (List) null, (List) null, new Function1() { // from class: bo.f0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$26((androidx.compose.animation.d) obj);
            }
        }, new Function1() { // from class: bo.g0
            public final Object invoke(Object obj) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$27((androidx.compose.animation.d) obj);
            }
        }, (Function1) null, (Function1) null, (Function1) null, v.c(1758324258, true, new Function4() { // from class: bo.i0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CheckInNavigationKt.CheckInNavigation$lambda$1$0$28(function3, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 230, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0(CheckInArguments checkInArguments, final v1 v1Var, Function1 function1, Function0 function0, Function0 function2, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1457437183, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:39)");
        }
        boolean zP = mVar.P(v1Var);
        Object objN = mVar.N();
        if (zP || objN == m.a.a()) {
            objN = new Function0() { // from class: bo.f1
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$0$0(v1Var);
                }
            };
            mVar.G(objN);
        }
        Function0 function3 = (Function0) objN;
        boolean zP2 = mVar.P(v1Var);
        Object objN2 = mVar.N();
        if (zP2 || objN2 == m.a.a()) {
            objN2 = new Function0() { // from class: bo.g1
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$1$0(v1Var);
                }
            };
            mVar.G(objN2);
        }
        Function0 function4 = (Function0) objN2;
        boolean zP3 = mVar.P(v1Var);
        Object objN3 = mVar.N();
        if (zP3 || objN3 == m.a.a()) {
            objN3 = new Function0() { // from class: bo.h1
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$2$0(v1Var);
                }
            };
            mVar.G(objN3);
        }
        Function0 function5 = (Function0) objN3;
        boolean zP4 = mVar.P(v1Var);
        Object objN4 = mVar.N();
        if (zP4 || objN4 == m.a.a()) {
            objN4 = new Function0() { // from class: bo.b
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$3$0(v1Var);
                }
            };
            mVar.G(objN4);
        }
        Function0 function6 = (Function0) objN4;
        boolean zP5 = mVar.P(v1Var);
        Object objN5 = mVar.N();
        if (zP5 || objN5 == m.a.a()) {
            objN5 = new Function0() { // from class: bo.c
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$4$0(v1Var);
                }
            };
            mVar.G(objN5);
        }
        Function0 function7 = (Function0) objN5;
        boolean zP6 = mVar.P(v1Var);
        Object objN6 = mVar.N();
        if (zP6 || objN6 == m.a.a()) {
            objN6 = new Function0() { // from class: bo.d
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$5$0(v1Var);
                }
            };
            mVar.G(objN6);
        }
        Function0 function8 = (Function0) objN6;
        boolean zP7 = mVar.P(v1Var);
        Object objN7 = mVar.N();
        if (zP7 || objN7 == m.a.a()) {
            objN7 = new Function0() { // from class: bo.e
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$6$0(v1Var);
                }
            };
            mVar.G(objN7);
        }
        Function0 function9 = (Function0) objN7;
        boolean zP8 = mVar.P(v1Var);
        Object objN8 = mVar.N();
        if (zP8 || objN8 == m.a.a()) {
            objN8 = new Function0() { // from class: bo.f
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$7$0(v1Var);
                }
            };
            mVar.G(objN8);
        }
        Function0 function10 = (Function0) objN8;
        boolean zP9 = mVar.P(v1Var);
        Object objN9 = mVar.N();
        if (zP9 || objN9 == m.a.a()) {
            objN9 = new Function0() { // from class: bo.g
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$0$8$0(v1Var);
                }
            };
            mVar.G(objN9);
        }
        CheckInScreenKt.CheckInScreen(null, checkInArguments, function3, function4, function5, function6, function7, function8, function9, function10, function1, (Function0) objN9, function0, function2, mVar, 0, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$0$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "CreditCard", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$1$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "PinsScreen", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$2$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "PetPolicyCard", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$3$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "CheckInRoomRequestScreen", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$4$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "CheckInResortMessagingScreen", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$5$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "AddressCard", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$6$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "ArrivalTime", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$7$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "CheckInTermsAndConditions", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$0$8$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "CheckInConfirmationDialog", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$1(Function0 function0, Function0 function1, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1267580738, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:78)");
        }
        CheckInConfirmationAlertViewHostKt.CheckInConfirmationAlertViewHost(null, function0, function1, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$10(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1729146904, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:110)");
        }
        CheckInCreditCardScreenKt.CreditCardScreen(function0, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$11(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.v0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$11$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$11$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$12(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.h
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$12$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$12$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$13(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1863729593, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:120)");
        }
        CheckInResortMessagingScreenKt.CheckInResortMessagingRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$14(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.h0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$14$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$14$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$15(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.x0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$15$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$15$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$16(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1998312282, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:130)");
        }
        CheckInRoomRequestScreenKt.CheckInRoomRequestRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$17(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.w
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$17$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$17$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$18(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.a1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$18$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$18$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$19(Function0 function0, final v1 v1Var, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-2132894971, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:140)");
        }
        boolean zP = mVar.P(v1Var);
        Object objN = mVar.N();
        if (zP || objN == m.a.a()) {
            objN = new Function0() { // from class: bo.z0
                public final Object invoke() {
                    return CheckInNavigationKt.CheckInNavigation$lambda$1$0$19$0$0(v1Var);
                }
            };
            mVar.G(objN);
        }
        CheckInPetPolicyScreenKt.PetsRoute(null, function0, (Function0) objN, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$19$0$0(v1 v1Var) {
        NavigationController.navigate$default(v1Var, "PetPolicyTermsAndConditions", (y1) null, (l2.a) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$2(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.y0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$2$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$2$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$20(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.e1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$20$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$20$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$21(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.c1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$21$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$21$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$22(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(2027489636, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:153)");
        }
        CheckInTermsAndConditionsScreenKt.TermsAndConditionsRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$23(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.w0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$23$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$23$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$24(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$24$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$24$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$25(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(1892906947, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:163)");
        }
        CheckInPinScreenKt.CheckInPinRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$26(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.b1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$26$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$26$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$27(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.s0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$27$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$27$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$28(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(1758324258, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:173)");
        }
        CheckInArrivalTimeScreenKt.CheckInArrivalTimeRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$3(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.a
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$3$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$3$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$4(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1459981526, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:89)");
        }
        CheckInTermsAndConditionsScreenKt.CheckInMainScreenTermsAndConditions(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$5(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.d1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$5$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$5$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$6(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.t0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$6$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$6$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$1$0$7(Function0 function0, b bVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(-1594564215, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigation.<anonymous>.<anonymous>.<anonymous> (CheckInNavigation.kt:100)");
        }
        CheckInAddressScreenKt.AddressRoute(null, function0, mVar, 0, 1);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h CheckInNavigation$lambda$1$0$8(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.B((h0) null, new Function1() { // from class: bo.r0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$8$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$8$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j CheckInNavigation$lambda$1$0$9(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return f.G((h0) null, new Function1() { // from class: bo.u0
            public final Object invoke(Object obj) {
                return Integer.valueOf(CheckInNavigationKt.CheckInNavigation$lambda$1$0$9$0(((Integer) obj).intValue()));
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CheckInNavigation$lambda$1$0$9$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInNavigation$lambda$2(CheckInArguments checkInArguments, Function1 function1, Function0 function0, Function0 function2, int i, m mVar, int i2) {
        CheckInNavigation(checkInArguments, function1, function0, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
