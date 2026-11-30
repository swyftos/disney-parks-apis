package ij0;

import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lui0/a;", "entry", "Lkotlin/Function1;", "Lck0/a;", "Lkotlin/ParameterName;", "name", "mode", "", "navigateToPreChat", "i", "(Lui0/a;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lkotlin/Function0;", "container", "f", "(Lui0/a;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "m", "(Lui0/a;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyntheticEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/SyntheticEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,105:1\n1282#2,6:106\n1282#2,6:112\n99#3,6:118\n106#3:154\n80#4,6:124\n87#4,3:139\n90#4,2:148\n94#4:153\n391#5,9:130\n400#5,3:150\n4360#6,6:142\n*S KotlinDebug\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/SyntheticEntryContainerKt\n*L\n38#1:106,6\n40#1:112,6\n50#1:118,6\n50#1:154\n50#1:124,6\n50#1:139,3\n50#1:148,2\n50#1:153\n50#1:130,9\n50#1:150,3\n50#1:142,6\n*E\n"})
public final class l3 {
    private static final Logger a = Logger.getLogger("SyntheticEntryContainer");

    private static final void f(final ui0.a aVar, final Function3<? super Function2<? super n1.m, ? super Integer, Unit>, ? super n1.m, ? super Integer, Unit> function3, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(438222857);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function3) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(438222857, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (SyntheticEntryContainer.kt:63)");
            }
            if (aVar instanceof ui0.a.c) {
                mVarA.s(225376711);
                function3.invoke(p1.a.f(), mVarA, Integer.valueOf((i2 & 112) | 6));
                mVarA.q();
            } else if (aVar instanceof ui0.a.b) {
                mVarA.s(225380130);
                function3.invoke(v1.v.e(-1916514941, true, new Function2() { // from class: ij0.j3
                    public final Object invoke(Object obj, Object obj2) {
                        return l3.g(aVar, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, Integer.valueOf((i2 & 112) | 6));
                mVarA.q();
            } else {
                mVarA.s(-1603075416);
                mVarA.q();
                a.log(Level.INFO, "Can not render incompatible entry of type: " + aVar.getContentType());
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.k3
                public final Object invoke(Object obj, Object obj2) {
                    return l3.h(aVar, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ui0.a aVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1916514941, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (SyntheticEntryContainer.kt:70)");
            }
            kj0.d0.e(((ui0.a.b) aVar).getTimestamp(), false, null, null, mVar, 0, 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ui0.a aVar, Function3 function3, int i, n1.m mVar, int i2) {
        f(aVar, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull final ui0.a aVar, @NotNull final Function1<? super n1.a, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(aVar, "entry");
        Intrinsics.checkNotNullParameter(function1, "navigateToPreChat");
        n1.m mVarA = mVar.A(-1433121890);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1433121890, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.SyntheticEntryContainer (SyntheticEntryContainer.kt:30)");
            }
            f(aVar, v1.v.e(483931871, true, new Function3() { // from class: ij0.g3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l3.j(aVar, function1, (Function2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i2 & 14) | 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.h3
                public final Object invoke(Object obj, Object obj2) {
                    return l3.l(aVar, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final ui0.a aVar, final Function1 function1, Function2 function2, n1.m mVar, int i) {
        int i2;
        androidx.compose.ui.e eVarP;
        Intrinsics.checkNotNullParameter(function2, "content");
        if ((i & 6) == 0) {
            i2 = i | (mVar.P(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(483931871, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.SyntheticEntryContainer.<anonymous> (SyntheticEntryContainer.kt:32)");
            }
            if (aVar instanceof ui0.a.c) {
                mVar.s(-1390707371);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                Object objN = mVar.N();
                n1.m.a aVar3 = n1.m.a;
                if (objN == aVar3.a()) {
                    objN = f0.l.a();
                    mVar.G(objN);
                }
                f0.m mVar2 = (f0.m) objN;
                boolean zP = mVar.P(aVar) | mVar.changed(function1);
                Object objN2 = mVar.N();
                if (zP || objN2 == aVar3.a()) {
                    objN2 = new Function0() { // from class: ij0.i3
                        public final Object invoke() {
                            return l3.k(aVar, function1);
                        }
                    };
                    mVar.G(objN2);
                }
                eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.z.f(aVar2, mVar2, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null), 0.0f, 1, (Object) null), 0.0f, zj0.a.c.a.f(), 1, (Object) null);
                mVar.q();
            } else {
                mVar.s(-1390345880);
                mVar.q();
                eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, zj0.a.c.a.f(), 1, (Object) null);
            }
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float f = zj0.a.c.a.f();
            b2.e.a aVar4 = b2.e.a;
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.s(f, aVar4.g()), aVar4.a(), mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarP);
            z2.g.a aVar5 = z2.g.k0;
            Function0 function0A = aVar5.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar5.e());
            z4.b(mVarA, i0VarF, aVar5.g());
            Function2 function2B = aVar5.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar5.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            function2.invoke(mVar, Integer.valueOf(i2 & 14));
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(ui0.a aVar, Function1 function1) {
        m(aVar, function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ui0.a aVar, Function1 function1, int i, n1.m mVar, int i2) {
        i(aVar, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(ui0.a aVar, Function1<? super n1.a, Unit> function1) {
        if (aVar instanceof ui0.a.c) {
            function1.invoke(n1.a.SubmissionReceipt);
        }
    }
}
