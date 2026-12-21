package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: NewsState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\rR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"LC8/D;", "Lo7/a;", "Lq7/a;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "newsList", "importantNews", "<init>", "(Lq7/a;Ljava/util/List;Ljava/util/List;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "Lq7/a;", "d", "()Lq7/a;", "g", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends NewsRealmObject> newsList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends NewsRealmObject> importantNews;

    public D() {
        this(null, null, null, 7, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<NewsRealmObject> b() {
        return this.importantNews;
    }

    public final List<NewsRealmObject> c() {
        return this.newsList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(List<? extends NewsRealmObject> list) {
        C4448t.f(list, "<set-?>");
        this.importantNews = list;
    }

    public final void f(List<? extends NewsRealmObject> list) {
        C4448t.f(list, "<set-?>");
        this.newsList = list;
    }

    public final void g(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public D(p217q7.a requestStatus, List<? extends NewsRealmObject> newsList, List<? extends NewsRealmObject> importantNews) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(newsList, "newsList");
        C4448t.f(importantNews, "importantNews");
        this.requestStatus = requestStatus;
        this.newsList = newsList;
        this.importantNews = importantNews;
    }

    public /* synthetic */ D(p217q7.a aVar, List list, List list2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p217q7.a.STILL : aVar, (i10 & 2) != 0 ? C4423q.k() : list, (i10 & 4) != 0 ? C4423q.k() : list2);
    }
}
