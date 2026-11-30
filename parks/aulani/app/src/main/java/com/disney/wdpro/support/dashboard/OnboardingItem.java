package com.disney.wdpro.support.dashboard;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u0017\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003J\t\u00102\u001a\u00020\u0015HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J§\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010<\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "", TtmlNode.ATTR_ID, "", "startGradientColor", "endGradientColor", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCtaCompleted", "primaryCtaCompletedIcon", "secondaryCta", "moduleCta", "closeCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "swipeAnalytics", "", "optedIn", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/Map;Z)V", "getCloseCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getEndGradientColor", "()Ljava/lang/String;", "getId", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getModuleCta", "getOptedIn", "()Z", "setOptedIn", "(Z)V", "getPrimaryCta", "getPrimaryCtaCompleted", "getPrimaryCtaCompletedIcon", "getSecondaryCta", "getStartGradientColor", "getSubtitle", "getSwipeAnalytics", "()Ljava/util/Map;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OnboardingItem {
    private final CTA closeCta;
    private final String endGradientColor;
    private final String id;
    private final ImageDefinition imageDefinition;
    private final CTA moduleCta;
    private boolean optedIn;
    private final CTA primaryCta;
    private final CTA primaryCtaCompleted;
    private final String primaryCtaCompletedIcon;
    private final CTA secondaryCta;
    private final String startGradientColor;
    private final CTA subtitle;
    private final Map<String, String> swipeAnalytics;
    private final Text title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getSubtitle() {
        return this.subtitle;
    }

    public final Map<String, String> component13() {
        return this.swipeAnalytics;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getOptedIn() {
        return this.optedIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartGradientColor() {
        return this.startGradientColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndGradientColor() {
        return this.endGradientColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getPrimaryCtaCompleted() {
        return this.primaryCtaCompleted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryCtaCompletedIcon() {
        return this.primaryCtaCompletedIcon;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getCloseCta() {
        return this.closeCta;
    }

    public final OnboardingItem copy(String id, String startGradientColor, String endGradientColor, CTA primaryCta, CTA primaryCtaCompleted, String primaryCtaCompletedIcon, CTA secondaryCta, CTA moduleCta, CTA closeCta, ImageDefinition imageDefinition, Text title, CTA subtitle, Map<String, String> swipeAnalytics, boolean optedIn) {
        Intrinsics.checkNotNullParameter(id, TtmlNode.ATTR_ID);
        Intrinsics.checkNotNullParameter(startGradientColor, "startGradientColor");
        Intrinsics.checkNotNullParameter(endGradientColor, "endGradientColor");
        Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
        Intrinsics.checkNotNullParameter(primaryCtaCompleted, "primaryCtaCompleted");
        Intrinsics.checkNotNullParameter(primaryCtaCompletedIcon, "primaryCtaCompletedIcon");
        Intrinsics.checkNotNullParameter(closeCta, "closeCta");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new OnboardingItem(id, startGradientColor, endGradientColor, primaryCta, primaryCtaCompleted, primaryCtaCompletedIcon, secondaryCta, moduleCta, closeCta, imageDefinition, title, subtitle, swipeAnalytics, optedIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingItem)) {
            return false;
        }
        OnboardingItem onboardingItem = (OnboardingItem) other;
        return Intrinsics.areEqual(this.id, onboardingItem.id) && Intrinsics.areEqual(this.startGradientColor, onboardingItem.startGradientColor) && Intrinsics.areEqual(this.endGradientColor, onboardingItem.endGradientColor) && Intrinsics.areEqual(this.primaryCta, onboardingItem.primaryCta) && Intrinsics.areEqual(this.primaryCtaCompleted, onboardingItem.primaryCtaCompleted) && Intrinsics.areEqual(this.primaryCtaCompletedIcon, onboardingItem.primaryCtaCompletedIcon) && Intrinsics.areEqual(this.secondaryCta, onboardingItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, onboardingItem.moduleCta) && Intrinsics.areEqual(this.closeCta, onboardingItem.closeCta) && Intrinsics.areEqual(this.imageDefinition, onboardingItem.imageDefinition) && Intrinsics.areEqual(this.title, onboardingItem.title) && Intrinsics.areEqual(this.subtitle, onboardingItem.subtitle) && Intrinsics.areEqual(this.swipeAnalytics, onboardingItem.swipeAnalytics) && this.optedIn == onboardingItem.optedIn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.startGradientColor.hashCode()) * 31) + this.endGradientColor.hashCode()) * 31) + this.primaryCta.hashCode()) * 31) + this.primaryCtaCompleted.hashCode()) * 31) + this.primaryCtaCompletedIcon.hashCode()) * 31;
        CTA cta = this.secondaryCta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.moduleCta;
        int iHashCode3 = (((((((((iHashCode2 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.closeCta.hashCode()) * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
        Map<String, String> map = this.swipeAnalytics;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        boolean z = this.optedIn;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode4 + r3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OnboardingItem(id=");
        sb.append(this.id).append(", startGradientColor=").append(this.startGradientColor).append(", endGradientColor=").append(this.endGradientColor).append(", primaryCta=").append(this.primaryCta).append(", primaryCtaCompleted=").append(this.primaryCtaCompleted).append(", primaryCtaCompletedIcon=").append(this.primaryCtaCompletedIcon).append(", secondaryCta=").append(this.secondaryCta).append(", moduleCta=").append(this.moduleCta).append(", closeCta=").append(this.closeCta).append(", imageDefinition=").append(this.imageDefinition).append(", title=").append(this.title).append(", subtitle=");
        sb.append(this.subtitle).append(", swipeAnalytics=").append(this.swipeAnalytics).append(", optedIn=").append(this.optedIn).append(')');
        return sb.toString();
    }

    public OnboardingItem(String str, String str2, String str3, CTA cta, CTA cta2, String str4, CTA cta3, CTA cta4, CTA cta5, ImageDefinition imageDefinition, Text text, CTA cta6, Map<String, String> map, boolean z) {
        Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_ID);
        Intrinsics.checkNotNullParameter(str2, "startGradientColor");
        Intrinsics.checkNotNullParameter(str3, "endGradientColor");
        Intrinsics.checkNotNullParameter(cta, "primaryCta");
        Intrinsics.checkNotNullParameter(cta2, "primaryCtaCompleted");
        Intrinsics.checkNotNullParameter(str4, "primaryCtaCompletedIcon");
        Intrinsics.checkNotNullParameter(cta5, "closeCta");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(cta6, "subtitle");
        this.id = str;
        this.startGradientColor = str2;
        this.endGradientColor = str3;
        this.primaryCta = cta;
        this.primaryCtaCompleted = cta2;
        this.primaryCtaCompletedIcon = str4;
        this.secondaryCta = cta3;
        this.moduleCta = cta4;
        this.closeCta = cta5;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.subtitle = cta6;
        this.swipeAnalytics = map;
        this.optedIn = z;
    }

    public /* synthetic */ OnboardingItem(String str, String str2, String str3, CTA cta, CTA cta2, String str4, CTA cta3, CTA cta4, CTA cta5, ImageDefinition imageDefinition, Text text, CTA cta6, Map map, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, cta, cta2, str4, (i & 64) != 0 ? null : cta3, (i & 128) != 0 ? null : cta4, cta5, imageDefinition, text, cta6, (i & 4096) != 0 ? null : map, (i & 8192) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getStartGradientColor() {
        return this.startGradientColor;
    }

    public final String getEndGradientColor() {
        return this.endGradientColor;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getPrimaryCtaCompleted() {
        return this.primaryCtaCompleted;
    }

    public final String getPrimaryCtaCompletedIcon() {
        return this.primaryCtaCompletedIcon;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public final CTA getCloseCta() {
        return this.closeCta;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final CTA getSubtitle() {
        return this.subtitle;
    }

    public final Map<String, String> getSwipeAnalytics() {
        return this.swipeAnalytics;
    }

    public final boolean getOptedIn() {
        return this.optedIn;
    }

    public final void setOptedIn(boolean z) {
        this.optedIn = z;
    }
}
