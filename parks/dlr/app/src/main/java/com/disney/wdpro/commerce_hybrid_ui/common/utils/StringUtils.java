package com.disney.wdpro.commerce_hybrid_ui.common.utils;

import android.net.Uri;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.google.common.base.y;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u001e\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/utils/StringUtils;", "", "<init>", "()V", "getStringWithoutLastCharacter", "", "string", "lastChar", "getHostAndBasePath", "url", "getHostAndFirstPath", "isDeepLinkValid", "", "addBaseUrlToLink", "link", "webBaseUrl", "getFinderPathUri", "Landroid/net/Uri;", "storeId", "facilityId", "entityType", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringUtils.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/StringUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,72:1\n295#2,2:73\n29#3:75\n*S KotlinDebug\n*F\n+ 1 StringUtils.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/StringUtils\n*L\n29#1:73,2\n69#1:75\n*E\n"})
public final class StringUtils {

    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();

    private StringUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String addBaseUrlToLink(@Nullable String link, @Nullable String webBaseUrl) {
        if (y.b(link)) {
            return link;
        }
        Intrinsics.checkNotNull(link);
        if (StringsKt.startsWith$default(link, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) || isDeepLinkValid(link)) {
            return link;
        }
        return webBaseUrl + link;
    }

    @JvmStatic
    @Nullable
    public static final Uri getFinderPathUri(@NotNull String storeId, @Nullable String facilityId, @Nullable String entityType) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        String str = String.format(CommerceHybridConstants.FINDER_DETAIL_DEEP_LINK, storeId, facilityId, entityType);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Uri.parse(str);
    }

    @JvmStatic
    @NotNull
    public static final String getHostAndBasePath(@NotNull String url) {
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
                return host + CommerceHybridConstants.TRAILING_SLASH + str2;
            }
        } catch (Exception unused) {
        }
        return url;
    }

    @JvmStatic
    @NotNull
    public static final String getHostAndFirstPath(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Matcher matcher = Pattern.compile("^(.*)?://([^/]+)/([^/?]+).*$").matcher(url);
        if (!matcher.find()) {
            return url;
        }
        return matcher.group(2) + CommerceHybridConstants.TRAILING_SLASH + matcher.group(3);
    }

    @JvmStatic
    @Nullable
    public static final String getStringWithoutLastCharacter(@Nullable String string, @NotNull String lastChar) {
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
    public static final boolean isDeepLinkValid(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Pattern.compile("^(dlr|mdx)://(\\w+)").matcher(url).find();
    }
}
