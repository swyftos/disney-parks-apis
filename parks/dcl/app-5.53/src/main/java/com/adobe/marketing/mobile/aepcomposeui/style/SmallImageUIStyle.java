package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SmallImageUIStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002)*B]\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006+"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "rootRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "textColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "titleTextStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "bodyTextStyle", "buttonRowStyle", "buttonStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/ui/Alignment;)V", "getBodyTextStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "getButtonRowStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "getButtonStyle", "()[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "getCardStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "getDismissButtonAlignment", "()Landroidx/compose/ui/Alignment;", "getDismissButtonStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "getImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getRootRowStyle", "getTextColumnStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "getTitleTextStyle", "Builder", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nSmallImageUIStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallImageUIStyle.kt\ncom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,139:1\n154#2:140\n154#2:141\n154#2:142\n154#2:143\n154#2:144\n154#2:145\n154#2:146\n154#2:147\n*S KotlinDebug\n*F\n+ 1 SmallImageUIStyle.kt\ncom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle\n*L\n53#1:140\n56#1:141\n57#1:142\n61#1:143\n65#1:144\n80#1:145\n93#1:146\n94#1:147\n*E\n"})
public final class SmallImageUIStyle {
    private static final AepTextStyle defaultBodyAepTextStyle;
    private static final AepRowStyle defaultButtonRowStyle;
    private static final AepButtonStyle defaultButtonStyle;
    private static final AepTextStyle defaultButtonTextStyle;
    private static final AepCardStyle defaultCardStyle;
    private static final Alignment defaultDismissButtonAlignment;
    private static final AepIconStyle defaultDismissButtonStyle;
    private static final AepImageStyle defaultImageStyle;
    private static final AepRowStyle defaultRootRowStyle;
    private static final AepColumnStyle defaultTextColumnStyle;
    private static final AepTextStyle defaultTitleAepTextStyle;
    private final AepTextStyle bodyTextStyle;
    private final AepRowStyle buttonRowStyle;
    private final AepButtonStyle[] buttonStyle;
    private final AepCardStyle cardStyle;
    private final Alignment dismissButtonAlignment;
    private final AepIconStyle dismissButtonStyle;
    private final AepImageStyle imageStyle;
    private final AepRowStyle rootRowStyle;
    private final AepColumnStyle textColumnStyle;
    private final AepTextStyle titleTextStyle;
    public static final int $stable = 8;

