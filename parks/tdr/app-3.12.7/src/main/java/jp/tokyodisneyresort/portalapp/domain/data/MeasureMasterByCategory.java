package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.G2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: MeasureMasterByCategory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterByCategory;", "Lio/realm/c0;", "", "measureCategoryValue", "startTime", "endTime", "", "transmissionLimit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setMeasureCategoryValue", "(Ljava/lang/String;)V", "b", "Hn", "setStartTime", "c", "Fn", "setEndTime", "d", "I", "In", "setTransmissionLimit", "(I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MeasureMasterByCategory extends AbstractC3465c0 implements G2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("measureCategory")
    private String measureCategoryValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("startTime")
    private String startTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("endTime")
    private String endTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("transmissionLimit")
    private int transmissionLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureMasterByCategory() {
        this(null, null, null, 0, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Fl, reason: from getter */
    public String getEndTime() {
        return this.endTime;
    }

    public String Fn() {
        return getEndTime();
    }

    public String Gn() {
        return getMeasureCategoryValue();
    }

    /* JADX INFO: renamed from: H7, reason: from getter */
    public String getMeasureCategoryValue() {
        return this.measureCategoryValue;
    }

    public String Hn() {
        return getStartTime();
    }

    public void Ia(int i10) {
        this.transmissionLimit = i10;
    }

    public int In() {
        return getTransmissionLimit();
    }

    public void Sk(String str) {
        this.startTime = str;
    }

    public void Zm(String str) {
        this.measureCategoryValue = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeasureMasterByCategory)) {
            return false;
        }
        MeasureMasterByCategory measureMasterByCategory = (MeasureMasterByCategory) other;
        return C4448t.a(Gn(), measureMasterByCategory.Gn()) && C4448t.a(Hn(), measureMasterByCategory.Hn()) && C4448t.a(Fn(), measureMasterByCategory.Fn()) && In() == measureMasterByCategory.In();
    }

    public int hashCode() {
        return (((((Gn().hashCode() * 31) + Hn().hashCode()) * 31) + Fn().hashCode()) * 31) + Integer.hashCode(In());
    }

    /* JADX INFO: renamed from: i8, reason: from getter */
    public int getTransmissionLimit() {
        return this.transmissionLimit;
    }

    /* JADX INFO: renamed from: if */
    public void mo1if(String str) {
        this.endTime = str;
    }

    /* JADX INFO: renamed from: ig, reason: from getter */
    public String getStartTime() {
        return this.startTime;
    }

    public String toString() {
        return "MeasureMasterByCategory(measureCategoryValue=" + Gn() + ", startTime=" + Hn() + ", endTime=" + Fn() + ", transmissionLimit=" + In() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MeasureMasterByCategory(String str, String str2, String str3, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "ENTRANCE" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? 0 : i10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureMasterByCategory(String measureCategoryValue, String startTime, String endTime, int i10) {
        C4448t.f(measureCategoryValue, "measureCategoryValue");
        C4448t.f(startTime, "startTime");
        C4448t.f(endTime, "endTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Zm(measureCategoryValue);
        Sk(startTime);
        mo1if(endTime);
        Ia(i10);
    }
}
