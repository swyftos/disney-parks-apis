package uh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.MessageReason;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.ExperienceTypeFormResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseAttachment;
import vh0.DatabaseCarouselWithRelated;
import vh0.DatabaseOptionItem;
import vh0.DatabaseRichLink;
import vh0.DatabaseWebView;
import vh0.l;
import vh0.n;
import wh0.DatabaseCitationWithRelated;
import xh0.DatabaseErrorMessageWithRelated;
import yh0.DatabaseExperienceType;
import yh0.DatabaseExperienceTypeChoices;
import yh0.DatabaseExperienceTypeResponse;
import zh0.DatabaseFormInputsWithRelated;
import zh0.g;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000e\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0013\u001a\u00020\t*\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;", "", "entryId", "Luh0/c;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessageUpdatedPayload;Ljava/lang/String;)Luh0/c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;Ljava/lang/String;)Luh0/c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "messageReason", "", "wasRevised", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;Ljava/lang/Boolean;)Luh0/c;", "Luh0/e;", "reply", "parentEntryIdentifier", "e", "(Luh0/e;Luh0/e;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseMessage.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/DatabaseMessageKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DatabaseAttachment.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseAttachmentKt\n+ 4 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n1#2:382\n58#3,38:383\n54#4:421\n55#4:425\n25#4,27:426\n56#4:454\n54#4:455\n55#4:459\n25#4,27:460\n56#4:488\n54#4:489\n55#4:493\n25#4,27:494\n56#4:522\n54#4:523\n55#4:527\n25#4,27:528\n56#4:556\n1563#5:422\n1634#5,2:423\n1636#5:453\n1563#5:456\n1634#5,2:457\n1636#5:487\n1563#5:490\n1634#5,2:491\n1636#5:521\n1563#5:524\n1634#5,2:525\n1636#5:555\n*S KotlinDebug\n*F\n+ 1 DatabaseMessage.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/DatabaseMessageKt\n*L\n223#1:383,38\n244#1:421\n244#1:425\n244#1:426,27\n244#1:454\n250#1:455\n250#1:459\n250#1:460,27\n250#1:488\n266#1:489\n266#1:493\n266#1:494,27\n266#1:522\n284#1:523\n284#1:527\n284#1:528,27\n284#1:556\n244#1:422\n244#1:423,2\n244#1:453\n250#1:456\n250#1:457,2\n250#1:487\n266#1:490\n266#1:491,2\n266#1:521\n284#1:524\n284#1:525,2\n284#1:555\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;
        public static final /* synthetic */ int[] f;

        static {
            int[] iArr = new int[StaticContentFormat.StaticContentFormatType.values().length];
            try {
                iArr[StaticContentFormat.StaticContentFormatType.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.Attachments.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.RichLink.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.WebView.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.ExperienceType.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.ErrorMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StaticContentFormat.StaticContentFormatType.CancelAction.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
            int[] iArr2 = new int[ChoicesFormat.ChoicesFormatType.values().length];
            try {
                iArr2[ChoicesFormat.ChoicesFormatType.QuickReplies.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ChoicesFormat.ChoicesFormatType.Buttons.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ChoicesFormat.ChoicesFormatType.Carousel.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ChoicesFormat.ChoicesFormatType.ExperienceType.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
            int[] iArr3 = new int[ChoicesResponseFormat.ChoicesResponseFormatType.values().length];
            try {
                iArr3[ChoicesResponseFormat.ChoicesResponseFormatType.Selections.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ChoicesResponseFormat.ChoicesResponseFormatType.ExperienceType.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            c = iArr3;
            int[] iArr4 = new int[FormFormat.FormFormatType.values().length];
            try {
                iArr4[FormFormat.FormFormatType.ExperienceType.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[FormFormat.FormFormatType.Inputs.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            d = iArr4;
            int[] iArr5 = new int[FormResult.FormResultType.values().length];
            try {
                iArr5[FormResult.FormResultType.FormRecordsResult.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[FormResult.FormResultType.FormErrorResult.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            e = iArr5;
            int[] iArr6 = new int[FormResponseFormat.FormResponseFormatType.values().length];
            try {
                iArr6[FormResponseFormat.FormResponseFormatType.Inputs.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[FormResponseFormat.FormResponseFormatType.Result.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[FormResponseFormat.FormResponseFormatType.ExperienceType.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            f = iArr6;
        }
    }

    @NotNull
    public static final c a(@NotNull EntryPayload.MessagePayload messagePayload, @NotNull String str) {
        Intrinsics.checkNotNullParameter(messagePayload, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return c(messagePayload, str, messagePayload.getMessageReason(), messagePayload.getWasRevised());
    }

    @NotNull
    public static final c b(@NotNull EntryPayload.MessageUpdatedPayload messageUpdatedPayload, @NotNull String str) {
        Intrinsics.checkNotNullParameter(messageUpdatedPayload, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return d(messageUpdatedPayload.getUpdatedMessage(), str, null, null, 6, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final c c(Message message, String str, MessageReason messageReason, Boolean bool) throws NoWhenBranchMatchedException {
        Triple triple;
        String inReplyToMessageId = message.getInReplyToMessageId();
        String id = message.getId();
        MessageFormat content = message.getContent();
        if (content instanceof ChoicesFormat.DisplayableOptionsFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesMessage, ChoicesFormat.ChoicesFormatType.Buttons, ((ChoicesFormat.DisplayableOptionsFormat) content).getText());
        } else if (content instanceof ChoicesFormat.QuickRepliesFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesMessage, ChoicesFormat.ChoicesFormatType.QuickReplies, ((ChoicesFormat.QuickRepliesFormat) content).getText());
        } else if (content instanceof ChoicesFormat.CarouselFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesMessage, ChoicesFormat.ChoicesFormatType.Carousel, (Object) null);
        } else if (content instanceof ChoicesFormat.ExperienceTypeFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesMessage, ChoicesFormat.ChoicesFormatType.ExperienceType, ((ChoicesFormat.ExperienceTypeFormat) content).getMessage());
        } else if (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesResponseMessage, ChoicesResponseFormat.ChoicesResponseFormatType.Selections, (Object) null);
        } else if (content instanceof ChoicesResponseFormat.ExperienceTypeFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.ChoicesResponseMessage, ChoicesResponseFormat.ChoicesResponseFormatType.ExperienceType, (Object) null);
        } else if (content instanceof StaticContentFormat.AttachmentsFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.Attachments, ((StaticContentFormat.AttachmentsFormat) content).getText());
        } else if (content instanceof StaticContentFormat.RichLinkFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.RichLink, "");
        } else if (content instanceof StaticContentFormat.TextFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.Text, ((StaticContentFormat.TextFormat) content).getText());
        } else if (content instanceof StaticContentFormat.WebViewFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.WebView, "");
        } else if (content instanceof StaticContentFormat.ExperienceTypeFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.ExperienceType, "");
        } else if (content instanceof StaticContentFormat.ErrorMessageFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.ErrorMessage, (Object) null);
        } else if (content instanceof StaticContentFormat.CancelActionFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.StaticContentMessage, StaticContentFormat.StaticContentFormatType.CancelAction, (Object) null);
        } else if (content instanceof FormFormat.InputsFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.FormMessage, FormFormat.FormFormatType.Inputs, (Object) null);
        } else if (content instanceof FormResponseFormat.InputsFormResponseFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.FormResponseMessage, FormResponseFormat.FormResponseFormatType.Inputs, (Object) null);
        } else if (content instanceof FormResponseFormat.ResultFormResponseFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.FormResponseMessage, FormResponseFormat.FormResponseFormatType.Result, (Object) null);
        } else if (content instanceof FormFormat.ExperienceTypeFormat) {
            triple = new Triple(Message.ConversationEntryMessageType.FormMessage, FormFormat.FormFormatType.ExperienceType, (Object) null);
        } else {
            if (!(content instanceof FormResponseFormat.ExperienceTypeResponseFormat)) {
                throw new NoWhenBranchMatchedException();
            }
            triple = new Triple(Message.ConversationEntryMessageType.FormResponseMessage, FormResponseFormat.FormResponseFormatType.ExperienceType, (Object) null);
        }
        return new c(str, (Message.ConversationEntryMessageType) triple.component1(), (MessageFormat.FormatType) triple.component2(), (String) triple.component3(), inReplyToMessageId, messageReason, id, bool);
    }

    static /* synthetic */ c d(Message message, String str, MessageReason messageReason, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            messageReason = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        return c(message, str, messageReason, bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX WARN: Code duplicated, block: B:226:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker, uh0.e] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message] */
    /* JADX WARN: Type inference failed for: r4v21 */
    @NotNull
    public static final Message e(@NotNull DatabaseMessageWithRelated databaseMessageWithRelated, @Nullable DatabaseMessageWithRelated databaseMessageWithRelated2, @NotNull String str) throws NoWhenBranchMatchedException {
        ai0.c base;
        String formTitle;
        ai0.c base2;
        List<Map<String, Object>> listEmptyList;
        ai0.c base3;
        ?? r13;
        Message.FormMessage formMessage;
        FormFormat formFormatB;
        ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat;
        ChoicesResponseFormat experienceTypeFormat;
        List listEmptyList2;
        Object titleOptionItem;
        Object participantClientMenuOptionItem;
        Map mapEmptyMap;
        String str2;
        List listEmptyList3;
        ChoicesFormat quickRepliesFormat;
        Object titleOptionItem2;
        Object participantClientMenuOptionItem2;
        Map mapEmptyMap2;
        ChoicesFormat experienceTypeFormat2;
        List listEmptyList4;
        String str3;
        Object titleOptionItem3;
        Map mapEmptyMap3;
        String str4;
        ChoicesFormat carouselFormat;
        List listEmptyList5;
        ArrayList arrayList;
        String str5;
        Object titleOptionItem4;
        Object participantClientMenuOptionItem3;
        Map mapEmptyMap4;
        CitationContent citationContent;
        StaticContentFormat textFormat;
        StaticContentFormat staticContentFormatB;
        List listEmptyList6;
        AttachmentType attachmentTypeEnumValueOfOrDefault$default;
        String str6 = str;
        Intrinsics.checkNotNullParameter(databaseMessageWithRelated, "<this>");
        Intrinsics.checkNotNullParameter(str6, "parentEntryIdentifier");
        MessageFormat.FormatType formatType = databaseMessageWithRelated.getBase().getFormatType();
        String str7 = "";
        if (formatType instanceof StaticContentFormat.StaticContentFormatType) {
            switch (a.a[((StaticContentFormat.StaticContentFormatType) formatType).ordinal()]) {
                case 1:
                    String text = databaseMessageWithRelated.getBase().getText();
                    if (text == null) {
                        text = "";
                    }
                    List<DatabaseCitationWithRelated> listG = databaseMessageWithRelated.g();
                    if (listG == null) {
                        citationContent = null;
                    } else {
                        if (listG.isEmpty()) {
                            listG = null;
                        }
                        if (listG != null) {
                            citationContent = new CitationContent(wh0.b.c(databaseMessageWithRelated.g()));
                        } else {
                            citationContent = null;
                        }
                    }
                    textFormat = new StaticContentFormat.TextFormat(text, citationContent);
                    staticContentFormatB = textFormat;
                    String inReplyToMessageId = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text2 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text2 != null ? text2 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 2:
                    String text3 = databaseMessageWithRelated.getBase().getText();
                    DatabaseAttachment attachment = databaseMessageWithRelated.getAttachment();
                    if (attachment != null) {
                        FileAsset.GenericAsset genericAsset = new FileAsset.GenericAsset(attachment.getId(), attachment.getParentEntryId(), attachment.getUrl(), attachment.getName(), null, attachment.getMimeType(), attachment.g());
                        ym0.a aVar = ym0.a.a;
                        boolean zH = aVar.h(attachment.getMimeType());
                        if (zH) {
                            attachmentTypeEnumValueOfOrDefault$default = AttachmentType.Pdf;
                        } else {
                            if (zH) {
                                throw new NoWhenBranchMatchedException();
                            }
                            attachmentTypeEnumValueOfOrDefault$default = AttachmentType.Companion.enumValueOfOrDefault$default(AttachmentType.INSTANCE, aVar.f(attachment.getMimeType()), null, 2, null);
                        }
                        int i = vh0.b.a.a[attachmentTypeEnumValueOfOrDefault$default.ordinal()];
                        listEmptyList6 = CollectionsKt.listOf(i != 1 ? i != 2 ? genericAsset : new FileAsset.PdfAsset(genericAsset.getId(), genericAsset.getParentEntryId(), genericAsset.getUrl(), genericAsset.getName(), genericAsset.getMimeType(), genericAsset.getAttachmentUploadResult(), null, 64, null) : new FileAsset.ImageAsset(genericAsset));
                        if (listEmptyList6 == null) {
                            listEmptyList6 = CollectionsKt.emptyList();
                        }
                    } else {
                        listEmptyList6 = CollectionsKt.emptyList();
                    }
                    textFormat = new StaticContentFormat.AttachmentsFormat(text3, listEmptyList6);
                    staticContentFormatB = textFormat;
                    String inReplyToMessageId2 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text4 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text4 != null ? text4 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId2, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 3:
                    DatabaseRichLink richLink = databaseMessageWithRelated.getRichLink();
                    if (richLink != null) {
                        staticContentFormatB = l.b(richLink, databaseMessageWithRelated.getBase().getText());
                    } else {
                        staticContentFormatB = null;
                    }
                    String inReplyToMessageId3 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text5 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text5 != null ? text5 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId3, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 4:
                    DatabaseWebView webView = databaseMessageWithRelated.getWebView();
                    if (webView != null) {
                        staticContentFormatB = n.c(webView);
                    } else {
                        staticContentFormatB = null;
                    }
                    String inReplyToMessageId4 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text6 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text6 != null ? text6 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId4, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 5:
                    DatabaseExperienceType experienceType = databaseMessageWithRelated.getExperienceType();
                    if (experienceType != null) {
                        staticContentFormatB = yh0.d.b(experienceType);
                    } else {
                        staticContentFormatB = null;
                    }
                    String inReplyToMessageId5 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text7 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text7 != null ? text7 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId5, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 6:
                    DatabaseErrorMessageWithRelated errorMessage = databaseMessageWithRelated.getErrorMessage();
                    if (errorMessage != null) {
                        staticContentFormatB = xh0.d.b(errorMessage);
                    } else {
                        staticContentFormatB = null;
                    }
                    String inReplyToMessageId6 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text8 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text8 != null ? text8 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId6, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                case 7:
                    DatabaseCancelAction cancelAction = databaseMessageWithRelated.getCancelAction();
                    if (cancelAction != null) {
                        staticContentFormatB = b.b(cancelAction);
                    } else {
                        staticContentFormatB = null;
                    }
                    String inReplyToMessageId7 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                    if (staticContentFormatB == null) {
                        String text9 = databaseMessageWithRelated.getBase().getText();
                        staticContentFormatB = new StaticContentFormat.TextFormat(text9 != null ? text9 : "", null, 2, null);
                    }
                    return new Message.StaticContentMessage(str6, inReplyToMessageId7, staticContentFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (!(formatType instanceof ChoicesFormat.ChoicesFormatType)) {
            if (!(formatType instanceof ChoicesResponseFormat.ChoicesResponseFormatType)) {
                if (formatType instanceof FormFormat.FormFormatType) {
                    int i2 = a.d[((FormFormat.FormFormatType) formatType).ordinal()];
                    if (i2 != 1 && i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DatabaseFormInputsWithRelated form = databaseMessageWithRelated.getForm();
                    if (form == null || (formFormatB = zh0.b.b(form)) == null) {
                        r13 = 0;
                        formMessage = null;
                    } else {
                        r13 = 0;
                        formMessage = new Message.FormMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), formFormatB, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                    }
                    if (formMessage == null) {
                        return new Message.FormMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), new FormFormat.InputsFormat(new TitleItem.DefaultTitleItem("", r13, 2, r13), new TitleItem.DefaultTitleItem("", r13, 2, r13), CollectionsKt.emptyList()), databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, r13, databaseMessageWithRelated2.getBase().getEntryId(), 1, r13) : r13, null, null, null, null, 240, null);
                    }
                    return formMessage;
                }
                if (!(formatType instanceof FormResponseFormat.FormResponseFormatType)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i3 = a.f[((FormResponseFormat.FormResponseFormatType) formatType).ordinal()];
                if (i3 == 1) {
                    ai0.e formResponse = databaseMessageWithRelated.getFormResponse();
                    if (formResponse != null && (base = formResponse.getBase()) != null && (formTitle = base.getFormTitle()) != null) {
                        str7 = formTitle;
                    }
                    TitleItem.DefaultTitleItem defaultTitleItem = new TitleItem.DefaultTitleItem(str7, null, 2, null);
                    ai0.e formResponse2 = databaseMessageWithRelated.getFormResponse();
                    return new Message.FormResponseMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), new FormResponseFormat.InputsFormResponseFormat(defaultTitleItem, g.b(formResponse2 != null ? formResponse2.c() : null)), databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                }
                if (i3 == 2) {
                    ai0.e formResponse3 = databaseMessageWithRelated.getFormResponse();
                    FormResult.FormResultType resultType = (formResponse3 == null || (base2 = formResponse3.getBase()) == null) ? null : base2.getResultType();
                    int i4 = resultType == null ? -1 : a.e[resultType.ordinal()];
                    return new Message.FormResponseMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), new FormResponseFormat.ResultFormResponseFormat(i4 != 1 ? i4 != 2 ? new FormResult.FormRecordsResult(CollectionsKt.emptyList()) : new FormResult.FormErrorResult(ai0.b.a(databaseMessageWithRelated.getFormResponse().b())) : new FormResult.FormRecordsResult(ai0.g.a(databaseMessageWithRelated.getFormResponse().d()))), databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
                }
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ai0.e formResponse4 = databaseMessageWithRelated.getFormResponse();
                if (formResponse4 == null || (base3 = formResponse4.getBase()) == null || (listEmptyList = base3.b()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return new Message.FormResponseMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), new FormResponseFormat.ExperienceTypeResponseFormat(new ExperienceTypeFormResponse.ExperienceTypeFormResponseValues(listEmptyList)), databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
            }
            int i5 = a.c[((ChoicesResponseFormat.ChoicesResponseFormatType) formatType).ordinal()];
            if (i5 == 1) {
                String inReplyToMessageId8 = databaseMessageWithRelated.getBase().getInReplyToMessageId();
                if (inReplyToMessageId8 != null) {
                    List<DatabaseOptionItem> listF = databaseMessageWithRelated.f();
                    if (listF != null) {
                        List<DatabaseOptionItem> list = listF;
                        listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (DatabaseOptionItem databaseOptionItem : list) {
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                                String optionId = databaseOptionItem.getOptionId();
                                String optionValue = databaseOptionItem.getOptionValue();
                                if (optionValue == null) {
                                    optionValue = databaseOptionItem.getTitle();
                                }
                                titleOptionItem = new OptionItem.SelectionsOptionItem(optionId, inReplyToMessageId8, optionValue);
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                                    List<Map<String, Object>> listA = databaseOptionItem.a();
                                    if (listA == null || (mapEmptyMap = (Map) CollectionsKt.firstOrNull(listA)) == null) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                    participantClientMenuOptionItem = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem.getOptionId(), inReplyToMessageId8, mapEmptyMap, null, 8, null);
                                } else {
                                    String str8 = inReplyToMessageId8;
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class))) {
                                        String optionId2 = databaseOptionItem.getOptionId();
                                        String title = databaseOptionItem.getTitle();
                                        participantClientMenuOptionItem = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId2, str8, title == null ? "" : title, null, 8, null);
                                        inReplyToMessageId8 = str8;
                                    } else {
                                        inReplyToMessageId8 = str8;
                                        String optionId3 = databaseOptionItem.getOptionId();
                                        String title2 = databaseOptionItem.getTitle();
                                        if (title2 == null) {
                                            title2 = "";
                                        }
                                        TitleItem.DefaultTitleItem defaultTitleItem2 = new TitleItem.DefaultTitleItem(title2, null, 2, null);
                                        String optionValue2 = databaseOptionItem.getOptionValue();
                                        titleOptionItem = new OptionItem.TypedOptionItem.TitleOptionItem(optionId3, inReplyToMessageId8, defaultTitleItem2, new TitleItem.DefaultTitleItem((optionValue2 == null && (optionValue2 = databaseOptionItem.getTitle()) == null) ? "" : optionValue2, null, 2, null));
                                    }
                                }
                                titleOptionItem = participantClientMenuOptionItem;
                            }
                            listEmptyList2.add((OptionItem.SelectionsOptionItem) titleOptionItem);
                        }
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    choicesResponseSelectionsFormat = new ChoicesResponseFormat.ChoicesResponseSelectionsFormat(listEmptyList2);
                } else {
                    choicesResponseSelectionsFormat = new ChoicesResponseFormat.ChoicesResponseSelectionsFormat(CollectionsKt.emptyList());
                }
                experienceTypeFormat = choicesResponseSelectionsFormat;
            } else {
                if (i5 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DatabaseExperienceTypeResponse experienceTypeResponse = databaseMessageWithRelated.getExperienceTypeResponse();
                experienceTypeFormat = experienceTypeResponse != null ? new ChoicesResponseFormat.ExperienceTypeFormat(new ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection(experienceTypeResponse.d())) : new ChoicesResponseFormat.ExperienceTypeFormat(new ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection(CollectionsKt.emptyList()));
            }
            return new Message.ChoicesResponseMessage(str, databaseMessageWithRelated.getBase().getInReplyToMessageId(), experienceTypeFormat, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
        }
        int i6 = a.b[((ChoicesFormat.ChoicesFormatType) formatType).ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    str4 = str6;
                    DatabaseCarouselWithRelated carousel = databaseMessageWithRelated.getCarousel();
                    if (carousel == null || (carouselFormat = vh0.d.b(carousel, str4)) == null) {
                        carouselFormat = new ChoicesFormat.CarouselFormat(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                    }
                } else {
                    if (i6 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DatabaseExperienceTypeChoices experienceTypeChoices = databaseMessageWithRelated.getExperienceTypeChoices();
                    if (experienceTypeChoices != null) {
                        String message = experienceTypeChoices.getMessage();
                        String targetType = experienceTypeChoices.getTargetType();
                        String targetProperty = experienceTypeChoices.getTargetProperty();
                        String sourceType = experienceTypeChoices.getSourceType();
                        String sourceProperty = experienceTypeChoices.getSourceProperty();
                        String optionType = experienceTypeChoices.getOptionType();
                        List<DatabaseOptionItem> listE = databaseMessageWithRelated.e();
                        if (listE != null) {
                            List<DatabaseOptionItem> list2 = listE;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (DatabaseOptionItem databaseOptionItem2 : list2) {
                                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class);
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                                    String optionId4 = databaseOptionItem2.getOptionId();
                                    String optionValue3 = databaseOptionItem2.getOptionValue();
                                    if (optionValue3 == null) {
                                        optionValue3 = databaseOptionItem2.getTitle();
                                    }
                                    titleOptionItem4 = new OptionItem.SelectionsOptionItem(optionId4, str6, optionValue3);
                                    str5 = str6;
                                    arrayList = arrayList2;
                                } else {
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                                        List<Map<String, Object>> listA2 = databaseOptionItem2.a();
                                        if (listA2 == null || (mapEmptyMap4 = (Map) CollectionsKt.firstOrNull(listA2)) == null) {
                                            mapEmptyMap4 = MapsKt.emptyMap();
                                        }
                                        arrayList = arrayList2;
                                        participantClientMenuOptionItem3 = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem2.getOptionId(), str, mapEmptyMap4, null, 8, null);
                                        str5 = str;
                                    } else {
                                        arrayList = arrayList2;
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class))) {
                                            String optionId5 = databaseOptionItem2.getOptionId();
                                            String title3 = databaseOptionItem2.getTitle();
                                            participantClientMenuOptionItem3 = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId5, str, title3 == null ? "" : title3, null, 8, null);
                                            str5 = str;
                                        } else {
                                            str5 = str;
                                            String optionId6 = databaseOptionItem2.getOptionId();
                                            String title4 = databaseOptionItem2.getTitle();
                                            if (title4 == null) {
                                                title4 = "";
                                            }
                                            TitleItem.DefaultTitleItem defaultTitleItem3 = new TitleItem.DefaultTitleItem(title4, null, 2, null);
                                            String optionValue4 = databaseOptionItem2.getOptionValue();
                                            if (optionValue4 == null && (optionValue4 = databaseOptionItem2.getTitle()) == null) {
                                                optionValue4 = "";
                                            }
                                            titleOptionItem4 = new OptionItem.TypedOptionItem.TitleOptionItem(optionId6, str5, defaultTitleItem3, new TitleItem.DefaultTitleItem(optionValue4, null, 2, null));
                                        }
                                    }
                                    titleOptionItem4 = participantClientMenuOptionItem3;
                                }
                                arrayList.add((OptionItem.TypedOptionItem.ExperienceTypeOptionItem) titleOptionItem4);
                                str6 = str5;
                                arrayList2 = arrayList;
                            }
                            str4 = str6;
                            listEmptyList5 = arrayList2;
                        } else {
                            str4 = str6;
                            listEmptyList5 = CollectionsKt.emptyList();
                        }
                        experienceTypeFormat2 = new ChoicesFormat.ExperienceTypeFormat(message, targetType, targetProperty, sourceType, sourceProperty, optionType, listEmptyList5);
                    } else {
                        str4 = str6;
                        List listEmptyList7 = CollectionsKt.emptyList();
                        String text10 = databaseMessageWithRelated.getBase().getText();
                        carouselFormat = new ChoicesFormat.DisplayableOptionsFormat(listEmptyList7, text10 != null ? text10 : "");
                    }
                    str2 = str4;
                }
                experienceTypeFormat2 = carouselFormat;
                str2 = str4;
            } else {
                String str9 = str6;
                List<DatabaseOptionItem> listE2 = databaseMessageWithRelated.e();
                if (listE2 != null) {
                    List<DatabaseOptionItem> list3 = listE2;
                    listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (DatabaseOptionItem databaseOptionItem3 : list3) {
                        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                            String optionId7 = databaseOptionItem3.getOptionId();
                            String optionValue5 = databaseOptionItem3.getOptionValue();
                            if (optionValue5 == null) {
                                optionValue5 = databaseOptionItem3.getTitle();
                            }
                            titleOptionItem3 = new OptionItem.SelectionsOptionItem(optionId7, str9, optionValue5);
                            str3 = str9;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                            List<Map<String, Object>> listA3 = databaseOptionItem3.a();
                            if (listA3 == null || (mapEmptyMap3 = (Map) CollectionsKt.firstOrNull(listA3)) == null) {
                                mapEmptyMap3 = MapsKt.emptyMap();
                            }
                            Map map = mapEmptyMap3;
                            str3 = str;
                            titleOptionItem3 = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem3.getOptionId(), str3, map, null, 8, null);
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class))) {
                            String optionId8 = databaseOptionItem3.getOptionId();
                            String title5 = databaseOptionItem3.getTitle();
                            String str10 = title5 == null ? "" : title5;
                            str3 = str;
                            titleOptionItem3 = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId8, str3, str10, null, 8, null);
                        } else {
                            str3 = str;
                            String optionId9 = databaseOptionItem3.getOptionId();
                            String title6 = databaseOptionItem3.getTitle();
                            if (title6 == null) {
                                title6 = "";
                            }
                            TitleItem.DefaultTitleItem defaultTitleItem4 = new TitleItem.DefaultTitleItem(title6, null, 2, null);
                            String optionValue6 = databaseOptionItem3.getOptionValue();
                            if (optionValue6 == null && (optionValue6 = databaseOptionItem3.getTitle()) == null) {
                                optionValue6 = "";
                            }
                            titleOptionItem3 = new OptionItem.TypedOptionItem.TitleOptionItem(optionId9, str3, defaultTitleItem4, new TitleItem.DefaultTitleItem(optionValue6, null, 2, null));
                        }
                        listEmptyList4.add((OptionItem.TypedOptionItem) titleOptionItem3);
                        str9 = str3;
                    }
                    str2 = str9;
                } else {
                    str2 = str9;
                    listEmptyList4 = CollectionsKt.emptyList();
                }
                String text11 = databaseMessageWithRelated.getBase().getText();
                quickRepliesFormat = new ChoicesFormat.DisplayableOptionsFormat(listEmptyList4, text11 != null ? text11 : "");
            }
            return new Message.ChoicesMessage(str2, databaseMessageWithRelated.getBase().getInReplyToMessageId(), experienceTypeFormat2, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
        }
        str2 = str6;
        List<DatabaseOptionItem> listE3 = databaseMessageWithRelated.e();
        if (listE3 != null) {
            List<DatabaseOptionItem> list4 = listE3;
            listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            for (DatabaseOptionItem databaseOptionItem4 : list4) {
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.class);
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                    String optionId10 = databaseOptionItem4.getOptionId();
                    String optionValue7 = databaseOptionItem4.getOptionValue();
                    if (optionValue7 == null) {
                        optionValue7 = databaseOptionItem4.getTitle();
                    }
                    titleOptionItem2 = new OptionItem.SelectionsOptionItem(optionId10, str2, optionValue7);
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                        List<Map<String, Object>> listA4 = databaseOptionItem4.a();
                        if (listA4 == null || (mapEmptyMap2 = (Map) CollectionsKt.firstOrNull(listA4)) == null) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        participantClientMenuOptionItem2 = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem4.getOptionId(), str2, mapEmptyMap2, null, 8, null);
                        str2 = str;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class))) {
                        String optionId11 = databaseOptionItem4.getOptionId();
                        String title7 = databaseOptionItem4.getTitle();
                        String str11 = title7 == null ? "" : title7;
                        str2 = str;
                        participantClientMenuOptionItem2 = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId11, str2, str11, null, 8, null);
                    } else {
                        str2 = str;
                        String optionId12 = databaseOptionItem4.getOptionId();
                        String title8 = databaseOptionItem4.getTitle();
                        if (title8 == null) {
                            title8 = "";
                        }
                        TitleItem.DefaultTitleItem defaultTitleItem5 = new TitleItem.DefaultTitleItem(title8, null, 2, null);
                        String optionValue8 = databaseOptionItem4.getOptionValue();
                        if (optionValue8 == null && (optionValue8 = databaseOptionItem4.getTitle()) == null) {
                            optionValue8 = "";
                        }
                        titleOptionItem2 = new OptionItem.TypedOptionItem.TitleOptionItem(optionId12, str2, defaultTitleItem5, new TitleItem.DefaultTitleItem(optionValue8, null, 2, null));
                    }
                    titleOptionItem2 = participantClientMenuOptionItem2;
                }
                listEmptyList3.add((OptionItem.TypedOptionItem) titleOptionItem2);
            }
        } else {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        String text12 = databaseMessageWithRelated.getBase().getText();
        quickRepliesFormat = new ChoicesFormat.QuickRepliesFormat(listEmptyList3, text12 != null ? text12 : "");
        experienceTypeFormat2 = quickRepliesFormat;
        return new Message.ChoicesMessage(str2, databaseMessageWithRelated.getBase().getInReplyToMessageId(), experienceTypeFormat2, databaseMessageWithRelated2 != null ? f(databaseMessageWithRelated2, null, databaseMessageWithRelated2.getBase().getEntryId(), 1, null) : null, null, null, null, null, 240, null);
    }

    public static /* synthetic */ Message f(DatabaseMessageWithRelated databaseMessageWithRelated, DatabaseMessageWithRelated databaseMessageWithRelated2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            databaseMessageWithRelated2 = null;
        }
        return e(databaseMessageWithRelated, databaseMessageWithRelated2, str);
    }
}
