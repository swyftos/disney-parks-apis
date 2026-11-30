package com.disney.hkdlprofile.common;

import android.app.Application;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.a;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.extension.ProfileXKt;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import po.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0016\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/hkdlprofile/common/HKDLProfileBaseViewModel;", "Landroidx/lifecycle/a;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "", "key", "localizedString", "(Ljava/lang/String;)Ljava/lang/String;", LightboxActivity.PAGE_EXTRA, "", "trackPage", "(Ljava/lang/String;)V", "", "analyticsContext", "(Ljava/lang/String;Ljava/util/Map;)V", "category", "action", "trackAction", "(Ljava/lang/String;Ljava/lang/String;)V", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "getNetworkManager", "()Lcom/disney/hkdlcore/di/managers/NetworkManager;", "Lpo/a;", "getCommonsComponent", "()Lpo/a;", "commonsComponent", "Lcom/disney/hkdlprofile/di/HKDLProfileComponent;", "getProfileComponent", "()Lcom/disney/hkdlprofile/di/HKDLProfileComponent;", "profileComponent", "Lcom/disney/hkdlcore/di/HKDLCoreComponent;", "getCoreComponent", "()Lcom/disney/hkdlcore/di/HKDLCoreComponent;", "coreComponent", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "getProfileApi", "()Lcom/disney/hkdlprofile/network/ProfileApiService;", "profileApi", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "getCoreManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "coreManager", "getLoginToken", "()Ljava/lang/String;", "loginToken", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLProfileBaseViewModel extends a {
    private final NetworkManager networkManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKDLProfileBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.networkManager = getCoreComponent().manager().getCommonResource().getNetworkManager();
    }

    private final AnalyticsTracker getAnalyticsTracker() {
        return new AnalyticsTracker(getCommonsComponent().c());
    }

    private final po.a getCommonsComponent() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = ((b) application).s();
        Intrinsics.checkNotNullExpressionValue(aVarS, "getCommonsComponent(...)");
        return aVarS;
    }

    private final HKDLCoreComponent getCoreComponent() {
        HKDLCoreComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        return application.getHKDLCoreComponent();
    }

    private final HKDLProfileComponent getProfileComponent() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider");
        return ((HKDLProfileUIComponentProvider) application).getHKDLProfileUiComponent();
    }

    protected final HKDLCoreManager getCoreManager() {
        return getCoreComponent().manager();
    }

    protected final String getLoginToken() {
        return ProfileXKt.getLoginToken(getApplication());
    }

    protected final NetworkManager getNetworkManager() {
        return this.networkManager;
    }

    protected final ProfileApiService getProfileApi() {
        return getProfileComponent().hkdlProfileAPIService();
    }

    public final String localizedString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ViewKt.localize(getApplication(), key);
    }

    public final void trackAction(String category, String action) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        getAnalyticsTracker().trackAction(category, action);
    }

    public final void trackPage(String page) {
        Intrinsics.checkNotNullParameter(page, LightboxActivity.PAGE_EXTRA);
        getAnalyticsTracker().trackPage(page);
    }

    public final void trackAction(String category, String action, Map<String, String> context) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        getAnalyticsTracker().trackAction(category, action, context);
    }

    public final void trackPage(String page, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(page, LightboxActivity.PAGE_EXTRA);
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        getAnalyticsTracker().trackPage(page, analyticsContext);
    }
}
