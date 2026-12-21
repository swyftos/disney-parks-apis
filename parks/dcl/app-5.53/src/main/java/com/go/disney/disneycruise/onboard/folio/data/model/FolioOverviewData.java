package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioOverviewData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "folioContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "personalDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "paymentList", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioPayment;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Folio;Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;Ljava/util/List;Ljava/util/List;)V", "getFolio", "()Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "setFolio", "(Lcom/go/disney/disneycruise/onboard/model/folio/Folio;)V", "getFolioContent", "()Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "setFolioContent", "(Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;)V", "getPersonalDetails", "()Ljava/util/List;", "setPersonalDetails", "(Ljava/util/List;)V", "getPaymentList", "setPaymentList", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioOverviewData {
    private Folio folio;
    private FolioContent folioContent;
    private List<FolioPayment> paymentList;
    private List<PersonDetail> personalDetails;

    public FolioOverviewData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolioOverviewData copy$default(FolioOverviewData folioOverviewData, Folio folio, FolioContent folioContent, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            folio = folioOverviewData.folio;
        }
        if ((i & 2) != 0) {
            folioContent = folioOverviewData.folioContent;
        }
        if ((i & 4) != 0) {
            list = folioOverviewData.personalDetails;
        }
        if ((i & 8) != 0) {
            list2 = folioOverviewData.paymentList;
        }
        return folioOverviewData.copy(folio, folioContent, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Folio getFolio() {
        return this.folio;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FolioContent getFolioContent() {
        return this.folioContent;
    }

    public final List<PersonDetail> component3() {
        return this.personalDetails;
    }

    public final List<FolioPayment> component4() {
        return this.paymentList;
    }

    public final FolioOverviewData copy(Folio folio, FolioContent folioContent, List<PersonDetail> personalDetails, List<FolioPayment> paymentList) {
        return new FolioOverviewData(folio, folioContent, personalDetails, paymentList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioOverviewData)) {
            return false;
        }
        FolioOverviewData folioOverviewData = (FolioOverviewData) other;
        return Intrinsics.areEqual(this.folio, folioOverviewData.folio) && Intrinsics.areEqual(this.folioContent, folioOverviewData.folioContent) && Intrinsics.areEqual(this.personalDetails, folioOverviewData.personalDetails) && Intrinsics.areEqual(this.paymentList, folioOverviewData.paymentList);
    }

    public int hashCode() {
        Folio folio = this.folio;
        int iHashCode = (folio == null ? 0 : folio.hashCode()) * 31;
        FolioContent folioContent = this.folioContent;
        int iHashCode2 = (iHashCode + (folioContent == null ? 0 : folioContent.hashCode())) * 31;
        List<PersonDetail> list = this.personalDetails;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<FolioPayment> list2 = this.paymentList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "FolioOverviewData(folio=" + this.folio + ", folioContent=" + this.folioContent + ", personalDetails=" + this.personalDetails + ", paymentList=" + this.paymentList + ")";
    }

    public FolioOverviewData(Folio folio, FolioContent folioContent, List<PersonDetail> list, List<FolioPayment> list2) {
        this.folio = folio;
        this.folioContent = folioContent;
        this.personalDetails = list;
        this.paymentList = list2;
    }

    public /* synthetic */ FolioOverviewData(Folio folio, FolioContent folioContent, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : folio, (i & 2) != 0 ? null : folioContent, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2);
    }

    public final Folio getFolio() {
        return this.folio;
    }

    public final void setFolio(Folio folio) {
        this.folio = folio;
    }

    public final FolioContent getFolioContent() {
        return this.folioContent;
    }

    public final void setFolioContent(FolioContent folioContent) {
        this.folioContent = folioContent;
    }

    public final List<PersonDetail> getPersonalDetails() {
        return this.personalDetails;
    }

    public final void setPersonalDetails(List<PersonDetail> list) {
        this.personalDetails = list;
    }

    public final List<FolioPayment> getPaymentList() {
        return this.paymentList;
    }

    public final void setPaymentList(List<FolioPayment> list) {
        this.paymentList = list;
    }
}
