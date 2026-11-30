package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "", "getCheckInStaticCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "setOlciCouchbaseStaticContent", "", "checkInStaticCopies", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInStaticCopiesLocalDataSource {
    @Nullable
    CheckInStaticCopies getCheckInStaticCopies();

    void setOlciCouchbaseStaticContent(@Nullable CheckInStaticCopies checkInStaticCopies);
}
