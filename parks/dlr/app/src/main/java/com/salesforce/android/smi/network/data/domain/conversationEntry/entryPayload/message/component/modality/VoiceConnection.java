package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "", "voiceProvider", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceProvider;", "getVoiceProvider", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceProvider;", "LiveKitVoiceConnection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection$LiveKitVoiceConnection;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface VoiceConnection {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection$LiveKitVoiceConnection;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "roomName", "", "token", "endpoint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRoomName", "()Ljava/lang/String;", "getToken", "getEndpoint", "voiceProvider", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceProvider;", "getVoiceProvider", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceProvider;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LiveKitVoiceConnection implements VoiceConnection {

        @NotNull
        private final String endpoint;

        @NotNull
        private final String roomName;

        @NotNull
        private final String token;

        @NotNull
        private final VoiceProvider voiceProvider;

        public LiveKitVoiceConnection(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "roomName");
            Intrinsics.checkNotNullParameter(str2, "token");
            Intrinsics.checkNotNullParameter(str3, "endpoint");
            this.roomName = str;
            this.token = str2;
            this.endpoint = str3;
            this.voiceProvider = VoiceProvider.LiveKit;
        }

        @NotNull
        public final String getEndpoint() {
            return this.endpoint;
        }

        @NotNull
        public final String getRoomName() {
            return this.roomName;
        }

        @NotNull
        public final String getToken() {
            return this.token;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.VoiceConnection
        @NotNull
        public VoiceProvider getVoiceProvider() {
            return this.voiceProvider;
        }
    }

    @NotNull
    VoiceProvider getVoiceProvider();
}
