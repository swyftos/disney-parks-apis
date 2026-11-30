package com.disney.wdpro.queueit;

import android.net.Uri;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class p {
    public static Uri a(Uri uri, String str) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        if (!encodedQuery.contains("userId=")) {
            encodedQuery = "userId=" + str + "&" + encodedQuery;
        }
        return Uri.parse(new HttpUrl.Builder().scheme(uri.getScheme()).host(uri.getHost()).encodedPath(uri.getPath()).encodedQuery(encodedQuery).build().url().toString());
    }

    public static Uri b(String str, String str2) {
        try {
            return a(Uri.parse(str), str2);
        } catch (Exception e) {
            e.printStackTrace();
            return Uri.parse(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public static boolean c(Uri uri, String str) {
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
            sb.append("&");
            sb.append(str2);
            z = query.contains(sb.toString());
        }
        return !z;
    }

    public static boolean d(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return c(Uri.parse(str), str2);
    }
}
