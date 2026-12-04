package com.disney.id.android.lightbox;

import V3.C0717d;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Keep;
import com.disney.id.android.C1136p;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.InterfaceC1126k;
import com.disney.id.android.Profile;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightboxConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b-\b\u0001\u0018\u0000 O2\u00020\u0001:\u0001PB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u000b\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\u000b\"\u0004\b7\u00104R\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010\u000b\"\u0004\b:\u00104R\"\u0010;\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010\u000b\"\u0004\b=\u00104R\u001a\u0010>\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u0010,\u001a\u0004\b?\u0010\u000eR\u001a\u0010@\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b@\u0010,\u001a\u0004\bA\u0010\u000eR\u0018\u0010B\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010,R\u0017\u0010C\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010\u000bR\u0017\u0010E\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u0010\u000bR$\u0010G\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010,\u001a\u0004\bH\u0010\u000e\"\u0004\bI\u0010/R$\u0010J\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010,\u001a\u0004\bK\u0010\u000e\"\u0004\bL\u0010/R\u0017\u0010M\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u00101\u001a\u0004\bN\u0010\u000b¨\u0006Q"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxConfig;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isOpenUrlAvailable", "(Landroid/content/Context;)Z", "isBiometricEnabled", "isBiometricOptedOut", "()Z", "", "determineBiometricAuthType", "()Ljava/lang/String;", "LX3/c;", "oneIdStorage", "LX3/c;", "getOneIdStorage$OneID_release", "()LX3/c;", "setOneIdStorage$OneID_release", "(LX3/c;)V", "LY3/a;", "logger", "LY3/a;", "getLogger$OneID_release", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "Lcom/disney/id/android/k;", "guestHandler", "Lcom/disney/id/android/k;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "Lcom/disney/id/android/b;", "biometricSupport", "Lcom/disney/id/android/b;", "getBiometricSupport$OneID_release", "()Lcom/disney/id/android/b;", "setBiometricSupport$OneID_release", "(Lcom/disney/id/android/b;)V", "biometricAuthType", "Ljava/lang/String;", "getBiometricAuthType", "setBiometricAuthType", "(Ljava/lang/String;)V", "touchOptOut", "Z", "getTouchOptOut", "setTouchOptOut", "(Z)V", "biometricsOptOut", "getBiometricsOptOut", "setBiometricsOptOut", "touchEnabled", "getTouchEnabled", "setTouchEnabled", "biometricsEnabled", "getBiometricsEnabled", "setBiometricsEnabled", "platform", "getPlatform", "sdkVersion", "getSdkVersion", "ageBand", "debug", "getDebug", "openUrlAvailable", "getOpenUrlAvailable", "unid", "getUnid", "setUnid", "unidReason", "getUnidReason", "setUnidReason", LightboxConfig.JWTENABLED_KEY, "getJWTEnabled", "Companion", "a", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class LightboxConfig {
    private static final String BIO_AUTH_TYPE_FINGERPRINT = "fingerprint";
    private static final String BIO_AUTH_TYPE_NONE = "none";
    private static final String JWTENABLED_KEY = "JWTEnabled";
    private final boolean JWTEnabled;
    private String ageBand;
    private String biometricAuthType;

    @o7.a
    public InterfaceC1117b biometricSupport;
    private boolean biometricsEnabled;
    private boolean biometricsOptOut;
    private final boolean debug;

    @o7.a
    public InterfaceC1126k guestHandler;

    @o7.a
    public Y3.a logger;

    @o7.a
    public X3.c oneIdStorage;
    private final boolean openUrlAvailable;
    private final String platform;
    private final String sdkVersion;
    private boolean touchEnabled;
    private boolean touchOptOut;
    private String unid;
    private String unidReason;

    public LightboxConfig(Context context) {
        Profile profile;
        kotlin.jvm.internal.t.f(context, "context");
        this.platform = "android";
        this.sdkVersion = "4.10.3";
        C0717d.a().g(this);
        this.debug = getLogger$OneID_release().getLogLevel() == C1136p.d.DEBUG;
        this.touchEnabled = isBiometricEnabled(context);
        this.touchOptOut = isBiometricOptedOut();
        this.biometricsEnabled = isBiometricEnabled(context);
        this.biometricsOptOut = isBiometricOptedOut();
        this.biometricAuthType = determineBiometricAuthType();
        this.openUrlAvailable = isOpenUrlAvailable(context);
        Guest guest = getGuestHandler$OneID_release().get();
        this.ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
        this.JWTEnabled = getOneIdStorage$OneID_release().getBoolean(JWTENABLED_KEY, false);
        this.unid = "UNID Deprecated";
        this.unidReason = "UNID Deprecated";
    }

    private final String determineBiometricAuthType() {
        return this.biometricsEnabled ? BIO_AUTH_TYPE_FINGERPRINT : BIO_AUTH_TYPE_NONE;
    }

    private final boolean isBiometricEnabled(Context context) {
        return getBiometricSupport$OneID_release().b(context);
    }

    private final boolean isBiometricOptedOut() {
        return getBiometricSupport$OneID_release().d();
    }

    private final boolean isOpenUrlAvailable(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://127.0.0.1"));
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        kotlin.jvm.internal.t.e(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, 0)");
        return listQueryIntentActivities.size() > 0;
    }

    public final String getBiometricAuthType() {
        return this.biometricAuthType;
    }

    public final InterfaceC1117b getBiometricSupport$OneID_release() {
        InterfaceC1117b interfaceC1117b = this.biometricSupport;
        if (interfaceC1117b != null) {
            return interfaceC1117b;
        }
        kotlin.jvm.internal.t.w("biometricSupport");
        return null;
    }

    public final boolean getBiometricsEnabled() {
        return this.biometricsEnabled;
    }

    public final boolean getBiometricsOptOut() {
        return this.biometricsOptOut;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final InterfaceC1126k getGuestHandler$OneID_release() {
        InterfaceC1126k interfaceC1126k = this.guestHandler;
        if (interfaceC1126k != null) {
            return interfaceC1126k;
        }
        kotlin.jvm.internal.t.w("guestHandler");
        return null;
    }

    public final boolean getJWTEnabled() {
        return this.JWTEnabled;
    }

    public final Y3.a getLogger$OneID_release() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final X3.c getOneIdStorage$OneID_release() {
        X3.c cVar = this.oneIdStorage;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.t.w("oneIdStorage");
        return null;
    }

    public final boolean getOpenUrlAvailable() {
        return this.openUrlAvailable;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final boolean getTouchEnabled() {
        return this.touchEnabled;
    }

    public final boolean getTouchOptOut() {
        return this.touchOptOut;
    }

    public final String getUnid() {
        return this.unid;
    }

    public final String getUnidReason() {
        return this.unidReason;
    }

    public final void setBiometricAuthType(String str) {
        this.biometricAuthType = str;
    }

    public final void setBiometricSupport$OneID_release(InterfaceC1117b interfaceC1117b) {
        kotlin.jvm.internal.t.f(interfaceC1117b, "<set-?>");
        this.biometricSupport = interfaceC1117b;
    }

    public final void setBiometricsEnabled(boolean z4) {
        this.biometricsEnabled = z4;
    }

    public final void setBiometricsOptOut(boolean z4) {
        this.biometricsOptOut = z4;
    }

    public final void setGuestHandler$OneID_release(InterfaceC1126k interfaceC1126k) {
        kotlin.jvm.internal.t.f(interfaceC1126k, "<set-?>");
        this.guestHandler = interfaceC1126k;
    }

    public final void setLogger$OneID_release(Y3.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "<set-?>");
        this.logger = aVar;
    }

    public final void setOneIdStorage$OneID_release(X3.c cVar) {
        kotlin.jvm.internal.t.f(cVar, "<set-?>");
        this.oneIdStorage = cVar;
    }

    public final void setTouchEnabled(boolean z4) {
        this.touchEnabled = z4;
    }

    public final void setTouchOptOut(boolean z4) {
        this.touchOptOut = z4;
    }

    public final void setUnid(String str) {
        this.unid = str;
    }

    public final void setUnidReason(String str) {
        this.unidReason = str;
    }
}
