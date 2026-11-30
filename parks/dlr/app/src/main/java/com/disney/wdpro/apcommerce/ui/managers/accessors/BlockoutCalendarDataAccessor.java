package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.BlockoutFilterItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.p;
import java.text.ParseException;
import java.util.List;
import n70.e;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface BlockoutCalendarDataAccessor {
    List<e> getBlockoutDateRanges(String str) throws ParseException;

    String getBlockoutEndDate(String str);

    List<BlockoutFilterItem> getBlockoutFilterItems();

    p<Feature> getStaticCalendarFeature(String str);
}
