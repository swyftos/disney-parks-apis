package com.coroutines.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/MobileRiskModelResponse;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/Models;", "(Ljava/lang/String;Lcom/inmobile/sse/models/Models;)V", "getData", "()Lcom/inmobile/sse/models/Models;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MobileRiskModelResponse {

    /* JADX INFO: renamed from: ѝ045Dѝѝ045D045Dѝ, reason: contains not printable characters */
    public static int f749045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045D045Dѝ, reason: contains not printable characters */
    public static int f750045D045D045D = 2;

    /* JADX INFO: renamed from: ѝѝѝ045D045D045Dѝ, reason: contains not printable characters */
    public static int f751045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝѝѝ045D045Dѝ, reason: contains not printable characters */
    public static int f752045D045D = 1;

    @NotNull
    private final Models data;

    @NotNull
    private final String type;

    public MobileRiskModelResponse(@NotNull String str, @NotNull Models models) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(models, "data");
        this.type = str;
        this.data = models;
    }

    public static /* synthetic */ MobileRiskModelResponse copy$default(MobileRiskModelResponse mobileRiskModelResponse, String str, Models models, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileRiskModelResponse.type;
        }
        if ((i & 2) != 0) {
            models = mobileRiskModelResponse.data;
        }
        int i2 = f752045D045D;
        if (((f749045D045D045D + i2) * i2) % f750045D045D045D != f751045D045D045D) {
            f752045D045D = 27;
            f751045D045D045D = 9;
        }
        return mobileRiskModelResponse.copy(str, models);
    }

    /* JADX INFO: renamed from: ѝ045D045D045D045D045Dѝ, reason: contains not printable characters */
    public static int m1155045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝ045D045Dѝ, reason: contains not printable characters */
    public static int m1156045D045D045D045D() {
        return 36;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045D045D045Dѝ, reason: contains not printable characters */
    public static int m1157045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045D045Dѝ, reason: contains not printable characters */
    public static int m1158045D045D045D045D() {
        return 0;
    }

    @NotNull
    public final String component1() {
        if (((m1156045D045D045D045D() + m1157045D045D045D045D()) * m1156045D045D045D045D()) % f750045D045D045D != f751045D045D045D) {
            f752045D045D = 96;
            f751045D045D045D = 92;
        }
        return this.type;
    }

    @NotNull
    public final Models component2() {
        if (((f752045D045D + m1157045D045D045D045D()) * f752045D045D) % f750045D045D045D != f751045D045D045D) {
            f752045D045D = m1156045D045D045D045D();
            f751045D045D045D = 54;
        }
        return this.data;
    }

    @NotNull
    public final MobileRiskModelResponse copy(@NotNull String type, @NotNull Models data) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, "data");
        return new MobileRiskModelResponse(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileRiskModelResponse)) {
            return false;
        }
        MobileRiskModelResponse mobileRiskModelResponse = (MobileRiskModelResponse) other;
        return Intrinsics.areEqual(this.type, mobileRiskModelResponse.type) && Intrinsics.areEqual(this.data, mobileRiskModelResponse.data);
    }

    @NotNull
    public final Models getData() {
        int i = f752045D045D;
        if ((i * (f749045D045D045D + i)) % f750045D045D045D != 0) {
            int iM1156045D045D045D045D = m1156045D045D045D045D();
            f752045D045D = iM1156045D045D045D045D;
            f751045D045D045D = 0;
            if (((f749045D045D045D + iM1156045D045D045D045D) * iM1156045D045D045D045D) % f750045D045D045D != 0) {
                f752045D045D = m1156045D045D045D045D();
                f751045D045D045D = m1156045D045D045D045D();
            }
        }
        return this.data;
    }

    @NotNull
    public final String getType() {
        int i = f752045D045D;
        if (((f749045D045D045D + i) * i) % f750045D045D045D != f751045D045D045D) {
            f752045D045D = m1156045D045D045D045D();
            f751045D045D045D = 72;
        }
        String str = this.type;
        int i2 = f752045D045D;
        if ((i2 * (f749045D045D045D + i2)) % f750045D045D045D != 0) {
            f752045D045D = m1156045D045D045D045D();
            f749045D045D045D = m1156045D045D045D045D();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        int iHashCode2 = this.data.hashCode();
        if (((f752045D045D + m1157045D045D045D045D()) * f752045D045D) % f750045D045D045D != f751045D045D045D) {
            f752045D045D = m1156045D045D045D045D();
            f751045D045D045D = 57;
        }
        return iHashCode + iHashCode2;
    }

    @NotNull
    public String toString() {
        return "MobileRiskModelResponse(type=" + this.type + ", data=" + this.data + ")";
    }
}
