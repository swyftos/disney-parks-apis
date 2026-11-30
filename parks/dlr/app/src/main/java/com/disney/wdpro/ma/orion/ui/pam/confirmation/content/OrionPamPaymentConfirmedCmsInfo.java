package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedCmsInfo;", "", "preArrivalDoc", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "premierDoc", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "preArrivalMediaDoc", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "premierMediaDoc", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;)V", "getPreArrivalDoc", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "getPremierDoc", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "getPreArrivalMediaDoc", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "getPremierMediaDoc", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamPaymentConfirmedCmsInfo {
    public static final int $stable = 8;

    @Nullable
    private final OrionCMSPreArrivalCommonDocument preArrivalDoc;

    @Nullable
    private final OrionCMSPreArrivalMediaDocument preArrivalMediaDoc;

    @NotNull
    private final OrionCMSPremierCommonDocument premierDoc;

    @NotNull
    private final OrionCMSPremierMediaDocument premierMediaDoc;

    public OrionPamPaymentConfirmedCmsInfo(@Nullable OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument, @NotNull OrionCMSPremierCommonDocument orionCMSPremierCommonDocument, @Nullable OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument, @NotNull OrionCMSPremierMediaDocument orionCMSPremierMediaDocument) {
        Intrinsics.checkNotNullParameter(orionCMSPremierCommonDocument, "premierDoc");
        Intrinsics.checkNotNullParameter(orionCMSPremierMediaDocument, "premierMediaDoc");
        this.preArrivalDoc = orionCMSPreArrivalCommonDocument;
        this.premierDoc = orionCMSPremierCommonDocument;
        this.preArrivalMediaDoc = orionCMSPreArrivalMediaDocument;
        this.premierMediaDoc = orionCMSPremierMediaDocument;
    }

    public static /* synthetic */ OrionPamPaymentConfirmedCmsInfo copy$default(OrionPamPaymentConfirmedCmsInfo orionPamPaymentConfirmedCmsInfo, OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument, OrionCMSPremierCommonDocument orionCMSPremierCommonDocument, OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument, OrionCMSPremierMediaDocument orionCMSPremierMediaDocument, int i, Object obj) {
        if ((i & 1) != 0) {
            orionCMSPreArrivalCommonDocument = orionPamPaymentConfirmedCmsInfo.preArrivalDoc;
        }
        if ((i & 2) != 0) {
            orionCMSPremierCommonDocument = orionPamPaymentConfirmedCmsInfo.premierDoc;
        }
        if ((i & 4) != 0) {
            orionCMSPreArrivalMediaDocument = orionPamPaymentConfirmedCmsInfo.preArrivalMediaDoc;
        }
        if ((i & 8) != 0) {
            orionCMSPremierMediaDocument = orionPamPaymentConfirmedCmsInfo.premierMediaDoc;
        }
        return orionPamPaymentConfirmedCmsInfo.copy(orionCMSPreArrivalCommonDocument, orionCMSPremierCommonDocument, orionCMSPreArrivalMediaDocument, orionCMSPremierMediaDocument);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionCMSPreArrivalCommonDocument getPreArrivalDoc() {
        return this.preArrivalDoc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionCMSPremierCommonDocument getPremierDoc() {
        return this.premierDoc;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionCMSPreArrivalMediaDocument getPreArrivalMediaDoc() {
        return this.preArrivalMediaDoc;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionCMSPremierMediaDocument getPremierMediaDoc() {
        return this.premierMediaDoc;
    }

    @NotNull
    public final OrionPamPaymentConfirmedCmsInfo copy(@Nullable OrionCMSPreArrivalCommonDocument preArrivalDoc, @NotNull OrionCMSPremierCommonDocument premierDoc, @Nullable OrionCMSPreArrivalMediaDocument preArrivalMediaDoc, @NotNull OrionCMSPremierMediaDocument premierMediaDoc) {
        Intrinsics.checkNotNullParameter(premierDoc, "premierDoc");
        Intrinsics.checkNotNullParameter(premierMediaDoc, "premierMediaDoc");
        return new OrionPamPaymentConfirmedCmsInfo(preArrivalDoc, premierDoc, preArrivalMediaDoc, premierMediaDoc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmedCmsInfo)) {
            return false;
        }
        OrionPamPaymentConfirmedCmsInfo orionPamPaymentConfirmedCmsInfo = (OrionPamPaymentConfirmedCmsInfo) other;
        return Intrinsics.areEqual(this.preArrivalDoc, orionPamPaymentConfirmedCmsInfo.preArrivalDoc) && Intrinsics.areEqual(this.premierDoc, orionPamPaymentConfirmedCmsInfo.premierDoc) && Intrinsics.areEqual(this.preArrivalMediaDoc, orionPamPaymentConfirmedCmsInfo.preArrivalMediaDoc) && Intrinsics.areEqual(this.premierMediaDoc, orionPamPaymentConfirmedCmsInfo.premierMediaDoc);
    }

    @Nullable
    public final OrionCMSPreArrivalCommonDocument getPreArrivalDoc() {
        return this.preArrivalDoc;
    }

    @Nullable
    public final OrionCMSPreArrivalMediaDocument getPreArrivalMediaDoc() {
        return this.preArrivalMediaDoc;
    }

    @NotNull
    public final OrionCMSPremierCommonDocument getPremierDoc() {
        return this.premierDoc;
    }

    @NotNull
    public final OrionCMSPremierMediaDocument getPremierMediaDoc() {
        return this.premierMediaDoc;
    }

    public int hashCode() {
        OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument = this.preArrivalDoc;
        int iHashCode = (((orionCMSPreArrivalCommonDocument == null ? 0 : orionCMSPreArrivalCommonDocument.hashCode()) * 31) + this.premierDoc.hashCode()) * 31;
        OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument = this.preArrivalMediaDoc;
        return ((iHashCode + (orionCMSPreArrivalMediaDocument != null ? orionCMSPreArrivalMediaDocument.hashCode() : 0)) * 31) + this.premierMediaDoc.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmedCmsInfo(preArrivalDoc=" + this.preArrivalDoc + ", premierDoc=" + this.premierDoc + ", preArrivalMediaDoc=" + this.preArrivalMediaDoc + ", premierMediaDoc=" + this.premierMediaDoc + ")";
    }
}
