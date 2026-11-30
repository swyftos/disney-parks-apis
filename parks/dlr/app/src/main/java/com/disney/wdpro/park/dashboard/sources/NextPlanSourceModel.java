package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.sources.g0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b(\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b)\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b\u000f\u0010+R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b/\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/g0;", "", "", "facilityId", "title", "subtitle", "accessibleSubtitle", "minitext", "redeemText", "moduleName", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageRef", "reservationDetailLink", "primaryActionLink", "", "isDas", "Ljava/util/Date;", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Date;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFacilityId", "getTitle", "getSubtitle", "getAccessibleSubtitle", "getMinitext", "getRedeemText", "getModuleName", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageRef", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getReservationDetailLink", "getPrimaryActionLink", "Z", "()Z", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NextPlanSourceModel {
    public static final int $stable = 8;

    @NotNull
    private final String accessibleSubtitle;

    @Nullable
    private final Date endDate;

    @NotNull
    private final String facilityId;

    @Nullable
    private final ImageDefinition imageRef;
    private final boolean isDas;

    @NotNull
    private final String minitext;

    @NotNull
    private final String moduleName;

    @Nullable
    private final String primaryActionLink;

    @Nullable
    private final String redeemText;

    @Nullable
    private final String reservationDetailLink;

    @Nullable
    private final Date startDate;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public NextPlanSourceModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @NotNull String str7, @Nullable ImageDefinition imageDefinition, @Nullable String str8, @Nullable String str9, boolean z, @Nullable Date date, @Nullable Date date2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str4, "accessibleSubtitle");
        Intrinsics.checkNotNullParameter(str5, "minitext");
        Intrinsics.checkNotNullParameter(str7, "moduleName");
        this.facilityId = str;
        this.title = str2;
        this.subtitle = str3;
        this.accessibleSubtitle = str4;
        this.minitext = str5;
        this.redeemText = str6;
        this.moduleName = str7;
        this.imageRef = imageDefinition;
        this.reservationDetailLink = str8;
        this.primaryActionLink = str9;
        this.isDas = z;
        this.startDate = date;
        this.endDate = date2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextPlanSourceModel)) {
            return false;
        }
        NextPlanSourceModel nextPlanSourceModel = (NextPlanSourceModel) other;
        return Intrinsics.areEqual(this.facilityId, nextPlanSourceModel.facilityId) && Intrinsics.areEqual(this.title, nextPlanSourceModel.title) && Intrinsics.areEqual(this.subtitle, nextPlanSourceModel.subtitle) && Intrinsics.areEqual(this.accessibleSubtitle, nextPlanSourceModel.accessibleSubtitle) && Intrinsics.areEqual(this.minitext, nextPlanSourceModel.minitext) && Intrinsics.areEqual(this.redeemText, nextPlanSourceModel.redeemText) && Intrinsics.areEqual(this.moduleName, nextPlanSourceModel.moduleName) && Intrinsics.areEqual(this.imageRef, nextPlanSourceModel.imageRef) && Intrinsics.areEqual(this.reservationDetailLink, nextPlanSourceModel.reservationDetailLink) && Intrinsics.areEqual(this.primaryActionLink, nextPlanSourceModel.primaryActionLink) && this.isDas == nextPlanSourceModel.isDas && Intrinsics.areEqual(this.startDate, nextPlanSourceModel.startDate) && Intrinsics.areEqual(this.endDate, nextPlanSourceModel.endDate);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.facilityId.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.accessibleSubtitle.hashCode()) * 31) + this.minitext.hashCode()) * 31;
        String str = this.redeemText;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.moduleName.hashCode()) * 31;
        ImageDefinition imageDefinition = this.imageRef;
        int iHashCode3 = (iHashCode2 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        String str2 = this.reservationDetailLink;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryActionLink;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isDas)) * 31;
        Date date = this.startDate;
        int iHashCode6 = (iHashCode5 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endDate;
        return iHashCode6 + (date2 != null ? date2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NextPlanSourceModel(facilityId=" + this.facilityId + ", title=" + this.title + ", subtitle=" + this.subtitle + ", accessibleSubtitle=" + this.accessibleSubtitle + ", minitext=" + this.minitext + ", redeemText=" + this.redeemText + ", moduleName=" + this.moduleName + ", imageRef=" + this.imageRef + ", reservationDetailLink=" + this.reservationDetailLink + ", primaryActionLink=" + this.primaryActionLink + ", isDas=" + this.isDas + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
