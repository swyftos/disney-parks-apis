package a30;

import com.disney.wdpro.park.tutorial.TutorialActivity;
import ep.q;
import ep.v;
import javax.inject.Named;
import q80.a0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m implements bl0.b<TutorialActivity> {
    public static void a(TutorialActivity tutorialActivity, com.disney.wdpro.park.analytics.f fVar) {
        tutorialActivity.analyticsUtil = fVar;
    }

    public static void b(TutorialActivity tutorialActivity, b bVar) {
        tutorialActivity.bluetoothPermission = bVar;
    }

    public static void c(TutorialActivity tutorialActivity, q80.b bVar) {
        tutorialActivity.bluetoothSettingsHelper = bVar;
    }

    @Named("locationSettingsDefault")
    public static void d(TutorialActivity tutorialActivity, q80.m mVar) {
        tutorialActivity.defaultLocationSettings = mVar;
    }

    public static void e(TutorialActivity tutorialActivity, b20.b bVar) {
        tutorialActivity.finderConfiguration = bVar;
    }

    public static void f(TutorialActivity tutorialActivity, d dVar) {
        tutorialActivity.genericMapPrivacyPermissionHandler = dVar;
    }

    @Named("")
    public static void g(TutorialActivity tutorialActivity, n70.g gVar) {
        tutorialActivity.launcherRegistration = gVar;
    }

    public static void h(TutorialActivity tutorialActivity, o80.b bVar) {
        tutorialActivity.mapFeatureToggle = bVar;
    }

    public static void i(TutorialActivity tutorialActivity, e eVar) {
        tutorialActivity.notificationsPermission = eVar;
    }

    public static void j(TutorialActivity tutorialActivity, q80.n nVar) {
        tutorialActivity.notificationsSettingsHelper = nVar;
    }

    public static void k(TutorialActivity tutorialActivity, q qVar) {
        tutorialActivity.parkLibLocalizationUtils = qVar;
    }

    public static void l(TutorialActivity tutorialActivity, v vVar) {
        tutorialActivity.performanceTrackingUtil = vVar;
    }

    public static void m(TutorialActivity tutorialActivity, a0 a0Var) {
        tutorialActivity.permissionsUtil = a0Var;
    }

    public static void n(TutorialActivity tutorialActivity, com.disney.wdpro.commons.monitor.d dVar) {
        tutorialActivity.timeTracker = dVar;
    }

    public static void o(TutorialActivity tutorialActivity, o oVar) {
        tutorialActivity.tutorialUtils = oVar;
    }
}
