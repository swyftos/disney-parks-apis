package ak0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import java.util.ArrayList;
import java.util.List;
import k1.d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\f\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "h", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "k", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "text", "Lkotlin/Function0;", "o", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickRepliesEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickRepliesEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/QuickRepliesEntryKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n808#2,11:105\n1282#3,6:116\n1282#3,6:122\n*S KotlinDebug\n*F\n+ 1 QuickRepliesEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/QuickRepliesEntryKt\n*L\n41#1:105,11\n60#1:116,6\n101#1:122,6\n*E\n"})
public final class w1 {
    public static final void h(final List<? extends OptionItem.TypedOptionItem> list, final Message message, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        Composer composerD = composer.D(1535998657);
        if ((i & 6) == 0) {
            i2 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(message) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1535998657, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesEntry (QuickRepliesEntry.kt:34)");
            }
            y.d.g(message == null, (Modifier) null, androidx.compose.animation.h.a.a(), androidx.compose.animation.f.q((z.h0) null, 0.0f, 3, (Object) null), (String) null, s1.v.e(-1884230247, true, new Function3() { // from class: ak0.p1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.i(list, function1, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 199680, 18);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.q1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.j(list, message, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, Function1 function1, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1884230247, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesEntry.<anonymous> (QuickRepliesEntry.kt:40)");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                arrayList.add(obj);
            }
        }
        k(arrayList, function1, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(List list, Message message, Function1 function1, int i, Composer composer, int i2) {
        h(list, message, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void k(final List<OptionItem.TypedOptionItem.TitleOptionItem> list, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        Composer composerD = composer.D(660885558);
        if ((i & 6) == 0) {
            i2 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(660885558, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesFlowRow (QuickRepliesEntry.kt:48)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierP = androidx.compose.foundation.layout.o2.p(modifierH, 0.0f, cVar.f(), 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            float f = cVar.f();
            y1.e.a aVar = y1.e.a;
            androidx.compose.foundation.layout.x0.g(modifierP, iVar.s(f, aVar.k()), iVar.t(cVar.f(), aVar.l()), (y1.e.c) null, 0, 0, s1.v.e(1601216283, true, new Function3() { // from class: ak0.r1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.l(list, function1, (androidx.compose.foundation.layout.j1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 1573302, 56);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.s1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.n(list, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(List list, final Function1 function1, androidx.compose.foundation.layout.j1 j1Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(j1Var, "$this$FlowRow");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1601216283, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickRepliesFlowRow.<anonymous> (QuickRepliesEntry.kt:57)");
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) list.get(i2);
                String title = titleOptionItem.getTitleItem().getTitle();
                boolean zChanged = composer.changed(function1) | composer.R(titleOptionItem);
                Object objO = composer.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: ak0.t1
                        public final Object invoke() {
                            return w1.m(function1, titleOptionItem);
                        }
                    };
                    composer.I(objO);
                }
                o(title, (Function0) objO, composer, 0);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list, Function1 function1, int i, Composer composer, int i2) {
        k(list, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void o(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-118455490);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-118455490, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickReplyButton (QuickRepliesEntry.kt:68)");
            }
            g1.s0 s0Var = g1.s0.a;
            u7 u7Var = u7.a;
            int i3 = u7.b;
            g1.z0.m(function0, (Modifier) null, false, n0.h.d(pk0.a.d.a.a()), s0Var.b(pk0.k.j(u7Var, composerD, i3).getChatFeed().getReceivedBubbleBackground(), pk0.k.j(u7Var, composerD, i3).getCommon().getButtonText(), pk0.k.j(u7Var, composerD, i3).getChatFeed().getReceivedBubbleBackground(), pk0.k.j(u7Var, composerD, i3).getCommon().getButtonDisabledText(), composerD, g1.s0.r << 12, 0), (g1.t0) null, androidx.compose.foundation.u.a(pk0.a.f.a.a(), pk0.k.j(u7Var, composerD, i3).getChatFeed().getQuickReplyBorder()), androidx.compose.foundation.layout.o2.e(pk0.a.c.a.b()), (e0.m) null, s1.v.e(676596705, true, new Function3() { // from class: ak0.u1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w1.p(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 817889280, 294);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.v1
                public final Object invoke(Object obj, Object obj2) {
                    return w1.q(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(676596705, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.QuickReplyButton.<anonymous> (QuickRepliesEntry.kt:83)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composer, u7.b).c(), composer, 0, 0, 131070);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, Function0 function0, int i, Composer composer, int i2) {
        o(str, function0, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
