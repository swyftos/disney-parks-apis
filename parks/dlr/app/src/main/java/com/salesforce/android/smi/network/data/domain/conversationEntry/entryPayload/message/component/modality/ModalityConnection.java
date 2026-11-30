package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "", "modality", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "getModality", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "VoiceModalityConnection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection$VoiceModalityConnection;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ModalityConnection {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection$VoiceModalityConnection;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "voiceConnection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;)V", "getVoiceConnection", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "modality", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "getModality", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class VoiceModalityConnection implements ModalityConnection {

        @NotNull
        private final Modality modality;

        @NotNull
        private final VoiceConnection voiceConnection;

        public VoiceModalityConnection(@NotNull VoiceConnection voiceConnection) {
            Intrinsics.checkNotNullParameter(voiceConnection, "voiceConnection");
            this.voiceConnection = voiceConnection;
            this.modality = Modality.Voice;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityConnection
        @NotNull
        public Modality getModality() {
            return this.modality;
        }

        @NotNull
        public final VoiceConnection getVoiceConnection() {
            return this.voiceConnection;
        }
    }

    @NotNull
    Modality getModality();
}
