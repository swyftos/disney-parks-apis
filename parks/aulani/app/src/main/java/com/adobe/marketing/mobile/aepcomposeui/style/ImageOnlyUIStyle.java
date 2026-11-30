package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageOnlyUIStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/ui/Alignment;)V", "getCardStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "getDismissButtonAlignment", "()Landroidx/compose/ui/Alignment;", "getDismissButtonStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "getImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "Builder", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ImageOnlyUIStyle {
    private static final AepCardStyle defaultCardStyle;
    private static final AepIconStyle defaultDismissButtonStyle;
    private final AepCardStyle cardStyle;
    private final Alignment dismissButtonAlignment;
    private final AepIconStyle dismissButtonStyle;
    private final AepImageStyle imageStyle;
    public static final int $stable = 8;
    private static final AepImageStyle defaultImageStyle = new AepImageStyle(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100)), null, Alignment.Companion.getCenter(), ContentScale.Companion.getFit(), null, null, 50, null);
    private static final Alignment defaultDismissButtonAlignment = Alignment.Companion.getTopEnd();

    public /* synthetic */ ImageOnlyUIStyle(AepCardStyle aepCardStyle, AepImageStyle aepImageStyle, AepIconStyle aepIconStyle, Alignment alignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepCardStyle, aepImageStyle, aepIconStyle, alignment);
    }

    private ImageOnlyUIStyle(AepCardStyle aepCardStyle, AepImageStyle aepImageStyle, AepIconStyle aepIconStyle, Alignment alignment) {
        this.cardStyle = aepCardStyle;
        this.imageStyle = aepImageStyle;
        this.dismissButtonStyle = aepIconStyle;
        this.dismissButtonAlignment = alignment;
    }

    public final AepCardStyle getCardStyle() {
        return this.cardStyle;
    }

    public final AepImageStyle getImageStyle() {
        return this.imageStyle;
    }

    public final AepIconStyle getDismissButtonStyle() {
        return this.dismissButtonStyle;
    }

    public final Alignment getDismissButtonAlignment() {
        return this.dismissButtonAlignment;
    }

    static {
        float f = 8;
        defaultCardStyle = new AepCardStyle(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(f)), null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(0)), null, null, null, 58, null);
        defaultDismissButtonStyle = new AepIconStyle(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(f)), Dp.constructor-impl(13)), null, null, 6, null);
    }

    /* JADX INFO: compiled from: ImageOnlyUIStyle.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "", "()V", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "build", "Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "style", "alignment", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Builder {
        public static final int $stable = 8;
        private AepCardStyle cardStyle;
        private Alignment dismissButtonAlignment;
        private AepIconStyle dismissButtonStyle;
        private AepImageStyle imageStyle;

        public final Builder cardStyle(AepCardStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.cardStyle = style;
            return this;
        }

        public final Builder imageStyle(AepImageStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.imageStyle = style;
            return this;
        }

        public final Builder dismissButtonStyle(AepIconStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.dismissButtonStyle = style;
            return this;
        }

        public final Builder dismissButtonAlignment(Alignment alignment) {
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            this.dismissButtonAlignment = alignment;
            return this;
        }

        public final ImageOnlyUIStyle build() {
            AepCardStyle aepCardStyleMerge$messaging_phoneRelease = AepCardStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultCardStyle, this.cardStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultImageStyle, this.imageStyle);
            AepIconStyle aepIconStyleMerge$messaging_phoneRelease = AepIconStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultDismissButtonStyle, this.dismissButtonStyle);
            Alignment alignment = this.dismissButtonAlignment;
            if (alignment == null) {
                alignment = ImageOnlyUIStyle.defaultDismissButtonAlignment;
            }
            return new ImageOnlyUIStyle(aepCardStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease, aepIconStyleMerge$messaging_phoneRelease, alignment, null);
        }
    }
}
