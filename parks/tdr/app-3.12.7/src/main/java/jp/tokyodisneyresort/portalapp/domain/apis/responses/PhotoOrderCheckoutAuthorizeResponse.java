package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.U0;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderCheckoutAuthorizeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "Lio/realm/c0;", "", "orderNumber", "Ljava/util/Date;", "orderDateTime", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setOrderNumber", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setOrderDateTime", "(Ljava/util/Date;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderCheckoutAuthorizeResponse extends AbstractC3465c0 implements U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("orderNumber")
    private String orderNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("orderDateTime")
    private Date orderDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutAuthorizeResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A3, reason: from getter */
    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void D3(Date date) {
        this.orderDateTime = date;
    }

    /* JADX INFO: renamed from: F3, reason: from getter */
    public Date getOrderDateTime() {
        return this.orderDateTime;
    }

    public Date Fn() {
        return getOrderDateTime();
    }

    public String Gn() {
        return getOrderNumber();
    }

    public void b3(String str) {
        this.orderNumber = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderCheckoutAuthorizeResponse)) {
            return false;
        }
        PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) other;
        return C4448t.a(Gn(), photoOrderCheckoutAuthorizeResponse.Gn()) && C4448t.a(Fn(), photoOrderCheckoutAuthorizeResponse.Fn());
    }

    public int hashCode() {
        return ((Gn() == null ? 0 : Gn().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public String toString() {
        return "PhotoOrderCheckoutAuthorizeResponse(orderNumber=" + Gn() + ", orderDateTime=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderCheckoutAuthorizeResponse(String str, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutAuthorizeResponse(String str, Date date) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        b3(str);
        D3(date);
    }
}
