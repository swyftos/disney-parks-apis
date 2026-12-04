package I9;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Date;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: I9.e, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckInGuideFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0019BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0019\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"LI9/e;", "LO1/f;", "", "id", "Ljava/io/Serializable;", "locationType", "", "guideId", "guideCode", "Ljava/util/Date;", "selectDate", "<init>", "(Ljava/lang/String;Ljava/io/Serializable;ILjava/io/Serializable;Ljava/util/Date;)V", "Landroid/os/Bundle;", "f", "()Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/io/Serializable;", "d", "()Ljava/io/Serializable;", "I", "e", "Ljava/util/Date;", "()Ljava/util/Date;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class OnlineCheckInGuideFragmentArgs implements O1.f {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Serializable locationType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int guideId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Serializable guideCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Date selectDate;

    /* JADX INFO: renamed from: I9.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInGuideFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LI9/e$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "LI9/e;", "a", "(Landroid/os/Bundle;)LI9/e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final OnlineCheckInGuideFragmentArgs a(Bundle bundle) {
            Serializable serializable;
            Serializable serializable2;
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(OnlineCheckInGuideFragmentArgs.class.getClassLoader());
            Date date = null;
            String string = bundle.containsKey("id") ? bundle.getString("id") : null;
            if (!bundle.containsKey("locationType")) {
                serializable = null;
            } else {
                if (!Parcelable.class.isAssignableFrom(Serializable.class) && !Serializable.class.isAssignableFrom(Serializable.class)) {
                    throw new UnsupportedOperationException(Serializable.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                serializable = (Serializable) bundle.get("locationType");
            }
            int i = bundle.containsKey("guideId") ? bundle.getInt("guideId") : 0;
            if (!bundle.containsKey("guideCode")) {
                serializable2 = null;
            } else {
                if (!Parcelable.class.isAssignableFrom(Serializable.class) && !Serializable.class.isAssignableFrom(Serializable.class)) {
                    throw new UnsupportedOperationException(Serializable.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                serializable2 = (Serializable) bundle.get("guideCode");
            }
            if (bundle.containsKey("selectDate")) {
                if (!Parcelable.class.isAssignableFrom(Date.class) && !Serializable.class.isAssignableFrom(Date.class)) {
                    throw new UnsupportedOperationException(Date.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                date = (Date) bundle.get("selectDate");
            }
            return new OnlineCheckInGuideFragmentArgs(string, serializable, i, serializable2, date);
        }

        private Companion() {
        }
    }

    public OnlineCheckInGuideFragmentArgs() {
        this(null, null, 0, null, null, 31, null);
    }

    public static final OnlineCheckInGuideFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Serializable getGuideCode() {
        return this.guideCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getGuideId() {
        return this.guideId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Serializable getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Date getSelectDate() {
        return this.selectDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckInGuideFragmentArgs)) {
            return false;
        }
        OnlineCheckInGuideFragmentArgs onlineCheckInGuideFragmentArgs = (OnlineCheckInGuideFragmentArgs) other;
        return C1346t.a(this.id, onlineCheckInGuideFragmentArgs.id) && C1346t.a(this.locationType, onlineCheckInGuideFragmentArgs.locationType) && this.guideId == onlineCheckInGuideFragmentArgs.guideId && C1346t.a(this.guideCode, onlineCheckInGuideFragmentArgs.guideCode) && C1346t.a(this.selectDate, onlineCheckInGuideFragmentArgs.selectDate);
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.id);
        if (Parcelable.class.isAssignableFrom(Serializable.class)) {
            bundle.putParcelable("locationType", (Parcelable) this.locationType);
        } else if (Serializable.class.isAssignableFrom(Serializable.class)) {
            bundle.putSerializable("locationType", this.locationType);
        }
        bundle.putInt("guideId", this.guideId);
        if (Parcelable.class.isAssignableFrom(Serializable.class)) {
            bundle.putParcelable("guideCode", (Parcelable) this.guideCode);
        } else if (Serializable.class.isAssignableFrom(Serializable.class)) {
            bundle.putSerializable("guideCode", this.guideCode);
        }
        if (Parcelable.class.isAssignableFrom(Date.class)) {
            bundle.putParcelable("selectDate", (Parcelable) this.selectDate);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(Date.class)) {
            bundle.putSerializable("selectDate", this.selectDate);
        }
        return bundle;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Serializable serializable = this.locationType;
        int iHashCode2 = (((iHashCode + (serializable == null ? 0 : serializable.hashCode())) * 31) + Integer.hashCode(this.guideId)) * 31;
        Serializable serializable2 = this.guideCode;
        int iHashCode3 = (iHashCode2 + (serializable2 == null ? 0 : serializable2.hashCode())) * 31;
        Date date = this.selectDate;
        return iHashCode3 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "OnlineCheckInGuideFragmentArgs(id=" + this.id + ", locationType=" + this.locationType + ", guideId=" + this.guideId + ", guideCode=" + this.guideCode + ", selectDate=" + this.selectDate + ")";
    }

    public OnlineCheckInGuideFragmentArgs(String str, Serializable serializable, int i, Serializable serializable2, Date date) {
        this.id = str;
        this.locationType = serializable;
        this.guideId = i;
        this.guideCode = serializable2;
        this.selectDate = date;
    }

    public /* synthetic */ OnlineCheckInGuideFragmentArgs(String str, Serializable serializable, int i, Serializable serializable2, Date date, int i2, C1338k c1338k) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : serializable, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : serializable2, (i2 & 16) != 0 ? null : date);
    }
}
