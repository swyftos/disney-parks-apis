package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JP\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0006\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAffiliation;", "", "affiliation", "", "title", "titleAccessibility", "isActive", "", "cards", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCard;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getAffiliation", "()Ljava/lang/String;", "getTitle", "getTitleAccessibility", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAffiliation;", "equals", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentAffiliation {

    @Nullable
    private final String affiliation;

    @Nullable
    private final List<MmdpDocumentCard> cards;

    @Nullable
    private final Boolean isActive;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    public MmdpDocumentAffiliation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable List<MmdpDocumentCard> list) {
        this.affiliation = str;
        this.title = str2;
        this.titleAccessibility = str3;
        this.isActive = bool;
        this.cards = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpDocumentAffiliation copy$default(MmdpDocumentAffiliation mmdpDocumentAffiliation, String str, String str2, String str3, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpDocumentAffiliation.affiliation;
        }
        if ((i & 2) != 0) {
            str2 = mmdpDocumentAffiliation.title;
        }
        if ((i & 4) != 0) {
            str3 = mmdpDocumentAffiliation.titleAccessibility;
        }
        if ((i & 8) != 0) {
            bool = mmdpDocumentAffiliation.isActive;
        }
        if ((i & 16) != 0) {
            list = mmdpDocumentAffiliation.cards;
        }
        List list2 = list;
        String str4 = str3;
        return mmdpDocumentAffiliation.copy(str, str2, str4, bool, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    @Nullable
    public final List<MmdpDocumentCard> component5() {
        return this.cards;
    }

    @NotNull
    public final MmdpDocumentAffiliation copy(@Nullable String affiliation, @Nullable String title, @Nullable String titleAccessibility, @Nullable Boolean isActive, @Nullable List<MmdpDocumentCard> cards) {
        return new MmdpDocumentAffiliation(affiliation, title, titleAccessibility, isActive, cards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentAffiliation)) {
            return false;
        }
        MmdpDocumentAffiliation mmdpDocumentAffiliation = (MmdpDocumentAffiliation) other;
        return Intrinsics.areEqual(this.affiliation, mmdpDocumentAffiliation.affiliation) && Intrinsics.areEqual(this.title, mmdpDocumentAffiliation.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpDocumentAffiliation.titleAccessibility) && Intrinsics.areEqual(this.isActive, mmdpDocumentAffiliation.isActive) && Intrinsics.areEqual(this.cards, mmdpDocumentAffiliation.cards);
    }

    @Nullable
    public final String getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    public final List<MmdpDocumentCard> getCards() {
        return this.cards;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.affiliation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isActive;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<MmdpDocumentCard> list = this.cards;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentAffiliation(affiliation=" + this.affiliation + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", isActive=" + this.isActive + ", cards=" + this.cards + ")";
    }
}
