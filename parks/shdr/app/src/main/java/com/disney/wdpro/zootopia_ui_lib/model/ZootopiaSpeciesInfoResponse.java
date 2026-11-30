package com.disney.wdpro.zootopia_ui_lib.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaBaseResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaSpeciesInfoResponse;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaBaseResponse;", "", "speciesId", "", "speciesUniqueInfos", "Lcom/disney/wdpro/zootopia_ui_lib/model/SpeciesUniqueInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSpeciesId", "()Ljava/lang/String;", "getSpeciesUniqueInfos", "()Ljava/util/List;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaSpeciesInfoResponse extends ZootopiaBaseResponse<List<ZootopiaSpeciesInfoResponse>> {
    private final String speciesId;
    private final List<SpeciesUniqueInfo> speciesUniqueInfos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZootopiaSpeciesInfoResponse(String speciesId, List<SpeciesUniqueInfo> list) {
        super(null, null, null, null, 15, null);
        Intrinsics.checkNotNullParameter(speciesId, "speciesId");
        this.speciesId = speciesId;
        this.speciesUniqueInfos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZootopiaSpeciesInfoResponse copy$default(ZootopiaSpeciesInfoResponse zootopiaSpeciesInfoResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaSpeciesInfoResponse.speciesId;
        }
        if ((i & 2) != 0) {
            list = zootopiaSpeciesInfoResponse.speciesUniqueInfos;
        }
        return zootopiaSpeciesInfoResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpeciesId() {
        return this.speciesId;
    }

    public final List<SpeciesUniqueInfo> component2() {
        return this.speciesUniqueInfos;
    }

    public final ZootopiaSpeciesInfoResponse copy(String speciesId, List<SpeciesUniqueInfo> speciesUniqueInfos) {
        Intrinsics.checkNotNullParameter(speciesId, "speciesId");
        return new ZootopiaSpeciesInfoResponse(speciesId, speciesUniqueInfos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaSpeciesInfoResponse)) {
            return false;
        }
        ZootopiaSpeciesInfoResponse zootopiaSpeciesInfoResponse = (ZootopiaSpeciesInfoResponse) other;
        return Intrinsics.areEqual(this.speciesId, zootopiaSpeciesInfoResponse.speciesId) && Intrinsics.areEqual(this.speciesUniqueInfos, zootopiaSpeciesInfoResponse.speciesUniqueInfos);
    }

    public final String getSpeciesId() {
        return this.speciesId;
    }

    public final List<SpeciesUniqueInfo> getSpeciesUniqueInfos() {
        return this.speciesUniqueInfos;
    }

    public int hashCode() {
        int iHashCode = this.speciesId.hashCode() * 31;
        List<SpeciesUniqueInfo> list = this.speciesUniqueInfos;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ZootopiaSpeciesInfoResponse(speciesId=" + this.speciesId + ", speciesUniqueInfos=" + this.speciesUniqueInfos + ")";
    }
}
