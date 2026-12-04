package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.C2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: MeasureMasterByCategory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterByCategory;", "Lio/realm/c0;", "", "measureCategoryValue", "startTime", "endTime", "", "transmissionLimit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setMeasureCategoryValue", "(Ljava/lang/String;)V", "b", "bn", "setStartTime", "c", "Zm", "setEndTime", "d", "I", "cn", "setTransmissionLimit", "(I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MeasureMasterByCategory extends AbstractC1490c0 implements C2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("measureCategory")
    private String measureCategoryValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("startTime")
    private String startTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("endTime")
    private String endTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("transmissionLimit")
    private int transmissionLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureMasterByCategory() {
        this(null, null, null, 0, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: F7, reason: from getter */
    public String getMeasureCategoryValue() {
        return this.measureCategoryValue;
    }

    /* JADX INFO: renamed from: Rf, reason: from getter */
    public String getStartTime() {
        return this.startTime;
    }

    public void Se(String str) {
        this.endTime = str;
    }

    public String Zm() {
        return getEndTime();
    }

    public String an() {
        return getMeasureCategoryValue();
    }

    public String bn() {
        return getStartTime();
    }

    public int cn() {
        return getTransmissionLimit();
    }

    /* JADX INFO: renamed from: dl, reason: from getter */
    public String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: e8, reason: from getter */
    public int getTransmissionLimit() {
        return this.transmissionLimit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeasureMasterByCategory)) {
            return false;
        }
        MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) other;
        return t.a(an(), measureMasterByCategory.an()) && t.a(bn(), measureMasterByCategory.bn()) && t.a(Zm(), measureMasterByCategory.Zm()) && cn() == measureMasterByCategory.cn();
    }

    public int hashCode() {
        return (((((an().hashCode() * 31) + bn().hashCode()) * 31) + Zm().hashCode()) * 31) + Integer.hashCode(cn());
    }

    public void sk(String str) {
        this.startTime = str;
    }

    public String toString() {
        return "MeasureMasterByCategory(measureCategoryValue=" + an() + ", startTime=" + bn() + ", endTime=" + Zm() + ", transmissionLimit=" + cn() + ")";
    }

    public void vm(String str) {
        this.measureCategoryValue = str;
    }

    public void za(int i) {
        this.transmissionLimit = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MeasureMasterByCategory(String str, String str2, String str3, int i, int i2, k kVar) {
        this((i2 & 1) != 0 ? "ENTRANCE" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureMasterByCategory(String str, String str2, String str3, int i) {
        t.f(str, "measureCategoryValue");
        t.f(str2, "startTime");
        t.f(str3, "endTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        vm(str);
        sk(str2);
        Se(str3);
        za(i);
    }
}
