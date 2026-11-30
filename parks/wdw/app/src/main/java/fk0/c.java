package fk0;

import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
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
import com.squareup.moshi.Moshi;
import com.squareup.moshi.adapters.PolymorphicJsonAdapterFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\u0004\b\u0015\u0010\u0007J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\u0004\b\u0017\u0010\u0007J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004¢\u0006\u0004\b\u0019\u0010\u0007J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\u0004\b\u001b\u0010\u0007J\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\u0004\b\u001d\u0010\u0007J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\u0004\b\u001f\u0010\u0007J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0004¢\u0006\u0004\b!\u0010\u0007J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\u0004\b#\u0010\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0004¢\u0006\u0004\b%\u0010\u0007J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0004¢\u0006\u0004\b'\u0010\u0007J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0004¢\u0006\u0004\b)\u0010\u0007J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0004¢\u0006\u0004\b+\u0010\u0007J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\u0004\b-\u0010\u0007J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0004¢\u0006\u0004\b/\u0010\u0007J\u001b\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b6\u00104J\u001b\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b8\u00104J\u001b\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b:\u00104J\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b<\u00104J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b>\u00104J\u001b\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b@\u00104¨\u0006A"}, d2 = {"Lfk0/c;", "", "<init>", "()V", "Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "h", "()Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "r", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "x", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;", "d", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ProgressIndicatorFormat;", "v", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "t", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "A", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "k", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "l", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "p", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "o", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "q", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "n", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "m", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/ExperienceTypeFormResponse;", "j", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "u", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingToken;", "y", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenMessageFormat;", "z", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse;", "i", "Lcom/squareup/moshi/Moshi;", "moshi", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "a", "(Lcom/squareup/moshi/Moshi;)Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "w", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "g", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/ModalityConnection;", "s", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/VoiceConnection;", "B", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {
    @NotNull
    public final PolymorphicJsonAdapterFactory<TitleItem> A() {
        PolymorphicJsonAdapterFactory<TitleItem> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(TitleItem.class, "itemType").withSubtype(TitleItem.DefaultTitleItem.class, "TitleItem").withSubtype(TitleItem.TitleImageItem.class, "TitleImageItem");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<VoiceConnection> B(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(VoiceConnection.class, "voiceProvider").withSubtype(VoiceConnection.LiveKitVoiceConnection.class, "LiveKit");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<VoiceConnection> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<FileAsset> a(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(FileAsset.class, "mimeType").withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.PNG.getValue()).withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPEG.getValue()).withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.JPG.getValue()).withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.BMP.getValue()).withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.GIF.getValue()).withSubtype(FileAsset.ImageAsset.class, FileAsset.ImageAsset.ImageMimeType.TIFF.getValue()).withSubtype(FileAsset.PdfAsset.class, FileAsset.PdfAsset.PdfMimeType.PDF.getValue());
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(FileAsset.GenericAsset.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<FileAsset> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<AttachmentUploadResult> b() {
        PolymorphicJsonAdapterFactory<AttachmentUploadResult> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(AttachmentUploadResult.class, "resultType").withSubtype(AttachmentUploadResult.Completed.class, "CompletedAttachmentUploadResult").withSubtype(AttachmentUploadResult.Error.class, "ErrorAttachmentUploadResult").withSubtype(AttachmentUploadResult.Pending.class, "PendingAttachmentUploadResult");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ChoicesFormat> c() {
        PolymorphicJsonAdapterFactory<ChoicesFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ChoicesFormat.class, "formatType").withSubtype(ChoicesFormat.QuickRepliesFormat.class, "QuickReplies").withSubtype(ChoicesFormat.DisplayableOptionsFormat.class, "Buttons").withSubtype(ChoicesFormat.CarouselFormat.class, "Carousel").withSubtype(ChoicesFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ChoicesResponseFormat> d() {
        PolymorphicJsonAdapterFactory<ChoicesResponseFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ChoicesResponseFormat.class, "formatType").withSubtype(ChoicesResponseFormat.ChoicesResponseSelectionsFormat.class, "Selections").withSubtype(ChoicesResponseFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<CitedDetails> e(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(CitedDetails.class, "citedDetailsType").withSubtype(CitedDetails.InlineMetadataCitedDetails.class, "InlineMetadata");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<CitedDetails> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<CitedReference> f(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(CitedReference.class, "citedReferenceType").withSubtype(CitedReference.LinkCitedReference.class, "Link");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<CitedReference> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ConversationUpdateOperation> g(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ConversationUpdateOperation.class, "updateType").withSubtype(ConversationUpdateOperation.ModalityUpdate.class, "ModalityUpdate");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<ConversationUpdateOperation> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<EntryPayload> h() {
        PolymorphicJsonAdapterFactory<EntryPayload> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(EntryPayload.class, "entryType").withSubtype(EntryPayload.MessagePayload.class, LSEventsConstantsKt.MESSAGE).withSubtype(EntryPayload.MessageUpdatedPayload.class, "MessageUpdated").withSubtype(EntryPayload.TypingIndicatorPayload.class, "TypingIndicator").withSubtype(EntryPayload.TypingStartedIndicatorPayload.class, "TypingStartedIndicator").withSubtype(EntryPayload.TypingStoppedIndicatorPayload.class, "TypingStoppedIndicator").withSubtype(EntryPayload.ParticipantChangedPayload.class, "ParticipantChanged").withSubtype(EntryPayload.AcknowledgeDeliveryPayload.class, "DeliveryAcknowledgement").withSubtype(EntryPayload.AcknowledgeReadPayload.class, "ReadAcknowledgement").withSubtype(EntryPayload.RoutingResultPayload.class, "RoutingResult").withSubtype(EntryPayload.RoutingWorkResultPayload.class, "RoutingWorkResult").withSubtype(EntryPayload.StreamingTokenPayload.class, "StreamingToken").withSubtype(EntryPayload.SessionStatusChangedPayload.class, "SessionStatusChanged").withSubtype(EntryPayload.UnknownEntryPayload.class, "UnknownEntry").withSubtype(EntryPayload.ProgressIndicatorPayload.class, "ProgressIndicator").withSubtype(EntryPayload.CloseConversationPayload.class, "CloseConversation").withSubtype(EntryPayload.QueuePositionPayload.class, "QueuePosition").withSubtype(EntryPayload.SessionContextPayload.class, "SessionContext").withSubtype(EntryPayload.ConversationUpdatedPayload.class, "ConversationUpdated").withSubtype(EntryPayload.ModalityConnectionPayload.class, "ModalityConnection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ExperienceTypeChoicesResponse> i() {
        PolymorphicJsonAdapterFactory<ExperienceTypeChoicesResponse> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ExperienceTypeChoicesResponse.class, "responseType").withSubtype(ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection.class, "ExperienceTypeChoicesResponseSelection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ExperienceTypeFormResponse> j() {
        PolymorphicJsonAdapterFactory<ExperienceTypeFormResponse> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ExperienceTypeFormResponse.class, "responseType").withSubtype(ExperienceTypeFormResponse.ExperienceTypeFormResponseValues.class, "ExperienceTypeFormResponseValues");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<FormFormat> k() {
        PolymorphicJsonAdapterFactory<FormFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(FormFormat.class, "formatType").withSubtype(FormFormat.InputsFormat.class, "Inputs").withSubtype(FormFormat.ExperienceTypeFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<FormResponseFormat> l() {
        PolymorphicJsonAdapterFactory<FormResponseFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(FormResponseFormat.class, "formatType").withSubtype(FormResponseFormat.InputsFormResponseFormat.class, "Inputs").withSubtype(FormResponseFormat.ResultFormResponseFormat.class, "Result").withSubtype(FormResponseFormat.ExperienceTypeResponseFormat.class, "ExperienceType");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<Value> m() {
        PolymorphicJsonAdapterFactory<Value> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(Value.class, "valueType").withSubtype(Value.TextValue.class, "TextValue").withSubtype(Value.IntegerValue.class, "IntegerValue").withSubtype(Value.DoubleValue.class, "DoubleValue").withSubtype(Value.UrlValue.class, "UrlValue").withSubtype(Value.DateValue.class, "DateValue").withSubtype(Value.DateTimeValue.class, "DateTimeValue").withSubtype(Value.StructuredValue.class, "StructuredValue");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<FormResult> n() {
        PolymorphicJsonAdapterFactory<FormResult> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(FormResult.class, "resultType").withSubtype(FormResult.FormRecordsResult.class, "FormRecordsResult").withSubtype(FormResult.FormErrorResult.class, "FormErrorResult");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<Input> o() {
        PolymorphicJsonAdapterFactory<Input> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(Input.class, "inputType").withSubtype(Input.SelectInput.class, "SelectInput").withSubtype(Input.OptionPickerInput.class, "OptionPickerInput").withSubtype(Input.DatePickerInput.class, "DatePickerInput").withSubtype(Input.TextInput.class, "TextInput");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<InputSection> p() {
        PolymorphicJsonAdapterFactory<InputSection> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(InputSection.class, "sectionType").withSubtype(InputSection.SingleInputSection.class, "SingleInputSection");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<InputValue> q() {
        PolymorphicJsonAdapterFactory<InputValue> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(InputValue.class, "inputValueType").withSubtype(InputValue.SingleInputValue.class, "SingleInputValue").withSubtype(InputValue.SelectedOptionsInputValue.class, "SelectedOptionsInputValue");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<Message> r() {
        PolymorphicJsonAdapterFactory<Message> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(Message.class, "messageType").withSubtype(Message.StaticContentMessage.class, "StaticContentMessage").withSubtype(Message.ChoicesMessage.class, "ChoicesMessage").withSubtype(Message.ChoicesResponseMessage.class, "ChoicesResponseMessage").withSubtype(Message.FormMessage.class, "FormMessage").withSubtype(Message.FormResponseMessage.class, "FormResponseMessage");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ModalityConnection> s(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ModalityConnection.class, "modality").withSubtype(ModalityConnection.VoiceModalityConnection.class, "Voice");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<ModalityConnection> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<OptionItem.TypedOptionItem> t() {
        PolymorphicJsonAdapterFactory<OptionItem.TypedOptionItem> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(OptionItem.TypedOptionItem.class, "itemType").withSubtype(OptionItem.TypedOptionItem.TitleOptionItem.class, "TitleOptionItem");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<PreChatField> u() {
        PolymorphicJsonAdapterFactory<PreChatField> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(PreChatField.class, "type").withSubtype(InternalPreChatField.class, "Text").withSubtype(InternalPreChatField.class, "Number").withSubtype(InternalPreChatField.class, "Phone").withSubtype(InternalPreChatField.class, "Checkbox").withSubtype(InternalPreChatField.class, "Email").withSubtype(InternalChoiceListField.class, "ChoiceList");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<ProgressIndicatorFormat> v() {
        PolymorphicJsonAdapterFactory<ProgressIndicatorFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(ProgressIndicatorFormat.class, "formatType").withSubtype(ProgressIndicatorFormat.Text.class, "Text");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<SessionContext> w(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(SessionContext.class, "contextType").withSubtype(SessionContext.SessionContextSet.class, "SessionContextSet");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        JsonAdapter jsonAdapterAdapter = moshi.adapter(EntryPayload.UnknownEntryPayload.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        PolymorphicJsonAdapterFactory<SessionContext> polymorphicJsonAdapterFactoryA = b.a(polymorphicJsonAdapterFactoryWithSubtype, jsonAdapterAdapter);
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryA, "withFallbackJsonAdapter(...)");
        return polymorphicJsonAdapterFactoryA;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<StaticContentFormat> x() {
        PolymorphicJsonAdapterFactory<StaticContentFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(StaticContentFormat.class, "formatType").withSubtype(StaticContentFormat.TextFormat.class, "Text").withSubtype(StaticContentFormat.RichLinkFormat.class, "RichLink").withSubtype(StaticContentFormat.AttachmentsFormat.class, "Attachments").withSubtype(StaticContentFormat.WebViewFormat.class, "WebView").withSubtype(StaticContentFormat.ExperienceTypeFormat.class, "ExperienceType").withSubtype(StaticContentFormat.ErrorMessageFormat.class, "ErrorMessage").withSubtype(StaticContentFormat.CancelActionFormat.class, "CancelAction");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<StreamingToken> y() {
        PolymorphicJsonAdapterFactory<StreamingToken> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(StreamingToken.class, "tokenType").withSubtype(StreamingToken.MessageStreamingToken.class, "MessageStreamingToken").withSubtype(StreamingToken.StreamingTokenValidation.class, "StreamingTokenValidation");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }

    @NotNull
    public final PolymorphicJsonAdapterFactory<StreamingTokenMessageFormat> z() {
        PolymorphicJsonAdapterFactory<StreamingTokenMessageFormat> polymorphicJsonAdapterFactoryWithSubtype = PolymorphicJsonAdapterFactory.of(StreamingTokenMessageFormat.class, "formatType").withSubtype(StreamingTokenMessageFormat.StreamingTextFormat.class, "Text");
        Intrinsics.checkNotNullExpressionValue(polymorphicJsonAdapterFactoryWithSubtype, "withSubtype(...)");
        return polymorphicJsonAdapterFactoryWithSubtype;
    }
}
