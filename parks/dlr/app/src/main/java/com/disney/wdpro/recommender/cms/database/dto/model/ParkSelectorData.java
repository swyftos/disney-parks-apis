package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkSelectorData;", "", "<init>", "()V", "selectAPark", "", "getSelectAPark", "()Ljava/lang/String;", "setSelectAPark", "(Ljava/lang/String;)V", "plusIcon", "getPlusIcon", "setPlusIcon", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ParkSelectorData {

    @NotNull
    public static final String KEY = "parkSelectorData";

    @NotNull
    private String selectAPark = "";

    @NotNull
    private String plusIcon = "";

    @NotNull
    public final String getPlusIcon() {
        return this.plusIcon;
    }

    @NotNull
    public final String getSelectAPark() {
        return this.selectAPark;
    }

    public final void setPlusIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.plusIcon = str;
    }

    public final void setSelectAPark(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectAPark = str;
    }
}
