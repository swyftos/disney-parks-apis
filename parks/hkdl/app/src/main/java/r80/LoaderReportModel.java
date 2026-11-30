package r80;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.r;

/* JADX INFO: renamed from: r80.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lr80/a;", "", "", "tag", "className", "Lqm/r$c;", "teamName", "Lqm/r$b;", "spinnerType", "", "additionalAttributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqm/r$c;Lqm/r$b;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lqm/r$c;", "e", "()Lqm/r$c;", "Lqm/r$b;", "c", "()Lqm/r$b;", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoaderReportModel {
    private final Map<String, Object> additionalAttributes;
    private final String className;
    private final r.b spinnerType;
    private final String tag;
    private final r.c teamName;

    public LoaderReportModel(String str, String str2, r.c cVar, r.b bVar, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(cVar, "teamName");
        Intrinsics.checkNotNullParameter(bVar, "spinnerType");
        Intrinsics.checkNotNullParameter(map, "additionalAttributes");
        this.tag = str;
        this.className = str2;
        this.teamName = cVar;
        this.spinnerType = bVar;
        this.additionalAttributes = map;
    }

    public final Map<String, Object> a() {
        return this.additionalAttributes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final r.b getSpinnerType() {
        return this.spinnerType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final r.c getTeamName() {
        return this.teamName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoaderReportModel)) {
            return false;
        }
        LoaderReportModel loaderReportModel = (LoaderReportModel) other;
        return Intrinsics.areEqual(this.tag, loaderReportModel.tag) && Intrinsics.areEqual(this.className, loaderReportModel.className) && this.teamName == loaderReportModel.teamName && this.spinnerType == loaderReportModel.spinnerType && Intrinsics.areEqual(this.additionalAttributes, loaderReportModel.additionalAttributes);
    }

    public int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        String str = this.className;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.teamName.hashCode()) * 31) + this.spinnerType.hashCode()) * 31) + this.additionalAttributes.hashCode();
    }

    public String toString() {
        return "LoaderReportModel(tag=" + this.tag + ", className=" + this.className + ", teamName=" + this.teamName + ", spinnerType=" + this.spinnerType + ", additionalAttributes=" + this.additionalAttributes + ")";
    }

    public /* synthetic */ LoaderReportModel(String str, String str2, r.c cVar, r.b bVar, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? r.c.SHIELD : cVar, (i & 8) != 0 ? r.b.PARTIAL : bVar, (i & 16) != 0 ? MapsKt.emptyMap() : map);
    }
}
