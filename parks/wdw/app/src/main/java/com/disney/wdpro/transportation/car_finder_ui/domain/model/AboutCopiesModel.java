package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "", "title", "", "description", "icon", "secondaryButtonTitle", "sponsorText", "sponsorImage", "sponsorAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getIcon", "getSecondaryButtonTitle", "getSponsorText", "getSponsorImage", "getSponsorAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class AboutCopiesModel {

    @Nullable
    private final String description;

    @Nullable
    private final String icon;

    @Nullable
    private final String secondaryButtonTitle;

    @Nullable
    private final String sponsorAccessibility;

    @Nullable
    private final String sponsorImage;

    @Nullable
    private final String sponsorText;

    @Nullable
    private final String title;

    public AboutCopiesModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ AboutCopiesModel copy$default(AboutCopiesModel aboutCopiesModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = aboutCopiesModel.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = aboutCopiesModel.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = aboutCopiesModel.getIcon();
        }
        if ((i & 8) != 0) {
            str4 = aboutCopiesModel.getSecondaryButtonTitle();
        }
        if ((i & 16) != 0) {
            str5 = aboutCopiesModel.getSponsorText();
        }
        if ((i & 32) != 0) {
            str6 = aboutCopiesModel.getSponsorImage();
        }
        if ((i & 64) != 0) {
            str7 = aboutCopiesModel.getSponsorAccessibility();
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return aboutCopiesModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final String component2() {
        return getDescription();
    }

    @Nullable
    public final String component3() {
        return getIcon();
    }

    @Nullable
    public final String component4() {
        return getSecondaryButtonTitle();
    }

    @Nullable
    public final String component5() {
        return getSponsorText();
    }

    @Nullable
    public final String component6() {
        return getSponsorImage();
    }

    @Nullable
    public final String component7() {
        return getSponsorAccessibility();
    }

    @NotNull
    public final AboutCopiesModel copy(@Nullable String title, @Nullable String description, @Nullable String icon, @Nullable String secondaryButtonTitle, @Nullable String sponsorText, @Nullable String sponsorImage, @Nullable String sponsorAccessibility) {
        return new AboutCopiesModel(title, description, icon, secondaryButtonTitle, sponsorText, sponsorImage, sponsorAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AboutCopiesModel)) {
            return false;
        }
        AboutCopiesModel aboutCopiesModel = (AboutCopiesModel) other;
        return Intrinsics.areEqual(getTitle(), aboutCopiesModel.getTitle()) && Intrinsics.areEqual(getDescription(), aboutCopiesModel.getDescription()) && Intrinsics.areEqual(getIcon(), aboutCopiesModel.getIcon()) && Intrinsics.areEqual(getSecondaryButtonTitle(), aboutCopiesModel.getSecondaryButtonTitle()) && Intrinsics.areEqual(getSponsorText(), aboutCopiesModel.getSponsorText()) && Intrinsics.areEqual(getSponsorImage(), aboutCopiesModel.getSponsorImage()) && Intrinsics.areEqual(getSponsorAccessibility(), aboutCopiesModel.getSponsorAccessibility());
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @Nullable
    public String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    @Nullable
    public String getSponsorAccessibility() {
        return this.sponsorAccessibility;
    }

    @Nullable
    public String getSponsorImage() {
        return this.sponsorImage;
    }

    @Nullable
    public String getSponsorText() {
        return this.sponsorText;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getIcon() == null ? 0 : getIcon().hashCode())) * 31) + (getSecondaryButtonTitle() == null ? 0 : getSecondaryButtonTitle().hashCode())) * 31) + (getSponsorText() == null ? 0 : getSponsorText().hashCode())) * 31) + (getSponsorImage() == null ? 0 : getSponsorImage().hashCode())) * 31) + (getSponsorAccessibility() != null ? getSponsorAccessibility().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AboutCopiesModel(title=" + getTitle() + ", description=" + getDescription() + ", icon=" + getIcon() + ", secondaryButtonTitle=" + getSecondaryButtonTitle() + ", sponsorText=" + getSponsorText() + ", sponsorImage=" + getSponsorImage() + ", sponsorAccessibility=" + getSponsorAccessibility() + ")";
    }

    public AboutCopiesModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
        this.secondaryButtonTitle = str4;
        this.sponsorText = str5;
        this.sponsorImage = str6;
        this.sponsorAccessibility = str7;
    }

    public /* synthetic */ AboutCopiesModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
