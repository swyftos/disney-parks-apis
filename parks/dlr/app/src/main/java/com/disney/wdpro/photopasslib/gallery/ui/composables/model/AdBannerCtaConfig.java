package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0014J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0014Jn\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0014J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b2\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b\u000e\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b:\u0010\u0014R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b;\u0010\u0014¨\u0006<"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "", "", "title", "Landroidx/compose/ui/graphics/i0;", "textColor", "backgroundColor", "", "sizeSp", "Ln3/e0;", "fontWeight", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "position", "", "isEnabled", "navigateTo", "navigationType", "<init>", "(Ljava/lang/String;JJFLn3/e0;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2-0d7_KjU", "()J", "component2", "component3-0d7_KjU", "component3", "component4", "()F", "component5", "()Ln3/e0;", "component6", "()Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "component7", "()Z", "component8", "component9", "copy-qi6gXK8", "(Ljava/lang/String;JJFLn3/e0;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;ZLjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "copy", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "J", "getTextColor-0d7_KjU", "getBackgroundColor-0d7_KjU", "F", "getSizeSp", "Ln3/e0;", "getFontWeight", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "getPosition", "Z", "getNavigateTo", "getNavigationType", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdBannerCtaConfig {
    public static final int $stable = 0;
    private final long backgroundColor;

    @NotNull
    private final e0 fontWeight;
    private final boolean isEnabled;

    @Nullable
    private final String navigateTo;

    @Nullable
    private final String navigationType;

    @NotNull
    private final GalleryBannerPosition position;
    private final float sizeSp;
    private final long textColor;

    @NotNull
    private final String title;

    public /* synthetic */ AdBannerCtaConfig(String str, long j, long j2, float f, e0 e0Var, GalleryBannerPosition galleryBannerPosition, boolean z, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, f, e0Var, galleryBannerPosition, z, str2, str3);
    }

    /* JADX INFO: renamed from: copy-qi6gXK8$default, reason: not valid java name */
    public static /* synthetic */ AdBannerCtaConfig m375copyqi6gXK8$default(AdBannerCtaConfig adBannerCtaConfig, String str, long j, long j2, float f, e0 e0Var, GalleryBannerPosition galleryBannerPosition, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adBannerCtaConfig.title;
        }
        if ((i & 2) != 0) {
            j = adBannerCtaConfig.textColor;
        }
        if ((i & 4) != 0) {
            j2 = adBannerCtaConfig.backgroundColor;
        }
        if ((i & 8) != 0) {
            f = adBannerCtaConfig.sizeSp;
        }
        if ((i & 16) != 0) {
            e0Var = adBannerCtaConfig.fontWeight;
        }
        if ((i & 32) != 0) {
            galleryBannerPosition = adBannerCtaConfig.position;
        }
        if ((i & 64) != 0) {
            z = adBannerCtaConfig.isEnabled;
        }
        if ((i & 128) != 0) {
            str2 = adBannerCtaConfig.navigateTo;
        }
        if ((i & 256) != 0) {
            str3 = adBannerCtaConfig.navigationType;
        }
        String str4 = str2;
        String str5 = str3;
        long j3 = j2;
        return adBannerCtaConfig.m378copyqi6gXK8(str, j, j3, f, e0Var, galleryBannerPosition, z, str4, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getSizeSp() {
        return this.sizeSp;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GalleryBannerPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNavigationType() {
        return this.navigationType;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-qi6gXK8, reason: not valid java name */
    public final AdBannerCtaConfig m378copyqi6gXK8(@NotNull String title, long textColor, long backgroundColor, float sizeSp, @NotNull e0 fontWeight, @NotNull GalleryBannerPosition position, boolean isEnabled, @Nullable String navigateTo, @Nullable String navigationType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(position, "position");
        return new AdBannerCtaConfig(title, textColor, backgroundColor, sizeSp, fontWeight, position, isEnabled, navigateTo, navigationType, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdBannerCtaConfig)) {
            return false;
        }
        AdBannerCtaConfig adBannerCtaConfig = (AdBannerCtaConfig) other;
        return Intrinsics.areEqual(this.title, adBannerCtaConfig.title) && i0.s(this.textColor, adBannerCtaConfig.textColor) && i0.s(this.backgroundColor, adBannerCtaConfig.backgroundColor) && Float.compare(this.sizeSp, adBannerCtaConfig.sizeSp) == 0 && Intrinsics.areEqual(this.fontWeight, adBannerCtaConfig.fontWeight) && this.position == adBannerCtaConfig.position && this.isEnabled == adBannerCtaConfig.isEnabled && Intrinsics.areEqual(this.navigateTo, adBannerCtaConfig.navigateTo) && Intrinsics.areEqual(this.navigationType, adBannerCtaConfig.navigationType);
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m379getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    @NotNull
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    public final String getNavigationType() {
        return this.navigationType;
    }

    @NotNull
    public final GalleryBannerPosition getPosition() {
        return this.position;
    }

    public final float getSizeSp() {
        return this.sizeSp;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m380getTextColor0d7_KjU() {
        return this.textColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.title.hashCode() * 31) + i0.y(this.textColor)) * 31) + i0.y(this.backgroundColor)) * 31) + Float.hashCode(this.sizeSp)) * 31) + this.fontWeight.hashCode()) * 31) + this.position.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        String str = this.navigateTo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.navigationType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "AdBannerCtaConfig(title=" + this.title + ", textColor=" + i0.z(this.textColor) + ", backgroundColor=" + i0.z(this.backgroundColor) + ", sizeSp=" + this.sizeSp + ", fontWeight=" + this.fontWeight + ", position=" + this.position + ", isEnabled=" + this.isEnabled + ", navigateTo=" + this.navigateTo + ", navigationType=" + this.navigationType + ")";
    }

    private AdBannerCtaConfig(String str, long j, long j2, float f, e0 e0Var, GalleryBannerPosition galleryBannerPosition, boolean z, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(e0Var, "fontWeight");
        Intrinsics.checkNotNullParameter(galleryBannerPosition, "position");
        this.title = str;
        this.textColor = j;
        this.backgroundColor = j2;
        this.sizeSp = f;
        this.fontWeight = e0Var;
        this.position = galleryBannerPosition;
        this.isEnabled = z;
        this.navigateTo = str2;
        this.navigationType = str3;
    }
}
