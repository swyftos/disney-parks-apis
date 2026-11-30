package com.disney.wdpro.ticketcommerce.mvp.views;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface BlockoutCalendarView extends BaseView {
    void setInformation(String str, List<GeneralDynamicDescription.DescriptionLinkContent> list);

    void setScreenTitle(String str);
}
