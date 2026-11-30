package com.disney.wdpro.analytics;

import android.content.Context;
import android.preference.PreferenceManager;
import com.google.common.base.Preconditions;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class FlaggableCrashHelper implements CrashHelper {
    private static final String STATE = "flaggable_crash_helper_state";
    private Context context;
    private CrashHelper wrappedCrashHelper;
    private boolean wrappedCrashHelperEnabled;

    @Inject
    public FlaggableCrashHelper(Context context, @Named("crashHelperToWrap") CrashHelper crashHelper) {
        this.context = (Context) Preconditions.checkNotNull(context, "context could not be null");
        this.wrappedCrashHelper = (CrashHelper) Preconditions.checkNotNull(crashHelper, "crashHelperToWrap could not be null");
        this.wrappedCrashHelperEnabled = PreferenceManager.getDefaultSharedPreferences(context).getBoolean(STATE, true);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void init() {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.init();
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void logHandledException(Throwable th) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.logHandledException(th);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String str) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.sendBreadcrumb(str);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public boolean recordBreadcrumb(String str, Map<String, Object> map) {
        return this.wrappedCrashHelperEnabled && this.wrappedCrashHelper.recordBreadcrumb(str, map);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public boolean recordCustomEvent(String str, String str2, Map<String, Object> map) {
        return this.wrappedCrashHelperEnabled && this.wrappedCrashHelper.recordCustomEvent(str, str2, map);
    }

    @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidCrashHelper
    public void recordHandledException(Exception exc) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.recordHandledException(exc);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void trackTimedActionStart(String str, Map<String, Object> map) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.trackTimedActionStart(str, map);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void trackTimedActionUpdate(String str, Map<String, Object> map) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.trackTimedActionUpdate(str, map);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void trackTimedActionEnd(String str) {
        if (this.wrappedCrashHelperEnabled) {
            this.wrappedCrashHelper.trackTimedActionEnd(str);
        }
    }

    @Override // com.disney.wdpro.analytics.CrashHelper
    public void shutDown() {
        setWrappedCrashHelperEnabled(false);
    }

    public void setWrappedCrashHelperEnabled(boolean z) {
        PreferenceManager.getDefaultSharedPreferences(this.context).edit().putBoolean(STATE, z).commit();
        this.wrappedCrashHelperEnabled = z;
        if (z) {
            return;
        }
        this.wrappedCrashHelper.shutDown();
    }
}
