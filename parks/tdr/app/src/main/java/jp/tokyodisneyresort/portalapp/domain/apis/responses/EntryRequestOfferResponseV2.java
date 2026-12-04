package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1601s0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestOfferResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0096\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001eR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R$\u0010\f\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "Lio/realm/c0;", "", "result", "seatBlockName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "seats", "showSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "fastPass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setResult", "(Ljava/lang/String;)V", "b", "dn", "setSeatBlockName", "c", "Lio/realm/W;", "en", "()Lio/realm/W;", "setSeats", "(Lio/realm/W;)V", "d", "fn", "setShowSeatTypeValue", "e", "Ljava/lang/Integer;", "cn", "()Ljava/lang/Integer;", "setSeatAmount", "(Ljava/lang/Integer;)V", "f", "gn", "setTicketUseSeatAmount", "g", "Zm", "setAdditionalSeatAmount", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "setFastPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferResponseV2 extends AbstractC1490c0 implements InterfaceC1601s0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("result")
    private String result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("seatBlockName")
    private String seatBlockName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("fastPass")
    private EntryRequestOfferFastPass fastPass;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferResponseV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void C3(String str) {
        this.seatBlockName = str;
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public String getSeatBlockName() {
        return this.seatBlockName;
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    /* JADX INFO: renamed from: Qm, reason: from getter */
    public EntryRequestOfferFastPass getFastPass() {
        return this.fastPass;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    public Integer Zm() {
        return getAdditionalSeatAmount();
    }

    public EntryRequestOfferFastPass an() {
        return getFastPass();
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    public String bn() {
        return getResult();
    }

    public Integer cn() {
        return getSeatAmount();
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public String getResult() {
        return this.result;
    }

    public String dn() {
        return getSeatBlockName();
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public W<RealmString> en() {
        return getSeats();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferResponseV2)) {
            return false;
        }
        EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) other;
        return t.a(bn(), entryRequestOfferResponseV2.bn()) && t.a(dn(), entryRequestOfferResponseV2.dn()) && t.a(en(), entryRequestOfferResponseV2.en()) && t.a(fn(), entryRequestOfferResponseV2.fn()) && t.a(cn(), entryRequestOfferResponseV2.cn()) && t.a(gn(), entryRequestOfferResponseV2.gn()) && t.a(Zm(), entryRequestOfferResponseV2.Zm()) && t.a(an(), entryRequestOfferResponseV2.an());
    }

    public String fn() {
        return getShowSeatTypeValue();
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    public Integer gn() {
        return getTicketUseSeatAmount();
    }

    public int hashCode() {
        return ((((((((((((((bn() == null ? 0 : bn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + en().hashCode()) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void j3(String str) {
        this.result = str;
    }

    public void mm(EntryRequestOfferFastPass entryRequestOfferFastPass) {
        this.fastPass = entryRequestOfferFastPass;
    }

    public String toString() {
        return "EntryRequestOfferResponseV2(result=" + bn() + ", seatBlockName=" + dn() + ", seats=" + en() + ", showSeatTypeValue=" + fn() + ", seatAmount=" + cn() + ", ticketUseSeatAmount=" + gn() + ", additionalSeatAmount=" + Zm() + ", fastPass=" + an() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    public void v3(W w) {
        this.seats = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferResponseV2(String str, String str2, W w, String str3, Integer num, Integer num2, Integer num3, EntryRequestOfferFastPass entryRequestOfferFastPass, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new W() : w, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : entryRequestOfferFastPass);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferResponseV2(String str, String str2, W<RealmString> w, String str3, Integer num, Integer num2, Integer num3, EntryRequestOfferFastPass entryRequestOfferFastPass) {
        t.f(w, "seats");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j3(str);
        C3(str2);
        v3(w);
        K2(str3);
        g3(num);
        u3(num2);
        G3(num3);
        mm(entryRequestOfferFastPass);
    }
}
