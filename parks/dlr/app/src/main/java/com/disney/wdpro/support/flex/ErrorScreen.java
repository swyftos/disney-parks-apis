package com.disney.wdpro.support.flex;

import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/flex/ErrorScreen;", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "backgroundColor", "Lcom/disney/wdpro/support/flex/ColorUI;", CBSpecialEventsConstants.ICON, "Lcom/disney/wdpro/support/flex/Icon;", "subtitle", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "<init>", "(Lcom/disney/wdpro/facility/flex/DynamicAnalytics;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/Icon;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getIcon", "()Lcom/disney/wdpro/support/flex/Icon;", "getSubtitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorScreen {
    public static final int $stable = 8;

    @NotNull
    private final DynamicAnalytics analytics;

    @NotNull
    private final ColorUI backgroundColor;

    @NotNull
    private final Icon icon;

    @NotNull
    private final Text subtitle;

    @NotNull
    private final Text title;

    public ErrorScreen(@NotNull DynamicAnalytics dynamicAnalytics, @NotNull ColorUI colorUI, @NotNull Icon icon, @NotNull Text text, @NotNull Text text2) {
        Intrinsics.checkNotNullParameter(dynamicAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(colorUI, "backgroundColor");
        Intrinsics.checkNotNullParameter(icon, CBSpecialEventsConstants.ICON);
        Intrinsics.checkNotNullParameter(text, "subtitle");
        Intrinsics.checkNotNullParameter(text2, CBSpecialEventsConstants.TITLE);
        this.analytics = dynamicAnalytics;
        this.backgroundColor = colorUI;
        this.icon = icon;
        this.subtitle = text;
        this.title = text2;
    }

    public static /* synthetic */ ErrorScreen copy$default(ErrorScreen errorScreen, DynamicAnalytics dynamicAnalytics, ColorUI colorUI, Icon icon, Text text, Text text2, int i, Object obj) {
        if ((i & 1) != 0) {
            dynamicAnalytics = errorScreen.analytics;
        }
        if ((i & 2) != 0) {
            colorUI = errorScreen.backgroundColor;
        }
        if ((i & 4) != 0) {
            icon = errorScreen.icon;
        }
        if ((i & 8) != 0) {
            text = errorScreen.subtitle;
        }
        if ((i & 16) != 0) {
            text2 = errorScreen.title;
        }
        Text text3 = text2;
        Icon icon2 = icon;
        return errorScreen.copy(dynamicAnalytics, colorUI, icon2, text, text3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    public final ErrorScreen copy(@NotNull DynamicAnalytics analytics, @NotNull ColorUI backgroundColor, @NotNull Icon icon, @NotNull Text subtitle, @NotNull Text title) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(icon, CBSpecialEventsConstants.ICON);
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        return new ErrorScreen(analytics, backgroundColor, icon, subtitle, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreen)) {
            return false;
        }
        ErrorScreen errorScreen = (ErrorScreen) other;
        return Intrinsics.areEqual(this.analytics, errorScreen.analytics) && Intrinsics.areEqual(this.backgroundColor, errorScreen.backgroundColor) && Intrinsics.areEqual(this.icon, errorScreen.icon) && Intrinsics.areEqual(this.subtitle, errorScreen.subtitle) && Intrinsics.areEqual(this.title, errorScreen.title);
    }

    @NotNull
    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.analytics.hashCode() * 31) + this.backgroundColor.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorScreen(analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", icon=" + this.icon + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }
}
