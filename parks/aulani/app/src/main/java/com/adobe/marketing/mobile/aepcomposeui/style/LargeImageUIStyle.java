package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LargeImageUIStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002)*B]\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006+"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "rootColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "textColumnStyle", "titleTextStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "bodyTextStyle", "buttonRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "buttonStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/ui/Alignment;)V", "getBodyTextStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "getButtonRowStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "getButtonStyle", "()[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "getCardStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "getDismissButtonAlignment", "()Landroidx/compose/ui/Alignment;", "getDismissButtonStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "getImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getRootColumnStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "getTextColumnStyle", "getTitleTextStyle", "Builder", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LargeImageUIStyle {
    private static final AepRowStyle defaultButtonRowStyle;
    private static final AepButtonStyle defaultButtonStyle;
    private static final AepTextStyle defaultButtonTextStyle;
    private static final AepCardStyle defaultCardStyle;
    private static final Alignment defaultDismissButtonAlignment;
    private static final AepIconStyle defaultDismissButtonStyle;
    private static final AepColumnStyle defaultRootColumnStyle;
    private static final AepColumnStyle defaultTextColumnStyle;
    private final AepTextStyle bodyTextStyle;
    private final AepRowStyle buttonRowStyle;
    private final AepButtonStyle[] buttonStyle;
    private final AepCardStyle cardStyle;
    private final Alignment dismissButtonAlignment;
    private final AepIconStyle dismissButtonStyle;
    private final AepImageStyle imageStyle;
    private final AepColumnStyle rootColumnStyle;
    private final AepColumnStyle textColumnStyle;
    private final AepTextStyle titleTextStyle;
    public static final int $stable = 8;
    private static final AepImageStyle defaultImageStyle = new AepImageStyle(null, null, null, ContentScale.Companion.getFit(), null, null, 55, null);
    private static final AepTextStyle defaultTitleAepTextStyle = new AepTextStyle(null, new TextStyle(0, TextUnitKt.getSp(15), AepUIConstants.DefaultAepUIStyle.INSTANCE.getTITLE_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
    private static final AepTextStyle defaultBodyAepTextStyle = new AepTextStyle(null, new TextStyle(0, TextUnitKt.getSp(13), AepUIConstants.DefaultAepUIStyle.INSTANCE.getBODY_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);

    public /* synthetic */ LargeImageUIStyle(AepCardStyle aepCardStyle, AepColumnStyle aepColumnStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle2, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepCardStyle, aepColumnStyle, aepImageStyle, aepColumnStyle2, aepTextStyle, aepTextStyle2, aepRowStyle, aepButtonStyleArr, aepIconStyle, alignment);
    }

    private LargeImageUIStyle(AepCardStyle aepCardStyle, AepColumnStyle aepColumnStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle2, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment) {
        this.cardStyle = aepCardStyle;
        this.rootColumnStyle = aepColumnStyle;
        this.imageStyle = aepImageStyle;
        this.textColumnStyle = aepColumnStyle2;
        this.titleTextStyle = aepTextStyle;
        this.bodyTextStyle = aepTextStyle2;
        this.buttonRowStyle = aepRowStyle;
        this.buttonStyle = aepButtonStyleArr;
        this.dismissButtonStyle = aepIconStyle;
        this.dismissButtonAlignment = alignment;
    }

    public final AepCardStyle getCardStyle() {
        return this.cardStyle;
    }

    public final AepColumnStyle getRootColumnStyle() {
        return this.rootColumnStyle;
    }

    public final AepImageStyle getImageStyle() {
        return this.imageStyle;
    }

    public final AepColumnStyle getTextColumnStyle() {
        return this.textColumnStyle;
    }

    public final AepTextStyle getTitleTextStyle() {
        return this.titleTextStyle;
    }

    public final AepTextStyle getBodyTextStyle() {
        return this.bodyTextStyle;
    }

    public final AepRowStyle getButtonRowStyle() {
        return this.buttonRowStyle;
    }

    public final AepButtonStyle[] getButtonStyle() {
        return this.buttonStyle;
    }

    public final AepIconStyle getDismissButtonStyle() {
        return this.dismissButtonStyle;
    }

    public final Alignment getDismissButtonAlignment() {
        return this.dismissButtonAlignment;
    }

    static {
        float f = 8;
        defaultCardStyle = new AepCardStyle(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(f)), null, null, null, null, null, 62, null);
        defaultRootColumnStyle = new AepColumnStyle(null, Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(f), Alignment.Companion.getCenterVertically()), Alignment.Companion.getCenterHorizontally(), 1, null);
        defaultTextColumnStyle = new AepColumnStyle(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(f), Alignment.Companion.getCenterVertically()), Alignment.Companion.getStart());
        defaultButtonRowStyle = new AepRowStyle(IntrinsicKt.width(Modifier.Companion, IntrinsicSize.Min), Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(f), Alignment.Companion.getCenterHorizontally()), Alignment.Companion.getCenterVertically());
        AepTextStyle aepTextStyle = new AepTextStyle(null, new TextStyle(0L, TextUnitKt.getSp(13), AepUIConstants.DefaultAepUIStyle.INSTANCE.getBUTTON_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
        defaultButtonTextStyle = aepTextStyle;
        defaultButtonStyle = new AepButtonStyle(null, null, null, null, null, null, null, null, aepTextStyle, ApduCommand.APDU_DATA_MAX_LENGTH, null);
        defaultDismissButtonStyle = new AepIconStyle(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(f)), Dp.constructor-impl(13)), null, null, 6, null);
        defaultDismissButtonAlignment = Alignment.Companion.getTopEnd();
    }

    /* JADX INFO: compiled from: LargeImageUIStyle.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0006J\u001b\u0010\u0007\u001a\u00020\u00002\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle$Builder;", "", "()V", "bodyAepTextStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "buttonRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "buttonStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "rootColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "textColumnStyle", "titleAepTextStyle", "style", "build", "Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "([Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle$Builder;", "alignment", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Builder {
        public static final int $stable = 8;
        private AepTextStyle bodyAepTextStyle;
        private AepRowStyle buttonRowStyle;
        private AepButtonStyle[] buttonStyle = new AepButtonStyle[3];
        private AepCardStyle cardStyle;
        private Alignment dismissButtonAlignment;
        private AepIconStyle dismissButtonStyle;
        private AepImageStyle imageStyle;
        private AepColumnStyle rootColumnStyle;
        private AepColumnStyle textColumnStyle;
        private AepTextStyle titleAepTextStyle;

        public final Builder cardStyle(AepCardStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.cardStyle = style;
            return this;
        }

        public final Builder rootColumnStyle(AepColumnStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.rootColumnStyle = style;
            return this;
        }

        public final Builder imageStyle(AepImageStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.imageStyle = style;
            return this;
        }

        public final Builder textColumnStyle(AepColumnStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.textColumnStyle = style;
            return this;
        }

        public final Builder titleAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.titleAepTextStyle = style;
            return this;
        }

        public final Builder bodyAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.bodyAepTextStyle = style;
            return this;
        }

        public final Builder buttonRowStyle(AepRowStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.buttonRowStyle = style;
            return this;
        }

        public final Builder buttonStyle(AepButtonStyle[] style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.buttonStyle = style;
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

        public final LargeImageUIStyle build() {
            AepCardStyle aepCardStyleMerge$messaging_phoneRelease = AepCardStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultCardStyle, this.cardStyle);
            AepColumnStyle aepColumnStyleMerge$messaging_phoneRelease = AepColumnStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultRootColumnStyle, this.rootColumnStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultImageStyle, this.imageStyle);
            AepColumnStyle aepColumnStyleMerge$messaging_phoneRelease2 = AepColumnStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultTextColumnStyle, this.textColumnStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultTitleAepTextStyle, this.titleAepTextStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease2 = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultBodyAepTextStyle, this.bodyAepTextStyle);
            AepRowStyle aepRowStyleMerge$messaging_phoneRelease = AepRowStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultButtonRowStyle, this.buttonRowStyle);
            AepButtonStyle[] aepButtonStyleArr = this.buttonStyle;
            ArrayList arrayList = new ArrayList(aepButtonStyleArr.length);
            for (AepButtonStyle aepButtonStyle : aepButtonStyleArr) {
                arrayList.add(AepButtonStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultButtonStyle, aepButtonStyle));
            }
            AepButtonStyle[] aepButtonStyleArr2 = (AepButtonStyle[]) arrayList.toArray(new AepButtonStyle[0]);
            AepIconStyle aepIconStyleMerge$messaging_phoneRelease = AepIconStyle.INSTANCE.merge$messaging_phoneRelease(LargeImageUIStyle.defaultDismissButtonStyle, this.dismissButtonStyle);
            Alignment alignment = this.dismissButtonAlignment;
            if (alignment == null) {
                alignment = LargeImageUIStyle.defaultDismissButtonAlignment;
            }
            return new LargeImageUIStyle(aepCardStyleMerge$messaging_phoneRelease, aepColumnStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease, aepColumnStyleMerge$messaging_phoneRelease2, aepTextStyleMerge$messaging_phoneRelease, aepTextStyleMerge$messaging_phoneRelease2, aepRowStyleMerge$messaging_phoneRelease, aepButtonStyleArr2, aepIconStyleMerge$messaging_phoneRelease, alignment, null);
        }
    }
}
