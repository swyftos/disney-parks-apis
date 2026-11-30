package kj0;

import androidx.compose.foundation.layout.i3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import i1.jg;
import i1.p7;
import i1.va;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0120v;
import l2.SMIStringResource;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "", "o", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ln1/m;I)V", TextBundle.TEXT_ENTRY, "Lkotlin/Function0;", "icon", "p", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "k", "(Ln1/m;I)V", "x", "m", "z", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ln1/m;I)V", "Ll2/d;", "Landroidx/compose/ui/graphics/i0;", "tint", "v", "(Ll2/d;JLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final Unit A(ConversationEntry conversationEntry, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        z(conversationEntry, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void k(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(69587870);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(69587870, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormError (FormResponseEntry.kt:74)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            v(zj0.k.k(z7Var, mVarA, i2).m(mVarA, 0), zj0.k.j(z7Var, mVarA, i2).getCommon().getIconError(), mVarA, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.q0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.l(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(int i, n1.m mVar, int i2) {
        k(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(449483090);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(449483090, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormLoading (FormResponseEntry.kt:84)");
            }
            androidx.compose.ui.e eVarR = i3.r(androidx.compose.ui.e.a, zj0.a.b.a.b());
            z7 z7Var = z7.a;
            int i2 = z7.b;
            va.k(eVarR, zj0.k.j(z7Var, mVarA, i2).getChatFeed().getSentBubbleText(), 0.0f, zj0.k.j(z7Var, mVarA, i2).getForm().getFormProgressBarForeground(), 0, 0.0f, mVarA, 6, 52);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.n(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(int i, n1.m mVar, int i2) {
        m(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(@NotNull final String str, @NotNull final ConversationEntry conversationEntry, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(conversationEntry, "entry");
        n1.m mVarA = mVar.A(211898483);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(conversationEntry) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(211898483, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry (FormResponseEntry.kt:37)");
            }
            SMIStringResource sMIStringResourceL = l2.g.l(conversationEntry, mVarA, (i2 >> 3) & 14);
            String primaryText = sMIStringResourceL != null ? sMIStringResourceL.getPrimaryText() : null;
            if (primaryText == null) {
                mVarA.s(-934110372);
            } else {
                mVarA.s(-934110371);
                p(str, primaryText, v1.v.e(1876881301, true, new Function2() { // from class: kj0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return s0.q(conversationEntry, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i2 & 14) | KyberEngine.KyberPolyBytes);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.j0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.r(str, conversationEntry, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void p(final String str, final String str2, final Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-330450866);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-330450866, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry (FormResponseEntry.kt:48)");
            }
            p003jj0.y0.h(null, true, str, null, v1.v.e(-254367990, true, new Function2() { // from class: kj0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.s(function2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), null, 0.0f, false, null, v1.v.e(-1655504561, true, new Function2() { // from class: kj0.m0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.t(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 << 6) & 896) | 805330992, 489);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.n0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.u(str, str2, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q(ConversationEntry conversationEntry, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1876881301, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous>.<anonymous> (FormResponseEntry.kt:39)");
            }
            z(conversationEntry, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, ConversationEntry conversationEntry, int i, n1.m mVar, int i2) {
        o(str, conversationEntry, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-254367990, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous> (FormResponseEntry.kt:53)");
            }
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(i3.d(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), zj0.a.c.a.a(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarI, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            function2.invoke(mVar, 0);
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
    public static final Unit t(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1655504561, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseEntry.<anonymous> (FormResponseEntry.kt:64)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(str, (androidx.compose.ui.e) null, zj0.k.j(z7Var, mVar, i2).getChatFeed().getSentBubbleText(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar, i2).e(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, String str2, Function2 function2, int i, n1.m mVar, int i2) {
        p(str, str2, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    private static final void v(final l2.d dVar, long j, n1.m mVar, final int i, final int i2) {
        int i3;
        final long j2;
        long iconForeground;
        n1.m mVarA = mVar.A(-1699070006);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && mVarA.x(j)) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    iconForeground = zj0.k.j(z7.a, mVarA, z7.b).getCommon().getIconForeground();
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1699070006, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseIcon (FormResponseEntry.kt:115)");
                }
                p7.d(dVar, (String) null, i3.r(androidx.compose.ui.e.a, zj0.a.b.a.b()), C0120v.b(iconForeground, dVar), mVarA, (i3 & 14) | 432, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                j2 = iconForeground;
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            }
            iconForeground = j;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1699070006, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormResponseIcon (FormResponseEntry.kt:115)");
            }
            p7.d(dVar, (String) null, i3.r(androidx.compose.ui.e.a, zj0.a.b.a.b()), C0120v.b(iconForeground, dVar), mVarA, (i3 & 14) | 432, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            j2 = iconForeground;
        } else {
            mVarA.n();
            j2 = j;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.r0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.w(dVar, j2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(l2.d dVar, long j, int i, int i2, n1.m mVar, int i3) {
        v(dVar, j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void x(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2137745817);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2137745817, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.FormSuccess (FormResponseEntry.kt:79)");
            }
            v(zj0.k.k(z7.a, mVarA, z7.b).w(mVarA, 0), 0L, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.y(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(int i, n1.m mVar, int i2) {
        x(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void z(final ConversationEntry conversationEntry, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-1682808987);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(conversationEntry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1682808987, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ResultIcon (FormResponseEntry.kt:93)");
            }
            FormResponseFormat.ResultFormResponseFormat resultFormResponseFormatF = l2.g.f(conversationEntry);
            if (resultFormResponseFormatF instanceof FormResponseFormat.InputsFormResponseFormat) {
                mVarA.s(-1704088937);
                if (a.a[conversationEntry.getStatus().ordinal()] == 1) {
                    mVarA.s(2023241520);
                    k(mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(2023242674);
                    m(mVarA, 0);
                    mVarA.q();
                }
                mVarA.q();
            } else if (resultFormResponseFormatF instanceof FormResponseFormat.ResultFormResponseFormat) {
                mVarA.s(-1703883686);
                FormResult result = resultFormResponseFormatF.getResult();
                if (result instanceof FormResult.FormErrorResult) {
                    mVarA.s(2023248176);
                    k(mVarA, 0);
                    mVarA.q();
                } else {
                    if (!(result instanceof FormResult.FormRecordsResult)) {
                        mVarA.s(2023245992);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(2023250194);
                    x(mVarA, 0);
                    mVarA.q();
                }
                mVarA.q();
            } else {
                mVarA.s(2023251632);
                k(mVarA, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.k0
                public final Object invoke(Object obj, Object obj2) {
                    return s0.A(conversationEntry, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
