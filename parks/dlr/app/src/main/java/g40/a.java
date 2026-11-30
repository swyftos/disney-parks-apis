package g40;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.authentication.model.g;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lg40/a;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/analytics/o;)V", "", "onNewUserData", "()V", "onLogoutFromCurrentApp", "onLogout", "onLogin", "showSignIn", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/analytics/o;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements OAuthListener {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final o crashHelper;

    public a(@NotNull f fVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.authenticationManager = fVar;
        this.crashHelper = oVar;
    }

    public void onLogin() {
        this.crashHelper.setAttribute(ExperienceConstants.SWID, this.authenticationManager.getUserSwid());
    }

    public void onLogout() {
        this.crashHelper.removeAttribute(ExperienceConstants.SWID);
    }

    public void onLogoutFromCurrentApp() {
        this.crashHelper.removeAttribute(ExperienceConstants.SWID);
    }

    public void onNewUserData() {
    }

    public /* bridge */ void onStartup(boolean z, @NotNull g gVar) {
        super.onStartup(z, gVar);
    }

    public void showSignIn() {
    }
}
