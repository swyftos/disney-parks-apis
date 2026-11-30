package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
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
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepColor;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceUiTestTags;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InboxUIStyle.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()Bq\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013\u0012\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006*"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;", "", "headingStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "lazyColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;", "lazyRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyRowStyle;", "unreadIconStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "unreadIconAlignment", "Landroidx/compose/ui/Alignment;", "unreadBgColor", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "emptyMessageStyle", "emptyImageStyle", "loadingView", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", AssuranceUiTestTags.ErrorScreen.ERROR_VIEW, "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyRowStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Landroidx/compose/ui/Alignment;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getEmptyImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getEmptyMessageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "getErrorView", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getHeadingStyle", "getLazyColumnStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;", "getLazyRowStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyRowStyle;", "getLoadingView", "getUnreadBgColor", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "getUnreadIconAlignment", "()Landroidx/compose/ui/Alignment;", "getUnreadIconStyle", "Builder", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InboxUIStyle {
    private final AepImageStyle emptyImageStyle;
    private final AepTextStyle emptyMessageStyle;
    private final Function2<Composer, Integer, Unit> errorView;
    private final AepTextStyle headingStyle;
    private final AepLazyColumnStyle lazyColumnStyle;
    private final AepLazyRowStyle lazyRowStyle;
    private final Function2<Composer, Integer, Unit> loadingView;
    private final AepColor unreadBgColor;
    private final Alignment unreadIconAlignment;
    private final AepImageStyle unreadIconStyle;
    public static final int $stable = 8;
    private static final AepTextStyle defaultHeadingStyle = new AepTextStyle(null, new TextStyle(0, TextUnitKt.getSp(15), AepUIConstants.DefaultAepUIStyle.INSTANCE.getTITLE_FONT_WEIGHT(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), null, null, null, null, 61, null);
    private static final AepLazyColumnStyle defaultColumnListStyle = new AepLazyColumnStyle(null, null, null, null, null, null, null, SignalFilter.MAX_RSSI, null);
    private static final AepLazyRowStyle defaultRowListStyle = new AepLazyRowStyle(null, null, null, null, null, null, null, SignalFilter.MAX_RSSI, null);
    private static final AepTextStyle defaultEmptyMessageStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
    private static final AepImageStyle defaultEmptyImageStyle = new AepImageStyle(null, null, null, null, null, null, 63, null);
    private static final AepImageStyle defaultUnreadIconStyle = new AepImageStyle(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(Dp.constructor-impl(8) + Dp.constructor-impl(5))), Dp.constructor-impl(20)), null, null, null, null, null, 62, null);
    private static final Function2<Composer, Integer, Unit> defaultLoadingView = ComposableSingletons$InboxUIStyleKt.INSTANCE.m29getLambda1$messaging_phoneRelease();
    private static final Function2<Composer, Integer, Unit> defaultErrorView = ComposableSingletons$InboxUIStyleKt.INSTANCE.m30getLambda2$messaging_phoneRelease();

    public /* synthetic */ InboxUIStyle(AepTextStyle aepTextStyle, AepLazyColumnStyle aepLazyColumnStyle, AepLazyRowStyle aepLazyRowStyle, AepImageStyle aepImageStyle, Alignment alignment, AepColor aepColor, AepTextStyle aepTextStyle2, AepImageStyle aepImageStyle2, Function2 function2, Function2 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepTextStyle, aepLazyColumnStyle, aepLazyRowStyle, aepImageStyle, alignment, aepColor, aepTextStyle2, aepImageStyle2, function2, function3);
    }

    private InboxUIStyle(AepTextStyle aepTextStyle, AepLazyColumnStyle aepLazyColumnStyle, AepLazyRowStyle aepLazyRowStyle, AepImageStyle aepImageStyle, Alignment alignment, AepColor aepColor, AepTextStyle aepTextStyle2, AepImageStyle aepImageStyle2, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
        this.headingStyle = aepTextStyle;
        this.lazyColumnStyle = aepLazyColumnStyle;
        this.lazyRowStyle = aepLazyRowStyle;
        this.unreadIconStyle = aepImageStyle;
        this.unreadIconAlignment = alignment;
        this.unreadBgColor = aepColor;
        this.emptyMessageStyle = aepTextStyle2;
        this.emptyImageStyle = aepImageStyle2;
        this.loadingView = function2;
        this.errorView = function3;
    }

    public final AepTextStyle getHeadingStyle() {
        return this.headingStyle;
    }

    public final AepLazyColumnStyle getLazyColumnStyle() {
        return this.lazyColumnStyle;
    }

    public final AepLazyRowStyle getLazyRowStyle() {
        return this.lazyRowStyle;
    }

    public final AepImageStyle getUnreadIconStyle() {
        return this.unreadIconStyle;
    }

    public final Alignment getUnreadIconAlignment() {
        return this.unreadIconAlignment;
    }

    public final AepColor getUnreadBgColor() {
        return this.unreadBgColor;
    }

    public final AepTextStyle getEmptyMessageStyle() {
        return this.emptyMessageStyle;
    }

    public final AepImageStyle getEmptyImageStyle() {
        return this.emptyImageStyle;
    }

    public final Function2<Composer, Integer, Unit> getLoadingView() {
        return this.loadingView;
    }

    public final Function2<Composer, Integer, Unit> getErrorView() {
        return this.errorView;
    }

    /* JADX INFO: compiled from: InboxUIStyle.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\u00002\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u0019J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\u00002\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u0019J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle$Builder;", "", "()V", "emptyImageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "emptyMessageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", AssuranceUiTestTags.ErrorScreen.ERROR_VIEW, "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/jvm/functions/Function2;", "headingStyle", "lazyColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyColumnStyle;", "lazyRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepLazyRowStyle;", "loadingView", "unreadBgColor", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "unreadIconAlignment", "Landroidx/compose/ui/Alignment;", "unreadIconStyle", "build", "Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;", "(Lkotlin/jvm/functions/Function2;)Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle$Builder;", "listStyle", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Builder {
        public static final int $stable = 8;
        private AepImageStyle emptyImageStyle;
        private AepTextStyle emptyMessageStyle;
        private Function2<? super Composer, ? super Integer, Unit> errorView;
        private AepTextStyle headingStyle;
        private AepLazyColumnStyle lazyColumnStyle;
        private AepLazyRowStyle lazyRowStyle;
        private Function2<? super Composer, ? super Integer, Unit> loadingView;
        private AepColor unreadBgColor;
        private Alignment unreadIconAlignment;
        private AepImageStyle unreadIconStyle;

        public final Builder headingStyle(AepTextStyle headingStyle) {
            Intrinsics.checkNotNullParameter(headingStyle, "headingStyle");
            this.headingStyle = headingStyle;
            return this;
        }

        public final Builder lazyColumnStyle(AepLazyColumnStyle listStyle) {
            Intrinsics.checkNotNullParameter(listStyle, "listStyle");
            this.lazyColumnStyle = listStyle;
            return this;
        }

        public final Builder lazyRowStyle(AepLazyRowStyle listStyle) {
            Intrinsics.checkNotNullParameter(listStyle, "listStyle");
            this.lazyRowStyle = listStyle;
            return this;
        }

        public final Builder emptyMessageStyle(AepTextStyle emptyMessageStyle) {
            Intrinsics.checkNotNullParameter(emptyMessageStyle, "emptyMessageStyle");
            this.emptyMessageStyle = emptyMessageStyle;
            return this;
        }

        public final Builder emptyImageStyle(AepImageStyle emptyImageStyle) {
            Intrinsics.checkNotNullParameter(emptyImageStyle, "emptyImageStyle");
            this.emptyImageStyle = emptyImageStyle;
            return this;
        }

        public final Builder unreadIconStyle(AepImageStyle unreadIconStyle) {
            Intrinsics.checkNotNullParameter(unreadIconStyle, "unreadIconStyle");
            this.unreadIconStyle = unreadIconStyle;
            return this;
        }

        public final Builder unreadIconAlignment(Alignment unreadIconAlignment) {
            Intrinsics.checkNotNullParameter(unreadIconAlignment, "unreadIconAlignment");
            this.unreadIconAlignment = unreadIconAlignment;
            return this;
        }

        public final Builder unreadBgColor(AepColor unreadBgColor) {
            Intrinsics.checkNotNullParameter(unreadBgColor, "unreadBgColor");
            this.unreadBgColor = unreadBgColor;
            return this;
        }

        public final Builder loadingView(Function2<? super Composer, ? super Integer, Unit> loadingView) {
            Intrinsics.checkNotNullParameter(loadingView, "loadingView");
            this.loadingView = loadingView;
            return this;
        }

        public final Builder errorView(Function2<? super Composer, ? super Integer, Unit> errorView) {
            Intrinsics.checkNotNullParameter(errorView, AssuranceUiTestTags.ErrorScreen.ERROR_VIEW);
            this.errorView = errorView;
            return this;
        }

        public final InboxUIStyle build() {
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultHeadingStyle, this.headingStyle);
            AepLazyColumnStyle aepLazyColumnStyleMerge$messaging_phoneRelease = AepLazyColumnStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultColumnListStyle, this.lazyColumnStyle);
            AepLazyRowStyle aepLazyRowStyleMerge$messaging_phoneRelease = AepLazyRowStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultRowListStyle, this.lazyRowStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease2 = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultEmptyMessageStyle, this.emptyMessageStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultEmptyImageStyle, this.emptyImageStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease2 = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(InboxUIStyle.defaultUnreadIconStyle, this.unreadIconStyle);
            Alignment alignment = this.unreadIconAlignment;
            AepColor aepColor = this.unreadBgColor;
            Function2<? super Composer, ? super Integer, Unit> function2 = this.loadingView;
            if (function2 == null) {
                function2 = InboxUIStyle.defaultLoadingView;
            }
            Function2<? super Composer, ? super Integer, Unit> function3 = function2;
            Function2<? super Composer, ? super Integer, Unit> function4 = this.errorView;
            if (function4 == null) {
                function4 = InboxUIStyle.defaultErrorView;
            }
            return new InboxUIStyle(aepTextStyleMerge$messaging_phoneRelease, aepLazyColumnStyleMerge$messaging_phoneRelease, aepLazyRowStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease2, alignment, aepColor, aepTextStyleMerge$messaging_phoneRelease2, aepImageStyleMerge$messaging_phoneRelease, function3, function4, null);
        }
    }
}
