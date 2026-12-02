package jp.tokyodisneyresort.portalapp.domain.data;

import O7.I0;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1585o4;
import io.realm.internal.o;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: TicketGroupTicketV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020(2\u0006\u0010)\u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Lio/realm/c0;", "", "encryptTicketNo", "ticketOwnershipTypeValue", "", "owner", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "cn", "setTicketOwnershipTypeValue", "c", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "dn", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "LO7/I0;", "value", "an", "()LO7/I0;", "setOwnership", "(LO7/I0;)V", "ownership", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketGroupTicketV3 extends AbstractC1490c0 implements InterfaceC1585o4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("ownership")
    private String ticketOwnershipTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private TicketInfoV7 ticketInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketGroupTicketV3() {
        this(null, null, false, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: F9, reason: from getter */
    public String getTicketOwnershipTypeValue() {
        return this.ticketOwnershipTypeValue;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: Xf, reason: from getter */
    public TicketInfoV7 getTicketInfo() {
        return this.ticketInfo;
    }

    public String Zm() {
        return getEncryptTicketNo();
    }

    public I0 an() {
        for (I0 i0 : I0.values()) {
            if (t.a(i0.getValue(), cn())) {
                return i0;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public TicketInfoV7 bn() {
        return getTicketInfo();
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public String cn() {
        return getTicketOwnershipTypeValue();
    }

    public void dn(TicketInfoV7 ticketInfoV7) {
        gj(ticketInfoV7);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketGroupTicketV3)) {
            return false;
        }
        TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) other;
        return t.a(Zm(), ticketGroupTicketV3.Zm()) && t.a(cn(), ticketGroupTicketV3.cn()) && getOwner() == ticketGroupTicketV3.getOwner() && t.a(bn(), ticketGroupTicketV3.bn());
    }

    public void g7(String str) {
        this.ticketOwnershipTypeValue = str;
    }

    public boolean getOwner() {
        return getOwner();
    }

    public void gj(TicketInfoV7 ticketInfoV7) {
        this.ticketInfo = ticketInfoV7;
    }

    public int hashCode() {
        return (((((Zm().hashCode() * 31) + cn().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + (bn() == null ? 0 : bn().hashCode());
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public String toString() {
        return "TicketGroupTicketV3(encryptTicketNo=" + Zm() + ", ticketOwnershipTypeValue=" + cn() + ", owner=" + getOwner() + ", ticketInfo=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketGroupTicketV3(String str, String str2, boolean z, TicketInfoV7 ticketInfoV7, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "PURCHASE" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : ticketInfoV7);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketGroupTicketV3(String str, String str2, boolean z, TicketInfoV7 ticketInfoV7) {
        t.f(str, "encryptTicketNo");
        t.f(str2, "ticketOwnershipTypeValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        c1(str);
        g7(str2);
        I(z);
        gj(ticketInfoV7);
    }
}
