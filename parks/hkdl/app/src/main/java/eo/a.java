package eo;

import android.content.Context;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Leo/a;", "", "<init>", "()V", "", UXProxyConstants.FlowControl.PARAMS_KEY, "", "a", "(Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "applicationContext", "b", "(Landroid/content/Context;)Ljava/lang/String;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final a INSTANCE = new a();

    private a() {
    }

    public final Map<String, String> a(String params) {
        HashMap map = null;
        if (params != null) {
            if (params.length() == 0) {
                return null;
            }
            map = new HashMap();
            Iterator it = new Regex("&").split(params, 0).iterator();
            while (it.hasNext()) {
                List listSplit = new Regex("=").split((String) it.next(), 0);
                map.put(listSplit.get(0), listSplit.get(1));
            }
        }
        return map;
    }

    public final String b(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return applicationContext.getPackageName() + ".universalcheckoutprovider";
    }
}
