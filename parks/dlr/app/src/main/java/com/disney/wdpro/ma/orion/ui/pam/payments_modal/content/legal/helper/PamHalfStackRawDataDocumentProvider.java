package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierHalfStackRawData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProvider;", "", "getPreArrivalHalfStackRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "getPremierImportantDetailsDocumentRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierHalfStackRawData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamHalfStackRawDataDocumentProvider {
    @Nullable
    HalfStackRawData getPreArrivalHalfStackRawData();

    @Nullable
    PremierHalfStackRawData getPremierImportantDetailsDocumentRawData();
}
