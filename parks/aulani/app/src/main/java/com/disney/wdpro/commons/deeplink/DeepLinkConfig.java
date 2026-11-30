package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0001HÂ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\u0016\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkConfig;", "Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "deepLinkProviderComposite", "(Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;)V", "component1", "copy", "equals", "", "other", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "uri", "Landroid/net/Uri;", "hashCode", "", "toString", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DeepLinkConfig implements DeepLinkNavigationProvider {
    private final DeepLinkNavigationProvider deepLinkProviderComposite;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final DeepLinkNavigationProvider getDeepLinkProviderComposite() {
        return this.deepLinkProviderComposite;
    }

    public static /* synthetic */ DeepLinkConfig copy$default(DeepLinkConfig deepLinkConfig, DeepLinkNavigationProvider deepLinkNavigationProvider, int i, Object obj) {
        if ((i & 1) != 0) {
            deepLinkNavigationProvider = deepLinkConfig.deepLinkProviderComposite;
        }
        return deepLinkConfig.copy(deepLinkNavigationProvider);
    }

    public final DeepLinkConfig copy(DeepLinkNavigationProvider deepLinkProviderComposite) {
        Intrinsics.checkNotNullParameter(deepLinkProviderComposite, "deepLinkProviderComposite");
        return new DeepLinkConfig(deepLinkProviderComposite);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeepLinkConfig) && Intrinsics.areEqual(this.deepLinkProviderComposite, ((DeepLinkConfig) other).deepLinkProviderComposite);
    }

    public int hashCode() {
        return this.deepLinkProviderComposite.hashCode();
    }

    public String toString() {
        return "DeepLinkConfig(deepLinkProviderComposite=" + this.deepLinkProviderComposite + ')';
    }

    public DeepLinkConfig(DeepLinkNavigationProvider deepLinkNavigationProvider) {
        Intrinsics.checkNotNullParameter(deepLinkNavigationProvider, "deepLinkProviderComposite");
        this.deepLinkProviderComposite = deepLinkNavigationProvider;
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntryForHostOnly(Uri uri) {
        return DeepLinkNavigationProvider.DefaultImpls.getNavigationEntryForHostOnly(this, uri);
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntry(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.deepLinkProviderComposite.getNavigationEntry(uri);
    }
}
