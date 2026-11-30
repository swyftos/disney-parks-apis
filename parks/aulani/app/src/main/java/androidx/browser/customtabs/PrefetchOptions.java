package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class PrefetchOptions {
    private static final String KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN";
    private static final String KEY_SOURCE_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_SOURCE_ORIGIN";
    public final boolean requiresAnonymousIpWhenCrossOrigin;
    public final Uri sourceOrigin;

    public static final class Builder {
        private boolean mRequiresAnonymousIpWhenCrossOrigin;
        private Uri mSourceOrigin;

        public Builder() {
        }

        public Builder setRequiresAnonymousIpWhenCrossOrigin(boolean r1) {
            this.mRequiresAnonymousIpWhenCrossOrigin = r1;
            return this;
        }

        public Builder setSourceOrigin(Uri r1) {
            this.mSourceOrigin = r1;
            return this;
        }

        public PrefetchOptions build() {
            return new PrefetchOptions(this.mRequiresAnonymousIpWhenCrossOrigin, this.mSourceOrigin);
        }
    }

    PrefetchOptions(boolean r1, Uri r2) {
        this.requiresAnonymousIpWhenCrossOrigin = r1;
        this.sourceOrigin = r2;
    }

    Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN, this.requiresAnonymousIpWhenCrossOrigin);
        Uri r3 = this.sourceOrigin;
        if (r3 == null) goto L5;
        r0.putParcelable(KEY_SOURCE_ORIGIN, r3);
    L5:
        return r0;
    }

    static PrefetchOptions fromBundle(Bundle r3) {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        Uri r0 = (Uri) Api33Impl.getParcelable(r3, KEY_SOURCE_ORIGIN, Uri.class);
    L7:
        return new PrefetchOptions(r3.getBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN), r0);
    L5:
        r0 = (Uri) r3.getParcelable(KEY_SOURCE_ORIGIN);
        goto L7
    }
}
