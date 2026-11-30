package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/AnnualPassBackGroundData;", "", "media", "Lcom/disney/wdpro/facialpass/service/models/AnnualPassBackGroundMedia;", "descriptions", "Lcom/disney/wdpro/facialpass/service/models/DescriptionsData;", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/AnnualPassBackGroundMedia;Lcom/disney/wdpro/facialpass/service/models/DescriptionsData;)V", "getMedia", "()Lcom/disney/wdpro/facialpass/service/models/AnnualPassBackGroundMedia;", "getDescriptions", "()Lcom/disney/wdpro/facialpass/service/models/DescriptionsData;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnnualPassBackGroundData {
    private final DescriptionsData descriptions;
    private final AnnualPassBackGroundMedia media;

    public AnnualPassBackGroundData(AnnualPassBackGroundMedia annualPassBackGroundMedia, DescriptionsData descriptionsData) {
        this.media = annualPassBackGroundMedia;
        this.descriptions = descriptionsData;
    }

    public static /* synthetic */ AnnualPassBackGroundData copy$default(AnnualPassBackGroundData annualPassBackGroundData, AnnualPassBackGroundMedia annualPassBackGroundMedia, DescriptionsData descriptionsData, int i, Object obj) {
        if ((i & 1) != 0) {
            annualPassBackGroundMedia = annualPassBackGroundData.media;
        }
        if ((i & 2) != 0) {
            descriptionsData = annualPassBackGroundData.descriptions;
        }
        return annualPassBackGroundData.copy(annualPassBackGroundMedia, descriptionsData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AnnualPassBackGroundMedia getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DescriptionsData getDescriptions() {
        return this.descriptions;
    }

    public final AnnualPassBackGroundData copy(AnnualPassBackGroundMedia media, DescriptionsData descriptions) {
        return new AnnualPassBackGroundData(media, descriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPassBackGroundData)) {
            return false;
        }
        AnnualPassBackGroundData annualPassBackGroundData = (AnnualPassBackGroundData) other;
        return Intrinsics.areEqual(this.media, annualPassBackGroundData.media) && Intrinsics.areEqual(this.descriptions, annualPassBackGroundData.descriptions);
    }

    public final DescriptionsData getDescriptions() {
        return this.descriptions;
    }

    public final AnnualPassBackGroundMedia getMedia() {
        return this.media;
    }

    public int hashCode() {
        AnnualPassBackGroundMedia annualPassBackGroundMedia = this.media;
        int iHashCode = (annualPassBackGroundMedia == null ? 0 : annualPassBackGroundMedia.hashCode()) * 31;
        DescriptionsData descriptionsData = this.descriptions;
        return iHashCode + (descriptionsData != null ? descriptionsData.hashCode() : 0);
    }

    public String toString() {
        return "AnnualPassBackGroundData(media=" + this.media + ", descriptions=" + this.descriptions + ")";
    }
}
