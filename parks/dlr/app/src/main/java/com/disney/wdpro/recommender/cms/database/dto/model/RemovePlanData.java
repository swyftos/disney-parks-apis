package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "", "<init>", "()V", "transitionDescription", "", "getTransitionDescription", "()Ljava/lang/String;", "setTransitionDescription", "(Ljava/lang/String;)V", "removePlanErrorHeader", "getRemovePlanErrorHeader", "setRemovePlanErrorHeader", "removePlanErrorDescription", "getRemovePlanErrorDescription", "setRemovePlanErrorDescription", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class RemovePlanData {

    @NotNull
    public static final String KEY = "removePlanScreen";

    @NotNull
    private String transitionDescription = "";

    @NotNull
    private String removePlanErrorHeader = "";

    @NotNull
    private String removePlanErrorDescription = "";

    @NotNull
    public final String getRemovePlanErrorDescription() {
        return this.removePlanErrorDescription;
    }

    @NotNull
    public final String getRemovePlanErrorHeader() {
        return this.removePlanErrorHeader;
    }

    @NotNull
    public final String getTransitionDescription() {
        return this.transitionDescription;
    }

    public final void setRemovePlanErrorDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removePlanErrorDescription = str;
    }

    public final void setRemovePlanErrorHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removePlanErrorHeader = str;
    }

    public final void setTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transitionDescription = str;
    }
}
