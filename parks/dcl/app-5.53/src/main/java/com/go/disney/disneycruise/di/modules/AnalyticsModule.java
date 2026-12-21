package com.go.disney.disneycruise.di.modules;

import android.app.Application;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.GuestFlowAnalytics;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/di/modules/AnalyticsModule;", "", "Landroid/app/Application;", "application", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/go/disney/disneycruise/analytics/GuestFlowAnalytics;", "guestFlowAnalytics", "", "enableAssurance", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/analytics/GuestFlowAnalytics;Z)V", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "provideAdobeAnalyticsHelper", "()Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/ParkAppConfiguration;", "adobeAnalyticsHelper", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class AnalyticsModule {
    private AdobeAnalyticsHelper adobeAnalyticsHelper;
    private final Application application;
    private final ParkAppConfiguration parkAppConfiguration;

    public AnalyticsModule(Application application, ParkAppConfiguration parkAppConfiguration, GuestFlowAnalytics guestFlowAnalytics, boolean z) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(guestFlowAnalytics, "guestFlowAnalytics");
        this.application = application;
        this.parkAppConfiguration = parkAppConfiguration;
        this.adobeAnalyticsHelper = new AdobeAnalyticsHelper(application, parkAppConfiguration, guestFlowAnalytics, z);
    }

    @Provides
    /* JADX INFO: renamed from: provideAdobeAnalyticsHelper, reason: from getter */
    public final AdobeAnalyticsHelper getAdobeAnalyticsHelper() {
        return this.adobeAnalyticsHelper;
    }
}
