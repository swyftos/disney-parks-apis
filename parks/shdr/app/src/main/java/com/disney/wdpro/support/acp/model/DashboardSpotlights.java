package com.disney.wdpro.support.acp.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.mobile.auth.gatewayauth.Constant;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010&\u001a\u00020'H\u0016J\u0006\u0010(\u001a\u00020\u0012J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006J\u0013\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0002R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0013\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u001a\u0010#\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u001e¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/acp/model/DashboardSpotlights;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "subTitle", "getSubTitle", "buttonText", "getButtonText", "imageUrl", "getImageUrl", "promotionUrl", "getPromotionUrl", MapBundleKey.MapObjKey.OBJ_SL_VISI, "", "getVisible", "()Z", "triggerBy", "getTriggerBy", "category", "getCategory", "productTypeId", "getProductTypeId", "showBigPicture", "getShowBigPicture", "setShowBigPicture", "(Z)V", Constant.START_TIME, "getStartTime", "endTime", "getEndTime", "requiredLogin", "getRequiredLogin", "setRequiredLogin", "getViewType", "", "isVisible", "getDateLong", "", RtspHeaders.DATE, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DashboardSpotlights implements RecyclerViewType, Serializable {
    private final String buttonText;
    private final String category;
    private final String endTime;
    private final String imageUrl;
    private final String productTypeId;
    private final String promotionUrl;
    private boolean requiredLogin;
    private boolean showBigPicture;
    private final String startTime;
    private final String subTitle;
    private final String title;
    private final String triggerBy;
    private final boolean visible;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Intrinsics.areEqual(DashboardSpotlights.class, other.getClass());
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCategory() {
        return this.category;
    }

    public final long getDateLong(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        try {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT00:00"));
            return simpleDateFormat.parse(StringsKt.trim(date).toString()).getTime();
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
            return System.currentTimeMillis();
        }
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final String getPromotionUrl() {
        return this.promotionUrl;
    }

    public final boolean getRequiredLogin() {
        return this.requiredLogin;
    }

    public final boolean getShowBigPicture() {
        return this.showBigPicture;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTriggerBy() {
        return this.triggerBy;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ACPDataConstants.SPOTLIGHT_CARD_SECTION;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean isVisible() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.startTime;
        if (str != null && this.endTime != null) {
            return this.visible && jCurrentTimeMillis >= getDateLong(str) && jCurrentTimeMillis <= getDateLong(this.endTime);
        }
        if (str != null) {
            return this.visible && jCurrentTimeMillis >= getDateLong(str);
        }
        String str2 = this.endTime;
        if (str2 != null) {
            return this.visible && jCurrentTimeMillis <= getDateLong(str2);
        }
        return this.visible;
    }

    public final void setRequiredLogin(boolean z) {
        this.requiredLogin = z;
    }

    public final void setShowBigPicture(boolean z) {
        this.showBigPicture = z;
    }
}
