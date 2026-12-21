package com.disney.wdpro.commons.deeplink;

import android.content.Context;
import android.net.Uri;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.R$string;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DeepLinkUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "context", "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "Landroid/net/Uri;", "addDeepLinkSchema", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "android-ref-commons_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@JvmName(name = "DeepLinkUtils")
public final class DeepLinkUtils {
    public static final Uri addDeepLinkSchema(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        Uri uri = Uri.parse(str);
        if (!uri.isAbsolute()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s://%s", Arrays.copyOf(new Object[]{context.getString(R$string.deeplink_schema), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            uri = Uri.parse(str2);
        }
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url).run {\n       …)\n            }\n        }");
        return uri;
    }
}
