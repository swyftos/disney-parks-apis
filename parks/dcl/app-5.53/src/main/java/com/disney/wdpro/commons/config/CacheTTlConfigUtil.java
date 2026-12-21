package com.disney.wdpro.commons.config;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.utils.SharedPreferenceUtilityWrapper;
import com.disney.wdpro.facility.model.CacheTTLSection;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheTTlConfigUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "", "Landroid/content/Context;", "appContext", "Lcom/disney/wdpro/commons/utils/SharedPreferenceUtilityWrapper;", "sharedPreferenceUtilityWrapper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/SharedPreferenceUtilityWrapper;)V", "Lcom/disney/wdpro/facility/model/CacheTTLSection;", "cacheTtlSection", "", "saveCacheTTL", "(Lcom/disney/wdpro/facility/model/CacheTTLSection;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/SharedPreferenceUtilityWrapper;", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class CacheTTlConfigUtil {
    private final Context appContext;
    private final SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper;

    @Inject
    public CacheTTlConfigUtil(Context context, SharedPreferenceUtilityWrapper sharedPreferenceUtilityWrapper) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(sharedPreferenceUtilityWrapper, "sharedPreferenceUtilityWrapper");
        this.appContext = context;
        this.sharedPreferenceUtilityWrapper = sharedPreferenceUtilityWrapper;
    }

    public void saveCacheTTL(CacheTTLSection cacheTtlSection) {
        Intrinsics.checkNotNullParameter(cacheTtlSection, "cacheTtlSection");
        this.sharedPreferenceUtilityWrapper.putObject(this.appContext, "savedCacheTTLKey", cacheTtlSection, CacheTTLSection.class);
    }
}
