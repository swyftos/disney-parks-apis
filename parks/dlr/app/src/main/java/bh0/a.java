package bh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lbh0/a;", "", "<init>", "()V", "b", "a", "c", "Lbh0/a$a;", "Lbh0/a$b;", "Lbh0/a$c;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: bh0.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbh0/a$a;", "Lbh0/a;", "Lli0/a$a;", "event", "<init>", "(Lli0/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lli0/a$a;", "getEvent", "()Lli0/a$a;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Connection extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final li0.a.AbstractC0059a event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connection(@NotNull li0.a.AbstractC0059a abstractC0059a) {
            super(null);
            Intrinsics.checkNotNullParameter(abstractC0059a, "event");
            this.event = abstractC0059a;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connection) && Intrinsics.areEqual(this.event, ((Connection) other).event);
        }

        public int hashCode() {
            return this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "Connection(event=" + this.event + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lbh0/a$b;", "Lbh0/a;", "Ljava/util/UUID;", "conversationId", "<init>", "(Ljava/util/UUID;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "d", "b", "c", "Lbh0/a$b$a;", "Lbh0/a$b$b;", "Lbh0/a$b$c;", "Lbh0/a$b$d;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class b extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final UUID conversationId;

        /* JADX INFO: renamed from: bh0.a$b$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lbh0/a$b$a;", "Lbh0/a$b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Entry extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final ConversationEntry conversationEntry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Entry(@NotNull ConversationEntry conversationEntry) {
                super(conversationEntry.getConversationId(), null);
                Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
                this.conversationEntry = conversationEntry;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ConversationEntry getConversationEntry() {
                return this.conversationEntry;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Entry) && Intrinsics.areEqual(this.conversationEntry, ((Entry) other).conversationEntry);
            }

            public int hashCode() {
                return this.conversationEntry.hashCode();
            }

            @NotNull
            public String toString() {
                return "Entry(conversationEntry=" + this.conversationEntry + ")";
            }
        }

        /* JADX INFO: renamed from: bh0.a$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lbh0/a$b$b;", "Lbh0/a$b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ProgressIndicator extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final ConversationEntry conversationEntry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProgressIndicator(@NotNull ConversationEntry conversationEntry) {
                super(conversationEntry.getConversationId(), null);
                Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
                this.conversationEntry = conversationEntry;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ConversationEntry getConversationEntry() {
                return this.conversationEntry;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProgressIndicator) && Intrinsics.areEqual(this.conversationEntry, ((ProgressIndicator) other).conversationEntry);
            }

            public int hashCode() {
                return this.conversationEntry.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProgressIndicator(conversationEntry=" + this.conversationEntry + ")";
            }
        }

        /* JADX INFO: renamed from: bh0.a$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lbh0/a$b$c;", "Lbh0/a$b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class QueuePosition extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final ConversationEntry conversationEntry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QueuePosition(@NotNull ConversationEntry conversationEntry) {
                super(conversationEntry.getConversationId(), null);
                Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
                this.conversationEntry = conversationEntry;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ConversationEntry getConversationEntry() {
                return this.conversationEntry;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof QueuePosition) && Intrinsics.areEqual(this.conversationEntry, ((QueuePosition) other).conversationEntry);
            }

            public int hashCode() {
                return this.conversationEntry.hashCode();
            }

            @NotNull
            public String toString() {
                return "QueuePosition(conversationEntry=" + this.conversationEntry + ")";
            }
        }

        public /* synthetic */ b(UUID uuid, DefaultConstructorMarker defaultConstructorMarker) {
            this(uuid);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final UUID getConversationId() {
            return this.conversationId;
        }

        private b(UUID uuid) {
            super(null);
            this.conversationId = uuid;
        }

        /* JADX INFO: renamed from: bh0.a$b$d, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lbh0/a$b$d;", "Lbh0/a$b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "Lbh0/b;", "Lcom/salesforce/android/smi/core/data/domain/conversationEntry/entryPayload/event/typing/TypingIndicatorStatus;", "status", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lbh0/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "getConversationEntry", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "c", "Lbh0/b;", "getStatus", "()Lbh0/b;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Deprecated(message = "Use [ProgressIndicator] instead")
        public static final /* data */ class TypingIndicator extends b {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final ConversationEntry conversationEntry;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            private final bh0.b status;

            /* JADX INFO: renamed from: bh0.a$b$d$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final /* synthetic */ class C0003a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[ConversationEntryType.values().length];
                    try {
                        iArr[ConversationEntryType.TypingStoppedIndicator.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ TypingIndicator(ConversationEntry conversationEntry, bh0.b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    bVar = C0003a.a[conversationEntry.getEntryType().ordinal()] == 1 ? bh0.b.Stopped : bh0.b.Started;
                }
                this(conversationEntry, bVar);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TypingIndicator)) {
                    return false;
                }
                TypingIndicator typingIndicator = (TypingIndicator) other;
                return Intrinsics.areEqual(this.conversationEntry, typingIndicator.conversationEntry) && this.status == typingIndicator.status;
            }

            public int hashCode() {
                return (this.conversationEntry.hashCode() * 31) + this.status.hashCode();
            }

            @NotNull
            public String toString() {
                return "TypingIndicator(conversationEntry=" + this.conversationEntry + ", status=" + this.status + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TypingIndicator(@NotNull ConversationEntry conversationEntry, @NotNull bh0.b bVar) {
                super(conversationEntry.getConversationId(), null);
                Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
                Intrinsics.checkNotNullParameter(bVar, "status");
                this.conversationEntry = conversationEntry;
                this.status = bVar;
            }
        }
    }

    /* JADX INFO: renamed from: bh0.a$c, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lbh0/a$c;", "Lbh0/a;", "", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "b", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "c", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String message;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull String str, @NotNull Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(exc, "exception");
            this.message = str;
            this.exception = exc;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.exception, error.exception);
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ", exception=" + this.exception + ")";
        }

        public /* synthetic */ Error(String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? new Exception("Unknown Exception") : exc);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}
