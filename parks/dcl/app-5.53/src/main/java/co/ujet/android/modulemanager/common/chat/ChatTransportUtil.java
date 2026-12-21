package co.ujet.android.modulemanager.common.chat;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatTransportUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00040\n¨\u0006\r"}, d2 = {"Lco/ujet/android/modulemanager/common/chat/ChatTransportUtil;", "", "()V", "handleTaskVaMessage", "", "fetcher", "Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;", "messageId", "", "onSuccess", "Lkotlin/Function1;", "", "onFailure", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChatTransportUtil {
    public static final ChatTransportUtil INSTANCE = new ChatTransportUtil();

    private ChatTransportUtil() {
    }

    public final void handleTaskVaMessage(TaskVaMessageFetcher fetcher, int messageId, final Function1<? super String, Unit> onSuccess, final Function1<? super String, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        fetcher.fetch(messageId, new Function1<String, Unit>() { // from class: co.ujet.android.modulemanager.common.chat.ChatTransportUtil.handleTaskVaMessage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "body");
                try {
                    String string = new JSONObject(str).getString(MessagingConstants.ContentCard.UIKeys.CONTENT);
                    Function1<String, Unit> function1 = onSuccess;
                    Intrinsics.checkNotNullExpressionValue(string, MessagingConstants.ContentCard.UIKeys.CONTENT);
                    function1.invoke(string);
                } catch (Exception e) {
                    onFailure.invoke(ExceptionsKt.stackTraceToString(e));
                }
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.modulemanager.common.chat.ChatTransportUtil.handleTaskVaMessage.2
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m254invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m254invoke();
                return Unit.INSTANCE;
            }
        });
    }
}
