package pv;

import com.braze.models.outgoing.BrazeProperties;
import com.disney.hkdlprofile.hkdlauthentication.OAuthListener;
import com.disney.id.android.ui.BiometricActivity;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 !2\u00020\u0001:\u0001\u0011B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006\""}, d2 = {"Lpv/a;", "Lcom/disney/hkdlprofile/hkdlauthentication/OAuthListener;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lc10/c;", "brazeHelper", "Lso/a;", "disneyLocale", "La30/a;", "apptentiveSignInHandler", "Lo20/f;", "locationUpdateDelegate", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lc10/c;Lso/a;La30/a;Lo20/f;)V", "", "eventName", "", "a", "(Ljava/lang/String;)V", "Lcom/braze/models/outgoing/BrazeProperties;", "b", "()Lcom/braze/models/outgoing/BrazeProperties;", "onNewUserData", "()V", "showSignIn", "onLogin", "onLogout", "onLogoutFromCurrentApp", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lc10/c;", "Lso/a;", "La30/a;", "Lo20/f;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements OAuthListener {
    private final a30.a apptentiveSignInHandler;
    private final AuthenticationManager authenticationManager;
    private final c10.c brazeHelper;
    private final so.a disneyLocale;
    private final o20.f locationUpdateDelegate;

    @Inject
    public a(AuthenticationManager authenticationManager, c10.c cVar, so.a aVar, a30.a aVar2, o20.f fVar) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(aVar2, "apptentiveSignInHandler");
        Intrinsics.checkNotNullParameter(fVar, "locationUpdateDelegate");
        this.authenticationManager = authenticationManager;
        this.brazeHelper = cVar;
        this.disneyLocale = aVar;
        this.apptentiveSignInHandler = aVar2;
        this.locationUpdateDelegate = fVar;
    }

    private final void a(String eventName) {
        try {
            this.brazeHelper.a(eventName, b());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private final BrazeProperties b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Swid", this.authenticationManager.getUserSwid());
        String strD = this.apptentiveSignInHandler.d();
        if (strD != null) {
            jSONObject.put("MagicAccessIds", strD);
        }
        return new BrazeProperties(jSONObject);
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogin() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid != null) {
            this.brazeHelper.changeUser(userSwid);
            this.brazeHelper.e(UXProxyConstants.Telemetry.LOGGED_IN_KEY, true);
            c10.c cVar = this.brazeHelper;
            String strA = this.disneyLocale.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getLanguage(...)");
            cVar.b(BiometricActivity.EXTRA_LANGUAGE, strA);
            a("MDHK_SIGNED_IN");
            o20.f.e(this.locationUpdateDelegate, false, false, true, 3, (Object) null);
        }
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogout() {
        this.brazeHelper.e(UXProxyConstants.Telemetry.LOGGED_IN_KEY, false);
        a("MDHK_SIGNED_OUT");
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogoutFromCurrentApp() {
        this.brazeHelper.e(UXProxyConstants.Telemetry.LOGGED_IN_KEY, false);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onNewUserData() {
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showSignIn() {
    }
}
