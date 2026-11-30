package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface InformationView extends BaseView {
    void doPhoneCall(String str);

    void navigateToUrl(String str);

    void setInformation(String str, List<GeneralDynamicDescription.DescriptionLinkContent> list);
}
