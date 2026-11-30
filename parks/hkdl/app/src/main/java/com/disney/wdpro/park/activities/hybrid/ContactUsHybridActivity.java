package com.disney.wdpro.park.activities.hybrid;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.commons.deeplink.q;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.facilityui.activities.HybridPageActivity;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.model.About;
import com.disney.wdpro.park.model.ContactUs;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.model.ZendeskUrl;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import ep.i;
import ep.v;
import ep.w;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w00.l0;
import y20.u;
import z10.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020&2\u0014\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010aR\u001d\u0010e\u001a\u0004\u0018\u00010\u00068TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010\u001aR\u001d\u0010j\u001a\u0004\u0018\u00010f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010c\u001a\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity;", "Lcom/disney/wdpro/facilityui/activities/HybridPageActivity;", "Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "<init>", "()V", "", "url", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "analytics", "", "Q2", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "y2", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "z2", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "A2", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "n2", "i0", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "", "onShowFileChooser", "(Landroid/webkit/ValueCallback;)Z", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "N2", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lz10/a;", "contactUsEnvironment", "Lz10/a;", "J2", "()Lz10/a;", "setContactUsEnvironment", "(Lz10/a;)V", "Lep/w;", "finderDB", "Lep/w;", "M2", "()Lep/w;", "setFinderDB", "(Lep/w;)V", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "L2", "()Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "setDisneyAccountManager", "(Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;)V", "Lb30/v;", "performanceTrackingUtil", "Lb30/v;", "P2", "()Lb30/v;", "setPerformanceTrackingUtil", "(Lb30/v;)V", "Ly20/u;", "parkLibSecretConfig", "Ly20/u;", "O2", "()Ly20/u;", "setParkLibSecretConfig", "(Ly20/u;)V", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "contactUsValidator", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "K2", "()Lcom/disney/wdpro/park/model/ContactUsValidator;", "setContactUsValidator", "(Lcom/disney/wdpro/park/model/ContactUsValidator;)V", "Landroid/webkit/ValueCallback;", "pageUrl$delegate", "Lkotlin/Lazy;", "getPageUrl", "pageUrl", "Lcom/disney/wdpro/park/model/ContactUs;", "contactUs$delegate", "I2", "()Lcom/disney/wdpro/park/model/ContactUs;", "contactUs", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nContactUsHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactUsHybridActivity.kt\ncom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
public final class ContactUsHybridActivity extends HybridPageActivity implements ContactUsPlugin.b, FileChooserPlugin.b {

    @Inject
    public a contactUsEnvironment;

    @Inject
    public ContactUsValidator contactUsValidator;

    @Inject
    public DisneyAccountManager disneyAccountManager;
    private ValueCallback<Uri[]> filePathCallback;

    @Inject
    @Named("finderDB")
    public w finderDB;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public u parkLibSecretConfig;

