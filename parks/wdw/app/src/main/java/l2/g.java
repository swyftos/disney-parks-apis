package l2;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryExtKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import e3.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.m;
import n1.w;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rk0.c;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001a\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\r8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u000e*\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u000e*\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000e*\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013\"\u0018\u0010\u001d\u001a\u00020\u001a*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010!\u001a\u0004\u0018\u00010\u001e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0017\u0010%\u001a\u0004\u0018\u00010\"*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0018\u0010)\u001a\u00020&*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010-\u001a\u0004\u0018\u00010**\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"", "isEstimatedWaitTimeAvailable", "", "estimatedWaitTimeInSeconds", "", "a", "(ZLjava/lang/Integer;Ln1/m;I)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Ljava/lang/String;", "displayName", "i", "rawText", "Lnk0/a$a;", "Lsk0/a0;", "m", "(Lnk0/a$a;Ln1/m;I)Lsk0/a0;", TextBundle.TEXT_ENTRY, "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Ln1/m;I)Lsk0/a0;", "g", "messageText", "h", "participantChangedText", "j", "routingResultText", "Lnk0/a;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lnk0/a;", "asChatFeedEntry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "e", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "message", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "f", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "messageContent", "Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "senderWithDisplayName", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "attachmentType", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationEntryExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ConversationEntryExt.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryExtKt\n*L\n1#1,267:1\n1#2:268\n15#3,5:269\n*S KotlinDebug\n*F\n+ 1 ConversationEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationEntryExtKt\n*L\n244#1:269,5\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[ConversationEntryStatus.values().length];
            try {
                iArr[ConversationEntryStatus.Error.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[ParticipantChangedOperation.values().length];
            try {
                iArr2[ParticipantChangedOperation.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            b = iArr2;
            int[] iArr3 = new int[RoutingType.values().length];
            try {
                iArr3[RoutingType.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr3[RoutingType.Transfer.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            c = iArr3;
            int[] iArr4 = new int[ParticipantRoleType.values().length];
            try {
                iArr4[ParticipantRoleType.Agent.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr4[ParticipantRoleType.Chatbot.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr4[ParticipantRoleType.EndUser.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[ParticipantRoleType.System.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[ParticipantRoleType.Supervisor.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[ParticipantRoleType.Router.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            d = iArr4;
        }
    }

    private static final String a(boolean z, Integer num, m mVar, int i) {
        String strB;
        if (w.P()) {
            w.Y(-145927225, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.estimatedWaitTimeText (ConversationEntryExt.kt:178)");
        }
        String str = null;
        if (z) {
            mVar.s(-810850364);
            if (num == null) {
                mVar.s(-810850365);
            } else {
                mVar.s(-810850364);
                int iIntValue = num.intValue();
                if (iIntValue <= 60) {
                    mVar.s(1422654871);
                    strB = h.a(nk0.h.smi_routing_wait_resolved_short, mVar, 0);
                    mVar.q();
                } else {
                    mVar.s(1422658218);
                    strB = h.b(nk0.h.smi_routing_wait_resolved_minutes, new Object[]{String.valueOf(c.a.i(iIntValue))}, mVar, 0);
                    mVar.q();
                }
                str = strB;
            }
            mVar.q();
            mVar.q();
        } else {
            mVar.s(-810477465);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final nk0.a b(@NotNull ConversationEntry conversationEntry) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        EntryPayload payload = conversationEntry.getPayload();
        if (payload instanceof EntryPayload.StreamingTokenPayload) {
            return new ok0.a.b(conversationEntry);
        }
        if ((payload instanceof EntryPayload.MessagePayload) || (payload instanceof EntryPayload.UnknownEntryPayload)) {
            switch (a.d[conversationEntry.getSender().getRoleType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return new ok0.a.b(conversationEntry);
                case 4:
                    return new ok0.a.C0038a(conversationEntry);
                case 5:
                case 6:
                    return new ok0.a.c(conversationEntry);
                default:
                    return new ok0.a.b(conversationEntry);
            }
        }
        if ((payload instanceof EntryPayload.SessionStatusChangedPayload) || (payload instanceof EntryPayload.ParticipantChangedPayload) || (payload instanceof EntryPayload.RoutingResultPayload)) {
            return new ok0.a.C0038a(conversationEntry);
        }
        if ((payload instanceof EntryPayload.AcknowledgeDeliveryPayload) || (payload instanceof EntryPayload.AcknowledgeReadPayload) || (payload instanceof EntryPayload.RoutingWorkResultPayload) || (payload instanceof EntryPayload.TypingIndicatorPayload) || (payload instanceof EntryPayload.TypingStartedIndicatorPayload) || (payload instanceof EntryPayload.TypingStoppedIndicatorPayload) || (payload instanceof EntryPayload.ProgressIndicatorPayload) || (payload instanceof EntryPayload.MessageUpdatedPayload) || (payload instanceof EntryPayload.CloseConversationPayload) || (payload instanceof EntryPayload.QueuePositionPayload) || (payload instanceof EntryPayload.ConversationUpdatedPayload) || (payload instanceof EntryPayload.ModalityConnectionPayload) || (payload instanceof EntryPayload.SessionContextPayload)) {
            return new ok0.a.c(conversationEntry);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public static final AttachmentType c(@NotNull ConversationEntry conversationEntry) {
        FileAsset fileAsset;
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        StaticContentFormat.AttachmentsFormat attachmentsFormatF = f(conversationEntry);
        if (!(attachmentsFormatF instanceof StaticContentFormat.AttachmentsFormat) || (fileAsset = (FileAsset) CollectionsKt.firstOrNull(attachmentsFormatF.getAttachments())) == null) {
            return null;
        }
        return fileAsset.getAttachmentType();
    }

    @NotNull
    public static final String d(@NotNull ConversationEntry conversationEntry) {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        return StringsKt.isBlank(conversationEntry.getSenderDisplayName()) ? conversationEntry.getSender().getRoleType().name() : conversationEntry.getSenderDisplayName();
    }

    @Nullable
    public static final Message e(@NotNull ConversationEntry conversationEntry) {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        return ConversationEntryExtKt.getMessage(conversationEntry);
    }

    @Nullable
    public static final MessageFormat f(@NotNull ConversationEntry conversationEntry) {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        Message message = ConversationEntryExtKt.getMessage(conversationEntry);
        if (message != null) {
            return message.getContent();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getMessageText")
    private static final SMIStringResource g(ConversationEntry conversationEntry, m mVar, int i) throws NoWhenBranchMatchedException {
        String strI;
        Message abstractMessage;
        if (w.P()) {
            w.Y(-1829915950, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-messageText> (ConversationEntryExt.kt:98)");
        }
        EntryPayload.MessagePayload payload = conversationEntry.getPayload();
        EntryPayload.MessagePayload messagePayload = payload instanceof EntryPayload.MessagePayload ? payload : null;
        MessageFormat content = (messagePayload == null || (abstractMessage = messagePayload.getAbstractMessage()) == null) ? null : abstractMessage.getContent();
        if ((content instanceof StaticContentFormat.AttachmentsFormat) || (content instanceof StaticContentFormat.TextFormat) || (content instanceof StaticContentFormat.ExperienceTypeFormat) || (content instanceof StaticContentFormat.ErrorMessageFormat) || (content instanceof ChoicesFormat.DisplayableOptionsFormat) || (content instanceof ChoicesFormat.QuickRepliesFormat) || (content instanceof ChoicesFormat.ExperienceTypeFormat) || (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) || (content instanceof ChoicesResponseFormat.ExperienceTypeFormat) || (content instanceof FormFormat.InputsFormat) || (content instanceof StaticContentFormat.WebViewFormat) || (content instanceof StaticContentFormat.RichLinkFormat) || (content instanceof StaticContentFormat.CancelActionFormat) || (content instanceof ChoicesFormat.CarouselFormat)) {
            mVar.s(-1907576391);
            mVar.q();
            strI = i(conversationEntry);
        } else if (content instanceof FormResponseFormat.InputsFormResponseFormat) {
            mVar.s(994767211);
            if (a.a[conversationEntry.getStatus().ordinal()] == 1) {
                mVar.s(-1907571352);
                strI = h.a(nk0.h.smi_form_message_result_error, mVar, 0);
                mVar.q();
            } else {
                mVar.s(-1907568691);
                strI = h.a(nk0.h.smi_form_message_result_submitting, mVar, 0);
                mVar.q();
            }
            mVar.q();
        } else if (content instanceof FormResponseFormat.ResultFormResponseFormat) {
            mVar.s(995074731);
            FormResult result = ((FormResponseFormat.ResultFormResponseFormat) content).getResult();
            if (result instanceof FormResult.FormErrorResult) {
                mVar.s(-1907561208);
                strI = h.a(nk0.h.smi_form_message_result_error, mVar, 0);
                mVar.q();
            } else {
                if (!(result instanceof FormResult.FormRecordsResult)) {
                    mVar.s(-1907563465);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-1907557686);
                strI = h.a(nk0.h.smi_form_message_result_success, mVar, 0);
                mVar.q();
            }
            mVar.q();
        } else {
            if (!(content instanceof FormResponseFormat.ExperienceTypeResponseFormat) && !(content instanceof FormFormat.ExperienceTypeFormat) && content != null) {
                mVar.s(-1907601354);
                mVar.q();
                throw new NoWhenBranchMatchedException();
            }
            mVar.s(995458603);
            mVar.q();
            strI = null;
        }
        SMIStringResource sMIStringResourceA = strI != null ? SMIStringResource.INSTANCE.a(strI) : null;
        if (w.P()) {
            w.X();
        }
        return sMIStringResourceA;
    }

    @JvmName(name = "getParticipantChangedText")
    private static final SMIStringResource h(ConversationEntry conversationEntry, m mVar, int i) {
        String strB;
        List entries;
        if (w.P()) {
            w.Y(-828324796, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-participantChangedText> (ConversationEntryExt.kt:133)");
        }
        EntryPayload.ParticipantChangedPayload payload = conversationEntry.getPayload();
        EntryPayload.ParticipantChangedPayload participantChangedPayload = payload instanceof EntryPayload.ParticipantChangedPayload ? payload : null;
        ParticipantChangedEntry participantChangedEntry = (participantChangedPayload == null || (entries = participantChangedPayload.getEntries()) == null) ? null : (ParticipantChangedEntry) CollectionsKt.firstOrNull(entries);
        if (participantChangedEntry == null) {
            mVar.s(-2036728665);
            mVar.q();
            strB = null;
        } else {
            mVar.s(-2036728664);
            if (a.b[participantChangedEntry.getOperation().ordinal()] == 1) {
                mVar.s(1701642732);
                strB = h.b(nk0.h.smi_participant_changed_joined, new Object[]{participantChangedEntry.getDisplayName()}, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1701646090);
                strB = h.b(nk0.h.smi_participant_changed_left, new Object[]{participantChangedEntry.getDisplayName()}, mVar, 0);
                mVar.q();
            }
            mVar.q();
        }
        SMIStringResource sMIStringResourceA = strB != null ? SMIStringResource.INSTANCE.a(strB) : null;
        if (w.P()) {
            w.X();
        }
        return sMIStringResourceA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Nullable
    public static final String i(@NotNull ConversationEntry conversationEntry) throws NoWhenBranchMatchedException {
        String title;
        TitleItem.TitleImageItem titleItem;
        Message abstractMessage;
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        EntryPayload.MessagePayload payload = conversationEntry.getPayload();
        EntryPayload.MessagePayload messagePayload = payload instanceof EntryPayload.MessagePayload ? payload : null;
        MessageFormat content = (messagePayload == null || (abstractMessage = messagePayload.getAbstractMessage()) == null) ? null : abstractMessage.getContent();
        if (content instanceof StaticContentFormat.AttachmentsFormat) {
            StaticContentFormat.AttachmentsFormat attachmentsFormat = (StaticContentFormat.AttachmentsFormat) content;
            title = attachmentsFormat.getText();
            if (title == null) {
                FileAsset fileAsset = (FileAsset) CollectionsKt.firstOrNull(attachmentsFormat.getAttachments());
                if (fileAsset != null) {
                    title = fileAsset.getName();
                } else {
                    title = null;
                }
            }
        } else if (content instanceof StaticContentFormat.TextFormat) {
            title = ((StaticContentFormat.TextFormat) content).getText();
        } else if (content instanceof StaticContentFormat.ExperienceTypeFormat) {
            title = ((StaticContentFormat.ExperienceTypeFormat) content).getMessage();
        } else if (content instanceof StaticContentFormat.ErrorMessageFormat) {
            title = ((StaticContentFormat.ErrorMessageFormat) content).getTitle();
        } else if (content instanceof ChoicesFormat.CarouselFormat) {
            TitleItem.TitleItemWithInteractions titleItemWithInteractions = (TitleItem.TitleItemWithInteractions) CollectionsKt.firstOrNull(((ChoicesFormat.CarouselFormat) content).getItems());
            if (titleItemWithInteractions == null || (titleItem = titleItemWithInteractions.getTitleItem()) == null) {
                title = null;
            } else {
                title = titleItem.getTitle();
            }
        } else if (content instanceof ChoicesFormat.DisplayableOptionsFormat) {
            title = ((ChoicesFormat.DisplayableOptionsFormat) content).getText();
        } else if (content instanceof ChoicesFormat.QuickRepliesFormat) {
            title = ((ChoicesFormat.QuickRepliesFormat) content).getText();
        } else if (content instanceof ChoicesFormat.ExperienceTypeFormat) {
            title = ((ChoicesFormat.ExperienceTypeFormat) content).getMessage();
        } else if (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
            OptionItem.SelectionsOptionItem selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(((ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content).getSelectedOptions());
            if (selectionsOptionItem != null) {
                title = selectionsOptionItem.getTitle();
            } else {
                title = null;
            }
        } else if (content instanceof FormFormat.InputsFormat) {
            title = ((FormFormat.InputsFormat) content).getMessage().getTitle();
        } else if (content instanceof StaticContentFormat.WebViewFormat) {
            title = ((StaticContentFormat.WebViewFormat) content).getTitle().getTitle();
        } else if (content instanceof StaticContentFormat.RichLinkFormat) {
            title = ((StaticContentFormat.RichLinkFormat) content).getLinkItem().getTitleItem().getTitle();
        } else {
            if (!(content instanceof FormResponseFormat.InputsFormResponseFormat) && !(content instanceof FormResponseFormat.ResultFormResponseFormat) && !(content instanceof ChoicesResponseFormat.ExperienceTypeFormat) && !(content instanceof FormFormat.ExperienceTypeFormat) && !(content instanceof FormResponseFormat.ExperienceTypeResponseFormat) && !(content instanceof StaticContentFormat.CancelActionFormat) && content != null) {
                throw new NoWhenBranchMatchedException();
            }
            title = null;
        }
        if (title == null || StringsKt.isBlank(title)) {
            return null;
        }
        return title;
    }

    @JvmName(name = "getRoutingResultText")
    private static final SMIStringResource j(ConversationEntry conversationEntry, m mVar, int i) {
        if (w.P()) {
            w.Y(1396726682, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-routingResultText> (ConversationEntryExt.kt:145)");
        }
        EntryPayload.RoutingResultPayload payload = conversationEntry.getPayload();
        SMIStringResource sMIStringResource = null;
        EntryPayload.RoutingResultPayload routingResultPayload = payload instanceof EntryPayload.RoutingResultPayload ? payload : null;
        if (routingResultPayload == null) {
            mVar.s(241540188);
        } else {
            mVar.s(241540189);
            if (routingResultPayload.getRoutingType() == RoutingType.Conference) {
                mVar.s(-2081962229);
                mVar.q();
            } else if (CollectionsKt.listOf(new RoutingFailureType[]{RoutingFailureType.SubmissionError, RoutingFailureType.RoutingError, RoutingFailureType.Cancelled}).contains(routingResultPayload.getFailureType())) {
                mVar.s(-2081656444);
                String failureReason = routingResultPayload.getFailureReason();
                if (failureReason != null) {
                    if (failureReason.length() <= 0) {
                        failureReason = null;
                    }
                    if (failureReason != null) {
                        sMIStringResource = SMIStringResource.INSTANCE.a(failureReason);
                    }
                }
                if (sMIStringResource == null) {
                    mVar.s(2011064610);
                    SMIStringResource sMIStringResourceA = SMIStringResource.INSTANCE.a(h.a(nk0.h.smi_routing_failure_event_text, mVar, 0));
                    mVar.q();
                    sMIStringResource = sMIStringResourceA;
                } else {
                    mVar.s(2011059774);
                    mVar.q();
                }
                mVar.q();
            } else if (CollectionsKt.listOf(new RoutingFailureType[]{RoutingFailureType.None, RoutingFailureType.Unknown}).contains(routingResultPayload.getFailureType())) {
                mVar.s(-2081367679);
                boolean zIsEwtAvailable = routingResultPayload.isEwtAvailable();
                EstimatedWaitTime estimatedWaitTime = routingResultPayload.getEstimatedWaitTime();
                String strA = a(zIsEwtAvailable, estimatedWaitTime != null ? estimatedWaitTime.getEstimatedWaitTimeInSeconds() : null, mVar, 0);
                int i2 = a.c[routingResultPayload.getRoutingType().ordinal()];
                if (i2 == 1) {
                    mVar.s(-2081158150);
                    if (strA == null) {
                        mVar.s(-2081158151);
                    } else {
                        mVar.s(-2081158150);
                        sMIStringResource = new SMIStringResource(h.a(nk0.h.smi_routing_initial_agent, mVar, 0), strA);
                    }
                    mVar.q();
                    mVar.q();
                } else if (i2 != 2) {
                    mVar.s(-2080750997);
                    mVar.q();
                } else {
                    mVar.s(2011080823);
                    sMIStringResource = new SMIStringResource(h.b(nk0.h.smi_transfer_requested_event_text, new Object[]{c.a.l(conversationEntry.getTimestamp())}, mVar, 0), strA);
                    mVar.q();
                }
                mVar.q();
            } else {
                mVar.s(-2080682549);
                mVar.q();
            }
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return sMIStringResource;
    }

    @NotNull
    public static final Participant k(@NotNull ConversationEntry conversationEntry) {
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        return new CoreParticipant(conversationEntry.getSender().getSubject(), conversationEntry.getSender().isLocal(), conversationEntry.getSender().getApp(), conversationEntry.getSender().getRoleType(), conversationEntry.getSender().getContext(), conversationEntry.getSenderDisplayName(), conversationEntry.getSender().getClientMenu());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getText")
    @Nullable
    public static final SMIStringResource l(@NotNull ConversationEntry conversationEntry, @Nullable m mVar, int i) throws NoWhenBranchMatchedException {
        SMIStringResource sMIStringResourceA;
        Intrinsics.checkNotNullParameter(conversationEntry, "<this>");
        if (w.P()) {
            w.Y(-473155036, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-text> (ConversationEntryExt.kt:74)");
        }
        EntryPayload payload = conversationEntry.getPayload();
        if (payload instanceof EntryPayload.MessagePayload) {
            mVar.s(564546703);
            sMIStringResourceA = g(conversationEntry, mVar, i & 14);
            mVar.q();
        } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
            mVar.s(564548922);
            sMIStringResourceA = h(conversationEntry, mVar, i & 14);
            mVar.q();
        } else if (payload instanceof EntryPayload.RoutingResultPayload) {
            mVar.s(564551317);
            sMIStringResourceA = j(conversationEntry, mVar, i & 14);
            mVar.q();
        } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
            mVar.s(564555316);
            sMIStringResourceA = SMIStringResource.INSTANCE.a(h.a(nk0.h.smi_unknown_entry_message, mVar, 0));
            mVar.q();
        } else {
            if (!(payload instanceof EntryPayload.AcknowledgeDeliveryPayload) && !(payload instanceof EntryPayload.AcknowledgeReadPayload) && !(payload instanceof EntryPayload.RoutingWorkResultPayload) && !(payload instanceof EntryPayload.TypingIndicatorPayload) && !(payload instanceof EntryPayload.TypingStartedIndicatorPayload) && !(payload instanceof EntryPayload.TypingStoppedIndicatorPayload) && !(payload instanceof EntryPayload.ProgressIndicatorPayload) && !(payload instanceof EntryPayload.StreamingTokenPayload) && !(payload instanceof EntryPayload.MessageUpdatedPayload) && !(payload instanceof EntryPayload.CloseConversationPayload) && !(payload instanceof EntryPayload.QueuePositionPayload) && !(payload instanceof EntryPayload.SessionStatusChangedPayload) && !(payload instanceof EntryPayload.ConversationUpdatedPayload) && !(payload instanceof EntryPayload.ModalityConnectionPayload) && !(payload instanceof EntryPayload.SessionContextPayload)) {
                mVar.s(564545852);
                mVar.q();
                throw new NoWhenBranchMatchedException();
            }
            mVar.s(322168601);
            mVar.q();
            sMIStringResourceA = null;
        }
        if (w.P()) {
            w.X();
        }
        return sMIStringResourceA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getText")
    @Nullable
    public static final SMIStringResource m(@NotNull nk0.a.a aVar, @Nullable m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (w.P()) {
            w.Y(361849291, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.<get-text> (ConversationEntryExt.kt:70)");
        }
        SMIStringResource sMIStringResourceL = null;
        if (aVar == null) {
            aVar = null;
        }
        if (aVar == null) {
            mVar.s(-515635054);
        } else {
            mVar.s(-155180721);
            sMIStringResourceL = l(aVar, mVar, 0);
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return sMIStringResourceL;
    }
}
