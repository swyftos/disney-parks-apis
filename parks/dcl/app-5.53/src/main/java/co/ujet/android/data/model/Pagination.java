package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lco/ujet/android/data/model/Pagination;", "", "", "nextPage", "perPage", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "setNextPage", "(Ljava/lang/Integer;)V", "getPerPage", "setPerPage", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class Pagination {

    @SerializedName("next_page")
    private Integer nextPage;

    @SerializedName("per_page")
    private Integer perPage;

    /* JADX WARN: Illegal instructions before constructor call */
    @Keep
    public Pagination() {
        Integer num = null;
        this(num, num, 3, num);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getNextPage() {
        return this.nextPage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pagination)) {
            return false;
        }
        Pagination pagination = (Pagination) obj;
        return Intrinsics.areEqual(this.nextPage, pagination.nextPage) && Intrinsics.areEqual(this.perPage, pagination.perPage);
    }

    public final int hashCode() {
        Integer num = this.nextPage;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.perPage;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Pagination(nextPage=" + this.nextPage + ", perPage=" + this.perPage + ")";
    }

    @Keep
    public Pagination(Integer num, Integer num2) {
        this.nextPage = num;
        this.perPage = num2;
    }

    public /* synthetic */ Pagination(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
