package cj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.context.SessionContext;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputValue;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.ExperienceTypeFormResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.ModalityConnection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.VoiceConnection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenMessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ProgressIndicatorFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.data.domain.prechat.InternalPreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.InternalChoiceListField;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.adapters.PolymorphicJsonAdapterFactory;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\u0004\b\u0015\u0010\u0007J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\u0004\b\u0017\u0010\u0007J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004¢\u0006\u0004\b\u0019\u0010\u0007J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\u0004\b\u001b\u0010\u0007J\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\u0004\b\u001d\u0010\u0007J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\u0004\b\u001f\u0010\u0007J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0004¢\u0006\u0004\b!\u0010\u0007J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\u0004\b#\u0010\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0004¢\u0006\u0004\b%\u0010\u0007J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0004¢\u0006\u0004\b'\u0010\u0007J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\u0004\b)\u0010\u0007J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0004¢\u0006\u0004\b+\u0010\u0007J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\u0004\b-\u0010\u0007J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0004¢\u0006\u0004\b/\u0010\u0007J\u001b\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b6\u00104J\u001b\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b8\u00104J\u001b\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b:\u00104J\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b<\u00104J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b>\u00104J\u001b\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b@\u00104¨\u0006A"}, d2 = {"Lcj0/c;", "", "<init>", "()V", "Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "h", "()Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "r", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "x", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;", "d", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ProgressIndicatorFormat;", "v", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "t", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "A", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "k", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "l", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "p", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "o", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "q", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "n", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "m", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/ExperienceTypeFormResponse;", "j", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "u", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "y", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenMessageFormat;", "z", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse;", "i", "Lcom/squareup/moshi/q;", "moshi", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "a", "(Lcom/squareup/moshi/q;)Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "w", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "g", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "s", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "B", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {
    public final PolymorphicJsonAdapterFactory<TitleItem> A() {
        PolymorphicJsonAdapterFactory<TitleItem> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(TitleItem.class, "itemType").c(TitleItem.DefaultTitleItem.class, "TitleItem").c(TitleItem.TitleImageItem.class, "TitleImageItem");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<VoiceConnection> B(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(VoiceConnection.class, "voiceProvider").c(VoiceConnection.LiveKitVoiceConnection.class, "LiveKit");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<VoiceConnection> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<FileAsset> a(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(FileAsset.class, "mimeType").c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.PNG.getValue()).c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPEG.getValue()).c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPG.getValue()).c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.BMP.getValue()).c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.GIF.getValue()).c(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.TIFF.getValue()).c(FileAsset.PdfAsset.class, FileAsset.PdfAsset.PdfMimeType.PDF.getValue());
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(FileAsset.GenericAsset.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<FileAsset> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<AttachmentUploadResult> b() {
        PolymorphicJsonAdapterFactory<AttachmentUploadResult> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(AttachmentUploadResult.class, "resultType").c(AttachmentUploadResult.Completed.class, "CompletedAttachmentUploadResult").c(AttachmentUploadResult.Error.class, "ErrorAttachmentUploadResult").c(AttachmentUploadResult.Pending.class, "PendingAttachmentUploadResult");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ChoicesFormat> c() {
        PolymorphicJsonAdapterFactory<ChoicesFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ChoicesFormat.class, "formatType").c(ChoicesFormat.QuickRepliesFormat.class, "QuickReplies").c(ChoicesFormat.DisplayableOptionsFormat.class, "Buttons").c(ChoicesFormat.CarouselFormat.class, "Carousel").c(ChoicesFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ChoicesResponseFormat> d() {
        PolymorphicJsonAdapterFactory<ChoicesResponseFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ChoicesResponseFormat.class, "formatType").c(ChoicesResponseFormat.ChoicesResponseSelectionsFormat.class, "Selections").c(ChoicesResponseFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<CitedDetails> e(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(CitedDetails.class, "citedDetailsType").c(CitedDetails.InlineMetadataCitedDetails.class, "InlineMetadata");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<CitedDetails> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<CitedReference> f(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(CitedReference.class, "citedReferenceType").c(CitedReference.LinkCitedReference.class, "Link");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<CitedReference> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<ConversationUpdateOperation> g(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ConversationUpdateOperation.class, "updateType").c(ConversationUpdateOperation.ModalityUpdate.class, "ModalityUpdate");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<ConversationUpdateOperation> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<EntryPayload> h() {
        PolymorphicJsonAdapterFactory<EntryPayload> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(EntryPayload.class, "entryType").c(EntryPayload.MessagePayload.class, "Message").c(EntryPayload.MessageUpdatedPayload.class, "MessageUpdated").c(EntryPayload.TypingIndicatorPayload.class, "TypingIndicator").c(EntryPayload.TypingStartedIndicatorPayload.class, "TypingStartedIndicator").c(EntryPayload.TypingStoppedIndicatorPayload.class, "TypingStoppedIndicator").c(EntryPayload.ParticipantChangedPayload.class, "ParticipantChanged").c(EntryPayload.AcknowledgeDeliveryPayload.class, "DeliveryAcknowledgement").c(EntryPayload.AcknowledgeReadPayload.class, "ReadAcknowledgement").c(EntryPayload.RoutingResultPayload.class, "RoutingResult").c(EntryPayload.RoutingWorkResultPayload.class, "RoutingWorkResult").c(EntryPayload.StreamingTokenPayload.class, "StreamingToken").c(EntryPayload.SessionStatusChangedPayload.class, "SessionStatusChanged").c(EntryPayload.UnknownEntryPayload.class, "UnknownEntry").c(EntryPayload.ProgressIndicatorPayload.class, "ProgressIndicator").c(EntryPayload.CloseConversationPayload.class, "CloseConversation").c(EntryPayload.QueuePositionPayload.class, "QueuePosition").c(EntryPayload.SessionContextPayload.class, "SessionContext").c(EntryPayload.ConversationUpdatedPayload.class, "ConversationUpdated").c(EntryPayload.ModalityConnectionPayload.class, "ModalityConnection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ExperienceTypeChoicesResponse> i() {
        PolymorphicJsonAdapterFactory<ExperienceTypeChoicesResponse> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ExperienceTypeChoicesResponse.class, "responseType").c(ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection.class, "ExperienceTypeChoicesResponseSelection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ExperienceTypeFormResponse> j() {
        PolymorphicJsonAdapterFactory<ExperienceTypeFormResponse> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ExperienceTypeFormResponse.class, "responseType").c(ExperienceTypeFormResponse.ExperienceTypeFormResponseValues.class, "ExperienceTypeFormResponseValues");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<FormFormat> k() {
        PolymorphicJsonAdapterFactory<FormFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(FormFormat.class, "formatType").c(FormFormat.InputsFormat.class, "Inputs").c(FormFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<FormResponseFormat> l() {
        PolymorphicJsonAdapterFactory<FormResponseFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(FormResponseFormat.class, "formatType").c(FormResponseFormat.InputsFormResponseFormat.class, "Inputs").c(FormResponseFormat.ResultFormResponseFormat.class, "Result").c(FormResponseFormat.ExperienceTypeResponseFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<Value> m() {
        PolymorphicJsonAdapterFactory<Value> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(Value.class, "valueType").c(Value.TextValue.class, "TextValue").c(Value.IntegerValue.class, "IntegerValue").c(Value.DoubleValue.class, "DoubleValue").c(Value.UrlValue.class, "UrlValue").c(Value.DateValue.class, "DateValue").c(Value.DateTimeValue.class, "DateTimeValue").c(Value.StructuredValue.class, "StructuredValue");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<FormResult> n() {
        PolymorphicJsonAdapterFactory<FormResult> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(FormResult.class, "resultType").c(FormResult.FormRecordsResult.class, "FormRecordsResult").c(FormResult.FormErrorResult.class, "FormErrorResult");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<Input> o() {
        PolymorphicJsonAdapterFactory<Input> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(Input.class, "inputType").c(Input.SelectInput.class, "SelectInput").c(Input.OptionPickerInput.class, "OptionPickerInput").c(Input.DatePickerInput.class, "DatePickerInput").c(Input.TextInput.class, "TextInput");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<InputSection> p() {
        PolymorphicJsonAdapterFactory<InputSection> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(InputSection.class, "sectionType").c(InputSection.SingleInputSection.class, "SingleInputSection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<InputValue> q() {
        PolymorphicJsonAdapterFactory<InputValue> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(InputValue.class, "inputValueType").c(InputValue.SingleInputValue.class, "SingleInputValue").c(InputValue.SelectedOptionsInputValue.class, "SelectedOptionsInputValue");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<Message> r() {
        PolymorphicJsonAdapterFactory<Message> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(Message.class, "messageType").c(Message.StaticContentMessage.class, "StaticContentMessage").c(Message.ChoicesMessage.class, "ChoicesMessage").c(Message.ChoicesResponseMessage.class, "ChoicesResponseMessage").c(Message.FormMessage.class, "FormMessage").c(Message.FormResponseMessage.class, "FormResponseMessage");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ModalityConnection> s(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ModalityConnection.class, "modality").c(ModalityConnection.VoiceModalityConnection.class, "Voice");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<ModalityConnection> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<OptionItem.TypedOptionItem> t() {
        PolymorphicJsonAdapterFactory<OptionItem.TypedOptionItem> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(OptionItem.TypedOptionItem.class, "itemType").c(OptionItem.TypedOptionItem.TitleOptionItem.class, "TitleOptionItem");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<PreChatField> u() {
        PolymorphicJsonAdapterFactory<PreChatField> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(PreChatField.class, "type").c(InternalPreChatField.class, "Text").c(InternalPreChatField.class, "Number").c(InternalPreChatField.class, "Phone").c(InternalPreChatField.class, "Checkbox").c(InternalPreChatField.class, "Email").c(InternalChoiceListField.class, "ChoiceList");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<ProgressIndicatorFormat> v() {
        PolymorphicJsonAdapterFactory<ProgressIndicatorFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(ProgressIndicatorFormat.class, "formatType").c(ProgressIndicatorFormat.Text.class, "Text");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<SessionContext> w(q moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(SessionContext.class, "contextType").c(SessionContext.SessionContextSet.class, "SessionContextSet");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        JsonAdapter jsonAdapterC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterC, "adapter(...)");
        PolymorphicJsonAdapterFactory<SessionContext> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryC, jsonAdapterC);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    public final PolymorphicJsonAdapterFactory<StaticContentFormat> x() {
        PolymorphicJsonAdapterFactory<StaticContentFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(StaticContentFormat.class, "formatType").c(StaticContentFormat.TextFormat.class, "Text").c(StaticContentFormat.RichLinkFormat.class, "RichLink").c(StaticContentFormat.AttachmentsFormat.class, "Attachments").c(StaticContentFormat.WebViewFormat.class, "WebView").c(StaticContentFormat.ExperienceTypeFormat.class, "ExperienceType").c(StaticContentFormat.ErrorMessageFormat.class, "ErrorMessage").c(StaticContentFormat.CancelActionFormat.class, "CancelAction");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<StreamingToken> y() {
        PolymorphicJsonAdapterFactory<StreamingToken> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(StreamingToken.class, "tokenType").c(StreamingToken.MessageStreamingToken.class, "MessageStreamingToken").c(StreamingToken.StreamingTokenValidation.class, "StreamingTokenValidation");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }

    public final PolymorphicJsonAdapterFactory<StreamingTokenMessageFormat> z() {
        PolymorphicJsonAdapterFactory<StreamingTokenMessageFormat> polymorphicJsonAdapterFactoryC = PolymorphicJsonAdapterFactory.a(StreamingTokenMessageFormat.class, "formatType").c(StreamingTokenMessageFormat.StreamingTextFormat.class, "Text");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryC, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryC;
    }
}
