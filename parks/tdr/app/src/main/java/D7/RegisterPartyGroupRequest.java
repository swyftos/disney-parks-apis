package D7;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.V, reason: from toString */
/* JADX INFO: compiled from: RegisterPartyGroupRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0015"}, d2 = {"LD7/V;", "", "Ljava/util/Date;", "registerDate", "<init>", "(Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "getRegisterDate", "()Ljava/util/Date;", "setRegisterDate", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RegisterPartyGroupRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("registerDate")
    private Date registerDate;

    /* JADX WARN: Illegal instructions before constructor call */
    public RegisterPartyGroupRequest() {
        Date date = null;
        this(date, 1, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegisterPartyGroupRequest) && kotlin.jvm.internal.t.a(this.registerDate, ((RegisterPartyGroupRequest) other).registerDate);
    }

    public int hashCode() {
        return this.registerDate.hashCode();
    }

    public String toString() {
        return "RegisterPartyGroupRequest(registerDate=" + this.registerDate + ")";
    }

    public RegisterPartyGroupRequest(Date date) {
        kotlin.jvm.internal.t.f(date, "registerDate");
        this.registerDate = date;
    }

    public /* synthetic */ RegisterPartyGroupRequest(Date date, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new Date() : date);
    }
}
