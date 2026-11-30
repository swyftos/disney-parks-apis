package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", C4Constants.LogDomain.DEFAULT, "myExpItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "<init>", "(Ljava/util/List;)V", "getMyExpItems", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExperienceResponse {
    public static final int $stable = 8;
    private final List<MyExpItem> myExpItems;

    public MyExperienceResponse(@d(name = "myExpItems") List<MyExpItem> list) {
        Intrinsics.checkNotNullParameter(list, "myExpItems");
        this.myExpItems = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExperienceResponse copy$default(MyExperienceResponse myExperienceResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = myExperienceResponse.myExpItems;
        }
        return myExperienceResponse.copy(list);
    }

    public final List<MyExpItem> component1() {
        return this.myExpItems;
    }

    public final MyExperienceResponse copy(@d(name = "myExpItems") List<MyExpItem> myExpItems) {
        Intrinsics.checkNotNullParameter(myExpItems, "myExpItems");
        return new MyExperienceResponse(myExpItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MyExperienceResponse) && Intrinsics.areEqual(this.myExpItems, ((MyExperienceResponse) other).myExpItems);
    }

    public final List<MyExpItem> getMyExpItems() {
        return this.myExpItems;
    }

    public int hashCode() {
        return this.myExpItems.hashCode();
    }

    public String toString() {
        return "MyExperienceResponse(myExpItems=" + this.myExpItems + ")";
    }
}
