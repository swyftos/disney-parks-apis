package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3579s0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestOfferResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0096\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001eR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R$\u0010\f\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "Lio/realm/c0;", "", "result", "seatBlockName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "seats", "showSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "fastPass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setResult", "(Ljava/lang/String;)V", "b", "Jn", "setSeatBlockName", "c", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setSeats", "(Lio/realm/W;)V", "d", "Ln", "setShowSeatTypeValue", "e", "Ljava/lang/Integer;", "In", "()Ljava/lang/Integer;", "setSeatAmount", "(Ljava/lang/Integer;)V", "f", "Mn", "setTicketUseSeatAmount", "g", "Fn", "setAdditionalSeatAmount", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;", "setFastPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferResponseV2 extends AbstractC3465c0 implements InterfaceC3579s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("result")
    private String result;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("seatBlockName")
    private String seatBlockName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("fastPass")
    private EntryRequestOfferFastPass fastPass;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferResponseV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void C3(String str) {
        this.seatBlockName = str;
    }

    public Integer Fn() {
        return getAdditionalSeatAmount();
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    public EntryRequestOfferFastPass Gn() {
        return getFastPass();
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public String getSeatBlockName() {
        return this.seatBlockName;
    }

    public String Hn() {
        return getResult();
    }

    public Integer In() {
        return getSeatAmount();
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public String Jn() {
        return getSeatBlockName();
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public W<RealmString> Kn() {
        return getSeats();
    }

    public String Ln() {
        return getShowSeatTypeValue();
    }

    public Integer Mn() {
        return getTicketUseSeatAmount();
    }

    public void Qm(EntryRequestOfferFastPass entryRequestOfferFastPass) {
        this.fastPass = entryRequestOfferFastPass;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferResponseV2)) {
            return false;
        }
        EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) other;
        return C4448t.a(Hn(), entryRequestOfferResponseV2.Hn()) && C4448t.a(Jn(), entryRequestOfferResponseV2.Jn()) && C4448t.a(Kn(), entryRequestOfferResponseV2.Kn()) && C4448t.a(Ln(), entryRequestOfferResponseV2.Ln()) && C4448t.a(In(), entryRequestOfferResponseV2.In()) && C4448t.a(Mn(), entryRequestOfferResponseV2.Mn()) && C4448t.a(Fn(), entryRequestOfferResponseV2.Fn()) && C4448t.a(Gn(), entryRequestOfferResponseV2.Gn());
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    public int hashCode() {
        return ((((((((((((((Hn() == null ? 0 : Hn().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Kn().hashCode()) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    public void j3(String str) {
        this.result = str;
    }

    public String toString() {
        return "EntryRequestOfferResponseV2(result=" + Hn() + ", seatBlockName=" + Jn() + ", seats=" + Kn() + ", showSeatTypeValue=" + Ln() + ", seatAmount=" + In() + ", ticketUseSeatAmount=" + Mn() + ", additionalSeatAmount=" + Fn() + ", fastPass=" + Gn() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    public void v3(W w10) {
        this.seats = w10;
    }

    /* JADX INFO: renamed from: wn, reason: from getter */
    public EntryRequestOfferFastPass getFastPass() {
        return this.fastPass;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferResponseV2(String str, String str2, W w10, String str3, Integer num, Integer num2, Integer num3, EntryRequestOfferFastPass entryRequestOfferFastPass, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? new W() : w10, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : num2, (i10 & 64) != 0 ? null : num3, (i10 & 128) != 0 ? null : entryRequestOfferFastPass);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferResponseV2(String str, String str2, W<RealmString> seats, String str3, Integer num, Integer num2, Integer num3, EntryRequestOfferFastPass entryRequestOfferFastPass) {
        C4448t.f(seats, "seats");
        if (this instanceof o) {
            ((o) this).jj();
        }
        j3(str);
        C3(str2);
        v3(seats);
        K2(str3);
        g3(num);
        u3(num2);
        G3(num3);
        Qm(entryRequestOfferFastPass);
    }
}
