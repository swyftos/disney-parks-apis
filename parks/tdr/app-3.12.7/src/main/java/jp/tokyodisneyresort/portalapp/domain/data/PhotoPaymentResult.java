package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3529j3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoPaymentResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "Lio/realm/c0;", "", "status", "resultCode", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setStatus", "(Ljava/lang/String;)V", "b", "Gn", "setResultCode", "c", "Fn", "setErrorMessage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoPaymentResult extends AbstractC3465c0 implements InterfaceC3529j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("status")
    private String status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("resultCode")
    private String resultCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("errorMessage")
    private String errorMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentResult() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getErrorMessage();
    }

    public String Gn() {
        return getResultCode();
    }

    /* JADX INFO: renamed from: Hm, reason: from getter */
    public String getResultCode() {
        return this.resultCode;
    }

    public String Hn() {
        return getStatus();
    }

    public void Nb(String str) {
        this.errorMessage = str;
    }

    /* JADX INFO: renamed from: T7, reason: from getter */
    public String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: bf, reason: from getter */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPaymentResult)) {
            return false;
        }
        PhotoPaymentResult photoPaymentResult = (PhotoPaymentResult) other;
        return C4448t.a(Hn(), photoPaymentResult.Hn()) && C4448t.a(Gn(), photoPaymentResult.Gn()) && C4448t.a(Fn(), photoPaymentResult.Fn());
    }

    public int hashCode() {
        return ((((Hn() == null ? 0 : Hn().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public String toString() {
        return "PhotoPaymentResult(status=" + Hn() + ", resultCode=" + Gn() + ", errorMessage=" + Fn() + ")";
    }

    public void vb(String str) {
        this.status = str;
    }

    public void vd(String str) {
        this.resultCode = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoPaymentResult(String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPaymentResult(String str, String str2, String str3) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        vb(str);
        vd(str2);
        Nb(str3);
    }
}
