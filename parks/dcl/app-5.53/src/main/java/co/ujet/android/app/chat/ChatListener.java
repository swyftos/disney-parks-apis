package co.ujet.android.app.chat;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface ChatListener {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void a();

    void a(int i);

    void a(int i, String str);

    void a(TransferState transferState);

    void a(Chat chat);

    void a(Chat chat, Agent agent);

    void a(VirtualAgentSettings virtualAgentSettings, Chat chat);

    void a(String str);

    void a(boolean z, boolean z2);

    void a(ChatMessage... chatMessageArr);

    void b();

    void b(Chat chat);

    void b(Chat chat, Agent agent);

    void b(String str);

    FragmentManager c();

    void c(Chat chat);

    void c(Chat chat, Agent agent);

    void c(String str);

    void c(boolean z);

    CoBrowseUI d();

    void d(Chat chat, Agent agent);

    void e();

    View f();

    void g();

    void h();

    void i();

    void j();

    void k();

    void l();

    void s();

    void v();
}
