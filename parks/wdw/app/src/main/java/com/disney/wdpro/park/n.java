package com.disney.wdpro.park;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.MenuListDiningActivity;
import com.disney.wdpro.park.activities.HealthCheckActivity;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.model.About;
import com.disney.wdpro.park.model.ContactUs;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u00014BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/n;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/finder/b;", "finderConfiguration", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Loo/j;", "experienceRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/finder/b;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Loo/j;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/dash/couchbase/w;)V", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "w", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/park/activities/HealthCheckActivity$b;", "healthScreens", "t", "(Landroid/content/Context;Lcom/disney/wdpro/park/activities/HealthCheckActivity$b;Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "u", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "s", "()Ljava/lang/String;", "x", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/park/finder/b;", "getFinderConfiguration", "()Lcom/disney/wdpro/park/finder/b;", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "experienceInfo", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n extends com.disney.wdpro.commons.deeplink.b {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private ExperienceInfo experienceInfo;

    @NotNull
    private final com.disney.wdpro.park.finder.b finderConfiguration;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w finderDB;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    public static final int $stable = 8;

    @Inject
    public n(@NotNull Context context, @NotNull com.disney.wdpro.park.finder.b bVar, @NotNull com.disney.wdpro.commons.n nVar, @NotNull AuthenticationManager authenticationManager, @NotNull oo.j jVar, @NotNull com.disney.wdpro.analytics.o oVar, @Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w wVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "finderConfiguration");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(wVar, "finderDB");
        this.context = context;
        this.finderConfiguration = bVar;
        this.parkAppConfiguration = nVar;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
        this.finderDB = wVar;
        register("health/guidelines", new Function1() { // from class: com.disney.wdpro.park.e
            public final Object invoke(Object obj) {
                return n.k(this.a, (Uri) obj);
            }
        });
        register("health/advisory", new Function1() { // from class: com.disney.wdpro.park.f
            public final Object invoke(Object obj) {
                return n.l(this.a, (Uri) obj);
            }
        });
        register("health/thankyou", new Function1() { // from class: com.disney.wdpro.park.g
            public final Object invoke(Object obj) {
                return n.m(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.t.CONTACT_US.getLink(), new Function1() { // from class: com.disney.wdpro.park.h
            public final Object invoke(Object obj) {
                return n.n(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.t.CONTACT_US_EMAIL.getLink(), new Function1() { // from class: com.disney.wdpro.park.i
            public final Object invoke(Object obj) {
                return n.o(this.a, (Uri) obj);
            }
        });
        register(com.disney.wdpro.commons.deeplink.t.CONTACT_US_ZENDESK.getLink(), new Function1() { // from class: com.disney.wdpro.park.j
            public final Object invoke(Object obj) {
                return n.p(this.a, (Uri) obj);
            }
        });
        registerFunction(com.disney.wdpro.commons.deeplink.t.CALL_DIALOG.getLink(), new Function1() { // from class: com.disney.wdpro.park.k
            public final Object invoke(Object obj) {
                return n.q(this.a, (Uri) obj);
            }
        });
        registerFunction(com.disney.wdpro.commons.deeplink.r.VIEW_MENU.getLink(), new Function1() { // from class: com.disney.wdpro.park.l
            public final Object invoke(Object obj) {
                return n.r(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry k(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.t(nVar.context, HealthCheckActivity.b.GUIDELINES, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry l(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.t(nVar.context, HealthCheckActivity.b.ADVISORY, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry m(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.t(nVar.context, HealthCheckActivity.b.THANK_YOU, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry n(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.x(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry o(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry p(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.x(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry q(n nVar, Uri uri) {
        ExperienceInfo.Config configSection;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter(FinancialSettingsHelperKt.PHONE);
        ExperienceInfo experienceInfo = nVar.experienceInfo;
        Map phoneNumbers = (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) ? null : configSection.getPhoneNumbers();
        Object value = "";
        if (phoneNumbers != null) {
            for (Map.Entry entry : phoneNumbers.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), queryParameter)) {
                    value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    break;
                }
            }
        }
        return new DialogFragmentNavigationEntry.b(new com.disney.wdpro.support.dialog.f.a().e(nVar.context.getString(z6.dialog_call) + " " + value).f((String) value).d()).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry r(n nVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return nVar.w(nVar.context, uri);
    }

    private final String s() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(z6.about_email_app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.context.getString(this.parkAppConfiguration.d())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string2 = this.context.getString(z6.about_email_app_version);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.parkAppConfiguration.f()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String string3 = this.context.getString(z6.about_email_os_version);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Build.VERSION.RELEASE}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String string4 = this.context.getString(z6.about_email_device_name);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{Build.MODEL}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String string5 = this.context.getString(z6.about_email_swid);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String str5 = String.format(string5, Arrays.copyOf(new Object[]{this.authenticationManager.isUserAuthenticated() ? this.authenticationManager.getUserSwid() : this.context.getString(z6.about_email_swid_anonymous)}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str, str2, str3, str4, str5}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final IntentNavigationEntry t(Context context, HealthCheckActivity.b healthScreens, Uri uri) {
        String queryParameter = uri.getQueryParameter("requireLogin");
        Integer intOrNull = queryParameter != null ? StringsKt.toIntOrNull(queryParameter) : null;
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(HealthCheckActivity.INSTANCE.a(context, healthScreens));
        if (intOrNull != null && intOrNull.intValue() == 1) {
            bVar.withLoginCheck();
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry u() {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{this.finderConfiguration.b()});
        intent.putExtra("android.intent.extra.SUBJECT", this.context.getString(z6.about_email_feedback));
        intent.putExtra("android.intent.extra.TEXT", s());
        if (intent.resolveActivity(this.context.getPackageManager()) != null) {
            return new IntentNavigationEntry.b(intent).withAnimations(new SlidingUpAnimation()).m();
        }
        com.disney.wdpro.dash.couchbase.w wVar = this.finderDB;
        com.disney.wdpro.dash.couchbase.i iVarF = wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        final About about = (About) CollectionsKt.getOrNull(com.disney.wdpro.dash.couchbase.w.a(wVar, iVarF), 0);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.park.m
            @Override // java.lang.Runnable
            public final void run() {
                n.v(this.a, about);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(n nVar, About about) {
        String emailUnavailableMessage;
        ContactUs contactUs;
        Context context = nVar.context;
        if (about == null || (contactUs = about.getContactUs()) == null || (emailUnavailableMessage = contactUs.getEmailUnavailableMessage()) == null) {
            emailUnavailableMessage = "";
        }
        Toast.makeText(context, emailUnavailableMessage, 0).show();
    }

    private final IntentNavigationEntry w(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("facilityId");
        MenuListDiningActivity.Companion companion = MenuListDiningActivity.Companion;
        Intrinsics.checkNotNull(queryParameter);
        return new IntentNavigationEntry.b(MenuListDiningActivity.Companion.newInstance$default(companion, context, queryParameter, (String) null, false, 8, (Object) null)).m();
    }

    private final IntentNavigationEntry x(Uri uri) {
        this.crashHelper.trackTimedActionStart(ContactUsHybridActivity.CONTACT_US_LOAD_TIME, MapsKt.emptyMap());
        return new IntentNavigationEntry.b(ContactUsHybridActivity.INSTANCE.a(this.context, uri.getQueryParameter(ContactUsHybridActivity.VARIANT_PARAM))).w(Boolean.parseBoolean(uri.getQueryParameter(com.disney.wdpro.park.deeplink.s.FOUNDATION)) ? com.disney.wdpro.aligator.d.FOUNDATION : com.disney.wdpro.aligator.d.STACK).m();
    }
}
