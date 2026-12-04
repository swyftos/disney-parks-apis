package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.X1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestTicketStatusInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;", "Lio/realm/c0;", "", "encryptTicketNo", "ticketStatus", "entryRequestTicketStatusValue", "ticketMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "cn", "setTicketStatus", "c", "an", "setEntryRequestTicketStatusValue", "d", "bn", "setTicketMessage", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestTicketStatusInfo extends AbstractC1490c0 implements X1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("ticketStatus")
    private String ticketStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("entryRequestTicketStatus")
    private String entryRequestTicketStatusValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("ticketMessage")
    private String ticketMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestTicketStatusInfo() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: L5, reason: from getter */
    public String getTicketStatus() {
        return this.ticketStatus;
    }

    public void P4(String str) {
        this.ticketStatus = str;
    }

    public void Ug(String str) {
        this.ticketMessage = str;
    }

    public String Zm() {
        return getEncryptTicketNo();
    }

    public String an() {
        return getEntryRequestTicketStatusValue();
    }

    public String bn() {
        return getTicketMessage();
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public String cn() {
        return getTicketStatus();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestTicketStatusInfo)) {
            return false;
        }
        EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) other;
        return t.a(Zm(), entryRequestTicketStatusInfo.Zm()) && t.a(cn(), entryRequestTicketStatusInfo.cn()) && t.a(an(), entryRequestTicketStatusInfo.an()) && t.a(bn(), entryRequestTicketStatusInfo.bn());
    }

    public int hashCode() {
        return (((((Zm().hashCode() * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public void nf(String str) {
        this.entryRequestTicketStatusValue = str;
    }

    /* JADX INFO: renamed from: p9, reason: from getter */
    public String getEntryRequestTicketStatusValue() {
        return this.entryRequestTicketStatusValue;
    }

    public String toString() {
        return "EntryRequestTicketStatusInfo(encryptTicketNo=" + Zm() + ", ticketStatus=" + cn() + ", entryRequestTicketStatusValue=" + an() + ", ticketMessage=" + bn() + ")";
    }

    /* JADX INFO: renamed from: yk, reason: from getter */
    public String getTicketMessage() {
        return this.ticketMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestTicketStatusInfo(String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestTicketStatusInfo(String str, String str2, String str3, String str4) {
        t.f(str, "encryptTicketNo");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        c1(str);
        P4(str2);
        nf(str3);
        Ug(str4);
    }
}
