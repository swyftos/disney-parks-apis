package Y8;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Y8.B, reason: from toString */
/* JADX INFO: compiled from: RadioNodeAdvertiseEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"LY8/B;", "", "", "isEnable", "", "", "bleIds", "<init>", "(ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class RadioNodeAdvertiseEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isEnable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List<String> bleIds;

    public RadioNodeAdvertiseEvent(boolean z, List<String> bleIds) {
        C1346t.f(bleIds, "bleIds");
        this.isEnable = z;
        this.bleIds = bleIds;
    }

    public final List<String> a() {
        return this.bleIds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsEnable() {
        return this.isEnable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioNodeAdvertiseEvent)) {
            return false;
        }
        RadioNodeAdvertiseEvent radioNodeAdvertiseEvent = (RadioNodeAdvertiseEvent) other;
        return this.isEnable == radioNodeAdvertiseEvent.isEnable && C1346t.a(this.bleIds, radioNodeAdvertiseEvent.bleIds);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isEnable) * 31) + this.bleIds.hashCode();
    }

    public String toString() {
        return "RadioNodeAdvertiseEvent(isEnable=" + this.isEnable + ", bleIds=" + this.bleIds + ")";
    }

    public /* synthetic */ RadioNodeAdvertiseEvent(boolean z, List list, int i, C1338k c1338k) {
        this(z, (i & 2) != 0 ? C1321q.k() : list);
    }
}
