package com.disney.hkdlreservation.common;

import android.app.Application;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.a;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import po.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u0013\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/hkdlreservation/common/HKDLBaseViewModel;", "Landroidx/lifecycle/a;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "", LightboxActivity.PAGE_EXTRA, "", "trackPage", "(Ljava/lang/String;)V", "", "analyticsContext", "(Ljava/lang/String;Ljava/util/Map;)V", "category", "action", "trackAction", "(Ljava/lang/String;Ljava/lang/String;)V", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "key", "localize", "(Ljava/lang/String;)Ljava/lang/String;", "Lpo/b;", "commonComponentProvider", "Lpo/b;", "Lcom/disney/hkdlprofile/di/HKDLProfileComponent;", "getProfileComponent", "()Lcom/disney/hkdlprofile/di/HKDLProfileComponent;", "profileComponent", "Lcom/disney/hkdlcore/di/HKDLCoreComponent;", "getCoreComponent", "()Lcom/disney/hkdlcore/di/HKDLCoreComponent;", "coreComponent", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "getProfileApi", "()Lcom/disney/hkdlprofile/network/ProfileApiService;", "profileApi", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLBaseViewModel extends a {
    public static final int $stable = 8;
    private final b commonComponentProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HKDLBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.commonComponentProvider = (b) application;
    }

    private final AnalyticsTracker getAnalyticsTracker() {
        return new AnalyticsTracker(this.commonComponentProvider.s().c());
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

    protected final ProfileApiService getProfileApi() {
        return getProfileComponent().hkdlProfileAPIService();
    }

    public final String localize(String key) {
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
