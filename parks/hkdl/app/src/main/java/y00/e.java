package y00;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.model.ContactUsValidator;
import ep.v;
import ep.w;
import javax.inject.Named;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e implements bl0.b<ContactUsHybridActivity> {
    public static void a(ContactUsHybridActivity contactUsHybridActivity, z10.a aVar) {
        contactUsHybridActivity.contactUsEnvironment = aVar;
    }

    public static void b(ContactUsHybridActivity contactUsHybridActivity, ContactUsValidator contactUsValidator) {
        contactUsHybridActivity.contactUsValidator = contactUsValidator;
    }

    public static void c(ContactUsHybridActivity contactUsHybridActivity, DisneyAccountManager disneyAccountManager) {
        contactUsHybridActivity.disneyAccountManager = disneyAccountManager;
    }

    @Named("finderDB")
    public static void d(ContactUsHybridActivity contactUsHybridActivity, w wVar) {
        contactUsHybridActivity.finderDB = wVar;
    }

    public static void e(ContactUsHybridActivity contactUsHybridActivity, n nVar) {
        contactUsHybridActivity.parkAppConfiguration = nVar;
    }

    public static void f(ContactUsHybridActivity contactUsHybridActivity, u uVar) {
        contactUsHybridActivity.parkLibSecretConfig = uVar;
    }

    public static void g(ContactUsHybridActivity contactUsHybridActivity, v vVar) {
        contactUsHybridActivity.performanceTrackingUtil = vVar;
    }
}
