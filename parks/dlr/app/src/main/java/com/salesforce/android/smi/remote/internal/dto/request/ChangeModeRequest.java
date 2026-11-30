package com.salesforce.android.smi.remote.internal.dto.request;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.squareup.moshi.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/ChangeModeRequest;", "", "requestedConversationModes", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "developerName", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "requestedConversationMode", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Ljava/lang/String;)V", "getRequestedConversationModes", "()Ljava/util/List;", "getDeveloperName", "()Ljava/lang/String;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChangeModeRequest {

    @NotNull
    private final String developerName;

    @NotNull
    private final List<Modality> requestedConversationModes;

    /* JADX WARN: Multi-variable type inference failed */
    private ChangeModeRequest(List<? extends Modality> list, @g(name = "esDeveloperName") String str) {
        this.requestedConversationModes = list;
        this.developerName = str;
    }

    @NotNull
    public final String getDeveloperName() {
        return this.developerName;
    }

    @NotNull
    public final List<Modality> getRequestedConversationModes() {
        return this.requestedConversationModes;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChangeModeRequest(@NotNull Modality modality, @NotNull String str) {
        this((List<? extends Modality>) CollectionsKt.listOf(modality), str);
        Intrinsics.checkNotNullParameter(modality, "requestedConversationMode");
        Intrinsics.checkNotNullParameter(str, "developerName");
    }
}
