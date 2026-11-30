package w40;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lw40/h;", "", "", "optionId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    private final String facilityId;
    private final String optionId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }
}
