package com.go.disney.disneycruise.deeplink.config;

import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "deepLinkProviderComposite", "", "campaignPrefix", "<init>", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "Ljava/lang/String;", "getCampaignPrefix", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DeepLinkConfig implements DeepLinkNavigationProvider {
    private final String campaignPrefix;
    private final DeepLinkNavigationProvider deepLinkProviderComposite;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepLinkConfig)) {
            return false;
        }
        DeepLinkConfig deepLinkConfig = (DeepLinkConfig) other;
        return Intrinsics.areEqual(this.deepLinkProviderComposite, deepLinkConfig.deepLinkProviderComposite) && Intrinsics.areEqual(this.campaignPrefix, deepLinkConfig.campaignPrefix);
    }

    public int hashCode() {
        return (this.deepLinkProviderComposite.hashCode() * 31) + this.campaignPrefix.hashCode();
    }

    public String toString() {
        return "DeepLinkConfig(deepLinkProviderComposite=" + this.deepLinkProviderComposite + ", campaignPrefix=" + this.campaignPrefix + ')';
    }

    public DeepLinkConfig(DeepLinkNavigationProvider deepLinkNavigationProvider, String str) {
        Intrinsics.checkNotNullParameter(deepLinkNavigationProvider, "deepLinkProviderComposite");
        Intrinsics.checkNotNullParameter(str, "campaignPrefix");
        this.deepLinkProviderComposite = deepLinkNavigationProvider;
        this.campaignPrefix = str;
    }

    public /* synthetic */ DeepLinkConfig(DeepLinkNavigationProvider deepLinkNavigationProvider, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(deepLinkNavigationProvider, (i & 2) != 0 ? "" : str);
    }

    @Override // com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider
    public IntentNavigationEntry getNavigationEntry(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.deepLinkProviderComposite.getNavigationEntry(uri);
    }
}
