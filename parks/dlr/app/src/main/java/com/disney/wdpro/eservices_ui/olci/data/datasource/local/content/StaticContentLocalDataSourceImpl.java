package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "<init>", "()V", "checkInStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "arrivalTimeRange", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "fetchCheckInStaticContent", "setCheckInStaticContent", "", "fetchPetPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "fetchArrivalTimeRange", "setArrivalTimeRange", "clearDataSource", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StaticContentLocalDataSourceImpl implements StaticContentLocalDataSource {
    public static final int $stable = 8;

    @Nullable
    private List<ArrivalTimeRange> arrivalTimeRange;

    @Nullable
    private CheckInStaticContent checkInStaticContent;

    @Inject
    public StaticContentLocalDataSourceImpl() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    public void clearDataSource() {
        this.checkInStaticContent = null;
        this.arrivalTimeRange = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    @Nullable
    public List<ArrivalTimeRange> fetchArrivalTimeRange() {
        return this.arrivalTimeRange;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchCheckInStaticContent, reason: from getter */
    public CheckInStaticContent getCheckInStaticContent() {
        return this.checkInStaticContent;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    @Nullable
    public PetPolicySection fetchPetPolicySection() {
        CheckInStaticContent checkInStaticContent = this.checkInStaticContent;
        if (checkInStaticContent != null) {
            return checkInStaticContent.getPetPolicySection();
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    public void setArrivalTimeRange(@Nullable List<ArrivalTimeRange> arrivalTimeRange) {
        this.arrivalTimeRange = arrivalTimeRange;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource
    public void setCheckInStaticContent(@Nullable CheckInStaticContent checkInStaticContent) {
        this.checkInStaticContent = checkInStaticContent;
    }
}
