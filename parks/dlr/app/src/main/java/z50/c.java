package z50;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.deeplink.q;
import com.google.common.collect.q1;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
public class c {
    private static final String ALERT_MESSAGE = "alert.message";
    private static final String ANALYTICS_ACTION_PUSH_MESSAGE = "PushMessage";
    private com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private final Class<? extends Activity> entryPointActivity;

    @Inject
    public c(Context context, i iVar, com.disney.wdpro.analytics.k kVar) {
        this.context = context;
        this.analyticsHelper = kVar;
        this.entryPointActivity = iVar.a();
    }

    private void a(com.disney.wdpro.ref_unify_messaging.model.b bVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(bVar.e()));
        intent.putExtra("push_notification_data", bVar);
        intent.addFlags(268566528);
        this.context.startActivity(intent);
    }

    private boolean b(com.disney.wdpro.ref_unify_messaging.model.b bVar) {
        String strE = bVar.e();
        if (strE == null) {
            return false;
        }
        return Pattern.compile(this.context.getResources().getString(g.two_scheme_regex, this.context.getResources().getString(g.deeplink_schema), this.context.getResources().getString(g.push_notification_deeplink_schema))).matcher(strE).find();
    }

    private void d(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268566528);
        this.context.startActivity(intent);
    }

    public void c(com.disney.wdpro.ref_unify_messaging.model.b bVar) {
        this.analyticsHelper.o(ANALYTICS_ACTION_PUSH_MESSAGE, new Map.Entry[]{q1.m("alert.message", bVar.b())});
        if (b(bVar)) {
            a(bVar);
        } else {
            d(o0.a(this.context, q.FINDER.getLink()));
        }
    }
}
