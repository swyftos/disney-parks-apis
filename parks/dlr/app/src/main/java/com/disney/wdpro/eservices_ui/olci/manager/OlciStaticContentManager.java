package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager;", "", "fetchOlciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "facilityId", "", "OlciStaticContentEvent", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OlciStaticContentManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class OlciStaticContentEvent extends t<CheckInStaticContent> {
        public static final int $stable = 8;
    }

    @UIEvent
    @NotNull
    OlciStaticContentEvent fetchOlciStaticContent(@Nullable String facilityId);
}
