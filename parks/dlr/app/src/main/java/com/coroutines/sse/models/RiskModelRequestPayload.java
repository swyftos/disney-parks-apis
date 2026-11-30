package com.coroutines.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/models/RiskModelRequestPayload;", "Lcom/inmobile/sse/models/IAppObjectData;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "models", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RiskModelRequestPayload implements IAppObjectData {

    /* JADX INFO: renamed from: ѳ04730473ѳ047304730473, reason: contains not printable characters */
    public static int f79704730473047304730473 = 1;

    /* JADX INFO: renamed from: ѳ0473ѳѳ047304730473, reason: contains not printable characters */
    public static int f7980473047304730473 = 70;

    /* JADX INFO: renamed from: ѳѳ04730473047304730473, reason: contains not printable characters */
    public static int f79904730473047304730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳ047304730473, reason: contains not printable characters */
    public static int f8000473047304730473;

    @NotNull
    private final List<Integer> models;

    @Nullable
    private String type;

    public RiskModelRequestPayload(@Nullable String str, @NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "models");
        this.type = str;
        this.models = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiskModelRequestPayload copy$default(RiskModelRequestPayload riskModelRequestPayload, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riskModelRequestPayload.getType();
        }
        if ((i & 2) != 0) {
            list = riskModelRequestPayload.models;
            int i2 = f7980473047304730473;
            if ((i2 * (f79704730473047304730473 + i2)) % f79904730473047304730473 != 0) {
                f7980473047304730473 = m120404730473047304730473();
                f8000473047304730473 = 16;
            }
        }
        RiskModelRequestPayload riskModelRequestPayloadCopy = riskModelRequestPayload.copy(str, list);
        int i3 = f7980473047304730473;
        if (((f79704730473047304730473 + i3) * i3) % f79904730473047304730473 != m12020440()) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = m120404730473047304730473();
        }
        return riskModelRequestPayloadCopy;
    }

    /* JADX INFO: renamed from: р0440ррррр, reason: contains not printable characters */
    public static int m12020440() {
        return 0;
    }

    /* JADX INFO: renamed from: рр0440рррр, reason: contains not printable characters */
    public static int m12030440() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳ0473ѳ0473047304730473, reason: contains not printable characters */
    public static int m120404730473047304730473() {
        return 46;
    }

    /* JADX INFO: renamed from: ѳѳѳ0473047304730473, reason: contains not printable characters */
    public static int m12050473047304730473() {
        return 2;
    }

    @Nullable
    public final String component1() {
        int i = f7980473047304730473;
        if (((f79704730473047304730473 + i) * i) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = 86;
            f8000473047304730473 = 38;
        }
        int i2 = f7980473047304730473;
        if ((i2 * (m12030440() + i2)) % f79904730473047304730473 != 0) {
            f7980473047304730473 = 66;
            f8000473047304730473 = m120404730473047304730473();
        }
        return getType();
    }

    @NotNull
    public final List<Integer> component2() {
        List<Integer> list = this.models;
        if (((m120404730473047304730473() + f79704730473047304730473) * m120404730473047304730473()) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = 49;
            int iM120404730473047304730473 = m120404730473047304730473();
            f8000473047304730473 = iM120404730473047304730473;
            int i = f7980473047304730473;
            if (((f79704730473047304730473 + i) * i) % f79904730473047304730473 != iM120404730473047304730473) {
                f7980473047304730473 = 56;
                f8000473047304730473 = 8;
            }
        }
        return list;
    }

    @NotNull
    public final RiskModelRequestPayload copy(@Nullable String type, @NotNull List<Integer> models) {
        int i = f7980473047304730473;
        if ((i * (f79704730473047304730473 + i)) % f79904730473047304730473 != 0) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = 95;
        }
        Intrinsics.checkNotNullParameter(models, "models");
        int i2 = f7980473047304730473;
        if ((i2 * (f79704730473047304730473 + i2)) % f79904730473047304730473 != 0) {
            f7980473047304730473 = 41;
            f8000473047304730473 = m120404730473047304730473();
        }
        return new RiskModelRequestPayload(type, models);
    }

    public boolean equals(@Nullable Object other) {
        int i = f7980473047304730473;
        if ((i * (f79704730473047304730473 + i)) % f79904730473047304730473 != 0) {
            f7980473047304730473 = 65;
            f8000473047304730473 = m120404730473047304730473();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskModelRequestPayload)) {
            return false;
        }
        RiskModelRequestPayload riskModelRequestPayload = (RiskModelRequestPayload) other;
        int i2 = f7980473047304730473;
        if (((f79704730473047304730473 + i2) * i2) % m12050473047304730473() != f8000473047304730473) {
            f7980473047304730473 = 70;
            f8000473047304730473 = 93;
        }
        return Intrinsics.areEqual(getType(), riskModelRequestPayload.getType()) && Intrinsics.areEqual(this.models, riskModelRequestPayload.models);
    }

    @NotNull
    public final List<Integer> getModels() {
        int i = f7980473047304730473;
        int i2 = f79704730473047304730473 + i;
        if (((m12030440() + i) * f7980473047304730473) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = 97;
            f8000473047304730473 = m120404730473047304730473();
        }
        if ((i2 * i) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = 40;
            f8000473047304730473 = m120404730473047304730473();
        }
        return this.models;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    @Nullable
    public String getType() {
        int i = f7980473047304730473;
        if (((f79704730473047304730473 + i) * i) % m12050473047304730473() != f8000473047304730473) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = 53;
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        if (getType() == null) {
            int i = f7980473047304730473;
            if (((f79704730473047304730473 + i) * i) % m12050473047304730473() != f8000473047304730473) {
                f7980473047304730473 = m120404730473047304730473();
                f8000473047304730473 = m120404730473047304730473();
            }
            iHashCode = 0;
        } else {
            iHashCode = getType().hashCode();
        }
        int i2 = iHashCode * 31;
        int i3 = f7980473047304730473;
        if (((f79704730473047304730473 + i3) * i3) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = m120404730473047304730473();
        }
        return i2 + this.models.hashCode();
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    public void setType(@Nullable String str) {
        if (((m120404730473047304730473() + f79704730473047304730473) * m120404730473047304730473()) % f79904730473047304730473 != m12020440()) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = m120404730473047304730473();
        }
        int i = f7980473047304730473;
        if (((f79704730473047304730473 + i) * i) % f79904730473047304730473 != f8000473047304730473) {
            f7980473047304730473 = m120404730473047304730473();
            f8000473047304730473 = m120404730473047304730473();
        }
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "RiskModelRequestPayload(type=" + getType() + ", models=" + this.models + ")";
    }
}
