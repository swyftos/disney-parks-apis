package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.DpepDatabasePlugin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationContainerDisplayModel;", C4Constants.LogDomain.DEFAULT, DpepDatabasePlugin.HEADER_PROPERTY, C4Constants.LogDomain.DEFAULT, "poiInformationDisplayModelList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationDisplayModel;", "headerContentDescription", C4Constants.LogDomain.DEFAULT, "sliderContentDescription", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/CharSequence;", "getPoiInformationDisplayModelList", "()Ljava/util/List;", "getHeaderContentDescription", "()Ljava/lang/String;", "getSliderContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PoiInformationContainerDisplayModel {
    public static final int $stable = 8;
    private final CharSequence header;
    private final String headerContentDescription;
    private final List<PoiInformationDisplayModel> poiInformationDisplayModelList;
    private final String sliderContentDescription;

    public PoiInformationContainerDisplayModel(CharSequence charSequence, List<PoiInformationDisplayModel> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "headerContentDescription");
        Intrinsics.checkNotNullParameter(str2, "sliderContentDescription");
        this.header = charSequence;
        this.poiInformationDisplayModelList = list;
        this.headerContentDescription = str;
        this.sliderContentDescription = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PoiInformationContainerDisplayModel copy$default(PoiInformationContainerDisplayModel poiInformationContainerDisplayModel, CharSequence charSequence, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = poiInformationContainerDisplayModel.header;
        }
        if ((i & 2) != 0) {
            list = poiInformationContainerDisplayModel.poiInformationDisplayModelList;
        }
        if ((i & 4) != 0) {
            str = poiInformationContainerDisplayModel.headerContentDescription;
        }
        if ((i & 8) != 0) {
            str2 = poiInformationContainerDisplayModel.sliderContentDescription;
        }
        return poiInformationContainerDisplayModel.copy(charSequence, list, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CharSequence getHeader() {
        return this.header;
    }

    public final List<PoiInformationDisplayModel> component2() {
        return this.poiInformationDisplayModelList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeaderContentDescription() {
        return this.headerContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSliderContentDescription() {
        return this.sliderContentDescription;
    }

    public final PoiInformationContainerDisplayModel copy(CharSequence header, List<PoiInformationDisplayModel> poiInformationDisplayModelList, String headerContentDescription, String sliderContentDescription) {
        Intrinsics.checkNotNullParameter(headerContentDescription, "headerContentDescription");
        Intrinsics.checkNotNullParameter(sliderContentDescription, "sliderContentDescription");
        return new PoiInformationContainerDisplayModel(header, poiInformationDisplayModelList, headerContentDescription, sliderContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiInformationContainerDisplayModel)) {
            return false;
        }
        PoiInformationContainerDisplayModel poiInformationContainerDisplayModel = (PoiInformationContainerDisplayModel) other;
        return Intrinsics.areEqual(this.header, poiInformationContainerDisplayModel.header) && Intrinsics.areEqual(this.poiInformationDisplayModelList, poiInformationContainerDisplayModel.poiInformationDisplayModelList) && Intrinsics.areEqual(this.headerContentDescription, poiInformationContainerDisplayModel.headerContentDescription) && Intrinsics.areEqual(this.sliderContentDescription, poiInformationContainerDisplayModel.sliderContentDescription);
    }

    public final CharSequence getHeader() {
        return this.header;
    }

    public final String getHeaderContentDescription() {
        return this.headerContentDescription;
    }

    public final List<PoiInformationDisplayModel> getPoiInformationDisplayModelList() {
        return this.poiInformationDisplayModelList;
    }

    public final String getSliderContentDescription() {
        return this.sliderContentDescription;
    }

    public int hashCode() {
        CharSequence charSequence = this.header;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        List<PoiInformationDisplayModel> list = this.poiInformationDisplayModelList;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.headerContentDescription.hashCode()) * 31) + this.sliderContentDescription.hashCode();
    }

    public String toString() {
        CharSequence charSequence = this.header;
        return "PoiInformationContainerDisplayModel(header=" + ((Object) charSequence) + ", poiInformationDisplayModelList=" + this.poiInformationDisplayModelList + ", headerContentDescription=" + this.headerContentDescription + ", sliderContentDescription=" + this.sliderContentDescription + ")";
    }
}
