package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "", "isVoiceModeEnabled", "", "supportedModes", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "<init>", "(ZLjava/util/List;)V", "()Z", "getSupportedModes", "()Ljava/util/List;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MessagingChannelConfiguration {
    private final boolean isVoiceModeEnabled;

    @NotNull
    private final List<Modality> supportedModes;

    /* JADX WARN: Illegal instructions before constructor call */
    public MessagingChannelConfiguration() {
        List list = null;
        this(false, list, 3, list);
    }

    @NotNull
    public final List<Modality> getSupportedModes() {
        return this.supportedModes;
    }

    /* JADX INFO: renamed from: isVoiceModeEnabled, reason: from getter */
    public final boolean getIsVoiceModeEnabled() {
        return this.isVoiceModeEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessagingChannelConfiguration(boolean z, @NotNull List<? extends Modality> list) {
        Intrinsics.checkNotNullParameter(list, "supportedModes");
        this.isVoiceModeEnabled = z;
        this.supportedModes = list;
    }

    public /* synthetic */ MessagingChannelConfiguration(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
