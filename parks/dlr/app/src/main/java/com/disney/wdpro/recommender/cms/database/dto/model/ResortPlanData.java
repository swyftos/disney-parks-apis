package com.disney.wdpro.recommender.cms.database.dto.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ResortPlanData;", "", "<init>", "()V", "startCheckIn", "", "getStartCheckIn", "()Ljava/lang/String;", "setStartCheckIn", "(Ljava/lang/String;)V", "beginCheckIn", "getBeginCheckIn", "setBeginCheckIn", "checkInDeepLink", "getCheckInDeepLink", "setCheckInDeepLink", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortPlanData {

    @NotNull
    private String startCheckIn = "";

    @NotNull
    private String beginCheckIn = "";

    @NotNull
    private String checkInDeepLink = "";

    @NotNull
    public final String getBeginCheckIn() {
        return this.beginCheckIn;
    }

    @NotNull
    public final String getCheckInDeepLink() {
        return this.checkInDeepLink;
    }

    @NotNull
    public final String getStartCheckIn() {
        return this.startCheckIn;
    }

    public final void setBeginCheckIn(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beginCheckIn = str;
    }

    public final void setCheckInDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkInDeepLink = str;
    }

    public final void setStartCheckIn(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startCheckIn = str;
    }
}
