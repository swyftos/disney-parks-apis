package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: SmartKeyStatusState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u000eR<\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LD8/M;", "Ls7/a;", "Lu7/a;", "requestStatus", "Lza/q;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "noticeSmartKeys", "attentionSmartKeys", "<init>", "(Lu7/a;Lza/q;Ljava/util/List;)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "Lu7/a;", "d", "()Lu7/a;", "g", "b", "Lza/q;", "c", "()Lza/q;", "f", "(Lza/q;)V", "Ljava/util/List;", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class M implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private p079za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> noticeSmartKeys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends SmartKeyRealmObject> attentionSmartKeys;

    public M() {
        this(null, null, null, 7, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<SmartKeyRealmObject> b() {
        return this.attentionSmartKeys;
    }

    public final p079za.q<List<SmartKeyRealmObject>, List<SmartKeyRealmObject>> c() {
        return this.noticeSmartKeys;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(List<? extends SmartKeyRealmObject> list) {
        C1346t.f(list, "<set-?>");
        this.attentionSmartKeys = list;
    }

    public final void f(p079za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> qVar) {
        this.noticeSmartKeys = qVar;
    }

    public final void g(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public M(u7.a requestStatus, p079za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> qVar, List<? extends SmartKeyRealmObject> attentionSmartKeys) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(attentionSmartKeys, "attentionSmartKeys");
        this.requestStatus = requestStatus;
        this.noticeSmartKeys = qVar;
        this.attentionSmartKeys = attentionSmartKeys;
    }

    public /* synthetic */ M(u7.a aVar, p079za.q qVar, List list, int i, C1338k c1338k) {
        this((i & 1) != 0 ? u7.a.b : aVar, (i & 2) != 0 ? null : qVar, (i & 4) != 0 ? C1321q.k() : list);
    }
}
