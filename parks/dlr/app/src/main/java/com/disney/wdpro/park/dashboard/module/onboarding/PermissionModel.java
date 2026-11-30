package com.disney.wdpro.park.dashboard.module.onboarding;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.module.onboarding.p, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b)\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b*\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b+\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b,\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b-\u0010\u0018R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "", "", "id", "startGradient", "endGradient", "imageRef", "imagePlaceholder", "imageAccessibility", "subtitleCtaUrl", "subtitleCtaIcon", "subtitleCtaAnalytics", "primaryCtaUrl", "primaryCtaCompletedIcon", "primaryCtaAnalytics", "secondaryCtaAnalytics", "", "Lcom/disney/wdpro/park/dashboard/module/onboarding/j;", "itemGuestStage", "", "serviceResponseValues", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "j", "a", "d", "getImagePlaceholder", "c", "m", "l", "k", "h", "g", "f", "getSecondaryCtaAnalytics", "Ljava/util/List;", "e", "()Ljava/util/List;", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PermissionModel {
    public static final int $stable = 8;

    @NotNull
    private final String endGradient;

    @NotNull
    private final String id;

    @NotNull
    private final String imageAccessibility;

    @NotNull
    private final String imagePlaceholder;

    @NotNull
    private final String imageRef;

    @NotNull
    private final List<GuestStageTextModel> itemGuestStage;

    @NotNull
    private final String primaryCtaAnalytics;

    @NotNull
    private final String primaryCtaCompletedIcon;

    @NotNull
    private final String primaryCtaUrl;

    @NotNull
    private final String secondaryCtaAnalytics;

    @Nullable
    private final Map<String, String> serviceResponseValues;

    @NotNull
    private final String startGradient;

    @Nullable
    private final String subtitleCtaAnalytics;

    @Nullable
    private final String subtitleCtaIcon;

    @Nullable
    private final String subtitleCtaUrl;

    public PermissionModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull List<GuestStageTextModel> list, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "startGradient");
        Intrinsics.checkNotNullParameter(str3, "endGradient");
        Intrinsics.checkNotNullParameter(str4, "imageRef");
        Intrinsics.checkNotNullParameter(str5, "imagePlaceholder");
        Intrinsics.checkNotNullParameter(str6, "imageAccessibility");
        Intrinsics.checkNotNullParameter(str10, "primaryCtaUrl");
        Intrinsics.checkNotNullParameter(str11, "primaryCtaCompletedIcon");
        Intrinsics.checkNotNullParameter(str12, "primaryCtaAnalytics");
        Intrinsics.checkNotNullParameter(str13, "secondaryCtaAnalytics");
        Intrinsics.checkNotNullParameter(list, "itemGuestStage");
        this.id = str;
        this.startGradient = str2;
        this.endGradient = str3;
        this.imageRef = str4;
        this.imagePlaceholder = str5;
        this.imageAccessibility = str6;
        this.subtitleCtaUrl = str7;
        this.subtitleCtaIcon = str8;
        this.subtitleCtaAnalytics = str9;
        this.primaryCtaUrl = str10;
        this.primaryCtaCompletedIcon = str11;
        this.primaryCtaAnalytics = str12;
        this.secondaryCtaAnalytics = str13;
        this.itemGuestStage = list;
        this.serviceResponseValues = map;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndGradient() {
        return this.endGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getImageRef() {
        return this.imageRef;
    }

    @NotNull
    public final List<GuestStageTextModel> e() {
        return this.itemGuestStage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionModel)) {
            return false;
        }
        PermissionModel permissionModel = (PermissionModel) other;
        return Intrinsics.areEqual(this.id, permissionModel.id) && Intrinsics.areEqual(this.startGradient, permissionModel.startGradient) && Intrinsics.areEqual(this.endGradient, permissionModel.endGradient) && Intrinsics.areEqual(this.imageRef, permissionModel.imageRef) && Intrinsics.areEqual(this.imagePlaceholder, permissionModel.imagePlaceholder) && Intrinsics.areEqual(this.imageAccessibility, permissionModel.imageAccessibility) && Intrinsics.areEqual(this.subtitleCtaUrl, permissionModel.subtitleCtaUrl) && Intrinsics.areEqual(this.subtitleCtaIcon, permissionModel.subtitleCtaIcon) && Intrinsics.areEqual(this.subtitleCtaAnalytics, permissionModel.subtitleCtaAnalytics) && Intrinsics.areEqual(this.primaryCtaUrl, permissionModel.primaryCtaUrl) && Intrinsics.areEqual(this.primaryCtaCompletedIcon, permissionModel.primaryCtaCompletedIcon) && Intrinsics.areEqual(this.primaryCtaAnalytics, permissionModel.primaryCtaAnalytics) && Intrinsics.areEqual(this.secondaryCtaAnalytics, permissionModel.secondaryCtaAnalytics) && Intrinsics.areEqual(this.itemGuestStage, permissionModel.itemGuestStage) && Intrinsics.areEqual(this.serviceResponseValues, permissionModel.serviceResponseValues);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPrimaryCtaAnalytics() {
        return this.primaryCtaAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPrimaryCtaCompletedIcon() {
        return this.primaryCtaCompletedIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPrimaryCtaUrl() {
        return this.primaryCtaUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.startGradient.hashCode()) * 31) + this.endGradient.hashCode()) * 31) + this.imageRef.hashCode()) * 31) + this.imagePlaceholder.hashCode()) * 31) + this.imageAccessibility.hashCode()) * 31;
        String str = this.subtitleCtaUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitleCtaIcon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitleCtaAnalytics;
        int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.primaryCtaUrl.hashCode()) * 31) + this.primaryCtaCompletedIcon.hashCode()) * 31) + this.primaryCtaAnalytics.hashCode()) * 31) + this.secondaryCtaAnalytics.hashCode()) * 31) + this.itemGuestStage.hashCode()) * 31;
        Map<String, String> map = this.serviceResponseValues;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    public final Map<String, String> i() {
        return this.serviceResponseValues;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getStartGradient() {
        return this.startGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSubtitleCtaAnalytics() {
        return this.subtitleCtaAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSubtitleCtaIcon() {
        return this.subtitleCtaIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSubtitleCtaUrl() {
        return this.subtitleCtaUrl;
    }

    @NotNull
    public String toString() {
        return "PermissionModel(id=" + this.id + ", startGradient=" + this.startGradient + ", endGradient=" + this.endGradient + ", imageRef=" + this.imageRef + ", imagePlaceholder=" + this.imagePlaceholder + ", imageAccessibility=" + this.imageAccessibility + ", subtitleCtaUrl=" + this.subtitleCtaUrl + ", subtitleCtaIcon=" + this.subtitleCtaIcon + ", subtitleCtaAnalytics=" + this.subtitleCtaAnalytics + ", primaryCtaUrl=" + this.primaryCtaUrl + ", primaryCtaCompletedIcon=" + this.primaryCtaCompletedIcon + ", primaryCtaAnalytics=" + this.primaryCtaAnalytics + ", secondaryCtaAnalytics=" + this.secondaryCtaAnalytics + ", itemGuestStage=" + this.itemGuestStage + ", serviceResponseValues=" + this.serviceResponseValues + ")";
    }
}
