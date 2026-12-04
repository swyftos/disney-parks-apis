package j8;

import D7.RadioNodeOptInRequest;
import G7.RadioNodeTokenResponse;
import io.realm.M;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: RadioNodeLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lj8/c;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "radioNodeService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;)V", "LG7/H;", "e", "()LG7/H;", "response", "Lza/G;", "f", "(LG7/H;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "", "optIn", "j", "(Z)V", "h", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RadioNodeService radioNodeService;

    @p042o7.a
    public c(RadioNodeService radioNodeService) {
        t.f(radioNodeService, "radioNodeService");
        this.radioNodeService = radioNodeService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m, RadioNodeTokenResponse radioNodeTokenResponse, M m2) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject == null) {
            radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m.g1(RadioNodeTokenRealmObject.class);
        }
        radioNodeTokenRealmObject.Zm().clear();
        Iterator<T> it = radioNodeTokenResponse.a().iterator();
        while (it.hasNext()) {
            radioNodeTokenRealmObject.Zm().add(new RealmString((String) it.next()));
        }
        radioNodeTokenRealmObject.dn(new Date(radioNodeTokenResponse.getExpirationTTL() * ((long) 1000)));
        radioNodeTokenRealmObject.en(radioNodeTokenResponse.getGuestOptInPreference());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(M m, boolean z, M m2) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject == null) {
            return;
        }
        radioNodeTokenRealmObject.en(z);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RadioNodeService getRadioNodeService() {
        return this.radioNodeService;
    }

    public final RadioNodeTokenRealmObject d() {
        M mC = z0.a.c();
        try {
            RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) mC.x1(RadioNodeTokenRealmObject.class).x();
            RadioNodeTokenRealmObject radioNodeTokenRealmObject2 = radioNodeTokenRealmObject != null ? (RadioNodeTokenRealmObject) mC.U0(radioNodeTokenRealmObject) : null;
            Ia.b.a(mC, (Throwable) null);
            jp.tokyodisneyresort.portalapp.ui.a.b.g(radioNodeTokenRealmObject2 != null ? radioNodeTokenRealmObject2.cn() : false);
            return radioNodeTokenRealmObject2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final RadioNodeTokenResponse e() throws ServerErrorException {
        RadioNodeTokenResponse radioNodeTokenResponse = (RadioNodeTokenResponse) this.radioNodeService.requestBleIdList().execute().body();
        if (radioNodeTokenResponse != null) {
            return radioNodeTokenResponse;
        }
        throw new ServerErrorException();
    }

    public final void f(final RadioNodeTokenResponse response) {
        t.f(response, "response");
        jp.tokyodisneyresort.portalapp.ui.a.b.g(response.getGuestOptInPreference());
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: j8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    c.g(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void h(final boolean optIn) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: j8.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    c.i(mC, optIn, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void j(boolean optIn) {
        this.radioNodeService.changeOptInPreference(new RadioNodeOptInRequest(optIn)).execute().body();
        jp.tokyodisneyresort.portalapp.ui.a.b.g(optIn);
    }
}
