package com.salesforce.android.smi.remote.internal.dto.request.acknowledgement;

import com.squareup.moshi.JsonClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/ReadAcknowledgeEntriesRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/AcknowledgementEntry;", "conversationEntryId", "", "conversationId", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;Ljava/util/UUID;)V", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReadAcknowledgeEntriesRequest extends AcknowledgementEntry {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadAcknowledgeEntriesRequest(@NotNull String str, @Nullable UUID uuid) {
        super(str, uuid);
        Intrinsics.checkNotNullParameter(str, "conversationEntryId");
    }

    public /* synthetic */ ReadAcknowledgeEntriesRequest(String str, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : uuid);
    }
}
