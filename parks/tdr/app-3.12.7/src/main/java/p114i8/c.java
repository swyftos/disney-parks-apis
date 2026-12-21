package p114i8;

import A7.RadioNodeOptInRequest;
import D7.RadioNodeTokenResponse;
import Ia.b;
import io.realm.M;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: RadioNodeLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Li8/c;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "radioNodeService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;)V", "LD7/H;", "e", "()LD7/H;", "response", "Lza/G;", "f", "(LD7/H;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "", "optIn", "j", "(Z)V", "h", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RadioNodeService radioNodeService;

    @a
    public c(RadioNodeService radioNodeService) {
        C4448t.f(radioNodeService, "radioNodeService");
        this.radioNodeService = radioNodeService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m10, RadioNodeTokenResponse radioNodeTokenResponse, M m11) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m10.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject == null) {
            radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m10.g1(RadioNodeTokenRealmObject.class);
        }
        radioNodeTokenRealmObject.Fn().clear();
        Iterator<T> it = radioNodeTokenResponse.a().iterator();
        while (it.hasNext()) {
            radioNodeTokenRealmObject.Fn().add(new RealmString((String) it.next()));
        }
        radioNodeTokenRealmObject.Jn(new Date(radioNodeTokenResponse.getExpirationTTL() * ((long) 1000)));
        radioNodeTokenRealmObject.Kn(radioNodeTokenResponse.getGuestOptInPreference());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(M m10, boolean z10, M m11) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m10.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject == null) {
            return;
        }
        radioNodeTokenRealmObject.Kn(z10);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RadioNodeService getRadioNodeService() {
        return this.radioNodeService;
    }

    public final RadioNodeTokenRealmObject d() throws IOException {
        M mC = B0.f46809a.c();
        try {
            RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) mC.x1(RadioNodeTokenRealmObject.class).x();
            RadioNodeTokenRealmObject radioNodeTokenRealmObject2 = radioNodeTokenRealmObject != null ? (RadioNodeTokenRealmObject) mC.N0(radioNodeTokenRealmObject) : null;
            b.a(mC, null);
            jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.g(radioNodeTokenRealmObject2 != null ? radioNodeTokenRealmObject2.In() : false);
            return radioNodeTokenRealmObject2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final RadioNodeTokenResponse e() throws ServerErrorException {
        RadioNodeTokenResponse radioNodeTokenResponseBody = this.radioNodeService.requestBleIdList().execute().body();
        if (radioNodeTokenResponseBody != null) {
            return radioNodeTokenResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void f(final RadioNodeTokenResponse response) throws IOException {
        C4448t.f(response, "response");
        jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.g(response.getGuestOptInPreference());
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: i8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    c.g(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void h(final boolean optIn) throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: i8.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    c.i(mC, optIn, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void j(boolean optIn) {
        this.radioNodeService.changeOptInPreference(new RadioNodeOptInRequest(optIn)).execute().body();
        jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.g(optIn);
    }
}
