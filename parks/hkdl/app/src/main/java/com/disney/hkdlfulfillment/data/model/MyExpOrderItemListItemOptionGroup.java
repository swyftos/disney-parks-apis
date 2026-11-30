package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItemOptionGroup;", C4Constants.LogDomain.DEFAULT, "myExpOrderItemListItemOptionGroupName", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "myExpOrderItemListItemOptionList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItemOption;", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getMyExpOrderItemListItemOptionGroupName", "()Ljava/util/Map;", "getMyExpOrderItemListItemOptionList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExpOrderItemListItemOptionGroup {
    public static final int $stable = 8;
    private final Map<String, String> myExpOrderItemListItemOptionGroupName;
    private final List<MyExpOrderItemListItemOption> myExpOrderItemListItemOptionList;

    public MyExpOrderItemListItemOptionGroup(@d(name = "itemOptionGroupName") Map<String, String> map, @d(name = "itemOptionList") List<MyExpOrderItemListItemOption> list) {
        Intrinsics.checkNotNullParameter(map, "myExpOrderItemListItemOptionGroupName");
        Intrinsics.checkNotNullParameter(list, "myExpOrderItemListItemOptionList");
        this.myExpOrderItemListItemOptionGroupName = map;
        this.myExpOrderItemListItemOptionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExpOrderItemListItemOptionGroup copy$default(MyExpOrderItemListItemOptionGroup myExpOrderItemListItemOptionGroup, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            map = myExpOrderItemListItemOptionGroup.myExpOrderItemListItemOptionGroupName;
        }
        if ((i & 2) != 0) {
            list = myExpOrderItemListItemOptionGroup.myExpOrderItemListItemOptionList;
        }
        return myExpOrderItemListItemOptionGroup.copy(map, list);
    }

    public final Map<String, String> component1() {
        return this.myExpOrderItemListItemOptionGroupName;
    }

    public final List<MyExpOrderItemListItemOption> component2() {
        return this.myExpOrderItemListItemOptionList;
    }

    public final MyExpOrderItemListItemOptionGroup copy(@d(name = "itemOptionGroupName") Map<String, String> myExpOrderItemListItemOptionGroupName, @d(name = "itemOptionList") List<MyExpOrderItemListItemOption> myExpOrderItemListItemOptionList) {
        Intrinsics.checkNotNullParameter(myExpOrderItemListItemOptionGroupName, "myExpOrderItemListItemOptionGroupName");
        Intrinsics.checkNotNullParameter(myExpOrderItemListItemOptionList, "myExpOrderItemListItemOptionList");
        return new MyExpOrderItemListItemOptionGroup(myExpOrderItemListItemOptionGroupName, myExpOrderItemListItemOptionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyExpOrderItemListItemOptionGroup)) {
            return false;
        }
        MyExpOrderItemListItemOptionGroup myExpOrderItemListItemOptionGroup = (MyExpOrderItemListItemOptionGroup) other;
        return Intrinsics.areEqual(this.myExpOrderItemListItemOptionGroupName, myExpOrderItemListItemOptionGroup.myExpOrderItemListItemOptionGroupName) && Intrinsics.areEqual(this.myExpOrderItemListItemOptionList, myExpOrderItemListItemOptionGroup.myExpOrderItemListItemOptionList);
    }

    public final Map<String, String> getMyExpOrderItemListItemOptionGroupName() {
        return this.myExpOrderItemListItemOptionGroupName;
    }

    public final List<MyExpOrderItemListItemOption> getMyExpOrderItemListItemOptionList() {
        return this.myExpOrderItemListItemOptionList;
    }

    public int hashCode() {
        return (this.myExpOrderItemListItemOptionGroupName.hashCode() * 31) + this.myExpOrderItemListItemOptionList.hashCode();
    }

    public String toString() {
        return "MyExpOrderItemListItemOptionGroup(myExpOrderItemListItemOptionGroupName=" + this.myExpOrderItemListItemOptionGroupName + ", myExpOrderItemListItemOptionList=" + this.myExpOrderItemListItemOptionList + ")";
    }
}
