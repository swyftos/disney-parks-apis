package l2;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicator;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ProgressIndicatorFormat;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import e3.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.m;
import n1.w;
import nk0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u000e\u001a\u00020\t*\u00020\u00058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\u0004\u0018\u00010\t*\u00020\u00058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0018\u0010\u0012\u001a\u00020\t*\u00020\u00058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lnk0/a$a;", "Lok0/a;", "b", "(Lnk0/a$a;)Lok0/a;", "asInternalModel", "Lnk0/a$d;", "f", "(Lnk0/a$d;)Lnk0/a$d;", "toInactive", "", "a", "(Lnk0/a$d;Ln1/m;I)Ljava/lang/String;", "accessibilityText", "g", "typingIndicatorAccessibilityText", "e", "queuePositionText", "d", "progressIndicatorText", "", "c", "(Lnk0/a$d;)Z", "containsAgent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ChatFeedEntryExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1#2:88\n1761#3,3:89\n*S KotlinDebug\n*F\n+ 1 ChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ChatFeedEntryExtKt\n*L\n86#1:89,3\n*E\n"})
public final class b {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getAccessibilityText")
    @Nullable
    public static final String a(@NotNull a.d dVar, @Nullable m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (w.P()) {
            w.Y(-1444957686, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-accessibilityText> (ChatFeedEntryExt.kt:21)");
        }
        EntryPayload.ProgressIndicatorPayload payload = dVar.getPayload();
        String strB = null;
        if (payload instanceof EntryPayload.ProgressIndicatorPayload) {
            mVar.s(1722930132);
            boolean zB = dVar.b();
            Boolean boolValueOf = Boolean.valueOf(zB);
            if (!zB) {
                boolValueOf = null;
            }
            if (boolValueOf == null) {
                mVar.s(1722930131);
            } else {
                mVar.s(1722930132);
                strB = h.b(nk0.h.smi_progress_indicator_message_accessibility, new Object[]{x.b(dVar.a()), payload.getProgressIndicator().getProgressMessage().getText()}, mVar, 0);
            }
            mVar.q();
            mVar.q();
        } else if (payload instanceof EntryPayload.QueuePositionPayload) {
            mVar.s(1723260933);
            boolean zB2 = dVar.b();
            Boolean boolValueOf2 = Boolean.valueOf(zB2);
            if (!zB2) {
                boolValueOf2 = null;
            }
            if (boolValueOf2 == null) {
                mVar.s(1723260932);
            } else {
                mVar.s(1723260933);
                strB = h.b(nk0.h.smi_progress_indicator_queue_position, new Object[]{Integer.valueOf(((EntryPayload.QueuePositionPayload) payload).getPosition())}, mVar, 0);
            }
            mVar.q();
            mVar.q();
        } else if (payload instanceof EntryPayload.TypingStartedIndicatorPayload) {
            mVar.s(-1329878806);
            strB = g(dVar, mVar, i & 14);
            mVar.q();
        } else if (payload instanceof EntryPayload.TypingStoppedIndicatorPayload) {
            mVar.s(-1329875814);
            strB = h.b(nk0.h.smi_typing_indicator_stop_accessibility, new Object[]{x.b(dVar.a())}, mVar, 0);
            mVar.q();
        } else {
            mVar.s(1723678099);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return strB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final ok0.a b(@NotNull a.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        ok0.a aVar2 = aVar instanceof ok0.a ? (ok0.a) aVar : null;
        if (aVar2 != null) {
            return aVar2;
        }
        a aVarB = g.b(aVar);
        ok0.a aVar3 = aVarB instanceof ok0.a ? (ok0.a) aVarB : null;
        return aVar3 == null ? new ok0.a.c(aVar) : aVar3;
    }

    public static final boolean c(@NotNull a.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        List listA = dVar.a();
        if ((listA instanceof Collection) && listA.isEmpty()) {
            return false;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (((Participant) it.next()).getRoleType() == ParticipantRoleType.Agent) {
                return true;
            }
        }
        return false;
    }

    @JvmName(name = "getProgressIndicatorText")
    @NotNull
    public static final String d(@NotNull a.d dVar, @Nullable m mVar, int i) {
        String strB;
        ProgressIndicator progressIndicator;
        ProgressIndicatorFormat.Text progressMessage;
        String strB2;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (w.P()) {
            w.Y(-1728958966, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-progressIndicatorText> (ChatFeedEntryExt.kt:60)");
        }
        String strE = e(dVar, mVar, i & 14);
        if (strE == null) {
            mVar.s(2126298697);
            int size = dVar.a().size();
            if (size != 1) {
                if (size != 2) {
                    mVar.s(622810324);
                    strB2 = h.a(nk0.h.smi_progress_indicator_multiple_participants, mVar, 0);
                    mVar.q();
                } else {
                    mVar.s(622803815);
                    strB2 = h.b(nk0.h.smi_progress_indicator_two_participants, new Object[]{((Participant) dVar.a().get(0)).getDisplayName(), ((Participant) dVar.a().get(1)).getDisplayName()}, mVar, 0);
                    mVar.q();
                }
                strE = strB2;
            } else {
                mVar.s(2126375453);
                String displayName = ((Participant) CollectionsKt.first(dVar.a())).getDisplayName();
                if (dVar.getEntryType() == ConversationEntryType.ProgressIndicator) {
                    mVar.s(576246708);
                    EntryPayload.ProgressIndicatorPayload payload = dVar.getPayload();
                    strB = null;
                    EntryPayload.ProgressIndicatorPayload progressIndicatorPayload = payload instanceof EntryPayload.ProgressIndicatorPayload ? payload : null;
                    if (progressIndicatorPayload != null && (progressIndicator = progressIndicatorPayload.getProgressIndicator()) != null && (progressMessage = progressIndicator.getProgressMessage()) != null) {
                        strB = progressMessage.getText();
                    }
                    if (strB == null) {
                        mVar.s(-1505428020);
                        strB = h.b(nk0.h.smi_progress_indicator_bot, new Object[]{displayName}, mVar, 0);
                        mVar.q();
                    } else {
                        mVar.s(-1505432050);
                        mVar.q();
                    }
                    mVar.q();
                } else if (((Participant) CollectionsKt.first(dVar.a())).getRoleType() == ParticipantRoleType.Chatbot) {
                    mVar.s(-1505422548);
                    strB = h.b(nk0.h.smi_progress_indicator_bot, new Object[]{displayName}, mVar, 0);
                    mVar.q();
                } else {
                    mVar.s(-1505418853);
                    strB = h.b(nk0.h.smi_progress_indicator_single_participant, new Object[]{displayName}, mVar, 0);
                    mVar.q();
                }
                mVar.q();
                strE = strB;
            }
        } else {
            mVar.s(622778958);
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return strE;
    }

    @JvmName(name = "getQueuePositionText")
    @Nullable
    public static final String e(@NotNull a.d dVar, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (w.P()) {
            w.Y(2048925066, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-queuePositionText> (ChatFeedEntryExt.kt:54)");
        }
        EntryPayload.QueuePositionPayload payload = dVar.getPayload();
        String strB = null;
        EntryPayload.QueuePositionPayload queuePositionPayload = payload instanceof EntryPayload.QueuePositionPayload ? payload : null;
        Integer numValueOf = queuePositionPayload != null ? Integer.valueOf(RangesKt.coerceAtLeast(queuePositionPayload.getPosition(), 1)) : null;
        if (numValueOf == null) {
            mVar.s(-548390675);
        } else {
            mVar.s(-548390674);
            strB = h.b(nk0.h.smi_progress_indicator_queue_position, new Object[]{Integer.valueOf(numValueOf.intValue())}, mVar, 0);
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return strB;
    }

    @NotNull
    public static final a.d f(@NotNull a.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return new a.d(dVar, CollectionsKt.emptyList());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getTypingIndicatorAccessibilityText")
    @NotNull
    public static final String g(@NotNull a.d dVar, @Nullable m mVar, int i) throws NoWhenBranchMatchedException {
        String strB;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (w.P()) {
            w.Y(221415912, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-typingIndicatorAccessibilityText> (ChatFeedEntryExt.kt:41)");
        }
        boolean zB = dVar.b();
        if (zB) {
            mVar.s(-1967671335);
            strB = h.b(nk0.h.smi_typing_indicator_start_accessibility, new Object[]{x.b(dVar.a())}, mVar, 0);
            mVar.q();
        } else {
            if (zB) {
                mVar.s(-1967672316);
                mVar.q();
                throw new NoWhenBranchMatchedException();
            }
            mVar.s(-1967666060);
            strB = h.b(nk0.h.smi_typing_indicator_stop_accessibility, new Object[]{x.b(dVar.a())}, mVar, 0);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return strB;
    }
}
