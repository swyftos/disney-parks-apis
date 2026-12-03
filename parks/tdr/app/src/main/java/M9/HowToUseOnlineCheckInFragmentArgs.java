package M9;

import O1.f;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: M9.a, reason: from toString */
/* JADX INFO: compiled from: HowToUseOnlineCheckInFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0015B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"LM9/a;", "LO1/f;", "", "canShare", "Ljava/io/Serializable;", "hotelCode", "<init>", "(ZLjava/io/Serializable;)V", "Landroid/os/Bundle;", "b", "()Landroid/os/Bundle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "Ljava/io/Serializable;", "getHotelCode", "()Ljava/io/Serializable;", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class HowToUseOnlineCheckInFragmentArgs implements f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean canShare;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Serializable hotelCode;

    /* JADX INFO: renamed from: M9.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: HowToUseOnlineCheckInFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LM9/a$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "LM9/a;", "a", "(Landroid/os/Bundle;)LM9/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final HowToUseOnlineCheckInFragmentArgs a(Bundle bundle) {
            Serializable serializable;
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(HowToUseOnlineCheckInFragmentArgs.class.getClassLoader());
            boolean z = bundle.containsKey("canShare") ? bundle.getBoolean("canShare") : false;
            if (!bundle.containsKey("hotelCode")) {
                serializable = null;
            } else {
                if (!Parcelable.class.isAssignableFrom(Serializable.class) && !Serializable.class.isAssignableFrom(Serializable.class)) {
                    throw new UnsupportedOperationException(Serializable.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                serializable = (Serializable) bundle.get("hotelCode");
            }
            return new HowToUseOnlineCheckInFragmentArgs(z, serializable);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HowToUseOnlineCheckInFragmentArgs() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static final HowToUseOnlineCheckInFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCanShare() {
        return this.canShare;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("canShare", this.canShare);
        if (Parcelable.class.isAssignableFrom(Serializable.class)) {
            bundle.putParcelable("hotelCode", (Parcelable) this.hotelCode);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(Serializable.class)) {
            bundle.putSerializable("hotelCode", this.hotelCode);
        }
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HowToUseOnlineCheckInFragmentArgs)) {
            return false;
        }
        HowToUseOnlineCheckInFragmentArgs howToUseOnlineCheckInFragmentArgs = (HowToUseOnlineCheckInFragmentArgs) other;
        return this.canShare == howToUseOnlineCheckInFragmentArgs.canShare && C1346t.a(this.hotelCode, howToUseOnlineCheckInFragmentArgs.hotelCode);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.canShare) * 31;
        Serializable serializable = this.hotelCode;
        return iHashCode + (serializable == null ? 0 : serializable.hashCode());
    }

    public String toString() {
        return "HowToUseOnlineCheckInFragmentArgs(canShare=" + this.canShare + ", hotelCode=" + this.hotelCode + ")";
    }

    public HowToUseOnlineCheckInFragmentArgs(boolean z, Serializable serializable) {
        this.canShare = z;
        this.hotelCode = serializable;
    }

    public /* synthetic */ HowToUseOnlineCheckInFragmentArgs(boolean z, Serializable serializable, int i, C1338k c1338k) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : serializable);
    }
}
