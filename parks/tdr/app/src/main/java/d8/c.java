package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: NewsState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\rR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"LD8/C;", "Ls7/a;", "Lu7/a;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "newsList", "importantNews", "<init>", "(Lu7/a;Ljava/util/List;Ljava/util/List;)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "Lu7/a;", "d", "()Lu7/a;", "g", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends NewsRealmObject> newsList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends NewsRealmObject> importantNews;

    public C() {
        this(null, null, null, 7, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<NewsRealmObject> b() {
        return this.importantNews;
    }

    public final List<NewsRealmObject> c() {
        return this.newsList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(List<? extends NewsRealmObject> list) {
        C1346t.f(list, "<set-?>");
        this.importantNews = list;
    }

    public final void f(List<? extends NewsRealmObject> list) {
        C1346t.f(list, "<set-?>");
        this.newsList = list;
    }

    public final void g(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public C(u7.a requestStatus, List<? extends NewsRealmObject> newsList, List<? extends NewsRealmObject> importantNews) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(newsList, "newsList");
        C1346t.f(importantNews, "importantNews");
        this.requestStatus = requestStatus;
        this.newsList = newsList;
        this.importantNews = importantNews;
    }

    public /* synthetic */ C(u7.a aVar, List list, List list2, int i, C1338k c1338k) {
        this((i & 1) != 0 ? u7.a.b : aVar, (i & 2) != 0 ? C1321q.k() : list, (i & 4) != 0 ? C1321q.k() : list2);
    }
}
