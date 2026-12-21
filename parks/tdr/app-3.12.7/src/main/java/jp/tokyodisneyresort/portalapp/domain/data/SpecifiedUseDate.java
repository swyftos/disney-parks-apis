package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3475d4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: SpecifiedUseDate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SpecifiedUseDate;", "Lio/realm/c0;", "", "parkTypeValue", "Ljava/util/Date;", "useDate", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setParkTypeValue", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Gn", "()Ljava/util/Date;", "setUseDate", "(Ljava/util/Date;)V", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SpecifiedUseDate extends AbstractC3465c0 implements InterfaceC3475d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("useDate")
    private Date useDate;

    /* JADX WARN: Multi-variable type inference failed */
    public SpecifiedUseDate() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getParkTypeValue();
    }

    public Date Gn() {
        return getUseDate();
    }

    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Fn())) {
                return n10;
            }
        }
        return null;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecifiedUseDate)) {
            return false;
        }
        SpecifiedUseDate specifiedUseDate = (SpecifiedUseDate) other;
        return C4448t.a(Fn(), specifiedUseDate.Fn()) && C4448t.a(Gn(), specifiedUseDate.Gn());
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + Gn().hashCode();
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String toString() {
        return "SpecifiedUseDate(parkTypeValue=" + Fn() + ", useDate=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SpecifiedUseDate(String str, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "TDL" : str, (i10 & 2) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpecifiedUseDate(String parkTypeValue, Date useDate) {
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(useDate, "useDate");
        if (this instanceof o) {
            ((o) this).jj();
        }
        l(parkTypeValue);
        a0(useDate);
    }
}
