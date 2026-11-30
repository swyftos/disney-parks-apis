package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.AgeGroup;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class QuantitySelectorItem implements g {
    public static final int DEFAULT_MAX_NUMBER_OF_ITEMS_PER_CATEGORY = 10;
    private AgeGroup ageGroup;
    private boolean isPlusButtonEnabled;
    private int maxValue;
    private int minValue;
    private String selectorLabelString;
    private int value;

    public QuantitySelectorItem(String str, int i, AgeGroup ageGroup) {
        this.isPlusButtonEnabled = true;
        this.selectorLabelString = str;
        this.value = i;
        this.minValue = 0;
        this.maxValue = 10;
        this.ageGroup = ageGroup;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public int getMaxValue() {
        return this.maxValue;
    }

    public int getMinValue() {
        return this.minValue;
    }

    public String getSelectorLabelString() {
        return this.selectorLabelString;
    }

    public int getValue() {
        return this.value;
    }

    public int getViewType() {
        return 500;
    }

    public boolean isPlusButtonEnabled() {
        return this.isPlusButtonEnabled;
    }

    public void setMaxValue(int i) {
        this.maxValue = i;
    }

    public void setMinValue(int i) {
        this.minValue = i;
    }

    public void setPlusButtonEnabled(boolean z) {
        this.isPlusButtonEnabled = z;
    }

    public void setSelectorLabelString(String str) {
        this.selectorLabelString = str;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public QuantitySelectorItem(String str, int i, int i2, int i3, AgeGroup ageGroup) {
        this.isPlusButtonEnabled = true;
        this.selectorLabelString = str;
        this.value = i;
        this.minValue = i2;
        this.maxValue = i3;
        this.ageGroup = ageGroup;
    }
}
