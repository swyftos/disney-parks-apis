package mi0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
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
import com.squareup.moshi.h;
import com.squareup.moshi.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\u0004\b\u0015\u0010\u0007J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\u0004\b\u0017\u0010\u0007J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004¢\u0006\u0004\b\u0019\u0010\u0007J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\u0004\b\u001b\u0010\u0007J\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\u0004\b\u001d\u0010\u0007J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\u0004\b\u001f\u0010\u0007J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0004¢\u0006\u0004\b!\u0010\u0007J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\u0004\b#\u0010\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0004¢\u0006\u0004\b%\u0010\u0007J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0004¢\u0006\u0004\b'\u0010\u0007J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\u0004\b)\u0010\u0007J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0004¢\u0006\u0004\b+\u0010\u0007J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\u0004\b-\u0010\u0007J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0004¢\u0006\u0004\b/\u0010\u0007J\u001b\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b6\u00104J\u001b\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b8\u00104J\u001b\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b:\u00104J\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b<\u00104J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b>\u00104J\u001b\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b@\u00104¨\u0006A"}, d2 = {"Lmi0/c;", "", "<init>", "()V", "Llk0/b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "h", "()Llk0/b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "r", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "x", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;", "d", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ProgressIndicatorFormat;", "v", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "t", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "A", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "k", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "l", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "p", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "o", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "q", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "n", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "m", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/ExperienceTypeFormResponse;", "j", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "u", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "y", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenMessageFormat;", "z", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse;", "i", "Lcom/squareup/moshi/v;", "moshi", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "a", "(Lcom/squareup/moshi/v;)Llk0/b;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "w", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "g", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "s", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "B", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {
    @NotNull
    public final lk0.b<TitleItem> A() {
        lk0.b<TitleItem> bVarD = lk0.b.b(TitleItem.class, "itemType").d(TitleItem.DefaultTitleItem.class, "TitleItem").d(TitleItem.TitleImageItem.class, "TitleImageItem");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<VoiceConnection> B(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(VoiceConnection.class, "voiceProvider").d(VoiceConnection.LiveKitVoiceConnection.class, "LiveKit");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<VoiceConnection> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<FileAsset> a(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(FileAsset.class, "mimeType").d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.PNG.getValue()).d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPEG.getValue()).d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPG.getValue()).d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.BMP.getValue()).d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.GIF.getValue()).d(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.TIFF.getValue()).d(FileAsset.PdfAsset.class, FileAsset.PdfAsset.PdfMimeType.PDF.getValue());
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(FileAsset.GenericAsset.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<FileAsset> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<AttachmentUploadResult> b() {
        lk0.b<AttachmentUploadResult> bVarD = lk0.b.b(AttachmentUploadResult.class, "resultType").d(AttachmentUploadResult.Completed.class, "CompletedAttachmentUploadResult").d(AttachmentUploadResult.Error.class, "ErrorAttachmentUploadResult").d(AttachmentUploadResult.Pending.class, "PendingAttachmentUploadResult");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ChoicesFormat> c() {
        lk0.b<ChoicesFormat> bVarD = lk0.b.b(ChoicesFormat.class, "formatType").d(ChoicesFormat.QuickRepliesFormat.class, "QuickReplies").d(ChoicesFormat.DisplayableOptionsFormat.class, "Buttons").d(ChoicesFormat.CarouselFormat.class, "Carousel").d(ChoicesFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ChoicesResponseFormat> d() {
        lk0.b<ChoicesResponseFormat> bVarD = lk0.b.b(ChoicesResponseFormat.class, "formatType").d(ChoicesResponseFormat.ChoicesResponseSelectionsFormat.class, "Selections").d(ChoicesResponseFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<CitedDetails> e(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(CitedDetails.class, "citedDetailsType").d(CitedDetails.InlineMetadataCitedDetails.class, "InlineMetadata");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<CitedDetails> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<CitedReference> f(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(CitedReference.class, "citedReferenceType").d(CitedReference.LinkCitedReference.class, "Link");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<CitedReference> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<ConversationUpdateOperation> g(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(ConversationUpdateOperation.class, "updateType").d(ConversationUpdateOperation.ModalityUpdate.class, "ModalityUpdate");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<ConversationUpdateOperation> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<EntryPayload> h() {
        lk0.b<EntryPayload> bVarD = lk0.b.b(EntryPayload.class, "entryType").d(EntryPayload.MessagePayload.class, "Message").d(EntryPayload.MessageUpdatedPayload.class, "MessageUpdated").d(EntryPayload.TypingIndicatorPayload.class, "TypingIndicator").d(EntryPayload.TypingStartedIndicatorPayload.class, "TypingStartedIndicator").d(EntryPayload.TypingStoppedIndicatorPayload.class, "TypingStoppedIndicator").d(EntryPayload.ParticipantChangedPayload.class, "ParticipantChanged").d(EntryPayload.AcknowledgeDeliveryPayload.class, "DeliveryAcknowledgement").d(EntryPayload.AcknowledgeReadPayload.class, "ReadAcknowledgement").d(EntryPayload.RoutingResultPayload.class, "RoutingResult").d(EntryPayload.RoutingWorkResultPayload.class, "RoutingWorkResult").d(EntryPayload.StreamingTokenPayload.class, "StreamingToken").d(EntryPayload.SessionStatusChangedPayload.class, "SessionStatusChanged").d(EntryPayload.UnknownEntryPayload.class, "UnknownEntry").d(EntryPayload.ProgressIndicatorPayload.class, "ProgressIndicator").d(EntryPayload.CloseConversationPayload.class, "CloseConversation").d(EntryPayload.QueuePositionPayload.class, "QueuePosition").d(EntryPayload.SessionContextPayload.class, "SessionContext").d(EntryPayload.ConversationUpdatedPayload.class, "ConversationUpdated").d(EntryPayload.ModalityConnectionPayload.class, "ModalityConnection");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ExperienceTypeChoicesResponse> i() {
        lk0.b<ExperienceTypeChoicesResponse> bVarD = lk0.b.b(ExperienceTypeChoicesResponse.class, "responseType").d(ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection.class, "ExperienceTypeChoicesResponseSelection");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ExperienceTypeFormResponse> j() {
        lk0.b<ExperienceTypeFormResponse> bVarD = lk0.b.b(ExperienceTypeFormResponse.class, "responseType").d(ExperienceTypeFormResponse.ExperienceTypeFormResponseValues.class, "ExperienceTypeFormResponseValues");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<FormFormat> k() {
        lk0.b<FormFormat> bVarD = lk0.b.b(FormFormat.class, "formatType").d(FormFormat.InputsFormat.class, "Inputs").d(FormFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<FormResponseFormat> l() {
        lk0.b<FormResponseFormat> bVarD = lk0.b.b(FormResponseFormat.class, "formatType").d(FormResponseFormat.InputsFormResponseFormat.class, "Inputs").d(FormResponseFormat.ResultFormResponseFormat.class, "Result").d(FormResponseFormat.ExperienceTypeResponseFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<Value> m() {
        lk0.b<Value> bVarD = lk0.b.b(Value.class, "valueType").d(Value.TextValue.class, "TextValue").d(Value.IntegerValue.class, "IntegerValue").d(Value.DoubleValue.class, "DoubleValue").d(Value.UrlValue.class, "UrlValue").d(Value.DateValue.class, "DateValue").d(Value.DateTimeValue.class, "DateTimeValue").d(Value.StructuredValue.class, "StructuredValue");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<FormResult> n() {
        lk0.b<FormResult> bVarD = lk0.b.b(FormResult.class, "resultType").d(FormResult.FormRecordsResult.class, "FormRecordsResult").d(FormResult.FormErrorResult.class, "FormErrorResult");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<Input> o() {
        lk0.b<Input> bVarD = lk0.b.b(Input.class, "inputType").d(Input.SelectInput.class, "SelectInput").d(Input.OptionPickerInput.class, "OptionPickerInput").d(Input.DatePickerInput.class, "DatePickerInput").d(Input.TextInput.class, "TextInput");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<InputSection> p() {
        lk0.b<InputSection> bVarD = lk0.b.b(InputSection.class, "sectionType").d(InputSection.SingleInputSection.class, "SingleInputSection");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<InputValue> q() {
        lk0.b<InputValue> bVarD = lk0.b.b(InputValue.class, "inputValueType").d(InputValue.SingleInputValue.class, "SingleInputValue").d(InputValue.SelectedOptionsInputValue.class, "SelectedOptionsInputValue");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<Message> r() {
        lk0.b<Message> bVarD = lk0.b.b(Message.class, "messageType").d(Message.StaticContentMessage.class, "StaticContentMessage").d(Message.ChoicesMessage.class, "ChoicesMessage").d(Message.ChoicesResponseMessage.class, "ChoicesResponseMessage").d(Message.FormMessage.class, "FormMessage").d(Message.FormResponseMessage.class, "FormResponseMessage");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ModalityConnection> s(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(ModalityConnection.class, "modality").d(ModalityConnection.VoiceModalityConnection.class, "Voice");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<ModalityConnection> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<OptionItem.TypedOptionItem> t() {
        lk0.b<OptionItem.TypedOptionItem> bVarD = lk0.b.b(OptionItem.TypedOptionItem.class, "itemType").d(OptionItem.TypedOptionItem.TitleOptionItem.class, "TitleOptionItem");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<PreChatField> u() {
        lk0.b<PreChatField> bVarD = lk0.b.b(PreChatField.class, EADetailsManagerImpl.TYPE).d(InternalPreChatField.class, "Text").d(InternalPreChatField.class, "Number").d(InternalPreChatField.class, "Phone").d(InternalPreChatField.class, "Checkbox").d(InternalPreChatField.class, "Email").d(InternalChoiceListField.class, "ChoiceList");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<ProgressIndicatorFormat> v() {
        lk0.b<ProgressIndicatorFormat> bVarD = lk0.b.b(ProgressIndicatorFormat.class, "formatType").d(ProgressIndicatorFormat.Text.class, "Text");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<SessionContext> w(@NotNull v moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        lk0.b bVarD = lk0.b.b(SessionContext.class, "contextType").d(SessionContext.SessionContextSet.class, "SessionContextSet");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        h hVarC = moshi.c(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(hVarC, "adapter(...)");
        lk0.b<SessionContext> bVarA = b.a(bVarD, hVarC);
        Intrinsics.checkNotNullExpressionValue(bVarA, "withFallbackJsonAdapter(...)");
        return bVarA;
    }

    @NotNull
    public final lk0.b<StaticContentFormat> x() {
        lk0.b<StaticContentFormat> bVarD = lk0.b.b(StaticContentFormat.class, "formatType").d(StaticContentFormat.TextFormat.class, "Text").d(StaticContentFormat.RichLinkFormat.class, "RichLink").d(StaticContentFormat.AttachmentsFormat.class, "Attachments").d(StaticContentFormat.WebViewFormat.class, "WebView").d(StaticContentFormat.ExperienceTypeFormat.class, "ExperienceType").d(StaticContentFormat.ErrorMessageFormat.class, "ErrorMessage").d(StaticContentFormat.CancelActionFormat.class, "CancelAction");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<StreamingToken> y() {
        lk0.b<StreamingToken> bVarD = lk0.b.b(StreamingToken.class, "tokenType").d(StreamingToken.MessageStreamingToken.class, "MessageStreamingToken").d(StreamingToken.StreamingTokenValidation.class, "StreamingTokenValidation");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }

    @NotNull
    public final lk0.b<StreamingTokenMessageFormat> z() {
        lk0.b<StreamingTokenMessageFormat> bVarD = lk0.b.b(StreamingTokenMessageFormat.class, "formatType").d(StreamingTokenMessageFormat.StreamingTextFormat.class, "Text");
        Intrinsics.checkNotNullExpressionValue(bVarD, "withSubtype(...)");
        return bVarD;
    }
}
