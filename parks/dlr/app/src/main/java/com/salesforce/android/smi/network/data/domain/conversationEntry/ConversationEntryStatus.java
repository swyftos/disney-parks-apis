package com.salesforce.android.smi.network.data.domain.conversationEntry;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@i(generateAdapter = BuildConfig.DEBUG)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Sending", "Error", "Sent", "Delivered", "Read", "PreconditionFailedError", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ConversationEntryStatus {
    Sending(0),
    Error(1),
    Sent(2),
    Delivered(3),
    Read(4),
    PreconditionFailedError(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ConversationEntryStatus[] values = values();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus$Companion;", "", "<init>", "()V", "values", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "getValues", "()[Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "[Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "fromValue", "value", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationEntryStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryStatus.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,51:1\n1400#2,2:52\n*S KotlinDebug\n*F\n+ 1 ConversationEntryStatus.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus$Companion\n*L\n48#1:52,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        @NotNull
        public final ConversationEntryStatus fromValue(int value) {
            for (ConversationEntryStatus conversationEntryStatus : getValues()) {
                if (conversationEntryStatus.getValue() == value) {
                    if (conversationEntryStatus == null) {
                        return ConversationEntryStatus.Error;
                    }
                    return conversationEntryStatus;
                }
            }
            conversationEntryStatus = null;
            if (conversationEntryStatus == null) {
                return ConversationEntryStatus.Error;
            }
            return conversationEntryStatus;
        }

        @NotNull
        public final ConversationEntryStatus[] getValues() {
            return ConversationEntryStatus.values;
        }

        private Companion() {
        }
    }

    ConversationEntryStatus(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<ConversationEntryStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
