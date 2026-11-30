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
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.deeplink.s;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.facilityui.activities.HybridPageActivity;
import com.disney.wdpro.httpclient.authentication.h;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.park.dashboard.module.onboarding.l;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.model.About;
import com.disney.wdpro.park.model.ContactUs;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.model.ZendeskUrl;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020&2\u0014\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010aR\u001d\u0010e\u001a\u0004\u0018\u00010\u00068TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010\u001aR\u001d\u0010j\u001a\u0004\u0018\u00010f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010c\u001a\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity;", "Lcom/disney/wdpro/facilityui/activities/HybridPageActivity;", "Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "Lcom/disney/wdpro/park/activities/hybrid/FileChooserPlugin$b;", "<init>", "()V", "", "url", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "analytics", "", "F0", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "q0", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "r0", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "s0", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "onError", "g", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "", "onShowFileChooser", "(Landroid/webkit/ValueCallback;)Z", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lu30/a;", "contactUsEnvironment", "Lu30/a;", "z0", "()Lu30/a;", "setContactUsEnvironment", "(Lu30/a;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/dash/couchbase/w;", "C0", "()Lcom/disney/wdpro/dash/couchbase/w;", "setFinderDB", "(Lcom/disney/wdpro/dash/couchbase/w;)V", "Lcom/disney/wdpro/httpclient/authentication/h;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/h;", "B0", "()Lcom/disney/wdpro/httpclient/authentication/h;", "setDisneyAccountManager", "(Lcom/disney/wdpro/httpclient/authentication/h;)V", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/util/t;", "E0", "()Lcom/disney/wdpro/park/util/t;", "setPerformanceTrackingUtil", "(Lcom/disney/wdpro/park/util/t;)V", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "Lcom/disney/wdpro/park/settings/u;", "D0", "()Lcom/disney/wdpro/park/settings/u;", "setParkLibSecretConfig", "(Lcom/disney/wdpro/park/settings/u;)V", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "contactUsValidator", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "A0", "()Lcom/disney/wdpro/park/model/ContactUsValidator;", "setContactUsValidator", "(Lcom/disney/wdpro/park/model/ContactUsValidator;)V", "Landroid/webkit/ValueCallback;", "pageUrl$delegate", "Lkotlin/Lazy;", "getPageUrl", "pageUrl", "Lcom/disney/wdpro/park/model/ContactUs;", "contactUs$delegate", "y0", "()Lcom/disney/wdpro/park/model/ContactUs;", "contactUs", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nContactUsHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactUsHybridActivity.kt\ncom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
public final class ContactUsHybridActivity extends HybridPageActivity implements ContactUsPlugin.b, FileChooserPlugin.b {

    @NotNull
    public static final String CONTACT_US_INTERNAL_LOAD_TIME = "ContactUsInternalLoadTime";

    @NotNull
    public static final String CONTACT_US_LOAD_TIME = "ContactUsLoadTime";

    @NotNull
    public static final String CONTACT_US_URL_CATEGORY_PARAM = "category";

    @NotNull
    public static final String CONTACT_US_URL_TOPIC_PARAM = "topic";
    public static final int PICKFILE_REQUEST_CODE = 3333;

    @NotNull
    public static final String TRACKING_CONTACT_US_PAGE = "page";

    @NotNull
    public static final String TRACKING_CONTACT_US_URL = "url";

    @NotNull
    public static final String VARIANT_PARAM = "variant";

    @Inject
    public u30.a contactUsEnvironment;

    @Inject
    public ContactUsValidator contactUsValidator;

    @Inject
    public h disneyAccountManager;

    @Nullable
    private ValueCallback<Uri[]> filePathCallback;

    @Inject
    @Named("finderDB")
    public w finderDB;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public u parkLibSecretConfig;

    @Inject
    public t performanceTrackingUtil;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.activities.hybrid.a
        public final Object invoke() {
            return ContactUsHybridActivity.J0(this.a);
        }
    });

    /* JADX INFO: renamed from: contactUs$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactUs = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.activities.hybrid.b
        public final Object invoke() {
            return ContactUsHybridActivity.x0(this.a);
        }
    });

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsHybridActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", ContactUsHybridActivity.VARIANT_PARAM, "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "CONTACT_US_LOAD_TIME", "Ljava/lang/String;", "CONTACT_US_INTERNAL_LOAD_TIME", "TRACKING_CONTACT_US_URL", "TRACKING_CONTACT_US_PAGE", "CONTACT_US_URL_CATEGORY_PARAM", "CONTACT_US_URL_TOPIC_PARAM", "VARIANT_PARAM", "", "PICKFILE_REQUEST_CODE", "I", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @Nullable String variant) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ContactUsHybridActivity.class);
            intent.putExtra("title", "");
            intent.putExtra("hideTitle", true);
            intent.putExtra(ContactUsHybridActivity.VARIANT_PARAM, variant);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void F0(String url, DynamicAnalytics analytics) {
        String action;
        if (url != null) {
            ((com.disney.wdpro.commons.d) this).navigator.t(o0.a(this, url)).navigate();
            if (analytics != null && (action = analytics.getAction()) != null) {
                ((com.disney.wdpro.commons.d) this).analyticsHelper.b(action, analytics.getData());
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(ContactUsHybridActivity contactUsHybridActivity, String str, DynamicAnalytics dynamicAnalytics, DialogInterface dialogInterface, int i) {
        contactUsHybridActivity.F0(str, dynamicAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(ContactUsHybridActivity contactUsHybridActivity, String str, DynamicAnalytics dynamicAnalytics, DialogInterface dialogInterface, int i) {
        contactUsHybridActivity.F0(str, dynamicAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String J0(ContactUsHybridActivity contactUsHybridActivity) {
        ZendeskUrl url;
        ContactUs contactUsY0;
        Map<String, ZendeskUrl> variants;
        Map<String, ZendeskUrl> variants2;
        String stringExtra = contactUsHybridActivity.getIntent().getStringExtra(VARIANT_PARAM);
        String strNonProd = null;
        if (stringExtra == null || (contactUsY0 = contactUsHybridActivity.y0()) == null || (variants = contactUsY0.getVariants()) == null || !variants.containsKey(stringExtra)) {
            ContactUs contactUsY1 = contactUsHybridActivity.y0();
            if (contactUsY1 != null) {
                url = contactUsY1.getUrl();
            } else {
                url = null;
            }
        } else {
            ContactUs contactUsY2 = contactUsHybridActivity.y0();
            if (contactUsY2 == null || (variants2 = contactUsY2.getVariants()) == null) {
                url = null;
            } else {
                url = variants2.get(stringExtra);
            }
        }
        if (Intrinsics.areEqual(HubCampaignUserPreferencesManager.HUB_ENVIRONMENT_PRODUCTION, contactUsHybridActivity.D0().getSelectedEnvironment())) {
            if (url != null) {
                strNonProd = url.getProd();
            }
        } else if (url != null) {
            strNonProd = url.nonProd(contactUsHybridActivity.z0().getZendeskHost());
        }
        if (strNonProd != null && strNonProd.length() != 0) {
            return strNonProd;
        }
        ((com.disney.wdpro.commons.d) contactUsHybridActivity).navigator.t(o0.a(contactUsHybridActivity, s.CONTACT_US_EMAIL.getLink())).navigate();
        return strNonProd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ContactUs x0(ContactUsHybridActivity contactUsHybridActivity) {
        w wVarC0 = contactUsHybridActivity.C0();
        i iVarF = contactUsHybridActivity.C0().F(i.a.EXPERIENCE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        About about = (About) CollectionsKt.getOrNull(com.disney.wdpro.dash.couchbase.w.a(wVarC0, iVarF), 0);
        ContactUs contactUs = about != null ? about.getContactUs() : null;
        if (contactUs != null && !contactUs.isNotValidModel(contactUsHybridActivity.A0())) {
            return contactUs;
        }
        ((com.disney.wdpro.commons.d) contactUsHybridActivity).navigator.t(o0.a(contactUsHybridActivity, s.CONTACT_US_EMAIL.getLink())).navigate();
        contactUsHybridActivity.finish();
        return contactUs;
    }

    private final ContactUs y0() {
        return (ContactUs) this.contactUs.getValue();
    }

    @NotNull
    public final ContactUsValidator A0() {
        ContactUsValidator contactUsValidator = this.contactUsValidator;
        if (contactUsValidator != null) {
            return contactUsValidator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactUsValidator");
        return null;
    }

    @NotNull
    public final h B0() {
        h hVar = this.disneyAccountManager;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disneyAccountManager");
        return null;
    }

    @NotNull
    public final w C0() {
        w wVar = this.finderDB;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderDB");
        return null;
    }

    @NotNull
    public final u D0() {
        u uVar = this.parkLibSecretConfig;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibSecretConfig");
        return null;
    }

    @NotNull
    public final t E0() {
        t tVar = this.performanceTrackingUtil;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.park.activities.hybrid.ContactUsPlugin.b
    @NotNull
    public String g() {
        Locale localeD;
        DisneyUser disneyUserF = B0().f();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) (disneyUserF != null ? disneyUserF.a() : null);
        Intent intentRegisterReceiver = registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        String strValueOf = intentRegisterReceiver != null ? String.valueOf((int) E0().h(intentRegisterReceiver)) : null;
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        String strL = E0().l(this, (ConnectivityManager) systemService);
        com.disney.wdpro.park.o0 o0Var = (com.disney.wdpro.park.o0) getApplication();
        String string = (o0Var == null || (localeD = o0Var.D()) == null) ? null : localeD.toString();
        String id = TimeZone.getDefault().getID();
        String firstName = userMinimumProfile != null ? userMinimumProfile.getFirstName() : null;
        if (firstName == null) {
            firstName = "";
        }
        String lastName = userMinimumProfile != null ? userMinimumProfile.getLastName() : null;
        if (lastName == null) {
            lastName = "";
        }
        String strB = disneyUserF != null ? disneyUserF.b() : null;
        String str = strB == null ? "" : strB;
        String string2 = getString(getParkAppConfiguration().d());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strF = getParkAppConfiguration().f();
        String str2 = strF == null ? "" : strF;
        String userSwid = ((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid();
        String str3 = userSwid == null ? "" : userSwid;
        String str4 = Build.MODEL;
        String str5 = str4 == null ? "" : str4;
        String str6 = Build.VERSION.RELEASE;
        String str7 = str6 == null ? "" : str6;
        String str8 = Build.MANUFACTURER;
        return GsonInstrumentation.toJson(new Gson(), new DeviceInfo(firstName, lastName, str, string2, str2, str3, str5, str7, str8 == null ? "" : str8, str4 == null ? "" : str4, l.ANDROID, strL, "", strValueOf == null ? "" : strValueOf, string == null ? "" : string, id == null ? "" : id)).toString();
    }

    @Nullable
    protected String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    @NotNull
    public final n getParkAppConfiguration() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onError() {
        LinkToAccountRowItem errorCancelCTA;
        LinkToAccountRowItem errorCancelCTA2;
        LinkToAccountRowItem errorCancelCTA3;
        TextProperties title;
        LinkToAccountRowItem errorAcceptCTA;
        LinkToAccountRowItem errorAcceptCTA2;
        LinkToAccountRowItem errorAcceptCTA3;
        TextProperties title2;
        i0().setVisibility(8);
        h0().stop();
        f0().setVisibility(8);
        e0().setVisibility(8);
        ContactUs contactUsY0 = y0();
        final DynamicAnalytics analytics = null;
        String errorTitle = contactUsY0 != null ? contactUsY0.getErrorTitle() : null;
        ContactUs contactUsY1 = y0();
        String errorMessage = contactUsY1 != null ? contactUsY1.getErrorMessage() : null;
        ContactUs contactUsY2 = y0();
        String text = (contactUsY2 == null || (errorAcceptCTA3 = contactUsY2.getErrorAcceptCTA()) == null || (title2 = errorAcceptCTA3.getTitle()) == null) ? null : title2.getText();
        ContactUs contactUsY3 = y0();
        final String url = (contactUsY3 == null || (errorAcceptCTA2 = contactUsY3.getErrorAcceptCTA()) == null) ? null : errorAcceptCTA2.getUrl();
        ContactUs contactUsY4 = y0();
        final DynamicAnalytics analytics2 = (contactUsY4 == null || (errorAcceptCTA = contactUsY4.getErrorAcceptCTA()) == null) ? null : errorAcceptCTA.getAnalytics();
        ContactUs contactUsY5 = y0();
        String text2 = (contactUsY5 == null || (errorCancelCTA3 = contactUsY5.getErrorCancelCTA()) == null || (title = errorCancelCTA3.getTitle()) == null) ? null : title.getText();
        ContactUs contactUsY6 = y0();
        final String url2 = (contactUsY6 == null || (errorCancelCTA2 = contactUsY6.getErrorCancelCTA()) == null) ? null : errorCancelCTA2.getUrl();
        ContactUs contactUsY7 = y0();
        if (contactUsY7 != null && (errorCancelCTA = contactUsY7.getErrorCancelCTA()) != null) {
            analytics = errorCancelCTA.getAnalytics();
        }
        new AlertDialog.Builder(this).setTitle(errorTitle).setMessage(errorMessage).setPositiveButton(text, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.hybrid.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ContactUsHybridActivity.G0(this.a, url, analytics2, dialogInterface, i);
            }
        }).setNegativeButton(text2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.hybrid.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ContactUsHybridActivity.H0(this.a, url2, analytics, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        if (j0()) {
            ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionEnd(CONTACT_US_INTERNAL_LOAD_TIME);
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionEnd(CONTACT_US_LOAD_TIME);
        }
        super.onReady(webView, jsonResponse, url);
    }

    @Override // com.disney.wdpro.park.activities.hybrid.FileChooserPlugin.b
    public boolean onShowFileChooser(@Nullable ValueCallback<Uri[]> filePathCallback) {
        this.filePathCallback = filePathCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        startActivityForResult(intent, PICKFILE_REQUEST_CODE);
        return true;
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        String queryParameter = Uri.parse(url).getQueryParameter(CONTACT_US_URL_CATEGORY_PARAM);
        String queryParameter2 = Uri.parse(url).getQueryParameter(CONTACT_US_URL_TOPIC_PARAM);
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
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("url", url), TuplesKt.to(TRACKING_CONTACT_US_PAGE, queryParameter)});
        if (j0()) {
            ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionStart(CONTACT_US_INTERNAL_LOAD_TIME, mapMapOf);
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionUpdate(CONTACT_US_LOAD_TIME, mapMapOf);
        }
        super.onStart(webView, url);
    }

    @NotNull
    public List<Class<? extends Plugin>> q0() {
        return CollectionsKt.listOf(new Class[]{ContactUsPlugin.class, FileChooserPlugin.class});
    }

    @NotNull
    public List<PluginConfig> r0() {
        return CollectionsKt.listOf(new PluginConfig[]{new PluginConfig(ContactUsPlugin.ID, MapsKt.emptyMap()), new PluginConfig(FileChooserPlugin.ID, MapsKt.emptyMap())});
    }

    public void s0(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "hybridCoordinator");
        Plugin plugin = hybridCoordinator.getPlugin(ContactUsPlugin.ID);
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.park.activities.hybrid.ContactUsPlugin");
        ((ContactUsPlugin) plugin).c(this);
        Plugin plugin2 = hybridCoordinator.getPlugin(FileChooserPlugin.ID);
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.park.activities.hybrid.FileChooserPlugin");
        ((FileChooserPlugin) plugin2).a(this);
    }

    @NotNull
    public final u30.a z0() {
        u30.a aVar = this.contactUsEnvironment;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactUsEnvironment");
        return null;
    }
}
