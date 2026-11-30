package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;", "", "normal", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;", "pressed", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;)V", "getNormal", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;", "getPressed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Color", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PrimaryCTAStateColors {
    public static final int $stable = 0;

    @NotNull
    private final Color normal;

    @NotNull
    private final Color pressed;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;", "", "foreground", "", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color$GradientColor;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color$GradientColor;)V", "getForeground", "()Ljava/lang/String;", "getBackground", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color$GradientColor;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GradientColor", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Color {
        public static final int $stable = 0;

        @NotNull
        private final GradientColor background;

        @NotNull
        private final String foreground;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color$GradientColor;", "", "gradientColorStart", "", "gradientColorEnd", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGradientColorStart", "()Ljava/lang/String;", "getGradientColorEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GradientColor {
            public static final int $stable = 0;

            @NotNull
            private final String gradientColorEnd;

            @NotNull
            private final String gradientColorStart;

            public GradientColor(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "gradientColorStart");
                Intrinsics.checkNotNullParameter(str2, "gradientColorEnd");
                this.gradientColorStart = str;
                this.gradientColorEnd = str2;
            }

            public static /* synthetic */ GradientColor copy$default(GradientColor gradientColor, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = gradientColor.gradientColorStart;
                }
                if ((i & 2) != 0) {
                    str2 = gradientColor.gradientColorEnd;
                }
                return gradientColor.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGradientColorStart() {
                return this.gradientColorStart;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGradientColorEnd() {
                return this.gradientColorEnd;
            }

            @NotNull
            public final GradientColor copy(@NotNull String gradientColorStart, @NotNull String gradientColorEnd) {
                Intrinsics.checkNotNullParameter(gradientColorStart, "gradientColorStart");
                Intrinsics.checkNotNullParameter(gradientColorEnd, "gradientColorEnd");
                return new GradientColor(gradientColorStart, gradientColorEnd);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GradientColor)) {
                    return false;
                }
                GradientColor gradientColor = (GradientColor) other;
                return Intrinsics.areEqual(this.gradientColorStart, gradientColor.gradientColorStart) && Intrinsics.areEqual(this.gradientColorEnd, gradientColor.gradientColorEnd);
            }

            @NotNull
            public final String getGradientColorEnd() {
                return this.gradientColorEnd;
            }

            @NotNull
            public final String getGradientColorStart() {
                return this.gradientColorStart;
            }

            public int hashCode() {
                return (this.gradientColorStart.hashCode() * 31) + this.gradientColorEnd.hashCode();
            }

            @NotNull
            public String toString() {
                return "GradientColor(gradientColorStart=" + this.gradientColorStart + ", gradientColorEnd=" + this.gradientColorEnd + ")";
            }
        }

        public Color(@NotNull String str, @NotNull GradientColor gradientColor) {
            Intrinsics.checkNotNullParameter(str, "foreground");
            Intrinsics.checkNotNullParameter(gradientColor, AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
            this.foreground = str;
            this.background = gradientColor;
        }

        public static /* synthetic */ Color copy$default(Color color, String str, GradientColor gradientColor, int i, Object obj) {
            if ((i & 1) != 0) {
                str = color.foreground;
            }
            if ((i & 2) != 0) {
                gradientColor = color.background;
            }
            return color.copy(str, gradientColor);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getForeground() {
            return this.foreground;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GradientColor getBackground() {
            return this.background;
        }

        @NotNull
        public final Color copy(@NotNull String foreground, @NotNull GradientColor background) {
            Intrinsics.checkNotNullParameter(foreground, "foreground");
            Intrinsics.checkNotNullParameter(background, AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
            return new Color(foreground, background);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Color)) {
                return false;
            }
            Color color = (Color) other;
            return Intrinsics.areEqual(this.foreground, color.foreground) && Intrinsics.areEqual(this.background, color.background);
        }

        @NotNull
        public final GradientColor getBackground() {
            return this.background;
        }

        @NotNull
        public final String getForeground() {
            return this.foreground;
        }

        public int hashCode() {
            return (this.foreground.hashCode() * 31) + this.background.hashCode();
        }

        @NotNull
        public String toString() {
            return "Color(foreground=" + this.foreground + ", background=" + this.background + ")";
        }
    }

    public PrimaryCTAStateColors(@NotNull Color color, @NotNull Color color2) {
        Intrinsics.checkNotNullParameter(color, "normal");
        Intrinsics.checkNotNullParameter(color2, "pressed");
        this.normal = color;
        this.pressed = color2;
    }

    public static /* synthetic */ PrimaryCTAStateColors copy$default(PrimaryCTAStateColors primaryCTAStateColors, Color color, Color color2, int i, Object obj) {
        if ((i & 1) != 0) {
            color = primaryCTAStateColors.normal;
        }
        if ((i & 2) != 0) {
            color2 = primaryCTAStateColors.pressed;
        }
        return primaryCTAStateColors.copy(color, color2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Color getNormal() {
        return this.normal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Color getPressed() {
        return this.pressed;
    }

    @NotNull
    public final PrimaryCTAStateColors copy(@NotNull Color normal, @NotNull Color pressed) {
        Intrinsics.checkNotNullParameter(normal, "normal");
        Intrinsics.checkNotNullParameter(pressed, "pressed");
        return new PrimaryCTAStateColors(normal, pressed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryCTAStateColors)) {
            return false;
        }
        PrimaryCTAStateColors primaryCTAStateColors = (PrimaryCTAStateColors) other;
        return Intrinsics.areEqual(this.normal, primaryCTAStateColors.normal) && Intrinsics.areEqual(this.pressed, primaryCTAStateColors.pressed);
    }

    @NotNull
    public final Color getNormal() {
        return this.normal;
    }

    @NotNull
    public final Color getPressed() {
        return this.pressed;
    }

    public int hashCode() {
        return (this.normal.hashCode() * 31) + this.pressed.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryCTAStateColors(normal=" + this.normal + ", pressed=" + this.pressed + ")";
    }
}
