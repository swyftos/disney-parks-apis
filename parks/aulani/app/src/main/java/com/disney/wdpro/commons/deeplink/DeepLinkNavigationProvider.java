package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "uri", "Landroid/net/Uri;", "getNavigationEntryForHostOnly", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface DeepLinkNavigationProvider {
    NavigationEntry<?> getNavigationEntry(Uri uri);

    NavigationEntry<?> getNavigationEntryForHostOnly(Uri uri);

    /* JADX INFO: compiled from: DeepLinkNavigationProvider.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static NavigationEntry<?> getNavigationEntryForHostOnly(DeepLinkNavigationProvider deepLinkNavigationProvider, Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return deepLinkNavigationProvider.getNavigationEntry(uri);
        }
    }
}
