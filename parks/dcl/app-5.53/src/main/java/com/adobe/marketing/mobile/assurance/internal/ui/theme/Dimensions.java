package com.adobe.marketing.mobile.assurance.internal.ui.theme;

import androidx.compose.ui.unit.Dp;
import co.ujet.android.commons.util.AccessibilityUtil;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AssuranceTheme.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions;", "", "()V", "button", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Button;", "getButton$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Button;", "padding", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Padding;", "getPadding$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Padding;", "spacing", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Spacing;", "getSpacing$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Spacing;", AccessibilityUtil.BUTTON_ROLE, "Padding", "Size", "Spacing", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceTheme.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,110:1\n154#2:111\n154#2:112\n154#2:113\n154#2:114\n154#2:115\n154#2:116\n154#2:117\n154#2:118\n154#2:119\n154#2:120\n*S KotlinDebug\n*F\n+ 1 AssuranceTheme.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions\n*L\n60#1:111\n61#1:112\n62#1:113\n63#1:114\n64#1:115\n65#1:116\n69#1:117\n70#1:118\n71#1:119\n72#1:120\n*E\n"})
public final class Dimensions {
    public static final Dimensions INSTANCE = new Dimensions();
    private static final Button button = new Button(new Size(32, 40, 48, 56, 64), new Size(40, 80, 120, 160, PushTemplateConstants.DefaultValues.CAROUSEL_MAX_BITMAP_HEIGHT));
    private static final Padding padding;
    private static final Spacing spacing;

    private Dimensions() {
    }

    /* JADX INFO: compiled from: AssuranceTheme.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\tR\u001c\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u001c\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Padding;", "", "xSmall", "Landroidx/compose/ui/unit/Dp;", "small", "medium", "large", "xLarge", "xxLarge", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLarge-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "getMedium-D9Ej5fM", "getSmall-D9Ej5fM", "getXLarge-D9Ej5fM", "getXSmall-D9Ej5fM", "getXxLarge-D9Ej5fM", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Padding {
        private final float large;
        private final float medium;
        private final float small;
        private final float xLarge;
        private final float xSmall;
        private final float xxLarge;

        public /* synthetic */ Padding(float f, float f2, float f3, float f4, float f5, float f6, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, f3, f4, f5, f6);
        }

        private Padding(float f, float f2, float f3, float f4, float f5, float f6) {
            this.xSmall = f;
            this.small = f2;
            this.medium = f3;
            this.large = f4;
            this.xLarge = f5;
            this.xxLarge = f6;
        }

        /* JADX INFO: renamed from: getXSmall-D9Ej5fM, reason: not valid java name and from getter */
        public final float getXSmall() {
            return this.xSmall;
        }

        /* JADX INFO: renamed from: getSmall-D9Ej5fM, reason: not valid java name and from getter */
        public final float getSmall() {
            return this.small;
        }

        /* JADX INFO: renamed from: getMedium-D9Ej5fM, reason: not valid java name and from getter */
        public final float getMedium() {
            return this.medium;
        }

        /* JADX INFO: renamed from: getLarge-D9Ej5fM, reason: not valid java name and from getter */
        public final float getLarge() {
            return this.large;
        }

        /* JADX INFO: renamed from: getXLarge-D9Ej5fM, reason: not valid java name and from getter */
        public final float getXLarge() {
            return this.xLarge;
        }

        /* JADX INFO: renamed from: getXxLarge-D9Ej5fM, reason: not valid java name and from getter */
        public final float getXxLarge() {
            return this.xxLarge;
        }
    }

    /* JADX INFO: compiled from: AssuranceTheme.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u001c\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Spacing;", "", "small", "Landroidx/compose/ui/unit/Dp;", "medium", "large", "xLarge", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLarge-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "getMedium-D9Ej5fM", "getSmall-D9Ej5fM", "getXLarge-D9Ej5fM", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Spacing {
        private final float large;
        private final float medium;
        private final float small;
        private final float xLarge;

        public /* synthetic */ Spacing(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, f3, f4);
        }

        private Spacing(float f, float f2, float f3, float f4) {
            this.small = f;
            this.medium = f2;
            this.large = f3;
            this.xLarge = f4;
        }

        /* JADX INFO: renamed from: getSmall-D9Ej5fM, reason: not valid java name and from getter */
        public final float getSmall() {
            return this.small;
        }

        /* JADX INFO: renamed from: getMedium-D9Ej5fM, reason: not valid java name and from getter */
        public final float getMedium() {
            return this.medium;
        }

        /* JADX INFO: renamed from: getLarge-D9Ej5fM, reason: not valid java name and from getter */
        public final float getLarge() {
            return this.large;
        }

        /* JADX INFO: renamed from: getXLarge-D9Ej5fM, reason: not valid java name and from getter */
        public final float getXLarge() {
            return this.xLarge;
        }
    }

    /* JADX INFO: compiled from: AssuranceTheme.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;", "", "small", "", "medium", "large", "xLarge", "xxLarge", "(IIIII)V", "getLarge", "()I", "getMedium", "getSmall", "getXLarge", "getXxLarge", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Size {
        private final int large;
        private final int medium;
        private final int small;
        private final int xLarge;
        private final int xxLarge;

        public Size(int i, int i2, int i3, int i4, int i5) {
            this.small = i;
            this.medium = i2;
            this.large = i3;
            this.xLarge = i4;
            this.xxLarge = i5;
        }

        public final int getSmall() {
            return this.small;
        }

        public final int getMedium() {
            return this.medium;
        }

        public final int getLarge() {
            return this.large;
        }

        public final int getXLarge() {
            return this.xLarge;
        }

        public final int getXxLarge() {
            return this.xxLarge;
        }
    }

    /* JADX INFO: compiled from: AssuranceTheme.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Button;", "", "height", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;", "width", "(Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;)V", "getHeight", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;", "getWidth", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Button {
        private final Size height;
        private final Size width;

        public Button(Size size, Size size2) {
            Intrinsics.checkNotNullParameter(size, "height");
            Intrinsics.checkNotNullParameter(size2, "width");
            this.height = size;
            this.width = size2;
        }

        public final Size getHeight() {
            return this.height;
        }

        public final Size getWidth() {
            return this.width;
        }
    }

    static {
        float f = 24;
        float f2 = 32;
        float f3 = 64;
        padding = new Padding(Dp.constructor-impl(4), Dp.constructor-impl(8), Dp.constructor-impl(16), Dp.constructor-impl(f), Dp.constructor-impl(f2), Dp.constructor-impl(f3), null);
        spacing = new Spacing(Dp.constructor-impl(20), Dp.constructor-impl(f), Dp.constructor-impl(f2), Dp.constructor-impl(f3), null);
    }

    public final Padding getPadding$assurance_phoneRelease() {
        return padding;
    }

    public final Spacing getSpacing$assurance_phoneRelease() {
        return spacing;
    }

    public final Button getButton$assurance_phoneRelease() {
        return button;
    }
}
