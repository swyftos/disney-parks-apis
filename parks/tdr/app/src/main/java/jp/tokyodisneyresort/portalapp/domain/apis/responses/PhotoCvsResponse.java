package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.O0;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoCvsResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "Lio/realm/c0;", "", "receiptNumber", "haraikomiUrl", "Ljava/util/Date;", "payLimit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setReceiptNumber", "(Ljava/lang/String;)V", "b", "Zm", "setHaraikomiUrl", "c", "Ljava/util/Date;", "an", "()Ljava/util/Date;", "setPayLimit", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoCvsResponse extends AbstractC1490c0 implements O0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("receiptNumber")
    private String receiptNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("haraikomiUrl")
    private String haraikomiUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("payLimit")
    private Date payLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCvsResponse() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Af, reason: from getter */
    public String getHaraikomiUrl() {
        return this.haraikomiUrl;
    }

    public void Fb(String str) {
        this.haraikomiUrl = str;
    }

    public void Zj(String str) {
        this.receiptNumber = str;
    }

    public String Zm() {
        return getHaraikomiUrl();
    }

    public Date an() {
        return getPayLimit();
    }

    public String bn() {
        return getReceiptNumber();
    }

    /* JADX INFO: renamed from: ea, reason: from getter */
    public String getReceiptNumber() {
        return this.receiptNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCvsResponse)) {
            return false;
        }
        PhotoCvsResponse photoCvsResponse = (PhotoCvsResponse) other;
        return t.a(bn(), photoCvsResponse.bn()) && t.a(Zm(), photoCvsResponse.Zm()) && t.a(an(), photoCvsResponse.an());
    }

    public int hashCode() {
        return ((((bn() == null ? 0 : bn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void l5(Date date) {
        this.payLimit = date;
    }

    public String toString() {
        return "PhotoCvsResponse(receiptNumber=" + bn() + ", haraikomiUrl=" + Zm() + ", payLimit=" + an() + ")";
    }

    /* JADX INFO: renamed from: y4, reason: from getter */
    public Date getPayLimit() {
        return this.payLimit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoCvsResponse(String str, String str2, Date date, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCvsResponse(String str, String str2, Date date) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Zj(str);
        Fb(str2);
        l5(date);
    }
}
