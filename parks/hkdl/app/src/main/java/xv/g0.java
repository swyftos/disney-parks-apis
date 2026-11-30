package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileServiceProvider;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lxv/g0;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)V", "", "isUserLoggedIn", "()Z", "", "provideUserSwid", "()Ljava/lang/String;", "provideAuthZJwtToken", "provideAccessToken", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "hkdlProfileServicesProvider", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "getHkdlProfileServicesProvider", "()Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "setHkdlProfileServicesProvider", "(Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;)V", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g0 implements AuthenticationDataProvider {
    private final Context context;
    private HKDLProfileServiceProvider hkdlProfileServicesProvider;

    public g0(Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hkdlProfileConfiguration");
        this.context = context;
        this.hkdlProfileServicesProvider = hKDLProfileConfiguration.getHkdllProfileServiceProvider();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public /* bridge */ boolean isSSOEnabled() {
        return super.isSSOEnabled();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public boolean isUserLoggedIn() {
        return this.hkdlProfileServicesProvider.isLoggedIn(this.context);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideAccessToken() {
        return HKDLProfileUtils.getPortalToken(this.context);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public /* bridge */ AccessTokenStatus provideAccessTokenStatus(String str) {
        return super.provideAccessTokenStatus(str);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideAuthZJwtToken() {
        return HKDLProfileUtils.getPortalToken(this.context);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public /* bridge */ String provideGuestData() {
        return super.provideGuestData();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public /* bridge */ String provideRefreshToken() {
        return super.provideRefreshToken();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public /* bridge */ TrustLevel provideTrustLevel() {
        return super.provideTrustLevel();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
    public String provideUserSwid() {
        String swid = this.hkdlProfileServicesProvider.getHKDLUserProfile(this.context).getSwid();
        return (swid == null || swid.length() == 0) ? "" : this.hkdlProfileServicesProvider.getHKDLUserProfile(this.context).getSwid();
    }
}
