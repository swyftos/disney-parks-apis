package y30;

import android.net.Uri;
import com.disney.wdpro.service.utils.Constants;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class d {
    public static Uri a(Uri uri, String str) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        if (!encodedQuery.contains("userId=")) {
            encodedQuery = "userId=" + str + Constants.AMPERSAND + encodedQuery;
        }
        return Uri.parse(new HttpUrl.Builder().scheme(uri.getScheme()).host(uri.getHost()).encodedPath(uri.getPath()).encodedQuery(encodedQuery).build().url().toString());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public static boolean b(Uri uri, String str) {
        boolean z;
        if (uri == null) {
            return false;
        }
        String query = uri.getQuery();
        if (query == null) {
            query = "";
        }
        String str2 = String.format("userId=%s", str);
        if (!query.startsWith(str2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(Constants.AMPERSAND);
            sb.append(str2);
            z = query.contains(sb.toString());
        }
        return !z;
    }
}
