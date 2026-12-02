package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.E0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: MobileOrderAvailableTicketResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo;", "mobileOrderAvailableInfoList", "<init>", "(Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setMobileOrderAvailableInfoList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderAvailableTicketResponse extends AbstractC1490c0 implements E0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("mobileOrderAvailableInfoList")
    private W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableTicketResponse() {
        W w = null;
        this(w, 1, w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public W<MobileOrderAvailableInfo> Zm() {
        return getMobileOrderAvailableInfoList();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MobileOrderAvailableTicketResponse) && t.a(Zm(), ((MobileOrderAvailableTicketResponse) other).Zm());
    }

    public int hashCode() {
        return Zm().hashCode();
    }

    public void j9(W w) {
        this.mobileOrderAvailableInfoList = w;
    }

    public String toString() {
        return "MobileOrderAvailableTicketResponse(mobileOrderAvailableInfoList=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: wc, reason: from getter */
    public W getMobileOrderAvailableInfoList() {
        return this.mobileOrderAvailableInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderAvailableTicketResponse(W w, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableTicketResponse(W<MobileOrderAvailableInfo> w) {
        t.f(w, "mobileOrderAvailableInfoList");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j9(w);
    }
}
