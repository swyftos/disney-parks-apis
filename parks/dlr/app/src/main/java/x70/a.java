package x70;

import android.content.Context;
import android.webkit.WebView;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.c;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\rH&¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u00062\u0014\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b0\u001aH&¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010'\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\rH&¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001aH&¢\u0006\u0004\b+\u0010\u001f¨\u0006,À\u0006\u0003"}, d2 = {"Lx70/a;", "", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "onCreate", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/aligator/c;)V", "Landroid/webkit/WebView;", "webView", "onFragmentCreated", "(Landroid/webkit/WebView;)V", "", "url", "", "shouldHideToolbar", "(Ljava/lang/String;)Z", "onResume", "()V", "Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;", "hybridFragment", "isToolbarVisible", "startUrl", "onBackPressed", "(Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;ZLjava/lang/String;)Z", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "registerPlugins", "(Ljava/util/List;)V", "Landroid/content/Context;", "originalContext", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "hybridWebConfig", "entryId", "registerPluginListeners", "(Landroid/content/Context;Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "pluginConfigs", "registerPluginConfigs", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    boolean onBackPressed(@Nullable HybridFragment hybridFragment, boolean isToolbarVisible, @NotNull String startUrl);

    void onCreate(@NotNull r activity, @NotNull c navigator);

    void onFragmentCreated(@NotNull WebView webView);

    void onResume();

    void registerPluginConfigs(@NotNull List<? extends PluginConfig> pluginConfigs);

    void registerPluginListeners(@Nullable Context originalContext, @NotNull HybridCoordinator hybridCoordinator, @NotNull HybridWebConfig hybridWebConfig, @NotNull String entryId);

    void registerPlugins(@NotNull List<? extends Class<? extends Plugin>> pluginClasses);

    boolean shouldHideToolbar(@NotNull String url);
}
