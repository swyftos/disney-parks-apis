package ak0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.k7;
import g1.qa;
import g1.u7;
import i2.C0108v;
import i2.SMIStringResource;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "", "o", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Landroidx/compose/runtime/Composer;I)V", "text", "Lkotlin/Function0;", "icon", "p", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "k", "(Landroidx/compose/runtime/Composer;I)V", "x", "m", "z", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Landroidx/compose/runtime/Composer;I)V", "Li2/d;", "Landroidx/compose/ui/graphics/i0;", "tint", "v", "(Li2/d;JLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormResponseEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormResponseEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormResponseEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,142:1\n70#2:143\n68#2,8:144\n77#2:182\n80#3,6:152\n87#3,3:167\n90#3,2:176\n94#3:181\n391#4,9:158\n400#4,3:178\n4360#5,6:170\n*S KotlinDebug\n*F\n+ 1 FormResponseEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/FormResponseEntryKt\n*L\n54#1:143\n54#1:144,8\n54#1:182\n54#1:152,6\n54#1:167,3\n54#1:176,2\n54#1:181\n54#1:158,9\n54#1:178,3\n54#1:170,6\n*E\n"})
public final class s0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConversationEntryStatus.values().length];
            try {
                iArr[ConversationEntryStatus.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit A(ConversationEntry conversationEntry, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        z(conversationEntry, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void k(Composer composer, final int i) {
        Composer composerD = composer.D(69587870);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(69587870, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormError (FormResponseEntry.kt:74)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            v(pk0.k.k(u7Var, composerD, i2).m(composerD, 0), pk0.k.j(u7Var, composerD, i2).getCommon().getIconError(), composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.q0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.l(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(int i, Composer composer, int i2) {
        k(composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(Composer composer, final int i) {
        Composer composerD = composer.D(449483090);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(449483090, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormLoading (FormResponseEntry.kt:84)");
            }
            Modifier modifierR = g3.r(Modifier.a, pk0.a.b.a.b());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            qa.k(modifierR, pk0.k.j(u7Var, composerD, i2).getChatFeed().getSentBubbleText(), 0.0f, pk0.k.j(u7Var, composerD, i2).getForm().getFormProgressBarForeground(), 0, 0.0f, composerD, 6, 52);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.n(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(int i, Composer composer, int i2) {
        m(composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(final String str, final ConversationEntry conversationEntry, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(conversationEntry, "entry");
        Composer composerD = composer.D(211898483);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(conversationEntry) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(211898483, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry (FormResponseEntry.kt:37)");
            }
            SMIStringResource sMIStringResourceL = i2.g.l(conversationEntry, composerD, (i2 >> 3) & 14);
            String primaryText = sMIStringResourceL != null ? sMIStringResourceL.getPrimaryText() : null;
            if (primaryText == null) {
                composerD.v(-934110372);
            } else {
                composerD.v(-934110371);
                p(str, primaryText, s1.v.e(1876881301, true, new Function2() { // from class: ak0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return s0.q(conversationEntry, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i2 & 14) | 384);
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.j0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.r(str, conversationEntry, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void p(final String str, final String str2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-330450866);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-330450866, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry (FormResponseEntry.kt:48)");
            }
            p003zj0.y0.h(null, true, str, null, s1.v.e(-254367990, true, new Function2() { // from class: ak0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.s(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), null, 0.0f, false, null, s1.v.e(-1655504561, true, new Function2() { // from class: ak0.m0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.t(str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 << 6) & 896) | 805330992, 489);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.n0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.u(str, str2, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q(ConversationEntry conversationEntry, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1876881301, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous>.<anonymous> (FormResponseEntry.kt:39)");
            }
            z(conversationEntry, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, ConversationEntry conversationEntry, int i, Composer composer, int i2) {
        o(str, conversationEntry, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-254367990, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous> (FormResponseEntry.kt:53)");
            }
            Modifier modifierR = androidx.compose.foundation.layout.o2.r(g3.d(Modifier.a, 0.0f, 1, (Object) null), pk0.a.c.a.a(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1655504561, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous> (FormResponseEntry.kt:64)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            af.g(str, (Modifier) null, pk0.k.j(u7Var, composer, i2).getChatFeed().getSentBubbleText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer, i2).c(), composer, 0, 0, 131066);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, String str2, Function2 function2, int i, Composer composer, int i2) {
        p(str, str2, function2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    private static final void v(final i2.d dVar, long j, Composer composer, final int i, final int i2) {
        int i3;
        final long j2;
        long iconForeground;
        Composer composerD = composer.D(-1699070006);
        if ((i & 6) == 0) {
            i3 = (composerD.R(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerD.A(j)) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    iconForeground = pk0.k.j(u7.a, composerD, u7.b).getCommon().getIconForeground();
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1699070006, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseIcon (FormResponseEntry.kt:115)");
                }
                k7.d(dVar, (String) null, g3.r(Modifier.a, pk0.a.b.a.b()), C0108v.b(iconForeground, dVar), composerD, (i3 & 14) | 432, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j2 = iconForeground;
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            }
            iconForeground = j;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1699070006, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseIcon (FormResponseEntry.kt:115)");
            }
            k7.d(dVar, (String) null, g3.r(Modifier.a, pk0.a.b.a.b()), C0108v.b(iconForeground, dVar), composerD, (i3 & 14) | 432, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j2 = iconForeground;
        } else {
            composerD.r();
            j2 = j;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.r0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.w(dVar, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(i2.d dVar, long j, int i, int i2, Composer composer, int i3) {
        v(dVar, j, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void x(Composer composer, final int i) {
        Composer composerD = composer.D(2137745817);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2137745817, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormSuccess (FormResponseEntry.kt:79)");
            }
            v(pk0.k.k(u7.a, composerD, u7.b).w(composerD, 0), 0L, composerD, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.y(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(int i, Composer composer, int i2) {
        x(composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void z(final ConversationEntry conversationEntry, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-1682808987);
        if ((i & 6) == 0) {
            i2 = (composerD.R(conversationEntry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1682808987, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ResultIcon (FormResponseEntry.kt:93)");
            }
            FormResponseFormat.ResultFormResponseFormat resultFormResponseFormatF = i2.g.f(conversationEntry);
            if (resultFormResponseFormatF instanceof FormResponseFormat.InputsFormResponseFormat) {
                composerD.v(-1704088937);
                if (a.a[conversationEntry.getStatus().ordinal()] == 1) {
                    composerD.v(2023241520);
                    k(composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(2023242674);
                    m(composerD, 0);
                    composerD.t();
                }
                composerD.t();
            } else if (resultFormResponseFormatF instanceof FormResponseFormat.ResultFormResponseFormat) {
                composerD.v(-1703883686);
                FormResult result = resultFormResponseFormatF.getResult();
                if (result instanceof FormResult.FormErrorResult) {
                    composerD.v(2023248176);
                    k(composerD, 0);
                    composerD.t();
                } else {
                    if (!(result instanceof FormResult.FormRecordsResult)) {
                        composerD.v(2023245992);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(2023250194);
                    x(composerD, 0);
                    composerD.t();
                }
                composerD.t();
            } else {
                composerD.v(2023251632);
                k(composerD, 0);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.k0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.A(conversationEntry, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
