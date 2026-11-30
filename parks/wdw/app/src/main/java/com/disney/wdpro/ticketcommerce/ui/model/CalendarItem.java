package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarItem implements g {
    private Calendar canUseStartDate;
    private boolean changedMonth;
    private int currentSelectedNumOfDays;
    private boolean loading;
    private Calendar maxCalendarDate;
    private final SimpleDateFormat monthFormatter;
    private PriceCellMap priceCellMap;
    private List<n80.e> selectableList;
    private Calendar selectedDate;
    private boolean shouldSetDate;
    private boolean shouldSetMaxDate;
    private boolean isEnable = true;
    private boolean clearSelection = false;
    private Map<Integer, Set<String>> monthLoaded = t1.t();
    private Map<Integer, Set<String>> monthInLoadingState = t1.t();
    private Map<Integer, Set<String>> monthFailedToLoad = t1.t();

    public CalendarItem(int i, SimpleDateFormat simpleDateFormat, Calendar calendar, Calendar calendar2) {
        this.monthFormatter = simpleDateFormat;
        this.maxCalendarDate = calendar;
        setCurrentSelectedNumOfDays(i);
        this.shouldSetDate = true;
        this.selectableList = q1.i();
        this.canUseStartDate = calendar2;
    }

    public boolean clearSelection() {
        return this.clearSelection;
    }

    public void enableCalendar(boolean z) {
        this.isEnable = z;
    }

    public void endLoading() {
        this.loading = false;
    }

    public Calendar getCanUseStartDate() {
        return this.canUseStartDate;
    }

    public Calendar getMaxCalendarDate() {
        return this.maxCalendarDate;
    }

    public Set<String> getMonthFailedToLoad() {
        return this.monthFailedToLoad.get(Integer.valueOf(this.currentSelectedNumOfDays));
    }

    public Set<String> getMonthInLoadingState() {
        return this.monthInLoadingState.get(Integer.valueOf(this.currentSelectedNumOfDays));
    }

    public PriceCellMap getPriceCellMap() {
        return this.priceCellMap;
    }

    public List<n80.e> getSelectableList() {
        return this.selectableList;
    }

    public Calendar getSelectedDate() {
        return this.selectedDate;
    }

    public int getViewType() {
        return 5;
    }

    public boolean isChangedMonth() {
        return this.changedMonth;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public boolean isLoading() {
        return this.loading;
    }

    public boolean isMonthFailed(int i, Date date) {
        Set<String> set = this.monthFailedToLoad.get(Integer.valueOf(i));
        if (set == null || set.isEmpty()) {
            return false;
        }
        return set.contains(this.monthFormatter.format(date));
    }

    public boolean isMonthLoaded(int i, Date date) {
        Set<String> set = this.monthLoaded.get(Integer.valueOf(i));
        if (set == null || set.isEmpty()) {
            return false;
        }
        return set.contains(this.monthFormatter.format(date));
    }

    public boolean isMonthLoading(int i, Date date) {
        Set<String> set = this.monthInLoadingState.get(Integer.valueOf(i));
        if (set == null || set.isEmpty()) {
            return false;
        }
        return set.contains(this.monthFormatter.format(date));
    }

    public boolean isShouldSetDate() {
        return this.shouldSetDate;
    }

    public boolean isShouldSetMaxDate() {
        return this.shouldSetMaxDate;
    }

    public void setCanUseStartDate(Calendar calendar) {
        this.canUseStartDate = calendar;
    }

    public void setChangedMonth(boolean z) {
        this.changedMonth = z;
    }

    public void setClearSelection(boolean z) {
        this.clearSelection = z;
    }

    public void setCurrentSelectedNumOfDays(int i) {
        this.currentSelectedNumOfDays = i;
        if (!this.monthLoaded.containsKey(Integer.valueOf(i))) {
            this.monthLoaded.put(Integer.valueOf(i), w2.g());
        }
        if (!this.monthInLoadingState.containsKey(Integer.valueOf(i))) {
            this.monthInLoadingState.put(Integer.valueOf(i), w2.g());
        }
        if (this.monthFailedToLoad.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.monthFailedToLoad.put(Integer.valueOf(i), w2.g());
    }

    public void setFailedMonth(int i, Calendar calendar, Calendar calendar2) {
        if (calendar != null) {
            Calendar calendar3 = (Calendar) calendar.clone();
            Set<String> set = this.monthInLoadingState.get(Integer.valueOf(i));
            Set<String> set2 = this.monthFailedToLoad.get(Integer.valueOf(i));
            while (calendar3.before(calendar2)) {
                set2.add(this.monthFormatter.format(calendar3.getTime()));
                set.remove(this.monthFormatter.format(calendar3.getTime()));
                calendar3.add(2, 1);
            }
        }
    }

    public void setLoadedMonth(int i, Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar.clone();
        Set<String> set = this.monthLoaded.get(Integer.valueOf(i));
        Set<String> set2 = this.monthInLoadingState.get(Integer.valueOf(i));
        Set<String> set3 = this.monthFailedToLoad.get(Integer.valueOf(i));
        while (calendar3.before(calendar2)) {
            set.add(this.monthFormatter.format(calendar3.getTime()));
            set2.remove(this.monthFormatter.format(calendar3.getTime()));
            set3.remove(this.monthFormatter.format(calendar3.getTime()));
            calendar3.add(2, 1);
        }
    }

    public void setLoadingMonth(int i, Calendar calendar, Calendar calendar2) {
        this.loading = true;
        Calendar calendar3 = (Calendar) calendar.clone();
        Set<String> set = this.monthLoaded.get(Integer.valueOf(i));
        Set<String> set2 = this.monthInLoadingState.get(Integer.valueOf(i));
        Set<String> set3 = this.monthFailedToLoad.get(Integer.valueOf(i));
        while (calendar3.before(calendar2)) {
            if (!set.contains(this.monthFormatter.format(calendar3.getTime()))) {
                set2.add(this.monthFormatter.format(calendar3.getTime()));
            }
            set3.remove(this.monthFormatter.format(calendar3.getTime()));
            calendar3.add(2, 1);
        }
    }

    public void setMaxCalendarDate(Calendar calendar) {
        this.maxCalendarDate = calendar;
    }

    public void setPriceCellMap(PriceCellMap priceCellMap) {
        this.priceCellMap = priceCellMap;
        this.loading = false;
    }

    public void setSelectableList(List<n80.e> list) {
        this.selectableList = list;
    }

    public void setSelectedDate(Calendar calendar) {
        this.selectedDate = calendar;
    }

    public void setShouldSetDate(boolean z) {
        this.shouldSetDate = z;
    }

    public void setShouldSetMaxDate(boolean z) {
        this.shouldSetMaxDate = z;
    }

    public void startLoading() {
        this.loading = true;
    }
}
