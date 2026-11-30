package com.coroutines.sse.models.appobjectdata;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/CustomLogAppObjData;", "", "name", "", "occurredAt", "vars", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getOccurredAt", "getVars", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CustomLogAppObjData {

    /* JADX INFO: renamed from: Є04040404Є0404Є0404, reason: contains not printable characters */
    public static int f8530404040404040404 = 2;

    /* JADX INFO: renamed from: Є0404ЄЄ0404Є0404, reason: contains not printable characters */
    public static int f854040404040404 = 59;

    /* JADX INFO: renamed from: ЄЄ040404040404Є0404, reason: contains not printable characters */
    public static int f8550404040404040404 = 0;

    /* JADX INFO: renamed from: ЄЄ0404Є0404Є0404, reason: contains not printable characters */
    public static int f856040404040404 = 1;

    @NotNull
    private final String name;

    @SerializedName("occurred_at")
    @NotNull
    private final String occurredAt;

    @NotNull
    private final Map<String, String> vars;

    public CustomLogAppObjData(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "occurredAt");
        Intrinsics.checkNotNullParameter(map, "vars");
        this.name = str;
        this.occurredAt = str2;
        this.vars = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomLogAppObjData copy$default(CustomLogAppObjData customLogAppObjData, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customLogAppObjData.name;
        }
        if ((i & 2) != 0) {
            str2 = customLogAppObjData.occurredAt;
        }
        if ((i & 4) != 0) {
            int i2 = f854040404040404;
            if ((i2 * (f856040404040404 + i2)) % f8530404040404040404 != 0) {
                int iM1257040404040404 = m1257040404040404();
                if ((iM1257040404040404 * (f856040404040404 + iM1257040404040404)) % f8530404040404040404 != 0) {
                    f854040404040404 = 39;
                    f8550404040404040404 = m1257040404040404();
                }
                f854040404040404 = m1257040404040404();
                f8550404040404040404 = m1257040404040404();
            }
            map = customLogAppObjData.vars;
        }
        return customLogAppObjData.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: Є0404040404040404Є0404, reason: contains not printable characters */
    public static int m125504040404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: Є0404Є04040404Є0404, reason: contains not printable characters */
    public static int m12560404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄЄ04040404Є0404, reason: contains not printable characters */
    public static int m1257040404040404() {
        return 4;
    }

    /* JADX INFO: renamed from: ЄЄЄЄЄ04040404, reason: contains not printable characters */
    public static int m125804040404() {
        return 2;
    }

    @NotNull
    public final String component1() {
        int i = f854040404040404;
        if ((i * (f856040404040404 + i)) % f8530404040404040404 != 0) {
            f854040404040404 = m1257040404040404();
            f8550404040404040404 = m1257040404040404();
        }
        String str = this.name;
        int i2 = f854040404040404;
        if (((f856040404040404 + i2) * i2) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = 55;
            f8550404040404040404 = m1257040404040404();
        }
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOccurredAt() {
        return this.occurredAt;
    }

    @NotNull
    public final Map<String, String> component3() {
        Map<String, String> map = this.vars;
        int i = f854040404040404;
        if (((f856040404040404 + i) * i) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = m1257040404040404();
            f8550404040404040404 = 48;
        }
        return map;
    }

    @NotNull
    public final CustomLogAppObjData copy(@NotNull String name, @NotNull String occurredAt, @NotNull Map<String, String> vars) {
        int i = f854040404040404;
        if ((i * (f856040404040404 + i)) % m125804040404() != 0) {
            f854040404040404 = 42;
            f8550404040404040404 = m1257040404040404();
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(occurredAt, "occurredAt");
        Intrinsics.checkNotNullParameter(vars, "vars");
        CustomLogAppObjData customLogAppObjData = new CustomLogAppObjData(name, occurredAt, vars);
        if (((m1257040404040404() + f856040404040404) * m1257040404040404()) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = 57;
            f8550404040404040404 = m1257040404040404();
        }
        return customLogAppObjData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomLogAppObjData)) {
            return false;
        }
        CustomLogAppObjData customLogAppObjData = (CustomLogAppObjData) other;
        if (!Intrinsics.areEqual(this.name, customLogAppObjData.name)) {
            return false;
        }
        String str = this.occurredAt;
        int i = f854040404040404;
        if (((f856040404040404 + i) * i) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = m1257040404040404();
            f8550404040404040404 = m1257040404040404();
        }
        if (!Intrinsics.areEqual(str, customLogAppObjData.occurredAt)) {
            return false;
        }
        Map<String, String> map = this.vars;
        Map<String, String> map2 = customLogAppObjData.vars;
        int i2 = f854040404040404;
        if ((i2 * (f856040404040404 + i2)) % f8530404040404040404 != 0) {
            f854040404040404 = 90;
            f8550404040404040404 = 61;
        }
        return Intrinsics.areEqual(map, map2);
    }

    @NotNull
    public final String getName() {
        String str = this.name;
        int i = f854040404040404;
        int i2 = f856040404040404;
        int i3 = f8530404040404040404;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f854040404040404 = 94;
                f856040404040404 = 0;
            }
            f854040404040404 = m1257040404040404();
            f856040404040404 = m1257040404040404();
        }
        return str;
    }

    @NotNull
    public final String getOccurredAt() {
        String str = this.occurredAt;
        int i = f854040404040404;
        if (((f856040404040404 + i) * i) % f8530404040404040404 != m12560404040404040404()) {
            f854040404040404 = 89;
            f856040404040404 = 96;
        }
        return str;
    }

    @NotNull
    public final Map<String, String> getVars() {
        int iM1257040404040404 = m1257040404040404();
        int i = f854040404040404;
        if (((f856040404040404 + i) * i) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = 37;
            f8550404040404040404 = 43;
        }
        if ((iM1257040404040404 * (m125504040404040404040404() + iM1257040404040404)) % f8530404040404040404 != 0) {
            f854040404040404 = 56;
            f8550404040404040404 = m1257040404040404();
        }
        return this.vars;
    }

    public int hashCode() {
        String str = this.name;
        int i = f854040404040404;
        if (((f856040404040404 + i) * i) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = 12;
            f8550404040404040404 = 42;
        }
        int iHashCode = ((str.hashCode() * 31) + this.occurredAt.hashCode()) * 31;
        int i2 = f854040404040404;
        if (((f856040404040404 + i2) * i2) % f8530404040404040404 != f8550404040404040404) {
            f854040404040404 = m1257040404040404();
            f8550404040404040404 = m1257040404040404();
        }
        return iHashCode + this.vars.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.name;
        int i = f854040404040404;
        if ((i * (f856040404040404 + i)) % f8530404040404040404 != 0) {
            f854040404040404 = 77;
            int iM1257040404040404 = m1257040404040404();
            f8550404040404040404 = iM1257040404040404;
            int i2 = f854040404040404;
            if (((f856040404040404 + i2) * i2) % f8530404040404040404 != iM1257040404040404) {
                f854040404040404 = 98;
                f8550404040404040404 = m1257040404040404();
            }
        }
        return "CustomLogAppObjData(name=" + str + ", occurredAt=" + this.occurredAt + ", vars=" + this.vars + ")";
    }

    public /* synthetic */ CustomLogAppObjData(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "CustomEvent" : str, str2, map);
    }
}
