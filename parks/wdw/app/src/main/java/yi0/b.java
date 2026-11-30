package yi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.ExperienceTypeFormResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001\u001fB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJM\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#¨\u0006%"}, d2 = {"Lyi0/b;", "", "", "channelId", "<init>", "(Ljava/lang/String;)V", "requestId", "Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "message", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "e", "(Ljava/lang/String;Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "text", "inReplyToMessageId", "", "routingAttributes", "language", "g", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionItem", "d", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "f", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Ljava/io/File;", "file", "a", "(Ljava/util/UUID;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "c", "(Ljava/util/UUID;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Ljava/lang/String;", "b", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryFactory.kt\ncom/salesforce/android/smi/core/internal/util/ConversationEntryFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1563#2:194\n1634#2,3:195\n808#2,11:198\n1563#2:209\n1634#2,3:210\n*S KotlinDebug\n*F\n+ 1 ConversationEntryFactory.kt\ncom/salesforce/android/smi/core/internal/util/ConversationEntryFactory\n*L\n57#1:194\n57#1:195,3\n92#1:198,11\n92#1:209\n92#1:210,3\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String channelId;

    /* JADX INFO: renamed from: yi0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lyi0/b$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "SENDER_DISPLAY_NAME", "Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ CoreConversationEntry b(b bVar, UUID uuid, String str, File file, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return bVar.a(uuid, str, file, str2);
    }

    private final CoreConversationEntry e(String requestId, UUID conversationId, Message message) {
        return new CoreConversationEntry("Guest", conversationId, new CoreParticipant(CoreParticipant.INSTANCE.getLocalSubject(), false, null, ParticipantRoleType.EndUser, null, null, null, 118, null), new EntryPayload.MessagePayload(requestId, message, null, null, null, 28, null), ConversationEntryType.Message, requestId, null, 0L, null, null, null, 1472, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoreConversationEntry h(b bVar, UUID uuid, String str, String str2, Map map, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        return bVar.g(uuid, str, str2, map, str3);
    }

    @NotNull
    public final CoreConversationEntry a(@NotNull UUID conversationId, @Nullable String text, @NotNull File file, @Nullable String inReplyToMessageId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(file, "file");
        Message.StaticContentMessage staticContentMessage = new Message.StaticContentMessage(INSTANCE.b(), inReplyToMessageId, new StaticContentFormat.AttachmentsFormat(text, CollectionsKt.listOf(FileAsset.INSTANCE.create(file))), null, this.channelId, null, null, null, 224, null);
        return e(staticContentMessage.getId(), conversationId, staticContentMessage);
    }

    @NotNull
    public final CoreConversationEntry c(@NotNull UUID conversationId, @NotNull String inReplyToMessageId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(inReplyToMessageId, "inReplyToMessageId");
        Message.StaticContentMessage staticContentMessage = new Message.StaticContentMessage(INSTANCE.b(), inReplyToMessageId, new StaticContentFormat.CancelActionFormat(0, 0L, 3, null), null, this.channelId, null, null, null, 224, null);
        return e(staticContentMessage.getId(), conversationId, staticContentMessage);
    }

    @NotNull
    public final CoreConversationEntry d(@NotNull UUID conversationId, @NotNull OptionItem optionItem, @Nullable String inReplyToMessageId) {
        ChoicesResponseFormat choicesResponseSelectionsFormat;
        String title;
        TitleItem optionValue;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(optionItem, "optionItem");
        String strB = INSTANCE.b();
        if (optionItem instanceof OptionItem.TypedOptionItem.ExperienceTypeOptionItem) {
            List listListOf = CollectionsKt.listOf(optionItem);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(((OptionItem.TypedOptionItem.ExperienceTypeOptionItem) it.next()).getValues());
            }
            choicesResponseSelectionsFormat = new ChoicesResponseFormat.ExperienceTypeFormat(new ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection(arrayList));
        } else {
            String optionId = optionItem.getOptionId();
            String parentMessageId = optionItem.getParentMessageId();
            OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = optionItem instanceof OptionItem.TypedOptionItem.TitleOptionItem ? (OptionItem.TypedOptionItem.TitleOptionItem) optionItem : null;
            if (titleOptionItem == null || (optionValue = titleOptionItem.getOptionValue()) == null || (title = optionValue.getTitle()) == null) {
                title = "";
            }
            choicesResponseSelectionsFormat = new ChoicesResponseFormat.ChoicesResponseSelectionsFormat(CollectionsKt.listOf(new OptionItem.SelectionsOptionItem(optionId, parentMessageId, title)));
        }
        Message.ChoicesResponseMessage choicesResponseMessage = new Message.ChoicesResponseMessage(strB, inReplyToMessageId, choicesResponseSelectionsFormat, null, this.channelId, null, null, null, 224, null);
        return e(choicesResponseMessage.getId(), conversationId, choicesResponseMessage);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final CoreConversationEntry f(@NotNull UUID conversationId, @NotNull Message.FormMessage form) throws NoWhenBranchMatchedException {
        FormResponseFormat experienceTypeResponseFormat;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(form, "form");
        String strB = INSTANCE.b();
        FormFormat content = form.getContent();
        if (content instanceof FormFormat.InputsFormat) {
            FormFormat.InputsFormat inputsFormat = (FormFormat.InputsFormat) content;
            List<InputSection> sections = inputsFormat.getSections();
            ArrayList arrayList = new ArrayList();
            for (Object obj : sections) {
                if (obj instanceof InputSection.SingleInputSection) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InputSection.SingleInputSection) it.next()).getInput().asInputValue());
            }
            experienceTypeResponseFormat = new FormResponseFormat.InputsFormResponseFormat(inputsFormat.getFormTitle(), CollectionsKt.filterNotNull(arrayList2));
        } else {
            if (!(content instanceof FormFormat.ExperienceTypeFormat)) {
                throw new NoWhenBranchMatchedException();
            }
            List<Map<String, Object>> value = ((FormFormat.ExperienceTypeFormat) content).getValue();
            if (value == null) {
                value = CollectionsKt.emptyList();
            }
            experienceTypeResponseFormat = new FormResponseFormat.ExperienceTypeResponseFormat(new ExperienceTypeFormResponse.ExperienceTypeFormResponseValues(value));
        }
        Message.FormResponseMessage formResponseMessage = new Message.FormResponseMessage(strB, form.getId(), experienceTypeResponseFormat, null, this.channelId, null, null, null, 224, null);
        return e(formResponseMessage.getId(), conversationId, formResponseMessage);
    }

    @NotNull
    public final CoreConversationEntry g(@NotNull UUID conversationId, @NotNull String text, @Nullable String inReplyToMessageId, @Nullable Map<String, ? extends Object> routingAttributes, @Nullable String language) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        Message.StaticContentMessage staticContentMessage = new Message.StaticContentMessage(INSTANCE.b(), inReplyToMessageId, new StaticContentFormat.TextFormat(text, null, 2, null), null, this.channelId, routingAttributes, language, null, 128, null);
        return e(staticContentMessage.getId(), conversationId, staticContentMessage);
    }

    public b(@Nullable String str) {
        this.channelId = str;
    }

    public /* synthetic */ b(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
