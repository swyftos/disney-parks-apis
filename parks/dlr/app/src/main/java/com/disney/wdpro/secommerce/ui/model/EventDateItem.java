package com.disney.wdpro.secommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.mvp.models.EventDateInfo;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class EventDateItem implements g {
    private String childLabelAccessibilityString;
    private String childLabelString;
    private String description;
    private Date endDate;
    private Map<AgeGroup, EventDateInfo> lowestPriceCalendarByAgeGroup;
    private String radioButtonString;
    private boolean selected;
    private String selectedString;
    private boolean soldOut;
    private Date startDate;
    private String title;
    private String unselectedString;

    public String getChildLabelAccessibilityString() {
        return this.childLabelAccessibilityString;
    }

    public String getChildLabelString() {
        return this.childLabelString;
    }

    public String getDescription() {
        return this.description;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public Map<AgeGroup, EventDateInfo> getLowestPriceCalendarByAgeGroup() {
        return this.lowestPriceCalendarByAgeGroup;
    }

    public String getRadioButtonString() {
        return this.radioButtonString;
    }

    public String getSelectedString() {
        return this.selectedString;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnselectedString() {
        return this.unselectedString;
    }

    public int getViewType() {
        return 17;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isSoldOut() {
        return this.soldOut;
    }

    public void setChildLabelAccessibilityString(String str) {
        this.childLabelAccessibilityString = str;
    }

    public void setChildLabelString(String str) {
        this.childLabelString = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEndDate(Date date) {
        this.endDate = date;
    }

    public void setLowestPriceCalendarByAgeGroup(Map<AgeGroup, EventDateInfo> map) {
        this.lowestPriceCalendarByAgeGroup = map;
    }

    public void setRadioButtonString(String str) {
        this.radioButtonString = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSelectedString(String str) {
        this.selectedString = str;
    }

    public void setSoldOut(boolean z) {
        this.soldOut = z;
    }

    public void setStartDate(Date date) {
        this.startDate = date;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUnselectedString(String str) {
        this.unselectedString = str;
    }
}
