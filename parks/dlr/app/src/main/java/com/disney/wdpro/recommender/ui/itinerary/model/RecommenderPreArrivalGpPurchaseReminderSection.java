package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "sectionHeader", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection$SectionHeaderContent;", "reminders", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection$SectionHeaderContent;Ljava/util/List;)V", "getSectionHeader", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection$SectionHeaderContent;", "getReminders", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "SectionHeaderContent", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderPreArrivalGpPurchaseReminderSection extends RecommenderGpPurchaseReminderSectionContent {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders;

    @Nullable
    private final SectionHeaderContent sectionHeader;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection$SectionHeaderContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subTitle", "peptasiaIcon", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubTitle", "getPeptasiaIcon", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class SectionHeaderContent {
        public static final int $stable = 8;

        @NotNull
        private final String peptasiaIcon;

        @NotNull
        private final TextWithAccessibility subTitle;

        @NotNull
        private final TextWithAccessibility title;

        public SectionHeaderContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subTitle");
            Intrinsics.checkNotNullParameter(str, "peptasiaIcon");
            this.title = textWithAccessibility;
            this.subTitle = textWithAccessibility2;
            this.peptasiaIcon = str;
        }

        public static /* synthetic */ SectionHeaderContent copy$default(SectionHeaderContent sectionHeaderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = sectionHeaderContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = sectionHeaderContent.subTitle;
            }
            if ((i & 4) != 0) {
                str = sectionHeaderContent.peptasiaIcon;
            }
            return sectionHeaderContent.copy(textWithAccessibility, textWithAccessibility2, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPeptasiaIcon() {
            return this.peptasiaIcon;
        }

        @NotNull
        public final SectionHeaderContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subTitle, @NotNull String peptasiaIcon) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
            return new SectionHeaderContent(title, subTitle, peptasiaIcon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionHeaderContent)) {
                return false;
            }
            SectionHeaderContent sectionHeaderContent = (SectionHeaderContent) other;
            return Intrinsics.areEqual(this.title, sectionHeaderContent.title) && Intrinsics.areEqual(this.subTitle, sectionHeaderContent.subTitle) && Intrinsics.areEqual(this.peptasiaIcon, sectionHeaderContent.peptasiaIcon);
        }

        @NotNull
        public final String getPeptasiaIcon() {
            return this.peptasiaIcon;
        }

        @NotNull
        public final TextWithAccessibility getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.peptasiaIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "SectionHeaderContent(title=" + this.title + ", subTitle=" + this.subTitle + ", peptasiaIcon=" + this.peptasiaIcon + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderPreArrivalGpPurchaseReminderSection(@Nullable SectionHeaderContent sectionHeaderContent, @NotNull List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> list) {
        super(null);
        Intrinsics.checkNotNullParameter(list, "reminders");
        this.sectionHeader = sectionHeaderContent;
        this.reminders = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPreArrivalGpPurchaseReminderSection copy$default(RecommenderPreArrivalGpPurchaseReminderSection recommenderPreArrivalGpPurchaseReminderSection, SectionHeaderContent sectionHeaderContent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sectionHeaderContent = recommenderPreArrivalGpPurchaseReminderSection.sectionHeader;
        }
        if ((i & 2) != 0) {
            list = recommenderPreArrivalGpPurchaseReminderSection.reminders;
        }
        return recommenderPreArrivalGpPurchaseReminderSection.copy(sectionHeaderContent, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SectionHeaderContent getSectionHeader() {
        return this.sectionHeader;
    }

    @NotNull
    public final List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> component2() {
        return this.reminders;
    }

    @NotNull
    public final RecommenderPreArrivalGpPurchaseReminderSection copy(@Nullable SectionHeaderContent sectionHeader, @NotNull List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        return new RecommenderPreArrivalGpPurchaseReminderSection(sectionHeader, reminders);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPreArrivalGpPurchaseReminderSection)) {
            return false;
        }
        RecommenderPreArrivalGpPurchaseReminderSection recommenderPreArrivalGpPurchaseReminderSection = (RecommenderPreArrivalGpPurchaseReminderSection) other;
        return Intrinsics.areEqual(this.sectionHeader, recommenderPreArrivalGpPurchaseReminderSection.sectionHeader) && Intrinsics.areEqual(this.reminders, recommenderPreArrivalGpPurchaseReminderSection.reminders);
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent
    @NotNull
    public List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> getReminders() {
        return this.reminders;
    }

    @Nullable
    public final SectionHeaderContent getSectionHeader() {
        return this.sectionHeader;
    }

    public int hashCode() {
        SectionHeaderContent sectionHeaderContent = this.sectionHeader;
        return ((sectionHeaderContent == null ? 0 : sectionHeaderContent.hashCode()) * 31) + this.reminders.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderPreArrivalGpPurchaseReminderSection(sectionHeader=" + this.sectionHeader + ", reminders=" + this.reminders + ")";
    }
}
