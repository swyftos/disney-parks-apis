package kj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lkj0/a;", "", "", "getContentType", "()Ljava/lang/String;", "contentType", "getKeyId", "keyId", "", "getTimestamp", "()J", "timestamp", "a", "b", "c", "e", "d", "Lkj0/a$a;", "Lkj0/a$b;", "Lkj0/a$c;", "Lkj0/a$e;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: kj0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0007\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\f\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\nR\u0014\u0010\u001f\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010\nR\u0014\u00101\u001a\u00020.8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00109\u001a\u0004\u0018\u0001068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010\nR\u0016\u0010?\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lkj0/a$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lkj0/a;", "conversationEntry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "", "b", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "c", "getKeyId", "keyId", "", "d", "Z", "a", "()Z", "(Z)V", "isLastInGroup", "e", "isOutboundEntry", "f", "isUnread", "getSenderDisplayName", "senderDisplayName", "Ljava/util/UUID;", "getConversationId", "()Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "getSender", "()Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "sender", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "getPayload", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "payload", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "entryType", "getIdentifier", "identifier", "", "getTimestamp", "()J", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "getStatus", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "getError", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "error", "getEntryId", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "getModality", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class C0022a implements ConversationEntry, a {
        private final /* synthetic */ ConversationEntry a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String contentType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String keyId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean isLastInGroup;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean isOutboundEntry;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final boolean isUnread;

        public C0022a(ConversationEntry conversationEntry) {
            Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
            this.a = conversationEntry;
            this.contentType = conversationEntry.getEntryType().name();
            this.keyId = conversationEntry.getIdentifier();
            this.isLastInGroup = true;
            boolean zIsLocal = conversationEntry.getSender().isLocal();
            this.isOutboundEntry = zIsLocal;
            this.isUnread = (zIsLocal || conversationEntry.getStatus() == ConversationEntryStatus.Read || conversationEntry.getEntryType() != ConversationEntryType.Message) ? false : true;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsLastInGroup() {
            return this.isLastInGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsOutboundEntry() {
            return this.isOutboundEntry;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsUnread() {
            return this.isUnread;
        }

        public final void d(boolean z) {
            this.isLastInGroup = z;
        }

        @Override // kj0.a
        public String getContentType() {
            return this.contentType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public UUID getConversationId() {
            return this.a.getConversationId();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getEntryId() {
            return this.a.getEntryId();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public ConversationEntryType getEntryType() {
            return this.a.getEntryType();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public NetworkError getError() {
            return this.a.getError();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getIdentifier() {
            return this.a.getIdentifier();
        }

        @Override // kj0.a
        public String getKeyId() {
            return this.keyId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public Modality getModality() {
            return this.a.getModality();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public EntryPayload getPayload() {
            return this.a.getPayload();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public Participant getSender() {
            return this.a.getSender();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getSenderDisplayName() {
            return this.a.getSenderDisplayName();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public ConversationEntryStatus getStatus() {
            return this.a.getStatus();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public long getTimestamp() {
            return this.a.getTimestamp();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lkj0/a$b;", "Lkj0/a;", "", "timestamp", "<init>", "(J)V", "a", "J", "getTimestamp", "()J", "", "b", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "c", "getKeyId", "keyId", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class b implements a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long timestamp;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String contentType = "DateBreakHeader";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String keyId = "DateBreakHeader-" + UUID.randomUUID();

        public b(long j) {
            this.timestamp = j;
        }

        @Override // kj0.a
        public final String getContentType() {
            return this.contentType;
        }

        @Override // kj0.a
        public String getKeyId() {
            return this.keyId;
        }

        @Override // kj0.a
        public long getTimestamp() {
            return this.timestamp;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lkj0/a$c;", "Lkj0/a;", "", "timestamp", "<init>", "(J)V", "a", "J", "getTimestamp", "()J", "", "b", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "c", "getKeyId", "keyId", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class c implements a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long timestamp;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String contentType = "PreChatReceipt";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String keyId = "PreChatReceipt-" + UUID.randomUUID();

        public c(long j) {
            this.timestamp = j;
        }

        @Override // kj0.a
        public final String getContentType() {
            return this.contentType;
        }

        @Override // kj0.a
        public String getKeyId() {
            return this.keyId;
        }

        @Override // kj0.a
        public long getTimestamp() {
            return this.timestamp;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lkj0/a$d;", "Lkj0/a$e;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "entries", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/List;)V", "", "c", "()Z", "isTypingIndicatorEntry", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class d extends e {

        /* JADX INFO: renamed from: kj0.a$d$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final /* synthetic */ class C0023a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ConversationEntryType.values().length];
                try {
                    iArr[ConversationEntryType.QueuePosition.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConversationEntry conversationEntry, List<? extends ConversationEntry> list) {
            super(conversationEntry, list);
            Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
            Intrinsics.checkNotNullParameter(list, "entries");
        }

        public final boolean c() {
            return getEntryType() == ConversationEntryType.TypingIndicator || getEntryType() == ConversationEntryType.TypingStartedIndicator || getEntryType() == ConversationEntryType.TypingStoppedIndicator;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ d(ConversationEntry conversationEntry, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                list = C0023a.a[conversationEntry.getEntryType().ordinal()] == 1 ? CollectionsKt.listOf(conversationEntry) : CollectionsKt.emptyList();
            }
            this(conversationEntry, list);
        }
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\b\u0010\u000fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u0014\u0010)\u001a\u00020&8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u0010\u0019R\u0014\u0010:\u001a\u0002078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010>\u001a\u0004\u0018\u00010;8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0016\u0010D\u001a\u0004\u0018\u00010A8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lkj0/a$e;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "Lkj0/a;", "conversationEntry", "", "entries", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ljava/util/List;)V", "b", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "", "c", "Z", "()Z", "isActive", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "d", "a", "participants", "", "e", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "f", "getKeyId", "keyId", "", "g", "J", "getTimestamp", "()J", "timestamp", "getSenderDisplayName", "senderDisplayName", "Ljava/util/UUID;", "getConversationId", "()Ljava/util/UUID;", "conversationId", "getSender", "()Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "sender", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "getPayload", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "payload", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "getEntryType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/ConversationEntryType;", "entryType", "getIdentifier", "identifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "getStatus", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "getError", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "error", "getEntryId", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "getModality", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChatFeedEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedEntry.kt\ncom/salesforce/android/smi/ui/ChatFeedEntry$TypingIndicatorModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1563#2:62\n1634#2,3:63\n*S KotlinDebug\n*F\n+ 1 ChatFeedEntry.kt\ncom/salesforce/android/smi/ui/ChatFeedEntry$TypingIndicatorModel\n*L\n42#1:62\n42#1:63,3\n*E\n"})
    public static class e implements ConversationEntry, a {
        private final /* synthetic */ ConversationEntry a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List<ConversationEntry> entries;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isActive;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List<Participant> participants;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String contentType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String keyId;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final long timestamp;

        /* JADX WARN: Multi-variable type inference failed */
        public e(ConversationEntry conversationEntry, List<? extends ConversationEntry> list) {
            Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
            Intrinsics.checkNotNullParameter(list, "entries");
            this.a = conversationEntry;
            this.entries = list;
            this.isActive = !list.isEmpty();
            List<? extends ConversationEntry> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(pj0.g.k((ConversationEntry) it.next()));
            }
            this.participants = arrayList;
            this.contentType = conversationEntry.getEntryType().name();
            this.keyId = conversationEntry.getIdentifier() + "-" + this.isActive;
            this.timestamp = conversationEntry.getTimestamp();
        }

        public final List<Participant> a() {
            return this.participants;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsActive() {
            return this.isActive;
        }

        @Override // kj0.a
        public String getContentType() {
            return this.contentType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public UUID getConversationId() {
            return this.a.getConversationId();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getEntryId() {
            return this.a.getEntryId();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public ConversationEntryType getEntryType() {
            return this.a.getEntryType();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public NetworkError getError() {
            return this.a.getError();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getIdentifier() {
            return this.a.getIdentifier();
        }

        @Override // kj0.a
        public String getKeyId() {
            return this.keyId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public Modality getModality() {
            return this.a.getModality();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public EntryPayload getPayload() {
            return this.a.getPayload();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public Participant getSender() {
            return this.a.getSender();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public String getSenderDisplayName() {
            return this.a.getSenderDisplayName();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public ConversationEntryStatus getStatus() {
            return this.a.getStatus();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry
        public long getTimestamp() {
            return this.timestamp;
        }
    }

    String getContentType();

    String getKeyId();

    long getTimestamp();
}
