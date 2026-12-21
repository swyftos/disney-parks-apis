package co.ujet.android.data.chat;

import android.content.Context;
import co.ujet.android.R;
import co.ujet.android.UjetCustomData;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.app.chat.TransferState;
import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.commons.domain.Deflection;
import co.ujet.android.commons.domain.DeflectionOptions;
import co.ujet.android.commons.domain.Document;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.domain.ExternalDeflectionLinkSettings;
import co.ujet.android.commons.domain.Image;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.Video;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.ChatButtonMessage;
import co.ujet.android.commons.domain.chat.message.ChatDismissedChatMessage;
import co.ujet.android.commons.domain.chat.message.ChatEndedMessage;
import co.ujet.android.commons.domain.chat.message.ChatMessageContent;
import co.ujet.android.commons.domain.chat.message.ContentCardChatMessage;
import co.ujet.android.commons.domain.chat.message.DeflectToEDLButton;
import co.ujet.android.commons.domain.chat.message.DeflectToEmailButton;
import co.ujet.android.commons.domain.chat.message.DeflectToVirtualAgentButton;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.EndUserPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventChatMessage;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventData;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventDetails;
import co.ujet.android.commons.domain.chat.message.GreetingChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.HumanAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.NotificationMessage;
import co.ujet.android.commons.domain.chat.message.QuickReplyButton;
import co.ujet.android.commons.domain.chat.message.TransferFailedMessage;
import co.ujet.android.commons.domain.chat.message.TransferStartedMessage;
import co.ujet.android.commons.domain.chat.message.VideoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentDocumentChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentPhotoChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyButtonsChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyListChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentVideoChatMessage;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.MediaContentResponse;
import co.ujet.android.data.model.UserData;
import co.ujet.android.data.repository.ChatLocalIdGenerator;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.chat.ChatManager;
import co.ujet.android.service.chat.ChatMessageManager;
import co.ujet.android.service.common.AgentManager;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/data/chat/ChatMessageParser;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatMessageParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatMessageParser.kt\nco/ujet/android/data/chat/ChatMessageParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1103:1\n1611#2,9:1104\n1863#2:1113\n1864#2:1115\n1620#2:1116\n1611#2,9:1117\n1863#2:1126\n1864#2:1128\n1620#2:1129\n1863#2,2:1131\n1#3:1114\n1#3:1127\n1#3:1130\n*S KotlinDebug\n*F\n+ 1 ChatMessageParser.kt\nco/ujet/android/data/chat/ChatMessageParser\n*L\n229#1:1104,9\n229#1:1113\n229#1:1115\n229#1:1116\n259#1:1117,9\n259#1:1126\n259#1:1128\n259#1:1129\n644#1:1131,2\n229#1:1114\n259#1:1127\n*E\n"})
public final class ChatMessageParser {
    public static final String[] r = {"@{END_USER}", "{{END_USER}}"};
    public final Context a;
    public final Serializer b;
    public final ChatMessageManager c;
    public final UploadRepository d;
    public final UjetContext e;
    public final AgentManager f;
    public final ChatManager g;
    public final ChatLocalIdGenerator h;
    public TransferState i;
    public EndUser j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public long q;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lco/ujet/android/data/chat/ChatMessageParser$Companion;", "", "", "CONTENT_TYPE_MARKDOWN", "Ljava/lang/String;", "CONTENT_TYPE_MARKDOWN_TEMPLATE", "DOCUMENT_EXTENSION_CSV", "DOCUMENT_EXTENSION_DOC", "DOCUMENT_EXTENSION_DOCX", "DOCUMENT_EXTENSION_M4A", "DOCUMENT_EXTENSION_MP3", "DOCUMENT_EXTENSION_PDF", "DOCUMENT_EXTENSION_PPT", "DOCUMENT_EXTENSION_PPTX", "DOCUMENT_EXTENSION_TXT", "DOCUMENT_EXTENSION_WAV", "DOCUMENT_EXTENSION_WEBA", "DOCUMENT_EXTENSION_XLS", "DOCUMENT_EXTENSION_XLSX", "EXTERNAL_CHAT_TRANSFER_KEY", "GREETING_OVERRIDE_KEY", "", "endUserNameTemplates", "[Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public ChatMessageParser(Context context, Uson uson, ChatMessageManager chatMessageManager, UploadRepository uploadRepository, UjetContext ujetContext, AgentManager agentManager, ChatManager chatManager, ChatLocalIdGenerator chatLocalIdGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uson, "serializer");
        Intrinsics.checkNotNullParameter(chatMessageManager, "chatMessageManager");
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(agentManager, "agentManager");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(chatLocalIdGenerator, "chatLocalIdGenerator");
        this.a = context;
        this.b = uson;
        this.c = chatMessageManager;
        this.d = uploadRepository;
        this.e = ujetContext;
        this.f = agentManager;
        this.g = chatManager;
        this.h = chatLocalIdGenerator;
        this.i = TransferState.NONE;
        this.p = -1;
        this.q = -1L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (r1.equals("xlsx") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r1.equals("pptx") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if (r1.equals("docx") != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        if (r1.equals("xls") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.Excel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
    
        if (r1.equals("ppt") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007d, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.PPT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        if (r1.equals("doc") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.Doc;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MediaFile.Type a(ChatMessageParser chatMessageParser, String str, String str2) {
        chatMessageParser.getClass();
        String strSubstringAfterLast = StringsKt.substringAfterLast(str2, '.', "");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 93166550) {
                if (iHashCode != 106642994) {
                    if (iHashCode != 112202875) {
                        if (iHashCode == 861720859 && str.equals("document")) {
                            switch (strSubstringAfterLast.hashCode()) {
                                case 98822:
                                    if (strSubstringAfterLast.equals("csv")) {
                                        return MediaFile.Type.CSV;
                                    }
                                    break;
                                case 99640:
                                    break;
                                case 110834:
                                    if (strSubstringAfterLast.equals("pdf")) {
                                        return MediaFile.Type.PDF;
                                    }
                                    break;
                                case 111220:
                                    break;
                                case 115312:
                                    if (strSubstringAfterLast.equals(PushTemplateConstants.CarouselItemKeys.TEXT)) {
                                        return MediaFile.Type.TXT;
                                    }
                                    break;
                                case 118783:
                                    break;
                                case 3088960:
                                    break;
                                case 3447940:
                                    break;
                                case 3682393:
                                    break;
                            }
                        }
                    } else if (str.equals("video")) {
                        return MediaFile.Type.Video;
                    }
                } else if (str.equals("photo")) {
                    return MediaFile.Type.Photo;
                }
            } else if (str.equals("audio")) {
                int iHashCode2 = strSubstringAfterLast.hashCode();
                if (iHashCode2 == 106458 ? strSubstringAfterLast.equals("m4a") : iHashCode2 == 108272 ? strSubstringAfterLast.equals("mp3") : iHashCode2 == 117484 ? strSubstringAfterLast.equals("wav") : !(iHashCode2 != 3645325 || !strSubstringAfterLast.equals("weba"))) {
                    return MediaFile.Type.Audio;
                }
            }
            return MediaFile.Type.Generic;
        }
        try {
            return str != null ? MediaFile.Type.valueOf(str) : MediaFile.Type.Generic;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static final boolean a(ChatMessageParser chatMessageParser, String str) {
        chatMessageParser.getClass();
        if (Intrinsics.areEqual(str, "photo")) {
            return chatMessageParser.m == chatMessageParser.l;
        }
        return Intrinsics.areEqual(str, "video") && chatMessageParser.o == chatMessageParser.n;
    }

    public static boolean a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "senderIdentity");
        return (Intrinsics.areEqual(str2, str) || StringsKt.startsWith$default(str, "virtual_agent", false, 2, (Object) null)) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0228  */
    /* JADX WARN: Code duplicated, block: B:113:0x023d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x024d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0253  */
    /* JADX WARN: Code duplicated, block: B:123:0x025a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0262  */
    /* JADX WARN: Code duplicated, block: B:127:0x0268  */
    /* JADX WARN: Code duplicated, block: B:130:0x0273  */
    /* JADX WARN: Code duplicated, block: B:131:0x0275  */
    /* JADX WARN: Code duplicated, block: B:134:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x027e  */
    /* JADX WARN: Code duplicated, block: B:139:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02db  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e6  */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x031b, code lost:
    
        if (r2.equals("audio") == false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0419, code lost:
    
        if (r2.equals(com.adobe.marketing.mobile.messaging.MessagingConstants.ContentCard.UIKeys.TEXT) == false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x054f, code lost:
    
        if (r2.equals("markdown_template") == false) goto L338;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(final String str, final ChatMessageContent chatMessageContent, final String str2, final Date date, final long j, String str3, final UserData userData) {
        List<ChatButtonMessage> buttons;
        VirtualAgent virtualAgent;
        FormCompleteEventDetails details;
        FormCompleteEventDetails details2;
        WebForm form;
        Image image;
        Integer id;
        int iIntValue;
        String name;
        String str4;
        String avatarUrl;
        String str5;
        VirtualAgent virtualAgent2;
        MediaFile mediaFileA;
        Object virtualAgent3;
        Agent agent;
        ChatMessage humanAgentChatMessage;
        VirtualAgent virtualAgent4;
        List<ChatButtonMessage> buttons2;
        VirtualAgent virtualAgent5;
        List<ContentCard> cards;
        VirtualAgent virtualAgent6;
        MediaFile.Type fileType;
        String strA;
        String string;
        Context context;
        int i;
        Map<String, Map<String, Object>> data;
        Map<String, Object> map;
        Object obj;
        String string2;
        String type = chatMessageContent.getType();
        if (type != null) {
            String str6 = "";
            switch (type.hashCode()) {
                case -1930843576:
                    if (type.equals("sticky_button") && (buttons = chatMessageContent.getButtons()) != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = buttons.iterator();
                        while (it.hasNext()) {
                            QuickReplyButton quickReplyButtonFromChatButtonMessage = QuickReplyButton.INSTANCE.fromChatButtonMessage((ChatButtonMessage) it.next());
                            if (quickReplyButtonFromChatButtonMessage != null) {
                                arrayList.add(quickReplyButtonFromChatButtonMessage);
                            }
                        }
                        if (userData == null) {
                            Chat chat = this.g.j;
                            virtualAgent = chat != null ? chat.getVirtualAgent() : null;
                        } else {
                            Integer id2 = userData.getId();
                            int iIntValue2 = id2 != null ? id2.intValue() : Integer.parseInt(str);
                            String name2 = userData.getName();
                            String str7 = name2 == null ? "" : name2;
                            String avatarUrl2 = userData.getAvatarUrl();
                            virtualAgent = new VirtualAgent(iIntValue2, str7, avatarUrl2 == null ? "" : avatarUrl2, null, 8, null);
                        }
                        return CollectionsKt.listOf(new VirtualAgentQuickReplyButtonsChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), arrayList, virtualAgent, j));
                    }
                    break;
                case -1862110636:
                    if (type.equals("form_complete")) {
                        FormCompleteEventChatMessage.Companion companion = FormCompleteEventChatMessage.INSTANCE;
                        String signature = chatMessageContent.getSignature();
                        FormCompleteEventData data2 = chatMessageContent.getData();
                        String status = data2 != null ? data2.getStatus() : null;
                        FormCompleteEventData data3 = chatMessageContent.getData();
                        Integer smartActionId = data3 != null ? data3.getSmartActionId() : null;
                        FormCompleteEventData data4 = chatMessageContent.getData();
                        String errorCode = (data4 == null || (details2 = data4.getDetails()) == null) ? null : details2.getErrorCode();
                        FormCompleteEventData data5 = chatMessageContent.getData();
                        String message = (data5 == null || (details = data5.getDetails()) == null) ? null : details.getMessage();
                        FormCompleteEventData data6 = chatMessageContent.getData();
                        return CollectionsKt.listOf(companion.createPending(signature, status, smartActionId, errorCode, message, data6 != null ? data6.getTimestamp() : null, chatMessageContent.getLocalId(), date));
                    }
                    break;
                case -1582031414:
                    break;
                case 3148996:
                    if (type.equals("form") && (form = chatMessageContent.getForm()) != null) {
                        WebFormChatMessage.Companion companion2 = WebFormChatMessage.INSTANCE;
                        int localId = chatMessageContent.getLocalId();
                        form.setSignature(chatMessageContent.getSignature());
                        Unit unit = Unit.INSTANCE;
                        return CollectionsKt.listOf(companion2.createSent(localId, str, date, form, chatMessageContent.getMemberIdentity(), j));
                    }
                    break;
                case 3387382:
                    if (type.equals("noti")) {
                        return a(str, date, str2, chatMessageContent, j, userData);
                    }
                    break;
                case 3556653:
                    break;
                case 93166550:
                    break;
                case 100313435:
                    if (type.equals(MessagingConstants.ContentCard.UIKeys.IMAGE)) {
                        if (Intrinsics.areEqual(str3, str2)) {
                            mediaFileA = this.d.a(chatMessageContent.getMediaId());
                            if (mediaFileA != null) {
                                return CollectionsKt.listOf(EndUserPhotoChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFileA, j));
                            }
                        } else {
                            if (StringsKt.startsWith$default(str2, "virtual_agent", false, 2, (Object) null)) {
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                final String type2 = chatMessageContent.getType();
                                a(chatMessageContent.getMediaId(), type2, new Function2<File, String, Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanPhotoMessage$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
                                    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
                                    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
                                    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
                                    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
                                    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
                                    /* JADX WARN: Code duplicated, block: B:42:0x0156  */
                                    /* JADX WARN: Code duplicated, block: B:45:0x015c  */
                                    /* JADX WARN: Code duplicated, block: B:46:0x0161  */
                                    /* JADX WARN: Code duplicated, block: B:49:0x017c  */
                                    public final Object invoke(Object obj2, Object obj3) {
                                        UserData userData2;
                                        Integer id3;
                                        int iIntValue3;
                                        Agent agent2;
                                        HumanAgentChatMessage humanAgentChatMessage2;
                                        HumanAgentPhotoChatMessage humanAgentPhotoChatMessageCreateSent;
                                        boolean z;
                                        List listListOf;
                                        List list;
                                        ChatManager.ChatStatusListener chatStatusListener;
                                        HumanAgentPhotoChatMessage humanAgentPhotoChatMessage;
                                        boolean z2;
                                        File file = (File) obj2;
                                        String str8 = (String) obj3;
                                        Intrinsics.checkNotNullParameter(file, "cacheFile");
                                        Intrinsics.checkNotNullParameter(str8, "fileName");
                                        MediaFile mediaFileCreateRemote$default = MediaFile.Companion.createRemote$default(MediaFile.INSTANCE, chatMessageContent.getLocalId(), ChatMessageParser.a(this.a, type2, str8), MediaFile.Status.Uploaded, str8, null, 16, null);
                                        mediaFileCreateRemote$default.setCacheFilePath(file.getAbsolutePath());
                                        ChatMessageParser chatMessageParser = this.a;
                                        if (chatMessageParser.m + chatMessageParser.o > 1) {
                                            ChatMessageManager chatMessageManager = chatMessageParser.c;
                                            Integer groupMessageId = chatMessageContent.getGroupMessageId();
                                            int size = chatMessageManager.a.size() - 1;
                                            if (size < 0) {
                                                humanAgentPhotoChatMessage = null;
                                                break;
                                            }
                                            while (true) {
                                                int i2 = size - 1;
                                                Object obj4 = chatMessageManager.a.get(size);
                                                Intrinsics.checkNotNullExpressionValue(obj4, "chatMessages[index]");
                                                ChatMessage chatMessage = (ChatMessage) obj4;
                                                if (chatMessage instanceof HumanAgentPhotoChatMessage) {
                                                    if (Intrinsics.areEqual(chatMessage.getGroupMessageId(), groupMessageId)) {
                                                        humanAgentPhotoChatMessage = (HumanAgentPhotoChatMessage) chatMessage;
                                                        break;
                                                    }
                                                } else if (i2 >= 0) {
                                                    size = i2;
                                                }
                                                humanAgentPhotoChatMessage = null;
                                                break;
                                            }
                                            ArrayList<MediaFile> mediaFiles = humanAgentPhotoChatMessage != null ? humanAgentPhotoChatMessage.getMediaFiles() : null;
                                            if (mediaFiles == null) {
                                                mediaFiles = new ArrayList<>();
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            mediaFiles.add(mediaFileCreateRemote$default);
                                            if (humanAgentPhotoChatMessage != null) {
                                                humanAgentPhotoChatMessage.setMediaFiles(mediaFiles);
                                            }
                                            if (humanAgentPhotoChatMessage != null) {
                                                humanAgentPhotoChatMessage.setVisible(ChatMessageParser.a(this.a, type2));
                                            }
                                            if (z2) {
                                                userData2 = userData;
                                                if (userData2 == null) {
                                                    AgentManager agentManager = this.a.f;
                                                    String str9 = str2;
                                                    agentManager.getClass();
                                                    Intrinsics.checkNotNullParameter(str9, "identity");
                                                    agent2 = (Agent) agentManager.a.get(str9);
                                                } else {
                                                    id3 = userData2.getId();
                                                    if (id3 != null) {
                                                        iIntValue3 = id3.intValue();
                                                    } else {
                                                        iIntValue3 = Integer.parseInt(str);
                                                    }
                                                    agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                                }
                                                ArrayList<MediaFile> arrayList2 = new ArrayList<>();
                                                arrayList2.add(mediaFileCreateRemote$default);
                                                humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                                humanAgentPhotoChatMessageCreateSent = HumanAgentPhotoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList2, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type2));
                                                humanAgentPhotoChatMessageCreateSent.assignSubIndex(1);
                                                Ref.ObjectRef objectRef2 = objectRef;
                                                ChatMessageParser chatMessageParser2 = this.a;
                                                if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                chatMessageParser2.getClass();
                                                if (z) {
                                                    listListOf = CollectionsKt.listOf(humanAgentPhotoChatMessageCreateSent);
                                                } else {
                                                    listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentPhotoChatMessageCreateSent});
                                                }
                                                objectRef2.element = listListOf;
                                                ChatManager chatManager = this.a.g;
                                                list = (List) objectRef.element;
                                                chatStatusListener = chatManager.f;
                                                if (chatStatusListener != null) {
                                                    chatStatusListener.a(list);
                                                }
                                            } else {
                                                ChatMessageChangeListener chatMessageChangeListener = this.a.c.e;
                                                if (chatMessageChangeListener != null) {
                                                    chatMessageChangeListener.b();
                                                }
                                            }
                                        } else {
                                            userData2 = userData;
                                            if (userData2 == null) {
                                                AgentManager agentManager2 = this.a.f;
                                                String str10 = str2;
                                                agentManager2.getClass();
                                                Intrinsics.checkNotNullParameter(str10, "identity");
                                                agent2 = (Agent) agentManager2.a.get(str10);
                                            } else {
                                                id3 = userData2.getId();
                                                if (id3 != null) {
                                                    iIntValue3 = id3.intValue();
                                                } else {
                                                    iIntValue3 = Integer.parseInt(str);
                                                }
                                                agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                            }
                                            ArrayList<MediaFile> arrayList3 = new ArrayList<>();
                                            arrayList3.add(mediaFileCreateRemote$default);
                                            humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                            humanAgentPhotoChatMessageCreateSent = HumanAgentPhotoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList3, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type2));
                                            humanAgentPhotoChatMessageCreateSent.assignSubIndex(1);
                                            Ref.ObjectRef objectRef3 = objectRef;
                                            ChatMessageParser chatMessageParser3 = this.a;
                                            if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            chatMessageParser3.getClass();
                                            if (z) {
                                                listListOf = CollectionsKt.listOf(humanAgentPhotoChatMessageCreateSent);
                                            } else {
                                                listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentPhotoChatMessageCreateSent});
                                            }
                                            objectRef3.element = listListOf;
                                            ChatManager chatManager2 = this.a.g;
                                            list = (List) objectRef.element;
                                            chatStatusListener = chatManager2.f;
                                            if (chatStatusListener != null) {
                                                chatStatusListener.a(list);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, new Function0<Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanPhotoMessage$2
                                    {
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        Logger.f("Failed to get media file content for media id: %d", chatMessageContent.getMediaId());
                                        return Unit.INSTANCE;
                                    }
                                });
                                return (List) objectRef.element;
                            }
                            image = chatMessageContent.getImage();
                            if (image != null) {
                                if (userData == null) {
                                    Chat chat2 = this.g.j;
                                    virtualAgent2 = chat2 != null ? chat2.getVirtualAgent() : null;
                                } else {
                                    id = userData.getId();
                                    if (id != null) {
                                        iIntValue = id.intValue();
                                    } else {
                                        iIntValue = Integer.parseInt(str);
                                    }
                                    int i2 = iIntValue;
                                    name = userData.getName();
                                    if (name == null) {
                                        str4 = "";
                                    } else {
                                        str4 = name;
                                    }
                                    avatarUrl = userData.getAvatarUrl();
                                    if (avatarUrl == null) {
                                        str5 = str6;
                                    } else {
                                        str5 = avatarUrl;
                                    }
                                    virtualAgent2 = new VirtualAgent(i2, str4, str5, null, 8, null);
                                }
                                MediaFile mediaFileCreateRemote = MediaFile.INSTANCE.createRemote(0, MediaFile.Type.Photo, MediaFile.Status.Uploaded, image.getFileName(), image.getUrl());
                                VirtualAgentChatMessage virtualAgentChatMessage = new VirtualAgentChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), virtualAgent2, j, false, 64, null);
                                VirtualAgentPhotoChatMessage virtualAgentPhotoChatMessageCreateSent = VirtualAgentPhotoChatMessage.INSTANCE.createSent(this.h.a.incrementAndGet(), str, date, mediaFileCreateRemote, virtualAgent2, j);
                                return virtualAgentChatMessage.getMessage().length() == 0 ? CollectionsKt.listOf(virtualAgentPhotoChatMessageCreateSent) : CollectionsKt.listOf(new ChatMessage[]{virtualAgentChatMessage, virtualAgentPhotoChatMessageCreateSent});
                            }
                        }
                    }
                    break;
                case 106642994:
                    if (type.equals("photo")) {
                        if (Intrinsics.areEqual(str3, str2)) {
                            mediaFileA = this.d.a(chatMessageContent.getMediaId());
                            if (mediaFileA != null) {
                                return CollectionsKt.listOf(EndUserPhotoChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFileA, j));
                            }
                        } else {
                            if (StringsKt.startsWith$default(str2, "virtual_agent", false, 2, (Object) null)) {
                                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                final String type3 = chatMessageContent.getType();
                                a(chatMessageContent.getMediaId(), type3, new Function2<File, String, Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanPhotoMessage$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
                                    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
                                    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
                                    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
                                    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
                                    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
                                    /* JADX WARN: Code duplicated, block: B:42:0x0156  */
                                    /* JADX WARN: Code duplicated, block: B:45:0x015c  */
                                    /* JADX WARN: Code duplicated, block: B:46:0x0161  */
                                    /* JADX WARN: Code duplicated, block: B:49:0x017c  */
                                    public final Object invoke(Object obj2, Object obj3) {
                                        UserData userData2;
                                        Integer id3;
                                        int iIntValue3;
                                        Agent agent2;
                                        HumanAgentChatMessage humanAgentChatMessage2;
                                        HumanAgentPhotoChatMessage humanAgentPhotoChatMessageCreateSent;
                                        boolean z;
                                        List listListOf;
                                        List list;
                                        ChatManager.ChatStatusListener chatStatusListener;
                                        HumanAgentPhotoChatMessage humanAgentPhotoChatMessage;
                                        boolean z2;
                                        File file = (File) obj2;
                                        String str8 = (String) obj3;
                                        Intrinsics.checkNotNullParameter(file, "cacheFile");
                                        Intrinsics.checkNotNullParameter(str8, "fileName");
                                        MediaFile mediaFileCreateRemote$default = MediaFile.Companion.createRemote$default(MediaFile.INSTANCE, chatMessageContent.getLocalId(), ChatMessageParser.a(this.a, type3, str8), MediaFile.Status.Uploaded, str8, null, 16, null);
                                        mediaFileCreateRemote$default.setCacheFilePath(file.getAbsolutePath());
                                        ChatMessageParser chatMessageParser = this.a;
                                        if (chatMessageParser.m + chatMessageParser.o > 1) {
                                            ChatMessageManager chatMessageManager = chatMessageParser.c;
                                            Integer groupMessageId = chatMessageContent.getGroupMessageId();
                                            int size = chatMessageManager.a.size() - 1;
                                            if (size < 0) {
                                                humanAgentPhotoChatMessage = null;
                                                break;
                                            }
                                            while (true) {
                                                int i3 = size - 1;
                                                Object obj4 = chatMessageManager.a.get(size);
                                                Intrinsics.checkNotNullExpressionValue(obj4, "chatMessages[index]");
                                                ChatMessage chatMessage = (ChatMessage) obj4;
                                                if (chatMessage instanceof HumanAgentPhotoChatMessage) {
                                                    if (Intrinsics.areEqual(chatMessage.getGroupMessageId(), groupMessageId)) {
                                                        humanAgentPhotoChatMessage = (HumanAgentPhotoChatMessage) chatMessage;
                                                        break;
                                                    }
                                                } else if (i3 >= 0) {
                                                    size = i3;
                                                }
                                                humanAgentPhotoChatMessage = null;
                                                break;
                                            }
                                            ArrayList<MediaFile> mediaFiles = humanAgentPhotoChatMessage != null ? humanAgentPhotoChatMessage.getMediaFiles() : null;
                                            if (mediaFiles == null) {
                                                mediaFiles = new ArrayList<>();
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            mediaFiles.add(mediaFileCreateRemote$default);
                                            if (humanAgentPhotoChatMessage != null) {
                                                humanAgentPhotoChatMessage.setMediaFiles(mediaFiles);
                                            }
                                            if (humanAgentPhotoChatMessage != null) {
                                                humanAgentPhotoChatMessage.setVisible(ChatMessageParser.a(this.a, type3));
                                            }
                                            if (z2) {
                                                userData2 = userData;
                                                if (userData2 == null) {
                                                    AgentManager agentManager2 = this.a.f;
                                                    String str10 = str2;
                                                    agentManager2.getClass();
                                                    Intrinsics.checkNotNullParameter(str10, "identity");
                                                    agent2 = (Agent) agentManager2.a.get(str10);
                                                } else {
                                                    id3 = userData2.getId();
                                                    if (id3 != null) {
                                                        iIntValue3 = id3.intValue();
                                                    } else {
                                                        iIntValue3 = Integer.parseInt(str);
                                                    }
                                                    agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                                }
                                                ArrayList<MediaFile> arrayList3 = new ArrayList<>();
                                                arrayList3.add(mediaFileCreateRemote$default);
                                                humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                                humanAgentPhotoChatMessageCreateSent = HumanAgentPhotoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList3, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type3));
                                                humanAgentPhotoChatMessageCreateSent.assignSubIndex(1);
                                                Ref.ObjectRef objectRef3 = objectRef2;
                                                ChatMessageParser chatMessageParser3 = this.a;
                                                if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                chatMessageParser3.getClass();
                                                if (z) {
                                                    listListOf = CollectionsKt.listOf(humanAgentPhotoChatMessageCreateSent);
                                                } else {
                                                    listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentPhotoChatMessageCreateSent});
                                                }
                                                objectRef3.element = listListOf;
                                                ChatManager chatManager2 = this.a.g;
                                                list = (List) objectRef2.element;
                                                chatStatusListener = chatManager2.f;
                                                if (chatStatusListener != null) {
                                                    chatStatusListener.a(list);
                                                }
                                            } else {
                                                ChatMessageChangeListener chatMessageChangeListener = this.a.c.e;
                                                if (chatMessageChangeListener != null) {
                                                    chatMessageChangeListener.b();
                                                }
                                            }
                                        } else {
                                            userData2 = userData;
                                            if (userData2 == null) {
                                                AgentManager agentManager3 = this.a.f;
                                                String str11 = str2;
                                                agentManager3.getClass();
                                                Intrinsics.checkNotNullParameter(str11, "identity");
                                                agent2 = (Agent) agentManager3.a.get(str11);
                                            } else {
                                                id3 = userData2.getId();
                                                if (id3 != null) {
                                                    iIntValue3 = id3.intValue();
                                                } else {
                                                    iIntValue3 = Integer.parseInt(str);
                                                }
                                                agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                            }
                                            ArrayList<MediaFile> arrayList4 = new ArrayList<>();
                                            arrayList4.add(mediaFileCreateRemote$default);
                                            humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                            humanAgentPhotoChatMessageCreateSent = HumanAgentPhotoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList4, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type3));
                                            humanAgentPhotoChatMessageCreateSent.assignSubIndex(1);
                                            Ref.ObjectRef objectRef4 = objectRef2;
                                            ChatMessageParser chatMessageParser4 = this.a;
                                            if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            chatMessageParser4.getClass();
                                            if (z) {
                                                listListOf = CollectionsKt.listOf(humanAgentPhotoChatMessageCreateSent);
                                            } else {
                                                listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentPhotoChatMessageCreateSent});
                                            }
                                            objectRef4.element = listListOf;
                                            ChatManager chatManager3 = this.a.g;
                                            list = (List) objectRef2.element;
                                            chatStatusListener = chatManager3.f;
                                            if (chatStatusListener != null) {
                                                chatStatusListener.a(list);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, new Function0<Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanPhotoMessage$2
                                    {
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        Logger.f("Failed to get media file content for media id: %d", chatMessageContent.getMediaId());
                                        return Unit.INSTANCE;
                                    }
                                });
                                return (List) objectRef2.element;
                            }
                            image = chatMessageContent.getImage();
                            if (image != null) {
                                if (userData == null) {
                                    Chat chat3 = this.g.j;
                                    virtualAgent2 = chat3 != null ? chat3.getVirtualAgent() : null;
                                } else {
                                    id = userData.getId();
                                    if (id != null) {
                                        iIntValue = id.intValue();
                                    } else {
                                        iIntValue = Integer.parseInt(str);
                                    }
                                    int i3 = iIntValue;
                                    name = userData.getName();
                                    if (name == null) {
                                        str4 = "";
                                    } else {
                                        str4 = name;
                                    }
                                    avatarUrl = userData.getAvatarUrl();
                                    if (avatarUrl == null) {
                                        str5 = str6;
                                    } else {
                                        str5 = avatarUrl;
                                    }
                                    virtualAgent2 = new VirtualAgent(i3, str4, str5, null, 8, null);
                                }
                                MediaFile mediaFileCreateRemote2 = MediaFile.INSTANCE.createRemote(0, MediaFile.Type.Photo, MediaFile.Status.Uploaded, image.getFileName(), image.getUrl());
                                VirtualAgentChatMessage virtualAgentChatMessage2 = new VirtualAgentChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), virtualAgent2, j, false, 64, null);
                                VirtualAgentPhotoChatMessage virtualAgentPhotoChatMessageCreateSent2 = VirtualAgentPhotoChatMessage.INSTANCE.createSent(this.h.a.incrementAndGet(), str, date, mediaFileCreateRemote2, virtualAgent2, j);
                                if (virtualAgentChatMessage2.getMessage().length() == 0) {
                                }
                            }
                        }
                    }
                    break;
                case 112202875:
                    if (type.equals("video")) {
                        if (Intrinsics.areEqual(str3, str2)) {
                            MediaFile mediaFileA2 = this.d.a(chatMessageContent.getMediaId());
                            if (mediaFileA2 != null) {
                                return CollectionsKt.listOf(VideoChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFileA2, j));
                            }
                        } else {
                            if (!StringsKt.startsWith$default(str2, "virtual_agent", false, 2, (Object) null)) {
                                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                                final String type4 = chatMessageContent.getType();
                                a(chatMessageContent.getMediaId(), type4, new Function2<File, String, Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanVideoMessage$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
                                    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
                                    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
                                    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
                                    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
                                    /* JADX WARN: Code duplicated, block: B:41:0x015e  */
                                    /* JADX WARN: Code duplicated, block: B:42:0x0160  */
                                    /* JADX WARN: Code duplicated, block: B:45:0x0166  */
                                    /* JADX WARN: Code duplicated, block: B:46:0x016b  */
                                    /* JADX WARN: Code duplicated, block: B:49:0x0185  */
                                    public final Object invoke(Object obj2, Object obj3) {
                                        UserData userData2;
                                        Integer id3;
                                        int iIntValue3;
                                        Agent agent2;
                                        HumanAgentChatMessage humanAgentChatMessage2;
                                        HumanAgentVideoChatMessage humanAgentVideoChatMessageCreateSent;
                                        boolean z;
                                        List listListOf;
                                        List list;
                                        ChatManager.ChatStatusListener chatStatusListener;
                                        HumanAgentVideoChatMessage humanAgentVideoChatMessage;
                                        boolean z2;
                                        File file = (File) obj2;
                                        String str8 = (String) obj3;
                                        Intrinsics.checkNotNullParameter(file, "cacheFile");
                                        Intrinsics.checkNotNullParameter(str8, "fileName");
                                        MediaFile mediaFileCreate = MediaFile.INSTANCE.create(chatMessageContent.getLocalId(), ChatMessageParser.a(this.a, type4, str8), MediaFile.Status.Uploaded, str8, null, null);
                                        mediaFileCreate.setDuration(ChatMediaUtil.a(this.a.a, file));
                                        mediaFileCreate.setCacheFilePath(file.getAbsolutePath());
                                        ChatMessageParser chatMessageParser = this.a;
                                        if (chatMessageParser.m + chatMessageParser.o > 1) {
                                            ChatMessageManager chatMessageManager = chatMessageParser.c;
                                            Integer groupMessageId = chatMessageContent.getGroupMessageId();
                                            int size = chatMessageManager.a.size() - 1;
                                            if (size < 0) {
                                                humanAgentVideoChatMessage = null;
                                                break;
                                            }
                                            while (true) {
                                                int i4 = size - 1;
                                                Object obj4 = chatMessageManager.a.get(size);
                                                Intrinsics.checkNotNullExpressionValue(obj4, "chatMessages[index]");
                                                ChatMessage chatMessage = (ChatMessage) obj4;
                                                if (chatMessage instanceof HumanAgentVideoChatMessage) {
                                                    if (Intrinsics.areEqual(chatMessage.getGroupMessageId(), groupMessageId)) {
                                                        humanAgentVideoChatMessage = (HumanAgentVideoChatMessage) chatMessage;
                                                        break;
                                                    }
                                                } else if (i4 >= 0) {
                                                    size = i4;
                                                }
                                                humanAgentVideoChatMessage = null;
                                                break;
                                            }
                                            ArrayList<MediaFile> mediaFiles = humanAgentVideoChatMessage != null ? humanAgentVideoChatMessage.getMediaFiles() : null;
                                            if (mediaFiles == null) {
                                                mediaFiles = new ArrayList<>();
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            mediaFiles.add(mediaFileCreate);
                                            if (humanAgentVideoChatMessage != null) {
                                                humanAgentVideoChatMessage.setMediaFiles(mediaFiles);
                                            }
                                            if (humanAgentVideoChatMessage != null) {
                                                humanAgentVideoChatMessage.setVisible(ChatMessageParser.a(this.a, type4));
                                            }
                                            if (z2) {
                                                userData2 = userData;
                                                if (userData2 == null) {
                                                    AgentManager agentManager = this.a.f;
                                                    String str9 = str2;
                                                    agentManager.getClass();
                                                    Intrinsics.checkNotNullParameter(str9, "identity");
                                                    agent2 = (Agent) agentManager.a.get(str9);
                                                } else {
                                                    id3 = userData2.getId();
                                                    if (id3 != null) {
                                                        iIntValue3 = id3.intValue();
                                                    } else {
                                                        iIntValue3 = Integer.parseInt(str);
                                                    }
                                                    agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                                }
                                                ArrayList<MediaFile> arrayList2 = new ArrayList<>();
                                                arrayList2.add(mediaFileCreate);
                                                humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                                humanAgentVideoChatMessageCreateSent = HumanAgentVideoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList2, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type4));
                                                humanAgentVideoChatMessageCreateSent.assignSubIndex(2);
                                                Ref.ObjectRef objectRef4 = objectRef3;
                                                ChatMessageParser chatMessageParser2 = this.a;
                                                if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                chatMessageParser2.getClass();
                                                if (z) {
                                                    listListOf = CollectionsKt.listOf(humanAgentVideoChatMessageCreateSent);
                                                } else {
                                                    listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentVideoChatMessageCreateSent});
                                                }
                                                objectRef4.element = listListOf;
                                                ChatManager chatManager = this.a.g;
                                                list = (List) objectRef3.element;
                                                chatStatusListener = chatManager.f;
                                                if (chatStatusListener != null) {
                                                    chatStatusListener.a(list);
                                                }
                                            } else {
                                                ChatMessageChangeListener chatMessageChangeListener = this.a.c.e;
                                                if (chatMessageChangeListener != null) {
                                                    chatMessageChangeListener.b();
                                                }
                                            }
                                        } else {
                                            userData2 = userData;
                                            if (userData2 == null) {
                                                AgentManager agentManager2 = this.a.f;
                                                String str10 = str2;
                                                agentManager2.getClass();
                                                Intrinsics.checkNotNullParameter(str10, "identity");
                                                agent2 = (Agent) agentManager2.a.get(str10);
                                            } else {
                                                id3 = userData2.getId();
                                                if (id3 != null) {
                                                    iIntValue3 = id3.intValue();
                                                } else {
                                                    iIntValue3 = Integer.parseInt(str);
                                                }
                                                agent2 = new Agent(iIntValue3, userData.getName(), userData.getAvatarUrl());
                                            }
                                            ArrayList<MediaFile> arrayList3 = new ArrayList<>();
                                            arrayList3.add(mediaFileCreate);
                                            humanAgentChatMessage2 = new HumanAgentChatMessage(this.a.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), agent2, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                            humanAgentVideoChatMessageCreateSent = HumanAgentVideoChatMessage.INSTANCE.createSent(this.a.h.a.incrementAndGet(), str, date, arrayList3, agent2, j, chatMessageContent.getGroupMessageId(), ChatMessageParser.a(this.a, type4));
                                            humanAgentVideoChatMessageCreateSent.assignSubIndex(2);
                                            Ref.ObjectRef objectRef5 = objectRef3;
                                            ChatMessageParser chatMessageParser3 = this.a;
                                            if (humanAgentChatMessage2.getMessage().length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            chatMessageParser3.getClass();
                                            if (z) {
                                                listListOf = CollectionsKt.listOf(humanAgentVideoChatMessageCreateSent);
                                            } else {
                                                listListOf = CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentVideoChatMessageCreateSent});
                                            }
                                            objectRef5.element = listListOf;
                                            ChatManager chatManager2 = this.a.g;
                                            list = (List) objectRef3.element;
                                            chatStatusListener = chatManager2.f;
                                            if (chatStatusListener != null) {
                                                chatStatusListener.a(list);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, new Function0<Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanVideoMessage$2
                                    {
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        Logger.f("Failed to get media file content for media id: %d", chatMessageContent.getMediaId());
                                        return Unit.INSTANCE;
                                    }
                                });
                                return (List) objectRef3.element;
                            }
                            Video video = chatMessageContent.getVideo();
                            if (video != null) {
                                MediaFile mediaFileCreateRemote3 = MediaFile.INSTANCE.createRemote(0, MediaFile.Type.Video, MediaFile.Status.Uploaded, video.getFileName(), video.getUrl());
                                if (userData == null) {
                                    Chat chat4 = this.g.j;
                                    virtualAgent3 = chat4 != null ? chat4.getVirtualAgent() : null;
                                } else {
                                    Integer id3 = userData.getId();
                                    int iIntValue3 = id3 != null ? id3.intValue() : Integer.parseInt(str);
                                    String name3 = userData.getName();
                                    String str8 = name3 == null ? "" : name3;
                                    String avatarUrl3 = userData.getAvatarUrl();
                                    virtualAgent3 = new VirtualAgent(iIntValue3, str8, avatarUrl3 == null ? "" : avatarUrl3, null, 8, null);
                                }
                                VirtualAgent virtualAgent7 = virtualAgent3;
                                return CollectionsKt.listOf(new ChatMessage[]{new VirtualAgentChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), virtualAgent7, j, false, 64, null), VirtualAgentVideoChatMessage.INSTANCE.createSent(str, date, mediaFileCreateRemote3, virtualAgent7, j)});
                            }
                        }
                    }
                    break;
                case 246938863:
                    if (type.equals("markdown")) {
                        if (Intrinsics.areEqual(str3, (Object) r5)) {
                            humanAgentChatMessage = EndUserChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, chatMessageContent.getContent(), j);
                        } else if (StringsKt.startsWith$default((String) r5, "virtual_agent", false, 2, (Object) null)) {
                            if (userData == null) {
                                Chat chat5 = this.g.j;
                                virtualAgent4 = chat5 != null ? chat5.getVirtualAgent() : null;
                            } else {
                                Integer id4 = userData.getId();
                                int iIntValue4 = id4 != null ? id4.intValue() : Integer.parseInt(str);
                                String name4 = userData.getName();
                                String str9 = name4 == null ? "" : name4;
                                String avatarUrl4 = userData.getAvatarUrl();
                                virtualAgent4 = new VirtualAgent(iIntValue4, str9, avatarUrl4 == null ? str6 : avatarUrl4, null, 8, null);
                            }
                            humanAgentChatMessage = new VirtualAgentChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getContent(), virtualAgent4, j, Intrinsics.areEqual(chatMessageContent.getType(), "markdown"));
                        } else {
                            if (userData == null) {
                                AgentManager agentManager = this.f;
                                agentManager.getClass();
                                Intrinsics.checkNotNullParameter((Object) r5, "identity");
                                agent = (Agent) agentManager.a.get(str2);
                            } else {
                                Integer id5 = userData.getId();
                                agent = new Agent(id5 != null ? id5.intValue() : Integer.parseInt(str), userData.getName(), userData.getAvatarUrl());
                            }
                            humanAgentChatMessage = new HumanAgentChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getContent(), agent, j, chatMessageContent.getGroupMessageId(), Intrinsics.areEqual(chatMessageContent.getType(), "markdown"));
                            humanAgentChatMessage.assignSubIndex(0);
                        }
                        return CollectionsKt.listOf(humanAgentChatMessage);
                    }
                    break;
                case 624825240:
                    if (type.equals("inline_button") && (buttons2 = chatMessageContent.getButtons()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it2 = buttons2.iterator();
                        while (it2.hasNext()) {
                            QuickReplyButton quickReplyButtonFromChatButtonMessage2 = QuickReplyButton.INSTANCE.fromChatButtonMessage((ChatButtonMessage) it2.next());
                            if (quickReplyButtonFromChatButtonMessage2 != null) {
                                arrayList2.add(quickReplyButtonFromChatButtonMessage2);
                            }
                        }
                        if (userData == null) {
                            Chat chat6 = this.g.j;
                            virtualAgent5 = chat6 != null ? chat6.getVirtualAgent() : null;
                        } else {
                            Integer id6 = userData.getId();
                            int iIntValue5 = id6 != null ? id6.intValue() : Integer.parseInt(str);
                            String name5 = userData.getName();
                            String str10 = name5 == null ? "" : name5;
                            String avatarUrl5 = userData.getAvatarUrl();
                            virtualAgent5 = new VirtualAgent(iIntValue5, str10, avatarUrl5 != null ? avatarUrl5 : "", null, 8, null);
                        }
                        return CollectionsKt.listOf(new VirtualAgentQuickReplyListChatMessage(this.h.a.incrementAndGet(), str, date, chatMessageContent.getTitle(), arrayList2, virtualAgent5, j));
                    }
                    break;
                case 831316758:
                    if (type.equals("content_card") && (cards = chatMessageContent.getCards()) != null && !cards.isEmpty()) {
                        return CollectionsKt.listOf(ContentCardChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, cards, chatMessageContent.getMemberIdentity(), j));
                    }
                    break;
                case 861720859:
                    if (type.equals("document")) {
                        Document document = chatMessageContent.getDocument();
                        MediaFile mediaFileCreateRemote4 = (document == null || (fileType = document.getFileType()) == null) ? null : MediaFile.INSTANCE.createRemote(chatMessageContent.getLocalId(), fileType, MediaFile.Status.Uploaded, document.getFileName(), document.getUrl());
                        if (Intrinsics.areEqual(str3, (Object) r5)) {
                            return CollectionsKt.listOf(mediaFileCreateRemote4 != null ? EndUserDocumentChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFileCreateRemote4, j) : null);
                        }
                        MediaFile mediaFile = mediaFileCreateRemote4;
                        if (!StringsKt.startsWith$default((String) r5, "virtual_agent", false, 2, (Object) null)) {
                            final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                            a(chatMessageContent.getMediaId(), chatMessageContent.getType(), new Function2<File, String, Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanDocumentMessage$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public final Object invoke(Object obj2, Object obj3) {
                                    Agent agent2;
                                    File file = (File) obj2;
                                    String str11 = (String) obj3;
                                    Intrinsics.checkNotNullParameter(file, "cacheFile");
                                    Intrinsics.checkNotNullParameter(str11, "fileName");
                                    MediaFile mediaFileCreateRemote$default = MediaFile.Companion.createRemote$default(MediaFile.INSTANCE, chatMessageContent.getLocalId(), ChatMessageParser.a(this.a, chatMessageContent.getType(), str11), MediaFile.Status.Uploaded, str11, null, 16, null);
                                    mediaFileCreateRemote$default.setCacheFilePath(file.getAbsolutePath());
                                    UserData userData2 = userData;
                                    if (userData2 == null) {
                                        AgentManager agentManager2 = this.a.f;
                                        String str12 = str2;
                                        agentManager2.getClass();
                                        Intrinsics.checkNotNullParameter(str12, "identity");
                                        agent2 = (Agent) agentManager2.a.get(str12);
                                    } else {
                                        Integer id7 = userData2.getId();
                                        agent2 = new Agent(id7 != null ? id7.intValue() : Integer.parseInt(str), userData.getName(), userData.getAvatarUrl());
                                    }
                                    Agent agent3 = agent2;
                                    HumanAgentChatMessage humanAgentChatMessage2 = new HumanAgentChatMessage(chatMessageContent.getLocalId(), str, date, chatMessageContent.getTitle(), agent3, j, chatMessageContent.getGroupMessageId(), false, 128, null);
                                    HumanAgentDocumentChatMessage humanAgentDocumentChatMessageCreateSent = HumanAgentDocumentChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFileCreateRemote$default, agent3, j, chatMessageContent.getGroupMessageId());
                                    humanAgentDocumentChatMessageCreateSent.assignSubIndex(3);
                                    Ref.ObjectRef objectRef5 = objectRef4;
                                    ChatMessageParser chatMessageParser = this.a;
                                    boolean z = humanAgentChatMessage2.getMessage().length() == 0;
                                    chatMessageParser.getClass();
                                    objectRef5.element = z ? CollectionsKt.listOf(humanAgentDocumentChatMessageCreateSent) : CollectionsKt.listOf(new ChatMessage[]{humanAgentChatMessage2, humanAgentDocumentChatMessageCreateSent});
                                    ChatManager chatManager = this.a.g;
                                    List list = (List) objectRef4.element;
                                    ChatManager.ChatStatusListener chatStatusListener = chatManager.f;
                                    if (chatStatusListener != null) {
                                        chatStatusListener.a(list);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, new Function0<Unit>() { // from class: co.ujet.android.data.chat.ChatMessageParser$parseHumanDocumentMessage$2
                                {
                                    super(0);
                                }

                                public final Object invoke() {
                                    Logger.f("Failed to get media file content for media id: %d", chatMessageContent.getMediaId());
                                    return Unit.INSTANCE;
                                }
                            });
                            return (List) objectRef4.element;
                        }
                        if (userData == null) {
                            Chat chat7 = this.g.j;
                            virtualAgent6 = chat7 != null ? chat7.getVirtualAgent() : null;
                        } else {
                            Integer id7 = userData.getId();
                            int iIntValue6 = id7 != null ? id7.intValue() : Integer.parseInt(str);
                            String name6 = userData.getName();
                            String str11 = name6 == null ? "" : name6;
                            String avatarUrl6 = userData.getAvatarUrl();
                            virtualAgent6 = new VirtualAgent(iIntValue6, str11, avatarUrl6 == null ? str6 : avatarUrl6, null, 8, null);
                        }
                        return CollectionsKt.listOf(new ChatMessage[]{new VirtualAgentChatMessage(chatMessageContent.getLocalId(), str, date, chatMessageContent.getTitle(), virtualAgent6, j, false, 64, null), mediaFile != null ? VirtualAgentDocumentChatMessage.INSTANCE.createSent(chatMessageContent.getLocalId(), str, date, mediaFile, virtualAgent6, j) : null});
                    }
                    break;
                case 1334852428:
                    if (type.equals("text_template")) {
                        EndUser endUser = this.j;
                        if (endUser == null || (strA = endUser.a()) == null) {
                            strA = "Customer";
                        }
                        String str12 = strA;
                        String content = chatMessageContent.getContent();
                        UjetCustomData ujetCustomData = this.e.e;
                        if (ujetCustomData != null && (data = ujetCustomData.getData()) != null && (map = data.get("external_chat_transfer")) != null && (obj = map.get("greeting_override")) != null && (string2 = obj.toString()) != null) {
                            content = string2;
                        }
                        String[] strArr = r;
                        int i4 = 0;
                        while (i4 < 2) {
                            String str13 = strArr[i4];
                            String strReplace$default = content;
                            while (StringsKt.contains$default(strReplace$default, str13, false, 2, (Object) null)) {
                                strReplace$default = StringsKt.replace$default(strReplace$default, str13, str12, false, 4, (Object) null);
                            }
                            i4++;
                            content = strReplace$default;
                        }
                        if (Intrinsics.areEqual(str3, str2)) {
                            string = "";
                        } else {
                            if (StringsKt.startsWith$default(str2, "virtual_agent", false, 2, (Object) null)) {
                                context = this.a;
                                i = R.string.ujet_chat_virtual_agent;
                            } else {
                                context = this.a;
                                i = R.string.ujet_chat_human_agent;
                            }
                            string = context.getString(i);
                        }
                        Intrinsics.checkNotNullExpressionValue(string, "if (endUserIdentity != s…\n            \"\"\n        }");
                        return CollectionsKt.listOf(new GreetingChatMessage(this.h.a.incrementAndGet(), str, date, content, j, string, Intrinsics.areEqual(chatMessageContent.getType(), "markdown_template")));
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:193:0x0598  */
    /* JADX WARN: Code duplicated, block: B:198:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:200:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:223:0x061a  */
    /* JADX WARN: Code duplicated, block: B:236:0x063f  */
    /* JADX WARN: Code duplicated, block: B:251:0x0680  */
    /* JADX WARN: Code duplicated, block: B:253:0x0690  */
    /* JADX WARN: Code duplicated, block: B:254:0x0695  */
    /* JADX WARN: Code duplicated, block: B:257:0x069c  */
    /* JADX WARN: Code duplicated, block: B:259:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:262:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:263:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:268:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:271:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:272:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:274:0x0727  */
    /* JADX WARN: Code duplicated, block: B:312:0x0861  */
    /* JADX WARN: Code duplicated, block: B:319:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:321:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:322:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:324:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:328:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x01db  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0205  */
    /* JADX WARN: Code duplicated, block: B:62:0x020a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:124:0x0452. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List a(String str, Date date, String str2, ChatMessageContent chatMessageContent, long j, UserData userData) {
        ChatMessageContent chatMessageContent2;
        Object notificationMessage;
        Object obj;
        boolean z;
        VirtualAgent virtualAgent;
        VirtualAgent virtualAgent2;
        ArrayList arrayList;
        Deflection deflection;
        boolean zAreEqual;
        Deflection deflection2;
        boolean zAreEqual2;
        String string;
        Integer escalationId;
        Deflection deflection3;
        String type;
        Deflection deflection4;
        int iIntValue;
        int iCoerceAtLeast;
        String strA;
        Integer waitEstimation;
        Context context;
        int i;
        Deflection deflection5;
        DeflectionOptions options;
        ExternalDeflectionLinkSettings externalDeflectionLink;
        List<ExternalDeflectionLink> deflectionLinkRendered;
        String displayName;
        Deflection deflection6;
        String type2;
        String url;
        DeflectionOptions options2;
        ExternalDeflectionLinkSettings externalDeflectionLink2;
        Deflection deflection7;
        String type3;
        DeflectionOptions options3;
        String escalationReason;
        Agent toAgent;
        String displayName2;
        Chat j2;
        Chat j3;
        String language;
        String event = chatMessageContent.getEvent();
        boolean z2 = false;
        if (event != null) {
            switch (event.hashCode()) {
                case -2113575118:
                    chatMessageContent2 = chatMessageContent;
                    if (event.equals("escalationFailed")) {
                        int iA = this.h.a();
                        String string2 = this.a.getString(R.string.ujet_chat_notification_va_escalation_failed);
                        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…ion_va_escalation_failed)");
                        notificationMessage = new NotificationMessage(iA, str, date, string2, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                    }
                    if (notificationMessage instanceof NotificationMessage) {
                        if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z && Intrinsics.areEqual(chatMessageContent2.getVaToVaSystemMessageVisibility(), Boolean.TRUE)) {
                            z2 = true;
                        }
                        obj = z2 ? notificationMessage : null;
                    }
                    return CollectionsKt.listOf(obj);
                case -2099902558:
                    chatMessageContent2 = chatMessageContent;
                    if (event.equals("taskVaFinished")) {
                        this.g.a(false);
                        String name = chatMessageContent2.getName();
                        Agent agent = chatMessageContent2.getAgent();
                        String name2 = agent != null ? agent.getName() : null;
                        String reason = chatMessageContent2.getReason();
                        if (reason != null) {
                            switch (reason.hashCode()) {
                                case -1947652542:
                                    if (reason.equals("interrupted")) {
                                        int iA2 = this.h.a();
                                        String string3 = this.a.getString(R.string.ujet_chat_task_va_interrupted, name, name2);
                                        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…gentName, humanAgentName)");
                                        notificationMessage = new NotificationMessage(iA2, str, date, string3, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                                        break;
                                    }
                                    break;
                                case -1281977283:
                                    if (reason.equals("failed")) {
                                        int iA3 = this.h.a();
                                        String string4 = this.a.getString(R.string.ujet_chat_task_va_failed, name, name2);
                                        Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…gentName, humanAgentName)");
                                        notificationMessage = new NotificationMessage(iA3, str, date, string4, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                                        break;
                                    }
                                    break;
                                case -673660814:
                                    if (reason.equals("finished")) {
                                        int iA4 = this.h.a();
                                        String string5 = this.a.getString(R.string.ujet_chat_task_va_finished, name, name2);
                                        Intrinsics.checkNotNullExpressionValue(string5, "context.getString(R.stri…gentName, humanAgentName)");
                                        notificationMessage = new NotificationMessage(iA4, str, date, string5, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                                        break;
                                    }
                                    break;
                                case 159466665:
                                    if (reason.equals("dismissed")) {
                                        int iA5 = this.h.a();
                                        String string6 = this.a.getString(R.string.ujet_chat_task_va_dismissed, name, name2);
                                        Intrinsics.checkNotNullExpressionValue(string6, "context.getString(R.stri…gentName, humanAgentName)");
                                        notificationMessage = new NotificationMessage(iA5, str, date, string6, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                                        break;
                                    }
                                    break;
                                case 476588369:
                                    if (reason.equals("cancelled")) {
                                        int iA6 = this.h.a();
                                        String string7 = this.a.getString(R.string.ujet_chat_task_va_interrupted, name, name2);
                                        Intrinsics.checkNotNullExpressionValue(string7, "context.getString(R.stri…gentName, humanAgentName)");
                                        notificationMessage = new NotificationMessage(iA6, str, date, string7, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }
                    if (notificationMessage instanceof NotificationMessage) {
                        if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = true;
                        }
                        if (z2) {
                        }
                    }
                    return CollectionsKt.listOf(obj);
                case -2066317564:
                    chatMessageContent2 = chatMessageContent;
                    if (event.equals("cobrowseRequestedFromEndUser")) {
                        int iA7 = this.h.a();
                        String string8 = this.a.getString(R.string.ujet_chat_notification_cobrowse_session_request_sent);
                        Intrinsics.checkNotNullExpressionValue(string8, "context.getString(R.stri…wse_session_request_sent)");
                        notificationMessage = new NotificationMessage(iA7, str, date, string8, chatMessageContent2.getMemberIdentity(), j, false, 64, null);
                    }
                    if (notificationMessage instanceof NotificationMessage) {
                        if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = true;
                        }
                        if (z2) {
                        }
                    }
                    return CollectionsKt.listOf(obj);
                case -1961991431:
                    if (event.equals("escalationDeflected")) {
                        Deflection deflection8 = chatMessageContent.getDeflection();
                        String type4 = deflection8 != null ? deflection8.getType() : null;
                        if (Intrinsics.areEqual(type4, "after_hours") ? true : Intrinsics.areEqual(type4, "over_capacity")) {
                            if (StringsKt.startsWith$default(str2, "virtual_agent", false, 2, (Object) null) && chatMessageContent.getEscalationId() != null) {
                                if (userData == null) {
                                    Chat j4 = this.g.getJ();
                                    virtualAgent = j4 != null ? j4.getVirtualAgent() : null;
                                } else {
                                    Integer id = userData.getId();
                                    int iIntValue2 = id != null ? id.intValue() : Integer.parseInt(str);
                                    String name3 = userData.getName();
                                    String str3 = name3 == null ? "" : name3;
                                    String avatarUrl = userData.getAvatarUrl();
                                    virtualAgent = new VirtualAgent(iIntValue2, str3, avatarUrl == null ? "" : avatarUrl, null, 8, null);
                                }
                                Deflection deflection9 = chatMessageContent.getDeflection();
                                if (Intrinsics.areEqual(deflection9 != null ? deflection9.getType() : null, "after_hours")) {
                                    Deflection deflection10 = chatMessageContent.getDeflection();
                                    if ((deflection10 != null ? deflection10.getOptions() : null) == null) {
                                        notificationMessage = new VirtualAgentChatMessage(this.h.a(), str, date, this.a.getString(R.string.ujet_chat_va_payload_failure_no_deflection), virtualAgent, j, false, 64, null);
                                    } else {
                                        virtualAgent2 = virtualAgent;
                                        arrayList = new ArrayList();
                                        deflection = chatMessageContent.getDeflection();
                                        if (deflection != null) {
                                            zAreEqual = false;
                                        } else {
                                            zAreEqual = false;
                                        }
                                        if (zAreEqual) {
                                            String string9 = this.a.getString(R.string.ujet_chat_va_continue_email);
                                            Intrinsics.checkNotNullExpressionValue(string9, "context.getString(R.stri…t_chat_va_continue_email)");
                                            deflection7 = chatMessageContent.getDeflection();
                                            if (deflection7 != null) {
                                            }
                                            return CollectionsKt.emptyList();
                                        }
                                        deflection2 = chatMessageContent.getDeflection();
                                        if (deflection2 != null) {
                                            zAreEqual2 = false;
                                        } else {
                                            zAreEqual2 = false;
                                        }
                                        if (zAreEqual2) {
                                            for (ExternalDeflectionLink externalDeflectionLink3 : deflectionLinkRendered) {
                                                displayName = externalDeflectionLink3.getDisplayName();
                                                if (displayName != null) {
                                                    arrayList.add(new DeflectToEDLButton(displayName, type2, url));
                                                }
                                            }
                                            Unit unit = Unit.INSTANCE;
                                        }
                                        string = this.a.getString(R.string.ujet_chat_va_continue_va);
                                        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ujet_chat_va_continue_va)");
                                        escalationId = chatMessageContent.getEscalationId();
                                        if (escalationId != null) {
                                            return CollectionsKt.emptyList();
                                        }
                                        arrayList.add(new DeflectToVirtualAgentButton(string, escalationId.intValue()));
                                        deflection3 = chatMessageContent.getDeflection();
                                        if (deflection3 != null) {
                                            type = deflection3.getType();
                                        } else {
                                            type = null;
                                        }
                                        if (Intrinsics.areEqual(type, "after_hours")) {
                                            if (Intrinsics.areEqual(chatMessageContent.getEscalationReason(), "payload_failure")) {
                                                context = this.a;
                                                i = R.string.ujet_chat_va_payload_failure_after_hours;
                                            } else {
                                                context = this.a;
                                                i = R.string.ujet_chat_va_after_hours_deflect;
                                            }
                                            strA = context.getString(i);
                                        } else {
                                            deflection4 = chatMessageContent.getDeflection();
                                            if (deflection4 != null) {
                                                iIntValue = 0;
                                            } else {
                                                iIntValue = 0;
                                            }
                                            iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue / 60, 1);
                                            if (Intrinsics.areEqual(chatMessageContent.getEscalationReason(), "payload_failure")) {
                                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                String string10 = this.a.getString(R.string.ujet_chat_va_payload_failure_overcap);
                                                Intrinsics.checkNotNullExpressionValue(string10, "context.getString(R.stri…_payload_failure_overcap)");
                                                strA = a.a(new Object[]{Integer.valueOf(iCoerceAtLeast)}, 1, string10, "format(...)");
                                            } else {
                                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                                String string11 = this.a.getString(R.string.ujet_chat_va_overcap_deflect);
                                                Intrinsics.checkNotNullExpressionValue(string11, "context.getString(R.stri…_chat_va_overcap_deflect)");
                                                strA = a.a(new Object[]{Integer.valueOf(iCoerceAtLeast)}, 1, string11, "format(...)");
                                            }
                                        }
                                        String str4 = strA;
                                        Intrinsics.checkNotNullExpressionValue(str4, "when (content.deflection…                        }");
                                        notificationMessage = new VirtualAgentQuickReplyListChatMessage(this.h.a(), str, date, str4, arrayList, virtualAgent2, j);
                                    }
                                } else {
                                    virtualAgent2 = virtualAgent;
                                    arrayList = new ArrayList();
                                    deflection = chatMessageContent.getDeflection();
                                    if (deflection != null || (options3 = deflection.getOptions()) == null) {
                                        zAreEqual = false;
                                    } else {
                                        zAreEqual = Intrinsics.areEqual(options3.getEmail(), Boolean.TRUE);
                                    }
                                    if (zAreEqual) {
                                        String string12 = this.a.getString(R.string.ujet_chat_va_continue_email);
                                        Intrinsics.checkNotNullExpressionValue(string12, "context.getString(R.stri…t_chat_va_continue_email)");
                                        deflection7 = chatMessageContent.getDeflection();
                                        if (deflection7 != null || (type3 = deflection7.getType()) == null) {
                                            return CollectionsKt.emptyList();
                                        }
                                        Chat j5 = this.g.getJ();
                                        String strI = j5 != null ? j5.i() : null;
                                        Integer escalationId2 = chatMessageContent.getEscalationId();
                                        if (escalationId2 == null) {
                                            return CollectionsKt.emptyList();
                                        }
                                        arrayList.add(new DeflectToEmailButton(string12, type3, strI, escalationId2.intValue()));
                                    }
                                    deflection2 = chatMessageContent.getDeflection();
                                    if (deflection2 != null || (options2 = deflection2.getOptions()) == null || (externalDeflectionLink2 = options2.getExternalDeflectionLink()) == null) {
                                        zAreEqual2 = false;
                                    } else {
                                        zAreEqual2 = Intrinsics.areEqual(externalDeflectionLink2.getEnabled(), Boolean.TRUE);
                                    }
                                    if (zAreEqual2 && (deflection5 = chatMessageContent.getDeflection()) != null && (options = deflection5.getOptions()) != null && (externalDeflectionLink = options.getExternalDeflectionLink()) != null && (deflectionLinkRendered = externalDeflectionLink.getDeflectionLinkRendered()) != null) {
                                        while (r1.hasNext()) {
                                            displayName = externalDeflectionLink3.getDisplayName();
                                            if (displayName != null && (deflection6 = chatMessageContent.getDeflection()) != null && (type2 = deflection6.getType()) != null && (url = externalDeflectionLink3.getUrl()) != null) {
                                                arrayList.add(new DeflectToEDLButton(displayName, type2, url));
                                            }
                                        }
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    string = this.a.getString(R.string.ujet_chat_va_continue_va);
                                    Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ujet_chat_va_continue_va)");
                                    escalationId = chatMessageContent.getEscalationId();
                                    if (escalationId != null) {
                                        return CollectionsKt.emptyList();
                                    }
                                    arrayList.add(new DeflectToVirtualAgentButton(string, escalationId.intValue()));
                                    deflection3 = chatMessageContent.getDeflection();
                                    if (deflection3 != null) {
                                        type = deflection3.getType();
                                    } else {
                                        type = null;
                                    }
                                    if (Intrinsics.areEqual(type, "after_hours")) {
                                        if (Intrinsics.areEqual(chatMessageContent.getEscalationReason(), "payload_failure")) {
                                            context = this.a;
                                            i = R.string.ujet_chat_va_payload_failure_after_hours;
                                        } else {
                                            context = this.a;
                                            i = R.string.ujet_chat_va_after_hours_deflect;
                                        }
                                        strA = context.getString(i);
                                    } else {
                                        deflection4 = chatMessageContent.getDeflection();
                                        if (deflection4 != null || (waitEstimation = deflection4.getWaitEstimation()) == null) {
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = waitEstimation.intValue();
                                        }
                                        iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue / 60, 1);
                                        if (Intrinsics.areEqual(chatMessageContent.getEscalationReason(), "payload_failure")) {
                                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                                            String string13 = this.a.getString(R.string.ujet_chat_va_payload_failure_overcap);
                                            Intrinsics.checkNotNullExpressionValue(string13, "context.getString(R.stri…_payload_failure_overcap)");
                                            strA = a.a(new Object[]{Integer.valueOf(iCoerceAtLeast)}, 1, string13, "format(...)");
                                        } else {
                                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                                            String string14 = this.a.getString(R.string.ujet_chat_va_overcap_deflect);
                                            Intrinsics.checkNotNullExpressionValue(string14, "context.getString(R.stri…_chat_va_overcap_deflect)");
                                            strA = a.a(new Object[]{Integer.valueOf(iCoerceAtLeast)}, 1, string14, "format(...)");
                                        }
                                    }
                                    String str5 = strA;
                                    Intrinsics.checkNotNullExpressionValue(str5, "when (content.deflection…                        }");
                                    notificationMessage = new VirtualAgentQuickReplyListChatMessage(this.h.a(), str, date, str5, arrayList, virtualAgent2, j);
                                }
                                chatMessageContent2 = chatMessageContent;
                                if (notificationMessage instanceof NotificationMessage) {
                                    if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                    }
                                }
                                return CollectionsKt.listOf(obj);
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("escalationDeflected not handled: ");
                            chatMessageContent2 = chatMessageContent;
                            sb.append(chatMessageContent2);
                            Logger.f(sb.toString(), new Object[0]);
                        } else {
                            chatMessageContent2 = chatMessageContent;
                        }
                    } else {
                        chatMessageContent2 = chatMessageContent;
                    }
                    break;
                case -1906914260:
                    if (event.equals("escalationStarted") && (escalationReason = chatMessageContent.getEscalationReason()) != null) {
                        switch (escalationReason) {
                            case "by_virtual_agent":
                            case "unknown":
                            case "could_not_resume":
                            case "by_end_user_ask":
                                if (!escalationReason.equals("by_virtual_agent")) {
                                    chatMessageContent2 = chatMessageContent;
                                    break;
                                }
                                int iA8 = this.h.a();
                                String string15 = this.a.getString(R.string.ujet_chat_notification_va_escalation);
                                Intrinsics.checkNotNullExpressionValue(string15, "context.getString(R.stri…tification_va_escalation)");
                                notificationMessage = new NotificationMessage(iA8, str, date, string15, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                                chatMessageContent2 = chatMessageContent;
                                break;
                            case "payload_failure":
                                int iA9 = this.h.a();
                                String string16 = this.a.getString(R.string.ujet_chat_va_payload_failure);
                                Intrinsics.checkNotNullExpressionValue(string16, "context.getString(R.stri…_chat_va_payload_failure)");
                                notificationMessage = new NotificationMessage(iA9, str, date, string16, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                                chatMessageContent2 = chatMessageContent;
                                break;
                            case "by_end_user_message":
                                if (!escalationReason.equals("by_virtual_agent")) {
                                    chatMessageContent2 = chatMessageContent;
                                    break;
                                }
                                int iA10 = this.h.a();
                                String string17 = this.a.getString(R.string.ujet_chat_notification_va_escalation);
                                Intrinsics.checkNotNullExpressionValue(string17, "context.getString(R.stri…tification_va_escalation)");
                                notificationMessage = new NotificationMessage(iA10, str, date, string17, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                                chatMessageContent2 = chatMessageContent;
                                break;
                            default:
                                chatMessageContent2 = chatMessageContent;
                                break;
                        }
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -1349088399:
                    if (event.equals("custom")) {
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, chatMessageContent.getContent(), chatMessageContent.getMemberIdentity(), j, true);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -1341406783:
                    if (event.equals("memberLeft")) {
                        this.f.a(chatMessageContent.getMemberIdentity());
                        if (this.i == TransferState.TRANSFER_STARTED && this.f.c().isEmpty()) {
                            this.i = TransferState.COLD_TRANSFER_INITIATED;
                        }
                        StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                        String string18 = this.a.getString(R.string.ujet_chat_notification_agent_left);
                        Intrinsics.checkNotNullExpressionValue(string18, "context.getString(R.stri…_notification_agent_left)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, a.a(new Object[]{chatMessageContent.getMemberName()}, 1, string18, "format(...)"), chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -1150183869:
                    if (event.equals("cobrowseRequestedFromAgent")) {
                        StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                        String string19 = this.a.getString(R.string.ujet_chat_notification_cobrowse_session_request_received);
                        Intrinsics.checkNotNullExpressionValue(string19, "context.getString(R.stri…session_request_received)");
                        Agent agent2 = chatMessageContent.getAgent();
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, a.a(new Object[]{agent2 != null ? agent2.getName() : null}, 1, string19, "format(...)"), chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -952594541:
                    if (event.equals("verificationRequested")) {
                        String string20 = this.a.getString(R.string.ujet_chat_notification_verification);
                        Intrinsics.checkNotNullExpressionValue(string20, "context.getString(R.stri…otification_verification)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, string20, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -752146969:
                    if (event.equals("formCompleted")) {
                        StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                        String string21 = this.a.getString(R.string.ujet_chat_form_submit_success_message);
                        Intrinsics.checkNotNullExpressionValue(string21, "context.getString(R.stri…m_submit_success_message)");
                        String formTitle = chatMessageContent.getFormTitle();
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, a.a(new Object[]{formTitle != null ? formTitle : ""}, 1, string21, "format(...)"), chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -519216685:
                    if (event.equals("cobrowseFailed")) {
                        int iA11 = this.h.a();
                        String string22 = this.a.getString(R.string.ujet_chat_notification_cobrowse_session_failed);
                        Intrinsics.checkNotNullExpressionValue(string22, "context.getString(R.stri…_cobrowse_session_failed)");
                        notificationMessage = new NotificationMessage(iA11, str, date, string22, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -443321834:
                    if (event.equals("transferStarted")) {
                        this.i = TransferState.TRANSFER_STARTED;
                        String string23 = this.a.getString(R.string.ujet_chat_notification_transfer_start);
                        Intrinsics.checkNotNullExpressionValue(string23, "context.getString(R.stri…ification_transfer_start)");
                        StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                        Agent agent3 = chatMessageContent.getAgent();
                        notificationMessage = new TransferStartedMessage(this.h.a(), str, date, a.a(new Object[]{agent3 != null ? agent3.getDisplayName() : null}, 1, string23, "format(...)"), j);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -112597848:
                    if (event.equals("screenshotRequested")) {
                        String string24 = this.a.getString(R.string.ujet_chat_notification_screenshot_requested);
                        Intrinsics.checkNotNullExpressionValue(string24, "context.getString(R.stri…ion_screenshot_requested)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, string24, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -105311183:
                    if (event.equals("chatDismissed")) {
                        notificationMessage = new ChatDismissedChatMessage(this.h.a(), str, date, j, chatMessageContent.getStatus());
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case -26435406:
                    if (!event.equals("transferAccepted")) {
                        chatMessageContent2 = chatMessageContent;
                        break;
                    }
                    this.i = TransferState.TRANSFER_FINISHED;
                    String string25 = this.a.getString(R.string.ujet_chat_notification_agent_joined);
                    Intrinsics.checkNotNullExpressionValue(string25, "context.getString(R.stri…otification_agent_joined)");
                    toAgent = chatMessageContent.getToAgent();
                    if (toAgent == null) {
                        toAgent = chatMessageContent.getToVirtualAgent();
                    }
                    StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                    if (toAgent != null) {
                        displayName2 = toAgent.getDisplayName();
                    } else {
                        displayName2 = null;
                    }
                    String strA2 = a.a(new Object[]{displayName2}, 1, string25, "format(...)");
                    j2 = this.g.getJ();
                    if (j2 != null) {
                        int iG = j2.g();
                        ChatManager chatManager = this.g;
                        j3 = chatManager.getJ();
                        if (j3 != null) {
                            language = j3.getLanguage();
                        } else {
                            language = null;
                        }
                        chatManager.a(iG, language);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    notificationMessage = new NotificationMessage(this.h.a(), str, date, strA2, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                    chatMessageContent2 = chatMessageContent;
                    if (notificationMessage instanceof NotificationMessage) {
                        if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = true;
                        }
                        if (z2) {
                        }
                    }
                    return CollectionsKt.listOf(obj);
                case 273556907:
                    if (event.equals("cobrowseStarted")) {
                        int iA12 = this.h.a();
                        String string26 = this.a.getString(R.string.ujet_chat_notification_cobrowse_session_started);
                        Intrinsics.checkNotNullExpressionValue(string26, "context.getString(R.stri…cobrowse_session_started)");
                        notificationMessage = new NotificationMessage(iA12, str, date, string26, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 277959004:
                    if (event.equals("photoRequested")) {
                        String string27 = this.a.getString(R.string.ujet_chat_notification_photo_requested);
                        Intrinsics.checkNotNullExpressionValue(string27, "context.getString(R.stri…fication_photo_requested)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, string27, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 412111697:
                    if (event.equals("taskVaStarted")) {
                        this.g.a(true);
                        int iA13 = this.h.a();
                        Context context2 = this.a;
                        int i2 = R.string.ujet_chat_task_va_started;
                        Agent agent4 = chatMessageContent.getAgent();
                        String string28 = context2.getString(i2, agent4 != null ? agent4.getName() : null, chatMessageContent.getName());
                        Intrinsics.checkNotNullExpressionValue(string28, "context.getString(R.stri…gent?.name, content.name)");
                        notificationMessage = new NotificationMessage(iA13, str, date, string28, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 675150478:
                    if (event.equals("chatEndedWithPostSession")) {
                        String string29 = this.a.getString(R.string.ujet_chat_notification_ended);
                        Intrinsics.checkNotNullExpressionValue(string29, "context.getString(R.stri…_chat_notification_ended)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, string29, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 1010728243:
                    if (event.equals("videoRequested")) {
                        String string30 = this.a.getString(R.string.ujet_chat_notification_video_requested);
                        Intrinsics.checkNotNullExpressionValue(string30, "context.getString(R.stri…fication_video_requested)");
                        notificationMessage = new NotificationMessage(this.h.a(), str, date, string30, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 1258773512:
                    if (event.equals("transferFailed")) {
                        this.i = TransferState.TRANSFER_FINISHED;
                        notificationMessage = new TransferFailedMessage(this.h.a(), date, str, j);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 1595907650:
                    if (event.equals("chatEnded")) {
                        String string31 = this.a.getString(R.string.ujet_chat_notification_ended);
                        Intrinsics.checkNotNullExpressionValue(string31, "context.getString(R.stri…_chat_notification_ended)");
                        notificationMessage = new ChatEndedMessage(this.h.a(), str, date, chatMessageContent.getTimeout(), string31, j, this.k);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 1645277796:
                    if (event.equals("cobrowseEnded")) {
                        int iA14 = this.h.a();
                        String string32 = this.a.getString(R.string.ujet_chat_notification_cobrowse_session_ended);
                        Intrinsics.checkNotNullExpressionValue(string32, "context.getString(R.stri…n_cobrowse_session_ended)");
                        notificationMessage = new NotificationMessage(iA14, str, date, string32, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                        chatMessageContent2 = chatMessageContent;
                        if (notificationMessage instanceof NotificationMessage) {
                            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                        return CollectionsKt.listOf(obj);
                    }
                    chatMessageContent2 = chatMessageContent;
                    break;
                    break;
                case 1846839644:
                    if (!event.equals("escalationAccepted")) {
                        chatMessageContent2 = chatMessageContent;
                        break;
                    }
                    this.i = TransferState.TRANSFER_FINISHED;
                    String string210 = this.a.getString(R.string.ujet_chat_notification_agent_joined);
                    Intrinsics.checkNotNullExpressionValue(string210, "context.getString(R.stri…otification_agent_joined)");
                    toAgent = chatMessageContent.getToAgent();
                    if (toAgent == null) {
                        toAgent = chatMessageContent.getToVirtualAgent();
                    }
                    StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                    if (toAgent != null) {
                        displayName2 = toAgent.getDisplayName();
                    } else {
                        displayName2 = null;
                    }
                    String strA3 = a.a(new Object[]{displayName2}, 1, string210, "format(...)");
                    j2 = this.g.getJ();
                    if (j2 != null) {
                        int iG2 = j2.g();
                        ChatManager chatManager2 = this.g;
                        j3 = chatManager2.getJ();
                        if (j3 != null) {
                            language = j3.getLanguage();
                        } else {
                            language = null;
                        }
                        chatManager2.a(iG2, language);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    notificationMessage = new NotificationMessage(this.h.a(), str, date, strA3, chatMessageContent.getMemberIdentity(), j, false, 64, null);
                    chatMessageContent2 = chatMessageContent;
                    if (notificationMessage instanceof NotificationMessage) {
                        if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = true;
                        }
                        if (z2) {
                        }
                    }
                    return CollectionsKt.listOf(obj);
                default:
                    chatMessageContent2 = chatMessageContent;
                    break;
            }
        } else {
            chatMessageContent2 = chatMessageContent;
        }
        notificationMessage = null;
        if (notificationMessage instanceof NotificationMessage) {
            if (((NotificationMessage) notificationMessage).getMessage().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
            if (z2) {
            }
        }
        return CollectionsKt.listOf(obj);
    }

    public final void a(Integer num, final String str, final Function2 function2, final Function0 function0) {
        if (num == null || str == null || str.length() == 0) {
            return;
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getCacheDir(), "ujetFileAttachmentsCache");
        if (!file.exists()) {
            file.mkdir();
        }
        ChatManager chatManager = this.g;
        ApiCallback<MediaContentResponse> apiCallback = new ApiCallback<MediaContentResponse>() { // from class: co.ujet.android.data.chat.ChatMessageParser$requestMediaFile$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                ChatMessageParser chatMessageParser = this.a;
                String str2 = str;
                chatMessageParser.getClass();
                if (Intrinsics.areEqual(str2, "photo")) {
                    chatMessageParser.l++;
                } else if (Intrinsics.areEqual(str2, "video")) {
                    chatMessageParser.n++;
                }
                function0.invoke();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                ChatMessageParser chatMessageParser = this.a;
                String str2 = str;
                chatMessageParser.getClass();
                if (Intrinsics.areEqual(str2, "photo")) {
                    chatMessageParser.l++;
                } else if (Intrinsics.areEqual(str2, "video")) {
                    chatMessageParser.n++;
                }
                MediaContentResponse mediaContentResponse = (MediaContentResponse) apiResponse.c;
                if (mediaContentResponse != null) {
                    String fileName = mediaContentResponse.getFileName();
                    if (fileName == null) {
                        return;
                    }
                    MediaContentResponse mediaContentResponse2 = (MediaContentResponse) apiResponse.c;
                    File cacheFile = mediaContentResponse2 != null ? mediaContentResponse2.getCacheFile() : null;
                    if (cacheFile != null) {
                        function2.invoke(cacheFile, fileName);
                        return;
                    }
                }
                function0.invoke();
            }
        };
        chatManager.getClass();
        Intrinsics.checkNotNullParameter(file, "cacheDirectory");
        Intrinsics.checkNotNullParameter(str, "mediaType");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        ApiManager apiManager = chatManager.a;
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(file, "cacheDirectory");
        Intrinsics.checkNotNullParameter(str, "mediaType");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        HttpRequest.Builder builderB = new HttpRequest.Builder(apiManager.d, "media/{mediaId}", HttpMethod.Get).a("mediaId", num).b("type", str);
        Intrinsics.checkNotNullParameter(file, "cacheDirectory");
        builderB.j = file;
        apiManager.c.a(builderB.a(), MediaContentResponse.class, apiCallback);
    }
}
