package com.disney.wdpro.recommender.cms.database.dto.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "", "reminderType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "headerState", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGpPurchaseReminderHeader;", "cards", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGpPurchaseReminderCard;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGpPurchaseReminderHeader;Ljava/util/List;)V", "getReminderType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "getHeaderState", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGpPurchaseReminderHeader;", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ReminderType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGeniePlusPurchaseReminderSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGeniePlusPurchaseReminderSection.kt\ncom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final /* data */ class RecommenderGeniePlusPurchaseReminderSection {

    @NotNull
    private final List<RecommenderGpPurchaseReminderCard> cards;

    @Nullable
    private final RecommenderGpPurchaseReminderHeader headerState;

    @NotNull
    private final ReminderType reminderType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "", "<init>", "(Ljava/lang/String;I)V", "DAY_OF", "PRE_ARRIVAL", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ReminderType {
        DAY_OF,
        PRE_ARRIVAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ReminderType> getEntries() {
            return $ENTRIES;
        }
    }

    public RecommenderGeniePlusPurchaseReminderSection(@NotNull ReminderType reminderType, @Nullable RecommenderGpPurchaseReminderHeader recommenderGpPurchaseReminderHeader, @NotNull List<RecommenderGpPurchaseReminderCard> list) {
        Intrinsics.checkNotNullParameter(reminderType, "reminderType");
        Intrinsics.checkNotNullParameter(list, "cards");
        this.reminderType = reminderType;
        this.headerState = recommenderGpPurchaseReminderHeader;
        this.cards = list;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("The card list for the G+ reminders is empty");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderGeniePlusPurchaseReminderSection copy$default(RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection, ReminderType reminderType, RecommenderGpPurchaseReminderHeader recommenderGpPurchaseReminderHeader, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            reminderType = recommenderGeniePlusPurchaseReminderSection.reminderType;
        }
        if ((i & 2) != 0) {
            recommenderGpPurchaseReminderHeader = recommenderGeniePlusPurchaseReminderSection.headerState;
        }
        if ((i & 4) != 0) {
            list = recommenderGeniePlusPurchaseReminderSection.cards;
        }
        return recommenderGeniePlusPurchaseReminderSection.copy(reminderType, recommenderGpPurchaseReminderHeader, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReminderType getReminderType() {
        return this.reminderType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderGpPurchaseReminderHeader getHeaderState() {
        return this.headerState;
    }

    @NotNull
    public final List<RecommenderGpPurchaseReminderCard> component3() {
        return this.cards;
    }

    @NotNull
    public final RecommenderGeniePlusPurchaseReminderSection copy(@NotNull ReminderType reminderType, @Nullable RecommenderGpPurchaseReminderHeader headerState, @NotNull List<RecommenderGpPurchaseReminderCard> cards) {
        Intrinsics.checkNotNullParameter(reminderType, "reminderType");
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new RecommenderGeniePlusPurchaseReminderSection(reminderType, headerState, cards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGeniePlusPurchaseReminderSection)) {
            return false;
        }
        RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection = (RecommenderGeniePlusPurchaseReminderSection) other;
        return this.reminderType == recommenderGeniePlusPurchaseReminderSection.reminderType && Intrinsics.areEqual(this.headerState, recommenderGeniePlusPurchaseReminderSection.headerState) && Intrinsics.areEqual(this.cards, recommenderGeniePlusPurchaseReminderSection.cards);
    }

    @NotNull
    public final List<RecommenderGpPurchaseReminderCard> getCards() {
        return this.cards;
    }

    @Nullable
    public final RecommenderGpPurchaseReminderHeader getHeaderState() {
        return this.headerState;
    }

    @NotNull
    public final ReminderType getReminderType() {
        return this.reminderType;
    }

    public int hashCode() {
        int iHashCode = this.reminderType.hashCode() * 31;
        RecommenderGpPurchaseReminderHeader recommenderGpPurchaseReminderHeader = this.headerState;
        return ((iHashCode + (recommenderGpPurchaseReminderHeader == null ? 0 : recommenderGpPurchaseReminderHeader.hashCode())) * 31) + this.cards.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderGeniePlusPurchaseReminderSection(reminderType=" + this.reminderType + ", headerState=" + this.headerState + ", cards=" + this.cards + ")";
    }
}
