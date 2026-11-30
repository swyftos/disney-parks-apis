package com.twilio.twilsock.util;

import android.content.Context;
import android.net.ConnectivityManager;
import com.couchbase.lite.internal.core.C4Replicator;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.twilio.util.ApplicationContextHolder;
import com.twilio.util.TwilioLoggerKt;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smackx.disco.packet.DiscoverItems;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransportCandidate;
import org.jivesoftware.smackx.workgroup.packet.UserID;

/* JADX INFO: compiled from: ProxyInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0006\u0010\u0017\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/twilio/twilsock/util/ProxyInfo;", "", "()V", "applicationContext", "Landroid/content/Context;", "<set-?>", "", JingleS5BTransportCandidate.ATTR_HOST, "getHost", "()Ljava/lang/String;", C4Replicator.REPLICATOR_AUTH_PASSWORD, "getPassword", "", "port", "getPort", "()I", UserID.ELEMENT_NAME, "getUser", "parseHostParts", "", "proxy", "readProxyConfigFromFile", "readProxyConfigFromSystem", DiscoverItems.Item.UPDATE_ACTION, "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProxyInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProxyInfo.kt\ncom/twilio/twilsock/util/ProxyInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class ProxyInfo {
    private String host;
    private String password;
    private String user;
    private final Context applicationContext = ApplicationContextHolder.getApplicationContext();
    private int port = -1;

    public ProxyInfo() {
        update();
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getPassword() {
        return this.password;
    }

    public final void update() {
        try {
            readProxyConfigFromFile();
        } catch (Exception e) {
            TwilioLoggerKt.getLogger(this).i("Cannot read proxy config from file: ", e);
            try {
                readProxyConfigFromSystem();
            } catch (Exception e2) {
                TwilioLoggerKt.getLogger(this).i("Cannot read proxy config from system: ", e2);
            }
        }
    }

    private final void readProxyConfigFromSystem() throws Exception {
        Method method = ConnectivityManager.class.getMethod("getDefaultProxy", null);
        Object systemService = this.applicationContext.getSystemService(AnalyticsConstants.CONNECTIVITY);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        Object objInvoke = method.invoke((ConnectivityManager) systemService, null);
        android.net.ProxyInfo proxyInfo = objInvoke instanceof android.net.ProxyInfo ? (android.net.ProxyInfo) objInvoke : null;
        if (proxyInfo == null) {
            return;
        }
        parseHostParts(proxyInfo.getHost());
        this.port = proxyInfo.getPort();
    }

    private final void readProxyConfigFromFile() throws Exception {
        InputStream inputStreamOpen = this.applicationContext.getAssets().open("proxysettings.properties");
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, "UTF-8");
            Properties properties = new Properties();
            properties.load(inputStreamReader);
            parseHostParts(properties.getProperty(JingleS5BTransportCandidate.ATTR_HOST, null));
            String property = properties.getProperty("port", String.valueOf(this.port));
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            this.port = Integer.parseInt(property);
            this.user = properties.getProperty(UserID.ELEMENT_NAME, this.user);
            this.password = properties.getProperty(C4Replicator.REPLICATOR_AUTH_PASSWORD, this.password);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(inputStreamOpen, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    private final void parseHostParts(String proxy) {
        List listSplit$default;
        List listSplit$default2;
        this.host = proxy;
        if (proxy != null && (listSplit$default2 = StringsKt.split$default((CharSequence) proxy, new char[]{'@'}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default2.size() < 2) {
                listSplit$default2 = null;
            }
            if (listSplit$default2 != null) {
                this.user = (String) listSplit$default2.get(0);
                this.host = (String) listSplit$default2.get(1);
            }
        }
        String str = this.user;
        if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null)) == null) {
            return;
        }
        List list = listSplit$default.size() >= 2 ? listSplit$default : null;
        if (list != null) {
            this.user = (String) list.get(0);
            this.password = (String) list.get(1);
        }
    }
}
