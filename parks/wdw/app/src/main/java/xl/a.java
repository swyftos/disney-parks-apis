package xl;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import androidx.fragment.app.n0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.android.mdx.views.c;
import com.disney.wdpro.android.mdx.views.f;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.commons.utils.m;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class a {
    public static final String TAG_ALERT_DIALOG = "alert_dialog";
    public static final String TAG_CONFIRM_DIALOG = "confirm_dialog";
    public static final String TAG_CONFIRM_TWO_BUTTON_DIALOG = "confirmtwobutton_dialog";
    private k analyticsHelper;
    private Context context;
    private FragmentManager fragmentManager;
    private f.a progressDialogManager;

    @Inject
    public a(FragmentManager fragmentManager, Context context, f.a aVar, k kVar) {
        this.fragmentManager = fragmentManager;
        this.context = context;
        this.progressDialogManager = aVar;
        this.analyticsHelper = kVar;
    }

    public void a() {
        this.progressDialogManager.a();
    }

    public void b(int i, int i2) {
        c(m.a(this.context.getString(i)), m.a(this.context.getString(i2)));
    }

    public void c(String str, String str2) {
        Map mapR = this.analyticsHelper.r();
        mapR.put("alert.title", str);
        mapR.put(AnalyticsContextDataConstants.ALERT_MESSAGE_KEY, str2);
        this.analyticsHelper.b("User Alert", mapR);
    }

    public l d(l lVar) {
        n0 n0VarR = this.fragmentManager.r();
        n0VarR.f(lVar, TAG_ALERT_DIALOG);
        n0VarR.l();
        return lVar;
    }

    public l e(int i, int i2) {
        return f(m.a(this.context.getString(i)), m.a(this.context.getString(i2)), null);
    }

    public l f(String str, String str2, c.a aVar) {
        c cVarQ0 = c.q0(str, str2, aVar);
        n0 n0VarR = this.fragmentManager.r();
        n0VarR.f(cVarQ0, TAG_CONFIRM_DIALOG);
        n0VarR.l();
        return cVarQ0;
    }

    public void g() {
        e(vk.k.common_error_title, vk.k.common_error_message);
        b(vk.k.common_error_title, vk.k.common_error_message);
    }

    public void h() {
        this.progressDialogManager.b(this.fragmentManager);
    }
}
