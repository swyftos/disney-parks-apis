package ov;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a implements e<HawkeyeChangeThemeAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private a(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static a a(j<String> jVar, j<k> jVar2) {
        return new a(jVar, jVar2);
    }

    public static HawkeyeChangeThemeAnalyticsHelper c(String str, k kVar) {
        return new HawkeyeChangeThemeAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeChangeThemeAnalyticsHelper get() {
        return c((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
