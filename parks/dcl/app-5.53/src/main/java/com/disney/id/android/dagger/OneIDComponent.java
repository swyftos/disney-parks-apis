package com.disney.id.android.dagger;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Config;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDBiometricSupport;
import com.disney.id.android.OneIDConnectivity;
import com.disney.id.android.OneIDMigrationHandler;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.OneIDSCALPBundle;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.OneIDSession;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.PeriodicSCALPBundlerWorker;
import com.disney.id.android.SWIDController;
import com.disney.id.android.bundler.OneIDBundler;
import com.disney.id.android.crypto.BasicCrypto;
import com.disney.id.android.lightbox.BrowserPromptDialog;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.LightboxConfig;
import com.disney.id.android.lightbox.OneIDWebView;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.lightbox.WebViewBridgeV2;
import com.disney.id.android.lightbox.WebViewBridgeV4;
import com.disney.id.android.localdata.EncryptedSharedPreferences;
import com.disney.id.android.localdata.OneIDExposedStorage;
import com.disney.id.android.localdata.OneIDLocalStorage;
import com.disney.id.android.scalp.SiteConfigAndL10nProvider;
import com.disney.id.android.services.AuthorizationInterceptor;
import com.disney.id.android.services.GuestControllerResponseInterceptor;
import com.disney.id.android.services.ReportingInterceptor;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.LogGoSender;
import com.disney.id.android.tracker.OneIDEventQueue;
import com.disney.id.android.tracker.OneIDTracker;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneIDComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(modules = {OneIDModule.class})
@Singleton
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0005\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0005\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0005\u0010\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0005\u0010\u0018J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u0005\u0010\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u0005\u0010\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b\u0005\u0010!J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b\u0005\u0010$J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b\u0005\u0010'J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b\u0005\u0010*J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b\u0005\u0010-J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.H&¢\u0006\u0004\b\u0005\u00100J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000201H&¢\u0006\u0004\b\u0005\u00103J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000204H&¢\u0006\u0004\b\u0005\u00105J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000206H&¢\u0006\u0004\b\u0005\u00107J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u000208H&¢\u0006\u0004\b\u0005\u00109J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\b\u0005\u0010<J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=H&¢\u0006\u0004\b\u0005\u0010?J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@H&¢\u0006\u0004\b\u0005\u0010BJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010D\u001a\u00020CH&¢\u0006\u0004\b\u0005\u0010EJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH&¢\u0006\u0004\b\u0005\u0010HJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010J\u001a\u00020IH&¢\u0006\u0004\b\u0005\u0010KJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010M\u001a\u00020LH&¢\u0006\u0004\b\u0005\u0010NJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010P\u001a\u00020OH&¢\u0006\u0004\b\u0005\u0010QJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010S\u001a\u00020RH&¢\u0006\u0004\b\u0005\u0010TJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020UH&¢\u0006\u0004\b\u0005\u0010WJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020XH&¢\u0006\u0004\b\u0005\u0010ZJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020[H&¢\u0006\u0004\b\u0005\u0010]J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010_\u001a\u00020^H&¢\u0006\u0004\b\u0005\u0010`J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010b\u001a\u00020aH&¢\u0006\u0004\b\u0005\u0010cJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010e\u001a\u00020dH&¢\u0006\u0004\b\u0005\u0010f¨\u0006g"}, d2 = {"Lcom/disney/id/android/dagger/OneIDComponent;", "", "Lcom/disney/id/android/OneIDConnectivity;", "conn", "", "inject", "(Lcom/disney/id/android/OneIDConnectivity;)V", "Lcom/disney/id/android/Config;", "config", "(Lcom/disney/id/android/Config;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/OneID;", "oneID", "(Lcom/disney/id/android/OneID;)V", "Lcom/disney/id/android/OneIDSession;", "session", "(Lcom/disney/id/android/OneIDSession;)V", "Lcom/disney/id/android/tracker/OneIDTracker;", "tracker", "(Lcom/disney/id/android/tracker/OneIDTracker;)V", "Lcom/disney/id/android/OneIDSCALPController;", "scalpController", "(Lcom/disney/id/android/OneIDSCALPController;)V", "Lcom/disney/id/android/OptionalConfigs;", "oc", "(Lcom/disney/id/android/OptionalConfigs;)V", "Lcom/disney/id/android/tracker/OneIDEventQueue;", "eventQueue", "(Lcom/disney/id/android/tracker/OneIDEventQueue;)V", "Lcom/disney/id/android/tracker/CircularEventTrackingQueue;", "cetq", "(Lcom/disney/id/android/tracker/CircularEventTrackingQueue;)V", "Lcom/disney/id/android/tracker/LogGoSender;", "logGo", "(Lcom/disney/id/android/tracker/LogGoSender;)V", "Lcom/disney/id/android/lightbox/OneIDWebView;", "wv", "(Lcom/disney/id/android/lightbox/OneIDWebView;)V", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "wvf", "(Lcom/disney/id/android/lightbox/OneIDWebViewFactory;)V", "Lcom/disney/id/android/localdata/OneIDLocalStorage;", "ols", "(Lcom/disney/id/android/localdata/OneIDLocalStorage;)V", "Lcom/disney/id/android/localdata/OneIDExposedStorage;", "osp", "(Lcom/disney/id/android/localdata/OneIDExposedStorage;)V", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "bridge", "(Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;)V", "Lcom/disney/id/android/lightbox/WebViewBridgeV2;", "(Lcom/disney/id/android/lightbox/WebViewBridgeV2;)V", "Lcom/disney/id/android/lightbox/WebViewBridgeV4;", "(Lcom/disney/id/android/lightbox/WebViewBridgeV4;)V", "Lcom/disney/id/android/lightbox/LightboxConfig;", "(Lcom/disney/id/android/lightbox/LightboxConfig;)V", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lba", "(Lcom/disney/id/android/lightbox/LightboxActivity;)V", "Lcom/disney/id/android/lightbox/BrowserPromptDialog;", "bpd", "(Lcom/disney/id/android/lightbox/BrowserPromptDialog;)V", "Lcom/disney/id/android/bundler/OneIDBundler;", "bundler", "(Lcom/disney/id/android/bundler/OneIDBundler;)V", "Lcom/disney/id/android/crypto/BasicCrypto;", "basicCrypto", "(Lcom/disney/id/android/crypto/BasicCrypto;)V", "Lcom/disney/id/android/localdata/EncryptedSharedPreferences;", "encryptedSharedPreferences", "(Lcom/disney/id/android/localdata/EncryptedSharedPreferences;)V", "Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "periodicWorker", "(Lcom/disney/id/android/PeriodicSCALPBundlerWorker;)V", "Lcom/disney/id/android/services/AuthorizationInterceptor;", "ai", "(Lcom/disney/id/android/services/AuthorizationInterceptor;)V", "Lcom/disney/id/android/services/ReportingInterceptor;", "ri", "(Lcom/disney/id/android/services/ReportingInterceptor;)V", "Lcom/disney/id/android/SWIDController;", "swidController", "(Lcom/disney/id/android/SWIDController;)V", "Lcom/disney/id/android/OneIDMigrationHandler;", "migrationHandler", "(Lcom/disney/id/android/OneIDMigrationHandler;)V", "Lcom/disney/id/android/OneIDRecoveryContext;", "recoveryContext", "(Lcom/disney/id/android/OneIDRecoveryContext;)V", "Lcom/disney/id/android/services/GuestControllerResponseInterceptor;", "guestControllerResponseInterceptor", "(Lcom/disney/id/android/services/GuestControllerResponseInterceptor;)V", "Lcom/disney/id/android/OneIDBiometricSupport;", "biometricSupport", "(Lcom/disney/id/android/OneIDBiometricSupport;)V", "Lcom/disney/id/android/OneIDSCALPBundle;", "scalpBundle", "(Lcom/disney/id/android/OneIDSCALPBundle;)V", "Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider;", "siteConfigAndL10nProvider", "(Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface OneIDComponent {
    void inject(Config config);

    void inject(ConfigHandler configHandler);

    void inject(OneID oneID);

    void inject(OneIDBiometricSupport biometricSupport);

    void inject(OneIDConnectivity conn);

    void inject(OneIDMigrationHandler migrationHandler);

    void inject(OneIDRecoveryContext recoveryContext);

    void inject(OneIDSCALPBundle scalpBundle);

    void inject(OneIDSCALPController scalpController);

    void inject(OneIDSession session);

    void inject(OptionalConfigs oc);

    void inject(PeriodicSCALPBundlerWorker periodicWorker);

    void inject(SWIDController swidController);

    void inject(OneIDBundler bundler);

    void inject(BasicCrypto basicCrypto);

    void inject(BrowserPromptDialog bpd);

    void inject(LightboxActivity lba);

    void inject(LightboxConfig config);

    void inject(OneIDWebView wv);

    void inject(OneIDWebViewFactory wvf);

    void inject(WebToNativeBridgeBase bridge);

    void inject(WebViewBridgeV2 bridge);

    void inject(WebViewBridgeV4 bridge);

    void inject(EncryptedSharedPreferences encryptedSharedPreferences);

    void inject(OneIDExposedStorage osp);

    void inject(OneIDLocalStorage ols);

    void inject(SiteConfigAndL10nProvider siteConfigAndL10nProvider);

    void inject(AuthorizationInterceptor ai);

    void inject(GuestControllerResponseInterceptor guestControllerResponseInterceptor);

    void inject(ReportingInterceptor ri);

    void inject(CircularEventTrackingQueue cetq);

    void inject(LogGoSender logGo);

    void inject(OneIDEventQueue eventQueue);

    void inject(OneIDTracker tracker);
}