    public /* synthetic */ SmallImageUIStyle(AepCardStyle aepCardStyle, AepRowStyle aepRowStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle2, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepCardStyle, aepRowStyle, aepImageStyle, aepColumnStyle, aepTextStyle, aepTextStyle2, aepRowStyle2, aepButtonStyleArr, aepIconStyle, alignment);
    }

    private SmallImageUIStyle(AepCardStyle aepCardStyle, AepRowStyle aepRowStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle2, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment) {
        this.cardStyle = aepCardStyle;
        this.rootRowStyle = aepRowStyle;
        this.imageStyle = aepImageStyle;
        this.textColumnStyle = aepColumnStyle;
        this.titleTextStyle = aepTextStyle;
        this.bodyTextStyle = aepTextStyle2;
        this.buttonRowStyle = aepRowStyle2;
        this.buttonStyle = aepButtonStyleArr;
        this.dismissButtonStyle = aepIconStyle;
        this.dismissButtonAlignment = alignment;
    }

    public final AepCardStyle getCardStyle() {
        return this.cardStyle;
    }

    public final AepRowStyle getRootRowStyle() {
        return this.rootRowStyle;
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
        Modifier.Companion companion = Modifier.Companion;
        float f = 8;
        defaultCardStyle = new AepCardStyle(PaddingKt.padding-3ABfNKs(companion, Dp.constructor-impl(f)), null, null, null, null, null, 62, null);
        Modifier modifier = PaddingKt.padding-3ABfNKs(companion, Dp.constructor-impl(f));
        Arrangement arrangement = Arrangement.INSTANCE;
        Arrangement.HorizontalOrVertical horizontalOrVertical = arrangement.spacedBy-0680j_4(Dp.constructor-impl(f));
        Alignment.Companion companion2 = Alignment.Companion;
        defaultRootRowStyle = new AepRowStyle(modifier, horizontalOrVertical, companion2.getCenterVertically());
        defaultImageStyle = new AepImageStyle(SizeKt.width-3ABfNKs(companion, Dp.constructor-impl(100)), null, companion2.getCenter(), null, null, null, 58, null);
        defaultTextColumnStyle = new AepColumnStyle(null, arrangement.spacedBy-0680j_4(Dp.constructor-impl(f)), null, 5, null);
        long sp = TextUnitKt.getSp(15);
        AepUIConstants.SmallImageCard.DefaultStyle defaultStyle = AepUIConstants.SmallImageCard.DefaultStyle.INSTANCE;
        defaultTitleAepTextStyle = new AepTextStyle(null, new TextStyle(0L, sp, defaultStyle.getTITLE_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
        defaultBodyAepTextStyle = new AepTextStyle(null, new TextStyle(0L, TextUnitKt.getSp(13), defaultStyle.getBODY_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
        defaultButtonRowStyle = new AepRowStyle(null, arrangement.spacedBy-0680j_4(Dp.constructor-impl(f)), null, 5, null);
        AepTextStyle aepTextStyle = new AepTextStyle(null, new TextStyle(0L, TextUnitKt.getSp(13), defaultStyle.getBUTTON_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
        defaultButtonTextStyle = aepTextStyle;
        defaultButtonStyle = new AepButtonStyle(null, null, null, null, null, null, null, null, aepTextStyle, 255, null);
        defaultDismissButtonStyle = new AepIconStyle(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(companion, Dp.constructor-impl(f)), Dp.constructor-impl(13)), null, null, 6, null);
        defaultDismissButtonAlignment = companion2.getTopEnd();
    }

    /* JADX INFO: compiled from: SmallImageUIStyle.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0006J\u001b\u0010\u0007\u001a\u00020\u00002\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "", "()V", "bodyAepTextStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "buttonRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "buttonStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "dismissButtonAlignment", "Landroidx/compose/ui/Alignment;", "dismissButtonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "rootRowStyle", "textColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "titleAepTextStyle", MessagingConstants.ContentCard.UIKeys.STYLE, "build", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "([Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "alignment", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nSmallImageUIStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallImageUIStyle.kt\ncom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,139:1\n1#2:140\n11335#3:141\n11670#3,3:142\n37#4,2:145\n*S KotlinDebug\n*F\n+ 1 SmallImageUIStyle.kt\ncom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder\n*L\n131#1:141\n131#1:142,3\n133#1:145,2\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;
        private AepTextStyle bodyAepTextStyle;
        private AepRowStyle buttonRowStyle;
        private AepButtonStyle[] buttonStyle = new AepButtonStyle[3];
        private AepCardStyle cardStyle;
        private Alignment dismissButtonAlignment;
        private AepIconStyle dismissButtonStyle;
        private AepImageStyle imageStyle;
        private AepRowStyle rootRowStyle;
        private AepColumnStyle textColumnStyle;
        private AepTextStyle titleAepTextStyle;

        public final Builder cardStyle(AepCardStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.cardStyle = style;
            return this;
        }

        public final Builder rootRowStyle(AepRowStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.rootRowStyle = style;
            return this;
        }

        public final Builder imageStyle(AepImageStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.imageStyle = style;
            return this;
        }

        public final Builder textColumnStyle(AepColumnStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.textColumnStyle = style;
            return this;
        }

        public final Builder titleAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.titleAepTextStyle = style;
            return this;
        }

        public final Builder bodyAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.bodyAepTextStyle = style;
            return this;
        }

        public final Builder buttonRowStyle(AepRowStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.buttonRowStyle = style;
            return this;
        }

        public final Builder buttonStyle(AepButtonStyle[] style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.buttonStyle = style;
            return this;
        }

        public final Builder dismissButtonStyle(AepIconStyle style) {
            Intrinsics.checkNotNullParameter(style, MessagingConstants.ContentCard.UIKeys.STYLE);
            this.dismissButtonStyle = style;
            return this;
        }

        public final Builder dismissButtonAlignment(Alignment alignment) {
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            this.dismissButtonAlignment = alignment;
            return this;
        }

        public final SmallImageUIStyle build() {
            AepCardStyle aepCardStyleMerge$messaging_phoneRelease = AepCardStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultCardStyle, this.cardStyle);
            AepRowStyle.Companion companion = AepRowStyle.INSTANCE;
            AepRowStyle aepRowStyleMerge$messaging_phoneRelease = companion.merge$messaging_phoneRelease(SmallImageUIStyle.defaultRootRowStyle, this.rootRowStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultImageStyle, this.imageStyle);
            AepColumnStyle aepColumnStyleMerge$messaging_phoneRelease = AepColumnStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultTextColumnStyle, this.textColumnStyle);
            AepTextStyle.Companion companion2 = AepTextStyle.INSTANCE;
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease = companion2.merge$messaging_phoneRelease(SmallImageUIStyle.defaultTitleAepTextStyle, this.titleAepTextStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease2 = companion2.merge$messaging_phoneRelease(SmallImageUIStyle.defaultBodyAepTextStyle, this.bodyAepTextStyle);
            AepRowStyle aepRowStyleMerge$messaging_phoneRelease2 = companion.merge$messaging_phoneRelease(SmallImageUIStyle.defaultButtonRowStyle, this.buttonRowStyle);
            AepButtonStyle[] aepButtonStyleArr = this.buttonStyle;
            ArrayList arrayList = new ArrayList(aepButtonStyleArr.length);
            for (AepButtonStyle aepButtonStyle : aepButtonStyleArr) {
                arrayList.add(AepButtonStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultButtonStyle, aepButtonStyle));
            }
            AepButtonStyle[] aepButtonStyleArr2 = (AepButtonStyle[]) arrayList.toArray(new AepButtonStyle[0]);
            AepIconStyle aepIconStyleMerge$messaging_phoneRelease = AepIconStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultDismissButtonStyle, this.dismissButtonStyle);
            Alignment alignment = this.dismissButtonAlignment;
            if (alignment == null) {
                alignment = SmallImageUIStyle.defaultDismissButtonAlignment;
            }
            return new SmallImageUIStyle(aepCardStyleMerge$messaging_phoneRelease, aepRowStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease, aepColumnStyleMerge$messaging_phoneRelease, aepTextStyleMerge$messaging_phoneRelease, aepTextStyleMerge$messaging_phoneRelease2, aepRowStyleMerge$messaging_phoneRelease2, aepButtonStyleArr2, aepIconStyleMerge$messaging_phoneRelease, alignment, null);
        }
    }
}
