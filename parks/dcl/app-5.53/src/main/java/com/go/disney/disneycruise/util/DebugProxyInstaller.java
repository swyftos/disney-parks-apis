package com.go.disney.disneycruise.util;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DebugProxyInstaller.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/util/DebugProxyInstaller;", "", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "proxyConfigurations", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/network/ProxyConfigurations;)V", "", "isReleaseBuild", "()Z", "", "key", "originalValue", "", "restoreProperty", "(Ljava/lang/String;Ljava/lang/String;)V", "install", "()V", "uninstall", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "installed", "Z", "Ljava/net/ProxySelector;", "originalProxySelector", "Ljava/net/ProxySelector;", "originalHttpProxyHost", "Ljava/lang/String;", "originalHttpProxyPort", "originalHttpsProxyHost", "originalHttpsProxyPort", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class DebugProxyInstaller {
    private volatile boolean installed;
    private String originalHttpProxyHost;
    private String originalHttpProxyPort;
    private String originalHttpsProxyHost;
    private String originalHttpsProxyPort;
    private ProxySelector originalProxySelector;
    private final ParkAppConfiguration parkAppConfiguration;
    private final ProxyConfigurations proxyConfigurations;
    public static final int $stable = 8;

    public DebugProxyInstaller(ParkAppConfiguration parkAppConfiguration, ProxyConfigurations proxyConfigurations) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.parkAppConfiguration = parkAppConfiguration;
        this.proxyConfigurations = proxyConfigurations;
    }

    public final synchronized void install() {
        if (isReleaseBuild()) {
            LogInstrumentation.i("DebugProxyInstaller", "install: skipped (release build)");
            return;
        }
        ProxyConfigurations proxyConfigurations = this.proxyConfigurations;
        if (proxyConfigurations == null) {
            LogInstrumentation.i("DebugProxyInstaller", "install: skipped (proxyConfigurations is null)");
            return;
        }
        if (!proxyConfigurations.isProxyEnable()) {
            LogInstrumentation.i("DebugProxyInstaller", "install: proxy not enabled, uninstalling");
            uninstall();
            return;
        }
        String proxyIP = proxyConfigurations.getProxyIP();
        int proxyPort = proxyConfigurations.getProxyPort();
        if (proxyIP != null && !StringsKt.isBlank(proxyIP) && !Intrinsics.areEqual(proxyIP, "0") && proxyPort > 0) {
            try {
                if (!this.installed) {
                    this.originalProxySelector = ProxySelector.getDefault();
                    this.originalHttpProxyHost = System.getProperty("http.proxyHost");
                    this.originalHttpProxyPort = System.getProperty("http.proxyPort");
                    this.originalHttpsProxyHost = System.getProperty("https.proxyHost");
                    this.originalHttpsProxyPort = System.getProperty("https.proxyPort");
                    this.installed = true;
                }
                String strValueOf = String.valueOf(proxyPort);
                System.setProperty("http.proxyHost", proxyIP);
                System.setProperty("http.proxyPort", strValueOf);
                System.setProperty("https.proxyHost", proxyIP);
                System.setProperty("https.proxyPort", strValueOf);
                final Proxy proxy = new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(proxyIP, proxyPort));
                ProxySelector.setDefault(new ProxySelector() { // from class: com.go.disney.disneycruise.util.DebugProxyInstaller.install.1
                    @Override // java.net.ProxySelector
                    public List<Proxy> select(URI uri) {
                        return CollectionsKt.mutableListOf(new Proxy[]{proxy});
                    }

                    @Override // java.net.ProxySelector
                    public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("install: proxy connect failed for ");
                        sb.append(uri);
                        sb.append(": ");
                        sb.append(ioe != null ? ioe.getMessage() : null);
                        LogInstrumentation.e("DebugProxyInstaller", sb.toString());
                    }
                });
                LogInstrumentation.i("DebugProxyInstaller", "install: installed proxy -> " + proxyIP + ':' + proxyPort);
            } catch (Exception e) {
                LogInstrumentation.e("DebugProxyInstaller", "install: failed to install proxy: " + e.getMessage());
            }
            return;
        }
        LogInstrumentation.i("DebugProxyInstaller", "install: skipped (invalid host/port, ip=" + proxyIP + ", port=" + proxyPort + ')');
    }

    public final synchronized void uninstall() {
        if (this.installed) {
            restoreProperty("http.proxyHost", this.originalHttpProxyHost);
            restoreProperty("http.proxyPort", this.originalHttpProxyPort);
            restoreProperty("https.proxyHost", this.originalHttpsProxyHost);
            restoreProperty("https.proxyPort", this.originalHttpsProxyPort);
            ProxySelector.setDefault(this.originalProxySelector);
            this.installed = false;
            this.originalProxySelector = null;
            LogInstrumentation.i("DebugProxyInstaller", "uninstall: restored original proxy settings");
        }
    }

    private final boolean isReleaseBuild() {
        return Intrinsics.areEqual("release", this.parkAppConfiguration.getAppBuildInfo());
    }

    private final void restoreProperty(String key, String originalValue) {
        if (originalValue == null) {
            System.clearProperty(key);
        } else {
            System.setProperty(key, originalValue);
        }
    }
}
