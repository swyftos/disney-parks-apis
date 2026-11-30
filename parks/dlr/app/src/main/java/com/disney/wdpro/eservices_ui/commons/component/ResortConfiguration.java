package com.disney.wdpro.eservices_ui.commons.component;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.service.business.DestinationCode;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "activityToFinishFlow", "Ljava/lang/Class;", "getActivityToFinishFlow", "()Ljava/lang/Class;", "resortCallCenterPhoneNumber", "", "getResortCallCenterPhoneNumber", "()Ljava/lang/String;", "loginCancelledNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getLoginCancelledNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortConfiguration {
    @Nullable
    Class<?> getActivityToFinishFlow();

    @Nullable
    DestinationCode getDestinationCode();

    @Nullable
    NavigationEntry<?> getLoginCancelledNavigationEntry();

    @Nullable
    String getResortCallCenterPhoneNumber();
}
