package co.ujet.android.service.chat;

import android.content.Context;
import android.text.format.DateFormat;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.ChatMessageContent;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.commons.domain.chat.message.DividerMarkerChatMessage;
import co.ujet.android.commons.domain.chat.message.FormCompleteEventData;
import co.ujet.android.commons.domain.chat.message.HumanAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.NotificationMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.data.chat.ChatMessageParser;
import co.ujet.android.data.model.ChatHistory;
import co.ujet.android.data.model.ChatInteraction;
import co.ujet.android.data.model.Entries;
import co.ujet.android.data.model.UserData;
import co.ujet.android.data.repository.ChatLocalIdGenerator;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/chat/ChatHistoryManager;", "", "ChatHistoryListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatHistoryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatHistoryManager.kt\nco/ujet/android/service/chat/ChatHistoryManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n774#2:256\n865#2,2:257\n1863#2:259\n774#2:260\n865#2,2:261\n1557#2:263\n1628#2,3:264\n1872#2,2:267\n295#2,2:269\n1872#2,3:271\n1874#2:274\n1864#2:275\n1#3:276\n*S KotlinDebug\n*F\n+ 1 ChatHistoryManager.kt\nco/ujet/android/service/chat/ChatHistoryManager\n*L\n100#1:256\n100#1:257,2\n100#1:259\n102#1:260\n102#1:261,2\n104#1:263\n104#1:264,3\n107#1:267,2\n130#1:269,2\n171#1:271,3\n107#1:274\n100#1:275\n*E\n"})
public final class ChatHistoryManager {
    public final Context a;
    public final ApiManager b;
    public final ChatMessageManager c;
    public final ChatLocalIdGenerator d;
    public final ChatMessageParser e;
    public boolean f;
    public ChatMessage g;
    public ChatHistoryListener h;
    public int i;
    public String j;
    public Integer k;
    public boolean l;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/ChatHistoryManager$ChatHistoryListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface ChatHistoryListener {
        void a(ChatMessage chatMessage);
    }

