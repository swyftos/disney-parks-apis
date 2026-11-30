package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import com.disney.wdpro.httpclient.j0;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManagerImpl;", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;", "checkInStaticContentApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;)V", "fetchOlciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "facilityId", "", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciStaticContentManagerImpl implements OlciStaticContentManager {
    private static final int OK_STATUS = 200;

    @NotNull
    private final CheckInStaticContentApiClient checkInStaticContentApiClient;
    public static final int $stable = 8;

    @Inject
    public OlciStaticContentManagerImpl(@NotNull CheckInStaticContentApiClient checkInStaticContentApiClient) {
        Intrinsics.checkNotNullParameter(checkInStaticContentApiClient, "checkInStaticContentApiClient");
        this.checkInStaticContentApiClient = checkInStaticContentApiClient;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager
    @NotNull
    public OlciStaticContentManager.OlciStaticContentEvent fetchOlciStaticContent(@Nullable String facilityId) {
        OlciStaticContentManager.OlciStaticContentEvent olciStaticContentEvent = new OlciStaticContentManager.OlciStaticContentEvent();
        if (facilityId == null) {
            olciStaticContentEvent.setException(new IllegalArgumentException("FacilityId cannot be null or empty"));
            return olciStaticContentEvent;
        }
        try {
            olciStaticContentEvent.setException(new j0(200, "Mapping error", new IllegalArgumentException("Mapping error")));
            return olciStaticContentEvent;
        } catch (IOException e) {
            olciStaticContentEvent.setException(e);
            return olciStaticContentEvent;
        }
    }
}
