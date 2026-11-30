package f20;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lf20/a;", "", "<init>", "()V", "Ljava/net/URL;", "url", "", "", "pathSubstrings", "", "b", "(Ljava/net/URL;Ljava/lang/Iterable;)Z", "", "DEFAULT_UNIQUE_HEADERS_APP_ID_EXCLUDED_PATH_SUBSTRINGS", "Ljava/util/List;", "a", "()Ljava/util/List;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUniqueHeadersExcludedUrlPaths.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UniqueHeadersExcludedUrlPaths.kt\ncom/disney/wdpro/park/httpclient/UniqueHeadersExcludedUrlPaths\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1761#2,3:25\n*S KotlinDebug\n*F\n+ 1 UniqueHeadersExcludedUrlPaths.kt\ncom/disney/wdpro/park/httpclient/UniqueHeadersExcludedUrlPaths\n*L\n21#1:25,3\n*E\n"})
public final class a {
    public static final a INSTANCE = new a();
    private static final List<String> DEFAULT_UNIQUE_HEADERS_APP_ID_EXCLUDED_PATH_SUBSTRINGS = CollectionsKt.listOf("/discovery-svc/");
    public static final int $stable = 8;

    private a() {
    }

    public final List<String> a() {
        return DEFAULT_UNIQUE_HEADERS_APP_ID_EXCLUDED_PATH_SUBSTRINGS;
    }

    public final boolean b(URL url, Iterable<String> pathSubstrings) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(pathSubstrings, "pathSubstrings");
        String path = url.getPath();
        if (path == null) {
            return false;
        }
        if ((pathSubstrings instanceof Collection) && ((Collection) pathSubstrings).isEmpty()) {
            return false;
        }
        Iterator<String> it = pathSubstrings.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default(path, it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
