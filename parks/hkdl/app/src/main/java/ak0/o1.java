package ak0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import g3.z2;
import java.util.Iterator;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import o0.i3;
import p003zj0.C0111h;
import rk0.ChatFeedBranding;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a-\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lkj0/a$d;", "progressIndicatorModel", "queuePosition", "", "useProgressIndicatorForAgent", "", "q", "(Lkj0/a$d;Lkj0/a$d;ZLandroidx/compose/runtime/Composer;II)V", "entry", "i", "(Lkj0/a$d;Landroidx/compose/runtime/Composer;I)V", "progressIndicator", "s", "(Lkj0/a$d;Lkj0/a$d;Landroidx/compose/runtime/Composer;I)V", "l", "k", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicatorEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicatorEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ProgressIndicatorEntryKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n99#2:181\n96#2,9:182\n106#2:221\n99#2:267\n95#2,10:268\n106#2:309\n99#2,6:320\n106#2:356\n80#3,6:191\n87#3,3:206\n90#3,2:215\n94#3:220\n80#3,6:240\n87#3,3:255\n90#3,2:264\n80#3,6:278\n87#3,3:293\n90#3,2:302\n94#3:308\n94#3:312\n80#3,6:326\n87#3,3:341\n90#3,2:350\n94#3:355\n391#4,9:197\n400#4,3:217\n391#4,9:246\n400#4:266\n391#4,9:284\n400#4:304\n401#4,2:306\n401#4,2:310\n391#4,9:332\n400#4,3:352\n4360#5,6:209\n4360#5,6:258\n4360#5,6:296\n4360#5,6:344\n1878#6,3:222\n774#6:357\n865#6,2:358\n1563#6:360\n1634#6,3:361\n1282#7,6:225\n1282#7,6:314\n87#8:231\n85#8,8:232\n94#8:313\n1#9:305\n*S KotlinDebug\n*F\n+ 1 ProgressIndicatorEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ProgressIndicatorEntryKt\n*L\n47#1:181\n47#1:182,9\n47#1:221\n104#1:267\n104#1:268,10\n104#1:309\n138#1:320,6\n138#1:356\n47#1:191,6\n47#1:206,3\n47#1:215,2\n47#1:220\n87#1:240,6\n87#1:255,3\n87#1:264,2\n104#1:278,6\n104#1:293,3\n104#1:302,2\n104#1:308\n87#1:312\n138#1:326,6\n138#1:341,3\n138#1:350,2\n138#1:355\n47#1:197,9\n47#1:217,3\n87#1:246,9\n87#1:266\n104#1:284,9\n104#1:304\n104#1:306,2\n87#1:310,2\n138#1:332,9\n138#1:352,3\n47#1:209,6\n87#1:258,6\n104#1:296,6\n138#1:344,6\n61#1:222,3\n173#1:357\n173#1:358,2\n174#1:360\n174#1:361,3\n89#1:225,6\n141#1:314,6\n87#1:231\n87#1:232,8\n87#1:313\n*E\n"})
public final class o1 {
    private static final void i(final kj0.a.d dVar, Composer composer, final int i) {
        int i2;
        Iterator it;
        int i3;
        int i4;
        Composer composerD = composer.D(-463153669);
        if ((i & 6) == 0) {
            i2 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = 0;
        int i6 = 1;
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-463153669, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.EllipsesTypingIndicator (ProgressIndicatorEntry.kt:59)");
            }
            composerD.v(1585926505);
            Iterator it2 = CollectionsKt.take(dVar.a(), 4).iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Participant participant = (Participant) next;
                if (i7 < 0 || i7 >= 3) {
                    it = it2;
                    i3 = i5;
                    i4 = i6;
                    if (i7 == 3) {
                        composerD.v(-1725406146);
                        k1.q1.G(0.0f, composerD, i3, i4);
                        composerD.t();
                    } else {
                        composerD.v(-1725404757);
                        composerD.t();
                    }
                } else {
                    composerD.v(-1725408946);
                    it = it2;
                    i4 = i6;
                    i3 = i5;
                    k1.q1.D(participant.getDisplayName(), participant.getRoleType(), false, 0.0f, null, 0L, 0L, false, composerD, 0, 252);
                    composerD.t();
                }
                i6 = i4;
                i5 = i3;
                i7 = i8;
                it2 = it;
            }
            composerD.t();
            p003zj0.y0.h(androidx.compose.foundation.layout.o2.r(Modifier.a, pk0.a.c.a.e(), 0.0f, 0.0f, 0.0f, 14, (Object) null), false, dVar.getEntryId(), null, null, null, pk0.a.a.a(), false, null, y.a.b(), composerD, 806879286, 440);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.l1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.j(dVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(kj0.a.d dVar, int i, Composer composer, int i2) {
        i(dVar, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void k(final kj0.a.d dVar, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composer2;
        float fA;
        Composer composerD = composer.D(908419708);
        if ((i & 6) == 0) {
            i2 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(908419708, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator (ProgressIndicatorEntry.kt:133)");
            }
            ChatFeedBranding chatFeed = pk0.k.j(u7.a, composerD, u7.b).getChatFeed();
            int i3 = i2 & 14;
            final String strA = i2.b.a(dVar, composerD, i3);
            if (strA == null) {
                strA = i2.k.a(StringCompanionObject.INSTANCE);
            }
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composerD.changed(strA);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ak0.m1
                    public final Object invoke(Object obj) {
                        return o1.o(strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierC = d3.u.c(aVar, (Function1) objO);
            boolean zB = dVar.b();
            if (zB) {
                fA = pk0.a.c.a.e();
            } else {
                if (zB) {
                    throw new NoWhenBranchMatchedException();
                }
                fA = pk0.a.f.a.a();
            }
            Modifier modifierH = g3.h(androidx.compose.foundation.layout.o2.p(modifierC, 0.0f, fA, 1, (Object) null), 0.0f, 1, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.f()), y1.e.a.i(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            C0111h.d(0, composerD, 0, 1);
            composer2 = composerD;
            af.g(i2.b.d(dVar, composerD, i3), (Modifier) null, chatFeed.getProgressIndicatorText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.d.a(), composer2, 0, 12582912, 131066);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.n1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.p(dVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void l(final kj0.a.d dVar, final kj0.a.d dVar2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(868581081);
        if ((i & 6) == 0) {
            i2 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(dVar2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(868581081, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator (ProgressIndicatorEntry.kt:119)");
            }
            boolean z = (dVar != null && dVar.b()) || (dVar2 != null && dVar2.b());
            mj0.e eVar = mj0.e.a;
            y.d.g(z, (Modifier) null, mj0.e.h(eVar, 500, 0, r1, null), mj0.e.n(eVar, 500, 0, 2, null), (String) null, s1.v.e(345161137, true, new Function3() { // from class: ak0.h1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o1.m(dVar, dVar2, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 196608, 18);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.i1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.n(dVar, dVar2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit m(kj0.a.d dVar, kj0.a.d dVar2, y.e eVar, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(345161137, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicator.<anonymous> (ProgressIndicatorEntry.kt:125)");
        }
        if (dVar == null || !dVar.b()) {
            if (dVar2 == null || !dVar2.b()) {
                composer.v(538240977);
            } else {
                composer.v(987375761);
                k(dVar2, composer, 0);
            }
            composer.t();
        } else {
            composer.v(987373077);
            k(dVar, composer, 0);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(kj0.a.d dVar, kj0.a.d dVar2, int i, Composer composer, int i2) {
        l(dVar, dVar2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.j0(f0Var, d3.g.b.a());
        d3.d0.r0(f0Var, str);
        d3.d0.d0(f0Var, str);
        d3.d0.C0(f0Var, Float.MAX_VALUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(kj0.a.d dVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        k(dVar, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void q(final kj0.a.d dVar, final kj0.a.d dVar2, boolean z, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Composer composerD = composer.D(-1616443489);
        if ((i & 6) == 0) {
            i3 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(dVar2) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        boolean z2 = false;
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                z = true;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1616443489, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ProgressIndicatorEntry (ProgressIndicatorEntry.kt:45)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f3 f3Var = f3.a;
            if (!z && dVar != null && i2.b.c(dVar) && dVar.c()) {
                z2 = true;
            }
            if (z2) {
                composerD.v(1414303697);
                s(dVar, dVar2, composerD, i3 & 126);
                composerD.t();
            } else {
                if (z2) {
                    composerD.v(1414297244);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(1414306131);
                l(dVar, dVar2, composerD, i3 & 126);
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final boolean z3 = z;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.g1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.r(dVar, dVar2, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(kj0.a.d dVar, kj0.a.d dVar2, boolean z, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        q(dVar, dVar2, z, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void s(final kj0.a.d dVar, final kj0.a.d dVar2, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final String strG;
        float fA;
        Composer composerD = composer.D(146151631);
        if ((i & 6) == 0) {
            i2 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(dVar2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(146151631, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TypingIndicator (ProgressIndicatorEntry.kt:83)");
            }
            if (dVar == null) {
                composerD.v(-1093408558);
                composerD.t();
                strG = null;
            } else {
                composerD.v(-1282197233);
                strG = i2.b.g(dVar, composerD, i2 & 14);
                composerD.t();
            }
            if (strG == null) {
                strG = i2.k.a(StringCompanionObject.INSTANCE);
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            boolean zChanged = composerD.changed(strG);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ak0.j1
                    public final Object invoke(Object obj) {
                        return o1.t(strG, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierC = d3.u.c(modifierH, (Function1) objO);
            boolean z = dVar != null && dVar.b();
            if (z) {
                fA = pk0.a.c.a.e();
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                fA = pk0.a.f.a.a();
            }
            Modifier modifierP = androidx.compose.foundation.layout.o2.p(modifierC, 0.0f, fA, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            pk0.a.c cVar = pk0.a.c.a;
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(cVar.f());
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(fVarR, aVar2.k(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierP);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            u2.d0 d0VarB = b3.b(iVar.r(cVar.e()), aVar2.a(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            if (dVar == null) {
                composerD.v(-1958336474);
            } else {
                composerD.v(-1958336473);
                i(dVar, composerD, i2 & 14);
            }
            composerD.t();
            composerD.l();
            if (dVar2 == null || !dVar2.b()) {
                composerD.v(-1308913859);
            } else {
                composerD.v(-1303873755);
                k(dVar2, composerD, (i2 >> 3) & 14);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.k1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.u(dVar, dVar2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.j0(f0Var, d3.g.b.a());
        d3.d0.r0(f0Var, str);
        d3.d0.d0(f0Var, str);
        d3.d0.C0(f0Var, Float.MAX_VALUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit u(kj0.a.d dVar, kj0.a.d dVar2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        s(dVar, dVar2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
