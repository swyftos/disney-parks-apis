package K9;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Date;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: K9.G, reason: from toString */
/* JADX INFO: compiled from: SmartKeyFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0016B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"LK9/G;", "LO1/f;", "", "id", "Ljava/util/Date;", "selectDate", "", "isCheckIn", "<init>", "(Ljava/lang/String;Ljava/util/Date;Z)V", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "c", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class SmartKeyFragmentArgs implements O1.f {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date selectDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isCheckIn;

    /* JADX INFO: renamed from: K9.G$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartKeyFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LK9/G$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "LK9/G;", "a", "(Landroid/os/Bundle;)LK9/G;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final SmartKeyFragmentArgs a(Bundle bundle) {
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(SmartKeyFragmentArgs.class.getClassLoader());
            Date date = null;
            String string = bundle.containsKey("id") ? bundle.getString("id") : null;
            if (bundle.containsKey("selectDate")) {
                if (!Parcelable.class.isAssignableFrom(Date.class) && !Serializable.class.isAssignableFrom(Date.class)) {
                    throw new UnsupportedOperationException(Date.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                date = (Date) bundle.get("selectDate");
            }
            return new SmartKeyFragmentArgs(string, date, bundle.containsKey("isCheckIn") ? bundle.getBoolean("isCheckIn") : false);
        }

        private Companion() {
        }
    }

    public SmartKeyFragmentArgs() {
        this(null, null, false, 7, null);
    }

    public static final SmartKeyFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getSelectDate() {
        return this.selectDate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsCheckIn() {
        return this.isCheckIn;
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.id);
        if (Parcelable.class.isAssignableFrom(Date.class)) {
            bundle.putParcelable("selectDate", (Parcelable) this.selectDate);
        } else if (Serializable.class.isAssignableFrom(Date.class)) {
            bundle.putSerializable("selectDate", this.selectDate);
        }
        bundle.putBoolean("isCheckIn", this.isCheckIn);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartKeyFragmentArgs)) {
            return false;
        }
        SmartKeyFragmentArgs smartKeyFragmentArgs = (SmartKeyFragmentArgs) other;
        return C1346t.a(this.id, smartKeyFragmentArgs.id) && C1346t.a(this.selectDate, smartKeyFragmentArgs.selectDate) && this.isCheckIn == smartKeyFragmentArgs.isCheckIn;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Date date = this.selectDate;
        return ((iHashCode + (date != null ? date.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCheckIn);
    }

    public String toString() {
        return "SmartKeyFragmentArgs(id=" + this.id + ", selectDate=" + this.selectDate + ", isCheckIn=" + this.isCheckIn + ")";
    }

    public SmartKeyFragmentArgs(String str, Date date, boolean z) {
        this.id = str;
        this.selectDate = date;
        this.isCheckIn = z;
    }

    public /* synthetic */ SmartKeyFragmentArgs(String str, Date date, boolean z, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? false : z);
    }
}
