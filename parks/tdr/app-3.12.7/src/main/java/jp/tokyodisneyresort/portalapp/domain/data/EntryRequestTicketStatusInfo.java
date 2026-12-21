package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.Y1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestTicketStatusInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;", "Lio/realm/c0;", "", "encryptTicketNo", "ticketStatus", "entryRequestTicketStatusValue", "ticketMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "In", "setTicketStatus", "c", "Gn", "setEntryRequestTicketStatusValue", "d", "Hn", "setTicketMessage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestTicketStatusInfo extends AbstractC3465c0 implements Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ticketStatus")
    private String ticketStatus;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("entryRequestTicketStatus")
    private String entryRequestTicketStatusValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("ticketMessage")
    private String ticketMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestTicketStatusInfo() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Df(String str) {
        this.entryRequestTicketStatusValue = str;
    }

    public String Fn() {
        return getEncryptTicketNo();
    }

    public String Gn() {
        return getEntryRequestTicketStatusValue();
    }

    public String Hn() {
        return getTicketMessage();
    }

    public String In() {
        return getTicketStatus();
    }

    /* JADX INFO: renamed from: L5, reason: from getter */
    public String getTicketStatus() {
        return this.ticketStatus;
    }

    public void P4(String str) {
        this.ticketStatus = str;
    }

    /* JADX INFO: renamed from: Zk, reason: from getter */
    public String getTicketMessage() {
        return this.ticketMessage;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestTicketStatusInfo)) {
            return false;
        }
        EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) other;
        return C4448t.a(Fn(), entryRequestTicketStatusInfo.Fn()) && C4448t.a(In(), entryRequestTicketStatusInfo.In()) && C4448t.a(Gn(), entryRequestTicketStatusInfo.Gn()) && C4448t.a(Hn(), entryRequestTicketStatusInfo.Hn());
    }

    public int hashCode() {
        return (((((Fn().hashCode() * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public void nh(String str) {
        this.ticketMessage = str;
    }

    /* JADX INFO: renamed from: t9, reason: from getter */
    public String getEntryRequestTicketStatusValue() {
        return this.entryRequestTicketStatusValue;
    }

    public String toString() {
        return "EntryRequestTicketStatusInfo(encryptTicketNo=" + Fn() + ", ticketStatus=" + In() + ", entryRequestTicketStatusValue=" + Gn() + ", ticketMessage=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestTicketStatusInfo(String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestTicketStatusInfo(String encryptTicketNo, String str, String str2, String str3) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        if (this instanceof o) {
            ((o) this).jj();
        }
        c1(encryptTicketNo);
        P4(str);
        Df(str2);
        nh(str3);
    }
}
