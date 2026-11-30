package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityTransitionType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "", "updateType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "getUpdateType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "ModalityUpdate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation$ModalityUpdate;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConversationUpdateOperation {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation$ModalityUpdate;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "activeModalities", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "transitionType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "<init>", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;)V", "getActiveModalities", "()Ljava/util/List;", "getTransitionType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityTransitionType;", "updateType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "getUpdateType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ModalityUpdate implements ConversationUpdateOperation {

        @NotNull
        private final List<Modality> activeModalities;

        @NotNull
        private final ModalityTransitionType transitionType;

        @NotNull
        private final ConversationUpdateType updateType;

        /* JADX WARN: Multi-variable type inference failed */
        public ModalityUpdate(@NotNull List<? extends Modality> list, @NotNull ModalityTransitionType modalityTransitionType) {
            Intrinsics.checkNotNullParameter(list, "activeModalities");
            Intrinsics.checkNotNullParameter(modalityTransitionType, "transitionType");
            this.activeModalities = list;
            this.transitionType = modalityTransitionType;
            this.updateType = ConversationUpdateType.ModalityUpdate;
        }

        @NotNull
        public final List<Modality> getActiveModalities() {
            return this.activeModalities;
        }

        @NotNull
        public final ModalityTransitionType getTransitionType() {
            return this.transitionType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation
        @NotNull
        public ConversationUpdateType getUpdateType() {
            return this.updateType;
        }
    }

    @NotNull
    ConversationUpdateType getUpdateType();
}
