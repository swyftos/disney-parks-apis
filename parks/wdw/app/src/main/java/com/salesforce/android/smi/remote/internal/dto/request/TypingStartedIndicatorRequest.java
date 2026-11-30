package com.salesforce.android.smi.remote.internal.dto.request;

import com.squareup.moshi.JsonClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest;", "", "conversationId", "Ljava/util/UUID;", "id", "", "entryType", "Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest$EntryType;", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest$EntryType;)V", "getConversationId", "()Ljava/util/UUID;", "getId", "()Ljava/lang/String;", "getEntryType", "()Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest$EntryType;", "EntryType", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypingStartedIndicatorRequest {

    @Nullable
    private final transient UUID conversationId;

    @NotNull
    private final EntryType entryType;

    @NotNull
    private final String id;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest$EntryType;", "", "<init>", "(Ljava/lang/String;I)V", "TypingIndicator", "TypingStartedIndicator", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum EntryType {
        TypingIndicator,
        TypingStartedIndicator;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EntryType> getEntries() {
            return $ENTRIES;
        }
    }

    public TypingStartedIndicatorRequest() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final EntryType getEntryType() {
        return this.entryType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public TypingStartedIndicatorRequest(@Nullable UUID uuid, @NotNull String str, @NotNull EntryType entryType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        this.conversationId = uuid;
        this.id = str;
        this.entryType = entryType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypingStartedIndicatorRequest(UUID uuid, String str, EntryType entryType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        uuid = (i & 1) != 0 ? null : uuid;
        if ((i & 2) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(uuid, str, (i & 4) != 0 ? EntryType.TypingStartedIndicator : entryType);
    }
}
