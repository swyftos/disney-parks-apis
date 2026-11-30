package com.disney.wdpro.support.flex;

import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.support.dashboard.Text;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorScreen.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/flex/ErrorScreen;", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/disney/wdpro/support/flex/ColorUI;", "icon", "Lcom/disney/wdpro/support/flex/Icon;", "subtitle", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "(Lcom/disney/wdpro/facility/flex/DynamicAnalytics;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/Icon;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getIcon", "()Lcom/disney/wdpro/support/flex/Icon;", "getSubtitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ErrorScreen {
    private final DynamicAnalytics analytics;
    private final ColorUI backgroundColor;
    private final Icon icon;
    private final Text subtitle;
    private final Text title;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public final ErrorScreen copy(DynamicAnalytics analytics, ColorUI backgroundColor, Icon icon, Text subtitle, Text title) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(backgroundColor, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ErrorScreen(analytics, backgroundColor, icon, subtitle, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreen)) {
            return false;
        }
        ErrorScreen errorScreen = (ErrorScreen) other;
        return Intrinsics.areEqual(this.analytics, errorScreen.analytics) && Intrinsics.areEqual(this.backgroundColor, errorScreen.backgroundColor) && Intrinsics.areEqual(this.icon, errorScreen.icon) && Intrinsics.areEqual(this.subtitle, errorScreen.subtitle) && Intrinsics.areEqual(this.title, errorScreen.title);
    }

    public int hashCode() {
        return (((((((this.analytics.hashCode() * 31) + this.backgroundColor.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "ErrorScreen(analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", icon=" + this.icon + ", subtitle=" + this.subtitle + ", title=" + this.title + ')';
    }

    public ErrorScreen(DynamicAnalytics dynamicAnalytics, ColorUI colorUI, Icon icon, Text text, Text text2) {
        Intrinsics.checkNotNullParameter(dynamicAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(colorUI, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "subtitle");
        Intrinsics.checkNotNullParameter(text2, "title");
        this.analytics = dynamicAnalytics;
        this.backgroundColor = colorUI;
        this.icon = icon;
        this.subtitle = text;
        this.title = text2;
    }

    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    public final Text getTitle() {
        return this.title;
    }
}
