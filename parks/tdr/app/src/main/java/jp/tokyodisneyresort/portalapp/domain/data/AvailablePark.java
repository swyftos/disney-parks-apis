package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0705e;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1637z1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: AvailablePark.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "Lio/realm/c0;", "", "day", "", "availableParkTypeValue", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "bn", "setDay", "(I)V", "b", "Ljava/lang/String;", "an", "setAvailableParkTypeValue", "(Ljava/lang/String;)V", "LO7/e;", "value", "Zm", "()LO7/e;", "setAvailableParkType", "(LO7/e;)V", "availableParkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AvailablePark extends AbstractC1490c0 implements InterfaceC1637z1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("day")
    private int day;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("availableParkType")
    private String availableParkTypeValue;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public AvailablePark() {
        String str = null;
        this(0, str, 3, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Bh(int i) {
        this.day = i;
    }

    /* JADX INFO: renamed from: Eh, reason: from getter */
    public String getAvailableParkTypeValue() {
        return this.availableParkTypeValue;
    }

    public void Me(String str) {
        this.availableParkTypeValue = str;
    }

    /* JADX INFO: renamed from: Yk, reason: from getter */
    public int getDay() {
        return this.day;
    }

    public EnumC0705e Zm() {
        for (EnumC0705e enumC0705e : EnumC0705e.values()) {
            if (t.a(enumC0705e.getValue(), an())) {
                return enumC0705e;
            }
        }
        return null;
    }

    public String an() {
        return getAvailableParkTypeValue();
    }

    public int bn() {
        return getDay();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailablePark)) {
            return false;
        }
        AvailablePark availablePark = (AvailablePark) other;
        return bn() == availablePark.bn() && t.a(an(), availablePark.an());
    }

    public int hashCode() {
        return (Integer.hashCode(bn()) * 31) + (an() == null ? 0 : an().hashCode());
    }

    public String toString() {
        return "AvailablePark(day=" + bn() + ", availableParkTypeValue=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AvailablePark(int i, String str, int i2, k kVar) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvailablePark(int i, String str) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Bh(i);
        Me(str);
    }
}
