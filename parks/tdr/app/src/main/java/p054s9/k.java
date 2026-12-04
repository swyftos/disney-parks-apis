package p054s9;

import O7.L;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FacilityOperating.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b \u0010\u001dR(\u0010&\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ls9/k;", "", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "", "operatingStatusValue", "operatingStatusMessage", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;)V", "targetDate", "f", "(Ljava/util/Date;)Z", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/util/Date;", "d", "()Ljava/util/Date;", "b", "c", "Z", "e", "()Z", "Ljava/lang/String;", "getOperatingStatusValue", "()Ljava/lang/String;", "setOperatingStatusValue", "(Ljava/lang/String;)V", "getOperatingStatusMessage", "LO7/L;", "value", "()LO7/L;", "setOperatingStatus", "(LO7/L;)V", "operatingStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Date startAt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Date endAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isSunset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String operatingStatusValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String operatingStatusMessage;

    public k() {
        this(null, null, false, null, null, 31, null);
    }

    public static /* synthetic */ boolean g(k kVar, Date date, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidOperating");
        }
        if ((i & 1) != 0) {
            date = new Date();
        }
        return kVar.f(date);
    }

    public final String a(Context context) {
        C1346t.f(context, "context");
        if (this.isSunset) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date date = this.endAt;
        if (date == null) {
            return "";
        }
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        String strA = M.a(date, string2);
        return strA == null ? "" : strA;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getEndAt() {
        return this.endAt;
    }

    public final L c() {
        for (L l : L.values()) {
            if (C1346t.a(l.b(), this.operatingStatusValue)) {
                return l;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsSunset() {
        return this.isSunset;
    }

    public boolean f(Date targetDate) {
        C1346t.f(targetDate, "targetDate");
        return c() != L.d;
    }

    public k(Date startAt, Date date, boolean z, String str, String str2) {
        C1346t.f(startAt, "startAt");
        this.startAt = startAt;
        this.endAt = date;
        this.isSunset = z;
        this.operatingStatusValue = str;
        this.operatingStatusMessage = str2;
    }

    public /* synthetic */ k(Date date, Date date2, boolean z, String str, String str2, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }
}
