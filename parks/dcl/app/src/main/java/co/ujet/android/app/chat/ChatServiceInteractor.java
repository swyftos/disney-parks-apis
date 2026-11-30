package co.ujet.android.app.chat;

import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatServiceInteractor;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface ChatServiceInteractor {
    void C(String str);

    boolean H(String str);

    void M();

    void O();

    boolean Q();

    void X();

    boolean a(SendableChatMessage sendableChatMessage);

    String d0();

    void h0();

    void j(int i);

    void t(String str);

    boolean t();

    void z(String str);
}
