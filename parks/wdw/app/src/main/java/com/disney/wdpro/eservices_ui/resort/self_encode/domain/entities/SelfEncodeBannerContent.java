package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "descriptionAccessibility", "cta", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeCTABanner;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getCta", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SelfEncodeBannerContent {

    @NotNull
    private final List<SelfEncodeCTABanner> cta;

    @NotNull
    private final String description;

    @NotNull
    private final String descriptionAccessibility;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    /* JADX WARN: Multi-variable type inference failed */
    public SelfEncodeBannerContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<? extends SelfEncodeCTABanner> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "descriptionAccessibility");
        Intrinsics.checkNotNullParameter(list, "cta");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.descriptionAccessibility = str4;
        this.cta = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfEncodeBannerContent copy$default(SelfEncodeBannerContent selfEncodeBannerContent, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = selfEncodeBannerContent.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = selfEncodeBannerContent.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = selfEncodeBannerContent.getDescription();
        }
        if ((i & 8) != 0) {
            str4 = selfEncodeBannerContent.getDescriptionAccessibility();
        }
        if ((i & 16) != 0) {
            list = selfEncodeBannerContent.getCta();
        }
        List list2 = list;
        String str5 = str3;
        return selfEncodeBannerContent.copy(str, str2, str5, str4, list2);
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final String component4() {
        return getDescriptionAccessibility();
    }

    @NotNull
    public final List<SelfEncodeCTABanner> component5() {
        return getCta();
    }

    @NotNull
    public final SelfEncodeBannerContent copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String descriptionAccessibility, @NotNull List<? extends SelfEncodeCTABanner> cta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(descriptionAccessibility, "descriptionAccessibility");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new SelfEncodeBannerContent(title, titleAccessibility, description, descriptionAccessibility, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfEncodeBannerContent)) {
            return false;
        }
        SelfEncodeBannerContent selfEncodeBannerContent = (SelfEncodeBannerContent) other;
        return Intrinsics.areEqual(getTitle(), selfEncodeBannerContent.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), selfEncodeBannerContent.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), selfEncodeBannerContent.getDescription()) && Intrinsics.areEqual(getDescriptionAccessibility(), selfEncodeBannerContent.getDescriptionAccessibility()) && Intrinsics.areEqual(getCta(), selfEncodeBannerContent.getCta());
    }

    @NotNull
    public List<SelfEncodeCTABanner> getCta() {
        return this.cta;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        return (((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getDescriptionAccessibility().hashCode()) * 31) + getCta().hashCode();
    }

    @NotNull
    public String toString() {
        return "SelfEncodeBannerContent(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", descriptionAccessibility=" + getDescriptionAccessibility() + ", cta=" + getCta() + ")";
    }
}
