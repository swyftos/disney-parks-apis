package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.T1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestOfferHistoryTicketInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0096\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u001a¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "Lio/realm/c0;", "", "ticketNo", "encryptTicketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "nickname", "qrCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "setTicketNo", "(Ljava/lang/String;)V", "b", "Zm", "setEncryptTicketNo", "c", "oe", "setTicketName", "d", "an", "setTicketAgeTypeValue", "e", "Xj", "setAgeDivName", "f", "Gi", "setNickname", "g", "H9", "setQrCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferHistoryTicketInfo extends AbstractC1490c0 implements T1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryTicketInfo() {
        this(null, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public String Gi() {
        return getNickname();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public String H9() {
        return getQrCode();
    }

    public void I1(String str) {
        this.ticketName = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void L1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public void O1(String str) {
        this.ticketAgeTypeValue = str;
    }

    public void S1(String str) {
        this.nickname = str;
    }

    public String Xj() {
        return getAgeDivName();
    }

    public void Y1(String str) {
        this.qrCode = str;
    }

    public String Zm() {
        return getEncryptTicketNo();
    }

    public String an() {
        return getTicketAgeTypeValue();
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    /* JADX INFO: renamed from: e2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public String eh() {
        return getTicketNo();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferHistoryTicketInfo)) {
            return false;
        }
        EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) other;
        return t.a(eh(), entryRequestOfferHistoryTicketInfo.eh()) && t.a(Zm(), entryRequestOfferHistoryTicketInfo.Zm()) && t.a(oe(), entryRequestOfferHistoryTicketInfo.oe()) && t.a(an(), entryRequestOfferHistoryTicketInfo.an()) && t.a(Xj(), entryRequestOfferHistoryTicketInfo.Xj()) && t.a(Gi(), entryRequestOfferHistoryTicketInfo.Gi()) && t.a(H9(), entryRequestOfferHistoryTicketInfo.H9());
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return (((((((((((eh().hashCode() * 31) + Zm().hashCode()) * 31) + (oe() == null ? 0 : oe().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Xj() == null ? 0 : Xj().hashCode())) * 31) + (Gi() == null ? 0 : Gi().hashCode())) * 31) + (H9() != null ? H9().hashCode() : 0);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    public String oe() {
        return getTicketName();
    }

    public String toString() {
        return "EntryRequestOfferHistoryTicketInfo(ticketNo=" + eh() + ", encryptTicketNo=" + Zm() + ", ticketName=" + oe() + ", ticketAgeTypeValue=" + an() + ", ageDivName=" + Xj() + ", nickname=" + Gi() + ", qrCode=" + H9() + ")";
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferHistoryTicketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryTicketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        t.f(str, "ticketNo");
        t.f(str2, "encryptTicketNo");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        H(str);
        c1(str2);
        I1(str3);
        O1(str4);
        L1(str5);
        S1(str6);
        Y1(str7);
    }
}
