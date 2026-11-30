package kj0;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.jg;
import i1.z7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\f\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "h", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "k", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "", TextBundle.TEXT_ENTRY, "Lkotlin/Function0;", "o", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickRepliesEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickRepliesEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/QuickRepliesEntryKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n808#2,11:105\n1282#3,6:116\n1282#3,6:122\n*S KotlinDebug\n*F\n+ 1 QuickRepliesEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/QuickRepliesEntryKt\n*L\n41#1:105,11\n60#1:116,6\n101#1:122,6\n*E\n"})
public final class w1 {
    public static final void h(@NotNull final List<? extends OptionItem.TypedOptionItem> list, @Nullable final Message message, @NotNull final Function1<? super OptionItem, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        n1.m mVarA = mVar.A(1535998657);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(message) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1535998657, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesEntry (QuickRepliesEntry.kt:34)");
            }
            z.d.g(message == null, (androidx.compose.ui.e) null, androidx.compose.animation.h.a.a(), androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null), (String) null, v1.v.e(-1884230247, true, new Function3() { // from class: kj0.p1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.i(list, function1, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 199680, 18);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.q1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.j(list, message, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, Function1 function1, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(-1884230247, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesEntry.<anonymous> (QuickRepliesEntry.kt:40)");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                arrayList.add(obj);
            }
        }
        k(arrayList, function1, mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(List list, Message message, Function1 function1, int i, n1.m mVar, int i2) {
        h(list, message, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void k(@NotNull final List<OptionItem.TypedOptionItem.TitleOptionItem> list, @NotNull final Function1<? super OptionItem, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        n1.m mVarA = mVar.A(660885558);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(660885558, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesFlowRow (QuickRepliesEntry.kt:48)");
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(eVarH, 0.0f, cVar.f(), 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float f = cVar.f();
            b2.e.a aVar = b2.e.a;
            androidx.compose.foundation.layout.y0.g(eVarP, jVar.s(f, aVar.k()), jVar.t(cVar.f(), aVar.l()), (b2.e.c) null, 0, 0, v1.v.e(1601216283, true, new Function3() { // from class: kj0.r1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.l(list, function1, (androidx.compose.foundation.layout.k1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 1573302, 56);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.s1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.n(list, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(List list, final Function1 function1, androidx.compose.foundation.layout.k1 k1Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(k1Var, "$this$FlowRow");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1601216283, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesFlowRow.<anonymous> (QuickRepliesEntry.kt:57)");
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) list.get(i2);
                String title = titleOptionItem.getTitleItem().getTitle();
                boolean zChanged = mVar.changed(function1) | mVar.P(titleOptionItem);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: kj0.t1
                        public final Object invoke() {
                            return w1.m(function1, titleOptionItem);
                        }
                    };
                    mVar.G(objN);
                }
                o(title, (Function0) objN, mVar, 0);
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list, Function1 function1, int i, n1.m mVar, int i2) {
        k(list, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void o(final String str, final Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-118455490);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-118455490, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickReplyButton (QuickRepliesEntry.kt:68)");
            }
            i1.r0 r0Var = i1.r0.a;
            z7 z7Var = z7.a;
            int i3 = z7.b;
            i1.y0.m(function0, (androidx.compose.ui.e) null, false, o0.h.d(zj0.a.d.a.a()), r0Var.b(zj0.k.j(z7Var, mVarA, i3).getChatFeed().getReceivedBubbleBackground(), zj0.k.j(z7Var, mVarA, i3).getCommon().getButtonText(), zj0.k.j(z7Var, mVarA, i3).getChatFeed().getReceivedBubbleBackground(), zj0.k.j(z7Var, mVarA, i3).getCommon().getButtonDisabledText(), mVarA, i1.r0.r << 12, 0), (i1.s0) null, androidx.compose.foundation.u.a(zj0.a.f.a.a(), zj0.k.j(z7Var, mVarA, i3).getChatFeed().getQuickReplyBorder()), androidx.compose.foundation.layout.p2.e(zj0.a.c.a.b()), (f0.m) null, v1.v.e(676596705, true, new Function3() { // from class: kj0.u1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.p(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 >> 3) & 14) | 817889280, 294);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.v1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.q(str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(676596705, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickReplyButton.<anonymous> (QuickRepliesEntry.kt:83)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVar, z7.b).e(), mVar, 0, 0, 131070);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, Function0 function0, int i, n1.m mVar, int i2) {
        o(str, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
