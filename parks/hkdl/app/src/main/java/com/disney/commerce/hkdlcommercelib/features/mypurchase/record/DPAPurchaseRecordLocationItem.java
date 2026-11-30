package com.disney.commerce.hkdlcommercelib.features.mypurchase.record;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductPOI;
import com.disney.hkdlcore.views.bases.MultiItemEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "Lcom/disney/hkdlcore/views/bases/MultiItemEntity;", "itemType", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "getItemType", "()I", "Title", "Item", "Remains", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Item;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Remains;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Title;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class DPAPurchaseRecordLocationItem implements MultiItemEntity {
    public static final int $stable = 0;
    private final int itemType;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Remains;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "remains", C4Constants.LogDomain.DEFAULT, "total", "isPackage", C4Constants.LogDomain.DEFAULT, "<init>", "(IIZ)V", "getRemains", "()I", "getTotal", "()Z", "component1", "component2", "component3", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Remains extends DPAPurchaseRecordLocationItem {
        public static final int $stable = 0;
        private final boolean isPackage;
        private final int remains;
        private final int total;

        public Remains(int i, int i2, boolean z) {
            super(2, null);
            this.remains = i;
            this.total = i2;
            this.isPackage = z;
        }

        public static /* synthetic */ Remains copy$default(Remains remains, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = remains.remains;
            }
            if ((i3 & 2) != 0) {
                i2 = remains.total;
            }
            if ((i3 & 4) != 0) {
                z = remains.isPackage;
            }
            return remains.copy(i, i2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRemains() {
            return this.remains;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsPackage() {
            return this.isPackage;
        }

        public final Remains copy(int remains, int total, boolean isPackage) {
            return new Remains(remains, total, isPackage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Remains)) {
                return false;
            }
            Remains remains = (Remains) other;
            return this.remains == remains.remains && this.total == remains.total && this.isPackage == remains.isPackage;
        }

        public final int getRemains() {
            return this.remains;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.remains) * 31) + Integer.hashCode(this.total)) * 31) + Boolean.hashCode(this.isPackage);
        }

        public final boolean isPackage() {
            return this.isPackage;
        }

        public String toString() {
            return "Remains(remains=" + this.remains + ", total=" + this.total + ", isPackage=" + this.isPackage + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Title;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "title", C4Constants.LogDomain.DEFAULT, "showTopSeparator", C4Constants.LogDomain.DEFAULT, "total", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ZI)V", "getTitle", "()Ljava/lang/String;", "getShowTopSeparator", "()Z", "getTotal", "()I", "component1", "component2", "component3", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Title extends DPAPurchaseRecordLocationItem {
        public static final int $stable = 0;
        private final boolean showTopSeparator;
        private final String title;
        private final int total;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Title(String str, boolean z, int i) {
            super(0, null);
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
            this.showTopSeparator = z;
            this.total = i;
        }

        public static /* synthetic */ Title copy$default(Title title, String str, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = title.title;
            }
            if ((i2 & 2) != 0) {
                z = title.showTopSeparator;
            }
            if ((i2 & 4) != 0) {
                i = title.total;
            }
            return title.copy(str, z, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowTopSeparator() {
            return this.showTopSeparator;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final Title copy(String title, boolean showTopSeparator, int total) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new Title(title, showTopSeparator, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.areEqual(this.title, title.title) && this.showTopSeparator == title.showTopSeparator && this.total == title.total;
        }

        public final boolean getShowTopSeparator() {
            return this.showTopSeparator;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + Boolean.hashCode(this.showTopSeparator)) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "Title(title=" + this.title + ", showTopSeparator=" + this.showTopSeparator + ", total=" + this.total + ")";
        }

        public /* synthetic */ Title(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z, i);
        }
    }

    public /* synthetic */ DPAPurchaseRecordLocationItem(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    @Override // com.disney.hkdlcore.views.bases.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    private DPAPurchaseRecordLocationItem(int i) {
        this.itemType = i;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem$Item;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/record/DPAPurchaseRecordLocationItem;", "item", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;", "index", C4Constants.LogDomain.DEFAULT, "isAvailable", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;IZ)V", "getItem", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;", "getIndex", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Item extends DPAPurchaseRecordLocationItem {
        public static final int $stable = 8;
        private final int index;
        private final boolean isAvailable;
        private final MyPurchaseProductPOI item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Item(MyPurchaseProductPOI myPurchaseProductPOI, int i, boolean z) {
            super(1, null);
            Intrinsics.checkNotNullParameter(myPurchaseProductPOI, "item");
            this.item = myPurchaseProductPOI;
            this.index = i;
            this.isAvailable = z;
        }

        public static /* synthetic */ Item copy$default(Item item, MyPurchaseProductPOI myPurchaseProductPOI, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                myPurchaseProductPOI = item.item;
            }
            if ((i2 & 2) != 0) {
                i = item.index;
            }
            if ((i2 & 4) != 0) {
                z = item.isAvailable;
            }
            return item.copy(myPurchaseProductPOI, i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MyPurchaseProductPOI getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }

        public final Item copy(MyPurchaseProductPOI item, int index, boolean isAvailable) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new Item(item, index, isAvailable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.item, item.item) && this.index == item.index && this.isAvailable == item.isAvailable;
        }

        public final int getIndex() {
            return this.index;
        }

        public final MyPurchaseProductPOI getItem() {
            return this.item;
        }

        public int hashCode() {
            return (((this.item.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + Boolean.hashCode(this.isAvailable);
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

        public String toString() {
            return "Item(item=" + this.item + ", index=" + this.index + ", isAvailable=" + this.isAvailable + ")";
        }

        public /* synthetic */ Item(MyPurchaseProductPOI myPurchaseProductPOI, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(myPurchaseProductPOI, i, (i2 & 4) != 0 ? true : z);
        }
    }
}
