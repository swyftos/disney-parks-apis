package p070x8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import u8.c;

/* JADX INFO: renamed from: x8.A3, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"Lx8/A3;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "", "isVip", "", "Lu8/c;", "videoList", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "b", "Z", "c", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class SmartKeyVideo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final SmartKeyRealmObject smartKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isVip;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final List<c> videoList;

    public SmartKeyVideo(SmartKeyRealmObject smartKeyRealmObject, boolean z, List<? extends c> videoList) {
        C1346t.f(videoList, "videoList");
        this.smartKey = smartKeyRealmObject;
        this.isVip = z;
        this.videoList = videoList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SmartKeyRealmObject getSmartKey() {
        return this.smartKey;
    }

    public final List<c> b() {
        return this.videoList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsVip() {
        return this.isVip;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartKeyVideo)) {
            return false;
        }
        SmartKeyVideo smartKeyVideo = (SmartKeyVideo) other;
        return C1346t.a(this.smartKey, smartKeyVideo.smartKey) && this.isVip == smartKeyVideo.isVip && C1346t.a(this.videoList, smartKeyVideo.videoList);
    }

    public int hashCode() {
        SmartKeyRealmObject smartKeyRealmObject = this.smartKey;
        return ((((smartKeyRealmObject == null ? 0 : smartKeyRealmObject.hashCode()) * 31) + Boolean.hashCode(this.isVip)) * 31) + this.videoList.hashCode();
    }

    public String toString() {
        return "SmartKeyVideo(smartKey=" + this.smartKey + ", isVip=" + this.isVip + ", videoList=" + this.videoList + ")";
    }
}
