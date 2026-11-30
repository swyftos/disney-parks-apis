package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ImportantDetailsInteractor {
    ImportantDetails buildDescription(MobilePolicy mobilePolicy, String str);

    List<ImportantDetails> getImportantDetails(List<String> list, ImportantDetailsData importantDetailsData);
}
