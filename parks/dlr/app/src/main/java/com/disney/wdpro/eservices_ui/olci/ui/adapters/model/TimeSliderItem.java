package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.key.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\u000bJ\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0012J\b\u0010\u0015\u001a\u00020\bH\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "", "hour", "", "minute", "<init>", "(II)V", "timeLabel", "", "(IILjava/lang/String;)V", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getTimeLabel", "isSelected", "", "()Z", "setSelected", "(Z)V", "getDefaultLabel", "toString", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class TimeSliderItem {

    @NotNull
    private static final String DEFAULT_TIME_FORMAT = "h:mm a";
    private boolean isSelected;

    @NotNull
    private final String key;

    @NotNull
    private final String timeLabel;
    public static final int $stable = 8;

    public TimeSliderItem(int i, int i2) {
        this.key = getDefaultLabel(i, i2);
        this.timeLabel = getDefaultLabel(i, i2);
    }

    private String getDefaultLabel(int hour, int minute) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DEFAULT_TIME_FORMAT, Locale.ENGLISH);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, hour);
        calendar.set(12, minute);
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getTimeLabel() {
        return this.timeLabel;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        return this.timeLabel;
    }

    public TimeSliderItem(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "timeLabel");
        this.timeLabel = str;
        this.key = getDefaultLabel(i, i2);
    }

    public TimeSliderItem(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, BuildConfig.FLAVOR);
        Intrinsics.checkNotNullParameter(str2, "timeLabel");
        this.timeLabel = str2;
        this.key = str;
    }
}
