package com.disney.wdpro.support.dashboard;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "", "footerDescription", "", "footerDescriptionIcon", "footerBackgroundColor", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "footerDescriptionIconBackgroundColor", "footerDescriptionIconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;)V", "getFooterDescription", "()Ljava/lang/String;", "getFooterDescriptionIcon", "getFooterBackgroundColor", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getFooterDescriptionIconBackgroundColor", "getFooterDescriptionIconColor", "equals", "", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommendarCardFooter {
    public static final int $stable = 8;

    @Nullable
    private final String footerBackgroundColor;

    @Nullable
    private final String footerDescription;

    @Nullable
    private final String footerDescriptionIcon;

    @Nullable
    private final String footerDescriptionIconBackgroundColor;

    @Nullable
    private final String footerDescriptionIconColor;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @JsonCreator
    public RecommendarCardFooter() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ RecommendarCardFooter copy$default(RecommendarCardFooter recommendarCardFooter, String str, String str2, String str3, CTA cta, CTA cta2, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendarCardFooter.footerDescription;
        }
        if ((i & 2) != 0) {
            str2 = recommendarCardFooter.footerDescriptionIcon;
        }
        if ((i & 4) != 0) {
            str3 = recommendarCardFooter.footerBackgroundColor;
        }
        if ((i & 8) != 0) {
            cta = recommendarCardFooter.primaryCta;
        }
        if ((i & 16) != 0) {
            cta2 = recommendarCardFooter.secondaryCta;
        }
        if ((i & 32) != 0) {
            str4 = recommendarCardFooter.footerDescriptionIconBackgroundColor;
        }
        if ((i & 64) != 0) {
            str5 = recommendarCardFooter.footerDescriptionIconColor;
        }
        String str6 = str4;
        String str7 = str5;
        CTA cta3 = cta2;
        String str8 = str3;
        return recommendarCardFooter.copy(str, str2, str8, cta, cta3, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFooterDescription() {
        return this.footerDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFooterDescriptionIcon() {
        return this.footerDescriptionIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFooterBackgroundColor() {
        return this.footerBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFooterDescriptionIconBackgroundColor() {
        return this.footerDescriptionIconBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFooterDescriptionIconColor() {
        return this.footerDescriptionIconColor;
    }

    @NotNull
    public final RecommendarCardFooter copy(@JsonProperty("footerDescription") @Nullable String footerDescription, @JsonProperty("footerDescriptionIcon") @Nullable String footerDescriptionIcon, @JsonProperty("footerBackgroundColor") @Nullable String footerBackgroundColor, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("footerDescriptionIconBackgroundColor") @Nullable String footerDescriptionIconBackgroundColor, @JsonProperty("footerDescriptionIconColor") @Nullable String footerDescriptionIconColor) {
        return new RecommendarCardFooter(footerDescription, footerDescriptionIcon, footerBackgroundColor, primaryCta, secondaryCta, footerDescriptionIconBackgroundColor, footerDescriptionIconColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RecommendarCardFooter.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.RecommendarCardFooter");
        RecommendarCardFooter recommendarCardFooter = (RecommendarCardFooter) other;
        return Intrinsics.areEqual(this.footerDescription, recommendarCardFooter.footerDescription) && Intrinsics.areEqual(this.footerDescriptionIcon, recommendarCardFooter.footerDescriptionIcon) && Intrinsics.areEqual(this.footerDescriptionIconBackgroundColor, recommendarCardFooter.footerDescriptionIconBackgroundColor) && Intrinsics.areEqual(this.footerDescriptionIconColor, recommendarCardFooter.footerDescriptionIconColor) && Intrinsics.areEqual(this.footerBackgroundColor, recommendarCardFooter.footerBackgroundColor) && Intrinsics.areEqual(this.primaryCta, recommendarCardFooter.primaryCta) && Intrinsics.areEqual(this.secondaryCta, recommendarCardFooter.secondaryCta);
    }

    @Nullable
    public final String getFooterBackgroundColor() {
        return this.footerBackgroundColor;
    }

    @Nullable
    public final String getFooterDescription() {
        return this.footerDescription;
    }

    @Nullable
    public final String getFooterDescriptionIcon() {
        return this.footerDescriptionIcon;
    }

    @Nullable
    public final String getFooterDescriptionIconBackgroundColor() {
        return this.footerDescriptionIconBackgroundColor;
    }

    @Nullable
    public final String getFooterDescriptionIconColor() {
        return this.footerDescriptionIconColor;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public int hashCode() {
        String str = this.footerDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.footerDescriptionIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.footerBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode5 = (iHashCode4 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str4 = this.footerDescriptionIconBackgroundColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.footerDescriptionIconColor;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommendarCardFooter(footerDescription=" + this.footerDescription + ", footerDescriptionIcon=" + this.footerDescriptionIcon + ", footerBackgroundColor=" + this.footerBackgroundColor + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", footerDescriptionIconBackgroundColor=" + this.footerDescriptionIconBackgroundColor + ", footerDescriptionIconColor=" + this.footerDescriptionIconColor + ")";
    }

    @JsonCreator
    public RecommendarCardFooter(@JsonProperty("footerDescription") @Nullable String str, @JsonProperty("footerDescriptionIcon") @Nullable String str2, @JsonProperty("footerBackgroundColor") @Nullable String str3, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("footerDescriptionIconBackgroundColor") @Nullable String str4, @JsonProperty("footerDescriptionIconColor") @Nullable String str5) {
        this.footerDescription = str;
        this.footerDescriptionIcon = str2;
        this.footerBackgroundColor = str3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.footerDescriptionIconBackgroundColor = str4;
        this.footerDescriptionIconColor = str5;
    }

    public /* synthetic */ RecommendarCardFooter(String str, String str2, String str3, CTA cta, CTA cta2, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : cta, (i & 16) != 0 ? null : cta2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
    }
}
