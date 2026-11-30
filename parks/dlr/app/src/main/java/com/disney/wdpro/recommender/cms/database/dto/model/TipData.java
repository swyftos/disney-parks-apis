package com.disney.wdpro.recommender.cms.database.dto.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/TipData;", "", "<init>", "()V", "enableDayOfExisting", "", "getEnableDayOfExisting", "()Z", "setEnableDayOfExisting", "(Z)V", "enableDayOfRecommendation", "getEnableDayOfRecommendation", "setEnableDayOfRecommendation", "enablePreArrivalExisting", "getEnablePreArrivalExisting", "setEnablePreArrivalExisting", "enablePreArrivalRecommendation", "getEnablePreArrivalRecommendation", "setEnablePreArrivalRecommendation", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TipData {
    private boolean enableDayOfExisting;
    private boolean enableDayOfRecommendation;
    private boolean enablePreArrivalExisting;
    private boolean enablePreArrivalRecommendation;

    public final boolean getEnableDayOfExisting() {
        return this.enableDayOfExisting;
    }

    public final boolean getEnableDayOfRecommendation() {
        return this.enableDayOfRecommendation;
    }

    public final boolean getEnablePreArrivalExisting() {
        return this.enablePreArrivalExisting;
    }

    public final boolean getEnablePreArrivalRecommendation() {
        return this.enablePreArrivalRecommendation;
    }

    public final void setEnableDayOfExisting(boolean z) {
        this.enableDayOfExisting = z;
    }

    public final void setEnableDayOfRecommendation(boolean z) {
        this.enableDayOfRecommendation = z;
    }

    public final void setEnablePreArrivalExisting(boolean z) {
        this.enablePreArrivalExisting = z;
    }

    public final void setEnablePreArrivalRecommendation(boolean z) {
        this.enablePreArrivalRecommendation = z;
    }
}
