package co.ujet.android.commons.domain.chat.message;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: QuickReplyButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eBE\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012(\b\u0002\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007¢\u0006\u0002\u0010\bR1\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "", "title", "", "link", "eventParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getEventParams", "()Ljava/util/HashMap;", "getLink", "()Ljava/lang/String;", "getTitle", "Companion", "Lco/ujet/android/commons/domain/chat/message/DeflectToEDLButton;", "Lco/ujet/android/commons/domain/chat/message/DeflectToEmailButton;", "Lco/ujet/android/commons/domain/chat/message/DeflectToVirtualAgentButton;", "Lco/ujet/android/commons/domain/chat/message/EscalationButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyLinkButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyTextButton;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class QuickReplyButton {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HashMap<String, Object> eventParams;
    private final String link;
    private final String title;

    public /* synthetic */ QuickReplyButton(String str, String str2, HashMap map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }

    @JvmStatic
    public static final QuickReplyButton fromChatButtonMessage(ChatButtonMessage chatButtonMessage) {
        return INSTANCE.fromChatButtonMessage(chatButtonMessage);
    }

    private QuickReplyButton(String str, String str2, HashMap<String, Object> map) {
        this.title = str;
        this.link = str2;
        this.eventParams = map;
    }

    public /* synthetic */ QuickReplyButton(String str, String str2, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : map, null);
    }

    public final HashMap<String, Object> getEventParams() {
        return this.eventParams;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: compiled from: QuickReplyButton.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/QuickReplyButton$Companion;", "", "()V", "fromChatButtonMessage", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "chatButtonMessage", "Lco/ujet/android/commons/domain/chat/message/ChatButtonMessage;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuickReplyButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickReplyButton.kt\nco/ujet/android/commons/domain/chat/message/QuickReplyButton$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final QuickReplyButton fromChatButtonMessage(ChatButtonMessage chatButtonMessage) {
            String title;
            String link;
            String title2;
            String title3;
            Intrinsics.checkNotNullParameter(chatButtonMessage, "chatButtonMessage");
            String action = chatButtonMessage.getAction();
            if (action == null) {
                return null;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == -626212415) {
                if (!action.equals("quick_reply_link") || (title = chatButtonMessage.getTitle()) == null || (link = chatButtonMessage.getLink()) == null) {
                    return null;
                }
                return new QuickReplyLinkButton(title, link, chatButtonMessage.getEventParams());
            }
            if (iHashCode == -253695339) {
                if (action.equals("escalation") && (title2 = chatButtonMessage.getTitle()) != null) {
                    return new EscalationButton(title2);
                }
                return null;
            }
            if (iHashCode == 527873560 && action.equals("quick_reply") && (title3 = chatButtonMessage.getTitle()) != null) {
                return new QuickReplyTextButton(title3);
            }
            return null;
        }
    }
}
