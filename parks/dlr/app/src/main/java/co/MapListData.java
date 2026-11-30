package co;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.j, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lco/j;", "", "", "Lco/k;", "listData", "Lcom/google/common/collect/m;", "", "subListData", "<init>", "(Ljava/util/List;Lcom/google/common/collect/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/google/common/collect/m;", "b", "()Lcom/google/common/collect/m;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapListData {

    @NotNull
    private final List<k> listData;

    @NotNull
    private final com.google.common.collect.m<String, k> subListData;

    /* JADX WARN: Illegal instructions before constructor call */
    public MapListData() {
        List list = null;
        this(list, list, 3, list);
    }

    @NotNull
    public final List<k> a() {
        return this.listData;
    }

    @NotNull
    public final com.google.common.collect.m<String, k> b() {
        return this.subListData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapListData)) {
            return false;
        }
        MapListData mapListData = (MapListData) other;
        return Intrinsics.areEqual(this.listData, mapListData.listData) && Intrinsics.areEqual(this.subListData, mapListData.subListData);
    }

    public int hashCode() {
        return (this.listData.hashCode() * 31) + this.subListData.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapListData(listData=" + this.listData + ", subListData=" + this.subListData + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapListData(@NotNull List<? extends k> list, @NotNull com.google.common.collect.m<String, k> mVar) {
        Intrinsics.checkNotNullParameter(list, "listData");
        Intrinsics.checkNotNullParameter(mVar, "subListData");
        this.listData = list;
        this.subListData = mVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MapListData(List list, com.google.common.collect.m mVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 1) != 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) != 0) {
            mVar = com.google.common.collect.m.M();
            Intrinsics.checkNotNullExpressionValue(mVar, "create(...)");
        }
        this(list, mVar);
    }
}
