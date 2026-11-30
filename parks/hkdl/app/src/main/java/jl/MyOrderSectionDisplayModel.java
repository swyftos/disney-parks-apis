package jl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.d, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b \u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b!\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010¨\u0006#"}, d2 = {"Ljl/d;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "myOrderSectionTitle", "itemCountText", C4Constants.LogDomain.DEFAULT, "Ljl/c;", "itemDisplayModels", "viewReceiptText", "myOrderSectionTitleContentDescriptionValue", "itemCountTextContentDescriptionValue", "viewReceiptTextContentDescriptionValue", "containerContentDescriptionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "g", "f", "h", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyOrderSectionDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String myOrderSectionTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String itemCountText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final List<MyOrderItemModel> itemDisplayModels;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String viewReceiptText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String myOrderSectionTitleContentDescriptionValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String itemCountTextContentDescriptionValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String viewReceiptTextContentDescriptionValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String containerContentDescriptionValue;

    public MyOrderSectionDisplayModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getItemCountText() {
        return this.itemCountText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getItemCountTextContentDescriptionValue() {
        return this.itemCountTextContentDescriptionValue;
    }

    public final List<MyOrderItemModel> d() {
        return this.itemDisplayModels;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMyOrderSectionTitle() {
        return this.myOrderSectionTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyOrderSectionDisplayModel)) {
            return false;
        }
        MyOrderSectionDisplayModel myOrderSectionDisplayModel = (MyOrderSectionDisplayModel) other;
        return Intrinsics.areEqual(this.myOrderSectionTitle, myOrderSectionDisplayModel.myOrderSectionTitle) && Intrinsics.areEqual(this.itemCountText, myOrderSectionDisplayModel.itemCountText) && Intrinsics.areEqual(this.itemDisplayModels, myOrderSectionDisplayModel.itemDisplayModels) && Intrinsics.areEqual(this.viewReceiptText, myOrderSectionDisplayModel.viewReceiptText) && Intrinsics.areEqual(this.myOrderSectionTitleContentDescriptionValue, myOrderSectionDisplayModel.myOrderSectionTitleContentDescriptionValue) && Intrinsics.areEqual(this.itemCountTextContentDescriptionValue, myOrderSectionDisplayModel.itemCountTextContentDescriptionValue) && Intrinsics.areEqual(this.viewReceiptTextContentDescriptionValue, myOrderSectionDisplayModel.viewReceiptTextContentDescriptionValue) && Intrinsics.areEqual(this.containerContentDescriptionValue, myOrderSectionDisplayModel.containerContentDescriptionValue);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMyOrderSectionTitleContentDescriptionValue() {
        return this.myOrderSectionTitleContentDescriptionValue;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getViewReceiptText() {
        return this.viewReceiptText;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getViewReceiptTextContentDescriptionValue() {
        return this.viewReceiptTextContentDescriptionValue;
    }

    public int hashCode() {
        String str = this.myOrderSectionTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemCountText;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.itemDisplayModels.hashCode()) * 31;
        String str3 = this.viewReceiptText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.myOrderSectionTitleContentDescriptionValue;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemCountTextContentDescriptionValue;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.viewReceiptTextContentDescriptionValue;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.containerContentDescriptionValue;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "MyOrderSectionDisplayModel(myOrderSectionTitle=" + this.myOrderSectionTitle + ", itemCountText=" + this.itemCountText + ", itemDisplayModels=" + this.itemDisplayModels + ", viewReceiptText=" + this.viewReceiptText + ", myOrderSectionTitleContentDescriptionValue=" + this.myOrderSectionTitleContentDescriptionValue + ", itemCountTextContentDescriptionValue=" + this.itemCountTextContentDescriptionValue + ", viewReceiptTextContentDescriptionValue=" + this.viewReceiptTextContentDescriptionValue + ", containerContentDescriptionValue=" + this.containerContentDescriptionValue + ")";
    }

    public MyOrderSectionDisplayModel(String str, String str2, List<MyOrderItemModel> list, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(list, "itemDisplayModels");
        this.myOrderSectionTitle = str;
        this.itemCountText = str2;
        this.itemDisplayModels = list;
        this.viewReceiptText = str3;
        this.myOrderSectionTitleContentDescriptionValue = str4;
        this.itemCountTextContentDescriptionValue = str5;
        this.viewReceiptTextContentDescriptionValue = str6;
        this.containerContentDescriptionValue = str7;
    }

    public /* synthetic */ MyOrderSectionDisplayModel(String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }
}
