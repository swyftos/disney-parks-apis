package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.internal.o;
import io.realm.y4;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: TicketStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0096\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketStatus;", "Lio/realm/c0;", "", "encryptTicketNo", "ticketStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "Gn", "setTicketStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketStatus extends AbstractC3465c0 implements y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ticketStatus")
    private String ticketStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketStatus() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getEncryptTicketNo();
    }

    public String Gn() {
        return getTicketStatus();
    }

    /* JADX INFO: renamed from: L5, reason: from getter */
    public String getTicketStatus() {
        return this.ticketStatus;
    }

    public void P4(String str) {
        this.ticketStatus = str;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketStatus)) {
            return false;
        }
        TicketStatus ticketStatus = (TicketStatus) other;
        return C4448t.a(Fn(), ticketStatus.Fn()) && C4448t.a(Gn(), ticketStatus.Gn());
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public String toString() {
        return "TicketStatus(encryptTicketNo=" + Fn() + ", ticketStatus=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketStatus(String str, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketStatus(String encryptTicketNo, String str) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        if (this instanceof o) {
            ((o) this).jj();
        }
        c1(encryptTicketNo);
        P4(str);
    }
}
