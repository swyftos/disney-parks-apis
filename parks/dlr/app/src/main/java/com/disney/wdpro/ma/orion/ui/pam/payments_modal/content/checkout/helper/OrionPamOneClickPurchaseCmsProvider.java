package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OneClickContainer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Purchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OneClickErrorsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\rH&J\u0018\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;", "", "getPreArrivalMediaConfirmData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "getPreArrivalMediaPaymentCardAssetsData", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "getPreArrivalConflictOneClickErrorsData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;", "getPreArrivalOneClickData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "getPreArrivalPurchaseData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "getPremierOneClickData", "getPremierPurchaseData", "getPremierMediaPaymentCardAssetsData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamOneClickPurchaseCmsProvider {
    @Nullable
    OneClickErrorsRawData getPreArrivalConflictOneClickErrorsData();

    @Nullable
    ConfirmRawData getPreArrivalMediaConfirmData();

    @Nullable
    Map<String, AssetsRawData> getPreArrivalMediaPaymentCardAssetsData();

    @Nullable
    OneClickContainer getPreArrivalOneClickData();

    @Nullable
    Purchase getPreArrivalPurchaseData();

    @Nullable
    Map<String, AssetsRawData> getPremierMediaPaymentCardAssetsData();

    @NotNull
    OneClickContainer getPremierOneClickData();

    @NotNull
    Purchase getPremierPurchaseData();
}
