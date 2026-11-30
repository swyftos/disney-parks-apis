package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItemOption;", C4Constants.LogDomain.DEFAULT, "myExpOrderItemListItemOptionName", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "myExpOrderItemListItemOptionGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItemOptionGroup;", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getMyExpOrderItemListItemOptionName", "()Ljava/util/Map;", "getMyExpOrderItemListItemOptionGroupList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExpOrderItemListItemOption {
    public static final int $stable = 8;
    private final List<MyExpOrderItemListItemOptionGroup> myExpOrderItemListItemOptionGroupList;
    private final Map<String, String> myExpOrderItemListItemOptionName;

    public MyExpOrderItemListItemOption(@d(name = "itemOptionName") Map<String, String> map, @d(name = "itemOptionGroupList") List<MyExpOrderItemListItemOptionGroup> list) {
        Intrinsics.checkNotNullParameter(map, "myExpOrderItemListItemOptionName");
        this.myExpOrderItemListItemOptionName = map;
        this.myExpOrderItemListItemOptionGroupList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExpOrderItemListItemOption copy$default(MyExpOrderItemListItemOption myExpOrderItemListItemOption, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            map = myExpOrderItemListItemOption.myExpOrderItemListItemOptionName;
        }
        if ((i & 2) != 0) {
            list = myExpOrderItemListItemOption.myExpOrderItemListItemOptionGroupList;
        }
        return myExpOrderItemListItemOption.copy(map, list);
    }

    public final Map<String, String> component1() {
        return this.myExpOrderItemListItemOptionName;
    }

    public final List<MyExpOrderItemListItemOptionGroup> component2() {
        return this.myExpOrderItemListItemOptionGroupList;
    }

    public final MyExpOrderItemListItemOption copy(@d(name = "itemOptionName") Map<String, String> myExpOrderItemListItemOptionName, @d(name = "itemOptionGroupList") List<MyExpOrderItemListItemOptionGroup> myExpOrderItemListItemOptionGroupList) {
        Intrinsics.checkNotNullParameter(myExpOrderItemListItemOptionName, "myExpOrderItemListItemOptionName");
        return new MyExpOrderItemListItemOption(myExpOrderItemListItemOptionName, myExpOrderItemListItemOptionGroupList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyExpOrderItemListItemOption)) {
            return false;
        }
        MyExpOrderItemListItemOption myExpOrderItemListItemOption = (MyExpOrderItemListItemOption) other;
        return Intrinsics.areEqual(this.myExpOrderItemListItemOptionName, myExpOrderItemListItemOption.myExpOrderItemListItemOptionName) && Intrinsics.areEqual(this.myExpOrderItemListItemOptionGroupList, myExpOrderItemListItemOption.myExpOrderItemListItemOptionGroupList);
    }

    public final List<MyExpOrderItemListItemOptionGroup> getMyExpOrderItemListItemOptionGroupList() {
        return this.myExpOrderItemListItemOptionGroupList;
    }

    public final Map<String, String> getMyExpOrderItemListItemOptionName() {
        return this.myExpOrderItemListItemOptionName;
    }

    public int hashCode() {
        int iHashCode = this.myExpOrderItemListItemOptionName.hashCode() * 31;
        List<MyExpOrderItemListItemOptionGroup> list = this.myExpOrderItemListItemOptionGroupList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "MyExpOrderItemListItemOption(myExpOrderItemListItemOptionName=" + this.myExpOrderItemListItemOptionName + ", myExpOrderItemListItemOptionGroupList=" + this.myExpOrderItemListItemOptionGroupList + ")";
    }

    public /* synthetic */ MyExpOrderItemListItemOption(Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? null : list);
    }
}
