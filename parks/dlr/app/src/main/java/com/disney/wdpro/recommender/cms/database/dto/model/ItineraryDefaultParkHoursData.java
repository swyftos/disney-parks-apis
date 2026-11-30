package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryDefaultParkHoursData;", "", "<init>", "()V", "parkHoursStartTime", "", "getParkHoursStartTime", "()Ljava/lang/String;", "setParkHoursStartTime", "(Ljava/lang/String;)V", "parkHoursEndTime", "getParkHoursEndTime", "setParkHoursEndTime", "parkHoppingStartTime", "getParkHoppingStartTime", "setParkHoppingStartTime", "parkHoppingEndTime", "getParkHoppingEndTime", "setParkHoppingEndTime", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItineraryDefaultParkHoursData {

    @NotNull
    private String parkHoursStartTime = "";

    @NotNull
    private String parkHoursEndTime = "";

    @NotNull
    private String parkHoppingStartTime = "";

    @NotNull
    private String parkHoppingEndTime = "";

    @NotNull
    public final String getParkHoppingEndTime() {
        return this.parkHoppingEndTime;
    }

    @NotNull
    public final String getParkHoppingStartTime() {
        return this.parkHoppingStartTime;
    }

    @NotNull
    public final String getParkHoursEndTime() {
        return this.parkHoursEndTime;
    }

    @NotNull
    public final String getParkHoursStartTime() {
        return this.parkHoursStartTime;
    }

    public final void setParkHoppingEndTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHoppingEndTime = str;
    }

    public final void setParkHoppingStartTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHoppingStartTime = str;
    }

    public final void setParkHoursEndTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHoursEndTime = str;
    }

    public final void setParkHoursStartTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHoursStartTime = str;
    }
}
