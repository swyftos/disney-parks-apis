package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkProviderComposite.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkProviderComposite;", "Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "providers", "", "(Ljava/util/List;)V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "uri", "Landroid/net/Uri;", "getNavigationEntryForHostOnly", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeepLinkProviderComposite implements DeepLinkNavigationProvider {
    private final List<DeepLinkNavigationProvider> providers;

    /* JADX WARN: Multi-variable type inference failed */
    public DeepLinkProviderComposite(List<? extends DeepLinkNavigationProvider> list) {
        Intrinsics.checkNotNullParameter(list, "providers");
        this.providers = list;
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntry(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            NavigationEntry<?> navigationEntry = ((DeepLinkNavigationProvider) it.next()).getNavigationEntry(uri);
            if (navigationEntry != null) {
                return navigationEntry;
            }
        }
        return getNavigationEntryForHostOnly(uri);
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntryForHostOnly(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            NavigationEntry<?> navigationEntryForHostOnly = ((DeepLinkNavigationProvider) it.next()).getNavigationEntryForHostOnly(uri);
            if (navigationEntryForHostOnly != null) {
                return navigationEntryForHostOnly;
            }
        }
        return null;
    }
}
