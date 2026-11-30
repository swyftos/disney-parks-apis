package com.disney.wdpro.eservices_ui.key.dto.theming;

import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u000b123456789:;BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003J[\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006<"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme;", "", "id", "", "backgroundImage", "coverLayer", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$CoverLayer;", "jsonLayer", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$JsonLayer;", "label", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Label;", "button", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Button;", "sound", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Sound;", "animation", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$CoverLayer;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$JsonLayer;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Label;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Button;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Sound;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;)V", "getId", "()Ljava/lang/String;", "getBackgroundImage", "getCoverLayer", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$CoverLayer;", "getJsonLayer", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$JsonLayer;", "getLabel", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Label;", "getButton", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Button;", "getSound", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Sound;", "getAnimation", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Sound", "Button", "Label", "JsonLayer", "CoverLayer", "States", "Gradient", "FontStyle", "ButtonStyle", "PrimaryButtonStyle", "Animation", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Theme {

    @NotNull
    private final Animation animation;

    @Nullable
    private final String backgroundImage;

    @SerializedName("buttons")
    @NotNull
    private final Button button;

    @NotNull
    private final CoverLayer coverLayer;

    @NotNull
    private final String id;

    @NotNull
    private final JsonLayer jsonLayer;

    @SerializedName("labels")
    @NotNull
    private final Label label;

    @SerializedName("sounds")
    @NotNull
    private final Sound sound;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;", "", "resource", "", "type", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getResource", "()Ljava/lang/String;", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;", "equals", "", "other", "hashCode", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Animation {

        @Nullable
        private final String resource;

        @Nullable
        private final Integer type;

        public Animation(@Nullable String str, @Nullable Integer num) {
            this.resource = str;
            this.type = num;
        }

        public static /* synthetic */ Animation copy$default(Animation animation, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = animation.resource;
            }
            if ((i & 2) != 0) {
                num = animation.type;
            }
            return animation.copy(str, num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getType() {
            return this.type;
        }

        @NotNull
        public final Animation copy(@Nullable String resource, @Nullable Integer type) {
            return new Animation(resource, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Animation)) {
                return false;
            }
            Animation animation = (Animation) other;
            return Intrinsics.areEqual(this.resource, animation.resource) && Intrinsics.areEqual(this.type, animation.type);
        }

        @Nullable
        public final String getResource() {
            return this.resource;
        }

        @Nullable
        public final Integer getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.resource;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.type;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Animation(resource=" + this.resource + ", type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Button;", "", "primary", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$PrimaryButtonStyle;", "secondary", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;", "learnMore", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$PrimaryButtonStyle;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;)V", "getPrimary", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$PrimaryButtonStyle;", "getSecondary", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;", "getLearnMore", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Button {

        @Nullable
        private final ButtonStyle learnMore;

        @Nullable
        private final PrimaryButtonStyle primary;

        @Nullable
        private final ButtonStyle secondary;

        public Button(@Nullable PrimaryButtonStyle primaryButtonStyle, @Nullable ButtonStyle buttonStyle, @Nullable ButtonStyle buttonStyle2) {
            this.primary = primaryButtonStyle;
            this.secondary = buttonStyle;
            this.learnMore = buttonStyle2;
        }

        public static /* synthetic */ Button copy$default(Button button, PrimaryButtonStyle primaryButtonStyle, ButtonStyle buttonStyle, ButtonStyle buttonStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                primaryButtonStyle = button.primary;
            }
            if ((i & 2) != 0) {
                buttonStyle = button.secondary;
            }
            if ((i & 4) != 0) {
                buttonStyle2 = button.learnMore;
            }
            return button.copy(primaryButtonStyle, buttonStyle, buttonStyle2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PrimaryButtonStyle getPrimary() {
            return this.primary;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ButtonStyle getSecondary() {
            return this.secondary;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ButtonStyle getLearnMore() {
            return this.learnMore;
        }

        @NotNull
        public final Button copy(@Nullable PrimaryButtonStyle primary, @Nullable ButtonStyle secondary, @Nullable ButtonStyle learnMore) {
            return new Button(primary, secondary, learnMore);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.areEqual(this.primary, button.primary) && Intrinsics.areEqual(this.secondary, button.secondary) && Intrinsics.areEqual(this.learnMore, button.learnMore);
        }

        @Nullable
        public final ButtonStyle getLearnMore() {
            return this.learnMore;
        }

        @Nullable
        public final PrimaryButtonStyle getPrimary() {
            return this.primary;
        }

        @Nullable
        public final ButtonStyle getSecondary() {
            return this.secondary;
        }

        public int hashCode() {
            PrimaryButtonStyle primaryButtonStyle = this.primary;
            int iHashCode = (primaryButtonStyle == null ? 0 : primaryButtonStyle.hashCode()) * 31;
            ButtonStyle buttonStyle = this.secondary;
            int iHashCode2 = (iHashCode + (buttonStyle == null ? 0 : buttonStyle.hashCode())) * 31;
            ButtonStyle buttonStyle2 = this.learnMore;
            return iHashCode2 + (buttonStyle2 != null ? buttonStyle2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(primary=" + this.primary + ", secondary=" + this.secondary + ", learnMore=" + this.learnMore + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;", "", "fontFamily", "", "color", "highlightedColor", "textColor", "highlightedTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getColor", "getHighlightedColor", "getTextColor", "getHighlightedTextColor", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ButtonStyle {

        @Nullable
        private final String color;

        @Nullable
        private final String fontFamily;

        @Nullable
        private final String highlightedColor;

        @Nullable
        private final String highlightedTextColor;

        @Nullable
        private final String textColor;

        public ButtonStyle() {
            this(null, null, null, null, null, 31, null);
        }

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getFontFamily() {
            return this.fontFamily;
        }

        @Nullable
        public final String getHighlightedColor() {
            return this.highlightedColor;
        }

        @Nullable
        public final String getHighlightedTextColor() {
            return this.highlightedTextColor;
        }

        @Nullable
        public final String getTextColor() {
            return this.textColor;
        }

        public ButtonStyle(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.fontFamily = str;
            this.color = str2;
            this.highlightedColor = str3;
            this.textColor = str4;
            this.highlightedTextColor = str5;
        }

        public /* synthetic */ ButtonStyle(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$CoverLayer;", "", "maskImg", "", "maskShadow", "states", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;)V", "getMaskImg", "()Ljava/lang/String;", "getMaskShadow", "getStates", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CoverLayer {

        @Nullable
        private final String maskImg;

        @Nullable
        private final String maskShadow;

        @Nullable
        private final States states;

        public CoverLayer(@Nullable String str, @Nullable String str2, @Nullable States states) {
            this.maskImg = str;
            this.maskShadow = str2;
            this.states = states;
        }

        public static /* synthetic */ CoverLayer copy$default(CoverLayer coverLayer, String str, String str2, States states, int i, Object obj) {
            if ((i & 1) != 0) {
                str = coverLayer.maskImg;
            }
            if ((i & 2) != 0) {
                str2 = coverLayer.maskShadow;
            }
            if ((i & 4) != 0) {
                states = coverLayer.states;
            }
            return coverLayer.copy(str, str2, states);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMaskImg() {
            return this.maskImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMaskShadow() {
            return this.maskShadow;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final States getStates() {
            return this.states;
        }

        @NotNull
        public final CoverLayer copy(@Nullable String maskImg, @Nullable String maskShadow, @Nullable States states) {
            return new CoverLayer(maskImg, maskShadow, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoverLayer)) {
                return false;
            }
            CoverLayer coverLayer = (CoverLayer) other;
            return Intrinsics.areEqual(this.maskImg, coverLayer.maskImg) && Intrinsics.areEqual(this.maskShadow, coverLayer.maskShadow) && Intrinsics.areEqual(this.states, coverLayer.states);
        }

        @Nullable
        public final String getMaskImg() {
            return this.maskImg;
        }

        @Nullable
        public final String getMaskShadow() {
            return this.maskShadow;
        }

        @Nullable
        public final States getStates() {
            return this.states;
        }

        public int hashCode() {
            String str = this.maskImg;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.maskShadow;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            States states = this.states;
            return iHashCode2 + (states != null ? states.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CoverLayer(maskImg=" + this.maskImg + ", maskShadow=" + this.maskShadow + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;", "", "fontFamily", "", "color", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getColor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FontStyle {

        @Nullable
        private final String color;

        @Nullable
        private final String fontFamily;

        public FontStyle(@Nullable String str, @Nullable String str2) {
            this.fontFamily = str;
            this.color = str2;
        }

        public static /* synthetic */ FontStyle copy$default(FontStyle fontStyle, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fontStyle.fontFamily;
            }
            if ((i & 2) != 0) {
                str2 = fontStyle.color;
            }
            return fontStyle.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFontFamily() {
            return this.fontFamily;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        @NotNull
        public final FontStyle copy(@Nullable String fontFamily, @Nullable String color) {
            return new FontStyle(fontFamily, color);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FontStyle)) {
                return false;
            }
            FontStyle fontStyle = (FontStyle) other;
            return Intrinsics.areEqual(this.fontFamily, fontStyle.fontFamily) && Intrinsics.areEqual(this.color, fontStyle.color);
        }

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getFontFamily() {
            return this.fontFamily;
        }

        public int hashCode() {
            String str = this.fontFamily;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.color;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FontStyle(fontFamily=" + this.fontFamily + ", color=" + this.color + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;", "", "innerColor", "", "outerColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInnerColor", "()Ljava/lang/String;", "getOuterColor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Gradient {

        @Nullable
        private final String innerColor;

        @Nullable
        private final String outerColor;

        public Gradient(@Nullable String str, @Nullable String str2) {
            this.innerColor = str;
            this.outerColor = str2;
        }

        public static /* synthetic */ Gradient copy$default(Gradient gradient, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gradient.innerColor;
            }
            if ((i & 2) != 0) {
                str2 = gradient.outerColor;
            }
            return gradient.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInnerColor() {
            return this.innerColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOuterColor() {
            return this.outerColor;
        }

        @NotNull
        public final Gradient copy(@Nullable String innerColor, @Nullable String outerColor) {
            return new Gradient(innerColor, outerColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gradient)) {
                return false;
            }
            Gradient gradient = (Gradient) other;
            return Intrinsics.areEqual(this.innerColor, gradient.innerColor) && Intrinsics.areEqual(this.outerColor, gradient.outerColor);
        }

        @Nullable
        public final String getInnerColor() {
            return this.innerColor;
        }

        @Nullable
        public final String getOuterColor() {
            return this.outerColor;
        }

        public int hashCode() {
            String str = this.innerColor;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.outerColor;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Gradient(innerColor=" + this.innerColor + ", outerColor=" + this.outerColor + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$JsonLayer;", "", "lottieOutline", "", "lottieLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLottieOutline", "()Ljava/lang/String;", "getLottieLoading", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JsonLayer {

        @Nullable
        private final String lottieLoading;

        @Nullable
        private final String lottieOutline;

        public JsonLayer(@Nullable String str, @Nullable String str2) {
            this.lottieOutline = str;
            this.lottieLoading = str2;
        }

        public static /* synthetic */ JsonLayer copy$default(JsonLayer jsonLayer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = jsonLayer.lottieOutline;
            }
            if ((i & 2) != 0) {
                str2 = jsonLayer.lottieLoading;
            }
            return jsonLayer.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLottieOutline() {
            return this.lottieOutline;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLottieLoading() {
            return this.lottieLoading;
        }

        @NotNull
        public final JsonLayer copy(@Nullable String lottieOutline, @Nullable String lottieLoading) {
            return new JsonLayer(lottieOutline, lottieLoading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsonLayer)) {
                return false;
            }
            JsonLayer jsonLayer = (JsonLayer) other;
            return Intrinsics.areEqual(this.lottieOutline, jsonLayer.lottieOutline) && Intrinsics.areEqual(this.lottieLoading, jsonLayer.lottieLoading);
        }

        @Nullable
        public final String getLottieLoading() {
            return this.lottieLoading;
        }

        @Nullable
        public final String getLottieOutline() {
            return this.lottieOutline;
        }

        public int hashCode() {
            String str = this.lottieOutline;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lottieLoading;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "JsonLayer(lottieOutline=" + this.lottieOutline + ", lottieLoading=" + this.lottieLoading + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Label;", "", "title", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;", "unlockSuccess", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;)V", "getTitle", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;", "getUnlockSuccess", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Label {

        @Nullable
        private final FontStyle title;

        @Nullable
        private final FontStyle unlockSuccess;

        public Label(@Nullable FontStyle fontStyle, @Nullable FontStyle fontStyle2) {
            this.title = fontStyle;
            this.unlockSuccess = fontStyle2;
        }

        public static /* synthetic */ Label copy$default(Label label, FontStyle fontStyle, FontStyle fontStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                fontStyle = label.title;
            }
            if ((i & 2) != 0) {
                fontStyle2 = label.unlockSuccess;
            }
            return label.copy(fontStyle, fontStyle2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FontStyle getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FontStyle getUnlockSuccess() {
            return this.unlockSuccess;
        }

        @NotNull
        public final Label copy(@Nullable FontStyle title, @Nullable FontStyle unlockSuccess) {
            return new Label(title, unlockSuccess);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.areEqual(this.title, label.title) && Intrinsics.areEqual(this.unlockSuccess, label.unlockSuccess);
        }

        @Nullable
        public final FontStyle getTitle() {
            return this.title;
        }

        @Nullable
        public final FontStyle getUnlockSuccess() {
            return this.unlockSuccess;
        }

        public int hashCode() {
            FontStyle fontStyle = this.title;
            int iHashCode = (fontStyle == null ? 0 : fontStyle.hashCode()) * 31;
            FontStyle fontStyle2 = this.unlockSuccess;
            return iHashCode + (fontStyle2 != null ? fontStyle2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Label(title=" + this.title + ", unlockSuccess=" + this.unlockSuccess + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Sound;", "", "unlockSuccess", "", "unlockError", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUnlockSuccess", "()Ljava/lang/String;", "getUnlockError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Sound {

        @Nullable
        private final String unlockError;

        @Nullable
        private final String unlockSuccess;

        public Sound(@Nullable String str, @Nullable String str2) {
            this.unlockSuccess = str;
            this.unlockError = str2;
        }

        public static /* synthetic */ Sound copy$default(Sound sound, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sound.unlockSuccess;
            }
            if ((i & 2) != 0) {
                str2 = sound.unlockError;
            }
            return sound.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnlockSuccess() {
            return this.unlockSuccess;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnlockError() {
            return this.unlockError;
        }

        @NotNull
        public final Sound copy(@Nullable String unlockSuccess, @Nullable String unlockError) {
            return new Sound(unlockSuccess, unlockError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sound)) {
                return false;
            }
            Sound sound = (Sound) other;
            return Intrinsics.areEqual(this.unlockSuccess, sound.unlockSuccess) && Intrinsics.areEqual(this.unlockError, sound.unlockError);
        }

        @Nullable
        public final String getUnlockError() {
            return this.unlockError;
        }

        @Nullable
        public final String getUnlockSuccess() {
            return this.unlockSuccess;
        }

        public int hashCode() {
            String str = this.unlockSuccess;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.unlockError;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Sound(unlockSuccess=" + this.unlockSuccess + ", unlockError=" + this.unlockError + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;", "", CheckoutDetails.ACTIVE, "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;", "opening", "inactive", "error", "pulse", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;)V", "getActive", "()Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;", "getOpening", "getInactive", "getError", "getPulse", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class States {

        @Nullable
        private final Gradient active;

        @Nullable
        private final Gradient error;

        @Nullable
        private final Gradient inactive;

        @Nullable
        private final Gradient opening;

        @Nullable
        private final Gradient pulse;

        public States(@Nullable Gradient gradient, @Nullable Gradient gradient2, @Nullable Gradient gradient3, @Nullable Gradient gradient4, @Nullable Gradient gradient5) {
            this.active = gradient;
            this.opening = gradient2;
            this.inactive = gradient3;
            this.error = gradient4;
            this.pulse = gradient5;
        }

        public static /* synthetic */ States copy$default(States states, Gradient gradient, Gradient gradient2, Gradient gradient3, Gradient gradient4, Gradient gradient5, int i, Object obj) {
            if ((i & 1) != 0) {
                gradient = states.active;
            }
            if ((i & 2) != 0) {
                gradient2 = states.opening;
            }
            if ((i & 4) != 0) {
                gradient3 = states.inactive;
            }
            if ((i & 8) != 0) {
                gradient4 = states.error;
            }
            if ((i & 16) != 0) {
                gradient5 = states.pulse;
            }
            Gradient gradient6 = gradient5;
            Gradient gradient7 = gradient3;
            return states.copy(gradient, gradient2, gradient7, gradient4, gradient6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Gradient getActive() {
            return this.active;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Gradient getOpening() {
            return this.opening;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Gradient getInactive() {
            return this.inactive;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Gradient getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Gradient getPulse() {
            return this.pulse;
        }

        @NotNull
        public final States copy(@Nullable Gradient active, @Nullable Gradient opening, @Nullable Gradient inactive, @Nullable Gradient error, @Nullable Gradient pulse) {
            return new States(active, opening, inactive, error, pulse);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof States)) {
                return false;
            }
            States states = (States) other;
            return Intrinsics.areEqual(this.active, states.active) && Intrinsics.areEqual(this.opening, states.opening) && Intrinsics.areEqual(this.inactive, states.inactive) && Intrinsics.areEqual(this.error, states.error) && Intrinsics.areEqual(this.pulse, states.pulse);
        }

        @Nullable
        public final Gradient getActive() {
            return this.active;
        }

        @Nullable
        public final Gradient getError() {
            return this.error;
        }

        @Nullable
        public final Gradient getInactive() {
            return this.inactive;
        }

        @Nullable
        public final Gradient getOpening() {
            return this.opening;
        }

        @Nullable
        public final Gradient getPulse() {
            return this.pulse;
        }

        public int hashCode() {
            Gradient gradient = this.active;
            int iHashCode = (gradient == null ? 0 : gradient.hashCode()) * 31;
            Gradient gradient2 = this.opening;
            int iHashCode2 = (iHashCode + (gradient2 == null ? 0 : gradient2.hashCode())) * 31;
            Gradient gradient3 = this.inactive;
            int iHashCode3 = (iHashCode2 + (gradient3 == null ? 0 : gradient3.hashCode())) * 31;
            Gradient gradient4 = this.error;
            int iHashCode4 = (iHashCode3 + (gradient4 == null ? 0 : gradient4.hashCode())) * 31;
            Gradient gradient5 = this.pulse;
            return iHashCode4 + (gradient5 != null ? gradient5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "States(active=" + this.active + ", opening=" + this.opening + ", inactive=" + this.inactive + ", error=" + this.error + ", pulse=" + this.pulse + ")";
        }
    }

    public Theme(@NotNull String str, @Nullable String str2, @NotNull CoverLayer coverLayer, @NotNull JsonLayer jsonLayer, @NotNull Label label, @NotNull Button button, @NotNull Sound sound, @NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(coverLayer, "coverLayer");
        Intrinsics.checkNotNullParameter(jsonLayer, "jsonLayer");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(sound, "sound");
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.id = str;
        this.backgroundImage = str2;
        this.coverLayer = coverLayer;
        this.jsonLayer = jsonLayer;
        this.label = label;
        this.button = button;
        this.sound = sound;
        this.animation = animation;
    }

    public static /* synthetic */ Theme copy$default(Theme theme, String str, String str2, CoverLayer coverLayer, JsonLayer jsonLayer, Label label, Button button, Sound sound, Animation animation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = theme.id;
        }
        if ((i & 2) != 0) {
            str2 = theme.backgroundImage;
        }
        if ((i & 4) != 0) {
            coverLayer = theme.coverLayer;
        }
        if ((i & 8) != 0) {
            jsonLayer = theme.jsonLayer;
        }
        if ((i & 16) != 0) {
            label = theme.label;
        }
        if ((i & 32) != 0) {
            button = theme.button;
        }
        if ((i & 64) != 0) {
            sound = theme.sound;
        }
        if ((i & 128) != 0) {
            animation = theme.animation;
        }
        Sound sound2 = sound;
        Animation animation2 = animation;
        Label label2 = label;
        Button button2 = button;
        return theme.copy(str, str2, coverLayer, jsonLayer, label2, button2, sound2, animation2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CoverLayer getCoverLayer() {
        return this.coverLayer;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonLayer getJsonLayer() {
        return this.jsonLayer;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Label getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Sound getSound() {
        return this.sound;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Animation getAnimation() {
        return this.animation;
    }

    @NotNull
    public final Theme copy(@NotNull String id, @Nullable String backgroundImage, @NotNull CoverLayer coverLayer, @NotNull JsonLayer jsonLayer, @NotNull Label label, @NotNull Button button, @NotNull Sound sound, @NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(coverLayer, "coverLayer");
        Intrinsics.checkNotNullParameter(jsonLayer, "jsonLayer");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(sound, "sound");
        Intrinsics.checkNotNullParameter(animation, "animation");
        return new Theme(id, backgroundImage, coverLayer, jsonLayer, label, button, sound, animation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Theme)) {
            return false;
        }
        Theme theme = (Theme) other;
        return Intrinsics.areEqual(this.id, theme.id) && Intrinsics.areEqual(this.backgroundImage, theme.backgroundImage) && Intrinsics.areEqual(this.coverLayer, theme.coverLayer) && Intrinsics.areEqual(this.jsonLayer, theme.jsonLayer) && Intrinsics.areEqual(this.label, theme.label) && Intrinsics.areEqual(this.button, theme.button) && Intrinsics.areEqual(this.sound, theme.sound) && Intrinsics.areEqual(this.animation, theme.animation);
    }

    @NotNull
    public final Animation getAnimation() {
        return this.animation;
    }

    @Nullable
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    public final CoverLayer getCoverLayer() {
        return this.coverLayer;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final JsonLayer getJsonLayer() {
        return this.jsonLayer;
    }

    @NotNull
    public final Label getLabel() {
        return this.label;
    }

    @NotNull
    public final Sound getSound() {
        return this.sound;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.backgroundImage;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.coverLayer.hashCode()) * 31) + this.jsonLayer.hashCode()) * 31) + this.label.hashCode()) * 31) + this.button.hashCode()) * 31) + this.sound.hashCode()) * 31) + this.animation.hashCode();
    }

    @NotNull
    public String toString() {
        return "Theme(id=" + this.id + ", backgroundImage=" + this.backgroundImage + ", coverLayer=" + this.coverLayer + ", jsonLayer=" + this.jsonLayer + ", label=" + this.label + ", button=" + this.button + ", sound=" + this.sound + ", animation=" + this.animation + ")";
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$PrimaryButtonStyle;", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;", "fontFamily", "", "color", "highlightedColor", "textColor", "highlightedTextColor", "errorStateColor", "highlightedErrorStateColor", "errorStateTextColor", "highlightedErrorStateTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorStateColor", "()Ljava/lang/String;", "getHighlightedErrorStateColor", "getErrorStateTextColor", "getHighlightedErrorStateTextColor", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PrimaryButtonStyle extends ButtonStyle {

        @Nullable
        private final String errorStateColor;

        @Nullable
        private final String errorStateTextColor;

        @Nullable
        private final String highlightedErrorStateColor;

        @Nullable
        private final String highlightedErrorStateTextColor;

        public PrimaryButtonStyle(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
            super(str, str2, str3, str4, str5);
            this.errorStateColor = str6;
            this.highlightedErrorStateColor = str7;
            this.errorStateTextColor = str8;
            this.highlightedErrorStateTextColor = str9;
        }

        @Nullable
        public final String getErrorStateColor() {
            return this.errorStateColor;
        }

        @Nullable
        public final String getErrorStateTextColor() {
            return this.errorStateTextColor;
        }

        @Nullable
        public final String getHighlightedErrorStateColor() {
            return this.highlightedErrorStateColor;
        }

        @Nullable
        public final String getHighlightedErrorStateTextColor() {
            return this.highlightedErrorStateTextColor;
        }

        public /* synthetic */ PrimaryButtonStyle(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
        }
    }
}
