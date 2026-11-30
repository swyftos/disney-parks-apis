package com.disney.wdpro.commerce_hybrid_ui.dine.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment;
import com.disney.wdpro.commerce_hybrid_ui.dine.models.WaitingRoomIds;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.ForbiddenCountriesHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.ActivityResultUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.queueit.e;
import com.disney.wdpro.queueit.h;
import com.disney.wdpro.queueit.i;
import com.disney.wdpro.queueit.m;
import com.disney.wdpro.queueit.n;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.activities.f;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001{B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J)\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J'\u0010.\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010\u0015R\u0018\u0010,\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010qR\u0018\u0010r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010qR\u0016\u0010u\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010z\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010q¨\u0006|"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$OnDineHybridFragmentListener;", "<init>", "()V", "", "enterRemyFlow", "", "needsToQueue", "()Z", "initializeQueueIt", "", "getWaitingRoomId", "()Ljava/lang/String;", "onQueueComplete", "completionDeepLink", "navigateToCompletionDeepLink", "(Ljava/lang/String;)V", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/net/Uri;", "uri", "goToBrowser", "(Landroid/net/Uri;)V", "onBackPressed", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "finish", "onDismissPressed", "onBackNavigation", "onLoginPressed", "park", "facilityId", "entityType", "navigateToFinderDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;", "forbiddenCountriesHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;", "getForbiddenCountriesHelper", "()Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;", "setForbiddenCountriesHelper", "(Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;)V", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "setOriginalContext", "Ljava/lang/String;", "partySize", DineHybridActivity.BUNDLE_DATE, "confirmationNumber", "isOnQueueCompleteInvoked", "Z", "Lk50/a;", "queueItCookiesPersistor", "Lk50/a;", "waitingRoomId", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDineHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,527:1\n29#2:528\n29#2:529\n*S KotlinDebug\n*F\n+ 1 DineHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity\n*L\n169#1:528\n174#1:529\n*E\n"})
public final class DineHybridActivity extends f implements DineHybridFragment.OnDineHybridFragmentListener {

    @NotNull
    public static final String ALL_FACILITIES = "all";

    @NotNull
    public static final String BUNDLE_COMPLETION_DEEP_LINK = "completionDeepLink";

    @NotNull
    public static final String BUNDLE_CONFIRMATION_NUMBER = "confirmationNumber";

    @NotNull
    public static final String BUNDLE_DATE = "date";

    @NotNull
    public static final String BUNDLE_FACILITY_ID = "facilityId";

    @NotNull
    public static final String BUNDLE_PARTY_SIZE = "partySize";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MODIFY_SUCCESS_REQUEST_CODE = 100;

    @Inject
    public a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public j commonsEnvironment;

    @Nullable
    private String completionDeepLink;

    @Nullable
    private String confirmationNumber;

    @Nullable
    private String date;

    @Inject
    public CommerceHybridEnvironment environment;

    @Nullable
    private String facilityId;

    @Inject
    public ForbiddenCountriesHelper forbiddenCountriesHelper;
    private boolean isOnQueueCompleteInvoked;
    public Context originalContext;

