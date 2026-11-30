package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&J\u0018\u0010\f\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&J\b\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "", "fetchCheckInStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "setCheckInStaticContent", "", "checkInStaticContent", "fetchPetPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "fetchArrivalTimeRange", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "setArrivalTimeRange", "arrivalTimeRange", "clearDataSource", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface StaticContentLocalDataSource {
    void clearDataSource();

    @Nullable
    List<ArrivalTimeRange> fetchArrivalTimeRange();

    @Nullable
    /* JADX INFO: renamed from: fetchCheckInStaticContent */
    CheckInStaticContent getCheckInStaticContent();

    @Nullable
    PetPolicySection fetchPetPolicySection();

    void setArrivalTimeRange(@Nullable List<ArrivalTimeRange> arrivalTimeRange);

    void setCheckInStaticContent(@Nullable CheckInStaticContent checkInStaticContent);
}
