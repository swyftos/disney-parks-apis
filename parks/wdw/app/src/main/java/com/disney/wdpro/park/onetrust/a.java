package com.disney.wdpro.park.onetrust;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.settings.s;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.service.model.Profile;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000Å\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u0001t\b\u0007\u0018\u0000 w2\u00020\u0001:\u0002.!Bs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b-\u0010(J\u000f\u0010.\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u0010 J\u0010\u00100\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b0\u00101J\u001e\u00106\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000202H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001eH\u0002¢\u0006\u0004\b:\u0010 J\u0017\u0010=\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\u001eH\u0002¢\u0006\u0004\b@\u0010 J\u0010\u0010A\u001a\u00020\"H\u0082@¢\u0006\u0004\bA\u00101J\u0010\u0010B\u001a\u00020\u001eH\u0082@¢\u0006\u0004\bB\u00101J\u000f\u0010C\u001a\u00020\u001eH\u0002¢\u0006\u0004\bC\u0010 J\u000f\u0010D\u001a\u00020\u001eH\u0002¢\u0006\u0004\bD\u0010 J\u000f\u0010E\u001a\u00020\u001eH\u0002¢\u0006\u0004\bE\u0010 J\u000f\u0010F\u001a\u00020\u001eH\u0002¢\u0006\u0004\bF\u0010 J\u0017\u0010G\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bG\u0010>J\u0018\u0010I\u001a\u00020\"2\u0006\u0010H\u001a\u00020)H\u0082@¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\u001eH\u0082@¢\u0006\u0004\bK\u00101J\u0010\u0010L\u001a\u00020\u001eH\u0082@¢\u0006\u0004\bL\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010UR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010VR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R*\u0010^\u001a\u0004\u0018\u00010]8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bd\u0010 \u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010AR\u0016\u0010p\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010qR\u0016\u0010s\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006x"}, d2 = {"Lcom/disney/wdpro/park/onetrust/a;", "Lcom/disney/wdpro/park/onetrust/e;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "La90/b;", "oneTrustFeatureToggle", "Lz80/b;", "mapFeatureToggle", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/park/onetrust/l;", "oneTrustTokenApi", "Lcom/disney/wdpro/park/onetrust/i;", "oneTrustSyncFeatureToggle", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/onetrust/f;", "oneTrustSdkFactory", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/config/LiveConfigurations;La90/b;Lz80/b;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/park/onetrust/l;Lcom/disney/wdpro/park/onetrust/i;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/onetrust/f;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)V", "", "initialize", "()V", "a", "", "d", "()Z", "Landroidx/appcompat/app/d;", "activity", "f", "(Landroidx/appcompat/app/d;)V", "", ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM, "c", "(Landroidx/appcompat/app/d;Ljava/lang/String;)V", "g", "b", "e", "G", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "otSdkParams", "Lkotlin/Result;", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "M", "(Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "K", "", com.disney.wdpro.park.analytics.a.STATUS, "T", "(I)V", "S", "H", "I", "J", "C", "R", "Q", "P", "O", "operationLabel", "N", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "D", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "La90/b;", "Lz80/b;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/park/onetrust/l;", "Lcom/disney/wdpro/park/onetrust/i;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/onetrust/f;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "F", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "L", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "getOtPublishersHeadlessSDK$park_lib_release$annotations", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/f2;", "syncJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/wdpro/park/onetrust/d;", "listener", "Lcom/disney/wdpro/park/onetrust/d;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCategoryReceiverRegistered", "Ljava/util/concurrent/atomic/AtomicBoolean;", "currentConsentStatus", "domainId", "Ljava/lang/String;", "domainURL", "languageCode", "com/disney/wdpro/park/onetrust/a$c", "categoryReceiver", "Lcom/disney/wdpro/park/onetrust/a$c;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultOneTrustManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultOneTrustManager.kt\ncom/disney/wdpro/park/onetrust/DefaultOneTrustManager\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n426#2,11:509\n1#3:520\n*S KotlinDebug\n*F\n+ 1 DefaultOneTrustManager.kt\ncom/disney/wdpro/park/onetrust/DefaultOneTrustManager\n*L\n168#1:509,11\n*E\n"})
public final class a implements com.disney.wdpro.park.onetrust.e {
    private static final int CONSENT_GIVEN = 1;
    private static final int CONSENT_HAS_BEEN_NOT_COLLECTED = -1;
    private static final int CONSENT_NOT_GIVEN = 0;
    private static final int INIT_MAX_RETRIES = 2;

    @NotNull
    private static final String INIT_RETRYABLE_ERROR_SUBSTRING = "not reachable";
    private static final long INIT_RETRY_DELAY_MS = 2000;

    @NotNull
    private static final String OT_ACTION_DISMISS = "Dismiss";

    @NotNull
    private static final String OT_ACTION_TOGGLE = "OptOutToggle";

    @NotNull
    private static final String OT_ANALYTICS_ACTION_CONFIRM_CHOICES = "ConfirmChoices";

    @NotNull
    private static final String OT_ANALYTICS_LINK_CATEGORY = "MapPermissions";

    @NotNull
    private static final String OT_ANALYTICS_PERMISSION_OFF = "OFF";

    @NotNull
    private static final String OT_ANALYTICS_PERMISSION_ON = "ON";

    @NotNull
    private static final String OT_ANALYTICS_PERMISSION_PREFIX = "MapsSharingPermission_";

    @NotNull
    private static final String OT_ANALYTICS_STATE = "content/permissions/maps/noticetooptout";

    @NotNull
    private static final String OT_ANALYTICS_STATE_PAGE_DETAILNAME = "Maps Notice of Right to Opt Out";

    @NotNull
    private static final String OT_CONFIRM_CHOICE_PAGE_DETAILNAME = "Location Reminder";
    private static final int RESPONSE_LOG_MAX_LENGTH = 60;

    @NotNull
    private static final String TAG = "OneTrustManager";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final c categoryReceiver;

    @NotNull
    private final Context context;

    @NotNull
    private final p0 coroutineScope;
    private int currentConsentStatus;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @NotNull
    private String domainId;

    @NotNull
    private String domainURL;

    @NotNull
    private final IdentityClient identityClient;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final AtomicBoolean isCategoryReceiverRegistered;

    @NotNull
    private String languageCode;

    @Nullable
    private com.disney.wdpro.park.onetrust.d listener;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final z80.b mapFeatureToggle;

    @NotNull
    private final a90.b oneTrustFeatureToggle;

    @NotNull
    private final com.disney.wdpro.park.onetrust.f oneTrustSdkFactory;

    @NotNull
    private final com.disney.wdpro.park.onetrust.i oneTrustSyncFeatureToggle;

    @NotNull
    private final com.disney.wdpro.park.onetrust.l oneTrustTokenApi;

    @Nullable
    private volatile OTPublishersHeadlessSDK otPublishersHeadlessSDK;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final AtomicReference<f2> syncJob;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.onetrust.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u000eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u000eR\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/park/onetrust/a$a;", "", "<init>", "()V", "", com.disney.wdpro.park.analytics.a.STATUS, "", "c", "(I)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "TAG", "Ljava/lang/String;", "RESPONSE_LOG_MAX_LENGTH", "I", "", "INIT_RETRY_DELAY_MS", "J", "INIT_MAX_RETRIES", "INIT_RETRYABLE_ERROR_SUBSTRING", "CONSENT_GIVEN", "CONSENT_NOT_GIVEN", "CONSENT_HAS_BEEN_NOT_COLLECTED", "OT_ANALYTICS_LINK_CATEGORY", "OT_ANALYTICS_STATE", "OT_ACTION_DISMISS", "OT_ACTION_TOGGLE", "OT_ANALYTICS_STATE_PAGE_DETAILNAME", "OT_ANALYTICS_ACTION_CONFIRM_CHOICES", "OT_CONFIRM_CHOICE_PAGE_DETAILNAME", "OT_ANALYTICS_PERMISSION_PREFIX", "OT_ANALYTICS_PERMISSION_ON", "OT_ANALYTICS_PERMISSION_OFF", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(int status) {
            String str = a.OT_ANALYTICS_PERMISSION_PREFIX + (status == 1 ? a.OT_ANALYTICS_PERMISSION_ON : a.OT_ANALYTICS_PERMISSION_OFF);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HashMap<String, String> d() {
            return MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", a.OT_ANALYTICS_LINK_CATEGORY), TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, a.OT_ANALYTICS_STATE_PAGE_DETAILNAME)});
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/onetrust/a$b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "<init>", "(Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class b extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/park/onetrust/a$c", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.disney.wdpro.park.onetrust.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$categoryReceiver$1$onReceive$1", f = "DefaultOneTrustManager.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0029a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Intent $intent;
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0029a(a aVar, Intent intent, Continuation<? super C0029a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$intent = intent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0029a(this.this$0, this.$intent, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
            
                if (r5.J(r4) == r0) goto L17;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                a aVar = this.this$0;
                this.label = 1;
                obj = aVar.I(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
                if (((Boolean) obj).booleanValue()) {
                    a aVar2 = this.this$0;
                    this.label = 2;
                } else {
                    this.this$0.S(this.$intent.getIntExtra("OTT_EVENT_STATUS", -1));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            kotlinx.coroutines.i.d(a.this.coroutineScope, (CoroutineContext) null, (r0) null, new C0029a(a.this, intent, null), 3, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$clearProfileSync$newJob$1", f = "DefaultOneTrustManager.kt", i = {}, l = {440}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                this.label = 1;
                if (aVar.D(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {}, l = {445, 454}, m = "doClearProfileSync", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.D(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {1, 2, 2, 2, 2, 2, 2, 2}, l = {384, 399, 428}, m = "doSyncProfile", n = {ExperienceConstants.SWID, ExperienceConstants.SWID, "tokenResult", "tokenStr", "identifier", "identifierType", "otProfileSyncParams", "otSdkParams"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.E(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {143, 158}, m = "initSdkWithRetry", n = {"attempt", "$i$a$-repeat-DefaultOneTrustManager$initSdkWithRetry$2", "result", "errorMsg", "attempt", "$i$a$-repeat-DefaultOneTrustManager$initSdkWithRetry$2", "isRetryable"}, s = {"I$2", "I$3", "L$0", "L$1", "I$2", "I$3", "Z$0"}, v = 1)
    static final class g extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.G(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$initialize$1", f = "DefaultOneTrustManager.kt", i = {1}, l = {132, 136}, m = "invokeSuspend", n = {"syncEnabled"}, s = {"Z$0"}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        boolean Z$0;
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r1.G(r4) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            a aVar = a.this;
            aVar.L(aVar.oneTrustSdkFactory.a());
            com.disney.wdpro.park.onetrust.i iVar = a.this.oneTrustSyncFeatureToggle;
            this.label = 1;
            obj = iVar.a(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue && a.this.authenticationManager.isUserAuthenticated()) {
                a.this.b();
            } else {
                a aVar2 = a.this;
                this.Z$0 = zBooleanValue;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"com/disney/wdpro/park/onetrust/a$i", "Lcom/disney/wdpro/park/onetrust/d$a;", "", "b", "()V", "a", "", "purposeId", "", "consentStatus", "c", "(Ljava/lang/String;I)V", "d", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i implements com.disney.wdpro.park.onetrust.d.a {
        i() {
        }

        @Override // com.disney.wdpro.park.onetrust.d.a
        public void a() {
            a.this.Q();
        }

        @Override // com.disney.wdpro.park.onetrust.d.a
        public void b() {
            OTPublishersHeadlessSDK otPublishersHeadlessSDK = a.this.getOtPublishersHeadlessSDK();
            if (otPublishersHeadlessSDK != null) {
                a.this.currentConsentStatus = otPublishersHeadlessSDK.getConsentStatusForGroupId("C0004");
            }
            a.this.R();
        }

        @Override // com.disney.wdpro.park.onetrust.d.a
        public void c(String purposeId, int consentStatus) {
            a.this.currentConsentStatus = consentStatus;
            a.this.O(consentStatus);
        }

        @Override // com.disney.wdpro.park.onetrust.d.a
        public void d() {
            a.this.P();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {}, l = {256}, m = "isUserUnderAge", n = {}, s = {}, v = 1)
    static final class j extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.I(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$saveDefaultTeenConsent$1", f = "DefaultOneTrustManager.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                this.label = 1;
                if (aVar.J(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {}, l = {271}, m = "saveDefaultTeenConsentInternal", n = {}, s = {}, v = 1)
    static final class l extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.J(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0, 0}, l = {509}, m = "startSdk-gIAlu-s", n = {"otSdkParams", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"}, v = 1)
    static final class m extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objM = a.this.M(null, this);
            return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Result.box-impl(objM);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/park/onetrust/a$n", "Lcom/onetrust/otpublishers/headless/Public/OTCallback;", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "otResponse", "", "onSuccess", "(Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;)V", "onFailure", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class n implements OTCallback {
        final /* synthetic */ kotlinx.coroutines.n<Result<? extends OTResponse>> $cont;

        n(kotlinx.coroutines.n<? super Result<? extends OTResponse>> nVar) {
            this.$cont = nVar;
        }

        public void onFailure(OTResponse otResponse) {
            Intrinsics.checkNotNullParameter(otResponse, "otResponse");
            String responseMessage = otResponse.getResponseMessage();
            Intrinsics.checkNotNullExpressionValue(responseMessage, "getResponseMessage(...)");
            b bVar = new b(responseMessage);
            if (this.$cont.isActive()) {
                kotlinx.coroutines.n<Result<? extends OTResponse>> nVar = this.$cont;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(bVar)))));
            }
        }

        public void onSuccess(OTResponse otResponse) {
            Intrinsics.checkNotNullParameter(otResponse, "otResponse");
            if (this.$cont.isActive()) {
                this.$cont.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(otResponse))));
            } else {
                new IllegalStateException();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0}, l = {365}, m = "syncGuardsPass", n = {"operationLabel"}, s = {"L$0"}, v = 1)
    static final class o extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.N(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$syncProfile$newJob$1", f = "DefaultOneTrustManager.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new p(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                this.label = 1;
                if (aVar.E(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar, @NotNull LiveConfigurations liveConfigurations, @NotNull a90.b bVar, @NotNull z80.b bVar2, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.park.onetrust.l lVar, @NotNull com.disney.wdpro.park.onetrust.i iVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.park.onetrust.f fVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(bVar, "oneTrustFeatureToggle");
        Intrinsics.checkNotNullParameter(bVar2, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "oneTrustTokenApi");
        Intrinsics.checkNotNullParameter(iVar, "oneTrustSyncFeatureToggle");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(fVar, "oneTrustSdkFactory");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        this.context = context;
        this.parkAppConfiguration = nVar;
        this.liveConfigurations = liveConfigurations;
        this.oneTrustFeatureToggle = bVar;
        this.mapFeatureToggle = bVar2;
        this.analyticsHelper = kVar;
        this.oneTrustTokenApi = lVar;
        this.oneTrustSyncFeatureToggle = iVar;
        this.authenticationManager = authenticationManager;
        this.oneTrustSdkFactory = fVar;
        this.ioDispatcher = l0Var;
        this.disneyLocale = aVar;
        this.identityClient = identityClient;
        this.coroutineScope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
        this.syncJob = new AtomicReference<>(null);
        this.isCategoryReceiverRegistered = new AtomicBoolean(false);
        this.currentConsentStatus = -1;
        this.domainId = "";
        this.domainURL = "";
        this.languageCode = "";
        this.categoryReceiver = new c();
    }

    private final OTSdkParams B() {
        OTProfileSyncParams oTProfileSyncParamsBuild = this.oneTrustSdkFactory.b().setIdentifier("").build();
        Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuild, "build(...)");
        OTSdkParams oTSdkParamsBuild = this.oneTrustSdkFactory.c().setProfileSyncParams(oTProfileSyncParamsBuild).build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
        return oTSdkParamsBuild;
    }

    private final void C() {
        this.listener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r6 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(Continuation<? super Unit> continuation) {
        e eVar;
        Object objM;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.label = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objN = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objN);
            eVar.label = 1;
            objN = N("Clear profile sync", eVar);
            if (objN != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(objN);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objN);
            objM = ((Result) objN).unbox-impl();
        }
        if (Result.isSuccess-impl(objM)) {
            if (Result.isFailure-impl(objM)) {
                objM = null;
            }
            StringsKt.take(String.valueOf(objM), RESPONSE_LOG_MAX_LENGTH);
            K();
        } else {
            Exception exc = new Exception();
            Throwable th = Result.exceptionOrNull-impl(objM);
            Boxing.boxInt(yn.e.c(1, exc, "OneTrustManager: Clear profile sync re-init failed, error = " + (th != null ? th.getMessage() : null), new Object[0]));
        }
        return Unit.INSTANCE;
        if (!((Boolean) objN).booleanValue()) {
            return Unit.INSTANCE;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.clearOTSDKData();
        }
        OTSdkParams oTSdkParamsB = B();
        eVar.label = 2;
        objM = M(oTSdkParamsB, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0160, code lost:
    
        if (r14 == r1) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(Continuation<? super Unit> continuation) {
        f fVar;
        String userSwid;
        OneTrustTokenResult oneTrustTokenResult;
        String oneTrustToken;
        Object objM;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.label = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objN = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objN);
            fVar.label = 1;
            objN = N("Profile sync", fVar);
            if (objN != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(objN);
        } else if (i3 == 2) {
            userSwid = (String) fVar.L$0;
            ResultKt.throwOnFailure(objN);
            oneTrustTokenResult = (OneTrustTokenResult) objN;
            if (oneTrustTokenResult != null || (oneTrustToken = oneTrustTokenResult.getOneTrustToken()) == null || oneTrustToken.length() == 0) {
                new Exception();
                return Unit.INSTANCE;
            }
            String oneTrustToken2 = oneTrustTokenResult.getOneTrustToken();
            if (oneTrustToken2 == null) {
                oneTrustToken2 = "";
            }
            oneTrustTokenResult.getId();
            oneTrustTokenResult.getIdType();
            StringsKt.take(oneTrustToken2, 6);
            String id = oneTrustTokenResult.getId();
            if (id == null) {
                id = userSwid;
            } else {
                if (StringsKt.isBlank(id)) {
                    id = null;
                }
                if (id == null) {
                    id = userSwid;
                }
            }
            String idType = oneTrustTokenResult.getIdType();
            if (idType == null) {
                idType = "IdentityId";
            } else {
                if (StringsKt.isBlank(idType)) {
                    idType = null;
                }
                if (idType == null) {
                    idType = "IdentityId";
                }
            }
            OTProfileSyncParams oTProfileSyncParamsBuild = this.oneTrustSdkFactory.b().setSyncProfile("true").setSyncProfileAuth(oneTrustTokenResult.getOneTrustToken()).setIdentifier(id).setIdentifierType(idType).build();
            Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuild, "build(...)");
            OTSdkParams oTSdkParamsBuild = this.oneTrustSdkFactory.c().setProfileSyncParams(oTProfileSyncParamsBuild).shouldCreateProfile("true").build();
            Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
            fVar.L$0 = SpillingKt.nullOutSpilledVariable(userSwid);
            fVar.L$1 = SpillingKt.nullOutSpilledVariable(oneTrustTokenResult);
            fVar.L$2 = SpillingKt.nullOutSpilledVariable(oneTrustToken2);
            fVar.L$3 = SpillingKt.nullOutSpilledVariable(id);
            fVar.L$4 = SpillingKt.nullOutSpilledVariable(idType);
            fVar.L$5 = SpillingKt.nullOutSpilledVariable(oTProfileSyncParamsBuild);
            fVar.L$6 = SpillingKt.nullOutSpilledVariable(oTSdkParamsBuild);
            fVar.label = 3;
            objM = M(oTSdkParamsBuild, fVar);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objN);
            objM = ((Result) objN).unbox-impl();
        }
        if (Result.isSuccess-impl(objM)) {
            StringsKt.take(String.valueOf(Result.isFailure-impl(objM) ? null : objM), RESPONSE_LOG_MAX_LENGTH);
            K();
        } else {
            Exception exc = new Exception();
            Throwable th = Result.exceptionOrNull-impl(objM);
            Boxing.boxInt(yn.e.c(1, exc, "OneTrustManager: Profile sync failed, error = " + (th != null ? th.getMessage() : null), new Object[0]));
        }
        return Unit.INSTANCE;
        if (!((Boolean) objN).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!this.authenticationManager.isUserAuthenticated()) {
            new Exception();
            return Unit.INSTANCE;
        }
        userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0) {
            new Exception();
            return Unit.INSTANCE;
        }
        com.disney.wdpro.park.onetrust.l lVar = this.oneTrustTokenApi;
        fVar.L$0 = userSwid;
        fVar.label = 2;
        objN = lVar.b(fVar);
        if (objN != coroutine_suspended) {
            oneTrustTokenResult = (OneTrustTokenResult) objN;
            if (oneTrustTokenResult != null) {
            }
            new Exception();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d4 -> B:44:0x00d5). Please report as a decompilation issue!!! */
    public final Object G(Continuation<? super Unit> continuation) {
        g gVar;
        int i2;
        int i3;
        Object obj;
        int i4;
        int i5;
        int i6;
        int i7;
        Throwable th;
        String message;
        boolean zContains;
        Object objM;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i8 = gVar.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                gVar.label = i8 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj2 = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = gVar.label;
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj2);
            i2 = 3;
            i3 = 0;
            if (i3 < i2) {
                return Unit.INSTANCE;
            }
            OTSdkParams oTSdkParamsB = B();
            gVar.L$0 = null;
            gVar.L$1 = null;
            gVar.I$0 = i2;
            gVar.I$1 = i3;
            gVar.I$2 = i3;
            gVar.I$3 = 0;
            gVar.label = 1;
            objM = M(oTSdkParamsB, gVar);
            if (objM != coroutine_suspended) {
                i4 = i2;
                obj = objM;
                i7 = i3;
                i5 = i7;
                i6 = 0;
                if (Result.isSuccess-impl(obj)) {
                    StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), RESPONSE_LOG_MAX_LENGTH);
                    K();
                    return Unit.INSTANCE;
                }
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                if (message == null) {
                    message = "";
                }
                zContains = StringsKt.contains(message, INIT_RETRYABLE_ERROR_SUBSTRING, true);
                if (zContains) {
                }
                new Exception();
                this.otPublishersHeadlessSDK = null;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            int i10 = gVar.I$3;
            int i11 = gVar.I$2;
            int i12 = gVar.I$1;
            i4 = gVar.I$0;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
            i6 = i10;
            i7 = i12;
            i5 = i11;
            if (Result.isSuccess-impl(obj)) {
                StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), RESPONSE_LOG_MAX_LENGTH);
                K();
                return Unit.INSTANCE;
            }
            th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            if (message == null) {
                message = "";
            }
            zContains = StringsKt.contains(message, INIT_RETRYABLE_ERROR_SUBSTRING, true);
            if (zContains || i5 == 2) {
                new Exception();
                this.otPublishersHeadlessSDK = null;
                return Unit.INSTANCE;
            }
            gVar.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            gVar.L$1 = SpillingKt.nullOutSpilledVariable(message);
            gVar.I$0 = i4;
            gVar.I$1 = i7;
            gVar.I$2 = i5;
            gVar.I$3 = i6;
            gVar.Z$0 = zContains;
            gVar.label = 2;
            if (z0.b(2000L, gVar) != coroutine_suspended) {
                i2 = i4;
            }
            return coroutine_suspended;
        }
        if (i9 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i7 = gVar.I$1;
        int i13 = gVar.I$0;
        ResultKt.throwOnFailure(obj2);
        i2 = i13;
        i3 = i7 + 1;
        if (i3 < i2) {
            return Unit.INSTANCE;
        }
        OTSdkParams oTSdkParamsB2 = B();
        gVar.L$0 = null;
        gVar.L$1 = null;
        gVar.I$0 = i2;
        gVar.I$1 = i3;
        gVar.I$2 = i3;
        gVar.I$3 = 0;
        gVar.label = 1;
        objM = M(oTSdkParamsB2, gVar);
        if (objM != coroutine_suspended) {
            i4 = i2;
            obj = objM;
            i7 = i3;
            i5 = i7;
            i6 = 0;
            if (Result.isSuccess-impl(obj)) {
                StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), RESPONSE_LOG_MAX_LENGTH);
                K();
                return Unit.INSTANCE;
            }
            th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            if (message == null) {
                message = "";
            }
            zContains = StringsKt.contains(message, INIT_RETRYABLE_ERROR_SUBSTRING, true);
            if (zContains) {
            }
            new Exception();
            this.otPublishersHeadlessSDK = null;
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    private final void H() {
        com.disney.wdpro.park.onetrust.d dVar = new com.disney.wdpro.park.onetrust.d(new i());
        this.listener = dVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.addEventListener(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(Continuation<? super Boolean> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.label = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object guest$default = jVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.label;
        boolean z = false;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(guest$default);
                IdentityClient identityClient = this.identityClient;
                jVar.label = 1;
                guest$default = IdentityClient.getGuest$default(identityClient, false, jVar, 1, (Object) null);
                if (guest$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(guest$default);
            }
            Profile profile = ((IdentityGuest) guest$default).toProfile();
            if (profile != null && profile.isUnderAge()) {
                z = true;
            }
        } catch (IdentityException e2) {
            e2.getMessage();
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(Continuation<? super Unit> continuation) {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.label = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objI = lVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI);
            lVar.label = 1;
            objI = I(lVar);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        if (((Boolean) objI).booleanValue()) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.saveConsent("Preference Center - Reject All");
            }
            this.oneTrustFeatureToggle.a(false);
        }
        return Unit.INSTANCE;
    }

    private final void K() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            int consentStatusForGroupId = oTPublishersHeadlessSDK.getConsentStatusForGroupId("C0004");
            this.currentConsentStatus = consentStatusForGroupId;
            T(consentStatusForGroupId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(OTSdkParams oTSdkParams, Continuation<? super Result<? extends OTResponse>> continuation) {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.label = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objU = mVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objU);
            mVar.L$0 = oTSdkParams;
            mVar.I$0 = 0;
            mVar.label = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(mVar), 1);
            pVar.C();
            OTPublishersHeadlessSDK otPublishersHeadlessSDK = getOtPublishersHeadlessSDK();
            if (otPublishersHeadlessSDK == null) {
                Result.Companion companion = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("SDK not initialized"))))));
            } else {
                otPublishersHeadlessSDK.startSDK(this.domainURL, this.domainId, this.languageCode, oTSdkParams, new n(pVar));
            }
            objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(mVar);
            }
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objU);
        }
        return ((Result) objU).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, Continuation<? super Boolean> continuation) {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.label = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object objA = oVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.park.onetrust.i iVar = this.oneTrustSyncFeatureToggle;
            oVar.L$0 = str;
            oVar.label = 1;
            objA = iVar.a(oVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        if (!((Boolean) objA).booleanValue()) {
            new Exception();
            return Boxing.boxBoolean(false);
        }
        if (this.otPublishersHeadlessSDK != null) {
            return Boxing.boxBoolean(true);
        }
        new Exception();
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(int status) {
        Companion companion = INSTANCE;
        HashMap mapD = companion.d();
        mapD.put(com.disney.wdpro.park.analytics.a.PERMISSION_STATE, companion.c(status));
        this.analyticsHelper.b(OT_ACTION_TOGGLE, mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        int i2 = this.currentConsentStatus;
        Companion companion = INSTANCE;
        HashMap mapD = companion.d();
        mapD.put(com.disney.wdpro.park.analytics.a.PERMISSION_STATE, companion.c(i2));
        mapD.put(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, OT_CONFIRM_CHOICE_PAGE_DETAILNAME);
        this.analyticsHelper.b(OT_ANALYTICS_ACTION_CONFIRM_CHOICES, mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        this.analyticsHelper.b(OT_ACTION_DISMISS, INSTANCE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R() {
        this.analyticsHelper.d(OT_ANALYTICS_STATE, a.class.getSimpleName(), INSTANCE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(int status) {
        boolean z = status == 1;
        this.oneTrustFeatureToggle.a(z);
        this.mapFeatureToggle.b(z);
    }

    private final void T(int status) {
        if ((status == 1) != this.oneTrustFeatureToggle.b()) {
            S(status);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: F, reason: from getter */
    public final OTPublishersHeadlessSDK getOtPublishersHeadlessSDK() {
        return this.otPublishersHeadlessSDK;
    }

    public final void L(@Nullable OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.otPublishersHeadlessSDK = oTPublishersHeadlessSDK;
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void a() {
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new k(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void b() {
        f2 andSet = this.syncJob.getAndSet(null);
        if (andSet != null) {
            f2.a.b(andSet, (CancellationException) null, 1, (Object) null);
        }
        this.syncJob.set(kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new p(null), 3, (Object) null));
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void c(@NotNull androidx.appcompat.app.d activity, @NotNull String category) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(category, ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM);
        if (!d() || this.isCategoryReceiverRegistered.get()) {
            return;
        }
        H();
        IntentFilter intentFilter = new IntentFilter(category);
        if (Build.VERSION.SDK_INT >= 33) {
            activity.registerReceiver(this.categoryReceiver, intentFilter, 2);
        } else {
            activity.registerReceiver(this.categoryReceiver, intentFilter);
        }
        this.isCategoryReceiverRegistered.set(true);
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public boolean d() {
        return this.otPublishersHeadlessSDK != null && this.liveConfigurations.isOneTrustEnabled();
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void e() {
        f2 andSet = this.syncJob.getAndSet(null);
        if (andSet != null) {
            f2.a.b(andSet, (CancellationException) null, 1, (Object) null);
        }
        this.syncJob.set(kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new d(null), 3, (Object) null));
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void f(@NotNull androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.showPreferenceCenterUI(activity);
        }
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void g(@NotNull androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (d() && this.isCategoryReceiverRegistered.get()) {
                this.isCategoryReceiverRegistered.set(false);
                activity.unregisterReceiver(this.categoryReceiver);
                C();
            }
        } catch (Exception unused) {
            this.isCategoryReceiverRegistered.get();
        }
    }

    @Override // com.disney.wdpro.park.onetrust.e
    public void initialize() {
        s sVarA = this.parkAppConfiguration.a();
        Intrinsics.checkNotNull(sVarA, "null cannot be cast to non-null type com.disney.wdpro.park.settings.OneTrustBuildConfig");
        s sVar = sVarA;
        this.domainId = sVar.e();
        this.domainURL = sVar.d();
        String strA = this.disneyLocale.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getLanguage(...)");
        this.languageCode = strA;
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new h(null), 3, (Object) null);
    }
}