    @Inject
    public v performanceTrackingUtil;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: y00.a
        public final Object invoke() {
            return ContactUsHybridActivity.T2(this.a);
        }
    });

    /* JADX INFO: renamed from: contactUs$delegate, reason: from kotlin metadata */
    private final Lazy contactUs = LazyKt.lazy(new Function0() { // from class: y00.b
        public final Object invoke() {
            return ContactUsHybridActivity.H2(this.a);
        }
    });

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "variant", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "CONTACT_US_LOAD_TIME", "Ljava/lang/String;", "CONTACT_US_INTERNAL_LOAD_TIME", "TRACKING_CONTACT_US_URL", "TRACKING_CONTACT_US_PAGE", "CONTACT_US_URL_CATEGORY_PARAM", "CONTACT_US_URL_TOPIC_PARAM", "VARIANT_PARAM", "", "PICKFILE_REQUEST_CODE", "I", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context, String variant) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ContactUsHybridActivity.class);
            intent.putExtra("title", "");
            intent.putExtra("hideTitle", true);
            intent.putExtra("variant", variant);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ContactUs H2(ContactUsHybridActivity contactUsHybridActivity) {
        w wVarM2 = contactUsHybridActivity.M2();
        i iVarF = contactUsHybridActivity.M2().F(i.a.EXPERIENCE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        About about = (About) CollectionsKt.getOrNull(ep.w.a(wVarM2, iVarF), 0);
        ContactUs contactUs = about != null ? about.getContactUs() : null;
        if (contactUs != null && !contactUs.isNotValidModel(contactUsHybridActivity.K2())) {
            return contactUs;
        }
        ((d) contactUsHybridActivity).navigator.t(g0.a(contactUsHybridActivity, q.CONTACT_US_EMAIL.getLink())).navigate();
        contactUsHybridActivity.finish();
        return contactUs;
    }

    private final ContactUs I2() {
        return (ContactUs) this.contactUs.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q2(String url, DynamicAnalytics analytics) {
        String action;
        if (url != null) {
            ((d) this).navigator.t(g0.a(this, url)).navigate();
            if (analytics != null && (action = analytics.getAction()) != null) {
                ((d) this).analyticsHelper.b(action, analytics.getData());
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(ContactUsHybridActivity contactUsHybridActivity, String str, DynamicAnalytics dynamicAnalytics, DialogInterface dialogInterface, int i) {
        contactUsHybridActivity.Q2(str, dynamicAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(ContactUsHybridActivity contactUsHybridActivity, String str, DynamicAnalytics dynamicAnalytics, DialogInterface dialogInterface, int i) {
        contactUsHybridActivity.Q2(str, dynamicAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String T2(ContactUsHybridActivity contactUsHybridActivity) {
        ZendeskUrl url;
        ContactUs contactUsI2;
        Map<String, ZendeskUrl> variants;
        Map<String, ZendeskUrl> variants2;
        String stringExtra = contactUsHybridActivity.getIntent().getStringExtra("variant");
        String strNonProd = null;
        if (stringExtra == null || (contactUsI2 = contactUsHybridActivity.I2()) == null || (variants = contactUsI2.getVariants()) == null || !variants.containsKey(stringExtra)) {
            ContactUs contactUsI3 = contactUsHybridActivity.I2();
            if (contactUsI3 != null) {
                url = contactUsI3.getUrl();
            } else {
                url = null;
            }
        } else {
            ContactUs contactUsI4 = contactUsHybridActivity.I2();
            if (contactUsI4 == null || (variants2 = contactUsI4.getVariants()) == null) {
                url = null;
            } else {
                url = variants2.get(stringExtra);
            }
        }
        if (Intrinsics.areEqual("production", contactUsHybridActivity.O2().m())) {
            if (url != null) {
                strNonProd = url.getProd();
            }
        } else if (url != null) {
            strNonProd = url.nonProd(contactUsHybridActivity.J2().c());
        }
        if (strNonProd != null && strNonProd.length() != 0) {
            return strNonProd;
        }
        ((d) contactUsHybridActivity).navigator.t(g0.a(contactUsHybridActivity, q.CONTACT_US_EMAIL.getLink())).navigate();
        return strNonProd;
    }

    public void A2(HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "hybridCoordinator");
        Plugin plugin = hybridCoordinator.getPlugin("ContactUsPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.park.activities.hybrid.ContactUsPlugin");
        ((ContactUsPlugin) plugin).c(this);
        Plugin plugin2 = hybridCoordinator.getPlugin("FileChooserPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.park.activities.hybrid.FileChooserPlugin");
        ((FileChooserPlugin) plugin2).a(this);
    }

    public final a J2() {
        a aVar = this.contactUsEnvironment;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactUsEnvironment");
        return null;
    }

    public final ContactUsValidator K2() {
        ContactUsValidator contactUsValidator = this.contactUsValidator;
        if (contactUsValidator != null) {
            return contactUsValidator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactUsValidator");
        return null;
    }

    public final DisneyAccountManager L2() {
        DisneyAccountManager disneyAccountManager = this.disneyAccountManager;
        if (disneyAccountManager != null) {
            return disneyAccountManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disneyAccountManager");
        return null;
    }

    public final w M2() {
        w wVar = this.finderDB;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderDB");
        return null;
    }

    public final n N2() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    public final u O2() {
        u uVar = this.parkLibSecretConfig;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibSecretConfig");
        return null;
    }

    public final v P2() {
        v vVar = this.performanceTrackingUtil;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    protected String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.park.activities.hybrid.ContactUsPlugin.b
    public String i0() {
        Locale localeB;
        DisneyUser userData = L2().getUserData();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) (userData != null ? userData.getData() : null);
        Intent intentRegisterReceiver = registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        String strValueOf = intentRegisterReceiver != null ? String.valueOf((int) P2().h(intentRegisterReceiver)) : null;
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        String strL = P2().l(this, (ConnectivityManager) systemService);
        l0 l0Var = (l0) getApplication();
        String string = (l0Var == null || (localeB = l0Var.B()) == null) ? null : localeB.toString();
        String id = TimeZone.getDefault().getID();
        String firstName = userMinimumProfile != null ? userMinimumProfile.getFirstName() : null;
        if (firstName == null) {
            firstName = "";
        }
        String lastName = userMinimumProfile != null ? userMinimumProfile.getLastName() : null;
        if (lastName == null) {
            lastName = "";
        }
        String email = userData != null ? userData.getEmail() : null;
        String str = email == null ? "" : email;
        String string2 = getString(N2().d());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strF = N2().f();
        String str2 = strF == null ? "" : strF;
        String userSwid = ((d) this).authenticationManager.getUserSwid();
        String str3 = userSwid == null ? "" : userSwid;
        String str4 = Build.MODEL;
        String str5 = str4 == null ? "" : str4;
        String str6 = Build.VERSION.RELEASE;
        String str7 = str6 == null ? "" : str6;
        String str8 = Build.MANUFACTURER;
        return GsonInstrumentation.toJson(new Gson(), new DeviceInfo(firstName, lastName, str, string2, str2, str3, str5, str7, str8 == null ? "" : str8, str4 == null ? "" : str4, "Android", strL, "", strValueOf == null ? "" : strValueOf, string == null ? "" : string, id == null ? "" : id)).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n2() {
        LinkToAccountRowItem errorCancelCTA;
        LinkToAccountRowItem errorCancelCTA2;
        LinkToAccountRowItem errorCancelCTA3;
        TextProperties title;
        LinkToAccountRowItem errorAcceptCTA;
        LinkToAccountRowItem errorAcceptCTA2;
        LinkToAccountRowItem errorAcceptCTA3;
        TextProperties title2;
        j2().setVisibility(8);
        i2().stop();
        f2().setVisibility(8);
        c2().setVisibility(8);
        ContactUs contactUsI2 = I2();
        final DynamicAnalytics analytics = null;
        String errorTitle = contactUsI2 != null ? contactUsI2.getErrorTitle() : null;
        ContactUs contactUsI3 = I2();
        String errorMessage = contactUsI3 != null ? contactUsI3.getErrorMessage() : null;
        ContactUs contactUsI4 = I2();
        String text = (contactUsI4 == null || (errorAcceptCTA3 = contactUsI4.getErrorAcceptCTA()) == null || (title2 = errorAcceptCTA3.getTitle()) == null) ? null : title2.getText();
        ContactUs contactUsI5 = I2();
        final String url = (contactUsI5 == null || (errorAcceptCTA2 = contactUsI5.getErrorAcceptCTA()) == null) ? null : errorAcceptCTA2.getUrl();
        ContactUs contactUsI6 = I2();
        final DynamicAnalytics analytics2 = (contactUsI6 == null || (errorAcceptCTA = contactUsI6.getErrorAcceptCTA()) == null) ? null : errorAcceptCTA.getAnalytics();
        ContactUs contactUsI7 = I2();
        String text2 = (contactUsI7 == null || (errorCancelCTA3 = contactUsI7.getErrorCancelCTA()) == null || (title = errorCancelCTA3.getTitle()) == null) ? null : title.getText();
        ContactUs contactUsI8 = I2();
        final String url2 = (contactUsI8 == null || (errorCancelCTA2 = contactUsI8.getErrorCancelCTA()) == null) ? null : errorCancelCTA2.getUrl();
        ContactUs contactUsI9 = I2();
        if (contactUsI9 != null && (errorCancelCTA = contactUsI9.getErrorCancelCTA()) != null) {
            analytics = errorCancelCTA.getAnalytics();
        }
        new AlertDialog.Builder(this).setTitle(errorTitle).setMessage(errorMessage).setPositiveButton(text, new DialogInterface.OnClickListener() { // from class: y00.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ContactUsHybridActivity.R2(this.a, url, analytics2, dialogInterface, i);
            }
        }).setNegativeButton(text2, new DialogInterface.OnClickListener() { // from class: y00.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ContactUsHybridActivity.S2(this.a, url2, analytics, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
        ValueCallback<Uri[]> valueCallback;
        Unit unit;
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == 3333) {
            if (resultCode != -1) {
                ValueCallback<Uri[]> valueCallback2 = this.filePathCallback;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                if (this.filePathCallback == null) {
                    return;
                }
                Uri data = intent != null ? intent.getData() : null;
                if (data == null) {
                    valueCallback = this.filePathCallback;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                        Unit unit3 = Unit.INSTANCE;
                    }
                } else {
                    ValueCallback<Uri[]> valueCallback3 = this.filePathCallback;
                    if (valueCallback3 != null) {
                        valueCallback3.onReceiveValue(new Uri[]{data});
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        valueCallback = this.filePathCallback;
                        if (valueCallback != null) {
                            valueCallback.onReceiveValue(null);
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
            }
            this.filePathCallback = null;
        }
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        if (l2()) {
            ((d) this).crashHelper.trackTimedActionEnd("ContactUsInternalLoadTime");
        } else {
            ((d) this).crashHelper.trackTimedActionEnd("ContactUsLoadTime");
        }
        super.onReady(webView, jsonResponse, url);
    }

    @Override // com.disney.wdpro.park.activities.hybrid.FileChooserPlugin.b
    public boolean onShowFileChooser(ValueCallback<Uri[]> filePathCallback) {
        this.filePathCallback = filePathCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        startActivityForResult(intent, 3333);
        return true;
    }

    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        String queryParameter = Uri.parse(url).getQueryParameter("category");
        String queryParameter2 = Uri.parse(url).getQueryParameter("topic");
        if (queryParameter == null) {
            queryParameter = null;
        } else if (queryParameter2 != null) {
            String str = queryParameter + "," + queryParameter2;
            if (str != null) {
                queryParameter = str;
            }
        }
        if (queryParameter == null) {
            queryParameter = "";
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("url", url), TuplesKt.to("page", queryParameter)});
        if (l2()) {
            ((d) this).crashHelper.trackTimedActionStart("ContactUsInternalLoadTime", mapMapOf);
        } else {
            ((d) this).crashHelper.trackTimedActionUpdate("ContactUsLoadTime", mapMapOf);
        }
        super.onStart(webView, url);
    }

    public List<Class<? extends Plugin>> y2() {
        return CollectionsKt.listOf(new Class[]{ContactUsPlugin.class, FileChooserPlugin.class});
    }

    public List<PluginConfig> z2() {
        return CollectionsKt.listOf(new PluginConfig[]{new PluginConfig("ContactUsPlugin", MapsKt.emptyMap()), new PluginConfig("FileChooserPlugin", MapsKt.emptyMap())});
    }
}
