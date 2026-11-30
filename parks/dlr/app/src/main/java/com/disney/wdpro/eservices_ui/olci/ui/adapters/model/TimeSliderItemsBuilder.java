package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0012J\b\u0010\u0012\u001a\u00020\u0011H\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItemsBuilder;", "", "<init>", "()V", "startHour", "", "endHour", "firstItem", "", "lastItem", "timeSliderItems", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "interval", "build", "", "addFirstItemLabel", "", "addLastItemLabel", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class TimeSliderItemsBuilder {
    private static final int END_OF_DAY_HOURS = 23;
    private static final int END_OF_DAY_MINUTES = 59;
    private static final int HOURS_OF_THE_DAY = 24;
    private static final int MINUTES_AFTER_END_HOUR = 0;
    private static final int MINUTES_BEFORE_START_HOUR = 0;
    private static final int MINUTES_IN_AN_HOUR = 60;
    private int endHour;

    @Nullable
    private String firstItem;
    private int interval;

    @Nullable
    private String lastItem;
    private int startHour;

    @NotNull
    private final List<TimeSliderItem> timeSliderItems = new ArrayList();
    public static final int $stable = 8;

    private void addFirstItemLabel() {
        TimeSliderItem timeSliderItem;
        String str = this.firstItem;
        if (str == null || str.length() <= 0) {
            timeSliderItem = new TimeSliderItem(this.startHour, 0);
        } else {
            int i = this.startHour;
            String str2 = this.firstItem;
            Intrinsics.checkNotNull(str2);
            timeSliderItem = new TimeSliderItem(i, 0, str2);
        }
        this.timeSliderItems.add(timeSliderItem);
    }

    private void addLastItemLabel() {
        int i;
        TimeSliderItem timeSliderItem;
        if (this.endHour == 24) {
            this.endHour = END_OF_DAY_HOURS;
            i = END_OF_DAY_MINUTES;
        } else {
            i = 0;
        }
        String str = this.lastItem;
        if (str == null || str.length() <= 0) {
            timeSliderItem = new TimeSliderItem(this.endHour, i);
        } else {
            int i2 = this.endHour;
            String str2 = this.lastItem;
            Intrinsics.checkNotNull(str2);
            timeSliderItem = new TimeSliderItem(i2, i, str2);
        }
        this.timeSliderItems.add(timeSliderItem);
    }

    @NotNull
    public List<TimeSliderItem> build() {
        return this.timeSliderItems;
    }

    @NotNull
    public TimeSliderItemsBuilder endHour(int endHour) {
        this.endHour = endHour;
        return this;
    }

    @NotNull
    public TimeSliderItemsBuilder firstItem(@Nullable String firstItem) {
        this.firstItem = firstItem;
        return this;
    }

    @NotNull
    public TimeSliderItemsBuilder interval(int interval) {
        this.interval = interval;
        return this;
    }

    @NotNull
    public TimeSliderItemsBuilder lastItem(@Nullable String lastItem) {
        this.lastItem = lastItem;
        return this;
    }

    @NotNull
    public TimeSliderItemsBuilder startHour(int startHour) {
        this.startHour = startHour;
        return this;
    }
}
