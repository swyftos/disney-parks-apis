package com.disney.wdpro.park.activities.hybrid;

import android.net.Uri;
import android.webkit.ValueCallback;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.FileChooserDelegable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0002\u0016\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/FileChooserDelegable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "pluginConfig", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "", "onShowFileChooser", "(Landroid/webkit/ValueCallback;)Z", "Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "fileChooserPluginListener", "Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "getFileChooserPluginListener", "()Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "a", "(Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;)V", "Companion", "b", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class FileChooserPlugin extends Plugin implements FileChooserDelegable {
    private b fileChooserPluginListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "", "onShowFileChooser", "(Landroid/webkit/ValueCallback;)Z", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        boolean onShowFileChooser(ValueCallback<Uri[]> filePathCallback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileChooserPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
    }

    public final void a(b bVar) {
        this.fileChooserPluginListener = bVar;
    }

    public String getId() {
        return "FileChooserPlugin";
    }

    public boolean onShowFileChooser(ValueCallback<Uri[]> filePathCallback) {
        b bVar = this.fileChooserPluginListener;
        if (bVar != null) {
            return bVar.onShowFileChooser(filePathCallback);
        }
        return false;
    }
}
