package x20;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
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
import y20.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000Å\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u0001q\b\u0007\u0018\u0000 t2\u00020\u0001:\u0002?FBs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\"\u001a\u00020!H\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u001eH\u0002¢\u0006\u0004\b0\u0010*J\u0010\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b2\u0010 J\u0010\u00103\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b3\u0010 J\u000f\u00104\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u0010*J\u000f\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b5\u0010*J\u000f\u00106\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u0010*J\u000f\u00107\u001a\u00020\u001eH\u0002¢\u0006\u0004\b7\u0010*J\u0017\u00108\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b8\u0010.J\u0018\u0010;\u001a\u0002012\u0006\u0010:\u001a\u000209H\u0082@¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b=\u0010 J\u000f\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b>\u0010*J\u000f\u0010?\u001a\u000201H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020A2\u0006\u0010E\u001a\u000209H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bH\u0010DJ\u000f\u0010I\u001a\u00020\u001eH\u0016¢\u0006\u0004\bI\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010TR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010UR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR*\u0010[\u001a\u0004\u0018\u00010Z8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b[\u0010\\\u0012\u0004\ba\u0010*\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010;R\u0016\u0010m\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010nR\u0016\u0010p\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"Lx20/a;", "Lx20/e;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lp80/b;", "oneTrustFeatureToggle", "Lo80/b;", "mapFeatureToggle", "Lqm/j;", "analyticsHelper", "Lx20/l;", "oneTrustTokenApi", "Lx20/i;", "oneTrustSyncFeatureToggle", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lx20/f;", "oneTrustSdkFactory", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lso/a;", "disneyLocale", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lp80/b;Lo80/b;Lqm/j;Lx20/l;Lx20/i;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lx20/f;Lkotlinx/coroutines/l0;Lso/a;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)V", "", "B", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "otSdkParams", "Lkotlin/Result;", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "H", "(Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "F", "()V", "", "status", "P", "(I)V", "O", "C", "", "D", "E", "y", "N", "M", "L", "K", "", "operationLabel", "I", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "initialize", "b", "()Z", "Landroidx/appcompat/app/d;", "activity", "c", "(Landroidx/appcompat/app/d;)V", "category", "a", "(Landroidx/appcompat/app/d;Ljava/lang/String;)V", "d", "J", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lp80/b;", "Lo80/b;", "Lqm/j;", "Lx20/l;", "Lx20/i;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lx20/f;", "Lkotlinx/coroutines/l0;", "Lso/a;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "A", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "G", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "getOtPublishersHeadlessSDK$park_lib_release$annotations", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/f2;", "syncJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lx20/d;", "listener", "Lx20/d;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCategoryReceiverRegistered", "Ljava/util/concurrent/atomic/AtomicBoolean;", "currentConsentStatus", "domainId", "Ljava/lang/String;", "domainURL", "languageCode", "x20/a$c", "categoryReceiver", "Lx20/a$c;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultOneTrustManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultOneTrustManager.kt\ncom/disney/wdpro/park/onetrust/DefaultOneTrustManager\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n426#2,11:509\n1#3:520\n*S KotlinDebug\n*F\n+ 1 DefaultOneTrustManager.kt\ncom/disney/wdpro/park/onetrust/DefaultOneTrustManager\n*L\n168#1:509,11\n*E\n"})
public final class a implements x20.e {
    private final qm.j analyticsHelper;
    private final AuthenticationManager authenticationManager;
    private final c categoryReceiver;
    private final Context context;
    private final p0 coroutineScope;
    private int currentConsentStatus;
    private final so.a disneyLocale;
    private String domainId;
    private String domainURL;
    private final IdentityClient identityClient;
    private final l0 ioDispatcher;
    private final AtomicBoolean isCategoryReceiverRegistered;
    private String languageCode;
    private x20.d listener;
    private final LiveConfigurations liveConfigurations;
    private final o80.b mapFeatureToggle;
    private final p80.b oneTrustFeatureToggle;
    private final x20.f oneTrustSdkFactory;
    private final x20.i oneTrustSyncFeatureToggle;
    private final x20.l oneTrustTokenApi;
    private volatile OTPublishersHeadlessSDK otPublishersHeadlessSDK;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final AtomicReference<f2> syncJob;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: x20.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u000eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u000eR\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Lx20/a$a;", "", "<init>", "()V", "", "status", "", "c", "(I)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "TAG", "Ljava/lang/String;", "RESPONSE_LOG_MAX_LENGTH", "I", "", "INIT_RETRY_DELAY_MS", "J", "INIT_MAX_RETRIES", "INIT_RETRYABLE_ERROR_SUBSTRING", "CONSENT_GIVEN", "CONSENT_NOT_GIVEN", "CONSENT_HAS_BEEN_NOT_COLLECTED", "OT_ANALYTICS_LINK_CATEGORY", "OT_ANALYTICS_STATE", "OT_ACTION_DISMISS", "OT_ACTION_TOGGLE", "OT_ANALYTICS_STATE_PAGE_DETAILNAME", "OT_ANALYTICS_ACTION_CONFIRM_CHOICES", "OT_CONFIRM_CHOICE_PAGE_DETAILNAME", "OT_ANALYTICS_PERMISSION_PREFIX", "OT_ANALYTICS_PERMISSION_ON", "OT_ANALYTICS_PERMISSION_OFF", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(int status) {
            String str = "MapsSharingPermission_" + (status == 1 ? "ON" : "OFF");
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HashMap<String, String> d() {
            return MapsKt.hashMapOf(new Pair[]{TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "MapPermissions"), TuplesKt.to("page.detailname", "Maps Notice of Right to Opt Out")});
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx20/a$b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "<init>", "(Ljava/lang/String;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    private static final class b extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"x20/a$c", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: x20.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$categoryReceiver$1$onReceive$1", f = "DefaultOneTrustManager.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0087a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Intent $intent;
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0087a(a aVar, Intent intent, Continuation<? super C0087a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$intent = intent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0087a(this.this$0, this.$intent, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
            
                if (r5.E(r4) == r0) goto L17;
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
                obj = aVar.D(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
                if (((Boolean) obj).booleanValue()) {
                    a aVar2 = this.this$0;
                    this.label = 2;
                } else {
                    this.this$0.O(this.$intent.getIntExtra("OTT_EVENT_STATUS", -1));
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
            kotlinx.coroutines.i.d(a.this.coroutineScope, (CoroutineContext) null, (r0) null, new C0087a(a.this, intent, null), 3, (Object) null);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, 2, 2, 2, 2, 2, 2, 2}, l = {384, 399, 428}, m = "doSyncProfile", n = {"swid", "swid", "tokenResult", "tokenStr", "identifier", "identifierType", "otProfileSyncParams", "otSdkParams"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class d extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.z(this);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {143, 158}, m = "initSdkWithRetry", n = {"attempt", "$i$a$-repeat-DefaultOneTrustManager$initSdkWithRetry$2", "result", "errorMsg", "attempt", "$i$a$-repeat-DefaultOneTrustManager$initSdkWithRetry$2", "isRetryable"}, s = {"I$2", "I$3", "L$0", "L$1", "I$2", "I$3", "Z$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class e extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.B(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$initialize$1", f = "DefaultOneTrustManager.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {132, 136}, m = "invokeSuspend", n = {"syncEnabled"}, s = {"Z$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        boolean Z$0;
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new f(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r1.B(r4) == r0) goto L20;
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
            aVar.G(aVar.oneTrustSdkFactory.a());
            x20.i iVar = a.this.oneTrustSyncFeatureToggle;
            this.label = 1;
            obj = iVar.a(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue && a.this.authenticationManager.isUserAuthenticated()) {
                a.this.J();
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

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"x20/a$g", "Lx20/d$a;", "", "b", "()V", "a", "", "purposeId", "", "consentStatus", "c", "(Ljava/lang/String;I)V", "d", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class g implements x20.d.a {
        g() {
        }

        @Override // x20.d.a
        public void a() {
            a.this.M();
        }

        @Override // x20.d.a
        public void b() {
            OTPublishersHeadlessSDK otPublishersHeadlessSDK = a.this.getOtPublishersHeadlessSDK();
            if (otPublishersHeadlessSDK != null) {
                a.this.currentConsentStatus = otPublishersHeadlessSDK.getConsentStatusForGroupId("C0004");
            }
            a.this.N();
        }

        @Override // x20.d.a
        public void c(String purposeId, int consentStatus) {
            a.this.currentConsentStatus = consentStatus;
            a.this.K(consentStatus);
        }

        @Override // x20.d.a
        public void d() {
            a.this.L();
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {}, l = {256}, m = "isUserUnderAge", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class h extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.D(this);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {}, l = {271}, m = "saveDefaultTeenConsentInternal", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class i extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.E(this);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0, 0}, l = {509}, m = "startSdk-gIAlu-s", n = {"otSdkParams", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class j extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objH = a.this.H(null, this);
            return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Result.box-impl(objH);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"x20/a$k", "Lcom/onetrust/otpublishers/headless/Public/OTCallback;", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "otResponse", "", "onSuccess", "(Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;)V", "onFailure", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class k implements OTCallback {
        final /* synthetic */ kotlinx.coroutines.n<Result<? extends OTResponse>> $cont;

        k(kotlinx.coroutines.n<? super Result<? extends OTResponse>> nVar) {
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

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager", f = "DefaultOneTrustManager.kt", i = {0}, l = {365}, m = "syncGuardsPass", n = {"operationLabel"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class l extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.I(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.DefaultOneTrustManager$syncProfile$newJob$1", f = "DefaultOneTrustManager.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                this.label = 1;
                if (aVar.z(this) == coroutine_suspended) {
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
    public a(Context context, com.disney.wdpro.commons.n nVar, LiveConfigurations liveConfigurations, p80.b bVar, o80.b bVar2, qm.j jVar, x20.l lVar, x20.i iVar, AuthenticationManager authenticationManager, x20.f fVar, @Named("ioDispatcher") l0 l0Var, so.a aVar, IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(bVar, "oneTrustFeatureToggle");
        Intrinsics.checkNotNullParameter(bVar2, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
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
        this.analyticsHelper = jVar;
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
    public final Object B(Continuation<? super Unit> continuation) {
        e eVar;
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
        Object objH;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i8 = eVar.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                eVar.label = i8 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj2 = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = eVar.label;
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj2);
            i2 = 3;
            i3 = 0;
            if (i3 < i2) {
                return Unit.INSTANCE;
            }
            OTSdkParams oTSdkParamsX = x();
            eVar.L$0 = null;
            eVar.L$1 = null;
            eVar.I$0 = i2;
            eVar.I$1 = i3;
            eVar.I$2 = i3;
            eVar.I$3 = 0;
            eVar.label = 1;
            objH = H(oTSdkParamsX, eVar);
            if (objH != coroutine_suspended) {
                i4 = i2;
                obj = objH;
                i7 = i3;
                i5 = i7;
                i6 = 0;
                if (Result.isSuccess-impl(obj)) {
                    StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), 60);
                    F();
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
                zContains = StringsKt.contains(message, "not reachable", true);
                if (zContains) {
                }
                new Exception();
                this.otPublishersHeadlessSDK = null;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            int i11 = eVar.I$3;
            int i12 = eVar.I$2;
            int i13 = eVar.I$1;
            i4 = eVar.I$0;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
            i6 = i11;
            i7 = i13;
            i5 = i12;
            if (Result.isSuccess-impl(obj)) {
                StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), 60);
                F();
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
            zContains = StringsKt.contains(message, "not reachable", true);
            if (zContains || i5 == 2) {
                new Exception();
                this.otPublishersHeadlessSDK = null;
                return Unit.INSTANCE;
            }
            eVar.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            eVar.L$1 = SpillingKt.nullOutSpilledVariable(message);
            eVar.I$0 = i4;
            eVar.I$1 = i7;
            eVar.I$2 = i5;
            eVar.I$3 = i6;
            eVar.Z$0 = zContains;
            eVar.label = 2;
            if (z0.b(2000L, eVar) != coroutine_suspended) {
                i2 = i4;
            }
            return coroutine_suspended;
        }
        if (i9 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i7 = eVar.I$1;
        int i14 = eVar.I$0;
        ResultKt.throwOnFailure(obj2);
        i2 = i14;
        i3 = i7 + 1;
        if (i3 < i2) {
            return Unit.INSTANCE;
        }
        OTSdkParams oTSdkParamsX2 = x();
        eVar.L$0 = null;
        eVar.L$1 = null;
        eVar.I$0 = i2;
        eVar.I$1 = i3;
        eVar.I$2 = i3;
        eVar.I$3 = 0;
        eVar.label = 1;
        objH = H(oTSdkParamsX2, eVar);
        if (objH != coroutine_suspended) {
            i4 = i2;
            obj = objH;
            i7 = i3;
            i5 = i7;
            i6 = 0;
            if (Result.isSuccess-impl(obj)) {
                StringsKt.take(String.valueOf(Result.isFailure-impl(obj) ? null : obj), 60);
                F();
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
            zContains = StringsKt.contains(message, "not reachable", true);
            if (zContains) {
            }
            new Exception();
            this.otPublishersHeadlessSDK = null;
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    private final void C() {
        x20.d dVar = new x20.d(new g());
        this.listener = dVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.addEventListener(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(Continuation<? super Boolean> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.label = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object guest$default = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.label;
        boolean z = false;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(guest$default);
                IdentityClient identityClient = this.identityClient;
                hVar.label = 1;
                guest$default = IdentityClient.getGuest$default(identityClient, false, hVar, 1, (Object) null);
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
    public final Object E(Continuation<? super Unit> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.label = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objD = iVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            iVar.label = 1;
            objD = D(iVar);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        if (((Boolean) objD).booleanValue()) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.saveConsent("Preference Center - Reject All");
            }
            this.oneTrustFeatureToggle.a(false);
        }
        return Unit.INSTANCE;
    }

    private final void F() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            int consentStatusForGroupId = oTPublishersHeadlessSDK.getConsentStatusForGroupId("C0004");
            this.currentConsentStatus = consentStatusForGroupId;
            P(consentStatusForGroupId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(OTSdkParams oTSdkParams, Continuation<? super Result<? extends OTResponse>> continuation) {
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
        Object objV = jVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objV);
            jVar.L$0 = oTSdkParams;
            jVar.I$0 = 0;
            jVar.label = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(jVar), 1);
            pVar.D();
            OTPublishersHeadlessSDK otPublishersHeadlessSDK = getOtPublishersHeadlessSDK();
            if (otPublishersHeadlessSDK == null) {
                Result.Companion companion = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("SDK not initialized"))))));
            } else {
                otPublishersHeadlessSDK.startSDK(this.domainURL, this.domainId, this.languageCode, oTSdkParams, new k(pVar));
            }
            objV = pVar.v();
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(jVar);
            }
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objV);
        }
        return ((Result) objV).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(String str, Continuation<? super Boolean> continuation) {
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
        Object objA = lVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            x20.i iVar = this.oneTrustSyncFeatureToggle;
            lVar.L$0 = str;
            lVar.label = 1;
            objA = iVar.a(lVar);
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
    public final void K(int status) {
        Companion companion = INSTANCE;
        HashMap mapD = companion.d();
        mapD.put("permission.state", companion.c(status));
        this.analyticsHelper.b("OptOutToggle", mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        int i2 = this.currentConsentStatus;
        Companion companion = INSTANCE;
        HashMap mapD = companion.d();
        mapD.put("permission.state", companion.c(i2));
        mapD.put("page.detailname", "Location Reminder");
        this.analyticsHelper.b("ConfirmChoices", mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        this.analyticsHelper.b("Dismiss", INSTANCE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        this.analyticsHelper.d("content/permissions/maps/noticetooptout", a.class.getSimpleName(), INSTANCE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(int status) {
        boolean z = status == 1;
        this.oneTrustFeatureToggle.a(z);
        this.mapFeatureToggle.b(z);
    }

    private final void P(int status) {
        if ((status == 1) != this.oneTrustFeatureToggle.b()) {
            O(status);
        }
    }

    private final OTSdkParams x() {
        OTProfileSyncParams oTProfileSyncParamsBuild = this.oneTrustSdkFactory.b().setIdentifier("").build();
        Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuild, "build(...)");
        OTSdkParams oTSdkParamsBuild = this.oneTrustSdkFactory.c().setProfileSyncParams(oTProfileSyncParamsBuild).build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
        return oTSdkParamsBuild;
    }

    private final void y() {
        this.listener = null;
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
    public final Object z(Continuation<? super Unit> continuation) {
        d dVar;
        String userSwid;
        OneTrustTokenResult oneTrustTokenResult;
        String oneTrustToken;
        Object objH;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.label = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objI = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI);
            dVar.label = 1;
            objI = I("Profile sync", dVar);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(objI);
        } else if (i3 == 2) {
            userSwid = (String) dVar.L$0;
            ResultKt.throwOnFailure(objI);
            oneTrustTokenResult = (OneTrustTokenResult) objI;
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
            dVar.L$0 = SpillingKt.nullOutSpilledVariable(userSwid);
            dVar.L$1 = SpillingKt.nullOutSpilledVariable(oneTrustTokenResult);
            dVar.L$2 = SpillingKt.nullOutSpilledVariable(oneTrustToken2);
            dVar.L$3 = SpillingKt.nullOutSpilledVariable(id);
            dVar.L$4 = SpillingKt.nullOutSpilledVariable(idType);
            dVar.L$5 = SpillingKt.nullOutSpilledVariable(oTProfileSyncParamsBuild);
            dVar.L$6 = SpillingKt.nullOutSpilledVariable(oTSdkParamsBuild);
            dVar.label = 3;
            objH = H(oTSdkParamsBuild, dVar);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
            objH = ((Result) objI).unbox-impl();
        }
        if (Result.isSuccess-impl(objH)) {
            StringsKt.take(String.valueOf(Result.isFailure-impl(objH) ? null : objH), 60);
            F();
        } else {
            Exception exc = new Exception();
            Throwable th = Result.exceptionOrNull-impl(objH);
            Boxing.boxInt(jr.e.b(1, exc, "OneTrustManager: Profile sync failed, error = " + (th != null ? th.getMessage() : null), new Object[0]));
        }
        return Unit.INSTANCE;
        if (!((Boolean) objI).booleanValue()) {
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
        x20.l lVar = this.oneTrustTokenApi;
        dVar.L$0 = userSwid;
        dVar.label = 2;
        objI = lVar.b(dVar);
        if (objI != coroutine_suspended) {
            oneTrustTokenResult = (OneTrustTokenResult) objI;
            if (oneTrustTokenResult != null) {
            }
            new Exception();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final OTPublishersHeadlessSDK getOtPublishersHeadlessSDK() {
        return this.otPublishersHeadlessSDK;
    }

    public final void G(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.otPublishersHeadlessSDK = oTPublishersHeadlessSDK;
    }

    public void J() {
        f2 andSet = this.syncJob.getAndSet(null);
        if (andSet != null) {
            f2.a.b(andSet, (CancellationException) null, 1, (Object) null);
        }
        this.syncJob.set(kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new m(null), 3, (Object) null));
    }

    @Override // x20.e
    public void a(androidx.appcompat.app.d activity, String category) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(category, "category");
        if (!b() || this.isCategoryReceiverRegistered.get()) {
            return;
        }
        C();
        IntentFilter intentFilter = new IntentFilter(category);
        if (Build.VERSION.SDK_INT >= 33) {
            activity.registerReceiver(this.categoryReceiver, intentFilter, 2);
        } else {
            activity.registerReceiver(this.categoryReceiver, intentFilter);
        }
        this.isCategoryReceiverRegistered.set(true);
    }

    @Override // x20.e
    public boolean b() {
        return this.otPublishersHeadlessSDK != null && this.liveConfigurations.isOneTrustEnabled();
    }

    @Override // x20.e
    public void c(androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.showPreferenceCenterUI(activity);
        }
    }

    @Override // x20.e
    public void d(androidx.appcompat.app.d activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (b() && this.isCategoryReceiverRegistered.get()) {
                this.isCategoryReceiverRegistered.set(false);
                activity.unregisterReceiver(this.categoryReceiver);
                y();
            }
        } catch (Exception unused) {
            this.isCategoryReceiverRegistered.get();
        }
    }

    @Override // x20.e
    public void initialize() {
        s sVarA = this.parkAppConfiguration.a();
        Intrinsics.checkNotNull(sVarA, "null cannot be cast to non-null type com.disney.wdpro.park.settings.OneTrustBuildConfig");
        s sVar = sVarA;
        this.domainId = sVar.e();
        this.domainURL = sVar.d();
        String strA = this.disneyLocale.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getLanguage(...)");
        this.languageCode = strA;
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new f(null), 3, (Object) null);
    }
}
