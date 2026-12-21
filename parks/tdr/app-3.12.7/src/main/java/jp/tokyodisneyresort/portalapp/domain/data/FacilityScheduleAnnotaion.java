package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3473d2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilityScheduleAnnotaion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FacilityScheduleAnnotaion;", "Lio/realm/c0;", "", "annotation", "", "weight", "<init>", "(Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setAnnotation", "(Ljava/lang/String;)V", "b", "J", "U9", "()J", "setWeight", "(J)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityScheduleAnnotaion extends AbstractC3465c0 implements InterfaceC3473d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("annotation")
    private String annotation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityScheduleAnnotaion() {
        this(null, 0L, 3, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getAnnotation();
    }

    /* JADX INFO: renamed from: M4, reason: from getter */
    public String getAnnotation() {
        return this.annotation;
    }

    public void U5(String str) {
        this.annotation = str;
    }

    public long U9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityScheduleAnnotaion)) {
            return false;
        }
        FacilityScheduleAnnotaion facilityScheduleAnnotaion = (FacilityScheduleAnnotaion) other;
        return C4448t.a(Fn(), facilityScheduleAnnotaion.Fn()) && U9() == facilityScheduleAnnotaion.U9();
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + Long.hashCode(U9());
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public String toString() {
        return "FacilityScheduleAnnotaion(annotation=" + Fn() + ", weight=" + U9() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityScheduleAnnotaion(String str, long j10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0L : j10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityScheduleAnnotaion(String annotation, long j10) {
        C4448t.f(annotation, "annotation");
        if (this instanceof o) {
            ((o) this).jj();
        }
        U5(annotation);
        j(j10);
    }
}
