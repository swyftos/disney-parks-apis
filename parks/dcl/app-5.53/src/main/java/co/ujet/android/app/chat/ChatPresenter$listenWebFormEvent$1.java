package co.ujet.android.app.chat;

import co.ujet.android.R;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.logger.Logger;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/app/chat/ChatPresenter$listenWebFormEvent$1", "Ljava/util/TimerTask;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatPresenter$listenWebFormEvent$1 extends TimerTask {
    public final /* synthetic */ Ref.BooleanRef a;
    public final /* synthetic */ ChatPresenter b;

    public ChatPresenter$listenWebFormEvent$1(Ref.BooleanRef booleanRef, ChatPresenter chatPresenter) {
        this.a = booleanRef;
        this.b = chatPresenter;
    }

    public static final void a(ChatPresenter chatPresenter) {
        Intrinsics.checkNotNullParameter(chatPresenter, "this$0");
        chatPresenter.a.m(R.string.ujet_chat_form_time_out_message);
        Logger.c("web form error: timed out", new Object[0]);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.element = true;
        this.b.getClass();
        final ChatPresenter chatPresenter = this.b;
        MainLooper.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatPresenter$listenWebFormEvent$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatPresenter$listenWebFormEvent$1.a(chatPresenter);
            }
        });
        ChatPresenter chatPresenter2 = this.b;
        chatPresenter2.l = null;
        chatPresenter2.s = false;
    }
}
