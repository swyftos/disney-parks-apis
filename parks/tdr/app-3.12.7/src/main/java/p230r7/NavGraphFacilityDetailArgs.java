package p230r7;

import android.os.Bundle;
import kotlin.InterfaceC1658f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: r7.b, reason: from toString */
/* JADX INFO: compiled from: NavGraphFacilityDetailArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Lr7/b;", "LN1/f;", "", "keyFacilityId", "", "keySnapPhoto", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NavGraphFacilityDetailArgs implements InterfaceC1658f {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long keyFacilityId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean keySnapPhoto;

    /* JADX INFO: renamed from: r7.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavGraphFacilityDetailArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lr7/b$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lr7/b;", "a", "(Landroid/os/Bundle;)Lr7/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final NavGraphFacilityDetailArgs a(Bundle bundle) {
            C4448t.f(bundle, "bundle");
            bundle.setClassLoader(NavGraphFacilityDetailArgs.class.getClassLoader());
            return new NavGraphFacilityDetailArgs(bundle.containsKey("key_facility_id") ? bundle.getLong("key_facility_id") : -1L, bundle.containsKey("key_snap_photo") ? bundle.getBoolean("key_snap_photo") : false);
        }

        private Companion() {
        }
    }

    public NavGraphFacilityDetailArgs() {
        this(0L, false, 3, null);
    }

    public static final NavGraphFacilityDetailArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getKeyFacilityId() {
        return this.keyFacilityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getKeySnapPhoto() {
        return this.keySnapPhoto;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavGraphFacilityDetailArgs)) {
            return false;
        }
        NavGraphFacilityDetailArgs navGraphFacilityDetailArgs = (NavGraphFacilityDetailArgs) other;
        return this.keyFacilityId == navGraphFacilityDetailArgs.keyFacilityId && this.keySnapPhoto == navGraphFacilityDetailArgs.keySnapPhoto;
    }

    public int hashCode() {
        return (Long.hashCode(this.keyFacilityId) * 31) + Boolean.hashCode(this.keySnapPhoto);
    }

    public String toString() {
        return "NavGraphFacilityDetailArgs(keyFacilityId=" + this.keyFacilityId + ", keySnapPhoto=" + this.keySnapPhoto + ")";
    }

    public NavGraphFacilityDetailArgs(long j10, boolean z10) {
        this.keyFacilityId = j10;
        this.keySnapPhoto = z10;
    }

    public /* synthetic */ NavGraphFacilityDetailArgs(long j10, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? -1L : j10, (i10 & 2) != 0 ? false : z10);
    }
}
