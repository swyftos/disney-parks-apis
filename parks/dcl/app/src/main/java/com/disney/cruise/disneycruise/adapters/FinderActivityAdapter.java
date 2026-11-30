package com.disney.cruise.disneycruise.adapters;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.delegates.EmptyListPlaceHolderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDateHeaderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDelegate;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.model.EmptyPlaceHolder;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaderNotifier;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FinderActivityAdapter extends MultiViewTypeAdapter implements StickyHeaders, StickyHeaderNotifier {
    private Context context;
    private FinderScheduleDateHeaderDelegate finderScheduleDateHeaderDelegate;
    private FinderScheduleDelegate finderScheduleDelegate;

    public FinderActivityAdapter(Context context, boolean isGuestDeactivated, FinderScheduleDelegate.OnInteractionListener listener) {
        this.context = context;
        this.finderScheduleDelegate = new FinderScheduleDelegate(isGuestDeactivated, listener);
        this.finderScheduleDateHeaderDelegate = new FinderScheduleDateHeaderDelegate(isGuestDeactivated, listener);
        putDelegate(ViewType.SCHEDULE_INFO_ELEMENT.ordinal(), this.finderScheduleDelegate);
        putDelegate(ViewType.SCHEDULE_DATE_HEADER.ordinal(), this.finderScheduleDateHeaderDelegate);
        putDelegate(ViewType.NO_DATA_ITEM.ordinal(), new EmptyListPlaceHolderDelegate());
    }

    public void setItems(List<ScheduleElement> items, final Filter filter) {
        EmptyPlaceHolder emptyPlaceHolder;
        clearItemList();
        if (items.isEmpty()) {
            if (!FilterSession.getInstance().isFilterActive()) {
                emptyPlaceHolder = new EmptyPlaceHolder(filter.getIconHexCharacter(), filter.getEmptyList());
            } else {
                emptyPlaceHolder = new EmptyPlaceHolder(this.context.getString(R$string.filter_apply_result));
            }
            addItem(ViewType.NO_DATA_ITEM.ordinal(), emptyPlaceHolder);
            return;
        }
        HashMap map = new HashMap();
        ScheduleElement scheduleElement = null;
        int i = 0;
        ArrayList arrayList = null;
        while (i < items.size()) {
            ScheduleElement scheduleElement2 = items.get(i);
            i++;
            scheduleElement2.setElementPosition(i);
            scheduleElement2.setSectionElementsCount(items.size());
            if (scheduleElement == null || !scheduleElement2.getStartTimeStr().equals(scheduleElement.getStartTimeStr())) {
                if (scheduleElement != null) {
                    addSectionToAdapter(map, scheduleElement, arrayList);
                }
                map.put(scheduleElement2, new ArrayList());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(scheduleElement2.getEndDate());
                arrayList = arrayList2;
                scheduleElement = scheduleElement2;
            } else {
                arrayList.add(scheduleElement2.getEndDate());
                map.get(scheduleElement).add(scheduleElement2);
            }
        }
        addSectionToAdapter(map, scheduleElement, arrayList);
    }

    private void addSectionToAdapter(Map<ScheduleElement, List<ScheduleElement>> scheduleMap, ScheduleElement key, List<Date> endTimeElementList) {
        key.setEndTimeElementList(endTimeElementList);
        addItem(ViewType.SCHEDULE_DATE_HEADER.ordinal(), key);
        if (CollectionsUtils.isNullOrEmpty(scheduleMap.get(key))) {
            return;
        }
        addItems(ViewType.SCHEDULE_INFO_ELEMENT.ordinal(), scheduleMap.get(key));
    }

    public void clearAllCheckBoxes() {
        this.finderScheduleDelegate.setGuestStateToDeactivated();
        this.finderScheduleDateHeaderDelegate.setGuestStateToDeactivated();
        notifyDataSetChanged();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaderNotifier
    public Rect onHeaderMeasure(View stickyHeader) {
        return new Rect(0, 0, stickyHeader.findViewById(R$id.timeContainer).getMeasuredWidth(), stickyHeader.findViewById(R$id.timeContainer).getMeasuredHeight());
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders
    public boolean isStickyHeader(int position) {
        return getViewType(position) == ViewType.SCHEDULE_DATE_HEADER.ordinal();
    }
}