    @Nullable
    private String partySize;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Nullable
    private k50.a queueItCookiesPersistor;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private String waitingRoomId;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0007JL\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity$Companion;", "", "<init>", "()V", "MODIFY_SUCCESS_REQUEST_CODE", "", "BUNDLE_FACILITY_ID", "", "BUNDLE_PARTY_SIZE", "BUNDLE_DATE", "BUNDLE_COMPLETION_DEEP_LINK", "BUNDLE_CONFIRMATION_NUMBER", "ALL_FACILITIES", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "facilityId", "partySize", DineHybridActivity.BUNDLE_DATE, "completionDeepLink", "confirmationNumber", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                str5 = null;
            }
            return companion.createIntent(context, str, str2, str3, str4, str5);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, null, null, null, null, null, 32, null);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String facilityId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return createIntent$default(this, context, facilityId, null, null, null, null, 32, null);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String completionDeepLink, @Nullable String confirmationNumber) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DineHybridActivity.class);
            intent.putExtra("facilityId", facilityId);
            intent.putExtra("partySize", partySize);
            intent.putExtra(DineHybridActivity.BUNDLE_DATE, date);
            intent.putExtra("completionDeepLink", completionDeepLink);
            intent.putExtra("confirmationNumber", confirmationNumber);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForbiddenCountriesHelper.Location.values().length];
            try {
                iArr[ForbiddenCountriesHelper.Location.UK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForbiddenCountriesHelper.Location.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enterRemyFlow() throws UnsupportedEncodingException {
        String dineHybridUrl;
        String str;
        this.queueItCookiesPersistor = new k50.a(this, getCommonsEnvironment().getWebBaseUrl());
        if (Intrinsics.areEqual(getCommerceHybridConfiguration().getDestinationCode(), DestinationCode.DLR.getDestinationCode())) {
            if (needsToQueue()) {
                initializeQueueIt();
                return;
            } else {
                ((com.disney.wdpro.commons.d) this).navigator.v(DineHybridFragment.INSTANCE.newInstance(this.facilityId, this.partySize, this.date, this.confirmationNumber)).m().navigate();
                return;
            }
        }
        String str2 = this.confirmationNumber;
        if (str2 == null || str2.length() == 0) {
            dineHybridUrl = getEnvironment().getDineHybridUrl();
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            dineHybridUrl = String.format(getEnvironment().getDineModsHybridUrl(), Arrays.copyOf(new Object[]{this.confirmationNumber}, 1));
            Intrinsics.checkNotNullExpressionValue(dineHybridUrl, "format(...)");
        }
        String str3 = this.facilityId;
        if (str3 == null || str3.length() == 0) {
            str = dineHybridUrl;
        } else {
            String str4 = this.facilityId;
            Intrinsics.checkNotNull(str4);
            str = dineHybridUrl + URLEncoder.encode(str4, CheckoutConstants.UTF_8) + CommerceHybridConstants.TRAILING_SLASH;
            String str5 = this.partySize;
            if (str5 != null && str5.length() != 0) {
                String str6 = this.partySize;
                Intrinsics.checkNotNull(str6);
                str = str + str6 + CommerceHybridConstants.TRAILING_SLASH;
                String str7 = this.date;
                if (str7 != null && str7.length() != 0) {
                    String str8 = this.date;
                    Intrinsics.checkNotNull(str8);
                    dineHybridUrl = str + str8 + CommerceHybridConstants.TRAILING_SLASH;
                    str = dineHybridUrl;
                }
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[getForbiddenCountriesHelper().getDeviceLocation().ordinal()];
        if (i == 1) {
            goToBrowser(Uri.parse(StringsKt.replace$default(str, ForbiddenCountriesHelper.DISNEYWORLD_US_URL, ForbiddenCountriesHelper.DISNEYWORLD_UK_URL, false, 4, (Object) null)));
            finish();
        } else if (i == 2) {
            goToBrowser(Uri.parse(StringsKt.replace$default(str, ForbiddenCountriesHelper.DISNEYWORLD_US_URL, ForbiddenCountriesHelper.DISNEYWORLD_EU_URL, false, 4, (Object) null)));
            finish();
        } else if (needsToQueue()) {
            initializeQueueIt();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.v(DineHybridFragment.INSTANCE.newInstance(this.facilityId, this.partySize, this.date, this.confirmationNumber)).m().navigate();
        }
    }

    private final String getWaitingRoomId() {
        String str;
        Map<String, String> finderFlow;
        String modsFlow;
        String generalFlow;
        String asString = RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "dineReservationsHybridWaitingRoomIds");
        if (asString != null && asString.length() != 0) {
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "dineReservationsHybridWaitingRoomIds"), WaitingRoomIds.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            WaitingRoomIds waitingRoomIds = (WaitingRoomIds) objFromJson;
            String str2 = this.facilityId;
            boolean z = (str2 == null || str2.length() == 0) && ((str = this.confirmationNumber) == null || str.length() == 0);
            String str3 = this.confirmationNumber;
            boolean z2 = str3 == null || str3.length() == 0;
            String str4 = this.facilityId;
            boolean z3 = str4 == null || str4.length() == 0;
            if (z && (generalFlow = waitingRoomIds.getGeneralFlow()) != null && generalFlow.length() != 0) {
                return waitingRoomIds.getGeneralFlow();
            }
            if (!z2 && (modsFlow = waitingRoomIds.getModsFlow()) != null && modsFlow.length() != 0) {
                return waitingRoomIds.getModsFlow();
            }
            if (!z3 && (finderFlow = waitingRoomIds.getFinderFlow()) != null && !finderFlow.isEmpty()) {
                Map<String, String> finderFlow2 = waitingRoomIds.getFinderFlow();
                Intrinsics.checkNotNull(finderFlow2);
                if (finderFlow2.containsKey(ALL_FACILITIES)) {
                    return waitingRoomIds.getFinderFlow().get(ALL_FACILITIES);
                }
                Map<String, String> finderFlow3 = waitingRoomIds.getFinderFlow();
                Intrinsics.checkNotNull(finderFlow3);
                if (finderFlow3.containsKey(this.facilityId)) {
                    Map<String, String> finderFlow4 = waitingRoomIds.getFinderFlow();
                    Intrinsics.checkNotNull(finderFlow4);
                    return finderFlow4.get(this.facilityId);
                }
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeQueueIt() {
        String waitingRoomId = getWaitingRoomId();
        this.waitingRoomId = waitingRoomId;
        if (waitingRoomId == null || waitingRoomId.length() == 0) {
            ((com.disney.wdpro.commons.d) this).navigator.v(DineHybridFragment.INSTANCE.newInstance(this.facilityId, this.partySize, this.date, this.confirmationNumber)).m().navigate();
            return;
        }
        k50.a aVar = this.queueItCookiesPersistor;
        if (aVar != null) {
            aVar.a(((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid(), this.waitingRoomId);
        }
        k50.a aVar2 = this.queueItCookiesPersistor;
        if (aVar2 != null) {
            aVar2.d(this.waitingRoomId);
        }
        this.isOnQueueCompleteInvoked = false;
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        try {
            new h(this, RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "waitingRoomCustomerId"), this.waitingRoomId, (String) null, (String) null, new m() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity$initializeQueueIt$queueItEngine$1
                protected void onError(com.disney.wdpro.queueit.a error, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.this$0.onQueueComplete();
                }

                protected void onQueueActivityClosed() {
                    if (!this.this$0.isOnQueueCompleteInvoked) {
                        k50.a aVar3 = this.this$0.queueItCookiesPersistor;
                        if (aVar3 != null) {
                            aVar3.c(this.this$0.waitingRoomId);
                        }
                        k50.a aVar4 = this.this$0.queueItCookiesPersistor;
                        if (aVar4 != null) {
                            aVar4.e(((com.disney.wdpro.commons.d) this.this$0).authenticationManager.getUserSwid(), this.this$0.waitingRoomId);
                        }
                        this.this$0.finish();
                    }
                    this.this$0.isOnQueueCompleteInvoked = false;
                }

                protected void onQueueDisabled(e queueDisabledInfo) {
                    if (queueDisabledInfo != null) {
                        queueDisabledInfo.a();
                    }
                    this.this$0.onQueueComplete();
                }

                protected void onQueueItUnavailable() {
                    this.this$0.onQueueComplete();
                }

                protected void onQueuePassed(n queuePassedInfo) {
                    Intrinsics.checkNotNullParameter(queuePassedInfo, "queuePassedInfo");
                    queuePassedInfo.a();
                    this.this$0.onQueueComplete();
                }

                protected void onQueueViewWillOpen() {
                }

                protected void onSessionRestart(h queueITEngine) {
                    Intrinsics.checkNotNullParameter(queueITEngine, "queueITEngine");
                    try {
                        queueITEngine.e(this.this$0);
                    } catch (i unused) {
                        Toast.makeText((Context) this.this$0, (CharSequence) "Please try again.", 1).show();
                    }
                }

                protected void onUserExited() {
                }

                protected void onWebViewClosed() {
                }
            }, queueItEngineOptions).e(this);
        } catch (i e) {
            e.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) "Please try again.", 1).show();
        }
    }

    private final void navigateToCompletionDeepLink(String completionDeepLink) {
        ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(completionDeepLink).l().k());
    }

    private final boolean needsToQueue() {
        String asString;
        String asString2 = RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "waitingRoomCustomerId");
        return (asString2 == null || asString2.length() == 0 || !getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForDineReservationsWaitingRoom"), false) || (asString = RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "dineReservationsHybridWaitingRoomIds")) == null || asString.length() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onQueueComplete() {
        this.isOnQueueCompleteInvoked = true;
        k50.a aVar = this.queueItCookiesPersistor;
        if (aVar != null) {
            aVar.c(this.waitingRoomId);
        }
        k50.a aVar2 = this.queueItCookiesPersistor;
        if (aVar2 != null) {
            aVar2.e(((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid(), this.waitingRoomId);
        }
        ((com.disney.wdpro.commons.d) this).navigator.v(DineHybridFragment.INSTANCE.newInstance(this.facilityId, this.partySize, this.date, this.confirmationNumber)).m().navigate();
    }

    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        setOriginalContext(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final a getAppVersionUtils() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getCommerceHybridConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.commerceHybridConfiguration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    @NotNull
    public final j getCommonsEnvironment() {
        j jVar = this.commonsEnvironment;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnvironment");
        return null;
    }

    @NotNull
    public final CommerceHybridEnvironment getEnvironment() {
        CommerceHybridEnvironment commerceHybridEnvironment = this.environment;
        if (commerceHybridEnvironment != null) {
            return commerceHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    @NotNull
    public final ForbiddenCountriesHelper getForbiddenCountriesHelper() {
        ForbiddenCountriesHelper forbiddenCountriesHelper = this.forbiddenCountriesHelper;
        if (forbiddenCountriesHelper != null) {
            return forbiddenCountriesHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("forbiddenCountriesHelper");
        return null;
    }

    @NotNull
    public final Context getOriginalContext() {
        Context context = this.originalContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originalContext");
        return null;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void goToBrowser(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.OnDineHybridFragmentListener
    public void navigateToFinderDetail(@NotNull String park, @NotNull String facilityId, @NotNull String entityType) {
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(StringUtils.getFinderPathUri(park, facilityId, entityType));
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", d.STACK);
        bVar.o(bundle);
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        DineHybridFragment dineHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        DineHybridFragment dineHybridFragment = dineHybridFragmentN0 instanceof DineHybridFragment ? dineHybridFragmentN0 : null;
        if (dineHybridFragment != null) {
            dineHybridFragment.onActivityResult(ActivityResultUtils.INSTANCE.internalAndroidRequestCodeToFragment(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        setResult(resultCode);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.OnDineHybridFragmentListener
    public void onBackNavigation() {
        onBackPressed();
    }

    public void onBackPressed() {
        DineHybridFragment dineHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (!(dineHybridFragmentN0 instanceof DineHybridFragment)) {
            super.onBackPressed();
            return;
        }
        DineHybridFragment dineHybridFragment = dineHybridFragmentN0;
        if (dineHybridFragment.isModalOpened()) {
            dineHybridFragment.sendBackButtonEvent();
            return;
        }
        if (!dineHybridFragment.isConfirmationLoaded()) {
            if (dineHybridFragment.canWebViewGoBack()) {
                dineHybridFragment.webViewGoBack();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        String str = this.completionDeepLink;
        if (str != null) {
            if (StringsKt.isBlank(str) || !StringUtils.isDeepLinkValid(str) || !StringsKt.contains$default(str, w.MY_GENIE_DAY.getLink(), false, 2, (Object) null)) {
                str = null;
            }
            if (str != null) {
                navigateToCompletionDeepLink(str);
            }
        }
        dineHybridFragment.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) throws UnsupportedEncodingException {
        a appVersionUtils;
        RemoteConfiguration remoteConfiguration;
        String str;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.facilityId = extras.getString("facilityId");
            this.partySize = extras.getString("partySize");
            this.date = extras.getString(BUNDLE_DATE);
            this.completionDeepLink = extras.getString("completionDeepLink");
            this.confirmationNumber = extras.getString("confirmationNumber");
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_hybrid_without_loader);
        try {
            getStackComponent().getToolbar().hide();
        } catch (Exception e) {
            e.getMessage();
        }
        getUniversalCheckoutDataManager().setCompletionDeepLink(this.completionDeepLink);
        String str2 = this.confirmationNumber;
        if (str2 == null || str2.length() == 0) {
            appVersionUtils = getAppVersionUtils();
            remoteConfiguration = getRemoteConfiguration();
            str = "minAppVersionForDineReservationsHybrid";
        } else {
            appVersionUtils = getAppVersionUtils();
            remoteConfiguration = getRemoteConfiguration();
            str = "minAppVersionForDineModsHybrid";
        }
        if (appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, str), false)) {
            enterRemyFlow();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.v(DineHybridDownScreenFragment.INSTANCE.newInstance()).o(R.id.fragment_container).withAnimations(new com.disney.wdpro.support.anim.e()).m().navigate();
        }
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        getUniversalCheckoutDataManager().setCompletionDeepLink(null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.OnDineHybridFragmentListener
    public void onDismissPressed() {
        finish();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        DineHybridFragment dineHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (dineHybridFragmentN0 instanceof DineHybridFragment) {
            dineHybridFragmentN0.onLoginEvent(loginDataEvent.isSuccess());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.OnDineHybridFragmentListener
    public void onLoginPressed() {
        navigate((String) null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity.onLoginPressed.1
            public boolean onCancel() {
                DineHybridFragment dineHybridFragmentN0 = DineHybridActivity.this.getSupportFragmentManager().n0(R.id.fragment_container);
                if (dineHybridFragmentN0 instanceof DineHybridFragment) {
                    DineHybridFragment dineHybridFragment = dineHybridFragmentN0;
                    String webViewUrl = dineHybridFragment.getWebViewUrl();
                    if (webViewUrl != null && StringsKt.contains$default(webViewUrl, "checkout-booking", false, 2, (Object) null)) {
                        dineHybridFragment.webViewGoBack();
                    }
                    dineHybridFragment.onFinishLoadingScreen();
                    dineHybridFragment.checkIfNeedsToDismiss();
                }
                return true;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    public final void setAppVersionUtils(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommerceHybridConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public final void setCommonsEnvironment(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.environment = commerceHybridEnvironment;
    }

    public final void setForbiddenCountriesHelper(@NotNull ForbiddenCountriesHelper forbiddenCountriesHelper) {
        Intrinsics.checkNotNullParameter(forbiddenCountriesHelper, "<set-?>");
        this.forbiddenCountriesHelper = forbiddenCountriesHelper;
    }

    public final void setOriginalContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntent(context, str);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, str5);
    }
}
