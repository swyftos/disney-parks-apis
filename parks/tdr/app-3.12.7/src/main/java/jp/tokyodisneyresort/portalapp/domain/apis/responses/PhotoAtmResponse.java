package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.N0;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoAtmResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "Lio/realm/c0;", "", "shunoKikanNumber", "customerNumber", "confirmNumber", "Ljava/util/Date;", "payLimit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setShunoKikanNumber", "(Ljava/lang/String;)V", "b", "Gn", "setCustomerNumber", "c", "Fn", "setConfirmNumber", "d", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setPayLimit", "(Ljava/util/Date;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoAtmResponse extends AbstractC3465c0 implements N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("shunoKikanNumber")
    private String shunoKikanNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("customerNumber")
    private String customerNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("confirmNumber")
    private String confirmNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("payLimit")
    private Date payLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAtmResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getConfirmNumber();
    }

    public String Gn() {
        return getCustomerNumber();
    }

    public Date Hn() {
        return getPayLimit();
    }

    public void Ih(String str) {
        this.confirmNumber = str;
    }

    public String In() {
        return getShunoKikanNumber();
    }

    /* JADX INFO: renamed from: Kk, reason: from getter */
    public String getCustomerNumber() {
        return this.customerNumber;
    }

    /* JADX INFO: renamed from: Xa, reason: from getter */
    public String getConfirmNumber() {
        return this.confirmNumber;
    }

    public void dc(String str) {
        this.customerNumber = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAtmResponse)) {
            return false;
        }
        PhotoAtmResponse photoAtmResponse = (PhotoAtmResponse) other;
        return C4448t.a(In(), photoAtmResponse.In()) && C4448t.a(Gn(), photoAtmResponse.Gn()) && C4448t.a(Fn(), photoAtmResponse.Fn()) && C4448t.a(Hn(), photoAtmResponse.Hn());
    }

    /* JADX INFO: renamed from: h9, reason: from getter */
    public String getShunoKikanNumber() {
        return this.shunoKikanNumber;
    }

    public int hashCode() {
        return ((((((In() == null ? 0 : In().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    public void l5(Date date) {
        this.payLimit = date;
    }

    public String toString() {
        return "PhotoAtmResponse(shunoKikanNumber=" + In() + ", customerNumber=" + Gn() + ", confirmNumber=" + Fn() + ", payLimit=" + Hn() + ")";
    }

    public void wg(String str) {
        this.shunoKikanNumber = str;
    }

    /* JADX INFO: renamed from: y4, reason: from getter */
    public Date getPayLimit() {
        return this.payLimit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoAtmResponse(String str, String str2, String str3, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAtmResponse(String str, String str2, String str3, Date date) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        wg(str);
        dc(str2);
        Ih(str3);
        l5(date);
    }
}
