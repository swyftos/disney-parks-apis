package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.E0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: MobileOrderAvailableTicketResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo;", "mobileOrderAvailableInfoList", "<init>", "(Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setMobileOrderAvailableInfoList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderAvailableTicketResponse extends AbstractC3465c0 implements E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("mobileOrderAvailableInfoList")
    private W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableTicketResponse() {
        this(null, 1, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public W<MobileOrderAvailableInfo> Fn() {
        return getMobileOrderAvailableInfoList();
    }

    /* JADX INFO: renamed from: Jc, reason: from getter */
    public W getMobileOrderAvailableInfoList() {
        return this.mobileOrderAvailableInfoList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MobileOrderAvailableTicketResponse) && C4448t.a(Fn(), ((MobileOrderAvailableTicketResponse) other).Fn());
    }

    public int hashCode() {
        return Fn().hashCode();
    }

    public void n9(W w10) {
        this.mobileOrderAvailableInfoList = w10;
    }

    public String toString() {
        return "MobileOrderAvailableTicketResponse(mobileOrderAvailableInfoList=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderAvailableTicketResponse(W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableTicketResponse(W<MobileOrderAvailableInfo> mobileOrderAvailableInfoList) {
        C4448t.f(mobileOrderAvailableInfoList, "mobileOrderAvailableInfoList");
        if (this instanceof o) {
            ((o) this).jj();
        }
        n9(mobileOrderAvailableInfoList);
    }
}
