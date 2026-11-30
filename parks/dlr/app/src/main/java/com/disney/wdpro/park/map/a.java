package com.disney.wdpro.park.map;

import com.disney.wdpro.facility.model.Facility;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ro.w;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/map/a;", "Lro/w;", "<init>", "()V", "", "name", "()Ljava/lang/String;", "", "getTitle", "()I", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getDatabaseType", "()Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getAncestorId", "Lro/w$a;", "getType", "()Lro/w$a;", "analyticsName", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class a implements w {

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    @NotNull
    public String analyticsName() {
        return "UNKNOWN";
    }

    @NotNull
    public String getAncestorId() {
        return "";
    }

    @NotNull
    public Facility.FacilityDataType getDatabaseType() {
        return Facility.FacilityDataType.UNKNOWN;
    }

    public int getTitle() {
        return 0;
    }

    @NotNull
    public w.a getType() {
        return w.a.UNKNOWN;
    }

    @NotNull
    public String name() {
        return "UNKNOWN";
    }
}
