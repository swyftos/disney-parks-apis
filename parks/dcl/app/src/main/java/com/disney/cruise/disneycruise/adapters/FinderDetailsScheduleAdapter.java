package com.disney.cruise.disneycruise.adapters;

import com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.VoyageDaySummaryDelegate;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.model.VoyageDaySummary;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FinderDetailsScheduleAdapter extends MultiViewTypeAdapter implements StickyHeaders {
    private ScheduleElementDelegate scheduleElementDelegate;

    public FinderDetailsScheduleAdapter(boolean isGuestDeactivated) {
        this.scheduleElementDelegate = new ScheduleElementDelegate(isGuestDeactivated);
        putDelegate(ViewType.SCHEDULE_DATE_HEADER.ordinal(), new VoyageDaySummaryDelegate());
        putDelegate(ViewType.SCHEDULE_INFO_ELEMENT.ordinal(), this.scheduleElementDelegate);
    }

    public void setSchedule(List<ScheduleElement> scheduleViews) {
        clearItemList();
        String date = "";
        int elementsCount = 1;
        int i = 1;
        for (ScheduleElement scheduleElement : scheduleViews) {
            if (!date.equals(scheduleElement.getDate())) {
                VoyageDaySummary voyageDaySummaryCreateVoyageDaySummary = createVoyageDaySummary(scheduleViews, scheduleElement);
                elementsCount = voyageDaySummaryCreateVoyageDaySummary.getElementsCount();
                addItem(ViewType.SCHEDULE_DATE_HEADER.ordinal(), voyageDaySummaryCreateVoyageDaySummary);
                date = scheduleElement.getDate();
                i = 1;
            }
            scheduleElement.setElementPosition(i);
            scheduleElement.setSectionElementsCount(elementsCount);
            addItem(ViewType.SCHEDULE_INFO_ELEMENT.ordinal(), scheduleElement);
            i++;
        }
        notifyDataSetChanged();
    }

    public void setOnFavoriteCheckedChangeListener(ScheduleElementDelegate.OnFavoriteCheckedChangeListener listener) {
        this.scheduleElementDelegate.setOnFavoriteCheckedChangeListener(listener);
    }

    public void setOnInfoElementClickListener(ScheduleElementDelegate.OnClickListener listener) {
        this.scheduleElementDelegate.setOnClickListener(listener);
    }

    private VoyageDaySummary createVoyageDaySummary(List<ScheduleElement> scheduleElementList, final ScheduleElement scheduleElement) {
        VoyageDaySummary voyageDaySummary = new VoyageDaySummary();
        voyageDaySummary.setVoyageDay(scheduleElement.getVoyageDay());
        voyageDaySummary.setDate(scheduleElement.getDate());
        voyageDaySummary.setElementsCount(FluentIterable.from(scheduleElementList).filter(new Predicate<ScheduleElement>() { // from class: com.disney.cruise.disneycruise.adapters.FinderDetailsScheduleAdapter.1
            @Override // com.google.common.base.Predicate
            public boolean apply(ScheduleElement input) {
                return input.getDate().equals(scheduleElement.getDate());
            }
        }).size());
        return voyageDaySummary;
    }

    public void clearAllCheckBoxes() {
        this.scheduleElementDelegate.setGuestToDeactivated();
        notifyDataSetChanged();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders
    public boolean isStickyHeader(int position) {
        return getViewType(position) == ViewType.SCHEDULE_DATE_HEADER.ordinal();
    }
}
