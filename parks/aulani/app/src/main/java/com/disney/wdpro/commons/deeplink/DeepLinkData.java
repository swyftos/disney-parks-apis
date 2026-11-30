package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkData.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkData;", "", "uri", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "getBundle", "()Landroid/os/Bundle;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DeepLinkData {
    private final Bundle bundle;
    private final Uri uri;

    public static /* synthetic */ DeepLinkData copy$default(DeepLinkData deepLinkData, Uri uri, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = deepLinkData.uri;
        }
        if ((i & 2) != 0) {
            bundle = deepLinkData.bundle;
        }
        return deepLinkData.copy(uri, bundle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bundle getBundle() {
        return this.bundle;
    }

    public final DeepLinkData copy(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new DeepLinkData(uri, bundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepLinkData)) {
            return false;
        }
        DeepLinkData deepLinkData = (DeepLinkData) other;
        return Intrinsics.areEqual(this.uri, deepLinkData.uri) && Intrinsics.areEqual(this.bundle, deepLinkData.bundle);
    }

    public int hashCode() {
        int iHashCode = this.uri.hashCode() * 31;
        Bundle bundle = this.bundle;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "DeepLinkData(uri=" + this.uri + ", bundle=" + this.bundle + ')';
    }

    public DeepLinkData(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.bundle = bundle;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final Uri getUri() {
        return this.uri;
    }
}
