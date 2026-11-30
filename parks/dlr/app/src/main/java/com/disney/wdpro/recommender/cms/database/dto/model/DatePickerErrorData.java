package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DatePickerErrorData;", "", "<init>", "()V", "affirmativeTextCta", "", "getAffirmativeTextCta", "()Ljava/lang/String;", "setAffirmativeTextCta", "(Ljava/lang/String;)V", "loadingLabel", "getLoadingLabel", "setLoadingLabel", "negativeTextCta", "getNegativeTextCta", "setNegativeTextCta", "unableToDisplayText", "getUnableToDisplayText", "setUnableToDisplayText", "unableToDisplayTitle", "getUnableToDisplayTitle", "setUnableToDisplayTitle", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DatePickerErrorData {

    @NotNull
    private String affirmativeTextCta = "";

    @NotNull
    private String loadingLabel = "";

    @NotNull
    private String negativeTextCta = "";

    @NotNull
    private String unableToDisplayText = "";

    @NotNull
    private String unableToDisplayTitle = "";

    @NotNull
    public final String getAffirmativeTextCta() {
        return this.affirmativeTextCta;
    }

    @NotNull
    public final String getLoadingLabel() {
        return this.loadingLabel;
    }

    @NotNull
    public final String getNegativeTextCta() {
        return this.negativeTextCta;
    }

    @NotNull
    public final String getUnableToDisplayText() {
        return this.unableToDisplayText;
    }

    @NotNull
    public final String getUnableToDisplayTitle() {
        return this.unableToDisplayTitle;
    }

    public final void setAffirmativeTextCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.affirmativeTextCta = str;
    }

    public final void setLoadingLabel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingLabel = str;
    }

    public final void setNegativeTextCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.negativeTextCta = str;
    }

    public final void setUnableToDisplayText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unableToDisplayText = str;
    }

    public final void setUnableToDisplayTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unableToDisplayTitle = str;
    }
}
