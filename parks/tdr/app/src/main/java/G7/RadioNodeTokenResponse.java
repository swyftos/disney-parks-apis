package G7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.H, reason: from toString */
/* JADX INFO: compiled from: RadioNodeTokenResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"LG7/H;", "", "", "", "bleIdentifiers", "", "expirationTTL", "", "guestOptInPreference", "<init>", "(Ljava/util/List;JZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "setBleIdentifiers", "(Ljava/util/List;)V", "b", "J", "()J", "setExpirationTTL", "(J)V", "c", "Z", "()Z", "setGuestOptInPreference", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RadioNodeTokenResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("bleIdentifiers")
    private List<String> bleIdentifiers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("expirationTTL")
    private long expirationTTL;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("guestOptInPreference")
    private boolean guestOptInPreference;

    public RadioNodeTokenResponse() {
        this(null, 0L, false, 7, null);
    }

    public final List<String> a() {
        return this.bleIdentifiers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getExpirationTTL() {
        return this.expirationTTL;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getGuestOptInPreference() {
        return this.guestOptInPreference;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioNodeTokenResponse)) {
            return false;
        }
        RadioNodeTokenResponse radioNodeTokenResponse = (RadioNodeTokenResponse) other;
        return kotlin.jvm.internal.t.a(this.bleIdentifiers, radioNodeTokenResponse.bleIdentifiers) && this.expirationTTL == radioNodeTokenResponse.expirationTTL && this.guestOptInPreference == radioNodeTokenResponse.guestOptInPreference;
    }

    public int hashCode() {
        return (((this.bleIdentifiers.hashCode() * 31) + Long.hashCode(this.expirationTTL)) * 31) + Boolean.hashCode(this.guestOptInPreference);
    }

    public String toString() {
        return "RadioNodeTokenResponse(bleIdentifiers=" + this.bleIdentifiers + ", expirationTTL=" + this.expirationTTL + ", guestOptInPreference=" + this.guestOptInPreference + ")";
    }

    public RadioNodeTokenResponse(List<String> list, long j, boolean z) {
        kotlin.jvm.internal.t.f(list, "bleIdentifiers");
        this.bleIdentifiers = list;
        this.expirationTTL = j;
        this.guestOptInPreference = z;
    }

    public /* synthetic */ RadioNodeTokenResponse(List list, long j, boolean z, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? false : z);
    }
}
