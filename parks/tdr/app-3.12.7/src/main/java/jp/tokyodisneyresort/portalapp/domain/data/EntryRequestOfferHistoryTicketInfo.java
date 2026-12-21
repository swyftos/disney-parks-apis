package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.U1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestOfferHistoryTicketInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0096\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u001a¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "Lio/realm/c0;", "", "ticketNo", "encryptTicketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "nickname", "qrCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "b", "Fn", "setEncryptTicketNo", "c", "De", "setTicketName", "d", "Gn", "setTicketAgeTypeValue", "e", "xk", "setAgeDivName", "f", "ej", "setNickname", "g", "O9", "setQrCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferHistoryTicketInfo extends AbstractC3465c0 implements U1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryTicketInfo() {
        this(null, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String De() {
        return getTicketName();
    }

    public String Fn() {
        return getEncryptTicketNo();
    }

    public String Gn() {
        return getTicketAgeTypeValue();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K1(String str) {
        this.ticketName = str;
    }

    public void N1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: O1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public String O9() {
        return getQrCode();
    }

    public void Q1(String str) {
        this.ticketAgeTypeValue = str;
    }

    public void U1(String str) {
        this.nickname = str;
    }

    public void Z1(String str) {
        this.qrCode = str;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public String ej() {
        return getNickname();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferHistoryTicketInfo)) {
            return false;
        }
        EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) other;
        return C4448t.a(zh(), entryRequestOfferHistoryTicketInfo.zh()) && C4448t.a(Fn(), entryRequestOfferHistoryTicketInfo.Fn()) && C4448t.a(De(), entryRequestOfferHistoryTicketInfo.De()) && C4448t.a(Gn(), entryRequestOfferHistoryTicketInfo.Gn()) && C4448t.a(xk(), entryRequestOfferHistoryTicketInfo.xk()) && C4448t.a(ej(), entryRequestOfferHistoryTicketInfo.ej()) && C4448t.a(O9(), entryRequestOfferHistoryTicketInfo.O9());
    }

    /* JADX INFO: renamed from: f2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return (((((((((((zh().hashCode() * 31) + Fn().hashCode()) * 31) + (De() == null ? 0 : De().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (xk() == null ? 0 : xk().hashCode())) * 31) + (ej() == null ? 0 : ej().hashCode())) * 31) + (O9() != null ? O9().hashCode() : 0);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    public String toString() {
        return "EntryRequestOfferHistoryTicketInfo(ticketNo=" + zh() + ", encryptTicketNo=" + Fn() + ", ticketName=" + De() + ", ticketAgeTypeValue=" + Gn() + ", ageDivName=" + xk() + ", nickname=" + ej() + ", qrCode=" + O9() + ")";
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    public String xk() {
        return getAgeDivName();
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferHistoryTicketInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryTicketInfo(String ticketNo, String encryptTicketNo, String str, String str2, String str3, String str4, String str5) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        if (this instanceof o) {
            ((o) this).jj();
        }
        H(ticketNo);
        c1(encryptTicketNo);
        K1(str);
        Q1(str2);
        N1(str3);
        U1(str4);
        Z1(str5);
    }
}
