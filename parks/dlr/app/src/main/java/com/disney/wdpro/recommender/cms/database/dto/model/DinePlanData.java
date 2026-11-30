package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\t¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DinePlanData;", "", "<init>", "()V", "cancelWalkUpDescription", "", "getCancelWalkUpDescription", "()Ljava/lang/String;", "setCancelWalkUpDescription", "(Ljava/lang/String;)V", "checkInEarlyBufferMinutes", "", "getCheckInEarlyBufferMinutes", "()I", "setCheckInEarlyBufferMinutes", "(I)V", "checkInLateBufferMinutes", "getCheckInLateBufferMinutes", "setCheckInLateBufferMinutes", "checkInPrimaryCta", "getCheckInPrimaryCta", "setCheckInPrimaryCta", "checkInPrimaryCtaDeepLink", "getCheckInPrimaryCtaDeepLink", "setCheckInPrimaryCtaDeepLink", "checkInPrimaryCtaDeepLinkParam", "getCheckInPrimaryCtaDeepLinkParam", "setCheckInPrimaryCtaDeepLinkParam", "checkAvailabilityPrimaryCta", "getCheckAvailabilityPrimaryCta", "setCheckAvailabilityPrimaryCta", "checkAvailabilityPrimaryCtaDeepLink", "getCheckAvailabilityPrimaryCtaDeepLink", "setCheckAvailabilityPrimaryCtaDeepLink", "timeAddedDescription", "getTimeAddedDescription", "setTimeAddedDescription", "viewMenuPrimaryCta", "getViewMenuPrimaryCta", "setViewMenuPrimaryCta", "viewMenuPrimaryCtaDeepLink", "getViewMenuPrimaryCtaDeepLink", "setViewMenuPrimaryCtaDeepLink", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DinePlanData {
    private int checkInEarlyBufferMinutes;
    private int checkInLateBufferMinutes;

    @NotNull
    private String cancelWalkUpDescription = "";

    @NotNull
    private String checkInPrimaryCta = "";

    @NotNull
    private String checkInPrimaryCtaDeepLink = "";

    @NotNull
    private String checkInPrimaryCtaDeepLinkParam = "";

    @NotNull
    private String checkAvailabilityPrimaryCta = "";

    @NotNull
    private String checkAvailabilityPrimaryCtaDeepLink = "";

    @NotNull
    private String timeAddedDescription = "";

    @NotNull
    private String viewMenuPrimaryCta = "";

    @NotNull
    private String viewMenuPrimaryCtaDeepLink = "";

    @NotNull
    public final String getCancelWalkUpDescription() {
        return this.cancelWalkUpDescription;
    }

    @NotNull
    public final String getCheckAvailabilityPrimaryCta() {
        return this.checkAvailabilityPrimaryCta;
    }

    @NotNull
    public final String getCheckAvailabilityPrimaryCtaDeepLink() {
        return this.checkAvailabilityPrimaryCtaDeepLink;
    }

    public final int getCheckInEarlyBufferMinutes() {
        return this.checkInEarlyBufferMinutes;
    }

    public final int getCheckInLateBufferMinutes() {
        return this.checkInLateBufferMinutes;
    }

    @NotNull
    public final String getCheckInPrimaryCta() {
        return this.checkInPrimaryCta;
    }

    @NotNull
    public final String getCheckInPrimaryCtaDeepLink() {
        return this.checkInPrimaryCtaDeepLink;
    }

    @NotNull
    public final String getCheckInPrimaryCtaDeepLinkParam() {
        return this.checkInPrimaryCtaDeepLinkParam;
    }

    @NotNull
    public final String getTimeAddedDescription() {
        return this.timeAddedDescription;
    }

    @NotNull
    public final String getViewMenuPrimaryCta() {
        return this.viewMenuPrimaryCta;
    }

    @NotNull
    public final String getViewMenuPrimaryCtaDeepLink() {
        return this.viewMenuPrimaryCtaDeepLink;
    }

    public final void setCancelWalkUpDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancelWalkUpDescription = str;
    }

    public final void setCheckAvailabilityPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkAvailabilityPrimaryCta = str;
    }

    public final void setCheckAvailabilityPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkAvailabilityPrimaryCtaDeepLink = str;
    }

    public final void setCheckInEarlyBufferMinutes(int i) {
        this.checkInEarlyBufferMinutes = i;
    }

    public final void setCheckInLateBufferMinutes(int i) {
        this.checkInLateBufferMinutes = i;
    }

    public final void setCheckInPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkInPrimaryCta = str;
    }

    public final void setCheckInPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkInPrimaryCtaDeepLink = str;
    }

    public final void setCheckInPrimaryCtaDeepLinkParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkInPrimaryCtaDeepLinkParam = str;
    }

    public final void setTimeAddedDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeAddedDescription = str;
    }

    public final void setViewMenuPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewMenuPrimaryCta = str;
    }

    public final void setViewMenuPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewMenuPrimaryCtaDeepLink = str;
    }
}
