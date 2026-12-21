package co.ujet.android.app.call;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/CallListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface CallListener {
    void a(int i);

    void a(Call call);

    void a(Call call, Agent agent);

    void a(VirtualAgentSettings virtualAgentSettings, Call call);

    void a(String str);

    void a(String str, int i, String str2);

    void a(boolean z);

    void b(int i);

    void b(Call call);

    void b(Call call, Agent agent);

    void b(String str);

    void b(boolean z);

    FragmentManager c();

    void c(Call call);

    CoBrowseUI d();

    void d(Call call);

    void e(Call call);

    View f();

    void f(Call call);

    void g();

    void g(Call call);

    void h();

    void h(Call call);

    void i();

    void i(Call call);

    void j();

    void j(Call call);

    void k();

    void k(Call call);

    void l(Call call);
}
