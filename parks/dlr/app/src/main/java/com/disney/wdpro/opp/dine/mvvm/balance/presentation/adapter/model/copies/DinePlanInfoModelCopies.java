package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanInfoModelCopies;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "quickServiceTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "quickServiceText", "snackTitle", "snackText", "knowBeforeOrderTitle", "knowBeforeOrderText", "dinePlanNoticeTitle", "dinePlanNoticeParagraph1", "dinePlanNoticeParagraph2", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQuickServiceTitle", "()Ljava/lang/String;", "getQuickServiceText", "getSnackTitle", "getSnackText", "getKnowBeforeOrderTitle", "getKnowBeforeOrderText", "getDinePlanNoticeTitle", "getDinePlanNoticeParagraph1", "getDinePlanNoticeParagraph2", "getDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanInfoModelCopies {
    public static final int $stable = 0;

    @NotNull
    private final String dinePlanNoticeParagraph1;

    @NotNull
    private final String dinePlanNoticeParagraph2;

    @NotNull
    private final String dinePlanNoticeTitle;

    @NotNull
    private final String disclaimer;

    @NotNull
    private final String knowBeforeOrderText;

    @NotNull
    private final String knowBeforeOrderTitle;

    @NotNull
    private final String quickServiceText;

    @NotNull
    private final String quickServiceTitle;

    @NotNull
    private final String snackText;

    @NotNull
    private final String snackTitle;

    public DinePlanInfoModelCopies(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
        Intrinsics.checkNotNullParameter(str, "quickServiceTitle");
        Intrinsics.checkNotNullParameter(str2, "quickServiceText");
        Intrinsics.checkNotNullParameter(str3, "snackTitle");
        Intrinsics.checkNotNullParameter(str4, "snackText");
        Intrinsics.checkNotNullParameter(str5, "knowBeforeOrderTitle");
        Intrinsics.checkNotNullParameter(str6, "knowBeforeOrderText");
        Intrinsics.checkNotNullParameter(str7, "dinePlanNoticeTitle");
        Intrinsics.checkNotNullParameter(str8, "dinePlanNoticeParagraph1");
        Intrinsics.checkNotNullParameter(str9, "dinePlanNoticeParagraph2");
        Intrinsics.checkNotNullParameter(str10, "disclaimer");
        this.quickServiceTitle = str;
        this.quickServiceText = str2;
        this.snackTitle = str3;
        this.snackText = str4;
        this.knowBeforeOrderTitle = str5;
        this.knowBeforeOrderText = str6;
        this.dinePlanNoticeTitle = str7;
        this.dinePlanNoticeParagraph1 = str8;
        this.dinePlanNoticeParagraph2 = str9;
        this.disclaimer = str10;
    }

    public static /* synthetic */ DinePlanInfoModelCopies copy$default(DinePlanInfoModelCopies dinePlanInfoModelCopies, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dinePlanInfoModelCopies.quickServiceTitle;
        }
        if ((i & 2) != 0) {
            str2 = dinePlanInfoModelCopies.quickServiceText;
        }
        if ((i & 4) != 0) {
            str3 = dinePlanInfoModelCopies.snackTitle;
        }
        if ((i & 8) != 0) {
            str4 = dinePlanInfoModelCopies.snackText;
        }
        if ((i & 16) != 0) {
            str5 = dinePlanInfoModelCopies.knowBeforeOrderTitle;
        }
        if ((i & 32) != 0) {
            str6 = dinePlanInfoModelCopies.knowBeforeOrderText;
        }
        if ((i & 64) != 0) {
            str7 = dinePlanInfoModelCopies.dinePlanNoticeTitle;
        }
        if ((i & 128) != 0) {
            str8 = dinePlanInfoModelCopies.dinePlanNoticeParagraph1;
        }
        if ((i & 256) != 0) {
            str9 = dinePlanInfoModelCopies.dinePlanNoticeParagraph2;
        }
        if ((i & 512) != 0) {
            str10 = dinePlanInfoModelCopies.disclaimer;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return dinePlanInfoModelCopies.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuickServiceTitle() {
        return this.quickServiceTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuickServiceText() {
        return this.quickServiceText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSnackTitle() {
        return this.snackTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSnackText() {
        return this.snackText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKnowBeforeOrderTitle() {
        return this.knowBeforeOrderTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKnowBeforeOrderText() {
        return this.knowBeforeOrderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDinePlanNoticeTitle() {
        return this.dinePlanNoticeTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDinePlanNoticeParagraph1() {
        return this.dinePlanNoticeParagraph1;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDinePlanNoticeParagraph2() {
        return this.dinePlanNoticeParagraph2;
    }

    @NotNull
    public final DinePlanInfoModelCopies copy(@NotNull String quickServiceTitle, @NotNull String quickServiceText, @NotNull String snackTitle, @NotNull String snackText, @NotNull String knowBeforeOrderTitle, @NotNull String knowBeforeOrderText, @NotNull String dinePlanNoticeTitle, @NotNull String dinePlanNoticeParagraph1, @NotNull String dinePlanNoticeParagraph2, @NotNull String disclaimer) {
        Intrinsics.checkNotNullParameter(quickServiceTitle, "quickServiceTitle");
        Intrinsics.checkNotNullParameter(quickServiceText, "quickServiceText");
        Intrinsics.checkNotNullParameter(snackTitle, "snackTitle");
        Intrinsics.checkNotNullParameter(snackText, "snackText");
        Intrinsics.checkNotNullParameter(knowBeforeOrderTitle, "knowBeforeOrderTitle");
        Intrinsics.checkNotNullParameter(knowBeforeOrderText, "knowBeforeOrderText");
        Intrinsics.checkNotNullParameter(dinePlanNoticeTitle, "dinePlanNoticeTitle");
        Intrinsics.checkNotNullParameter(dinePlanNoticeParagraph1, "dinePlanNoticeParagraph1");
        Intrinsics.checkNotNullParameter(dinePlanNoticeParagraph2, "dinePlanNoticeParagraph2");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        return new DinePlanInfoModelCopies(quickServiceTitle, quickServiceText, snackTitle, snackText, knowBeforeOrderTitle, knowBeforeOrderText, dinePlanNoticeTitle, dinePlanNoticeParagraph1, dinePlanNoticeParagraph2, disclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanInfoModelCopies)) {
            return false;
        }
        DinePlanInfoModelCopies dinePlanInfoModelCopies = (DinePlanInfoModelCopies) other;
        return Intrinsics.areEqual(this.quickServiceTitle, dinePlanInfoModelCopies.quickServiceTitle) && Intrinsics.areEqual(this.quickServiceText, dinePlanInfoModelCopies.quickServiceText) && Intrinsics.areEqual(this.snackTitle, dinePlanInfoModelCopies.snackTitle) && Intrinsics.areEqual(this.snackText, dinePlanInfoModelCopies.snackText) && Intrinsics.areEqual(this.knowBeforeOrderTitle, dinePlanInfoModelCopies.knowBeforeOrderTitle) && Intrinsics.areEqual(this.knowBeforeOrderText, dinePlanInfoModelCopies.knowBeforeOrderText) && Intrinsics.areEqual(this.dinePlanNoticeTitle, dinePlanInfoModelCopies.dinePlanNoticeTitle) && Intrinsics.areEqual(this.dinePlanNoticeParagraph1, dinePlanInfoModelCopies.dinePlanNoticeParagraph1) && Intrinsics.areEqual(this.dinePlanNoticeParagraph2, dinePlanInfoModelCopies.dinePlanNoticeParagraph2) && Intrinsics.areEqual(this.disclaimer, dinePlanInfoModelCopies.disclaimer);
    }

    @NotNull
    public final String getDinePlanNoticeParagraph1() {
        return this.dinePlanNoticeParagraph1;
    }

    @NotNull
    public final String getDinePlanNoticeParagraph2() {
        return this.dinePlanNoticeParagraph2;
    }

    @NotNull
    public final String getDinePlanNoticeTitle() {
        return this.dinePlanNoticeTitle;
    }

    @NotNull
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final String getKnowBeforeOrderText() {
        return this.knowBeforeOrderText;
    }

    @NotNull
    public final String getKnowBeforeOrderTitle() {
        return this.knowBeforeOrderTitle;
    }

    @NotNull
    public final String getQuickServiceText() {
        return this.quickServiceText;
    }

    @NotNull
    public final String getQuickServiceTitle() {
        return this.quickServiceTitle;
    }

    @NotNull
    public final String getSnackText() {
        return this.snackText;
    }

    @NotNull
    public final String getSnackTitle() {
        return this.snackTitle;
    }

    public int hashCode() {
        return (((((((((((((((((this.quickServiceTitle.hashCode() * 31) + this.quickServiceText.hashCode()) * 31) + this.snackTitle.hashCode()) * 31) + this.snackText.hashCode()) * 31) + this.knowBeforeOrderTitle.hashCode()) * 31) + this.knowBeforeOrderText.hashCode()) * 31) + this.dinePlanNoticeTitle.hashCode()) * 31) + this.dinePlanNoticeParagraph1.hashCode()) * 31) + this.dinePlanNoticeParagraph2.hashCode()) * 31) + this.disclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanInfoModelCopies(quickServiceTitle=" + this.quickServiceTitle + ", quickServiceText=" + this.quickServiceText + ", snackTitle=" + this.snackTitle + ", snackText=" + this.snackText + ", knowBeforeOrderTitle=" + this.knowBeforeOrderTitle + ", knowBeforeOrderText=" + this.knowBeforeOrderText + ", dinePlanNoticeTitle=" + this.dinePlanNoticeTitle + ", dinePlanNoticeParagraph1=" + this.dinePlanNoticeParagraph1 + ", dinePlanNoticeParagraph2=" + this.dinePlanNoticeParagraph2 + ", disclaimer=" + this.disclaimer + ")";
    }
}
