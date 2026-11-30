package jw;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.settings.SecretConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00118\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljw/j;", "Ly20/u;", "", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "value", "locationRegionsFeatureState", "Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "G0", "()Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "setLocationRegionsFeatureState", "(Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;)V", "", "locationRegionParentId", "Ljava/lang/String;", "F0", "()Ljava/lang/String;", "setLocationRegionParentId", "(Ljava/lang/String;)V", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends u {
    private String locationRegionParentId;
    private SecretConfig.FeatureState locationRegionsFeatureState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, n nVar) {
        super(context, nVar);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.locationRegionsFeatureState = SecretConfig.FeatureState.REMOTE_CONFIG;
        this.locationRegionParentId = "hong-kong-disneyland";
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    public String getLocationRegionParentId() {
        return this.locationRegionParentId;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public SecretConfig.FeatureState getLocationRegionsFeatureState() {
        return this.locationRegionsFeatureState;
    }
}
