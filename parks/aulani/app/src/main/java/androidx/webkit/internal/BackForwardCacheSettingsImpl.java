package androidx.webkit.internal;

import androidx.webkit.BackForwardCacheSettings;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewBackForwardCacheSettingsBoundaryInterface;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class BackForwardCacheSettingsImpl implements WebViewBackForwardCacheSettingsBoundaryInterface {
    BackForwardCacheSettings mSettings;

    public BackForwardCacheSettingsImpl(BackForwardCacheSettings backForwardCacheSettings) {
        this.mSettings = backForwardCacheSettings;
    }

    public int getTimeoutInSeconds() {
        return (int) this.mSettings.getTimeoutSeconds();
    }

    public int getMaxPagesInCache() {
        return this.mSettings.getMaxPagesInCache();
    }

    public Object getOrCreatePeer(Callable<Object> callable) {
        return this.mSettings;
    }
}
