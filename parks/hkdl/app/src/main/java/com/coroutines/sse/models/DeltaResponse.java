package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.MalwareCategory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/inmobile/sse/models/DeltaResponse;", MMEConstants.EMPTY, "previousVersion", MMEConstants.EMPTY, "currentVersion", "type", "groupDeltas", "Lcom/inmobile/sse/models/DeltaResponse$GroupDeltas;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/sse/models/DeltaResponse$GroupDeltas;)V", "getCurrentVersion", "()Ljava/lang/String;", "getGroupDeltas", "()Lcom/inmobile/sse/models/DeltaResponse$GroupDeltas;", "getPreviousVersion", "getType", "component1", "component2", "component3", "component4", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "DeltaApplications", "DeltaApps", "GroupDeltas", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class DeltaResponse {

    /* JADX INFO: renamed from: я044Fяя044Fя044F, reason: contains not printable characters */
    public static int f687044F044F044F = 19;

    /* JADX INFO: renamed from: яя044F044F044Fя044F, reason: contains not printable characters */
    public static int f688044F044F044F044F = 1;

    /* JADX INFO: renamed from: яя044Fя044Fя044F, reason: contains not printable characters */
    public static int f689044F044F044F = 0;

    /* JADX INFO: renamed from: яяя044F044Fя044F, reason: contains not printable characters */
    public static int f690044F044F044F = 2;
    private final String currentVersion;
    private final GroupDeltas groupDeltas;
    private final String previousVersion;
    private final String type;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/DeltaResponse$DeltaApplications;", MMEConstants.EMPTY, "additions", MMEConstants.EMPTY, "Lcom/inmobile/MalwareCategory;", "deletions", "(Ljava/util/List;Ljava/util/List;)V", "getAdditions", "()Ljava/util/List;", "getDeletions", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class DeltaApplications {

        /* JADX INFO: renamed from: я044F044Fяя044F044F, reason: contains not printable characters */
        public static int f691044F044F044F044F = 2;

        /* JADX INFO: renamed from: я044Fяяя044F044F, reason: contains not printable characters */
        public static int f692044F044F044F = 0;

        /* JADX INFO: renamed from: яя044Fяя044F044F, reason: contains not printable characters */
        public static int f693044F044F044F = 1;

        /* JADX INFO: renamed from: яяяяя044F044F, reason: contains not printable characters */
        public static int f694044F044F = 49;
        private final List<MalwareCategory> additions;
        private final List<MalwareCategory> deletions;

        /* JADX WARN: Illegal instructions before constructor call */
        public DeltaApplications() {
            List list = null;
            this(list, list, 3, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeltaApplications copy$default(DeltaApplications deltaApplications, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = deltaApplications.additions;
            }
            if ((i & 2) != 0) {
                int i2 = f694044F044F;
                int i3 = f693044F044F044F;
                int i4 = (i2 + i3) * i2;
                int i5 = f691044F044F044F044F;
                if ((i2 * (i3 + i2)) % i5 != 0) {
                    f694044F044F = m770044F044F044F();
                    f692044F044F044F = m770044F044F044F();
                }
                if (i4 % i5 != f692044F044F044F) {
                    f694044F044F = 70;
                    f692044F044F044F = m770044F044F044F();
                }
                list2 = deltaApplications.deletions;
            }
            return deltaApplications.copy(list, list2);
        }

        /* JADX INFO: renamed from: я044F044F044Fя044F044F, reason: contains not printable characters */
        public static int m767044F044F044F044F044F() {
            return 2;
        }

        /* JADX INFO: renamed from: я044Fя044Fя044F044F, reason: contains not printable characters */
        public static int m768044F044F044F044F() {
            return 1;
        }

        /* JADX INFO: renamed from: яя044F044Fя044F044F, reason: contains not printable characters */
        public static int m769044F044F044F044F() {
            return 0;
        }

        /* JADX INFO: renamed from: яяя044Fя044F044F, reason: contains not printable characters */
        public static int m770044F044F044F() {
            return 65;
        }

        public final List<MalwareCategory> component1() {
            int i = f694044F044F;
            if ((i * (f693044F044F044F + i)) % m767044F044F044F044F044F() != 0) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = m770044F044F044F();
            }
            List<MalwareCategory> list = this.additions;
            int i2 = f694044F044F;
            if (((f693044F044F044F + i2) * i2) % m767044F044F044F044F044F() != m769044F044F044F044F()) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = 21;
            }
            return list;
        }

        public final List<MalwareCategory> component2() {
            int i = f694044F044F;
            if (((f693044F044F044F + i) * i) % f691044F044F044F044F != f692044F044F044F) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = 59;
            }
            int i2 = f694044F044F;
            if ((i2 * (f693044F044F044F + i2)) % f691044F044F044F044F != 0) {
                f694044F044F = 98;
                f692044F044F044F = 89;
            }
            return this.deletions;
        }

        public final DeltaApplications copy(List<MalwareCategory> additions, List<MalwareCategory> deletions) {
            Intrinsics.checkNotNullParameter(additions, "additions");
            Intrinsics.checkNotNullParameter(deletions, "deletions");
            DeltaApplications deltaApplications = new DeltaApplications(additions, deletions);
            if (((f694044F044F + m768044F044F044F044F()) * f694044F044F) % f691044F044F044F044F != f692044F044F044F) {
                f694044F044F = 49;
                f692044F044F044F = 86;
                int iM770044F044F044F = m770044F044F044F();
                if ((iM770044F044F044F * (f693044F044F044F + iM770044F044F044F)) % f691044F044F044F044F != 0) {
                    f694044F044F = m770044F044F044F();
                    f692044F044F044F = m770044F044F044F();
                }
            }
            return deltaApplications;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeltaApplications)) {
                return false;
            }
            DeltaApplications deltaApplications = (DeltaApplications) other;
            List<MalwareCategory> list = this.additions;
            int i = f694044F044F;
            if ((i * (f693044F044F044F + i)) % f691044F044F044F044F != 0) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = m770044F044F044F();
            }
            if (!Intrinsics.areEqual(list, deltaApplications.additions)) {
                return false;
            }
            if (Intrinsics.areEqual(this.deletions, deltaApplications.deletions)) {
                return true;
            }
            int i2 = f694044F044F;
            if ((i2 * (f693044F044F044F + i2)) % f691044F044F044F044F != 0) {
                f694044F044F = 44;
                f692044F044F044F = m770044F044F044F();
            }
            return false;
        }

        public final List<MalwareCategory> getAdditions() {
            int i = f694044F044F;
            if (((f693044F044F044F + i) * i) % f691044F044F044F044F != f692044F044F044F) {
                int iM770044F044F044F = m770044F044F044F();
                f694044F044F = iM770044F044F044F;
                if (((iM770044F044F044F + m768044F044F044F044F()) * f694044F044F) % f691044F044F044F044F != f692044F044F044F) {
                    f694044F044F = m770044F044F044F();
                    f692044F044F044F = 33;
                }
                f692044F044F044F = 75;
            }
            return this.additions;
        }

        public final List<MalwareCategory> getDeletions() {
            List<MalwareCategory> list = this.deletions;
            int i = f694044F044F;
            if (((f693044F044F044F + i) * i) % f691044F044F044F044F != m769044F044F044F044F()) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = 75;
            }
            return list;
        }

        public int hashCode() {
            int iHashCode = this.additions.hashCode();
            int i = f694044F044F;
            if (((f693044F044F044F + i) * i) % f691044F044F044F044F != f692044F044F044F) {
                f694044F044F = m770044F044F044F();
                f692044F044F044F = m770044F044F044F();
            }
            int i2 = iHashCode * 31;
            List<MalwareCategory> list = this.deletions;
            if (((f694044F044F + m768044F044F044F044F()) * f694044F044F) % f691044F044F044F044F != f692044F044F044F) {
                f694044F044F = 20;
                f692044F044F044F = 45;
            }
            return i2 + list.hashCode();
        }

        public String toString() {
            List<MalwareCategory> list = this.additions;
            int i = f694044F044F;
            if (((f693044F044F044F + i) * i) % f691044F044F044F044F != m769044F044F044F044F()) {
                f694044F044F = 31;
                f692044F044F044F = m770044F044F044F();
            }
            return "DeltaApplications(additions=" + list + ", deletions=" + this.deletions + ")";
        }

        public DeltaApplications(List<MalwareCategory> list, List<MalwareCategory> list2) {
            Intrinsics.checkNotNullParameter(list, "additions");
            Intrinsics.checkNotNullParameter(list2, "deletions");
            this.additions = list;
            this.deletions = list2;
        }

        public /* synthetic */ DeltaApplications(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u001d\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0003JE\u0010\r\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/DeltaResponse$DeltaApps;", MMEConstants.EMPTY, "additions", MMEConstants.EMPTY, MMEConstants.EMPTY, MMEConstants.EMPTY, "deletions", "(Ljava/util/Map;Ljava/util/Map;)V", "getAdditions", "()Ljava/util/Map;", "getDeletions", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class DeltaApps {

        /* JADX INFO: renamed from: я044F044Fя044F044F044F, reason: contains not printable characters */
        public static int f695044F044F044F044F044F = 0;

        /* JADX INFO: renamed from: я044Fяя044F044F044F, reason: contains not printable characters */
        public static int f696044F044F044F044F = 1;

        /* JADX INFO: renamed from: яя044Fя044F044F044F, reason: contains not printable characters */
        public static int f697044F044F044F044F = 2;

        /* JADX INFO: renamed from: яяяя044F044F044F, reason: contains not printable characters */
        public static int f698044F044F044F = 59;
        private final Map<String, List<String>> additions;
        private final Map<String, List<String>> deletions;

        /* JADX WARN: Illegal instructions before constructor call */
        public DeltaApps() {
            Map map = null;
            this(map, map, 3, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeltaApps copy$default(DeltaApps deltaApps, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = deltaApps.additions;
            }
            if ((i & 2) != 0) {
                map2 = deltaApps.deletions;
                int iM7740460 = f698044F044F044F + m7740460();
                int i2 = f698044F044F044F;
                int i3 = i2 * (f696044F044F044F044F + i2);
                int i4 = f697044F044F044F044F;
                if (i3 % i4 != 0) {
                    f698044F044F044F = 92;
                    f695044F044F044F044F044F = 58;
                }
                if ((iM7740460 * f698044F044F044F) % i4 != f695044F044F044F044F044F) {
                    f698044F044F044F = m772044F044F044F044F044F();
                    f695044F044F044F044F044F = m772044F044F044F044F044F();
                }
            }
            return deltaApps.copy(map, map2);
        }

        /* JADX INFO: renamed from: я044Fя044F044F044F044F, reason: contains not printable characters */
        public static int m771044F044F044F044F044F() {
            return 2;
        }

        /* JADX INFO: renamed from: яя044F044F044F044F044F, reason: contains not printable characters */
        public static int m772044F044F044F044F044F() {
            return 66;
        }

        /* JADX INFO: renamed from: яяя044F044F044F044F, reason: contains not printable characters */
        public static int m773044F044F044F044F() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѡ0460ѠѠѠѠѠ, reason: contains not printable characters */
        public static int m7740460() {
            return 1;
        }

        public final Map<String, List<String>> component1() {
            Map<String, List<String>> map = this.additions;
            int i = f698044F044F044F;
            if (((f696044F044F044F044F + i) * i) % f697044F044F044F044F != f695044F044F044F044F044F) {
                f698044F044F044F = 86;
                f695044F044F044F044F044F = m772044F044F044F044F044F();
                int i2 = f698044F044F044F;
                if ((i2 * (f696044F044F044F044F + i2)) % f697044F044F044F044F != 0) {
                    f698044F044F044F = 85;
                    f695044F044F044F044F044F = 53;
                }
            }
            return map;
        }

        public final Map<String, List<String>> component2() {
            int i = f698044F044F044F;
            if (((f696044F044F044F044F + i) * i) % f697044F044F044F044F != f695044F044F044F044F044F) {
                f698044F044F044F = 96;
                f695044F044F044F044F044F = m772044F044F044F044F044F();
            }
            return this.deletions;
        }

        public final DeltaApps copy(Map<String, ? extends List<String>> additions, Map<String, ? extends List<String>> deletions) {
            return new DeltaApps(additions, deletions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeltaApps)) {
                return false;
            }
            DeltaApps deltaApps = (DeltaApps) other;
            if (!Intrinsics.areEqual(this.additions, deltaApps.additions) || !Intrinsics.areEqual(this.deletions, deltaApps.deletions)) {
                return false;
            }
            int i = f698044F044F044F;
            if (((f696044F044F044F044F + i) * i) % f697044F044F044F044F != f695044F044F044F044F044F) {
                int iM772044F044F044F044F044F = m772044F044F044F044F044F();
                f698044F044F044F = iM772044F044F044F044F044F;
                if ((iM772044F044F044F044F044F * (f696044F044F044F044F + iM772044F044F044F044F044F)) % f697044F044F044F044F != 0) {
                    f698044F044F044F = m772044F044F044F044F044F();
                    f695044F044F044F044F044F = 60;
                }
                f695044F044F044F044F044F = 83;
            }
            return true;
        }

        public final Map<String, List<String>> getAdditions() {
            int i = f698044F044F044F;
            if ((i * (f696044F044F044F044F + i)) % f697044F044F044F044F != 0) {
                f698044F044F044F = 12;
                f696044F044F044F044F = 32;
            }
            return this.additions;
        }

        public final Map<String, List<String>> getDeletions() {
            int i = f698044F044F044F;
            int i2 = f696044F044F044F044F;
            if (((i + i2) * i) % f697044F044F044F044F != f695044F044F044F044F044F) {
                f698044F044F044F = 41;
                f695044F044F044F044F044F = 40;
                if (((i2 + 41) * 41) % m771044F044F044F044F044F() != m773044F044F044F044F()) {
                    f698044F044F044F = m772044F044F044F044F044F();
                    f695044F044F044F044F044F = m772044F044F044F044F044F();
                }
            }
            return this.deletions;
        }

        public int hashCode() {
            int i = f698044F044F044F;
            if ((i * (f696044F044F044F044F + i)) % f697044F044F044F044F != 0) {
                f698044F044F044F = m772044F044F044F044F044F();
                f695044F044F044F044F044F = m772044F044F044F044F044F();
            }
            Map<String, List<String>> map = this.additions;
            int iHashCode = map == null ? 0 : map.hashCode();
            int i2 = f698044F044F044F;
            if (((f696044F044F044F044F + i2) * i2) % f697044F044F044F044F != f695044F044F044F044F044F) {
                f698044F044F044F = 63;
                f695044F044F044F044F044F = m772044F044F044F044F044F();
            }
            int i3 = iHashCode * 31;
            Map<String, List<String>> map2 = this.deletions;
            return i3 + (map2 != null ? map2.hashCode() : 0);
        }

        public String toString() {
            int i = f698044F044F044F;
            int i2 = f696044F044F044F044F;
            int i3 = i + i2;
            if (((i2 + i) * i) % f697044F044F044F044F != 0) {
                f698044F044F044F = 61;
                f695044F044F044F044F044F = m772044F044F044F044F044F();
            }
            if ((i3 * i) % f697044F044F044F044F != m773044F044F044F044F()) {
                f698044F044F044F = m772044F044F044F044F044F();
                f695044F044F044F044F044F = m772044F044F044F044F044F();
            }
            return "DeltaApps(additions=" + this.additions + ", deletions=" + this.deletions + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DeltaApps(Map<String, ? extends List<String>> map, Map<String, ? extends List<String>> map2) {
            this.additions = map;
            this.deletions = map2;
        }

        public /* synthetic */ DeltaApps(Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/DeltaResponse$GroupDeltas;", MMEConstants.EMPTY, "applications", "Lcom/inmobile/sse/models/DeltaResponse$DeltaApplications;", "apps", "Lcom/inmobile/sse/models/DeltaResponse$DeltaApps;", "dexApps", "(Lcom/inmobile/sse/models/DeltaResponse$DeltaApplications;Lcom/inmobile/sse/models/DeltaResponse$DeltaApps;Lcom/inmobile/sse/models/DeltaResponse$DeltaApps;)V", "getApplications", "()Lcom/inmobile/sse/models/DeltaResponse$DeltaApplications;", "getApps", "()Lcom/inmobile/sse/models/DeltaResponse$DeltaApps;", "getDexApps", "component1", "component2", "component3", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class GroupDeltas {

        /* JADX INFO: renamed from: Ѡ046004600460ѠѠѠ, reason: contains not printable characters */
        public static int f699046004600460 = 2;

        /* JADX INFO: renamed from: Ѡ04600460ѠѠѠѠ, reason: contains not printable characters */
        public static int f70004600460 = 0;

        /* JADX INFO: renamed from: ѠѠ0460ѠѠѠѠ, reason: contains not printable characters */
        public static int f7010460 = 5;

        /* JADX INFO: renamed from: ѠѠѠѠ0460ѠѠ, reason: contains not printable characters */
        public static int f7020460 = 1;
        private final DeltaApplications applications;
        private final DeltaApps apps;
        private final DeltaApps dexApps;

        public GroupDeltas() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ GroupDeltas copy$default(GroupDeltas groupDeltas, DeltaApplications deltaApplications, DeltaApps deltaApps, DeltaApps deltaApps2, int i, Object obj) {
            if ((i & 1) != 0) {
                deltaApplications = groupDeltas.applications;
                int i2 = f7010460;
                if ((i2 * (f7020460 + i2)) % f699046004600460 != 0) {
                    f7010460 = 96;
                    f70004600460 = 52;
                }
            }
            if ((i & 2) != 0) {
                deltaApps = groupDeltas.apps;
            }
            if ((i & 4) != 0) {
                deltaApps2 = groupDeltas.dexApps;
                if (((m77704600460() + m7780460()) * m77704600460()) % f699046004600460 != f70004600460) {
                    f7010460 = m77704600460();
                    f70004600460 = m77704600460();
                }
            }
            return groupDeltas.copy(deltaApplications, deltaApps, deltaApps2);
        }

        /* JADX INFO: renamed from: Ѡ0460Ѡ0460ѠѠѠ, reason: contains not printable characters */
        public static int m77504600460() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѡ0460ѠѠ0460ѠѠ, reason: contains not printable characters */
        public static int m77604600460() {
            return 0;
        }

        /* JADX INFO: renamed from: ѠѠ04600460ѠѠѠ, reason: contains not printable characters */
        public static int m77704600460() {
            return 5;
        }

        /* JADX INFO: renamed from: ѠѠѠ0460ѠѠѠ, reason: contains not printable characters */
        public static int m7780460() {
            return 1;
        }

        public final DeltaApplications component1() {
            DeltaApplications deltaApplications = this.applications;
            int i = f7010460;
            if (((f7020460 + i) * i) % m77504600460() != f70004600460) {
                f7010460 = m77704600460();
                f70004600460 = m77704600460();
            }
            return deltaApplications;
        }

        public final DeltaApps component2() {
            int i = f7010460;
            if (((f7020460 + i) * i) % f699046004600460 != f70004600460) {
                f7010460 = 74;
                f70004600460 = m77704600460();
            }
            int i2 = f7010460;
            if ((i2 * (f7020460 + i2)) % f699046004600460 != 0) {
                f7010460 = m77704600460();
                f70004600460 = m77704600460();
            }
            return this.apps;
        }

        public final DeltaApps component3() {
            DeltaApps deltaApps = this.dexApps;
            int i = f7010460;
            if ((i * (f7020460 + i)) % f699046004600460 != 0) {
                f7010460 = m77704600460();
                f70004600460 = m77704600460();
            }
            return deltaApps;
        }

        public final GroupDeltas copy(DeltaApplications applications, DeltaApps apps, DeltaApps dexApps) {
            return new GroupDeltas(applications, apps, dexApps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                int i = f7010460;
                if (((f7020460 + i) * i) % f699046004600460 != f70004600460) {
                    f7010460 = 31;
                    f70004600460 = m77704600460();
                }
                return true;
            }
            if (!(other instanceof GroupDeltas)) {
                return false;
            }
            GroupDeltas groupDeltas = (GroupDeltas) other;
            DeltaApplications deltaApplications = this.applications;
            DeltaApplications deltaApplications2 = groupDeltas.applications;
            if (((m77704600460() + m7780460()) * m77704600460()) % m77504600460() != m77604600460()) {
                f7010460 = 21;
                f70004600460 = m77704600460();
            }
            return Intrinsics.areEqual(deltaApplications, deltaApplications2) && Intrinsics.areEqual(this.apps, groupDeltas.apps) && Intrinsics.areEqual(this.dexApps, groupDeltas.dexApps);
        }

        public final DeltaApplications getApplications() {
            DeltaApplications deltaApplications = this.applications;
            if (((f7010460 + m7780460()) * f7010460) % m77504600460() != f70004600460) {
                int i = f7010460;
                if ((i * (m7780460() + i)) % f699046004600460 != 0) {
                    f7010460 = m77704600460();
                    f70004600460 = m77704600460();
                }
                f7010460 = m77704600460();
                f70004600460 = 56;
            }
            return deltaApplications;
        }

        public final DeltaApps getApps() {
            int i = f7010460;
            if (((f7020460 + i) * i) % f699046004600460 != f70004600460) {
                f7010460 = m77704600460();
                int iM77704600460 = m77704600460();
                int i2 = f7010460;
                if ((i2 * (f7020460 + i2)) % f699046004600460 != 0) {
                    f7010460 = 12;
                    f70004600460 = 75;
                }
                f70004600460 = iM77704600460;
            }
            return this.apps;
        }

        public final DeltaApps getDexApps() {
            DeltaApps deltaApps = this.dexApps;
            int i = f7010460;
            if ((i * (f7020460 + i)) % f699046004600460 != 0) {
                int iM77704600460 = m77704600460();
                f7010460 = iM77704600460;
                f70004600460 = 0;
                if ((iM77704600460 * (f7020460 + iM77704600460)) % f699046004600460 != 0) {
                    f7010460 = m77704600460();
                    f70004600460 = m77704600460();
                }
            }
            return deltaApps;
        }

        public int hashCode() {
            int i = f7010460;
            if (((f7020460 + i) * i) % f699046004600460 != m77604600460()) {
                f7010460 = m77704600460();
                f70004600460 = 11;
            }
            DeltaApplications deltaApplications = this.applications;
            int iHashCode = (deltaApplications == null ? 0 : deltaApplications.hashCode()) * 31;
            DeltaApps deltaApps = this.apps;
            int iHashCode2 = (iHashCode + (deltaApps == null ? 0 : deltaApps.hashCode())) * 31;
            DeltaApps deltaApps2 = this.dexApps;
            int i2 = f7010460;
            if (((f7020460 + i2) * i2) % f699046004600460 != f70004600460) {
                f7010460 = m77704600460();
                f70004600460 = m77704600460();
            }
            return iHashCode2 + (deltaApps2 != null ? this.dexApps.hashCode() : 0);
        }

        public String toString() {
            DeltaApplications deltaApplications = this.applications;
            DeltaApps deltaApps = this.apps;
            int i = f7010460;
            if ((i * (f7020460 + i)) % f699046004600460 != 0) {
                f7010460 = 63;
                f70004600460 = m77704600460();
            }
            return "GroupDeltas(applications=" + deltaApplications + ", apps=" + deltaApps + ", dexApps=" + this.dexApps + ")";
        }

        public GroupDeltas(DeltaApplications deltaApplications, DeltaApps deltaApps, DeltaApps deltaApps2) {
            this.applications = deltaApplications;
            this.apps = deltaApps;
            this.dexApps = deltaApps2;
        }

        public /* synthetic */ GroupDeltas(DeltaApplications deltaApplications, DeltaApps deltaApps, DeltaApps deltaApps2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : deltaApplications, (i & 2) != 0 ? null : deltaApps, (i & 4) != 0 ? null : deltaApps2);
        }
    }

    public DeltaResponse(String str, String str2, String str3, GroupDeltas groupDeltas) {
        Intrinsics.checkNotNullParameter(str, "previousVersion");
        Intrinsics.checkNotNullParameter(str2, "currentVersion");
        Intrinsics.checkNotNullParameter(groupDeltas, "groupDeltas");
        this.previousVersion = str;
        this.currentVersion = str2;
        this.type = str3;
        this.groupDeltas = groupDeltas;
    }

    public static /* synthetic */ DeltaResponse copy$default(DeltaResponse deltaResponse, String str, String str2, String str3, GroupDeltas groupDeltas, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deltaResponse.previousVersion;
        }
        if ((i & 2) != 0) {
            str2 = deltaResponse.currentVersion;
        }
        if (((m766044F044F044F044F() + m765044F044F044F044F()) * m766044F044F044F044F()) % f690044F044F044F != f689044F044F044F) {
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = 31;
        }
        if ((i & 4) != 0) {
            str3 = deltaResponse.type;
        }
        if ((i & 8) != 0) {
            groupDeltas = deltaResponse.groupDeltas;
        }
        int i2 = f687044F044F044F;
        if (((f688044F044F044F044F + i2) * i2) % f690044F044F044F != f689044F044F044F) {
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = 11;
        }
        return deltaResponse.copy(str, str2, str3, groupDeltas);
    }

    /* JADX INFO: renamed from: я044F044F044F044Fя044F, reason: contains not printable characters */
    public static int m764044F044F044F044F044F() {
        return 2;
    }

    /* JADX INFO: renamed from: я044F044Fя044Fя044F, reason: contains not printable characters */
    public static int m765044F044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044F044Fя044F, reason: contains not printable characters */
    public static int m766044F044F044F044F() {
        return 30;
    }

    public final String component1() {
        int iM766044F044F044F044F = m766044F044F044F044F();
        if ((iM766044F044F044F044F * (f688044F044F044F044F + iM766044F044F044F044F)) % f690044F044F044F != 0) {
            f687044F044F044F = 97;
            f689044F044F044F = m766044F044F044F044F();
            int iM766044F044F044F044F2 = m766044F044F044F044F();
            if ((iM766044F044F044F044F2 * (m765044F044F044F044F() + iM766044F044F044F044F2)) % f690044F044F044F != 0) {
                f687044F044F044F = m766044F044F044F044F();
                f689044F044F044F = 79;
            }
        }
        return this.previousVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    public final String component3() {
        String str = this.type;
        int i = f687044F044F044F;
        if (((f688044F044F044F044F + i) * i) % f690044F044F044F != f689044F044F044F) {
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = m766044F044F044F044F();
            int i2 = f687044F044F044F;
            if ((i2 * (f688044F044F044F044F + i2)) % m764044F044F044F044F044F() != 0) {
                f687044F044F044F = 51;
                f689044F044F044F = 98;
            }
        }
        return str;
    }

    public final GroupDeltas component4() {
        int i = f687044F044F044F;
        int i2 = f688044F044F044F044F;
        if ((i * (i + i2)) % f690044F044F044F != 0) {
            f687044F044F044F = 45;
            f689044F044F044F = 88;
        }
        int i3 = f687044F044F044F;
        if ((i3 * (i2 + i3)) % m764044F044F044F044F044F() != 0) {
            f687044F044F044F = 43;
            f689044F044F044F = 36;
        }
        return this.groupDeltas;
    }

    public final DeltaResponse copy(String previousVersion, String currentVersion, String type, GroupDeltas groupDeltas) {
        Intrinsics.checkNotNullParameter(previousVersion, "previousVersion");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(groupDeltas, "groupDeltas");
        DeltaResponse deltaResponse = new DeltaResponse(previousVersion, currentVersion, type, groupDeltas);
        int i = f687044F044F044F;
        if ((i * (m765044F044F044F044F() + i)) % f690044F044F044F != 0) {
            f687044F044F044F = 57;
            f689044F044F044F = 84;
        }
        if (((f687044F044F044F + m765044F044F044F044F()) * f687044F044F044F) % f690044F044F044F != f689044F044F044F) {
            f687044F044F044F = 43;
            f689044F044F044F = m766044F044F044F044F();
        }
        return deltaResponse;
    }

    public boolean equals(Object other) {
        int i = f687044F044F044F;
        if ((i * (m765044F044F044F044F() + i)) % f690044F044F044F != 0) {
            f687044F044F044F = 8;
            f689044F044F044F = m766044F044F044F044F();
        }
        if (this != other) {
            if (!(other instanceof DeltaResponse)) {
                return false;
            }
            DeltaResponse deltaResponse = (DeltaResponse) other;
            return Intrinsics.areEqual(this.previousVersion, deltaResponse.previousVersion) && Intrinsics.areEqual(this.currentVersion, deltaResponse.currentVersion) && Intrinsics.areEqual(this.type, deltaResponse.type) && Intrinsics.areEqual(this.groupDeltas, deltaResponse.groupDeltas);
        }
        int i2 = f687044F044F044F;
        if ((i2 * (f688044F044F044F044F + i2)) % m764044F044F044F044F044F() != 0) {
            f687044F044F044F = 28;
            f689044F044F044F = 75;
        }
        return true;
    }

    public final String getCurrentVersion() {
        String str = this.currentVersion;
        int i = f687044F044F044F;
        if (((f688044F044F044F044F + i) * i) % f690044F044F044F != f689044F044F044F) {
            f687044F044F044F = 99;
            int iM766044F044F044F044F = m766044F044F044F044F();
            int i2 = f687044F044F044F;
            if ((i2 * (m765044F044F044F044F() + i2)) % f690044F044F044F != 0) {
                f687044F044F044F = 81;
                f689044F044F044F = 77;
            }
            f689044F044F044F = iM766044F044F044F044F;
        }
        return str;
    }

    public final GroupDeltas getGroupDeltas() {
        int i = f687044F044F044F;
        int i2 = f688044F044F044F044F;
        int i3 = f690044F044F044F;
        if (((i + i2) * i) % i3 != f689044F044F044F) {
            if ((i * (i2 + i)) % i3 != 0) {
                f687044F044F044F = m766044F044F044F044F();
                f689044F044F044F = m766044F044F044F044F();
            }
            f687044F044F044F = 14;
            f689044F044F044F = 55;
        }
        return this.groupDeltas;
    }

    public final String getPreviousVersion() {
        int iM765044F044F044F044F = f687044F044F044F + m765044F044F044F044F();
        int i = f687044F044F044F;
        int i2 = f690044F044F044F;
        int i3 = (iM765044F044F044F044F * i) % i2;
        int i4 = f689044F044F044F;
        if (i3 != i4) {
            if (((f688044F044F044F044F + i) * i) % i2 != i4) {
                f687044F044F044F = m766044F044F044F044F();
                f689044F044F044F = m766044F044F044F044F();
            }
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = 36;
        }
        return this.previousVersion;
    }

    public final String getType() {
        int i = f687044F044F044F;
        int i2 = f688044F044F044F044F;
        int i3 = i * (i + i2);
        int i4 = f690044F044F044F;
        if (i3 % i4 != 0) {
            f687044F044F044F = 85;
            f689044F044F044F = 25;
        }
        int i5 = f687044F044F044F;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = m766044F044F044F044F();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.previousVersion.hashCode() * 31) + this.currentVersion.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = iHashCode + (str == null ? 0 : str.hashCode());
        int i = f687044F044F044F;
        int i2 = f688044F044F044F044F;
        if (((i + i2) * i) % f690044F044F044F != f689044F044F044F) {
            if ((i * (i2 + i)) % m764044F044F044F044F044F() != 0) {
                f687044F044F044F = 89;
                f689044F044F044F = 56;
            }
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = m766044F044F044F044F();
        }
        return (iHashCode2 * 31) + this.groupDeltas.hashCode();
    }

    public String toString() {
        int i = f687044F044F044F;
        if (((f688044F044F044F044F + i) * i) % f690044F044F044F != f689044F044F044F) {
            if (((m766044F044F044F044F() + f688044F044F044F044F) * m766044F044F044F044F()) % f690044F044F044F != f689044F044F044F) {
                f687044F044F044F = m766044F044F044F044F();
                f689044F044F044F = m766044F044F044F044F();
            }
            f687044F044F044F = m766044F044F044F044F();
            f689044F044F044F = m766044F044F044F044F();
        }
        return "DeltaResponse(previousVersion=" + this.previousVersion + ", currentVersion=" + this.currentVersion + ", type=" + this.type + ", groupDeltas=" + this.groupDeltas + ")";
    }
}
