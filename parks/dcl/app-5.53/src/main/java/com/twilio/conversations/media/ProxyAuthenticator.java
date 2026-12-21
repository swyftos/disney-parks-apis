package com.twilio.conversations.media;

import com.twilio.twilsock.util.ProxyInfo;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import java.net.Authenticator;
import java.net.PasswordAuthentication;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: mediaFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/twilio/conversations/media/ProxyAuthenticator;", "Ljava/net/Authenticator;", "proxyInfo", "Lcom/twilio/twilsock/util/ProxyInfo;", "<init>", "(Lcom/twilio/twilsock/util/ProxyInfo;)V", "getProxyInfo", "()Lcom/twilio/twilsock/util/ProxyInfo;", "getPasswordAuthentication", "Ljava/net/PasswordAuthentication;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ProxyAuthenticator extends Authenticator {
    private final ProxyInfo proxyInfo;

    public ProxyAuthenticator(ProxyInfo proxyInfo) {
        Intrinsics.checkNotNullParameter(proxyInfo, "proxyInfo");
        this.proxyInfo = proxyInfo;
    }

    public final ProxyInfo getProxyInfo() {
        return this.proxyInfo;
    }

    @Override // java.net.Authenticator
    protected PasswordAuthentication getPasswordAuthentication() {
        char[] charArray = null;
        if (Intrinsics.areEqual(getRequestingHost(), this.proxyInfo.getHost()) && getRequestingPort() == this.proxyInfo.getPort()) {
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "getPasswordAuthentication: return PasswordAuthentication", (Throwable) null, 2, (Object) null);
            String user = this.proxyInfo.getUser();
            String password = this.proxyInfo.getPassword();
            if (password != null) {
                charArray = password.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            }
            return new PasswordAuthentication(user, charArray);
        }
        TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "getPasswordAuthentication: return null", (Throwable) null, 2, (Object) null);
        return null;
    }
}
