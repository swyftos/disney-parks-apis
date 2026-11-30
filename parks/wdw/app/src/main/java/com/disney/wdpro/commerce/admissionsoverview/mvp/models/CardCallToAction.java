package com.disney.wdpro.commerce.admissionsoverview.mvp.models;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.dash.dao.z;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJX\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b \u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/CardCallToAction;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewSection;", "admissionsOverviewSection", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewMedia;", "admissionsOverviewMedia", "", "link", CheckoutCouchbaseConstants.TITLE, "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "component1", "()Lcom/google/common/base/p;", "component2", "component3", "component4", "copy", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/CardCallToAction;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/common/base/p;", "getAdmissionsOverviewSection", "getAdmissionsOverviewMedia", "getLink", "getTitle", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardCallToAction implements Serializable {

    @SerializedName("media")
    @Nullable
    private final p<AdmissionsOverviewMedia> admissionsOverviewMedia;

    @SerializedName(z.SECTIONS_PROPERTY)
    @Nullable
    private final p<AdmissionsOverviewSection> admissionsOverviewSection;

    @Nullable
    private final p<String> link;

    @Nullable
    private final p<String> title;

    public CardCallToAction() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardCallToAction copy$default(CardCallToAction cardCallToAction, p pVar, p pVar2, p pVar3, p pVar4, int i, Object obj) {
        if ((i & 1) != 0) {
            pVar = cardCallToAction.admissionsOverviewSection;
        }
        if ((i & 2) != 0) {
            pVar2 = cardCallToAction.admissionsOverviewMedia;
        }
        if ((i & 4) != 0) {
            pVar3 = cardCallToAction.link;
        }
        if ((i & 8) != 0) {
            pVar4 = cardCallToAction.title;
        }
        return cardCallToAction.copy(pVar, pVar2, pVar3, pVar4);
    }

    @Nullable
    public final p<AdmissionsOverviewSection> component1() {
        return this.admissionsOverviewSection;
    }

    @Nullable
    public final p<AdmissionsOverviewMedia> component2() {
        return this.admissionsOverviewMedia;
    }

    @Nullable
    public final p<String> component3() {
        return this.link;
    }

    @Nullable
    public final p<String> component4() {
        return this.title;
    }

    @NotNull
    public final CardCallToAction copy(@Nullable p<AdmissionsOverviewSection> admissionsOverviewSection, @Nullable p<AdmissionsOverviewMedia> admissionsOverviewMedia, @Nullable p<String> link, @Nullable p<String> title) {
        return new CardCallToAction(admissionsOverviewSection, admissionsOverviewMedia, link, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardCallToAction)) {
            return false;
        }
        CardCallToAction cardCallToAction = (CardCallToAction) other;
        return Intrinsics.areEqual(this.admissionsOverviewSection, cardCallToAction.admissionsOverviewSection) && Intrinsics.areEqual(this.admissionsOverviewMedia, cardCallToAction.admissionsOverviewMedia) && Intrinsics.areEqual(this.link, cardCallToAction.link) && Intrinsics.areEqual(this.title, cardCallToAction.title);
    }

    @Nullable
    public final p<AdmissionsOverviewMedia> getAdmissionsOverviewMedia() {
        return this.admissionsOverviewMedia;
    }

    @Nullable
    public final p<AdmissionsOverviewSection> getAdmissionsOverviewSection() {
        return this.admissionsOverviewSection;
    }

    @Nullable
    public final p<String> getLink() {
        return this.link;
    }

    @Nullable
    public final p<String> getTitle() {
        return this.title;
    }

    public int hashCode() {
        p<AdmissionsOverviewSection> pVar = this.admissionsOverviewSection;
        int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
        p<AdmissionsOverviewMedia> pVar2 = this.admissionsOverviewMedia;
        int iHashCode2 = (iHashCode + (pVar2 == null ? 0 : pVar2.hashCode())) * 31;
        p<String> pVar3 = this.link;
        int iHashCode3 = (iHashCode2 + (pVar3 == null ? 0 : pVar3.hashCode())) * 31;
        p<String> pVar4 = this.title;
        return iHashCode3 + (pVar4 != null ? pVar4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardCallToAction(admissionsOverviewSection=" + this.admissionsOverviewSection + ", admissionsOverviewMedia=" + this.admissionsOverviewMedia + ", link=" + this.link + ", title=" + this.title + ")";
    }

    public CardCallToAction(@Nullable p<AdmissionsOverviewSection> pVar, @Nullable p<AdmissionsOverviewMedia> pVar2, @Nullable p<String> pVar3, @Nullable p<String> pVar4) {
        this.admissionsOverviewSection = pVar;
        this.admissionsOverviewMedia = pVar2;
        this.link = pVar3;
        this.title = pVar4;
    }

    public /* synthetic */ CardCallToAction(p pVar, p pVar2, p pVar3, p pVar4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar, (i & 2) != 0 ? null : pVar2, (i & 4) != 0 ? null : pVar3, (i & 8) != 0 ? null : pVar4);
    }
}
