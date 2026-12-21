package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1437e;
import io.realm.A1;
import io.realm.AbstractC3465c0;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: AvailablePark.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "Lio/realm/c0;", "", "day", "", "availableParkTypeValue", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Hn", "setDay", "(I)V", "b", "Ljava/lang/String;", "Gn", "setAvailableParkTypeValue", "(Ljava/lang/String;)V", "LL7/e;", "value", "Fn", "()LL7/e;", "setAvailableParkType", "(LL7/e;)V", "availableParkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AvailablePark extends AbstractC3465c0 implements A1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("day")
    private int day;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("availableParkType")
    private String availableParkTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public AvailablePark() {
        this(0, null, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Al, reason: from getter */
    public int getDay() {
        return this.day;
    }

    public EnumC1437e Fn() {
        for (EnumC1437e enumC1437e : EnumC1437e.values()) {
            if (C4448t.a(enumC1437e.getValue(), Gn())) {
                return enumC1437e;
            }
        }
        return null;
    }

    public String Gn() {
        return getAvailableParkTypeValue();
    }

    public int Hn() {
        return getDay();
    }

    public void Xh(int i10) {
        this.day = i10;
    }

    /* JADX INFO: renamed from: ai, reason: from getter */
    public String getAvailableParkTypeValue() {
        return this.availableParkTypeValue;
    }

    public void cf(String str) {
        this.availableParkTypeValue = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailablePark)) {
            return false;
        }
        AvailablePark availablePark = (AvailablePark) other;
        return Hn() == availablePark.Hn() && C4448t.a(Gn(), availablePark.Gn());
    }

    public int hashCode() {
        return (Integer.hashCode(Hn()) * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    public String toString() {
        return "AvailablePark(day=" + Hn() + ", availableParkTypeValue=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AvailablePark(int i10, String str, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvailablePark(int i10, String str) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        Xh(i10);
        cf(str);
    }
}
