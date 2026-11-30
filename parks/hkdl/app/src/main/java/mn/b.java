package mn;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmn/b;", "", "<init>", "()V", "", "string", "lastChar", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "url", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)Z", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringUtils.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/StringUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,72:1\n295#2,2:73\n29#3:75\n*S KotlinDebug\n*F\n+ 1 StringUtils.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/StringUtils\n*L\n29#1:73,2\n69#1:75\n*E\n"})
public final class b {
    public static final b INSTANCE = new b();

    private b() {
    }

    @JvmStatic
    public static final String a(String url) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            String host = uri.getHost();
            if (host != null) {
                Regex regex = new Regex("^[a-zA-Z]{2}-[a-zA-Z]{2}$");
                List<String> pathSegments = uri.getPathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                Iterator<T> it = pathSegments.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    str = (String) next;
                    Intrinsics.checkNotNull(str);
                } while (regex.matches(str));
                String str2 = (String) next;
                if (str2 == null) {
                    return host;
                }
                return host + "/" + str2;
            }
        } catch (Exception unused) {
        }
        return url;
    }

    @JvmStatic
    public static final String b(String string, String lastChar) {
        Intrinsics.checkNotNullParameter(lastChar, "lastChar");
        if (string == null) {
            return null;
        }
        if (!StringsKt.endsWith$default(string, lastChar, false, 2, (Object) null)) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmStatic
    public static final boolean c(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Pattern.compile("^(dlr|mdx)://(\\w+)").matcher(url).find();
    }
}
