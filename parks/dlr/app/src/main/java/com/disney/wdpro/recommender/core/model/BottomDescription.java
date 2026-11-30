package com.disney.wdpro.recommender.core.model;

import android.text.Spanned;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/BottomDescription;", "", RecommenderThemerConstants.TEXT, "", "icon", "Landroid/text/Spanned;", "iconColor", "iconBackgroundColor", "accessibilityText", "<init>", "(Ljava/lang/String;Landroid/text/Spanned;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getIcon", "()Landroid/text/Spanned;", "getIconColor", "getIconBackgroundColor", "getAccessibilityText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BottomDescription {
    public static final int $stable = 8;

    @NotNull
    private final String accessibilityText;

    @NotNull
    private final Spanned icon;

    @NotNull
    private final String iconBackgroundColor;

    @NotNull
    private final String iconColor;

    @NotNull
    private final String text;

    public BottomDescription(@NotNull String str, @NotNull Spanned spanned, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TEXT);
        Intrinsics.checkNotNullParameter(spanned, "icon");
        Intrinsics.checkNotNullParameter(str2, "iconColor");
        Intrinsics.checkNotNullParameter(str3, "iconBackgroundColor");
        Intrinsics.checkNotNullParameter(str4, "accessibilityText");
        this.text = str;
        this.icon = spanned;
        this.iconColor = str2;
        this.iconBackgroundColor = str3;
        this.accessibilityText = str4;
    }

    public static /* synthetic */ BottomDescription copy$default(BottomDescription bottomDescription, String str, Spanned spanned, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bottomDescription.text;
        }
        if ((i & 2) != 0) {
            spanned = bottomDescription.icon;
        }
        if ((i & 4) != 0) {
            str2 = bottomDescription.iconColor;
        }
        if ((i & 8) != 0) {
            str3 = bottomDescription.iconBackgroundColor;
        }
        if ((i & 16) != 0) {
            str4 = bottomDescription.accessibilityText;
        }
        String str5 = str4;
        String str6 = str2;
        return bottomDescription.copy(str, spanned, str6, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Spanned getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final BottomDescription copy(@NotNull String text, @NotNull Spanned icon, @NotNull String iconColor, @NotNull String iconBackgroundColor, @NotNull String accessibilityText) {
        Intrinsics.checkNotNullParameter(text, RecommenderThemerConstants.TEXT);
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(iconColor, "iconColor");
        Intrinsics.checkNotNullParameter(iconBackgroundColor, "iconBackgroundColor");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        return new BottomDescription(text, icon, iconColor, iconBackgroundColor, accessibilityText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomDescription)) {
            return false;
        }
        BottomDescription bottomDescription = (BottomDescription) other;
        return Intrinsics.areEqual(this.text, bottomDescription.text) && Intrinsics.areEqual(this.icon, bottomDescription.icon) && Intrinsics.areEqual(this.iconColor, bottomDescription.iconColor) && Intrinsics.areEqual(this.iconBackgroundColor, bottomDescription.iconBackgroundColor) && Intrinsics.areEqual(this.accessibilityText, bottomDescription.accessibilityText);
    }

    @NotNull
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final Spanned getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    @NotNull
    public final String getIconColor() {
        return this.iconColor;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + this.icon.hashCode()) * 31) + this.iconColor.hashCode()) * 31) + this.iconBackgroundColor.hashCode()) * 31) + this.accessibilityText.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.text;
        Spanned spanned = this.icon;
        return "BottomDescription(text=" + str + ", icon=" + ((Object) spanned) + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ", accessibilityText=" + this.accessibilityText + ")";
    }
}
