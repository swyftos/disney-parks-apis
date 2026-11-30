package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/DisabledLogs;", "", "disabledLogs", "", "", "(Ljava/util/List;)V", "getDisabledLogs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DisabledLogs {

    /* JADX INFO: renamed from: Ѡ04600460Ѡ0460ѠѠ, reason: contains not printable characters */
    public static int f744046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ04600460ѠѠ, reason: contains not printable characters */
    public static int f745046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ046004600460ѠѠ, reason: contains not printable characters */
    public static int f746046004600460 = 87;

    /* JADX INFO: renamed from: ѠѠѠ04600460ѠѠ, reason: contains not printable characters */
    public static int f74704600460 = 1;

    @SerializedName("disabled_logs")
    private final List<String> disabledLogs;

    /* JADX WARN: Multi-variable type inference failed */
    public DisabledLogs() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DisabledLogs(List<String> disabledLogs) {
        Intrinsics.checkNotNullParameter(disabledLogs, "disabledLogs");
        this.disabledLogs = disabledLogs;
    }

    public /* synthetic */ DisabledLogs(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisabledLogs copy$default(DisabledLogs disabledLogs, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = disabledLogs.disabledLogs;
            int i2 = f746046004600460;
            if ((i2 * (f74704600460 + i2)) % f745046004600460 != 0) {
                int iM561404600460 = m561404600460();
                f746046004600460 = iM561404600460;
                if ((iM561404600460 * (m56130460046004600460() + iM561404600460)) % m56150460() != 0) {
                    f746046004600460 = m561404600460();
                    f744046004600460 = m561404600460();
                }
                f744046004600460 = m561404600460();
            }
        }
        return disabledLogs.copy(list);
    }

    /* JADX INFO: renamed from: Ѡ0460046004600460ѠѠ, reason: contains not printable characters */
    public static int m56130460046004600460() {
        return 1;
    }

    /* JADX INFO: renamed from: ѠѠ0460Ѡ0460ѠѠ, reason: contains not printable characters */
    public static int m561404600460() {
        return 97;
    }

    /* JADX INFO: renamed from: ѠѠѠѠѠ0460Ѡ, reason: contains not printable characters */
    public static int m56150460() {
        return 2;
    }

    public final List<String> component1() {
        return this.disabledLogs;
    }

    public final DisabledLogs copy(List<String> disabledLogs) {
        int i = f746046004600460;
        if ((i * (f74704600460 + i)) % f745046004600460 != 0) {
            f746046004600460 = m561404600460();
            f744046004600460 = m561404600460();
        }
        Intrinsics.checkNotNullParameter(disabledLogs, "disabledLogs");
        DisabledLogs disabledLogs2 = new DisabledLogs(disabledLogs);
        int i2 = f746046004600460;
        if (((f74704600460 + i2) * i2) % f745046004600460 != f744046004600460) {
            f746046004600460 = m561404600460();
            f744046004600460 = m561404600460();
        }
        return disabledLogs2;
    }

    public boolean equals(Object other) {
        int i = f746046004600460;
        int i2 = f74704600460;
        int i3 = f745046004600460;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f744046004600460;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f746046004600460 = 30;
                f744046004600460 = m561404600460();
            }
            f746046004600460 = m561404600460();
            f744046004600460 = m561404600460();
        }
        if (this == other) {
            return true;
        }
        return (other instanceof DisabledLogs) && Intrinsics.areEqual(this.disabledLogs, ((DisabledLogs) other).disabledLogs);
    }

    public final List<String> getDisabledLogs() {
        if (((m561404600460() + f74704600460) * m561404600460()) % f745046004600460 != f744046004600460) {
            f744046004600460 = m561404600460();
            int i = f746046004600460;
            if ((i * (f74704600460 + i)) % f745046004600460 != 0) {
                f746046004600460 = 86;
                f744046004600460 = 41;
            }
        }
        return this.disabledLogs;
    }

    public int hashCode() {
        int i = f746046004600460;
        if (((f74704600460 + i) * i) % f745046004600460 != f744046004600460) {
            int iM561404600460 = m561404600460();
            if ((iM561404600460 * (f74704600460 + iM561404600460)) % f745046004600460 != 0) {
                f746046004600460 = m561404600460();
                f744046004600460 = 39;
            }
            f746046004600460 = 49;
            f744046004600460 = m561404600460();
        }
        return this.disabledLogs.hashCode();
    }

    public String toString() {
        if (((m561404600460() + f74704600460) * m561404600460()) % f745046004600460 != f744046004600460) {
            f746046004600460 = 83;
            f744046004600460 = m561404600460();
            int i = f746046004600460;
            if ((i * (f74704600460 + i)) % f745046004600460 != 0) {
                f746046004600460 = m561404600460();
                f744046004600460 = 28;
            }
        }
        return "DisabledLogs(disabledLogs=" + this.disabledLogs + ")";
    }
}
