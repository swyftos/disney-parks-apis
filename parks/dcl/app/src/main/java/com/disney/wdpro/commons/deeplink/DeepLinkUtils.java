package com.disney.wdpro.commons.deeplink;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.commons.R$string;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DeepLinkUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "context", "", "url", "Landroid/net/Uri;", "addDeepLinkSchema", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "android-ref-commons_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "DeepLinkUtils")
public final class DeepLinkUtils {
    public static final Uri addDeepLinkSchema(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        if (!uri.isAbsolute()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s://%s", Arrays.copyOf(new Object[]{context.getString(R$string.deeplink_schema), url}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            uri = Uri.parse(str);
        }
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url).run {\n       …)\n            }\n        }");
        return uri;
    }
}
