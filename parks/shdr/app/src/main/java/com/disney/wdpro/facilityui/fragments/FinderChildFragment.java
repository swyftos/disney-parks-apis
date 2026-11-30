package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.ChildFinderListContents;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.google.common.collect.ArrayListMultimap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FinderChildFragment {
    void finderListNotify();

    void reload(ChildFinderListContents childFinderListContents);

    void setDetailFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap);

    void setDummyType(String str);

    void setFacilities(List<FinderItem> list);

    void setFacilities(List<FinderItem> list, boolean z);

    void setFacilityCoupons(ArrayListMultimap<String, String> arrayListMultimap);

    void setFacilityFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap);

    void setFacilityTickets(ArrayListMultimap<String, RelatedTickets> arrayListMultimap);

    void setIsNormalList(boolean z);

    void setListFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap);

    void setSchedules(SchedulesEvent schedulesEvent);

    void setWaitTimes(WaitTimesEvent waitTimesEvent);
}
