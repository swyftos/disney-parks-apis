package p036c8;

import io.realm.EnumC3501i0;
import io.realm.M;
import java.io.IOException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4366d;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.e1;
import p337za.G;

/* JADX INFO: compiled from: BrazeNewsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lc8/b;", "", "<init>", "()V", "", "swid", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;", "c", "(Ljava/lang/String;)Ljava/util/List;", "id", "b", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "entry", "Lza/G;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$c;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    @a
    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry, M m11) {
        PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) m10.x1(PushNotificationNewsRealmObject.class).t("id", brazeNewsEntry.getId()).x();
        if (pushNotificationNewsRealmObject == null) {
            pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) m10.h1(PushNotificationNewsRealmObject.class, brazeNewsEntry.getId());
        }
        String swid = brazeNewsEntry.getSwid();
        if (swid == null) {
            swid = "";
        }
        pushNotificationNewsRealmObject.Pn(swid);
        pushNotificationNewsRealmObject.On(brazeNewsEntry.getUrl());
        String detail = brazeNewsEntry.getDetail();
        pushNotificationNewsRealmObject.Mn(detail != null ? detail : "");
        pushNotificationNewsRealmObject.Qn(brazeNewsEntry.getTitle());
        pushNotificationNewsRealmObject.Nn(brazeNewsEntry.getStartAt());
        InterfaceC4366d actionType = brazeNewsEntry.getActionType();
        C4372g.b bVar = actionType instanceof C4372g.b ? (C4372g.b) actionType : null;
        pushNotificationNewsRealmObject.Ln(bVar != null ? bVar.getValue() : null);
    }

    public final PushNotificationNewsRealmObject b(String id) throws IOException {
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) mC.x1(PushNotificationNewsRealmObject.class).t("id", id).x();
            PushNotificationNewsRealmObject pushNotificationNewsRealmObject2 = pushNotificationNewsRealmObject != null ? (PushNotificationNewsRealmObject) mC.N0(pushNotificationNewsRealmObject) : null;
            Ia.b.a(mC, null);
            return pushNotificationNewsRealmObject2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PushNotificationNewsRealmObject> c(String swid) throws IOException {
        C4448t.f(swid, "swid");
        M mC = B0.f46809a.c();
        try {
            List<PushNotificationNewsRealmObject> listW0 = mC.W0(mC.x1(PushNotificationNewsRealmObject.class).t("swid", e1.c(swid)).N("notifyDate", EnumC3501i0.DESCENDING).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void d(final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry entry) throws IOException {
        C4448t.f(entry, "entry");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.e(mC, entry, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
