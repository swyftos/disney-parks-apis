package Z3;

import U3.C1869d;
import Ua.s;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC2542k;
import com.disney.id.android.Token;
import com.disney.id.android.V;
import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p165m6.m;
import p221qb.B;
import p221qb.D;
import p221qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"LZ3/a;", "Lqb/w;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "LX3/a;", "b", "LX3/a;", "c", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/k;", "Lcom/disney/id/android/k;", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Lcom/disney/id/android/V;", "d", "Lcom/disney/id/android/V;", "()Lcom/disney/id/android/V;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/V;)V", "recoveryContext", "e", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14094f = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V recoveryContext;

    public a(Context appContext) {
        C4448t.f(appContext, "appContext");
        this.appContext = appContext;
        C1869d.a().i(this);
    }

    @Override // p221qb.w
    public D a(w.a chain) throws IOException {
        String accessToken;
        Token token$OneID_release;
        m mVarH;
        p165m6.k kVarY;
        C4448t.f(chain, "chain");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.appContext);
        B bRequest = chain.request();
        C4448t.e(bRequest, "chain.request()");
        String str = null;
        if (s.A(bRequest.getHeaders().a("Authorization"), "replaceWithApiKey", false, 2, null)) {
            String string = defaultSharedPreferences.getString("api-key", null);
            if (string != null) {
                str = "APIKEY " + string;
            }
        } else if (s.A(bRequest.getHeaders().a("Authorization"), "replaceWithRecoveryToken", false, 2, null)) {
            String strA = d().a();
            if (strA != null) {
                str = "BEARER " + strA;
            }
        } else {
            p165m6.k kVarE = b().e();
            if (kVarE == null || (mVarH = kVarE.h()) == null || (kVarY = mVarH.y(Token.ACCESS_TOKEN)) == null || (accessToken = kVarY.j()) == null) {
                Guest guest = b().get();
                accessToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessToken();
            }
            if (accessToken != null) {
                str = "BEARER " + accessToken;
            } else {
                X3.a aVarC = c();
                String TAG = f14094f;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.e(aVarC, TAG, "Attempting to use access token for GC call but no logged in guest.  Should this call use API key?", null, 4, null);
            }
        }
        B.a aVarH = bRequest.h();
        aVarH.f("Authorization");
        if (str != null) {
            aVarH.c("Authorization", str);
        }
        B b10 = aVarH.b();
        C4448t.e(b10, "with(request.newBuilder(…        build()\n        }");
        D response = chain.b(b10);
        String strA2 = response.getHeaders().a("api-key");
        if (strA2 != null) {
            defaultSharedPreferences.edit().putString("api-key", strA2).apply();
        }
        C4448t.e(response, "response");
        return response;
    }

    public final InterfaceC2542k b() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }

    public final X3.a c() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final V d() {
        V v10 = this.recoveryContext;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("recoveryContext");
        return null;
    }
}
