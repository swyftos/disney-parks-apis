package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SmartKeyStatusState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u000eR<\u0010\u0007\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LC8/N;", "Lo7/a;", "Lq7/a;", "requestStatus", "Lza/q;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "noticeSmartKeys", "attentionSmartKeys", "<init>", "(Lq7/a;Lza/q;Ljava/util/List;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "Lq7/a;", "d", "()Lq7/a;", "g", "b", "Lza/q;", "c", "()Lza/q;", "f", "(Lza/q;)V", "Ljava/util/List;", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p337za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> noticeSmartKeys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartKeyRealmObject> attentionSmartKeys;

    public N() {
        this(null, null, null, 7, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<SmartKeyRealmObject> b() {
        return this.attentionSmartKeys;
    }

    public final p337za.q<List<SmartKeyRealmObject>, List<SmartKeyRealmObject>> c() {
        return this.noticeSmartKeys;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(List<? extends SmartKeyRealmObject> list) {
        C4448t.f(list, "<set-?>");
        this.attentionSmartKeys = list;
    }

    public final void f(p337za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> qVar) {
        this.noticeSmartKeys = qVar;
    }

    public final void g(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public N(p217q7.a requestStatus, p337za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>> qVar, List<? extends SmartKeyRealmObject> attentionSmartKeys) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(attentionSmartKeys, "attentionSmartKeys");
        this.requestStatus = requestStatus;
        this.noticeSmartKeys = qVar;
        this.attentionSmartKeys = attentionSmartKeys;
    }

    public /* synthetic */ N(p217q7.a aVar, p337za.q qVar, List list, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p217q7.a.STILL : aVar, (i10 & 2) != 0 ? null : qVar, (i10 & 4) != 0 ? C4423q.k() : list);
    }
}
