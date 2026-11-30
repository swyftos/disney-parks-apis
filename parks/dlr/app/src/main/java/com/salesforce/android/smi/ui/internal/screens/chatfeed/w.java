package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0016B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/w;", "", "", "dateBreakThreshold", "dateBreakLatestThreshold", "footerBreakThreshold", "", "openedTimestamp", "<init>", "(IIIJ)V", "Lui0/a;", "before", "after", "b", "(Lui0/a;Lui0/a;)Lui0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "conversation", "Lui0/a$c;", "c", "(Lui0/a;Lui0/a;Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Lui0/a$c;", "Lvi0/a$b;", "", "a", "(Lvi0/a$b;Lvi0/a$b;)V", "I", "d", "J", "e", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedSeparators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedSeparators.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/ChatFeedSeparators\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int dateBreakThreshold;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int dateBreakLatestThreshold;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int footerBreakThreshold;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long openedTimestamp;

    public w(int i, int i2, int i3, long j) {
        this.dateBreakThreshold = i;
        this.dateBreakLatestThreshold = i2;
        this.footerBreakThreshold = i3;
        this.openedTimestamp = j;
    }

    public final void a(@Nullable vi0.a.b before, @Nullable vi0.a.b after) {
        if (before != null && !before.getIsOutboundEntry() && after != null && !after.getIsOutboundEntry() && !Intrinsics.areEqual(before.getSender().getSubject(), after.getSender().getSubject())) {
            before.d(true);
            return;
        }
        if (before != null && before.getIsOutboundEntry() && before.getStatus() == ConversationEntryStatus.Error) {
            before.d(true);
            return;
        }
        if (before != null && before.getIsOutboundEntry() && after != null && after.getIsOutboundEntry() && after.getStatus() == ConversationEntryStatus.Error) {
            before.d(true);
            return;
        }
        if (before != null && before.getIsOutboundEntry() && (after == null || !after.getIsOutboundEntry())) {
            before.d(true);
            return;
        }
        if (before != null && !before.getIsOutboundEntry() && (after == null || after.getIsOutboundEntry())) {
            before.d(true);
            return;
        }
        if (before != null && before.getIsOutboundEntry() && after != null && after.getIsOutboundEntry() && yi0.c.a.b(before.getTimestamp(), after.getTimestamp()) > this.footerBreakThreshold) {
            before.d(true);
            return;
        }
        if (before != null && !before.getIsOutboundEntry() && after != null && !after.getIsOutboundEntry() && yi0.c.a.b(before.getTimestamp(), after.getTimestamp()) > this.footerBreakThreshold) {
            before.d(true);
        } else if (before != null) {
            before.d(false);
        }
    }

    @Nullable
    public final ui0.a b(@Nullable ui0.a before, @Nullable ui0.a after) {
        if (after == null || before == null) {
            return null;
        }
        yi0.c cVar = yi0.c.a;
        if (cVar.c(before.getTimestamp(), after.getTimestamp())) {
            return new ui0.a.b(after.getTimestamp());
        }
        if (cVar.e(before.getTimestamp()) && cVar.b(after.getTimestamp(), this.openedTimestamp) >= this.dateBreakLatestThreshold && cVar.b(before.getTimestamp(), after.getTimestamp()) >= this.dateBreakThreshold) {
            return new ui0.a.b(after.getTimestamp());
        }
        return null;
    }

    @Nullable
    public final ui0.a.c c(@Nullable ui0.a before, @Nullable ui0.a after, @NotNull Conversation conversation) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if ((l2.h.b(conversation) && l2.h.a(conversation)) || l2.h.c(conversation)) {
            Long preChatSubmissionTimestamp = conversation.getPreChatSubmissionTimestamp();
            lValueOf = Long.valueOf(preChatSubmissionTimestamp != null ? preChatSubmissionTimestamp.longValue() : 0L);
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        boolean z = true;
        boolean z2 = before == null || lValueOf.longValue() > before.getTimestamp();
        if (after != null) {
            z = lValueOf.longValue() <= after.getTimestamp();
        }
        if (z2 && z) {
            return new ui0.a.c(lValueOf.longValue());
        }
        return null;
    }

    public /* synthetic */ w(int i, int i2, int i3, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 3600 : i, (i4 & 2) != 0 ? 3600 : i2, (i4 & 4) != 0 ? 120 : i3, (i4 & 8) != 0 ? new Date().getTime() : j);
    }
}
