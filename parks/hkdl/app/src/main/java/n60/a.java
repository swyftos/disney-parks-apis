package n60;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.commons.deeplink.o;
import com.google.common.collect.v0;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
public class a {
    private j analyticsHelper;
    private final Context context;
    private final Class<? extends Activity> entryPointActivity;

    @Inject
    public a(Context context, f fVar, j jVar) {
        this.context = context;
        this.analyticsHelper = jVar;
        this.entryPointActivity = fVar.a();
    }

    private void a(s60.b bVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(bVar.e()));
        intent.putExtra("push_notification_data", bVar);
        intent.addFlags(268566528);
        this.context.startActivity(intent);
    }

    private boolean b(s60.b bVar) {
        String strE = bVar.e();
        if (strE == null) {
            return false;
        }
        return Pattern.compile(this.context.getResources().getString(e.two_scheme_regex, this.context.getResources().getString(e.deeplink_schema), this.context.getResources().getString(e.push_notification_deeplink_schema))).matcher(strE).find();
    }

    private void d(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268566528);
        this.context.startActivity(intent);
    }

    public void c(s60.b bVar) {
        this.analyticsHelper.k("PushMessage", new Map.Entry[]{v0.k("alert.message", bVar.b())});
        if (b(bVar)) {
            a(bVar);
        } else {
            d(g0.a(this.context, o.FINDER.getLink()));
        }
    }
}
