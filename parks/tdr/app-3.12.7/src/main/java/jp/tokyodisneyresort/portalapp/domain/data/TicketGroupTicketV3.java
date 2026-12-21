package jp.tokyodisneyresort.portalapp.domain.data;

import L7.I0;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3589t4;
import io.realm.internal.o;
import java.util.NoSuchElementException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: TicketGroupTicketV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020(2\u0006\u0010)\u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Lio/realm/c0;", "", "encryptTicketNo", "ticketOwnershipTypeValue", "", "owner", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "In", "setTicketOwnershipTypeValue", "c", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Jn", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "LL7/I0;", "value", "Gn", "()LL7/I0;", "setOwnership", "(LL7/I0;)V", "ownership", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketGroupTicketV3 extends AbstractC3465c0 implements InterfaceC3589t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ownership")
    private String ticketOwnershipTypeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TicketInfoV7 ticketInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketGroupTicketV3() {
        this(null, null, false, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getEncryptTicketNo();
    }

    public void Gj(TicketInfoV7 ticketInfoV7) {
        this.ticketInfo = ticketInfoV7;
    }

    public I0 Gn() {
        for (I0 i10 : I0.values()) {
            if (C4448t.a(i10.getValue(), In())) {
                return i10;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public TicketInfoV7 Hn() {
        return getTicketInfo();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public String In() {
        return getTicketOwnershipTypeValue();
    }

    public void Jn(TicketInfoV7 ticketInfoV7) {
        Gj(ticketInfoV7);
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: M9, reason: from getter */
    public String getTicketOwnershipTypeValue() {
        return this.ticketOwnershipTypeValue;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketGroupTicketV3)) {
            return false;
        }
        TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) other;
        return C4448t.a(Fn(), ticketGroupTicketV3.Fn()) && C4448t.a(In(), ticketGroupTicketV3.In()) && getOwner() == ticketGroupTicketV3.getOwner() && C4448t.a(Hn(), ticketGroupTicketV3.Hn());
    }

    public boolean getOwner() {
        return getOwner();
    }

    public void h7(String str) {
        this.ticketOwnershipTypeValue = str;
    }

    public int hashCode() {
        return (((((Fn().hashCode() * 31) + In().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + (Hn() == null ? 0 : Hn().hashCode());
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: og, reason: from getter */
    public TicketInfoV7 getTicketInfo() {
        return this.ticketInfo;
    }

    public String toString() {
        return "TicketGroupTicketV3(encryptTicketNo=" + Fn() + ", ticketOwnershipTypeValue=" + In() + ", owner=" + getOwner() + ", ticketInfo=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketGroupTicketV3(String str, String str2, boolean z10, TicketInfoV7 ticketInfoV7, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "PURCHASE" : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : ticketInfoV7);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketGroupTicketV3(String encryptTicketNo, String ticketOwnershipTypeValue, boolean z10, TicketInfoV7 ticketInfoV7) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(ticketOwnershipTypeValue, "ticketOwnershipTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        c1(encryptTicketNo);
        h7(ticketOwnershipTypeValue);
        I(z10);
        Gj(ticketInfoV7);
    }
}