    public ChatHistoryManager(Context context, ApiManager apiManager, ChatMessageManager chatMessageManager, ChatLocalIdGenerator chatLocalIdGenerator, ChatMessageParser chatMessageParser) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(chatLocalIdGenerator, "chatLocalIdGenerator");
        this.a = context;
        this.b = apiManager;
        this.c = chatMessageManager;
        this.d = chatLocalIdGenerator;
        this.e = chatMessageParser;
        this.i = 1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:109:0x0217  */
    /* JADX WARN: Code duplicated, block: B:115:0x0237  */
    /* JADX WARN: Code duplicated, block: B:117:0x023f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0241  */
    /* JADX WARN: Code duplicated, block: B:121:0x024b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0251  */
    /* JADX WARN: Code duplicated, block: B:124:0x0256  */
    /* JADX WARN: Code duplicated, block: B:127:0x025f  */
    /* JADX WARN: Code duplicated, block: B:128:0x028b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:140:0x0317  */
    /* JADX WARN: Code duplicated, block: B:142:0x031a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0371  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:181:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:262:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ee  */
    public static final void a(ChatHistoryManager chatHistoryManager, boolean z, ChatHistory chatHistory) {
        boolean z2;
        Date date;
        boolean zAreEqual;
        Boolean boolValueOf;
        Object obj;
        boolean z3;
        ChatMessage chatMessage;
        Date date2;
        ArrayList arrayList;
        Date date3;
        boolean z4;
        Date date4;
        int i;
        String role;
        String strValueOf;
        ChatMessageContent body;
        List listA;
        List listFilterNotNull;
        ChatMessageParser chatMessageParser;
        ChatMessageContent body2;
        String type;
        NotificationMessage notificationMessage;
        String string;
        String str;
        Iterator it;
        Object next;
        ChatMessage chatMessage2;
        Integer num;
        FormCompleteEventData data;
        String lowerCase;
        FormCompleteEventData data2;
        String status;
        String string2;
        int i2 = 0;
        if (z) {
            chatHistoryManager.d.a.set(0);
            chatHistoryManager.d.a.incrementAndGet();
        }
        int iIncrementAndGet = chatHistoryManager.d.a.incrementAndGet();
        ArrayList arrayList2 = new ArrayList();
        List chats = chatHistory.getChats();
        boolean z5 = true;
        if (chats != null) {
            ArrayList<ChatInteraction> arrayList3 = new ArrayList();
            for (Object obj2 : chats) {
                if (((ChatInteraction) obj2).getCommId() != null) {
                    arrayList3.add(obj2);
                }
            }
            date = null;
            for (ChatInteraction chatInteraction : arrayList3) {
                List entries = chatInteraction.getEntries();
                if (entries != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : entries) {
                        Entries entries2 = (Entries) obj3;
                        ChatMessageContent body3 = entries2.getBody();
                        if (Intrinsics.areEqual(body3 != null ? body3.getType() : null, "form_complete")) {
                            ChatMessageContent body4 = entries2.getBody();
                            if (body4 == null || (data2 = body4.getData()) == null || (status = data2.getStatus()) == null || (string2 = StringsKt.trim(status).toString()) == null) {
                                lowerCase = null;
                            } else {
                                lowerCase = string2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            }
                            if (Intrinsics.areEqual(lowerCase, "success")) {
                                arrayList4.add(obj3);
                            }
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        ChatMessageContent body5 = ((Entries) it2.next()).getBody();
                        arrayList.add((body5 == null || (data = body5.getData()) == null) ? null : data.getSmartActionId());
                    }
                } else {
                    arrayList = null;
                }
                List entries3 = chatInteraction.getEntries();
                if (entries3 != null) {
                    int i3 = i2;
                    for (Object obj4 : entries3) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Entries entries4 = (Entries) obj4;
                        Long timestamp = entries4.getTimestamp();
                        try {
                            try {
                                date3 = new Date(timestamp != null ? timestamp.longValue() * ((long) 1000) : 0L);
                            } catch (Exception unused) {
                                date3 = null;
                            }
                        } catch (Exception unused2) {
                            iIncrementAndGet = iIncrementAndGet;
                        }
                        if (date3 == null) {
                            iIncrementAndGet = iIncrementAndGet;
                            z4 = z5 ? 1 : 0;
                        } else {
                            if (date == null || date3.compareTo(date) < 0) {
                                date = date3;
                            }
                            ChatMessageContent body6 = entries4.getBody();
                            String content = body6 != null ? body6.getContent() : null;
                            if (i3 != 0 || content == null) {
                                z4 = z5 ? 1 : 0;
                                date4 = date3;
                            } else {
                                int iA = TimeUtil.a(date3, new Date());
                                if (iA != 0) {
                                    if (iA != z5) {
                                        Date date5 = new Date();
                                        Intrinsics.checkNotNullParameter(date5, "now");
                                        Intrinsics.checkNotNullParameter(date3, "target");
                                        Calendar calendar = Calendar.getInstance();
                                        calendar.setTime(date3);
                                        int i5 = calendar.get(z5 ? 1 : 0);
                                        calendar.setTime(date5);
                                        String str2 = i5 < calendar.get(z5 ? 1 : 0) ? "MMMM dd, yyyy" : "MMMM dd";
                                        Locale localeA = LocaleUtil.a(chatHistoryManager.a);
                                        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(context)");
                                        string = new SimpleDateFormat(DateFormat.getBestDateTimePattern(localeA, str2), localeA).format(date3);
                                        Intrinsics.checkNotNullExpressionValue(string, "SimpleDateFormat(formatS…locale).format(timestamp)");
                                    } else {
                                        string = chatHistoryManager.a.getString(R.string.ujet_time_yesterday);
                                        str = "context.getString(R.string.ujet_time_yesterday)";
                                    }
                                    if (Intrinsics.areEqual(chatHistoryManager.j, string)) {
                                        z4 = z5 ? 1 : 0;
                                        date4 = date3;
                                        it = arrayList2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                            int localId = ((ChatMessage) next).getLocalId();
                                            num = chatHistoryManager.k;
                                            if (num != null && localId == num.intValue()) {
                                                break;
                                            }
                                        }
                                        chatMessage2 = (ChatMessage) next;
                                        if (chatMessage2 != null) {
                                            int i6 = iIncrementAndGet + 1;
                                            chatMessage2.setLocalId(i6);
                                            chatHistoryManager.k = Integer.valueOf(i6);
                                            chatMessage2.setTimestamp(date);
                                            Unit unit = Unit.INSTANCE;
                                            i = i6;
                                        }
                                    } else {
                                        int i7 = iIncrementAndGet + 1;
                                        String strValueOf2 = String.valueOf(i7);
                                        z4 = z5 ? 1 : 0;
                                        date4 = date3;
                                        DividerMarkerChatMessage dividerMarkerChatMessage = new DividerMarkerChatMessage(i7, strValueOf2, date4, string, i7);
                                        arrayList2.add(dividerMarkerChatMessage);
                                        chatHistoryManager.k = Integer.valueOf(dividerMarkerChatMessage.getLocalId());
                                        chatHistoryManager.j = string;
                                        i = i7;
                                    }
                                    iIncrementAndGet = i + (z4 ? 1 : 0);
                                    role = entries4.getRole();
                                    if (role != null) {
                                        if (Intrinsics.areEqual(role, "end_user")) {
                                            strValueOf = role;
                                        } else {
                                            strValueOf = String.valueOf(iIncrementAndGet);
                                        }
                                        if (Intrinsics.areEqual(role, "end_user")) {
                                            body2 = entries4.getBody();
                                            if (body2 != null) {
                                                type = body2.getType();
                                            } else {
                                                type = null;
                                            }
                                            if (Intrinsics.areEqual(type, "photo")) {
                                                String strValueOf3 = String.valueOf(iIncrementAndGet);
                                                String string3 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_photo);
                                                Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…tion_end_user_sent_photo)");
                                                notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf3, date4, string3, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                            } else if (Intrinsics.areEqual(type, "video")) {
                                                String strValueOf4 = String.valueOf(iIncrementAndGet);
                                                String string4 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_video);
                                                Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…tion_end_user_sent_video)");
                                                notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf4, date4, string4, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                            } else {
                                                notificationMessage = null;
                                            }
                                            if (notificationMessage != null) {
                                                notificationMessage.setMessageStatus(ChatMessageStatus.Sent);
                                                arrayList2.add(notificationMessage);
                                            }
                                        } else {
                                            date4 = date4;
                                        }
                                        body = entries4.getBody();
                                        if (body != null || (chatMessageParser = chatHistoryManager.e) == null) {
                                            listA = null;
                                        } else {
                                            String strValueOf5 = String.valueOf(iIncrementAndGet);
                                            Date date6 = date4;
                                            UserData userData = entries4.getUserData();
                                            Intrinsics.checkNotNullParameter(strValueOf5, "sid");
                                            Intrinsics.checkNotNullParameter(body, MessagingConstants.ContentCard.UIKeys.CONTENT);
                                            Intrinsics.checkNotNullParameter(role, "senderIdentity");
                                            Intrinsics.checkNotNullParameter(date6, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
                                            Intrinsics.checkNotNullParameter(strValueOf, "endUserIdentity");
                                            chatMessageParser.k = true;
                                            listA = chatMessageParser.a(strValueOf5, body, role, date6, iIncrementAndGet, strValueOf, userData);
                                        }
                                        if (listA != null || (listFilterNotNull = CollectionsKt.filterNotNull(listA)) == null) {
                                            z4 = true;
                                        } else {
                                            int i8 = 0;
                                            for (Object obj5 : listFilterNotNull) {
                                                int i9 = i8 + 1;
                                                if (i8 < 0) {
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                ChatMessage chatMessage3 = (ChatMessage) obj5;
                                                if (chatMessage3 instanceof HumanAgentChatMessage) {
                                                    String message = ((HumanAgentChatMessage) chatMessage3).getMessage();
                                                    if (message != null && !Intrinsics.areEqual(message, "") && !Intrinsics.areEqual(message, "null")) {
                                                        if (i8 > 0) {
                                                            iIncrementAndGet++;
                                                            chatMessage3.setLocalId(iIncrementAndGet);
                                                        }
                                                        chatMessage3.setMessageStatus(ChatMessageStatus.Sent);
                                                        arrayList2.add(chatMessage3);
                                                    }
                                                } else {
                                                    if (chatMessage3 instanceof VirtualAgentChatMessage) {
                                                        String message2 = ((VirtualAgentChatMessage) chatMessage3).getMessage();
                                                        if (message2 == null || Intrinsics.areEqual(message2, "") || Intrinsics.areEqual(message2, "null")) {
                                                        }
                                                    } else {
                                                        if (chatMessage3 instanceof WebFormChatMessage) {
                                                            WebFormChatMessage webFormChatMessage = (WebFormChatMessage) chatMessage3;
                                                            webFormChatMessage.getWebForm().setCompleted(true);
                                                            if (arrayList != null && arrayList.contains(webFormChatMessage.getWebForm().getSmartActionId())) {
                                                                WebForm webForm = webFormChatMessage.getWebForm();
                                                                String string5 = chatHistoryManager.a.getString(R.string.ujet_chat_form_status_completed);
                                                                Intrinsics.checkNotNullExpressionValue(string5, "context.getString(R.stri…at_form_status_completed)");
                                                                webForm.setStatus(string5);
                                                            }
                                                        }
                                                        if (i8 > 0) {
                                                            iIncrementAndGet++;
                                                            chatMessage3.setLocalId(iIncrementAndGet);
                                                        }
                                                        chatMessage3.setMessageStatus(ChatMessageStatus.Sent);
                                                        arrayList2.add(chatMessage3);
                                                    }
                                                    if (i8 > 0) {
                                                        iIncrementAndGet++;
                                                        chatMessage3.setLocalId(iIncrementAndGet);
                                                    }
                                                    chatMessage3.setMessageStatus(ChatMessageStatus.Sent);
                                                    arrayList2.add(chatMessage3);
                                                }
                                                i8 = i9;
                                            }
                                            z4 = true;
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    chatHistoryManager.l = z5;
                                    string = chatHistoryManager.a.getString(R.string.ujet_time_today);
                                    str = "{\n                isToda…time_today)\n            }";
                                }
                                Intrinsics.checkNotNullExpressionValue(string, str);
                                if (Intrinsics.areEqual(chatHistoryManager.j, string)) {
                                    int i10 = iIncrementAndGet + 1;
                                    String strValueOf6 = String.valueOf(i10);
                                    z4 = z5 ? 1 : 0;
                                    date4 = date3;
                                    DividerMarkerChatMessage dividerMarkerChatMessage2 = new DividerMarkerChatMessage(i10, strValueOf6, date4, string, i10);
                                    arrayList2.add(dividerMarkerChatMessage2);
                                    chatHistoryManager.k = Integer.valueOf(dividerMarkerChatMessage2.getLocalId());
                                    chatHistoryManager.j = string;
                                    i = i10;
                                } else {
                                    z4 = z5 ? 1 : 0;
                                    date4 = date3;
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                        int localId2 = ((ChatMessage) next).getLocalId();
                                        num = chatHistoryManager.k;
                                        if (num != null) {
                                            break;
                                            break;
                                        }
                                    }
                                    chatMessage2 = (ChatMessage) next;
                                    if (chatMessage2 != null) {
                                        int i11 = iIncrementAndGet + 1;
                                        chatMessage2.setLocalId(i11);
                                        chatHistoryManager.k = Integer.valueOf(i11);
                                        chatMessage2.setTimestamp(date);
                                        Unit unit3 = Unit.INSTANCE;
                                        i = i11;
                                    }
                                }
                                iIncrementAndGet = i + (z4 ? 1 : 0);
                                role = entries4.getRole();
                                if (role != null) {
                                    if (Intrinsics.areEqual(role, "end_user")) {
                                        strValueOf = role;
                                    } else {
                                        strValueOf = String.valueOf(iIncrementAndGet);
                                    }
                                    if (Intrinsics.areEqual(role, "end_user")) {
                                        body2 = entries4.getBody();
                                        if (body2 != null) {
                                            type = body2.getType();
                                        } else {
                                            type = null;
                                        }
                                        if (Intrinsics.areEqual(type, "photo")) {
                                            String strValueOf7 = String.valueOf(iIncrementAndGet);
                                            String string6 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_photo);
                                            Intrinsics.checkNotNullExpressionValue(string6, "context.getString(R.stri…tion_end_user_sent_photo)");
                                            notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf7, date4, string6, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                        } else if (Intrinsics.areEqual(type, "video")) {
                                            String strValueOf8 = String.valueOf(iIncrementAndGet);
                                            String string7 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_video);
                                            Intrinsics.checkNotNullExpressionValue(string7, "context.getString(R.stri…tion_end_user_sent_video)");
                                            notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf8, date4, string7, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                        } else {
                                            notificationMessage = null;
                                        }
                                        if (notificationMessage != null) {
                                            notificationMessage.setMessageStatus(ChatMessageStatus.Sent);
                                            arrayList2.add(notificationMessage);
                                        }
                                    } else {
                                        date4 = date4;
                                    }
                                    body = entries4.getBody();
                                    if (body != null) {
                                        listA = null;
                                    } else {
                                        listA = null;
                                    }
                                    if (listA != null) {
                                        z4 = true;
                                    } else {
                                        z4 = true;
                                    }
                                }
                            }
                            i = iIncrementAndGet;
                            iIncrementAndGet = i + (z4 ? 1 : 0);
                            role = entries4.getRole();
                            if (role != null) {
                                if (Intrinsics.areEqual(role, "end_user")) {
                                    strValueOf = role;
                                } else {
                                    strValueOf = String.valueOf(iIncrementAndGet);
                                }
                                if (Intrinsics.areEqual(role, "end_user")) {
                                    body2 = entries4.getBody();
                                    if (body2 != null) {
                                        type = body2.getType();
                                    } else {
                                        type = null;
                                    }
                                    if (Intrinsics.areEqual(type, "photo")) {
                                        String strValueOf9 = String.valueOf(iIncrementAndGet);
                                        String string8 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_photo);
                                        Intrinsics.checkNotNullExpressionValue(string8, "context.getString(R.stri…tion_end_user_sent_photo)");
                                        notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf9, date4, string8, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                    } else if (Intrinsics.areEqual(type, "video")) {
                                        String strValueOf10 = String.valueOf(iIncrementAndGet);
                                        String string9 = chatHistoryManager.a.getString(R.string.ujet_chat_notification_end_user_sent_video);
                                        Intrinsics.checkNotNullExpressionValue(string9, "context.getString(R.stri…tion_end_user_sent_video)");
                                        notificationMessage = new NotificationMessage(iIncrementAndGet, strValueOf10, date4, string9, String.valueOf(iIncrementAndGet), iIncrementAndGet, false, 64, null);
                                    } else {
                                        notificationMessage = null;
                                    }
                                    if (notificationMessage != null) {
                                        notificationMessage.setMessageStatus(ChatMessageStatus.Sent);
                                        arrayList2.add(notificationMessage);
                                    }
                                } else {
                                    date4 = date4;
                                }
                                body = entries4.getBody();
                                if (body != null) {
                                    listA = null;
                                } else {
                                    listA = null;
                                }
                                if (listA != null) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                            }
                        }
                        i3 = i4;
                        z5 = z4;
                    }
                    Object[] objArr = z5 ? 1 : 0;
                    Unit unit4 = Unit.INSTANCE;
                    i2 = 0;
                }
            }
            z2 = z5 ? 1 : 0;
            Unit unit5 = Unit.INSTANCE;
        } else {
            z2 = true;
            date = null;
        }
        String string10 = chatHistoryManager.a.getString(R.string.ujet_time_today);
        Intrinsics.checkNotNullExpressionValue(string10, "context.getString(R.string.ujet_time_today)");
        if (z && !arrayList2.isEmpty() && !chatHistoryManager.l && !Intrinsics.areEqual(chatHistoryManager.j, string10)) {
            int i12 = iIncrementAndGet + 1;
            ChatMessage chatMessage4 = chatHistoryManager.g;
            if (chatMessage4 == null || (date2 = chatMessage4.getTimestamp()) == null) {
                date2 = new Date();
            }
            Intrinsics.checkNotNullParameter(date2, "date");
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date2);
            calendar2.add(13, -30);
            Date time = calendar2.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "cal.time");
            DividerMarkerChatMessage dividerMarkerChatMessage3 = new DividerMarkerChatMessage(i12, String.valueOf(i12), time, string10, i12);
            arrayList2.add(dividerMarkerChatMessage3);
            chatHistoryManager.k = Integer.valueOf(dividerMarkerChatMessage3.getLocalId());
            chatHistoryManager.j = string10;
            iIncrementAndGet = i12;
        } else if (date != null) {
            Intrinsics.checkNotNullParameter(date, "date");
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(date);
            calendar3.add(13, -30);
            Date time2 = calendar3.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "cal.time");
            int i13 = iIncrementAndGet + 1;
            Integer num2 = chatHistoryManager.k;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                ChatMessageManager chatMessageManager = chatHistoryManager.c;
                if (chatMessageManager != null) {
                    Intrinsics.checkNotNullParameter(time2, "currentMessageDate");
                    Iterator it3 = chatMessageManager.a.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next2 = it3.next();
                        if (((ChatMessage) next2).getLocalId() == iIntValue) {
                            obj = next2;
                            break;
                        }
                    }
                    ChatMessage chatMessage5 = (ChatMessage) obj;
                    if (chatMessage5 != null) {
                        chatMessage5.setLocalId(i13);
                        chatMessage5.setTimestamp(time2);
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                } else {
                    boolValueOf = null;
                }
                zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                chatHistoryManager.k = Integer.valueOf(i13);
                iIncrementAndGet = i13;
            }
            Unit unit6 = Unit.INSTANCE;
        }
        chatHistoryManager.d.a.set(iIncrementAndGet);
        ChatMessageManager chatMessageManager2 = chatHistoryManager.c;
        if (chatMessageManager2 != null) {
            chatMessageManager2.a(arrayList2);
        }
        if (!z || (chatMessage = chatHistoryManager.g) == null) {
            return;
        }
        int iIncrementAndGet2 = chatHistoryManager.d.a.incrementAndGet();
        chatMessage.setLocalId(iIncrementAndGet2);
        chatMessage.setSid(String.valueOf(iIncrementAndGet2));
        chatMessage.setMessageIndex(Long.valueOf(iIncrementAndGet2));
        chatMessage.assignSubIndex(iIncrementAndGet2);
        ChatHistoryListener chatHistoryListener = chatHistoryManager.h;
        if (chatHistoryListener != null) {
            chatHistoryListener.a(chatMessage);
        }
    }
}
