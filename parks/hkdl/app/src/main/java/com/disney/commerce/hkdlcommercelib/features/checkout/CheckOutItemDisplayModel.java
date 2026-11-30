package com.disney.commerce.hkdlcommercelib.features.checkout;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityDisplayModel;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÓ\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010D\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0011HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001d¨\u0006H"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", C4Constants.LogDomain.DEFAULT, "thumbnailUrl", C4Constants.LogDomain.DEFAULT, "name", C4Constants.LogDomain.DEFAULT, "optionItems", "updateItemLabel", "selectQuantityDisplayModel", "Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;", "price", "isShowRubbishBin", C4Constants.LogDomain.DEFAULT, "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "basketIds", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "diffUtilId", "containerContentDescription", "imgContentDescription", "nameContentDescription", "optionItemsContentDescription", "updateItemContentDescription", "rubbishBinContentDescription", "priceContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;Ljava/lang/CharSequence;ZLcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getThumbnailUrl", "()Ljava/lang/String;", "getName", "()Ljava/lang/CharSequence;", "getOptionItems", "getUpdateItemLabel", "getSelectQuantityDisplayModel", "()Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;", "getPrice", "()Z", "getProduct", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getBasketIds", "()Ljava/util/List;", "getDiffUtilId", "getContainerContentDescription", "getImgContentDescription", "getNameContentDescription", "getOptionItemsContentDescription", "getUpdateItemContentDescription", "getRubbishBinContentDescription", "getPriceContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CheckOutItemDisplayModel {
    public static final int $stable = 8;
    private final List<Integer> basketIds;
    private final String containerContentDescription;
    private final String diffUtilId;
    private final String imgContentDescription;
    private final boolean isShowRubbishBin;
    private final CharSequence name;
    private final String nameContentDescription;
    private final CharSequence optionItems;
    private final String optionItemsContentDescription;
    private final CharSequence price;
    private final String priceContentDescription;
    private final HKDLProductCatalog product;
    private final String rubbishBinContentDescription;
    private final SelectQuantityDisplayModel selectQuantityDisplayModel;
    private final String thumbnailUrl;
    private final String updateItemContentDescription;
    private final CharSequence updateItemLabel;

    public CheckOutItemDisplayModel(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SelectQuantityDisplayModel selectQuantityDisplayModel, CharSequence charSequence4, boolean z, HKDLProductCatalog hKDLProductCatalog, List<Integer> list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(charSequence, "name");
        Intrinsics.checkNotNullParameter(list, "basketIds");
        Intrinsics.checkNotNullParameter(str2, "diffUtilId");
        this.thumbnailUrl = str;
        this.name = charSequence;
        this.optionItems = charSequence2;
        this.updateItemLabel = charSequence3;
        this.selectQuantityDisplayModel = selectQuantityDisplayModel;
        this.price = charSequence4;
        this.isShowRubbishBin = z;
        this.product = hKDLProductCatalog;
        this.basketIds = list;
        this.diffUtilId = str2;
        this.containerContentDescription = str3;
        this.imgContentDescription = str4;
        this.nameContentDescription = str5;
        this.optionItemsContentDescription = str6;
        this.updateItemContentDescription = str7;
        this.rubbishBinContentDescription = str8;
        this.priceContentDescription = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckOutItemDisplayModel copy$default(CheckOutItemDisplayModel checkOutItemDisplayModel, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SelectQuantityDisplayModel selectQuantityDisplayModel, CharSequence charSequence4, boolean z, HKDLProductCatalog hKDLProductCatalog, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        String str10;
        String str11;
        String str12 = (i & 1) != 0 ? checkOutItemDisplayModel.thumbnailUrl : str;
        CharSequence charSequence5 = (i & 2) != 0 ? checkOutItemDisplayModel.name : charSequence;
        CharSequence charSequence6 = (i & 4) != 0 ? checkOutItemDisplayModel.optionItems : charSequence2;
        CharSequence charSequence7 = (i & 8) != 0 ? checkOutItemDisplayModel.updateItemLabel : charSequence3;
        SelectQuantityDisplayModel selectQuantityDisplayModel2 = (i & 16) != 0 ? checkOutItemDisplayModel.selectQuantityDisplayModel : selectQuantityDisplayModel;
        CharSequence charSequence8 = (i & 32) != 0 ? checkOutItemDisplayModel.price : charSequence4;
        boolean z2 = (i & 64) != 0 ? checkOutItemDisplayModel.isShowRubbishBin : z;
        HKDLProductCatalog hKDLProductCatalog2 = (i & 128) != 0 ? checkOutItemDisplayModel.product : hKDLProductCatalog;
        List list2 = (i & 256) != 0 ? checkOutItemDisplayModel.basketIds : list;
        String str13 = (i & 512) != 0 ? checkOutItemDisplayModel.diffUtilId : str2;
        String str14 = (i & 1024) != 0 ? checkOutItemDisplayModel.containerContentDescription : str3;
        String str15 = (i & 2048) != 0 ? checkOutItemDisplayModel.imgContentDescription : str4;
        String str16 = (i & C4Constants.DocumentFlags.EXISTS) != 0 ? checkOutItemDisplayModel.nameContentDescription : str5;
        String str17 = (i & 8192) != 0 ? checkOutItemDisplayModel.optionItemsContentDescription : str6;
        String str18 = str12;
        String str19 = (i & 16384) != 0 ? checkOutItemDisplayModel.updateItemContentDescription : str7;
        String str20 = (i & 32768) != 0 ? checkOutItemDisplayModel.rubbishBinContentDescription : str8;
        if ((i & 65536) != 0) {
            str11 = str20;
            str10 = checkOutItemDisplayModel.priceContentDescription;
        } else {
            str10 = str9;
            str11 = str20;
        }
        return checkOutItemDisplayModel.copy(str18, charSequence5, charSequence6, charSequence7, selectQuantityDisplayModel2, charSequence8, z2, hKDLProductCatalog2, list2, str13, str14, str15, str16, str17, str19, str11, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDiffUtilId() {
        return this.diffUtilId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getImgContentDescription() {
        return this.imgContentDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNameContentDescription() {
        return this.nameContentDescription;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOptionItemsContentDescription() {
        return this.optionItemsContentDescription;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUpdateItemContentDescription() {
        return this.updateItemContentDescription;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRubbishBinContentDescription() {
        return this.rubbishBinContentDescription;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getOptionItems() {
        return this.optionItems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getUpdateItemLabel() {
        return this.updateItemLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SelectQuantityDisplayModel getSelectQuantityDisplayModel() {
        return this.selectQuantityDisplayModel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CharSequence getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsShowRubbishBin() {
        return this.isShowRubbishBin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    public final List<Integer> component9() {
        return this.basketIds;
    }

    public final CheckOutItemDisplayModel copy(String thumbnailUrl, CharSequence name, CharSequence optionItems, CharSequence updateItemLabel, SelectQuantityDisplayModel selectQuantityDisplayModel, CharSequence price, boolean isShowRubbishBin, HKDLProductCatalog product, List<Integer> basketIds, String diffUtilId, String containerContentDescription, String imgContentDescription, String nameContentDescription, String optionItemsContentDescription, String updateItemContentDescription, String rubbishBinContentDescription, String priceContentDescription) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(basketIds, "basketIds");
        Intrinsics.checkNotNullParameter(diffUtilId, "diffUtilId");
        return new CheckOutItemDisplayModel(thumbnailUrl, name, optionItems, updateItemLabel, selectQuantityDisplayModel, price, isShowRubbishBin, product, basketIds, diffUtilId, containerContentDescription, imgContentDescription, nameContentDescription, optionItemsContentDescription, updateItemContentDescription, rubbishBinContentDescription, priceContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckOutItemDisplayModel)) {
            return false;
        }
        CheckOutItemDisplayModel checkOutItemDisplayModel = (CheckOutItemDisplayModel) other;
        return Intrinsics.areEqual(this.thumbnailUrl, checkOutItemDisplayModel.thumbnailUrl) && Intrinsics.areEqual(this.name, checkOutItemDisplayModel.name) && Intrinsics.areEqual(this.optionItems, checkOutItemDisplayModel.optionItems) && Intrinsics.areEqual(this.updateItemLabel, checkOutItemDisplayModel.updateItemLabel) && Intrinsics.areEqual(this.selectQuantityDisplayModel, checkOutItemDisplayModel.selectQuantityDisplayModel) && Intrinsics.areEqual(this.price, checkOutItemDisplayModel.price) && this.isShowRubbishBin == checkOutItemDisplayModel.isShowRubbishBin && Intrinsics.areEqual(this.product, checkOutItemDisplayModel.product) && Intrinsics.areEqual(this.basketIds, checkOutItemDisplayModel.basketIds) && Intrinsics.areEqual(this.diffUtilId, checkOutItemDisplayModel.diffUtilId) && Intrinsics.areEqual(this.containerContentDescription, checkOutItemDisplayModel.containerContentDescription) && Intrinsics.areEqual(this.imgContentDescription, checkOutItemDisplayModel.imgContentDescription) && Intrinsics.areEqual(this.nameContentDescription, checkOutItemDisplayModel.nameContentDescription) && Intrinsics.areEqual(this.optionItemsContentDescription, checkOutItemDisplayModel.optionItemsContentDescription) && Intrinsics.areEqual(this.updateItemContentDescription, checkOutItemDisplayModel.updateItemContentDescription) && Intrinsics.areEqual(this.rubbishBinContentDescription, checkOutItemDisplayModel.rubbishBinContentDescription) && Intrinsics.areEqual(this.priceContentDescription, checkOutItemDisplayModel.priceContentDescription);
    }

    public final List<Integer> getBasketIds() {
        return this.basketIds;
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getDiffUtilId() {
        return this.diffUtilId;
    }

    public final String getImgContentDescription() {
        return this.imgContentDescription;
    }

    public final CharSequence getName() {
        return this.name;
    }

    public final String getNameContentDescription() {
        return this.nameContentDescription;
    }

    public final CharSequence getOptionItems() {
        return this.optionItems;
    }

    public final String getOptionItemsContentDescription() {
        return this.optionItemsContentDescription;
    }

    public final CharSequence getPrice() {
        return this.price;
    }

    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    public final String getRubbishBinContentDescription() {
        return this.rubbishBinContentDescription;
    }

    public final SelectQuantityDisplayModel getSelectQuantityDisplayModel() {
        return this.selectQuantityDisplayModel;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUpdateItemContentDescription() {
        return this.updateItemContentDescription;
    }

    public final CharSequence getUpdateItemLabel() {
        return this.updateItemLabel;
    }

    public int hashCode() {
        String str = this.thumbnailUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31;
        CharSequence charSequence = this.optionItems;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.updateItemLabel;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        SelectQuantityDisplayModel selectQuantityDisplayModel = this.selectQuantityDisplayModel;
        int iHashCode4 = (iHashCode3 + (selectQuantityDisplayModel == null ? 0 : selectQuantityDisplayModel.hashCode())) * 31;
        CharSequence charSequence3 = this.price;
        int iHashCode5 = (((iHashCode4 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31) + Boolean.hashCode(this.isShowRubbishBin)) * 31;
        HKDLProductCatalog hKDLProductCatalog = this.product;
        int iHashCode6 = (((((iHashCode5 + (hKDLProductCatalog == null ? 0 : hKDLProductCatalog.hashCode())) * 31) + this.basketIds.hashCode()) * 31) + this.diffUtilId.hashCode()) * 31;
        String str2 = this.containerContentDescription;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imgContentDescription;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameContentDescription;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.optionItemsContentDescription;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.updateItemContentDescription;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.rubbishBinContentDescription;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.priceContentDescription;
        return iHashCode12 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isShowRubbishBin() {
        return this.isShowRubbishBin;
    }

    public String toString() {
        String str = this.thumbnailUrl;
        CharSequence charSequence = this.name;
        CharSequence charSequence2 = this.optionItems;
        CharSequence charSequence3 = this.updateItemLabel;
        SelectQuantityDisplayModel selectQuantityDisplayModel = this.selectQuantityDisplayModel;
        CharSequence charSequence4 = this.price;
        return "CheckOutItemDisplayModel(thumbnailUrl=" + str + ", name=" + ((Object) charSequence) + ", optionItems=" + ((Object) charSequence2) + ", updateItemLabel=" + ((Object) charSequence3) + ", selectQuantityDisplayModel=" + selectQuantityDisplayModel + ", price=" + ((Object) charSequence4) + ", isShowRubbishBin=" + this.isShowRubbishBin + ", product=" + this.product + ", basketIds=" + this.basketIds + ", diffUtilId=" + this.diffUtilId + ", containerContentDescription=" + this.containerContentDescription + ", imgContentDescription=" + this.imgContentDescription + ", nameContentDescription=" + this.nameContentDescription + ", optionItemsContentDescription=" + this.optionItemsContentDescription + ", updateItemContentDescription=" + this.updateItemContentDescription + ", rubbishBinContentDescription=" + this.rubbishBinContentDescription + ", priceContentDescription=" + this.priceContentDescription + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckOutItemDisplayModel(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SelectQuantityDisplayModel selectQuantityDisplayModel, CharSequence charSequence4, boolean z, HKDLProductCatalog hKDLProductCatalog, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        String str11 = (i & 1) != 0 ? null : str;
        CharSequence charSequence5 = (i & 4) != 0 ? null : charSequence2;
        CharSequence charSequence6 = (i & 8) != 0 ? null : charSequence3;
        CharSequence charSequence7 = (i & 32) != 0 ? null : charSequence4;
        HKDLProductCatalog hKDLProductCatalog2 = (i & 128) != 0 ? null : hKDLProductCatalog;
        List listEmptyList = (i & 256) != 0 ? CollectionsKt.emptyList() : list;
        if ((i & 512) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str10 = string;
        } else {
            str10 = str2;
        }
        this(str11, charSequence, charSequence5, charSequence6, selectQuantityDisplayModel, charSequence7, z, hKDLProductCatalog2, listEmptyList, str10, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? null : str5, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : str7, (32768 & i) != 0 ? null : str8, (i & 65536) != 0 ? null : str9);
    }
}
