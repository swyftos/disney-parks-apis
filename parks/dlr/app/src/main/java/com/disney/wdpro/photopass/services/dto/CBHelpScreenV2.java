package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "Ljava/io/Serializable;", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "closeIcon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "itemNavigationIcon", "sections", "", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Section;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getCloseIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getItemNavigationIcon", "getSections", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBHelpScreenV2 implements Serializable {

    @Nullable
    private final CBMedia closeIcon;

    @Nullable
    private final CBMedia itemNavigationIcon;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final List<CBHelpScreenV2Section> sections;

    @JsonCreator
    public CBHelpScreenV2() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBHelpScreenV2 copy$default(CBHelpScreenV2 cBHelpScreenV2, CBText cBText, CBAnalytics cBAnalytics, CBMedia cBMedia, CBMedia cBMedia2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBHelpScreenV2.screenTitle;
        }
        if ((i & 2) != 0) {
            cBAnalytics = cBHelpScreenV2.screenAnalytics;
        }
        if ((i & 4) != 0) {
            cBMedia = cBHelpScreenV2.closeIcon;
        }
        if ((i & 8) != 0) {
            cBMedia2 = cBHelpScreenV2.itemNavigationIcon;
        }
        if ((i & 16) != 0) {
            list = cBHelpScreenV2.sections;
        }
        List list2 = list;
        CBMedia cBMedia3 = cBMedia;
        return cBHelpScreenV2.copy(cBText, cBAnalytics, cBMedia3, cBMedia2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBMedia getCloseIcon() {
        return this.closeIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBMedia getItemNavigationIcon() {
        return this.itemNavigationIcon;
    }

    @Nullable
    public final List<CBHelpScreenV2Section> component5() {
        return this.sections;
    }

    @NotNull
    public final CBHelpScreenV2 copy(@JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("closeIcon") @Nullable CBMedia closeIcon, @JsonProperty("itemNavigationIcon") @Nullable CBMedia itemNavigationIcon, @JsonProperty("sections") @Nullable List<CBHelpScreenV2Section> sections) {
        return new CBHelpScreenV2(screenTitle, screenAnalytics, closeIcon, itemNavigationIcon, sections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBHelpScreenV2)) {
            return false;
        }
        CBHelpScreenV2 cBHelpScreenV2 = (CBHelpScreenV2) other;
        return Intrinsics.areEqual(this.screenTitle, cBHelpScreenV2.screenTitle) && Intrinsics.areEqual(this.screenAnalytics, cBHelpScreenV2.screenAnalytics) && Intrinsics.areEqual(this.closeIcon, cBHelpScreenV2.closeIcon) && Intrinsics.areEqual(this.itemNavigationIcon, cBHelpScreenV2.itemNavigationIcon) && Intrinsics.areEqual(this.sections, cBHelpScreenV2.sections);
    }

    @Nullable
    public final CBMedia getCloseIcon() {
        return this.closeIcon;
    }

    @Nullable
    public final CBMedia getItemNavigationIcon() {
        return this.itemNavigationIcon;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final List<CBHelpScreenV2Section> getSections() {
        return this.sections;
    }

    public int hashCode() {
        CBText cBText = this.screenTitle;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode2 = (iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBMedia cBMedia = this.closeIcon;
        int iHashCode3 = (iHashCode2 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBMedia cBMedia2 = this.itemNavigationIcon;
        int iHashCode4 = (iHashCode3 + (cBMedia2 == null ? 0 : cBMedia2.hashCode())) * 31;
        List<CBHelpScreenV2Section> list = this.sections;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBHelpScreenV2(screenTitle=" + this.screenTitle + ", screenAnalytics=" + this.screenAnalytics + ", closeIcon=" + this.closeIcon + ", itemNavigationIcon=" + this.itemNavigationIcon + ", sections=" + this.sections + ")";
    }

    @JsonCreator
    public CBHelpScreenV2(@JsonProperty("screenTitle") @Nullable CBText cBText, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("closeIcon") @Nullable CBMedia cBMedia, @JsonProperty("itemNavigationIcon") @Nullable CBMedia cBMedia2, @JsonProperty("sections") @Nullable List<CBHelpScreenV2Section> list) {
        this.screenTitle = cBText;
        this.screenAnalytics = cBAnalytics;
        this.closeIcon = cBMedia;
        this.itemNavigationIcon = cBMedia2;
        this.sections = list;
    }

    public /* synthetic */ CBHelpScreenV2(CBText cBText, CBAnalytics cBAnalytics, CBMedia cBMedia, CBMedia cBMedia2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBAnalytics, (i & 4) != 0 ? null : cBMedia, (i & 8) != 0 ? null : cBMedia2, (i & 16) != 0 ? null : list);
    }
}
