package com.disney.wdpro.eservices_ui.commons.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Jc\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;", "", "title", "", "explanatoryText", "mainCtaText", "mainCtaDeepLink", "mainCtaAnalyticsAction", "secondaryCtaText", "secondaryCtaDeepLink", "secondaryCtaAnalyticsAction", "lastUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getExplanatoryText", "getMainCtaText", "getMainCtaDeepLink", "getMainCtaAnalyticsAction", "getSecondaryCtaText", "getSecondaryCtaDeepLink", "getSecondaryCtaAnalyticsAction", "getLastUpdate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ResortCardInfo {

    @NotNull
    private final String explanatoryText;

    @NotNull
    private final String lastUpdate;

    @NotNull
    private final String mainCtaAnalyticsAction;

    @NotNull
    private final String mainCtaDeepLink;

    @NotNull
    private final String mainCtaText;

    @NotNull
    private final String secondaryCtaAnalyticsAction;

    @NotNull
    private final String secondaryCtaDeepLink;

    @NotNull
    private final String secondaryCtaText;

    @NotNull
    private final String title;

    public ResortCardInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "explanatoryText");
        Intrinsics.checkNotNullParameter(str3, "mainCtaText");
        Intrinsics.checkNotNullParameter(str4, "mainCtaDeepLink");
        Intrinsics.checkNotNullParameter(str5, "mainCtaAnalyticsAction");
        Intrinsics.checkNotNullParameter(str6, "secondaryCtaText");
        Intrinsics.checkNotNullParameter(str7, "secondaryCtaDeepLink");
        Intrinsics.checkNotNullParameter(str8, "secondaryCtaAnalyticsAction");
        Intrinsics.checkNotNullParameter(str9, "lastUpdate");
        this.title = str;
        this.explanatoryText = str2;
        this.mainCtaText = str3;
        this.mainCtaDeepLink = str4;
        this.mainCtaAnalyticsAction = str5;
        this.secondaryCtaText = str6;
        this.secondaryCtaDeepLink = str7;
        this.secondaryCtaAnalyticsAction = str8;
        this.lastUpdate = str9;
    }

    public static /* synthetic */ ResortCardInfo copy$default(ResortCardInfo resortCardInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = resortCardInfo.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = resortCardInfo.getExplanatoryText();
        }
        if ((i & 4) != 0) {
            str3 = resortCardInfo.getMainCtaText();
        }
        if ((i & 8) != 0) {
            str4 = resortCardInfo.getMainCtaDeepLink();
        }
        if ((i & 16) != 0) {
            str5 = resortCardInfo.getMainCtaAnalyticsAction();
        }
        if ((i & 32) != 0) {
            str6 = resortCardInfo.getSecondaryCtaText();
        }
        if ((i & 64) != 0) {
            str7 = resortCardInfo.getSecondaryCtaDeepLink();
        }
        if ((i & 128) != 0) {
            str8 = resortCardInfo.getSecondaryCtaAnalyticsAction();
        }
        if ((i & 256) != 0) {
            str9 = resortCardInfo.getLastUpdate();
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return resortCardInfo.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component2() {
        return getExplanatoryText();
    }

    @NotNull
    public final String component3() {
        return getMainCtaText();
    }

    @NotNull
    public final String component4() {
        return getMainCtaDeepLink();
    }

    @NotNull
    public final String component5() {
        return getMainCtaAnalyticsAction();
    }

    @NotNull
    public final String component6() {
        return getSecondaryCtaText();
    }

    @NotNull
    public final String component7() {
        return getSecondaryCtaDeepLink();
    }

    @NotNull
    public final String component8() {
        return getSecondaryCtaAnalyticsAction();
    }

    @NotNull
    public final String component9() {
        return getLastUpdate();
    }

    @NotNull
    public final ResortCardInfo copy(@NotNull String title, @NotNull String explanatoryText, @NotNull String mainCtaText, @NotNull String mainCtaDeepLink, @NotNull String mainCtaAnalyticsAction, @NotNull String secondaryCtaText, @NotNull String secondaryCtaDeepLink, @NotNull String secondaryCtaAnalyticsAction, @NotNull String lastUpdate) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(explanatoryText, "explanatoryText");
        Intrinsics.checkNotNullParameter(mainCtaText, "mainCtaText");
        Intrinsics.checkNotNullParameter(mainCtaDeepLink, "mainCtaDeepLink");
        Intrinsics.checkNotNullParameter(mainCtaAnalyticsAction, "mainCtaAnalyticsAction");
        Intrinsics.checkNotNullParameter(secondaryCtaText, "secondaryCtaText");
        Intrinsics.checkNotNullParameter(secondaryCtaDeepLink, "secondaryCtaDeepLink");
        Intrinsics.checkNotNullParameter(secondaryCtaAnalyticsAction, "secondaryCtaAnalyticsAction");
        Intrinsics.checkNotNullParameter(lastUpdate, "lastUpdate");
        return new ResortCardInfo(title, explanatoryText, mainCtaText, mainCtaDeepLink, mainCtaAnalyticsAction, secondaryCtaText, secondaryCtaDeepLink, secondaryCtaAnalyticsAction, lastUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortCardInfo)) {
            return false;
        }
        ResortCardInfo resortCardInfo = (ResortCardInfo) other;
        return Intrinsics.areEqual(getTitle(), resortCardInfo.getTitle()) && Intrinsics.areEqual(getExplanatoryText(), resortCardInfo.getExplanatoryText()) && Intrinsics.areEqual(getMainCtaText(), resortCardInfo.getMainCtaText()) && Intrinsics.areEqual(getMainCtaDeepLink(), resortCardInfo.getMainCtaDeepLink()) && Intrinsics.areEqual(getMainCtaAnalyticsAction(), resortCardInfo.getMainCtaAnalyticsAction()) && Intrinsics.areEqual(getSecondaryCtaText(), resortCardInfo.getSecondaryCtaText()) && Intrinsics.areEqual(getSecondaryCtaDeepLink(), resortCardInfo.getSecondaryCtaDeepLink()) && Intrinsics.areEqual(getSecondaryCtaAnalyticsAction(), resortCardInfo.getSecondaryCtaAnalyticsAction()) && Intrinsics.areEqual(getLastUpdate(), resortCardInfo.getLastUpdate());
    }

    @NotNull
    public String getExplanatoryText() {
        return this.explanatoryText;
    }

    @NotNull
    public String getLastUpdate() {
        return this.lastUpdate;
    }

    @NotNull
    public String getMainCtaAnalyticsAction() {
        return this.mainCtaAnalyticsAction;
    }

    @NotNull
    public String getMainCtaDeepLink() {
        return this.mainCtaDeepLink;
    }

    @NotNull
    public String getMainCtaText() {
        return this.mainCtaText;
    }

    @NotNull
    public String getSecondaryCtaAnalyticsAction() {
        return this.secondaryCtaAnalyticsAction;
    }

    @NotNull
    public String getSecondaryCtaDeepLink() {
        return this.secondaryCtaDeepLink;
    }

    @NotNull
    public String getSecondaryCtaText() {
        return this.secondaryCtaText;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((getTitle().hashCode() * 31) + getExplanatoryText().hashCode()) * 31) + getMainCtaText().hashCode()) * 31) + getMainCtaDeepLink().hashCode()) * 31) + getMainCtaAnalyticsAction().hashCode()) * 31) + getSecondaryCtaText().hashCode()) * 31) + getSecondaryCtaDeepLink().hashCode()) * 31) + getSecondaryCtaAnalyticsAction().hashCode()) * 31) + getLastUpdate().hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortCardInfo(title=" + getTitle() + ", explanatoryText=" + getExplanatoryText() + ", mainCtaText=" + getMainCtaText() + ", mainCtaDeepLink=" + getMainCtaDeepLink() + ", mainCtaAnalyticsAction=" + getMainCtaAnalyticsAction() + ", secondaryCtaText=" + getSecondaryCtaText() + ", secondaryCtaDeepLink=" + getSecondaryCtaDeepLink() + ", secondaryCtaAnalyticsAction=" + getSecondaryCtaAnalyticsAction() + ", lastUpdate=" + getLastUpdate() + ")";
    }
}
