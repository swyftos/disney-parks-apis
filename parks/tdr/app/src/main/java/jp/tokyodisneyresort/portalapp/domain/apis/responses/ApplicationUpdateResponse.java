package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1587p0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import p050r6.c;

/* JADX INFO: compiled from: ApplicationUpdateResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0096\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationUpdateResponse;", "Lio/realm/c0;", "", "latest", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Zm", "()Z", "setLatest", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ApplicationUpdateResponse extends AbstractC1490c0 implements InterfaceC1587p0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("latest")
    private boolean latest;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationUpdateResponse() {
        this(false, 1, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public boolean Zm() {
        return getLatest();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ApplicationUpdateResponse) && Zm() == ((ApplicationUpdateResponse) other).Zm();
    }

    public int hashCode() {
        return Boolean.hashCode(Zm());
    }

    public String toString() {
        return "ApplicationUpdateResponse(latest=" + Zm() + ")";
    }

    public void v8(boolean z) {
        this.latest = z;
    }

    /* JADX INFO: renamed from: xb, reason: from getter */
    public boolean getLatest() {
        return this.latest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ApplicationUpdateResponse(boolean z, int i, k kVar) {
        this((i & 1) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationUpdateResponse(boolean z) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        v8(z);
    }
}
