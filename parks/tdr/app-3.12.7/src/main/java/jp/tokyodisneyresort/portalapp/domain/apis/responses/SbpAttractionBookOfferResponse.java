package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3490g1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: SbpAttractionBookOfferResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0096\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standard", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "ticketsSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "setStandard", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;)V", "b", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setTicketsSelectionTime", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SbpAttractionBookOfferResponse extends AbstractC3465c0 implements InterfaceC3490g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("standard")
    private FastPassStandardV2 standard;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ticketsSelectionTime")
    private W<SbpAttractionSelectionTime> ticketsSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionBookOfferResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: B1, reason: from getter */
    public W getTicketsSelectionTime() {
        return this.ticketsSelectionTime;
    }

    public FastPassStandardV2 Fn() {
        return getStandard();
    }

    public W<SbpAttractionSelectionTime> Gn() {
        return getTicketsSelectionTime();
    }

    /* JADX INFO: renamed from: U3, reason: from getter */
    public FastPassStandardV2 getStandard() {
        return this.standard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpAttractionBookOfferResponse)) {
            return false;
        }
        SbpAttractionBookOfferResponse sbpAttractionBookOfferResponse = (SbpAttractionBookOfferResponse) other;
        return C4448t.a(Fn(), sbpAttractionBookOfferResponse.Fn()) && C4448t.a(Gn(), sbpAttractionBookOfferResponse.Gn());
    }

    public int hashCode() {
        return ((Fn() == null ? 0 : Fn().hashCode()) * 31) + Gn().hashCode();
    }

    public void p3(FastPassStandardV2 fastPassStandardV2) {
        this.standard = fastPassStandardV2;
    }

    public String toString() {
        return "SbpAttractionBookOfferResponse(standard=" + Fn() + ", ticketsSelectionTime=" + Gn() + ")";
    }

    public void w1(W w10) {
        this.ticketsSelectionTime = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SbpAttractionBookOfferResponse(FastPassStandardV2 fastPassStandardV2, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : fastPassStandardV2, (i10 & 2) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionBookOfferResponse(FastPassStandardV2 fastPassStandardV2, W<SbpAttractionSelectionTime> ticketsSelectionTime) {
        C4448t.f(ticketsSelectionTime, "ticketsSelectionTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        p3(fastPassStandardV2);
        w1(ticketsSelectionTime);
    }
}
