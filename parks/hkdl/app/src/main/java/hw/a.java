package hw;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0001\u0019\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lhw/a;", "Lw00/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hKDLProfileConfiguration", "Lr60/a;", "subscriptionListsManager", "Lc10/c;", "brazeHelper", "Lso/a;", "disneyLocale", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;Lr60/a;Lc10/c;Lso/a;)V", "", "a", "()V", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "Lr60/a;", "Lc10/c;", "Lso/a;", "hw/a$a", "hkdldapiCallInterface", "Lhw/a$a;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements w00.b {
    private final AuthenticationDataProvider authenticationDataProvider;
    private final c10.c brazeHelper;
    private final Context context;
    private final so.a disneyLocale;
    private final HKDLProfileConfiguration hKDLProfileConfiguration;
    private final C0086a hkdldapiCallInterface;
    private final r60.a subscriptionListsManager;

    /* JADX INFO: renamed from: hw.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"hw/a$a", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", "", "string", "", "onSuccess", "(Ljava/lang/String;)V", "onFailure", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0086a implements HKDLDAPICallInterface {
        C0086a() {
        }

        @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
        public void onFailure(String string) {
            a.this.subscriptionListsManager.c();
        }

        @Override // com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface
        public void onSuccess(String string) {
            c10.c cVar = a.this.brazeHelper;
            String strA = a.this.disneyLocale.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getLanguage(...)");
            cVar.b(BiometricActivity.EXTRA_LANGUAGE, strA);
            a.this.subscriptionListsManager.c();
        }
    }

    @Inject
    public a(Context context, AuthenticationDataProvider authenticationDataProvider, HKDLProfileConfiguration hKDLProfileConfiguration, r60.a aVar, c10.c cVar, so.a aVar2) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hKDLProfileConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(aVar2, "disneyLocale");
        this.context = context;
        this.authenticationDataProvider = authenticationDataProvider;
        this.hKDLProfileConfiguration = hKDLProfileConfiguration;
        this.subscriptionListsManager = aVar;
        this.brazeHelper = cVar;
        this.disneyLocale = aVar2;
        this.hkdldapiCallInterface = new C0086a();
    }

    public void a() {
        if (this.authenticationDataProvider.isUserLoggedIn()) {
            this.hKDLProfileConfiguration.getHkdllProfileServiceProvider().autoLogin(this.context, this.hkdldapiCallInterface);
        }
    }
}
