package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import androidx.compose.ui.graphics.i0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010$\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010%\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003¢\u0006\u0004\b)\u0010*Jp\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0018J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u0010!J\u001a\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b>\u0010!R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010&R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bB\u0010(R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010*¨\u0006E"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "", "", "text", "Landroidx/compose/ui/graphics/i0;", "color", "", "sizeSp", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "Lu3/j;", "textAlign", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "position", "", "constrainWidth", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerStyledSpan;", "styledSpans", "<init>", "(Ljava/lang/String;JFLn3/e0;IILcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;ZLjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2-0d7_KjU", "()J", "component2", "component3", "()F", "component4", "()Ln3/e0;", "component5-_-LCdwA", "()I", "component5", "component6-e0LSkKk", "component6", "component7", "()Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "component8", "()Z", "component9", "()Ljava/util/List;", "copy-0wvAKHw", "(Ljava/lang/String;JFLn3/e0;IILcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;ZLjava/util/List;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "copy", "toString", "", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "J", "getColor-0d7_KjU", "F", "getSizeSp", "Ln3/e0;", "getFontWeight", "I", "getFontStyle-_-LCdwA", "getTextAlign-e0LSkKk", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "getPosition", "Z", "getConstrainWidth", "Ljava/util/List;", "getStyledSpans", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdBannerTextConfig {
    public static final int $stable = 8;
    private final long color;
    private final boolean constrainWidth;
    private final int fontStyle;

    @NotNull
    private final e0 fontWeight;

    @NotNull
    private final GalleryBannerPosition position;
    private final float sizeSp;

    @NotNull
    private final List<AdBannerStyledSpan> styledSpans;

    @NotNull
    private final String text;
    private final int textAlign;

    public /* synthetic */ AdBannerTextConfig(String str, long j, float f, e0 e0Var, int i, int i2, GalleryBannerPosition galleryBannerPosition, boolean z, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, f, e0Var, i, i2, galleryBannerPosition, z, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-0wvAKHw$default, reason: not valid java name */
    public static /* synthetic */ AdBannerTextConfig m385copy0wvAKHw$default(AdBannerTextConfig adBannerTextConfig, String str, long j, float f, e0 e0Var, int i, int i2, GalleryBannerPosition galleryBannerPosition, boolean z, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = adBannerTextConfig.text;
        }
        if ((i3 & 2) != 0) {
            j = adBannerTextConfig.color;
        }
        if ((i3 & 4) != 0) {
            f = adBannerTextConfig.sizeSp;
        }
        if ((i3 & 8) != 0) {
            e0Var = adBannerTextConfig.fontWeight;
        }
        if ((i3 & 16) != 0) {
            i = adBannerTextConfig.fontStyle;
        }
        if ((i3 & 32) != 0) {
            i2 = adBannerTextConfig.textAlign;
        }
        if ((i3 & 64) != 0) {
            galleryBannerPosition = adBannerTextConfig.position;
        }
        if ((i3 & 128) != 0) {
            z = adBannerTextConfig.constrainWidth;
        }
        if ((i3 & 256) != 0) {
            list = adBannerTextConfig.styledSpans;
        }
        boolean z2 = z;
        List list2 = list;
        GalleryBannerPosition galleryBannerPosition2 = galleryBannerPosition;
        int i4 = i;
        float f2 = f;
        return adBannerTextConfig.m389copy0wvAKHw(str, j, f2, e0Var, i4, i2, galleryBannerPosition2, z2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSizeSp() {
        return this.sizeSp;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component5-_-LCdwA, reason: not valid java name and from getter */
    public final int getFontStyle() {
        return this.fontStyle;
    }

    /* JADX INFO: renamed from: component6-e0LSkKk, reason: not valid java name and from getter */
    public final int getTextAlign() {
        return this.textAlign;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GalleryBannerPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getConstrainWidth() {
        return this.constrainWidth;
    }

    @NotNull
    public final List<AdBannerStyledSpan> component9() {
        return this.styledSpans;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-0wvAKHw, reason: not valid java name */
    public final AdBannerTextConfig m389copy0wvAKHw(@NotNull String text, long color, float sizeSp, @NotNull e0 fontWeight, int fontStyle, int textAlign, @NotNull GalleryBannerPosition position, boolean constrainWidth, @NotNull List<AdBannerStyledSpan> styledSpans) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(styledSpans, "styledSpans");
        return new AdBannerTextConfig(text, color, sizeSp, fontWeight, fontStyle, textAlign, position, constrainWidth, styledSpans, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdBannerTextConfig)) {
            return false;
        }
        AdBannerTextConfig adBannerTextConfig = (AdBannerTextConfig) other;
        return Intrinsics.areEqual(this.text, adBannerTextConfig.text) && i0.s(this.color, adBannerTextConfig.color) && Float.compare(this.sizeSp, adBannerTextConfig.sizeSp) == 0 && Intrinsics.areEqual(this.fontWeight, adBannerTextConfig.fontWeight) && z.f(this.fontStyle, adBannerTextConfig.fontStyle) && j.k(this.textAlign, adBannerTextConfig.textAlign) && this.position == adBannerTextConfig.position && this.constrainWidth == adBannerTextConfig.constrainWidth && Intrinsics.areEqual(this.styledSpans, adBannerTextConfig.styledSpans);
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m390getColor0d7_KjU() {
        return this.color;
    }

    public final boolean getConstrainWidth() {
        return this.constrainWidth;
    }

    /* JADX INFO: renamed from: getFontStyle-_-LCdwA, reason: not valid java name */
    public final int m391getFontStyle_LCdwA() {
        return this.fontStyle;
    }

    @NotNull
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    @NotNull
    public final GalleryBannerPosition getPosition() {
        return this.position;
    }

    public final float getSizeSp() {
        return this.sizeSp;
    }

    @NotNull
    public final List<AdBannerStyledSpan> getStyledSpans() {
        return this.styledSpans;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: getTextAlign-e0LSkKk, reason: not valid java name */
    public final int m392getTextAligne0LSkKk() {
        return this.textAlign;
    }

    public int hashCode() {
        return (((((((((((((((this.text.hashCode() * 31) + i0.y(this.color)) * 31) + Float.hashCode(this.sizeSp)) * 31) + this.fontWeight.hashCode()) * 31) + z.g(this.fontStyle)) * 31) + j.l(this.textAlign)) * 31) + this.position.hashCode()) * 31) + Boolean.hashCode(this.constrainWidth)) * 31) + this.styledSpans.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdBannerTextConfig(text=" + this.text + ", color=" + i0.z(this.color) + ", sizeSp=" + this.sizeSp + ", fontWeight=" + this.fontWeight + ", fontStyle=" + z.h(this.fontStyle) + ", textAlign=" + j.m(this.textAlign) + ", position=" + this.position + ", constrainWidth=" + this.constrainWidth + ", styledSpans=" + this.styledSpans + ")";
    }

    private AdBannerTextConfig(String str, long j, float f, e0 e0Var, int i, int i2, GalleryBannerPosition galleryBannerPosition, boolean z, List<AdBannerStyledSpan> list) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(e0Var, "fontWeight");
        Intrinsics.checkNotNullParameter(galleryBannerPosition, "position");
        Intrinsics.checkNotNullParameter(list, "styledSpans");
        this.text = str;
        this.color = j;
        this.sizeSp = f;
        this.fontWeight = e0Var;
        this.fontStyle = i;
        this.textAlign = i2;
        this.position = galleryBannerPosition;
        this.constrainWidth = z;
        this.styledSpans = list;
    }
}
