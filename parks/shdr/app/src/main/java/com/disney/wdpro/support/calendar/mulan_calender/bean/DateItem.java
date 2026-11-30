package com.disney.wdpro.support.calendar.mulan_calender.bean;

import android.graphics.PointF;
import android.graphics.RectF;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateItem;", "", RtspHeaders.DATE, "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "drawPoint", "Landroid/graphics/PointF;", "centerPoint", "clickBounds", "Landroid/graphics/RectF;", "cellBounds", "description", "", "<init>", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/RectF;Landroid/graphics/RectF;Ljava/lang/String;)V", "getDate", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "getDrawPoint", "()Landroid/graphics/PointF;", "setDrawPoint", "(Landroid/graphics/PointF;)V", "getCenterPoint", "setCenterPoint", "getClickBounds", "()Landroid/graphics/RectF;", "setClickBounds", "(Landroid/graphics/RectF;)V", "getCellBounds", "setCellBounds", "getDescription", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DateItem {
    private RectF cellBounds;
    private PointF centerPoint;
    private RectF clickBounds;
    private final DateInfo date;
    private final String description;
    private PointF drawPoint;

    public DateItem(DateInfo date, PointF drawPoint, PointF centerPoint, RectF clickBounds, RectF cellBounds, String description) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(drawPoint, "drawPoint");
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        Intrinsics.checkNotNullParameter(clickBounds, "clickBounds");
        Intrinsics.checkNotNullParameter(cellBounds, "cellBounds");
        Intrinsics.checkNotNullParameter(description, "description");
        this.date = date;
        this.drawPoint = drawPoint;
        this.centerPoint = centerPoint;
        this.clickBounds = clickBounds;
        this.cellBounds = cellBounds;
        this.description = description;
    }

    public static /* synthetic */ DateItem copy$default(DateItem dateItem, DateInfo dateInfo, PointF pointF, PointF pointF2, RectF rectF, RectF rectF2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            dateInfo = dateItem.date;
        }
        if ((i & 2) != 0) {
            pointF = dateItem.drawPoint;
        }
        if ((i & 4) != 0) {
            pointF2 = dateItem.centerPoint;
        }
        if ((i & 8) != 0) {
            rectF = dateItem.clickBounds;
        }
        if ((i & 16) != 0) {
            rectF2 = dateItem.cellBounds;
        }
        if ((i & 32) != 0) {
            str = dateItem.description;
        }
        RectF rectF3 = rectF2;
        String str2 = str;
        return dateItem.copy(dateInfo, pointF, pointF2, rectF, rectF3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DateInfo getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PointF getDrawPoint() {
        return this.drawPoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointF getCenterPoint() {
        return this.centerPoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RectF getClickBounds() {
        return this.clickBounds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RectF getCellBounds() {
        return this.cellBounds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final DateItem copy(DateInfo date, PointF drawPoint, PointF centerPoint, RectF clickBounds, RectF cellBounds, String description) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(drawPoint, "drawPoint");
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        Intrinsics.checkNotNullParameter(clickBounds, "clickBounds");
        Intrinsics.checkNotNullParameter(cellBounds, "cellBounds");
        Intrinsics.checkNotNullParameter(description, "description");
        return new DateItem(date, drawPoint, centerPoint, clickBounds, cellBounds, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateItem)) {
            return false;
        }
        DateItem dateItem = (DateItem) other;
        return Intrinsics.areEqual(this.date, dateItem.date) && Intrinsics.areEqual(this.drawPoint, dateItem.drawPoint) && Intrinsics.areEqual(this.centerPoint, dateItem.centerPoint) && Intrinsics.areEqual(this.clickBounds, dateItem.clickBounds) && Intrinsics.areEqual(this.cellBounds, dateItem.cellBounds) && Intrinsics.areEqual(this.description, dateItem.description);
    }

    public final RectF getCellBounds() {
        return this.cellBounds;
    }

    public final PointF getCenterPoint() {
        return this.centerPoint;
    }

    public final RectF getClickBounds() {
        return this.clickBounds;
    }

    public final DateInfo getDate() {
        return this.date;
    }

    public final String getDescription() {
        return this.description;
    }

    public final PointF getDrawPoint() {
        return this.drawPoint;
    }

    public int hashCode() {
        return (((((((((this.date.hashCode() * 31) + this.drawPoint.hashCode()) * 31) + this.centerPoint.hashCode()) * 31) + this.clickBounds.hashCode()) * 31) + this.cellBounds.hashCode()) * 31) + this.description.hashCode();
    }

    public final void setCellBounds(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.cellBounds = rectF;
    }

    public final void setCenterPoint(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.centerPoint = pointF;
    }

    public final void setClickBounds(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.clickBounds = rectF;
    }

    public final void setDrawPoint(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.drawPoint = pointF;
    }

    public String toString() {
        return "DateItem(date=" + this.date + ", drawPoint=" + this.drawPoint + ", centerPoint=" + this.centerPoint + ", clickBounds=" + this.clickBounds + ", cellBounds=" + this.cellBounds + ", description=" + this.description + ")";
    }
}
