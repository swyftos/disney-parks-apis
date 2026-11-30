package com.disney.id.android.session;

import com.disney.id.android.SessionProvider;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.consenttoken.ConsentToken;
import com.disney.id.android.core.consenttoken.ConsentTokenResponse;
import com.disney.id.android.core.deviceregistration.Defaults;
import com.disney.id.android.core.deviceregistration.Fingerprint;
import com.disney.id.android.core.deviceregistration.OsDeviceId;
import com.disney.id.android.core.deviceregistration.RegisterIdentityDeviceResponse;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceKt;
import com.disney.id.android.core.deviceregistration.SessionProviderAttributeKeys;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.oidc.OIDCResult;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.ErrorResponsesList;
import com.disney.id.android.core.token.ErrorsResponseVariant;
import com.disney.id.android.core.token.JWT;
import com.disney.id.android.core.token.JWTBuilder;
import com.disney.id.android.core.token.RefreshTokenErrorHelperKt;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.user.User;
import com.disney.id.android.core.user.UserHolder;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.extensions.TokenResponseExtensionsKt;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.model.Detail;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Disclosure;
import com.disney.id.android.model.GetGuestResponse;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.GraphGuest;
import com.disney.id.android.model.GraphMutation;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.model.MarketingStatus;
import com.disney.id.android.model.RegisterDeviceMutation;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.StreamingTokenKt;
import com.disney.id.android.model.UpdateGuestResponse;
import com.disney.id.android.model.UpdateMarketingInput;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.Error;
import com.disney.id.android.network.ErrorExtensions;
import com.disney.id.android.network.GraphNetworkError;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.NetworkResponseKt;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import ln0.c0;
import ln0.h0;
import ln0.j0;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 á\u00022\u00020\u0001:\u0004á\u0002â\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JT\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00152\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\"\u001a\u0004\u0018\u00010!*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b-\u0010.J6\u0010/\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b/\u00100J>\u00105\u001a\u00020'2\b\u00101\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b5\u00106J.\u0010:\u001a\u0002092\b\u00107\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b:\u0010;J:\u0010D\u001a\u0002092\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010\f\u001a\u00020\u00042\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bD\u0010EJ)\u0010G\u001a\b\u0012\u0004\u0012\u0002090F2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bG\u0010HJ3\u0010L\u001a\u00020<2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0I2\u0006\u0010K\u001a\u00020<2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u0010MJ\u001b\u0010N\u001a\u00020'*\u0002092\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bN\u0010OJ'\u0010R\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020Q0P2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020<2\u0006\u0010T\u001a\u00020BH\u0002¢\u0006\u0004\bU\u0010VJ3\u0010\"\u001a\u0004\u0018\u00010X*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010YJ9\u0010\\\u001a\u00020'2\u0006\u00107\u001a\u00020\b2\b\u0010Z\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\\\u0010]J#\u0010`\u001a\u00020'2\u0006\u0010_\u001a\u00020^2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b`\u0010aJ\u001b\u0010b\u001a\u00020'2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bb\u0010)J)\u0010\"\u001a\u0004\u0018\u00010^*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010dJ)\u0010\"\u001a\u0004\u0018\u00010!*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010fJ!\u0010k\u001a\u00020j2\u0006\u0010h\u001a\u00020g2\b\u0010i\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bk\u0010lJ\u0011\u0010m\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bm\u0010nJ3\u0010t\u001a\u0004\u0018\u00010s*\u0010\u0012\u0004\u0012\u00020o\u0018\u00010\u001dj\u0004\u0018\u0001`p2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\bt\u0010uJ)\u0010w\u001a\u00020\u00152\u0006\u0010v\u001a\u00020<2\u0006\u0010,\u001a\u00020!2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bw\u0010xJ)\u0010y\u001a\u00020\u00152\u0006\u0010v\u001a\u00020<2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020>H\u0016¢\u0006\u0004\b{\u0010|J1\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010?\u001a\u00020>2\u0006\u0010}\u001a\u00020\u00152\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00150~H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J(\u0010\u0085\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0083\u00012\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000~H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020'H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0003J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0005\b\u0014\u0010\u0088\u0001J\u0015\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J&\u0010\u008c\u0001\u001a\u00020\u00152\b\u0010\u008a\u0001\u001a\u00030\u0089\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0012\u0010\u008e\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J&\u0010\u0092\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0091\u00010\u0090\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J'\u0010\u0094\u0001\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J'\u0010\u0096\u0001\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\b\u0096\u0001\u0010\u0095\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J8\u0010\u0099\u0001\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0005\b\u0099\u0001\u00100J-\u00107\u001a\u0002092\u0007\u0010\u009a\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b7\u0010;J1\u0010\u009b\u0001\u001a\u0002092\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J&\u0010\u009d\u0001\u001a\u00020\u00152\b\u0010v\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J'\u0010¡\u0001\u001a\u00020\u00152\b\u0010 \u0001\u001a\u00030\u009f\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\b¡\u0001\u0010¢\u0001J(\u0010¤\u0001\u001a\u00030£\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0006\b¤\u0001\u0010¥\u0001JB\u0010ª\u0001\u001a\u00030©\u00012\u0007\u0010¦\u0001\u001a\u00020\b2\u000f\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030§\u00010\u0090\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0006\bª\u0001\u0010«\u0001J&\u0010¬\u0001\u001a\u00020'2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0014\u0010¯\u0001\u001a\u00030®\u0001H\u0096@¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001c\u0010±\u0001\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b±\u0001\u0010\u0098\u0001J\u001c\u0010²\u0001\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b²\u0001\u0010\u0098\u0001J\u001c\u0010³\u0001\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b³\u0001\u0010\u0098\u0001J\u001c\u0010´\u0001\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b´\u0001\u0010\u0098\u0001J.\u0010·\u0001\u001a\u00020\u00152\u0007\u0010µ\u0001\u001a\u00020\b2\u0007\u0010¶\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0013\u0010¹\u0001\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0005\b¹\u0001\u0010nJ\u001c\u0010º\u0001\u001a\u00020'2\b\u0010v\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0014\u0010½\u0001\u001a\u00030¼\u0001H\u0096@¢\u0006\u0006\b½\u0001\u0010°\u0001J1\u0010À\u0001\u001a\u00020\u00192\b\u0010¿\u0001\u001a\u00030¾\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J1\u0010Ä\u0001\u001a\u00030Ã\u00012\u0007\u0010Â\u0001\u001a\u00020g2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J7\u0010Æ\u0001\u001a\u00020s2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J0\u0010È\u0001\u001a\u0002092\u0007\u0010µ\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0006\bÈ\u0001\u0010É\u0001J=\u0010Ì\u0001\u001a\u0002092\u0006\u0010\u000b\u001a\u00020\b2\f\u0010v\u001a\b0Ê\u0001j\u0003`Ë\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u001b\u0010Î\u0001\u001a\u00020'2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0005\bÎ\u0001\u0010)J*\u0010Ï\u0001\u001a\u00020\u00152\f\u0010v\u001a\b0Ê\u0001j\u0003`Ë\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001d\u0010Ñ\u0001\u001a\u00020'2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R1\u0010Û\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÛ\u0001\u0010Ü\u0001\u0012\u0005\bá\u0001\u0010\u0003\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R1\u0010ã\u0001\u001a\u00030â\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bã\u0001\u0010ä\u0001\u0012\u0005\bé\u0001\u0010\u0003\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R1\u0010ê\u0001\u001a\u00030â\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bê\u0001\u0010ä\u0001\u0012\u0005\bí\u0001\u0010\u0003\u001a\u0006\bë\u0001\u0010æ\u0001\"\u0006\bì\u0001\u0010è\u0001R(\u0010\u000b\u001a\u00030î\u00018\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\u000b\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010õ\u0001\u001a\u00030ô\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R'\u0010r\u001a\u00020q8\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\br\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R*\u0010\u0081\u0002\u001a\u00030\u0080\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002\"\u0006\b\u0085\u0002\u0010\u0086\u0002R*\u0010\u0088\u0002\u001a\u00030\u0087\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R*\u0010\u008f\u0002\u001a\u00030\u008e\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R*\u0010\u0096\u0002\u001a\u00030\u0095\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010\u0097\u0002\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R*\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R1\u0010£\u0002\u001a\u00030\u0087\u00028\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b£\u0002\u0010\u0089\u0002\u0012\u0005\b¦\u0002\u0010\u0003\u001a\u0006\b¤\u0002\u0010\u008b\u0002\"\u0006\b¥\u0002\u0010\u008d\u0002R1\u0010§\u0002\u001a\u00030\u0087\u00028\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b§\u0002\u0010\u0089\u0002\u0012\u0005\bª\u0002\u0010\u0003\u001a\u0006\b¨\u0002\u0010\u008b\u0002\"\u0006\b©\u0002\u0010\u008d\u0002R!\u0010\u00ad\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¬\u00020«\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R*\u0010°\u0002\u001a\u00030¯\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R*\u0010·\u0002\u001a\u00030¶\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R*\u0010¾\u0002\u001a\u00030½\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¾\u0002\u0010¿\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002\"\u0006\bÂ\u0002\u0010Ã\u0002R*\u0010Å\u0002\u001a\u00030Ä\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÅ\u0002\u0010Æ\u0002\u001a\u0006\bÇ\u0002\u0010È\u0002\"\u0006\bÉ\u0002\u0010Ê\u0002R*\u0010Ì\u0002\u001a\u00030Ë\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÌ\u0002\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002\"\u0006\bÐ\u0002\u0010Ñ\u0002R \u0010Ò\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b0«\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0002\u0010®\u0002R$\u0010G\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010F0«\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010®\u0002R\u0018\u0010Ô\u0002\u001a\u00030Ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0002\u0010Õ\u0002R\u0018\u0010×\u0002\u001a\u00030Ö\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0002\u0010Ø\u0002R\u001f\u0010Û\u0002\u001a\n\u0012\u0005\u0012\u00030Ú\u00020Ù\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u001f\u0010à\u0002\u001a\n\u0012\u0005\u0012\u00030Ú\u00020Ý\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0002\u0010ß\u0002¨\u0006ã\u0002"}, d2 = {"Lcom/disney/id/android/session/IdentitySession;", "Lcom/disney/id/android/session/Session;", "<init>", "()V", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "", "clearUserData", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;)Ljava/lang/String;", "swid", "eventKey", "accessToken", "tokenScope", "Lcom/disney/id/android/session/ServiceUserResult;", "processGetUser", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUserBySwid", "Lcom/disney/id/android/core/user/User;", IdentityBridge.USER, "", "saveUserToStorage", "(Lcom/disney/id/android/core/user/User;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "saveToStorage", "Lcom/disney/id/android/session/ServiceGuestResult;", "processGetGuest", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/network/NetworkResponse$Success;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/GetGuestResponse;", "serviceEventKey", "apiEventKey", "Lcom/disney/id/android/core/guest/GuestWrapper;", "parseData", "(Lcom/disney/id/android/network/NetworkResponse$Success;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;)Lcom/disney/id/android/core/guest/GuestWrapper;", "enrichIdentityIfNeeded", "loadUserFromStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Z)Z", "", "enrichUserIdentityIfNeeded", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "migrateLegacyGuestToUser", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/core/user/User;", "guestWrapper", "saveGuestToStorage", "(Lcom/disney/id/android/core/guest/GuestWrapper;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "fetchUser", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "strategy", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "handleSessionFromResponse", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/DeviceRegistrationStrategy;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "sourceEventInfo", "Lcom/disney/id/android/session/TokenResult;", "performRefreshToken", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/token/Token;", "tokenUpdated", "", "expectedEpoch", "", "httpCode", "Lcom/disney/id/android/core/token/TokenResponse;", "responseBody", "recoverMissingGuest", "(Lcom/disney/id/android/core/token/Token;JLcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/Integer;Lcom/disney/id/android/core/token/TokenResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/w0;", "refreshTokenJob", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "", "headers", "newToken", "updateTokenRegionFromHeader", "(Ljava/util/Map;Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/core/token/Token;", "parseError", "(Lcom/disney/id/android/session/TokenResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/network/NetworkErrorResponse;", "shouldRetryTokenCall", "(Lcom/disney/id/android/network/NetworkResponse;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "tokenResponse", "processNewToken", "(Lcom/disney/id/android/core/token/TokenResponse;)Lcom/disney/id/android/core/token/Token;", "Lcom/disney/id/android/core/consenttoken/ConsentTokenResponse;", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "(Lcom/disney/id/android/network/NetworkResponse$Success;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/core/consenttoken/ConsentToken;", IdentityBridge.CONVERSATION_ID, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "revokeRefreshTokenRemotely", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", IdentityBridge.REGISTERED_DEVICE, "saveRegisteredDevice", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "removeRegisteredDeviceFromStorage", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", "(Lcom/disney/id/android/network/NetworkResponse$Success;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "Lcom/disney/id/android/model/UpdateGuestResponse;", "(Lcom/disney/id/android/network/NetworkResponse$Success;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/core/guest/GuestWrapper;", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "buDetails", "options", "Lcom/disney/id/android/model/UpdateMarketingInput;", "getNewsletterBodyForLoggedOutUser", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;)Lcom/disney/id/android/model/UpdateMarketingInput;", "getCountryCode", "()Ljava/lang/String;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/session/CheckAuthorizationResult;", "handleCheckAuthorizationGraphErrors", "(Lcom/disney/id/android/network/OrchestrationResponse;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/Telemetry;)Lcom/disney/id/android/session/CheckAuthorizationResult;", "token", "saveTokenAndGuestToStorage", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/core/guest/GuestWrapper;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "saveTokenAndUserToStorage", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/core/user/User;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "currentSessionEpoch", "()J", "advancesSession", "Lkotlin/Function0;", "persist", "Lcom/disney/id/android/session/CommitResult;", "commitIfCurrent", "(JZLkotlin/jvm/functions/Function0;)Lcom/disney/id/android/session/CommitResult;", "T", "block", "withCommitLock", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "close", "()Lcom/disney/id/android/core/user/User;", "Lcom/disney/id/android/core/guest/Guest;", "guest", "()Lcom/disney/id/android/core/guest/Guest;", "storeGuest", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "isLoggedIn", "()Z", "", "Lkotlin/Pair;", "telemetryStateSnapshot", "()Ljava/util/List;", "refreshGuest", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshUser", "loadGuestFromStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "fetchGuest", "refreshTokenString", "refreshTokenInStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTokenToStorage", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "Lcom/disney/id/android/core/oidc/OIDCResult;", "oidcResult", "storeSimplifiedLogin", "(Lcom/disney/id/android/core/oidc/OIDCResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/ConsentTokenResult;", "getConsentToken", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "Lcom/disney/id/android/model/MagicLinkClaim;", "additionalClaims", "Lcom/disney/id/android/session/GenerateMagicLinkResult;", "generateMagicLink", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;)V", "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "buildFingerprint", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRegisteredDeviceFromStorage", "loadDeviceTokenFromStorage", "loadStreamingGrantFromStorage", "loadStreamingTokenFromStorage", IdentityBiometricSupport.LOGIN_VALUE, "ssoToken", "persistSSOTokenForBiometrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "currentSSOIdToken", "setSSOIdToken", "(Ljava/lang/String;)V", "Lcom/disney/id/android/session/RegisterDeviceResult;", "registerDevice", "Lcom/disney/id/android/model/UpdateGuestRequest;", "guestUpdates", "updateGuest", "(Lcom/disney/id/android/model/UpdateGuestRequest;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDetails", "Lcom/disney/id/android/session/MarketingResult;", "updateMarketing", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAuthorization", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeSSOToken", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "upgradeLegacyStreamingToken", "(Ljava/lang/String;Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearLegacyStreamingToken", "saveLegacyStreamingToken", "(Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "upgradeLegacyStreamingTokenIfPresent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/user/UserHolder;", "userHolder", "Lcom/disney/id/android/core/user/UserHolder;", "getUserHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/user/UserHolder;", "setUserHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/user/UserHolder;)V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "setGson$IdentitySDK_release", "(Lcom/google/gson/Gson;)V", "getGson$IdentitySDK_release$annotations", "Lcom/disney/id/android/storage/LocalStorage;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getSecureStorage$IdentitySDK_release$annotations", "unsecureStorage", "getUnsecureStorage$IdentitySDK_release", "setUnsecureStorage$IdentitySDK_release", "getUnsecureStorage$IdentitySDK_release$annotations", "Lcom/disney/id/android/core/swid/SWID;", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Lkotlinx/coroutines/p0;", "defaultScope", "Lkotlinx/coroutines/p0;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/p0;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/p0;)V", "Lcom/disney/id/android/network/IdentityProviderService;", "identityProviderService", "Lcom/disney/id/android/network/IdentityProviderService;", "getIdentityProviderService$IdentitySDK_release", "()Lcom/disney/id/android/network/IdentityProviderService;", "setIdentityProviderService$IdentitySDK_release", "(Lcom/disney/id/android/network/IdentityProviderService;)V", "Lcom/disney/id/android/network/OrchestrationGraphService;", "graphService", "Lcom/disney/id/android/network/OrchestrationGraphService;", "getGraphService$IdentitySDK_release", "()Lcom/disney/id/android/network/OrchestrationGraphService;", "setGraphService$IdentitySDK_release", "(Lcom/disney/id/android/network/OrchestrationGraphService;)V", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "refreshTokenScope", "getRefreshTokenScope$IdentitySDK_release", "setRefreshTokenScope$IdentitySDK_release", "getRefreshTokenScope$IdentitySDK_release$annotations", "enrichScope", "getEnrichScope$IdentitySDK_release", "setEnrichScope$IdentitySDK_release", "getEnrichScope$IdentitySDK_release$annotations", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/f2;", "identityEnrichmentJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/core/token/TokenHolder;", "tokenHolder", "Lcom/disney/id/android/core/token/TokenHolder;", "getTokenHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/token/TokenHolder;", "setTokenHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/token/TokenHolder;)V", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "getSessionProviderHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "setSessionProviderHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "oidcHandler", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "getOidcHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/oidc/OIDCHandler;", "setOidcHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/oidc/OIDCHandler;)V", "Lcom/disney/id/android/network/ConnectivityMonitor;", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "getConnectivityMonitor$IdentitySDK_release", "()Lcom/disney/id/android/network/ConnectivityMonitor;", "setConnectivityMonitor$IdentitySDK_release", "(Lcom/disney/id/android/network/ConnectivityMonitor;)V", "ssoIdToken", "", "commitLock", "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicLong;", "sessionEpoch", "Ljava/util/concurrent/atomic/AtomicLong;", "Lln0/c0;", "Lcom/disney/id/android/core/state/IdentityEvent;", "_eventFlow", "Lln0/c0;", "Lln0/h0;", "getEventFlow", "()Lln0/h0;", "eventFlow", "Companion", "RefreshCommitOutcome", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentitySession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentitySession.kt\ncom/disney/id/android/session/IdentitySession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n+ 7 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 8 IdentitySession.kt\ncom/disney/id/android/session/IdentitySessionKt\n*L\n1#1,2465:1\n1761#2,3:2466\n1563#2:2560\n1634#2,3:2561\n1563#2:2631\n1634#2,3:2632\n774#2:2635\n865#2,2:2636\n1617#2,9:2638\n1869#2:2647\n1870#2:2649\n1626#2:2650\n220#3,9:2469\n220#3,9:2490\n220#3,9:2514\n220#3,9:2541\n220#3,9:2564\n220#3,9:2593\n220#3,9:2612\n220#3,9:2651\n220#3,9:2671\n220#3,9:2689\n15#4,2:2478\n17#4:2481\n18#4,6:2483\n15#4,3:2499\n18#4,6:2503\n15#4,9:2523\n15#4,3:2550\n18#4,6:2554\n15#4,3:2573\n18#4,6:2577\n15#4,3:2602\n18#4,6:2606\n15#4,3:2621\n18#4,6:2625\n15#4,3:2660\n18#4,6:2664\n15#4,9:2680\n15#4,9:2698\n1#5:2480\n1#5:2648\n225#6:2482\n225#6:2502\n225#6:2553\n225#6:2576\n225#6:2605\n225#6:2624\n225#6:2663\n91#7:2489\n111#7:2509\n111#7:2510\n111#7:2511\n91#7:2512\n91#7:2513\n91#7:2540\n111#7:2583\n111#7:2584\n91#7:2585\n111#7:2586\n111#7:2587\n111#7:2588\n111#7:2589\n101#7:2590\n91#7:2591\n91#7:2592\n111#7:2670\n91#7:2707\n91#7:2708\n91#7:2709\n2456#8,8:2532\n*S KotlinDebug\n*F\n+ 1 IdentitySession.kt\ncom/disney/id/android/session/IdentitySession\n*L\n356#1:2466,3\n1436#1:2560\n1436#1:2561,3\n1997#1:2631\n1997#1:2632,3\n2003#1:2635\n2003#1:2636,2\n2004#1:2638,9\n2004#1:2647\n2004#1:2649\n2004#1:2650\n503#1:2469,9\n566#1:2490,9\n934#1:2514,9\n1364#1:2541,9\n1452#1:2564,9\n1889#1:2593,9\n1960#1:2612,9\n2039#1:2651,9\n2127#1:2671,9\n2214#1:2689,9\n503#1:2478,2\n503#1:2481\n503#1:2483,6\n566#1:2499,3\n566#1:2503,6\n934#1:2523,9\n1364#1:2550,3\n1364#1:2554,6\n1452#1:2573,3\n1452#1:2577,6\n1889#1:2602,3\n1889#1:2606,6\n1960#1:2621,3\n1960#1:2625,6\n2039#1:2660,3\n2039#1:2664,6\n2127#1:2680,9\n2214#1:2698,9\n2004#1:2648\n503#1:2482\n566#1:2502\n1364#1:2553\n1452#1:2576\n1889#1:2605\n1960#1:2624\n2039#1:2663\n546#1:2489\n667#1:2509\n668#1:2510\n709#1:2511\n714#1:2512\n753#1:2513\n1236#1:2540\n1646#1:2583\n1665#1:2584\n1686#1:2585\n1698#1:2586\n1716#1:2587\n1729#1:2588\n1741#1:2589\n1755#1:2590\n1763#1:2591\n1798#1:2592\n2119#1:2670\n2284#1:2707\n2303#1:2708\n2322#1:2709\n1204#1:2532,8\n*E\n"})
public final class IdentitySession implements Session {
    public static final String FINGERPRINT_KEY = "fingerprint";
    public static final String KEY_SSO_TOKENS = "sso_tokens";
    public static final String LEGACY_DEVICEID_KEY = "device-id";
    private static final String REGION_HEADER = "x-bamtech-region";
    private static final String TAG = "IdentitySession";

    @Inject
    public ConnectivityMonitor connectivityMonitor;

    @Inject
    public p0 defaultScope;

    @Inject
    public p0 enrichScope;

    @Inject
    public OrchestrationGraphService graphService;

    @Inject
    public Gson gson;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public IdentityProviderService identityProviderService;

    @Inject
    public OIDCHandler oidcHandler;

    @Inject
    public p0 refreshTokenScope;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public SessionProviderHolder sessionProviderHolder;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public TokenHolder tokenHolder;

    @Inject
    public LocalStorage unsecureStorage;

    @Inject
    public UserHolder userHolder;
    public static final int $stable = 8;
    private final AtomicReference<f2> identityEnrichmentJob = new AtomicReference<>(null);
    private final AtomicReference<String> ssoIdToken = new AtomicReference<>(null);
    private final AtomicReference<w0<TokenResult>> refreshTokenJob = new AtomicReference<>(null);
    private final Object commitLock = new Object();
    private final AtomicLong sessionEpoch = new AtomicLong(0);
    private final c0<IdentityEvent> _eventFlow = j0.b(0, 0, (kn0.a) null, 7, (Object) null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/session/IdentitySession$RefreshCommitOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "STALE", "SAVE_FAILED", "GUEST_MISSING", "COMMITTED", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum RefreshCommitOutcome {
        STALE,
        SAVE_FAILED,
        GUEST_MISSING,
        COMMITTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RefreshCommitOutcome> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RefreshCommitOutcome.values().length];
            try {
                iArr[RefreshCommitOutcome.STALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RefreshCommitOutcome.SAVE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RefreshCommitOutcome.GUEST_MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RefreshCommitOutcome.COMMITTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$buildFingerprint$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0}, l = {1654}, m = "buildFingerprint", n = {"installId", "osDeviceIds", "metadata", "attributes", "sessionProvider"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.buildFingerprint(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$checkAuthorization$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {2040, 2479, 2040}, m = "checkAuthorization", n = {"telemetryEventKey", "identityOptions", "swid", "accessToken", "serviceEventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$checkAuthorization$checkAuthorizationResponse$1", "telemetryEventKey", "identityOptions", "swid", "accessToken", "serviceEventKey", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "telemetryEventKey", "identityOptions", "swid", "accessToken", "serviceEventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$checkAuthorization$checkAuthorizationResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02401 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C02401(Continuation<? super C02401> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.checkAuthorization(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$clearUserData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$clearUserData$2", f = "IdentitySession.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentitySession.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = IdentitySession.this._eventFlow;
                IdentityEvent identityEvent = IdentityEvent.ON_LOGOUT;
                this.label = 1;
                if (c0Var.emit(identityEvent, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$enrichUserIdentityIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$enrichUserIdentityIfNeeded$1", f = "IdentitySession.kt", i = {0, 0, 0}, l = {698}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-IdentitySession$enrichUserIdentityIfNeeded$1$1"}, s = {"L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nIdentitySession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentitySession.kt\ncom/disney/id/android/session/IdentitySession$enrichUserIdentityIfNeeded$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2465:1\n1#2:2466\n*E\n"})
    static final class C02411 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02411(TelemetryEventKey telemetryEventKey, Continuation<? super C02411> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02411 c02411 = IdentitySession.this.new C02411(this.$telemetryEventKey, continuation);
            c02411.L$0 = obj;
            return c02411;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentitySession identitySession = IdentitySession.this;
                    TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
                    Result.Companion companion = Result.Companion;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = Session.refreshUser$default(identitySession, null, telemetryEventKey, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.constructor-impl((ServiceUserResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$exchangeSSOToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2128, 2479, 2128, 2147}, m = "exchangeSSOToken", n = {IdentityBiometricSupport.LOGIN_VALUE, "telemetryEventKey", "identityOptions", "serviceEventKey", "ssoTokens", "ssoToken", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$exchangeSSOToken$result$tokenResponse$2", IdentityBiometricSupport.LOGIN_VALUE, "telemetryEventKey", "identityOptions", "serviceEventKey", "ssoTokens", "ssoToken", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", IdentityBiometricSupport.LOGIN_VALUE, "telemetryEventKey", "identityOptions", "serviceEventKey", "ssoTokens", "ssoToken", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$exchangeSSOToken$result$tokenResponse$2", IdentityBiometricSupport.LOGIN_VALUE, "telemetryEventKey", "identityOptions", "serviceEventKey", "ssoTokens", "ssoToken", "tokenResponse", "newToken", "tokenUpdated", "sessionData", "$i$a$-let-IdentitySession$exchangeSSOToken$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
    static final class C02421 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02421(Continuation<? super C02421> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.exchangeSSOToken(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$fetchGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0}, l = {780}, m = "fetchGuest", n = {"swid", "accessToken", "telemetryEventKey", "identityOptions", "eventKey", "tokenScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C02431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02431(Continuation<? super C02431> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.fetchGuest(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$fetchUser$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0}, l = {804}, m = "fetchUser", n = {"swid", "accessToken", "telemetryEventKey", "identityOptions", "eventKey", "tokenScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C02441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02441(Continuation<? super C02441> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.fetchUser(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$fetchUserBySwid$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {504, 2480, 504}, m = "fetchUserBySwid", n = {"swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$fetchUserBySwid$getUserGraphResponse$1", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$fetchUserBySwid$getUserGraphResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02451 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C02451(Continuation<? super C02451> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.fetchUserBySwid(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$generateMagicLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1453, 2484, 1453}, m = "generateMagicLink", n = {"reason", "additionalClaims", "telemetryEventKey", "identityOptions", "input", "mutation", "accessToken", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$generateMagicLink$magicLinkGraphResponse$1", "reason", "additionalClaims", "telemetryEventKey", "identityOptions", "input", "mutation", "accessToken", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "reason", "additionalClaims", "telemetryEventKey", "identityOptions", "input", "mutation", "accessToken", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$generateMagicLink$magicLinkGraphResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02461 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02461(Continuation<? super C02461> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.generateMagicLink(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$getConsentToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1365, 2479, 1365}, m = "getConsentToken", n = {"telemetryEventKey", "identityOptions", "serviceEventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$getConsentToken$consentTokenGraphResponse$1", "telemetryEventKey", "identityOptions", "serviceEventKey", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "telemetryEventKey", "identityOptions", "serviceEventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$getConsentToken$consentTokenGraphResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02471 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02471(Continuation<? super C02471> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.getConsentToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$handleSessionFromResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {852, 881}, m = "handleSessionFromResponse", n = {"session", "accessToken", "strategy", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "telemetryEventKey", "sessionProvider", "setSessionEventKey", "session", "accessToken", "strategy", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "telemetryEventKey", "sessionProvider", "setSessionEventKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class C02481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C02481(Continuation<? super C02481> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.handleSessionFromResponse(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$logout$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$logout$3", f = "IdentitySession.kt", i = {}, l = {1632}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TelemetryEventKey telemetryEventKey, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentitySession.this.new AnonymousClass3(this.$telemetryEventKey, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IdentitySession identitySession = IdentitySession.this;
                DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(identitySession.getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
                TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
                this.label = 1;
                if (identitySession.handleSessionFromResponse(null, null, deviceRegistrationStrategy, WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, telemetryEventKey, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$performRefreshToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {935, 2478, 935, 997, 1010}, m = "performRefreshToken", n = {UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "telemetryEventKey", "sourceEventInfo", "eventKey", "refreshTokenString", "connectivityMonitor$iv", "$completion$iv", "expectedEpoch", "$i$a$-let-IdentitySession$performRefreshToken$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$performRefreshToken$result$1$refreshTokenResponse$2", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "telemetryEventKey", "sourceEventInfo", "eventKey", "refreshTokenString", "connectivityMonitor$iv", "$completion$iv", "result$iv$iv", "expectedEpoch", "$i$a$-let-IdentitySession$performRefreshToken$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "telemetryEventKey", "sourceEventInfo", "eventKey", "refreshTokenString", "connectivityMonitor$iv", "$completion$iv", "expectedEpoch", "$i$a$-let-IdentitySession$performRefreshToken$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$performRefreshToken$result$1$refreshTokenResponse$2", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "telemetryEventKey", "sourceEventInfo", "eventKey", "refreshTokenString", "commitOutcome", "newToken", "tokenUpdated", "refreshTokenResponse", "expectedEpoch", "$i$a$-let-IdentitySession$performRefreshToken$result$1", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "telemetryEventKey", "sourceEventInfo", "eventKey", "refreshTokenString", "commitOutcome", "newToken", "tokenUpdated", "sessionData", "refreshTokenResponse", "expectedEpoch", "$i$a$-let-IdentitySession$performRefreshToken$result$1", "$i$a$-let-IdentitySession$performRefreshToken$result$1$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "I$0", "I$1"})
    static final class C02491 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$11;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02491(Continuation<? super C02491> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.performRefreshToken(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$processGetGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {568, 577, 2479, 568, 577}, m = "processGetGuest", n = {"swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "saveToStorage", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$processGetGuest$refreshGuestGraphResponse$1", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "saveToStorage", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$processGetGuest$refreshGuestGraphResponse$1", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "result$iv$iv", "saveToStorage", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "saveToStorage", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$processGetGuest$refreshGuestGraphResponse$1", "swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "connectivityMonitor$iv", "saveToStorage", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$processGetGuest$refreshGuestGraphResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02501 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02501(Continuation<? super C02501> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.processGetGuest(null, null, null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$processGetUser$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {466}, m = "processGetUser", n = {"swid", "eventKey", "identityOptions", "telemetryEventKey", "accessToken", "tokenScope", "expectedEpoch"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C02511 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02511(Continuation<? super C02511> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.processGetUser(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$recoverMissingGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1053, 1066}, m = "recoverMissingGuest", n = {"tokenUpdated", "eventKey", "httpCode", "responseBody", "swid", "expectedEpoch", "tokenUpdated", "eventKey", "httpCode", "responseBody", "swid", "guest", "sessionData", "expectedEpoch", "$i$a$-let-IdentitySession$recoverMissingGuest$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0"})
    static final class C02521 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C02521(Continuation<? super C02521> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.recoverMissingGuest(null, 0L, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0}, l = {432}, m = "refreshGuest", n = {"identityOptions", "telemetryEventKey", "eventKey", "tokenScope"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C02531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C02531(Continuation<? super C02531> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.refreshGuest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshTokenInStorage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0}, l = {1111}, m = "refreshTokenInStorage", n = {"telemetryEventKey", "sourceEventInfo", "accessToken", "tempRefreshTokenJob", "currentJob", "jobIsNotRunning"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
    static final class C02541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02541(Continuation<? super C02541> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.refreshTokenInStorage(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshTokenJob$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/session/TokenResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/id/android/session/TokenResult;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$refreshTokenJob$1", f = "IdentitySession.kt", i = {0}, l = {1126}, m = "invokeSuspend", n = {UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY}, s = {"L$0"})
    static final class C02551 extends SuspendLambda implements Function2<p0, Continuation<? super TokenResult>, Object> {
        final /* synthetic */ String $sourceEventInfo;
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02551(TelemetryEventKey telemetryEventKey, String str, Continuation<? super C02551> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
            this.$sourceEventInfo = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentitySession.this.new C02551(this.$telemetryEventKey, this.$sourceEventInfo, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Token token;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Stumper.Companion.d$default(Stumper.INSTANCE, IdentitySession.TAG, "Starting refresh token job", null, null, 12, null);
            Guest guest = IdentitySession.this.guest();
            String refreshToken$IdentitySDK_release = (guest == null || (token = guest.getToken()) == null) ? null : token.getRefreshToken$IdentitySDK_release();
            IdentitySession identitySession = IdentitySession.this;
            TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
            String str = this.$sourceEventInfo;
            this.L$0 = SpillingKt.nullOutSpilledVariable(refreshToken$IdentitySDK_release);
            this.label = 1;
            Object objPerformRefreshToken = identitySession.performRefreshToken(refreshToken$IdentitySDK_release, telemetryEventKey, str, this);
            return objPerformRefreshToken == coroutine_suspended ? coroutine_suspended : objPerformRefreshToken;
        }

        public final Object invoke(p0 p0Var, Continuation<? super TokenResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshUser$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0}, l = {448}, m = "refreshUser", n = {"identityOptions", "telemetryEventKey", "eventKey", "tokenScope"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C02561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C02561(Continuation<? super C02561> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.refreshUser(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$registerDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 1, 1}, l = {1795, 1803}, m = "registerDevice", n = {"serviceEventKey", "serviceEventKey", IdentitySession.FINGERPRINT_KEY}, s = {"L$0", "L$0", "L$1"})
    static final class C02571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02571(Continuation<? super C02571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.registerDevice(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$revokeRefreshTokenRemotely$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$revokeRefreshTokenRemotely$1", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1567, 2479, 1567}, m = "invokeSuspend", n = {"eventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$revokeRefreshTokenRemotely$1$response$1", "eventKey", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "eventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$revokeRefreshTokenRemotely$1$response$1"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    @SourceDebugExtension({"SMAP\nIdentitySession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentitySession.kt\ncom/disney/id/android/session/IdentitySession$revokeRefreshTokenRemotely$1\n+ 2 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 3 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 4 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,2465:1\n220#2,9:2466\n15#3,3:2475\n18#3,6:2479\n225#4:2478\n*S KotlinDebug\n*F\n+ 1 IdentitySession.kt\ncom/disney/id/android/session/IdentitySession$revokeRefreshTokenRemotely$1\n*L\n1566#1:2466,9\n1566#1:2475,3\n1566#1:2479,6\n1566#1:2478\n*E\n"})
    static final class C02581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ IdentityOptions $identityOptions;
        final /* synthetic */ String $info;
        final /* synthetic */ String $refreshToken;
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02581(String str, String str2, IdentityOptions identityOptions, String str3, Continuation<? super C02581> continuation) {
            super(2, continuation);
            this.$conversationId = str;
            this.$info = str2;
            this.$identityOptions = identityOptions;
            this.$refreshToken = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentitySession.this.new C02581(this.$conversationId, this.$info, this.$identityOptions, this.$refreshToken, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:18:0x0106  */
        /* JADX WARN: Code duplicated, block: B:19:0x010b  */
        /* JADX WARN: Code duplicated, block: B:23:0x0162  */
        /* JADX WARN: Code duplicated, block: B:26:0x0186  */
        /* JADX WARN: Code duplicated, block: B:28:0x0199  */
        /* JADX WARN: Code duplicated, block: B:30:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:31:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x01f4 -> B:11:0x0066). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 685
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.C02581.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$storeSimplifiedLogin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1286, 1339}, m = "storeSimplifiedLogin", n = {"oidcResult", "telemetryEventKey", "token", "inlineGuest", "swid", "expectedEpoch", "oidcResult", "telemetryEventKey", "token", "inlineGuest", "commitResult", "sessionData", "expectedEpoch", "$i$a$-let-IdentitySession$storeSimplifiedLogin$5"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0"})
    static final class C02591 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02591(Continuation<? super C02591> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.storeSimplifiedLogin(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$updateGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1890, 2479, 1890}, m = "updateGuest", n = {"guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$updateGuest$updateGuestResponse$1", "guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "query", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "query", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$updateGuest$updateGuestResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02601 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C02601(Continuation<? super C02601> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.updateGuest(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$updateMarketing$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1961, 2479, 1961}, m = "updateMarketing", n = {"updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$updateMarketing$updateMarketingResponse$1", "updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$updateMarketing$updateMarketingResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02611 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C02611(Continuation<? super C02611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.updateMarketing(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$upgradeLegacyStreamingToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2215, 2478, 2215, 2247}, m = "upgradeLegacyStreamingToken", n = {"swid", "token", "telemetryEventKey", "sourceEventInfo", "identityToken", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$upgradeLegacyStreamingToken$upgradeResponse$2", "swid", "token", "telemetryEventKey", "sourceEventInfo", "identityToken", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "swid", "token", "telemetryEventKey", "sourceEventInfo", "identityToken", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$upgradeLegacyStreamingToken$upgradeResponse$2", "swid", "token", "telemetryEventKey", "sourceEventInfo", "identityToken", "serviceEventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "upgradeResponse", "newToken", "tokenUpdated", "sessionData", "$i$a$-let-IdentitySession$upgradeLegacyStreamingToken$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class C02621 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02621(Continuation<? super C02621> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.upgradeLegacyStreamingToken(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$upgradeLegacyStreamingTokenIfPresent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {2376, 2401}, m = "upgradeLegacyStreamingTokenIfPresent", n = {"telemetryEventKey", "streamingToken", "identityToken", "swid", "isLegacyToken", "expectedEpoch", "telemetryEventKey", "streamingToken", "identityToken", "swid", "upgradeResult", "isLegacyToken", "expectedEpoch"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0"})
    static final class C02631 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02631(Continuation<? super C02631> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.upgradeLegacyStreamingTokenIfPresent(null, this);
        }
    }

    public IdentitySession() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final String clearUserData(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions) {
        Triple triple;
        Guest oneIDGuest;
        Token token;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Clearing user data (preserving device credentials)", null, null, 12, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.LOG_CLEAR_STORAGE, null, null, null, false, null, identityOptions, 124, null);
        synchronized (this.commitLock) {
            try {
                boolean zIsLoggedIn = isLoggedIn();
                User user = getUserHolder$IdentitySDK_release().get();
                String refreshToken$IdentitySDK_release = (user == null || (oneIDGuest = user.getOneIDGuest()) == null || (token = oneIDGuest.getToken()) == null) ? null : token.getRefreshToken$IdentitySDK_release();
                getUserHolder$IdentitySDK_release().set(null);
                this.ssoIdToken.set(null);
                List listListOf = CollectionsKt.listOf(new String[]{IdentityBridge.STREAMING_GRANT, IdentityBridge.STREAMING_TOKEN, IdentityBridge.DEVICE_TOKEN, IdentityBridge.REGISTERED_DEVICE});
                String clientId = getIdentityConfig$IdentitySDK_release().getClientId();
                Set<String> setKeySet = getSecureStorage$IdentitySDK_release().getAll().keySet();
                ArrayList arrayList = new ArrayList();
                for (String str : setKeySet) {
                    if (StringsKt.startsWith(str, clientId, true)) {
                        List list = listListOf;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (StringsKt.endsWith(str, (String) it.next(), true)) {
                                        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Preserving device-level credential: " + str, null, null, 12, null);
                                        break;
                                    }
                                }
                            }
                        }
                        LocalStorage.remove$default(getSecureStorage$IdentitySDK_release(), str, null, 2, null);
                        arrayList.add(str);
                        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Removed user-level data: " + str, null, null, 12, null);
                        break;
                    }
                }
                this.sessionEpoch.incrementAndGet();
                triple = new Triple(Boolean.valueOf(zIsLoggedIn), arrayList, refreshToken$IdentitySDK_release);
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
        List list2 = (List) triple.component2();
        String str2 = (String) triple.component3();
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "clearUserData(" + list2 + ")", false, null, 54, null);
        if (zBooleanValue) {
            getSwid$IdentitySDK_release().generateAnonymousSWID();
            i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
        }
        return str2;
    }

    static /* synthetic */ String clearUserData$default(IdentitySession identitySession, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identitySession.clearUserData(telemetryEventKey, identityOptions);
    }

    private final void enrichUserIdentityIfNeeded(TelemetryEventKey telemetryEventKey) {
        f2 andSet;
        User user = getUserHolder$IdentitySDK_release().get();
        if (user == null || !isLoggedIn() || user.getOneIDGuest() == null || user.getHasIdentityNode() || (andSet = this.identityEnrichmentJob.getAndSet(i.d(getEnrichScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C02411(telemetryEventKey, null), 3, (Object) null))) == null) {
            return;
        }
        f2.a.b(andSet, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object fetchUser(String str, String str2, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super ServiceUserResult> continuation) throws NoWhenBranchMatchedException {
        C02441 c02441;
        IdentitySession identitySession;
        TelemetryEventKey telemetryEventKey2;
        JWT jwtJwtFromString$IdentitySDK_release$default;
        List<String> scope;
        if (continuation instanceof C02441) {
            c02441 = (C02441) continuation;
            int i = c02441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02441.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                c02441 = identitySession.new C02441(continuation);
            }
        } else {
            identitySession = this;
            c02441 = identitySession.new C02441(continuation);
        }
        C02441 c02442 = c02441;
        Object obj = c02442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02442.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Fetching User", LogCategory.GUEST, null, 8, null);
            String strJoinToString$default = null;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_GET_GUEST, null, null, null, false, null, identityOptions, 124, null);
            if (str2 != null && (jwtJwtFromString$IdentitySDK_release$default = JWTBuilder.jwtFromString$IdentitySDK_release$default(new JWTBuilder(), str2, null, 2, null)) != null && (scope = jwtJwtFromString$IdentitySDK_release$default.getScope()) != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(scope, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            String str3 = strJoinToString$default;
            c02442.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02442.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02442.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02442.L$3 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c02442.L$4 = telemetryEventKeyStartEvent$default;
            c02442.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c02442.label = 1;
            IdentitySession identitySession2 = identitySession;
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            Object objFetchUserBySwid = identitySession2.fetchUserBySwid(str, telemetryEventKey2, identityOptions, telemetryEventKey, str2, str3, c02442);
            if (objFetchUserBySwid == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objFetchUserBySwid;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02442.L$4;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey2 = telemetryEventKey3;
        }
        ServiceUserResult serviceUserResult = (ServiceUserResult) obj;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return serviceUserResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x013c  */
    /* JADX WARN: Code duplicated, block: B:24:0x014a  */
    /* JADX WARN: Code duplicated, block: B:25:0x014f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0155  */
    /* JADX WARN: Code duplicated, block: B:29:0x0167  */
    /* JADX WARN: Code duplicated, block: B:32:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:41:0x025c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x025c -> B:17:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchUserBySwid(java.lang.String r28, com.disney.id.android.telemetry.TelemetryEventKey r29, com.disney.id.android.core.configuration.IdentityOptions r30, com.disney.id.android.telemetry.TelemetryEventKey r31, java.lang.String r32, java.lang.String r33, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ServiceUserResult> r34) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.fetchUserBySwid(java.lang.String, com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object fetchUserBySwid$default(IdentitySession identitySession, String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey2, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        return identitySession.fetchUserBySwid(str, telemetryEventKey, identityOptions, telemetryEventKey2, str2, str3, continuation);
    }

    private final String getCountryCode() {
        String region;
        Guest guest = guest();
        Profile profile = guest != null ? guest.getProfile() : null;
        if (profile != null && (region = profile.getRegion()) != null) {
            return region;
        }
        String countryCodeDetected = profile != null ? profile.getCountryCodeDetected() : null;
        return countryCodeDetected == null ? getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() : countryCodeDetected;
    }

    @Named(DIModule.ENRICH_SCOPE)
    public static /* synthetic */ void getEnrichScope$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.STANDARD_GSON)
    public static /* synthetic */ void getGson$IdentitySDK_release$annotations() {
    }

    private final UpdateMarketingInput getNewsletterBodyForLoggedOutUser(InlineNewsletterDetail buDetails, IdentityOptions options) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<Detail> details = buDetails.getDetails();
        if (details != null) {
            List<Detail> list = details;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Detail detail : list) {
                arrayList3.add(new MarketingStatus(detail.getCode(), detail.getChecked()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        List<Disclosure> disclosures = buDetails.getDisclosures();
        if (disclosures != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : disclosures) {
                if (Intrinsics.areEqual(((Disclosure) obj).getRequiresActiveConsent(), Boolean.FALSE)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                String disclosureCode = ((Disclosure) it.next()).getDisclosureCode();
                if (disclosureCode != null) {
                    arrayList5.add(disclosureCode);
                }
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        String email = buDetails.getEmail();
        if (email == null) {
            email = "";
        }
        String str = email;
        String countryCode = getCountryCode();
        if (countryCode == null) {
            countryCode = "US";
        }
        return new UpdateMarketingInput(str, countryCode, arrayList, arrayList2, buDetails.getCampaignId(), options != null ? options.getReportingSource$IdentitySDK_release() : null);
    }

    @Named(DIModule.REFRESH_TOKEN_SCOPE)
    public static /* synthetic */ void getRefreshTokenScope$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    private final CheckAuthorizationResult handleCheckAuthorizationGraphErrors(OrchestrationResponse<CheckAuthorizationResponse> orchestrationResponse, TelemetryEventKey telemetryEventKey, Telemetry telemetry) {
        Object next;
        TelemetryErrorCategory.Companion companion;
        ErrorExtensions extensions;
        List<Error> errors = orchestrationResponse != null ? orchestrationResponse.getErrors() : null;
        List<Error> list = errors;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = errors.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                companion = TelemetryErrorCategory.INSTANCE;
                extensions = ((Error) next).getExtensions();
            } while (companion.getByDescription$IdentitySDK_release(extensions != null ? extensions.getCategory() : null) != TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT);
            Error error = (Error) next;
            if (error != null) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "checkAuthorization // PPU Actionable Input Error: " + error, null, null, 12, null);
                TelemetryErrorCategory.Companion companion2 = TelemetryErrorCategory.INSTANCE;
                ErrorExtensions extensions2 = error.getExtensions();
                TelemetryErrorCategory byDescription$IdentitySDK_release = companion2.getByDescription$IdentitySDK_release(extensions2 != null ? extensions2.getCategory() : null);
                TelemetryErrorCode.Companion companion3 = TelemetryErrorCode.INSTANCE;
                ErrorExtensions extensions3 = error.getExtensions();
                TelemetryErrorCode byDescription$IdentitySDK_release2 = companion3.getByDescription$IdentitySDK_release(extensions3 != null ? extensions3.getCode() : null);
                String message = error.getMessage();
                ErrorExtensions extensions4 = error.getExtensions();
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, byDescription$IdentitySDK_release, byDescription$IdentitySDK_release2, "httpstatus(200),error(" + message + "),category(" + (extensions4 != null ? extensions4.getCategory() : null) + ")", null, null, 48, null);
                return new CheckAuthorizationResult(new InternalSDKError.Invalid(String.valueOf(error.getMessage())), byDescription$IdentitySDK_release, orchestrationResponse);
            }
            InternalSDKError graphErrors = NetworkResponseKt.parseGraphErrors(errors, telemetryEventKey, telemetry);
            if (graphErrors != null) {
                return new CheckAuthorizationResult(graphErrors, null, null, 6, null);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x014d  */
    /* JADX WARN: Code duplicated, block: B:34:0x018d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0193  */
    /* JADX WARN: Code duplicated, block: B:38:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0227  */
    /* JADX WARN: Code duplicated, block: B:48:0x028a  */
    /* JADX WARN: Code duplicated, block: B:49:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x0300  */
    /* JADX WARN: Code duplicated, block: B:57:0x035f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x014d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0193, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x01c9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x028a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x02ca, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x0300, please report this as an issue */
    public final Object handleSessionFromResponse(String str, String str2, DeviceRegistrationStrategy deviceRegistrationStrategy, String str3, TelemetryEventKey telemetryEventKey, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02481 c02481;
        IdentitySession identitySession;
        String str4;
        TelemetryEventKey telemetryEventKey2;
        TelemetryEventKey telemetryEventKey3;
        TelemetryEventKey telemetryEventKey4;
        TelemetryEventKey telemetryEventKey5;
        SIResult sIResult;
        TelemetryEventKey telemetryEventKey6;
        SIResult.Failure failure;
        SIResult sIResult2;
        TelemetryEventKey telemetryEventKey7;
        SIResult.Failure failure2;
        DeviceRegistrationStrategy deviceRegistrationStrategy2 = deviceRegistrationStrategy;
        String str5 = str3;
        if (continuation instanceof C02481) {
            c02481 = (C02481) continuation;
            int i = c02481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02481.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                c02481 = identitySession.new C02481(continuation);
            }
        } else {
            identitySession = this;
            c02481 = identitySession.new C02481(continuation);
        }
        Object session = c02481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02481.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(session);
            SessionProvider sessionProvider = identitySession.getSessionProviderHolder$IdentitySDK_release().get();
            if (sessionProvider == null) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "No SessionProvider available - skipping session update from " + str5, null, null, 12, null);
                return Unit.INSTANCE;
            }
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SESSION_PROVIDER_SET_SESSION, null, null, null, false, null, null, 252, null);
            if (str == null || str2 == null) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "handleSessionFromResponse: source=" + str5 + " (logout - passing null)", null, null, 12, null);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                c02481.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c02481.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c02481.L$2 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy2);
                c02481.L$3 = str5;
                c02481.L$4 = telemetryEventKey;
                c02481.L$5 = SpillingKt.nullOutSpilledVariable(sessionProvider);
                c02481.L$6 = telemetryEventKeyStartEvent$default;
                c02481.label = 2;
                session = sessionProvider.setSession(null, null, boolBoxBoolean, c02481);
                if (session != coroutine_suspended) {
                    str4 = str5;
                    telemetryEventKey2 = telemetryEventKey;
                    telemetryEventKey3 = telemetryEventKeyStartEvent$default;
                    sIResult2 = (SIResult) session;
                    if (sIResult2 instanceof SIResult.Success) {
                        Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully passed null session from " + str4 + " to SessionProvider (logout)", null, null, 12, null);
                        Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    } else {
                        telemetryEventKey7 = telemetryEventKey3;
                        if (sIResult2 instanceof SIResult.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        failure2 = (SIResult.Failure) sIResult2;
                        Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "SessionProvider rejected null session from " + str4 + ": " + failure2.getError().getCode(), null, null, 12, null);
                        if (telemetryEventKey2 != null) {
                            Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_null_rejected(" + failure2.getError().getCode() + ")", null, null, 48, null);
                        }
                        Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_null_rejected(" + failure2.getError().getCode() + ")", false, null, 48, null);
                    }
                }
            } else {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "handleSessionFromResponse: source=" + str5 + ", strategy=" + deviceRegistrationStrategy2, null, null, 12, null);
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                c02481.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c02481.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c02481.L$2 = deviceRegistrationStrategy2;
                c02481.L$3 = str5;
                c02481.L$4 = telemetryEventKey;
                c02481.L$5 = SpillingKt.nullOutSpilledVariable(sessionProvider);
                c02481.L$6 = telemetryEventKeyStartEvent$default;
                c02481.label = 1;
                session = sessionProvider.setSession(str, str2, boolBoxBoolean2, c02481);
                if (session != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey;
                    telemetryEventKey5 = telemetryEventKeyStartEvent$default;
                    sIResult = (SIResult) session;
                    if (sIResult instanceof SIResult.Success) {
                        Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully passed session from " + str5 + " to SessionProvider (strategy: " + deviceRegistrationStrategy2 + ")", null, null, 12, null);
                        Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    } else {
                        telemetryEventKey6 = telemetryEventKey5;
                        if (sIResult instanceof SIResult.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        failure = (SIResult.Failure) sIResult;
                        Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "SessionProvider rejected session from " + str5 + ": " + failure.getError().getCode(), null, null, 12, null);
                        if (telemetryEventKey4 != null) {
                            Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_rejected(" + failure.getError().getCode() + ")", null, null, 48, null);
                        }
                        Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_rejected(" + failure.getError().getCode() + ")", false, null, 48, null);
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            TelemetryEventKey telemetryEventKey8 = (TelemetryEventKey) c02481.L$6;
            TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c02481.L$4;
            String str6 = (String) c02481.L$3;
            DeviceRegistrationStrategy deviceRegistrationStrategy3 = (DeviceRegistrationStrategy) c02481.L$2;
            ResultKt.throwOnFailure(session);
            str5 = str6;
            deviceRegistrationStrategy2 = deviceRegistrationStrategy3;
            telemetryEventKey5 = telemetryEventKey8;
            telemetryEventKey4 = telemetryEventKey9;
            sIResult = (SIResult) session;
            if (sIResult instanceof SIResult.Success) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully passed session from " + str5 + " to SessionProvider (strategy: " + deviceRegistrationStrategy2 + ")", null, null, 12, null);
                Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
            } else {
                telemetryEventKey6 = telemetryEventKey5;
                if (sIResult instanceof SIResult.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                failure = (SIResult.Failure) sIResult;
                Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "SessionProvider rejected session from " + str5 + ": " + failure.getError().getCode(), null, null, 12, null);
                if (telemetryEventKey4 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_rejected(" + failure.getError().getCode() + ")", null, null, 48, null);
                }
                Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_rejected(" + failure.getError().getCode() + ")", false, null, 48, null);
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) c02481.L$6;
            TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c02481.L$4;
            str4 = (String) c02481.L$3;
            ResultKt.throwOnFailure(session);
            telemetryEventKey3 = telemetryEventKey10;
            telemetryEventKey2 = telemetryEventKey11;
            sIResult2 = (SIResult) session;
            if (sIResult2 instanceof SIResult.Success) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully passed null session from " + str4 + " to SessionProvider (logout)", null, null, 12, null);
                Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
            } else {
                telemetryEventKey7 = telemetryEventKey3;
                if (sIResult2 instanceof SIResult.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                failure2 = (SIResult.Failure) sIResult2;
                Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "SessionProvider rejected null session from " + str4 + ": " + failure2.getError().getCode(), null, null, 12, null);
                if (telemetryEventKey2 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_null_rejected(" + failure2.getError().getCode() + ")", null, null, 48, null);
                }
                Telemetry.finishEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "session_null_rejected(" + failure2.getError().getCode() + ")", false, null, 48, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean loadUserFromStorage(TelemetryEventKey telemetryEventKey, boolean enrichIdentityIfNeeded) {
        Guest oneIDGuest;
        Profile profile;
        String swid = null;
        Token token = (Token) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), null, Token.class, telemetryEventKey);
        User userFromJsonString = User.INSTANCE.fromJsonString((String) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.userKey(getIdentityConfig$IdentitySDK_release()), null, String.class, telemetryEventKey), getGson$IdentitySDK_release());
        if (userFromJsonString == null) {
            userFromJsonString = migrateLegacyGuestToUser(telemetryEventKey);
        }
        User userSplicingToken = userFromJsonString != null ? userFromJsonString.splicingToken(token) : null;
        if (userSplicingToken != null && (oneIDGuest = userSplicingToken.getOneIDGuest()) != null && (profile = oneIDGuest.getProfile()) != null) {
            swid = profile.getSwid();
        }
        if (token == null || swid == null) {
            return false;
        }
        getUserHolder$IdentitySDK_release().set(userSplicingToken);
        getSwid$IdentitySDK_release().set(swid);
        if (!enrichIdentityIfNeeded) {
            return true;
        }
        enrichUserIdentityIfNeeded(telemetryEventKey);
        return true;
    }

    private final User migrateLegacyGuestToUser(TelemetryEventKey telemetryEventKey) {
        Guest oneIdGuest;
        GuestWrapper guestWrapper = (GuestWrapper) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), null, GuestWrapper.class, telemetryEventKey);
        if (guestWrapper == null || (oneIdGuest = guestWrapper.getOneIdGuest()) == null) {
            return null;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Migrating legacy guest to user envelope", null, null, 12, null);
        User userFromGuest = User.INSTANCE.fromGuest(oneIdGuest, getGson$IdentitySDK_release());
        if (!getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.userKey(getIdentityConfig$IdentitySDK_release()), userFromGuest.tokenlessCopy().toJsonString(), String.class, telemetryEventKey)) {
            Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.USER_MIGRATION_FAILED, "error(userWriteFailed)", null, null, true, null, null, 216, null);
            return null;
        }
        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), telemetryEventKey);
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.USER_MIGRATION_COMPLETED, null, null, null, true, null, null, 220, null);
        return userFromGuest;
    }

    private final GuestWrapper parseData(NetworkResponse.Success<OrchestrationResponse<GetGuestResponse>> success, TelemetryEventKey telemetryEventKey, TelemetryEventKey telemetryEventKey2, String str) {
        com.disney.id.android.model.User getUserBySwid;
        GraphGuest user;
        GuestWrapper guestWrapper;
        GetGuestResponse data = success.getBody().getData();
        if (data != null && (getUserBySwid = data.getGetUserBySwid()) != null && (user = getUserBySwid.getUser()) != null && (guestWrapper = user.toGuestWrapper()) != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", str, null, 38, null);
            return guestWrapper;
        }
        Stumper.error$default(getStumper$IdentitySDK_release(), TAG, "getUserBySwid returned nil guest. scope=" + (str == null ? "none" : str), null, null, 12, null);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_MISSING_GUEST;
        Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "httpstatus(" + success.getCode() + "),missing(guest)", str, null, 32, null);
        if (telemetryEventKey2 == null) {
            return null;
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, "missing(guest)", str, null, 32, null);
        return null;
    }

    private final void parseError(TokenResult tokenResult, TelemetryEventKey telemetryEventKey) {
        InternalSDKError error = tokenResult.getError();
        if (error == null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "httpstatus(" + tokenResult.getErrorHttpCode() + ")", null, null, 54, null);
            return;
        }
        if (error instanceof InternalSDKError.NoConnectivity) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NO_CONNECTION, "httpstatus(" + tokenResult.getErrorHttpCode() + ")", null, null, 48, null);
            return;
        }
        if (error instanceof InternalSDKError.TokenMissing) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, "missing(refreshToken)", null, null, 48, null);
            return;
        }
        if (error instanceof InternalSDKError.SsoTokenMissing) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, ((InternalSDKError.SsoTokenMissing) tokenResult.getError()).getMessage(), null, null, 48, null);
            return;
        }
        if (error instanceof InternalSDKError.Invalid) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, ((InternalSDKError.Invalid) tokenResult.getError()).getMessage(), null, null, 48, null);
            return;
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "httpstatus(" + tokenResult.getErrorHttpCode() + ")", null, null, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:126:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:133:0x062c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0632  */
    /* JADX WARN: Code duplicated, block: B:31:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:33:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x01de  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x025f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0262  */
    /* JADX WARN: Code duplicated, block: B:44:0x028f  */
    /* JADX WARN: Code duplicated, block: B:46:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x02ff -> B:21:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object performRefreshToken(java.lang.String r43, com.disney.id.android.telemetry.TelemetryEventKey r44, java.lang.String r45, kotlin.coroutines.Continuation<? super com.disney.id.android.session.TokenResult> r46) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 1598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.performRefreshToken(java.lang.String, com.disney.id.android.telemetry.TelemetryEventKey, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x05be  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:29:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:31:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:35:0x0267  */
    /* JADX WARN: Code duplicated, block: B:49:0x0345  */
    /* JADX WARN: Code duplicated, block: B:51:0x0358  */
    /* JADX WARN: Code duplicated, block: B:54:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x040d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0416  */
    /* JADX WARN: Code duplicated, block: B:69:0x0477  */
    /* JADX WARN: Code duplicated, block: B:72:0x0481  */
    /* JADX WARN: Code duplicated, block: B:74:0x0492  */
    /* JADX WARN: Code duplicated, block: B:75:0x0499  */
    /* JADX WARN: Code duplicated, block: B:79:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x050f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0537  */
    /* JADX WARN: Code duplicated, block: B:89:0x053f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0560  */
    /* JADX WARN: Code duplicated, block: B:92:0x0571  */
    /* JADX WARN: Code duplicated, block: B:93:0x057c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0585  */
    /* JADX WARN: Code duplicated, block: B:96:0x058c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x03bf -> B:20:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processGetGuest(java.lang.String r32, com.disney.id.android.telemetry.TelemetryEventKey r33, com.disney.id.android.core.configuration.IdentityOptions r34, com.disney.id.android.telemetry.TelemetryEventKey r35, boolean r36, java.lang.String r37, java.lang.String r38, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ServiceGuestResult> r39) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.processGetGuest(java.lang.String, com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, boolean, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object processGetGuest$default(IdentitySession identitySession, String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey2, boolean z, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        return identitySession.processGetGuest(str, telemetryEventKey, identityOptions, telemetryEventKey2, z, str2, str3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object processGetUser(String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey2, String str2, String str3, Continuation<? super ServiceUserResult> continuation) throws NoWhenBranchMatchedException {
        C02511 c02511;
        final TelemetryEventKey telemetryEventKey3;
        long j;
        if (continuation instanceof C02511) {
            c02511 = (C02511) continuation;
            int i = c02511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02511.label = i - Integer.MIN_VALUE;
            } else {
                c02511 = new C02511(continuation);
            }
        } else {
            c02511 = new C02511(continuation);
        }
        C02511 c02512 = c02511;
        Object objFetchUserBySwid = c02512.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02512.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchUserBySwid);
            long jCurrentSessionEpoch = currentSessionEpoch();
            c02512.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02512.L$1 = telemetryEventKey;
            c02512.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c02512.L$3 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c02512.L$4 = SpillingKt.nullOutSpilledVariable(str2);
            c02512.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c02512.J$0 = jCurrentSessionEpoch;
            c02512.label = 1;
            objFetchUserBySwid = fetchUserBySwid(str, telemetryEventKey, identityOptions, telemetryEventKey2, str2, str3, c02512);
            if (objFetchUserBySwid == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey3 = telemetryEventKey;
            j = jCurrentSessionEpoch;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c02512.J$0;
            telemetryEventKey3 = (TelemetryEventKey) c02512.L$1;
            ResultKt.throwOnFailure(objFetchUserBySwid);
        }
        ServiceUserResult serviceUserResult = (ServiceUserResult) objFetchUserBySwid;
        final User user = serviceUserResult.getUser();
        if (user == null) {
            return serviceUserResult;
        }
        CommitResult commitResultCommitIfCurrent = commitIfCurrent(j, false, new Function0() { // from class: com.disney.id.android.session.e
            public final Object invoke() {
                return Boolean.valueOf(IdentitySession.processGetUser$lambda$4(this.a, user, telemetryEventKey3));
            }
        });
        if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
            return new ServiceUserResult(getUserHolder$IdentitySDK_release().get(), null);
        }
        if (!Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                return new ServiceUserResult(null, InternalSDKError.GuestMissing.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "refreshUser // session changed during fetch - discarding enriched user", null, null, 12, null);
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3.getConversationId(), EventAction.USER_ENRICH_DISCARDED_AFTER_CLEAR, "discarded(concurrentClear)", null, null, true, null, null, 216, null);
        return new ServiceUserResult(null, InternalSDKError.GuestMissing.INSTANCE);
    }

    static /* synthetic */ Object processGetUser$default(IdentitySession identitySession, String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey2, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        return identitySession.processGetUser(str, telemetryEventKey, identityOptions, telemetryEventKey2, str2, str3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean processGetUser$lambda$4(IdentitySession identitySession, User user, TelemetryEventKey telemetryEventKey) {
        return identitySession.saveUserToStorage(user, telemetryEventKey) && identitySession.loadUserFromStorage(telemetryEventKey, false);
    }

    private final Token processNewToken(TokenResponse tokenResponse) {
        return TokenResponse.toToken$default(tokenResponse, 0L, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object recoverMissingGuest(Token token, long j, TelemetryEventKey telemetryEventKey, Integer num, TokenResponse tokenResponse, Continuation<? super TokenResult> continuation) throws NoWhenBranchMatchedException {
        C02521 c02521;
        String subject;
        Token token2;
        TokenResponse tokenResponse2;
        long j2;
        final TelemetryEventKey telemetryEventKey2;
        String str;
        Integer num2;
        Token token3;
        Integer num3 = num;
        if (continuation instanceof C02521) {
            c02521 = (C02521) continuation;
            int i = c02521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02521.label = i - Integer.MIN_VALUE;
            } else {
                c02521 = new C02521(continuation);
            }
        } else {
            c02521 = new C02521(continuation);
        }
        C02521 c02522 = c02521;
        Object obj = c02522.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02522.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            JWT accessJWT$IdentitySDK_release = token.getAccessJWT$IdentitySDK_release();
            if (accessJWT$IdentitySDK_release == null || (subject = accessJWT$IdentitySDK_release.getSubject()) == null) {
                return new TokenResult(null, InternalSDKError.GuestMissing.INSTANCE, num3);
            }
            String accessToken = token.getAccessToken();
            token2 = token;
            c02522.L$0 = token2;
            c02522.L$1 = telemetryEventKey;
            c02522.L$2 = num3;
            tokenResponse2 = tokenResponse;
            c02522.L$3 = tokenResponse2;
            c02522.L$4 = SpillingKt.nullOutSpilledVariable(subject);
            j2 = j;
            c02522.J$0 = j2;
            c02522.label = 1;
            Object objFetchGuest = fetchGuest(subject, accessToken, telemetryEventKey, null, c02522);
            if (objFetchGuest != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey;
                str = subject;
                obj = objFetchGuest;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            long j3 = c02522.J$0;
            str = (String) c02522.L$4;
            TokenResponse tokenResponse3 = (TokenResponse) c02522.L$3;
            Integer num4 = (Integer) c02522.L$2;
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02522.L$1;
            Token token4 = (Token) c02522.L$0;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey2 = telemetryEventKey3;
            tokenResponse2 = tokenResponse3;
            num3 = num4;
            token2 = token4;
            j2 = j3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num2 = (Integer) c02522.L$2;
            token3 = (Token) c02522.L$0;
            ResultKt.throwOnFailure(obj);
        }
        num3 = num2;
        token2 = token3;
        return new TokenResult(token2, null, num3);
        final Guest guest = ((ServiceGuestResult) obj).getGuest();
        if (guest == null) {
            return new TokenResult(null, InternalSDKError.GuestMissing.INSTANCE, num3);
        }
        CommitResult commitResultCommitIfCurrent = commitIfCurrent(j2, false, new Function0() { // from class: com.disney.id.android.session.d
            public final Object invoke() {
                return Boolean.valueOf(IdentitySession.recoverMissingGuest$lambda$26(this.a, guest, telemetryEventKey2));
            }
        });
        if (!Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
            if (!Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
                if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                    return new TokenResult(token2, InternalSDKError.TokenMissing.INSTANCE, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "refreshToken // session changed while recovering missing guest (logout won) - discarding rotated token", null, null, 12, null);
            String refreshToken$IdentitySDK_release = token2.getRefreshToken$IdentitySDK_release();
            if (refreshToken$IdentitySDK_release != null) {
                revokeRefreshTokenRemotely$default(this, refreshToken$IdentitySDK_release, telemetryEventKey2.getConversationId(), null, "revoke(stale_rotated_token)", 4, null);
            }
            return new TokenResult(null, InternalSDKError.TokenMissing.INSTANCE, num3);
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "recovered(guest_fetch_on_refresh)", null, null, 54, null);
        String sessionData = TokenResponseExtensionsKt.getSessionData(tokenResponse2, getStumper$IdentitySDK_release(), getTelemetry$IdentitySDK_release(), telemetryEventKey2, TAG);
        if (sessionData != null) {
            String accessToken2 = token2.getAccessToken();
            DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
            c02522.L$0 = token2;
            c02522.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c02522.L$2 = num3;
            c02522.L$3 = SpillingKt.nullOutSpilledVariable(tokenResponse2);
            c02522.L$4 = SpillingKt.nullOutSpilledVariable(str);
            c02522.L$5 = SpillingKt.nullOutSpilledVariable(guest);
            c02522.L$6 = SpillingKt.nullOutSpilledVariable(sessionData);
            c02522.J$0 = j2;
            c02522.I$0 = 0;
            c02522.label = 2;
            if (handleSessionFromResponse(sessionData, accessToken2, deviceRegistrationStrategy, "refresh_token", telemetryEventKey2, c02522) != coroutine_suspended) {
                num2 = num3;
                token3 = token2;
                num3 = num2;
                token2 = token3;
            }
            return coroutine_suspended;
        }
        return new TokenResult(token2, null, num3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverMissingGuest$lambda$26(IdentitySession identitySession, Guest guest, TelemetryEventKey telemetryEventKey) {
        return identitySession.storeGuest(guest, telemetryEventKey) && identitySession.loadGuestFromStorage(telemetryEventKey);
    }

    private final w0<TokenResult> refreshTokenJob(TelemetryEventKey telemetryEventKey, String sourceEventInfo) {
        return i.b(getRefreshTokenScope$IdentitySDK_release(), (CoroutineContext) null, r0.LAZY, new C02551(telemetryEventKey, sourceEventInfo, null), 1, (Object) null);
    }

    private final void removeRegisteredDeviceFromStorage(TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Removing registeredDevice from storage", null, null, 12, null);
        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), eventKey);
    }

    static /* synthetic */ void removeRegisteredDeviceFromStorage$default(IdentitySession identitySession, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        identitySession.removeRegisteredDeviceFromStorage(telemetryEventKey);
    }

    private final void revokeRefreshTokenRemotely(String refreshToken, String conversationId, IdentityOptions identityOptions, String info) {
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C02581(conversationId, info, identityOptions, refreshToken, null), 3, (Object) null);
    }

    static /* synthetic */ void revokeRefreshTokenRemotely$default(IdentitySession identitySession, String str, String str2, IdentityOptions identityOptions, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        identitySession.revokeRefreshTokenRemotely(str, str2, identityOptions, str3);
    }

    private final boolean saveGuestToStorage(GuestWrapper guestWrapper, TelemetryEventKey eventKey) {
        User userFromGuest;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Saving user to storage", null, null, 12, null);
        Guest oneIdGuest = guestWrapper != null ? guestWrapper.getOneIdGuest() : null;
        if (oneIdGuest == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Attempt to save a null guest.", null, null, 12, null);
            return false;
        }
        User user = getUserHolder$IdentitySDK_release().get();
        if (user == null || (userFromGuest = user.settingGuest(oneIdGuest)) == null) {
            userFromGuest = User.INSTANCE.fromGuest(oneIdGuest, getGson$IdentitySDK_release());
        }
        boolean zPut = getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.userKey(getIdentityConfig$IdentitySDK_release()), userFromGuest.tokenlessCopy().toJsonString(), String.class, eventKey);
        if (zPut) {
            getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), eventKey);
            return zPut;
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to persist merged user; leaving legacy guest key in place.", null, null, 12, null);
        return zPut;
    }

    static /* synthetic */ boolean saveGuestToStorage$default(IdentitySession identitySession, GuestWrapper guestWrapper, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identitySession.saveGuestToStorage(guestWrapper, telemetryEventKey);
    }

    private final void saveRegisteredDevice(RegisteredDevice registeredDevice, TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Saving registeredDevice to storage", null, null, 12, null);
        getRegisteredDeviceHolder$IdentitySDK_release().set(registeredDevice);
        getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), registeredDevice, RegisteredDevice.class, eventKey);
    }

    static /* synthetic */ void saveRegisteredDevice$default(IdentitySession identitySession, RegisteredDevice registeredDevice, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        identitySession.saveRegisteredDevice(registeredDevice, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean saveTokenAndGuestToStorage(Token token, GuestWrapper guestWrapper, TelemetryEventKey eventKey) {
        return getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), token, Token.class, eventKey) && saveGuestToStorage(guestWrapper, eventKey) && loadGuestFromStorage(eventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean saveTokenAndUserToStorage(Token token, User user, TelemetryEventKey eventKey) {
        return getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), token, Token.class, eventKey) && saveUserToStorage(user, eventKey) && loadGuestFromStorage(eventKey);
    }

    public static /* synthetic */ boolean saveTokenToStorage$default(IdentitySession identitySession, Token token, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identitySession.saveTokenToStorage(token, telemetryEventKey);
    }

    private final boolean saveUserToStorage(User user, TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Saving user to storage", null, null, 12, null);
        boolean zPut = getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.userKey(getIdentityConfig$IdentitySDK_release()), user.tokenlessCopy().toJsonString(), String.class, eventKey);
        if (zPut) {
            getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), eventKey);
            return zPut;
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to persist user envelope; leaving legacy guest key in place.", null, null, 12, null);
        return zPut;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    private final boolean shouldRetryTokenCall(NetworkResponse<TokenResponse, NetworkErrorResponse> networkResponse, TelemetryEventKey telemetryEventKey) throws NoWhenBranchMatchedException {
        ErrorsResponseVariant error;
        List<ErrorResponsesList> errors;
        ErrorResponsesList errorResponsesList;
        String code;
        Error error2;
        ErrorExtensions extensions;
        Error error3;
        ErrorExtensions extensions2;
        String lowerCase;
        if (networkResponse instanceof NetworkResponse.Success) {
            return false;
        }
        if (!(networkResponse instanceof NetworkResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        NetworkResponse.Failure failure = (NetworkResponse.Failure) networkResponse;
        InternalSDKError error4 = failure.getError();
        if (error4 instanceof InternalSDKError.NoConnectivity) {
            return getConnectivityMonitor$IdentitySDK_release().hasConnectivity();
        }
        if (error4 instanceof InternalSDKError.Request) {
            Object data = ((InternalSDKError.Request) failure.getError()).getData();
            if (data instanceof NetworkErrorResponse) {
                code = ((NetworkErrorResponse) data).getError();
            } else if (data instanceof GraphNetworkError) {
                List<Error> errors2 = ((GraphNetworkError) data).getErrors();
                if (errors2 == null || (error3 = errors2.get(0)) == null || (extensions2 = error3.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions2.getCode();
                }
            } else if (data instanceof OrchestrationResponse) {
                List<Error> errors3 = ((OrchestrationResponse) data).getErrors();
                if (errors3 == null || (error2 = errors3.get(0)) == null || (extensions = error2.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions.getCode();
                }
            } else if (!(data instanceof RefreshTokenErrorResponseVariant) || (error = ((RefreshTokenErrorResponseVariant) data).getError()) == null || (errors = error.getErrors()) == null || (errorResponsesList = errors.get(0)) == null) {
                code = null;
            } else {
                code = errorResponsesList.getCode();
            }
            Set<String> errors_requiring_logout = RefreshTokenErrorHelperKt.getERRORS_REQUIRING_LOGOUT();
            if (code != null) {
                lowerCase = code.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (CollectionsKt.contains(errors_requiring_logout, lowerCase)) {
                Session.logout$default(this, telemetryEventKey, null, 2, null);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storeSimplifiedLogin$lambda$39(IdentitySession identitySession, TelemetryEventKey telemetryEventKey) {
        identitySession.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identitySession.getIdentityConfig$IdentitySDK_release()), telemetryEventKey);
        identitySession.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.userKey(identitySession.getIdentityConfig$IdentitySDK_release()), telemetryEventKey);
        return Unit.INSTANCE;
    }

    private final Token updateTokenRegionFromHeader(Map<String, String> headers, Token newToken, TelemetryEventKey eventKey) {
        Token token;
        String str = headers.get(REGION_HEADER);
        if (str != null && str.length() != 0) {
            return Token.copy$default(newToken, null, null, null, null, null, null, 0L, null, 0L, null, str, 1023, null);
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "refreshToken // onResponseSuccess // missing region header", null, null, 12, null);
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "missing(region)", null, null, 48, null);
        Guest guest = guest();
        String region = (guest == null || (token = guest.getToken()) == null) ? null : token.getRegion();
        return (region == null || region.length() == 0) ? newToken : Token.copy$default(newToken, null, null, null, null, null, null, 0L, null, 0L, null, region, 1023, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean upgradeLegacyStreamingTokenIfPresent$lambda$96(IdentitySession identitySession, Token token, GuestWrapper guestWrapper, TelemetryEventKey telemetryEventKey) {
        boolean zSaveTokenAndGuestToStorage = identitySession.saveTokenAndGuestToStorage(token, guestWrapper, telemetryEventKey);
        if (zSaveTokenAndGuestToStorage) {
            identitySession.clearLegacyStreamingToken(telemetryEventKey);
        }
        return zSaveTokenAndGuestToStorage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upgradeLegacyStreamingTokenIfPresent$lambda$98(IdentitySession identitySession, TelemetryEventKey telemetryEventKey) {
        identitySession.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identitySession.getIdentityConfig$IdentitySDK_release()), telemetryEventKey);
        identitySession.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.userKey(identitySession.getIdentityConfig$IdentitySDK_release()), telemetryEventKey);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0100  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.session.Session
    public Object buildFingerprint(Continuation<? super Fingerprint> continuation) {
        AnonymousClass1 anonymousClass1;
        IdentitySession identitySession;
        String lowerCase;
        Map mapEmptyMap;
        List list;
        SIResult sIResult;
        com.disney.id.android.core.deviceregistration.Metadata metadata;
        List list2;
        com.disney.id.android.core.deviceregistration.Metadata metadata2;
        Map map;
        Object obj;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                anonymousClass1 = identitySession.new AnonymousClass1(continuation);
            }
        } else {
            identitySession = this;
            anonymousClass1 = identitySession.new AnonymousClass1(continuation);
        }
        Object attributes = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(attributes);
            String str2 = (String) identitySession.getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.INSTALL_ID_KEY, null, String.class, null);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            List listListOf = lowerCase != null ? CollectionsKt.listOf(new OsDeviceId(lowerCase, Defaults.SDK_INSTALL_ID)) : null;
            com.disney.id.android.core.deviceregistration.Metadata metadata3 = new com.disney.id.android.core.deviceregistration.Metadata(false);
            mapEmptyMap = MapsKt.emptyMap();
            SessionProvider sessionProvider = identitySession.getSessionProviderHolder$IdentitySDK_release().get();
            if (sessionProvider != null) {
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(lowerCase);
                anonymousClass1.L$1 = listListOf;
                anonymousClass1.L$2 = metadata3;
                anonymousClass1.L$3 = mapEmptyMap;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(sessionProvider);
                anonymousClass1.label = 1;
                attributes = sessionProvider.getAttributes(anonymousClass1);
                if (attributes == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = listListOf;
                metadata2 = metadata3;
                map = mapEmptyMap;
            } else {
                list = listListOf;
                sIResult = null;
                metadata = metadata3;
            }
            if (sIResult instanceof SIResult.Success) {
                mapEmptyMap = (Map) ((SIResult.Success) sIResult).getValue();
            } else {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "buildFingerprint: No attributes available", null, null, 12, null);
            }
            String str3 = (String) identitySession.getSecureStorage$IdentitySDK_release().getOptional(LEGACY_DEVICEID_KEY, null, String.class, null);
            String clientId = identitySession.getIdentityConfig$IdentitySDK_release().getClientId();
            obj = mapEmptyMap.get(SessionProviderAttributeKeys.APPLICATION_RUNTIME.getValue());
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = mapEmptyMap.get(SessionProviderAttributeKeys.DEVICE_PROFILE.getValue());
            return new Fingerprint(null, null, null, null, null, str3, null, metadata, null, null, null, null, list, null, null, clientId, null, str, obj2 instanceof String ? (String) obj2 : null, 94047, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        map = (Map) anonymousClass1.L$3;
        metadata2 = (com.disney.id.android.core.deviceregistration.Metadata) anonymousClass1.L$2;
        list2 = (List) anonymousClass1.L$1;
        ResultKt.throwOnFailure(attributes);
        sIResult = (SIResult) attributes;
        mapEmptyMap = map;
        metadata = metadata2;
        list = list2;
        if (sIResult instanceof SIResult.Success) {
            mapEmptyMap = (Map) ((SIResult.Success) sIResult).getValue();
        } else {
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "buildFingerprint: No attributes available", null, null, 12, null);
        }
        String str4 = (String) identitySession.getSecureStorage$IdentitySDK_release().getOptional(LEGACY_DEVICEID_KEY, null, String.class, null);
        String clientId2 = identitySession.getIdentityConfig$IdentitySDK_release().getClientId();
        obj = mapEmptyMap.get(SessionProviderAttributeKeys.APPLICATION_RUNTIME.getValue());
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj3 = mapEmptyMap.get(SessionProviderAttributeKeys.DEVICE_PROFILE.getValue());
        return new Fingerprint(null, null, null, null, null, str4, null, metadata, null, null, null, null, list, null, null, clientId2, null, str, obj3 instanceof String ? (String) obj3 : null, 94047, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x014d  */
    /* JADX WARN: Code duplicated, block: B:28:0x015b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0162  */
    /* JADX WARN: Code duplicated, block: B:33:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:37:0x0205  */
    /* JADX WARN: Code duplicated, block: B:39:0x0218  */
    /* JADX WARN: Code duplicated, block: B:42:0x0279  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0279 -> B:17:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object checkAuthorization(com.disney.id.android.telemetry.TelemetryEventKey r27, com.disney.id.android.core.configuration.IdentityOptions r28, java.lang.String r29, java.lang.String r30, kotlin.coroutines.Continuation<? super com.disney.id.android.session.CheckAuthorizationResult> r31) {
        /*
            Method dump skipped, instruction units count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.checkAuthorization(com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.id.android.session.Session
    public void clearLegacyStreamingToken(TelemetryEventKey eventKey) {
        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.streamingTokenKey(getIdentityConfig$IdentitySDK_release()), eventKey);
        getTokenHolder$IdentitySDK_release().setStreamingToken(null);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Cleared legacy streaming token from storage and holder", null, null, 12, null);
    }

    @Override // com.disney.id.android.session.Session
    public void close() {
        w0<TokenResult> w0Var = this.refreshTokenJob.get();
        if (w0Var != null) {
            f2.a.b(w0Var, (CancellationException) null, 1, (Object) null);
        }
        this.refreshTokenJob.set(null);
    }

    @Override // com.disney.id.android.session.Session
    public CommitResult commitIfCurrent(long expectedEpoch, boolean advancesSession, Function0<Boolean> persist) {
        CommitResult commitResult;
        Intrinsics.checkNotNullParameter(persist, "persist");
        synchronized (this.commitLock) {
            try {
                if (this.sessionEpoch.get() != expectedEpoch) {
                    Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "commitIfCurrent: session identity changed under us (epoch moved) - not resurrecting/clobbering", null, null, 12, null);
                    commitResult = CommitResult.Stale.INSTANCE;
                } else if (((Boolean) persist.invoke()).booleanValue()) {
                    if (advancesSession) {
                        this.sessionEpoch.incrementAndGet();
                    }
                    commitResult = CommitResult.Committed.INSTANCE;
                } else {
                    commitResult = CommitResult.PersistFailed.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return commitResult;
    }

    @Override // com.disney.id.android.session.Session
    public String currentSSOIdToken() {
        return this.ssoIdToken.get();
    }

    @Override // com.disney.id.android.session.Session
    public long currentSessionEpoch() {
        return this.sessionEpoch.get();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x022b  */
    /* JADX WARN: Code duplicated, block: B:45:0x024f  */
    /* JADX WARN: Code duplicated, block: B:47:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x02b9 -> B:19:0x00d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object exchangeSSOToken(java.lang.String r33, com.disney.id.android.telemetry.TelemetryEventKey r34, com.disney.id.android.core.configuration.IdentityOptions r35, kotlin.coroutines.Continuation<? super com.disney.id.android.session.TokenResult> r36) {
        /*
            Method dump skipped, instruction units count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.exchangeSSOToken(java.lang.String, com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.disney.id.android.session.Session
    public Object fetchGuest(String str, String str2, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super ServiceGuestResult> continuation) throws NoWhenBranchMatchedException {
        C02431 c02431;
        IdentitySession identitySession;
        TelemetryEventKey telemetryEventKey2;
        JWT jwtJwtFromString$IdentitySDK_release$default;
        List<String> scope;
        if (continuation instanceof C02431) {
            c02431 = (C02431) continuation;
            int i = c02431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02431.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                c02431 = identitySession.new C02431(continuation);
            }
        } else {
            identitySession = this;
            c02431 = identitySession.new C02431(continuation);
        }
        C02431 c02432 = c02431;
        Object obj = c02432.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02432.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Fetching Guest", LogCategory.GUEST, null, 8, null);
            String strJoinToString$default = null;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_GET_GUEST, null, null, null, false, null, identityOptions, 124, null);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Enqueueing refreshGuest call", null, null, 12, null);
            if (str2 != null && (jwtJwtFromString$IdentitySDK_release$default = JWTBuilder.jwtFromString$IdentitySDK_release$default(new JWTBuilder(), str2, null, 2, null)) != null && (scope = jwtJwtFromString$IdentitySDK_release$default.getScope()) != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(scope, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            String str3 = strJoinToString$default;
            c02432.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02432.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02432.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02432.L$3 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c02432.L$4 = telemetryEventKeyStartEvent$default;
            c02432.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c02432.label = 1;
            IdentitySession identitySession2 = identitySession;
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            Object objProcessGetGuest = identitySession2.processGetGuest(str, telemetryEventKey2, identityOptions, telemetryEventKey, false, str2, str3, c02432);
            if (objProcessGetGuest == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objProcessGetGuest;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02432.L$4;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey2 = telemetryEventKey3;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) obj;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return serviceGuestResult;
    }

    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x0202  */
    /* JADX WARN: Code duplicated, block: B:51:0x0209  */
    /* JADX WARN: Code duplicated, block: B:54:0x028d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0290  */
    /* JADX WARN: Code duplicated, block: B:58:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x0332  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0332 -> B:17:0x00ba). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object generateMagicLink(java.lang.String r30, java.util.List<com.disney.id.android.model.MagicLinkClaim> r31, com.disney.id.android.telemetry.TelemetryEventKey r32, com.disney.id.android.core.configuration.IdentityOptions r33, kotlin.coroutines.Continuation<? super com.disney.id.android.session.GenerateMagicLinkResult> r34) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.generateMagicLink(java.lang.String, java.util.List, com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ConnectivityMonitor getConnectivityMonitor$IdentitySDK_release() {
        ConnectivityMonitor connectivityMonitor = this.connectivityMonitor;
        if (connectivityMonitor != null) {
            return connectivityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityMonitor");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0120  */
    /* JADX WARN: Code duplicated, block: B:28:0x012e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0133  */
    /* JADX WARN: Code duplicated, block: B:32:0x0197  */
    /* JADX WARN: Code duplicated, block: B:33:0x019a  */
    /* JADX WARN: Code duplicated, block: B:36:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x021b  */
    /* JADX WARN: Code duplicated, block: B:41:0x021e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x021e -> B:17:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object getConsentToken(com.disney.id.android.telemetry.TelemetryEventKey r26, com.disney.id.android.core.configuration.IdentityOptions r27, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ConsentTokenResult> r28) {
        /*
            Method dump skipped, instruction units count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.getConsentToken(com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0 getDefaultScope$IdentitySDK_release() {
        p0 p0Var = this.defaultScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    public final p0 getEnrichScope$IdentitySDK_release() {
        p0 p0Var = this.enrichScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enrichScope");
        return null;
    }

    @Override // com.disney.id.android.session.Session
    public h0<IdentityEvent> getEventFlow() {
        return k.b(this._eventFlow);
    }

    public final OrchestrationGraphService getGraphService$IdentitySDK_release() {
        OrchestrationGraphService orchestrationGraphService = this.graphService;
        if (orchestrationGraphService != null) {
            return orchestrationGraphService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("graphService");
        return null;
    }

    public final Gson getGson$IdentitySDK_release() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final IdentityProviderService getIdentityProviderService$IdentitySDK_release() {
        IdentityProviderService identityProviderService = this.identityProviderService;
        if (identityProviderService != null) {
            return identityProviderService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityProviderService");
        return null;
    }

    public final OIDCHandler getOidcHandler$IdentitySDK_release() {
        OIDCHandler oIDCHandler = this.oidcHandler;
        if (oIDCHandler != null) {
            return oIDCHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oidcHandler");
        return null;
    }

    public final p0 getRefreshTokenScope$IdentitySDK_release() {
        p0 p0Var = this.refreshTokenScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshTokenScope");
        return null;
    }

    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    public final SessionProviderHolder getSessionProviderHolder$IdentitySDK_release() {
        SessionProviderHolder sessionProviderHolder = this.sessionProviderHolder;
        if (sessionProviderHolder != null) {
            return sessionProviderHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionProviderHolder");
        return null;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final TokenHolder getTokenHolder$IdentitySDK_release() {
        TokenHolder tokenHolder = this.tokenHolder;
        if (tokenHolder != null) {
            return tokenHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenHolder");
        return null;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final UserHolder getUserHolder$IdentitySDK_release() {
        UserHolder userHolder = this.userHolder;
        if (userHolder != null) {
            return userHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userHolder");
        return null;
    }

    @Override // com.disney.id.android.session.Session
    public Guest guest() {
        User user = getUserHolder$IdentitySDK_release().get();
        if (user != null) {
            return user.getOneIDGuest();
        }
        return null;
    }

    @Override // com.disney.id.android.session.Session
    public boolean isLoggedIn() {
        Token token;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Retrieving isLoggedIn status", null, null, 12, null);
        Guest guest = guest();
        return ((guest == null || (token = guest.getToken()) == null) ? false : Token.isValid$IdentitySDK_release$default(token, 0L, 1, null)) || !(getSessionProviderHolder$IdentitySDK_release().get() == null || getTokenHolder$IdentitySDK_release().getStreamingToken() == null);
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadDeviceTokenFromStorage(TelemetryEventKey eventKey) {
        String strDeviceTokenKey = IdentityBridgeKt.deviceTokenKey(getIdentityConfig$IdentitySDK_release());
        com.disney.id.android.model.Token token = (com.disney.id.android.model.Token) getSecureStorage$IdentitySDK_release().getOptional(strDeviceTokenKey, null, com.disney.id.android.model.Token.class, eventKey);
        if (token != null) {
            getTokenHolder$IdentitySDK_release().setDeviceToken(token);
            return true;
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No stored device token found at (" + strDeviceTokenKey + ")", null, null, 12, null);
        return false;
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadGuestFromStorage(TelemetryEventKey telemetryEventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Loading User from storage", null, null, 12, null);
        return loadUserFromStorage(telemetryEventKey, true);
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadRegisteredDeviceFromStorage(TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Retrieving registeredDevice from storage", null, null, 12, null);
        RegisteredDevice registeredDevice = (RegisteredDevice) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), null, RegisteredDevice.class, eventKey);
        if (registeredDevice != null) {
            getRegisteredDeviceHolder$IdentitySDK_release().set(registeredDevice);
            return true;
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Error retrieving registeredDevice from storage", null, null, 12, null);
        return false;
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadStreamingGrantFromStorage(TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Retrieving streaming grant from storage", null, null, 12, null);
        Grant grant = (Grant) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.streamingGrantKey(getIdentityConfig$IdentitySDK_release()), null, Grant.class, eventKey);
        if (grant != null) {
            getRegisteredDeviceHolder$IdentitySDK_release().setStreamingGrant(grant);
            return true;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "No streaming grant found in storage", null, null, 12, null);
        return false;
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadStreamingTokenFromStorage(TelemetryEventKey eventKey) {
        String strStreamingTokenKey = IdentityBridgeKt.streamingTokenKey(getIdentityConfig$IdentitySDK_release());
        com.disney.id.android.model.Token token = (com.disney.id.android.model.Token) getSecureStorage$IdentitySDK_release().getOptional(strStreamingTokenKey, null, com.disney.id.android.model.Token.class, eventKey);
        if (token != null) {
            getTokenHolder$IdentitySDK_release().setStreamingToken(token);
            return true;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "No streaming token found at (" + strStreamingTokenKey + ")", null, null, 12, null);
        return false;
    }

    @Override // com.disney.id.android.session.Session
    public void logout(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions) {
        TelemetryEventKey telemetryEventKey2;
        IdentitySession identitySession;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Logging out", null, null, 12, null);
        boolean zIsLoggedIn = isLoggedIn();
        if (zIsLoggedIn || telemetryEventKey == null) {
            telemetryEventKey2 = telemetryEventKey;
        } else {
            telemetryEventKey2 = telemetryEventKey;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "notloggedin", null, null, 48, null);
        }
        String strClearUserData = clearUserData(telemetryEventKey2, identityOptions);
        if (strClearUserData != null) {
            identitySession = this;
            revokeRefreshTokenRemotely$default(identitySession, strClearUserData, telemetryEventKey2 != null ? telemetryEventKey2.getConversationId() : null, identityOptions, null, 8, null);
        } else {
            identitySession = this;
        }
        if (zIsLoggedIn) {
            i.d(identitySession.getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, identitySession.new AnonymousClass3(telemetryEventKey2, null), 3, (Object) null);
        }
    }

    @Override // com.disney.id.android.session.Session
    public boolean persistSSOTokenForBiometrics(String loginValue, String ssoToken, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Map mutableMap = MapsKt.toMutableMap((Map) getSecureStorage$IdentitySDK_release().get(KEY_SSO_TOKENS, MapsKt.emptyMap(), Map.class, telemetryEventKey));
        String lowerCase = loginValue.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mutableMap.put(lowerCase, ssoToken);
        return getSecureStorage$IdentitySDK_release().put(KEY_SSO_TOKENS, MapsKt.toMap(mutableMap), Map.class, telemetryEventKey);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object refreshGuest(IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceGuestResult> continuation) {
        C02531 c02531;
        IdentitySession identitySession;
        TelemetryEventKey telemetryEventKey2;
        Token token;
        if (continuation instanceof C02531) {
            c02531 = (C02531) continuation;
            int i = c02531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02531.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                c02531 = identitySession.new C02531(continuation);
            }
        } else {
            identitySession = this;
            c02531 = identitySession.new C02531(continuation);
        }
        C02531 c02532 = c02531;
        Object objProcessGetGuest$default = c02532.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02532.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objProcessGetGuest$default);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Refreshing Guest", LogCategory.GUEST, null, 8, null);
            String scope = null;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_REFRESH_GUEST, null, null, null, false, null, identityOptions, 124, null);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Enqueueing refreshGuest call", null, null, 12, null);
            Guest guest = identitySession.guest();
            if (guest != null && (token = guest.getToken()) != null) {
                scope = token.getScope();
            }
            String str = scope;
            String str2 = identitySession.getSwid$IdentitySDK_release().get();
            c02532.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c02532.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02532.L$2 = telemetryEventKeyStartEvent$default;
            c02532.L$3 = SpillingKt.nullOutSpilledVariable(str);
            c02532.label = 1;
            objProcessGetGuest$default = processGetGuest$default(identitySession, str2, telemetryEventKeyStartEvent$default, identityOptions, telemetryEventKey, true, null, str, c02532, 32, null);
            if (objProcessGetGuest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02532.L$2;
            ResultKt.throwOnFailure(objProcessGetGuest$default);
            telemetryEventKey2 = telemetryEventKey3;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) objProcessGetGuest$default;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return serviceGuestResult;
    }

    @Override // com.disney.id.android.session.Session
    public Object refreshToken(String str, TelemetryEventKey telemetryEventKey, String str2, Continuation<? super TokenResult> continuation) {
        return performRefreshToken(str, telemetryEventKey, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.session.Session
    public Object refreshTokenInStorage(TelemetryEventKey telemetryEventKey, String str, String str2, Continuation<? super TokenResult> continuation) {
        C02541 c02541;
        w0<TokenResult> w0Var;
        if (continuation instanceof C02541) {
            c02541 = (C02541) continuation;
            int i = c02541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02541.label = i - Integer.MIN_VALUE;
            } else {
                c02541 = new C02541(continuation);
            }
        } else {
            c02541 = new C02541(continuation);
        }
        Object objAwait = c02541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Attempting to refresh token", null, null, 12, null);
            w0<TokenResult> w0VarRefreshTokenJob = refreshTokenJob(telemetryEventKey, str);
            boolean zA = androidx.camera.view.i.a(this.refreshTokenJob, (Object) null, w0VarRefreshTokenJob);
            w0<TokenResult> w0Var2 = this.refreshTokenJob.get();
            if (w0Var2 == null) {
                return new TokenResult(null, InternalSDKError.Unhandled.INSTANCE, null);
            }
            if (zA) {
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "Starting job to refresh token ", null, null, 12, null);
                Boxing.boxBoolean(w0Var2.start());
            } else {
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "Refresh token in progress, waiting for original refresh token call result", null, null, 12, null);
                f2.a.b(w0VarRefreshTokenJob, (CancellationException) null, 1, (Object) null);
            }
            c02541.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02541.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c02541.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            c02541.L$3 = SpillingKt.nullOutSpilledVariable(w0VarRefreshTokenJob);
            c02541.L$4 = w0Var2;
            c02541.Z$0 = zA;
            c02541.label = 1;
            objAwait = w0Var2.await(c02541);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            w0Var = w0Var2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w0Var = (w0) c02541.L$4;
            ResultKt.throwOnFailure(objAwait);
        }
        TokenResult tokenResult = (TokenResult) objAwait;
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Cleaning up refresh token job", null, null, 12, null);
        androidx.camera.view.i.a(this.refreshTokenJob, w0Var, (Object) null);
        return tokenResult;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object refreshUser(IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceUserResult> continuation) {
        C02561 c02561;
        IdentitySession identitySession;
        TelemetryEventKey telemetryEventKey2;
        Token token;
        if (continuation instanceof C02561) {
            c02561 = (C02561) continuation;
            int i = c02561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02561.label = i - Integer.MIN_VALUE;
                identitySession = this;
            } else {
                identitySession = this;
                c02561 = identitySession.new C02561(continuation);
            }
        } else {
            identitySession = this;
            c02561 = identitySession.new C02561(continuation);
        }
        C02561 c02562 = c02561;
        Object objProcessGetUser$default = c02562.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02562.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objProcessGetUser$default);
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Refreshing User", LogCategory.GUEST, null, 8, null);
            String scope = null;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_GET_GUEST, null, null, null, false, null, identityOptions, 124, null);
            Guest guest = identitySession.guest();
            if (guest != null && (token = guest.getToken()) != null) {
                scope = token.getScope();
            }
            String str = scope;
            String str2 = identitySession.getSwid$IdentitySDK_release().get();
            c02562.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c02562.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02562.L$2 = telemetryEventKeyStartEvent$default;
            c02562.L$3 = SpillingKt.nullOutSpilledVariable(str);
            c02562.label = 1;
            objProcessGetUser$default = processGetUser$default(identitySession, str2, telemetryEventKeyStartEvent$default, identityOptions, telemetryEventKey, null, str, c02562, 16, null);
            if (objProcessGetUser$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02562.L$2;
            ResultKt.throwOnFailure(objProcessGetUser$default);
            telemetryEventKey2 = telemetryEventKey3;
        }
        ServiceUserResult serviceUserResult = (ServiceUserResult) objProcessGetUser$default;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return serviceUserResult;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:27:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0101  */
    /* JADX WARN: Code duplicated, block: B:33:0x0107  */
    /* JADX WARN: Code duplicated, block: B:35:0x012a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0135  */
    /* JADX WARN: Code duplicated, block: B:38:0x0139  */
    /* JADX WARN: Code duplicated, block: B:41:0x015c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object registerDevice(Continuation<? super RegisterDeviceResult> continuation) throws NoWhenBranchMatchedException {
        C02571 c02571;
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        NetworkResponse networkResponse;
        RegisterDeviceResult registerDeviceResult;
        NetworkResponse.Success<OrchestrationResponse<RegisterIdentityDeviceResponse>> success;
        InternalSDKError graphErrors;
        RegisteredDevice data;
        if (continuation instanceof C02571) {
            c02571 = (C02571) continuation;
            int i = c02571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02571.label = i - Integer.MIN_VALUE;
            } else {
                c02571 = new C02571(continuation);
            }
        } else {
            c02571 = new C02571(continuation);
        }
        C02571 c02572 = c02571;
        Object objRegisterDevice$default = c02572.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02572.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRegisterDevice$default);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Register Device Start", null, null, 12, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.SERVICE_REGISTER_DEVICE, null, null, null, false, null, null, 253, null);
            c02572.L$0 = telemetryEventKeyStartEvent$default;
            c02572.label = 1;
            Object objBuildFingerprint = buildFingerprint(c02572);
            if (objBuildFingerprint != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                objRegisterDevice$default = objBuildFingerprint;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02572.L$0;
            ResultKt.throwOnFailure(objRegisterDevice$default);
            telemetryEventKey = telemetryEventKey3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c02572.L$0;
            ResultKt.throwOnFailure(objRegisterDevice$default);
            telemetryEventKey2 = telemetryEventKey4;
        }
        networkResponse = (NetworkResponse) objRegisterDevice$default;
        if (networkResponse instanceof NetworkResponse.Success) {
            success = (NetworkResponse.Success) networkResponse;
            graphErrors = NetworkResponseKt.parseGraphErrors(success.getBody().getErrors(), telemetryEventKey2, getTelemetry$IdentitySDK_release());
            if (graphErrors != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                removeRegisteredDeviceFromStorage(telemetryEventKey2);
                return new RegisterDeviceResult(null, graphErrors);
            }
            data = parseData(success, telemetryEventKey2);
            if (data != null) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "registerDevice // onResponseSuccess", null, null, 12, null);
                saveRegisteredDevice(data, telemetryEventKey2);
                LocalStorage.remove$default(getSecureStorage$IdentitySDK_release(), LEGACY_DEVICEID_KEY, null, 2, null);
                registerDeviceResult = new RegisterDeviceResult(data, null);
            } else {
                removeRegisteredDeviceFromStorage(telemetryEventKey2);
                registerDeviceResult = new RegisterDeviceResult(null, InternalSDKError.IdentityDeviceMissing.INSTANCE);
            }
        } else {
            if (networkResponse instanceof NetworkResponse.Failure) {
                throw new NoWhenBranchMatchedException();
            }
            removeRegisteredDeviceFromStorage(telemetryEventKey2);
            registerDeviceResult = new RegisterDeviceResult(null, NetworkResponseKt.parseNetworkFailure((NetworkResponse.Failure) networkResponse, telemetryEventKey2, getTelemetry$IdentitySDK_release()));
        }
        RegisterDeviceResult registerDeviceResult2 = registerDeviceResult;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return registerDeviceResult2;
        Fingerprint fingerprint = (Fingerprint) objRegisterDevice$default;
        getSecureStorage$IdentitySDK_release().put(FINGERPRINT_KEY, fingerprint, Fingerprint.class, null);
        Session.loadRegisteredDeviceFromStorage$default(this, null, 1, null);
        OrchestrationGraphService graphService$IdentitySDK_release = getGraphService$IdentitySDK_release();
        String transactionId = telemetryEventKey.getTransactionId();
        String conversationId = telemetryEventKey.getConversationId();
        String clientId = getIdentityConfig$IdentitySDK_release().getClientId();
        GraphMutation<RegisterDeviceMutation> graphMutationBuild = RegisterDeviceMutation.INSTANCE.build(fingerprint);
        c02572.L$0 = telemetryEventKey;
        c02572.L$1 = SpillingKt.nullOutSpilledVariable(fingerprint);
        c02572.label = 2;
        objRegisterDevice$default = OrchestrationGraphService.registerDevice$default(graphService$IdentitySDK_release, transactionId, conversationId, clientId, graphMutationBuild, null, c02572, 16, null);
        if (objRegisterDevice$default != coroutine_suspended) {
            telemetryEventKey2 = telemetryEventKey;
            networkResponse = (NetworkResponse) objRegisterDevice$default;
            if (networkResponse instanceof NetworkResponse.Success) {
                success = (NetworkResponse.Success) networkResponse;
                graphErrors = NetworkResponseKt.parseGraphErrors(success.getBody().getErrors(), telemetryEventKey2, getTelemetry$IdentitySDK_release());
                if (graphErrors != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                    removeRegisteredDeviceFromStorage(telemetryEventKey2);
                    return new RegisterDeviceResult(null, graphErrors);
                }
                data = parseData(success, telemetryEventKey2);
                if (data != null) {
                    Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "registerDevice // onResponseSuccess", null, null, 12, null);
                    saveRegisteredDevice(data, telemetryEventKey2);
                    LocalStorage.remove$default(getSecureStorage$IdentitySDK_release(), LEGACY_DEVICEID_KEY, null, 2, null);
                    registerDeviceResult = new RegisterDeviceResult(data, null);
                } else {
                    removeRegisteredDeviceFromStorage(telemetryEventKey2);
                    registerDeviceResult = new RegisterDeviceResult(null, InternalSDKError.IdentityDeviceMissing.INSTANCE);
                }
            } else {
                if (networkResponse instanceof NetworkResponse.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                removeRegisteredDeviceFromStorage(telemetryEventKey2);
                registerDeviceResult = new RegisterDeviceResult(null, NetworkResponseKt.parseNetworkFailure((NetworkResponse.Failure) networkResponse, telemetryEventKey2, getTelemetry$IdentitySDK_release()));
            }
            RegisterDeviceResult registerDeviceResult3 = registerDeviceResult;
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
            return registerDeviceResult3;
        }
        return coroutine_suspended;
    }

    @Override // com.disney.id.android.session.Session
    public boolean saveLegacyStreamingToken(com.disney.id.android.model.Token token, TelemetryEventKey eventKey) {
        Intrinsics.checkNotNullParameter(token, "token");
        boolean zPut = getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.streamingTokenKey(getIdentityConfig$IdentitySDK_release()), token, com.disney.id.android.model.Token.class, eventKey);
        if (zPut) {
            getTokenHolder$IdentitySDK_release().setStreamingToken(token);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Saved legacy streaming token to storage and holder", null, null, 12, null);
        }
        return zPut;
    }

    public final boolean saveTokenToStorage(Token token, TelemetryEventKey eventKey) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Saving token to storage", null, null, 12, null);
        if (token != null) {
            return getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), token, Token.class, eventKey);
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Attempt to save a null token.", null, null, 12, null);
        return false;
    }

    public final void setConnectivityMonitor$IdentitySDK_release(ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(connectivityMonitor, "<set-?>");
        this.connectivityMonitor = connectivityMonitor;
    }

    public final void setDefaultScope$IdentitySDK_release(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.defaultScope = p0Var;
    }

    public final void setEnrichScope$IdentitySDK_release(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.enrichScope = p0Var;
    }

    public final void setGraphService$IdentitySDK_release(OrchestrationGraphService orchestrationGraphService) {
        Intrinsics.checkNotNullParameter(orchestrationGraphService, "<set-?>");
        this.graphService = orchestrationGraphService;
    }

    public final void setGson$IdentitySDK_release(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setIdentityProviderService$IdentitySDK_release(IdentityProviderService identityProviderService) {
        Intrinsics.checkNotNullParameter(identityProviderService, "<set-?>");
        this.identityProviderService = identityProviderService;
    }

    public final void setOidcHandler$IdentitySDK_release(OIDCHandler oIDCHandler) {
        Intrinsics.checkNotNullParameter(oIDCHandler, "<set-?>");
        this.oidcHandler = oIDCHandler;
    }

    public final void setRefreshTokenScope$IdentitySDK_release(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.refreshTokenScope = p0Var;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    @Override // com.disney.id.android.session.Session
    public void setSSOIdToken(String token) {
        this.ssoIdToken.set(token);
        if (token != null) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SSO ID token stored in session", null, null, 12, null);
        } else {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SSO ID token cleared from session", null, null, 12, null);
        }
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setSessionProviderHolder$IdentitySDK_release(SessionProviderHolder sessionProviderHolder) {
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "<set-?>");
        this.sessionProviderHolder = sessionProviderHolder;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setTokenHolder$IdentitySDK_release(TokenHolder tokenHolder) {
        Intrinsics.checkNotNullParameter(tokenHolder, "<set-?>");
        this.tokenHolder = tokenHolder;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    public final void setUserHolder$IdentitySDK_release(UserHolder userHolder) {
        Intrinsics.checkNotNullParameter(userHolder, "<set-?>");
        this.userHolder = userHolder;
    }

    @Override // com.disney.id.android.session.Session
    public boolean storeGuest(Guest guest, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return saveGuestToStorage(new GuestWrapper(guest), telemetryEventKey);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:51:0x019c  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0202  */
    /* JADX WARN: Code duplicated, block: B:69:0x024e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0246, code lost:
    
        if (handleSessionFromResponse(r1, r11, r15, "oidc_login", r14, r5) == r7) goto L66;
     */
    @Override // com.disney.id.android.session.Session
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object storeSimplifiedLogin(OIDCResult oIDCResult, final TelemetryEventKey telemetryEventKey, Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException {
        C02591 c02591;
        final Token token;
        final GuestWrapper guest;
        CommitResult commitResultCommitIfCurrent;
        final TelemetryEventKey telemetryEventKey2;
        long j;
        OIDCResult oIDCResult2;
        GuestWrapper guestWrapper;
        CommitResult commitResult;
        String session;
        if (continuation instanceof C02591) {
            c02591 = (C02591) continuation;
            int i = c02591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02591.label = i - Integer.MIN_VALUE;
            } else {
                c02591 = new C02591(continuation);
            }
        } else {
            c02591 = new C02591(continuation);
        }
        C02591 c02592 = c02591;
        Object objFetchUser = c02592.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02592.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c02592.J$0;
                guestWrapper = (GuestWrapper) c02592.L$3;
                token = (Token) c02592.L$2;
                TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02592.L$1;
                oIDCResult2 = (OIDCResult) c02592.L$0;
                ResultKt.throwOnFailure(objFetchUser);
                telemetryEventKey2 = telemetryEventKey3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchUser);
            }
            return Boxing.boxBoolean(true);
        }
        ResultKt.throwOnFailure(objFetchUser);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Storing simplified login data", null, null, 12, null);
        token = oIDCResult.getToken();
        if (token == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: Missing token in OIDC result", null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(missingTokenInOIDCResult)", null, null, 48, null);
            }
            return Boxing.boxBoolean(false);
        }
        long j2 = this.sessionEpoch.get();
        guest = oIDCResult.getGuest();
        if (guest != null) {
            commitResultCommitIfCurrent = commitIfCurrent(j2, true, new Function0() { // from class: com.disney.id.android.session.b
                public final Object invoke() {
                    return Boolean.valueOf(this.a.saveTokenAndGuestToStorage(token, guest, telemetryEventKey));
                }
            });
            telemetryEventKey2 = telemetryEventKey;
            j = j2;
            oIDCResult2 = oIDCResult;
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: session changed during login (logout won) - discarding", null, null, 12, null);
                return Boxing.boxBoolean(false);
            }
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: Failed to persist token and guest", null, null, 12, null);
                if (telemetryEventKey2 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(failedToPersistLogin)", null, null, 48, null);
                }
                withCommitLock(new Function0() { // from class: com.disney.id.android.session.c
                    public final Object invoke() {
                        return IdentitySession.storeSimplifiedLogin$lambda$39(this.a, telemetryEventKey2);
                    }
                });
                return Boxing.boxBoolean(false);
            }
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            commitResult = commitResultCommitIfCurrent;
            session = oIDCResult2.getSession();
            if (session != null) {
                String accessToken = token.getAccessToken();
                DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
                c02592.L$0 = SpillingKt.nullOutSpilledVariable(oIDCResult2);
                c02592.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                c02592.L$2 = SpillingKt.nullOutSpilledVariable(token);
                c02592.L$3 = SpillingKt.nullOutSpilledVariable(guest);
                c02592.L$4 = SpillingKt.nullOutSpilledVariable(commitResult);
                c02592.L$5 = SpillingKt.nullOutSpilledVariable(session);
                c02592.J$0 = j;
                c02592.I$0 = 0;
                c02592.label = 2;
            }
            return Boxing.boxBoolean(true);
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Guest missing in OIDC result, fetching user by SWID", null, null, 12, null);
        JWT accessJWT$IdentitySDK_release = token.getAccessJWT$IdentitySDK_release();
        String subject = accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getSubject() : null;
        if (subject == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: Unable to extract SWID from access token", null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "missing(swid_from_token)", null, null, 48, null);
            }
            return Boxing.boxBoolean(false);
        }
        String accessToken2 = token.getAccessToken();
        c02592.L$0 = oIDCResult;
        c02592.L$1 = telemetryEventKey;
        c02592.L$2 = token;
        c02592.L$3 = SpillingKt.nullOutSpilledVariable(guest);
        c02592.L$4 = SpillingKt.nullOutSpilledVariable(subject);
        c02592.J$0 = j2;
        c02592.label = 1;
        objFetchUser = fetchUser(subject, accessToken2, telemetryEventKey, null, c02592);
        if (objFetchUser != coroutine_suspended) {
            telemetryEventKey2 = telemetryEventKey;
            j = j2;
            oIDCResult2 = oIDCResult;
            guestWrapper = guest;
        }
        return coroutine_suspended;
        final User user = ((ServiceUserResult) objFetchUser).getUser();
        if (user == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: Failed to obtain user", null, null, 12, null);
            if (telemetryEventKey2 != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_GUEST, "error(failedToObtainUser)", null, null, 48, null);
            }
            return Boxing.boxBoolean(false);
        }
        commitResultCommitIfCurrent = commitIfCurrent(j, true, new Function0() { // from class: com.disney.id.android.session.a
            public final Object invoke() {
                return Boolean.valueOf(this.a.saveTokenAndUserToStorage(token, user, telemetryEventKey2));
            }
        });
        guest = guestWrapper;
        if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: session changed during login (logout won) - discarding", null, null, 12, null);
            return Boxing.boxBoolean(false);
        }
        if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "storeSimplifiedLogin: Failed to persist token and guest", null, null, 12, null);
            if (telemetryEventKey2 != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(failedToPersistLogin)", null, null, 48, null);
            }
            withCommitLock(new Function0() { // from class: com.disney.id.android.session.c
                public final Object invoke() {
                    return IdentitySession.storeSimplifiedLogin$lambda$39(this.a, telemetryEventKey2);
                }
            });
            return Boxing.boxBoolean(false);
        }
        if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        commitResult = commitResultCommitIfCurrent;
        session = oIDCResult2.getSession();
        if (session != null) {
            String accessToken3 = token.getAccessToken();
            DeviceRegistrationStrategy deviceRegistrationStrategy2 = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
            c02592.L$0 = SpillingKt.nullOutSpilledVariable(oIDCResult2);
            c02592.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c02592.L$2 = SpillingKt.nullOutSpilledVariable(token);
            c02592.L$3 = SpillingKt.nullOutSpilledVariable(guest);
            c02592.L$4 = SpillingKt.nullOutSpilledVariable(commitResult);
            c02592.L$5 = SpillingKt.nullOutSpilledVariable(session);
            c02592.J$0 = j;
            c02592.I$0 = 0;
            c02592.label = 2;
        }
        return Boxing.boxBoolean(true);
    }

    @Override // com.disney.id.android.session.Session
    public List<Pair<String, String>> telemetryStateSnapshot() {
        return CollectionsKt.listOf(new Pair[]{TuplesKt.to(UXProxyConstants.Telemetry.LOGGED_IN_KEY, String.valueOf(isLoggedIn())), TuplesKt.to(UXProxyConstants.Telemetry.HAS_GUEST_KEY, String.valueOf(guest() != null)), TuplesKt.to(UXProxyConstants.Telemetry.HAS_DEVICE_TOKEN_KEY, String.valueOf(getTokenHolder$IdentitySDK_release().getDeviceToken() != null)), TuplesKt.to(UXProxyConstants.Telemetry.HAS_REGISTERED_DEVICE_KEY, String.valueOf(getRegisteredDeviceHolder$IdentitySDK_release().get() != null))});
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0157  */
    /* JADX WARN: Code duplicated, block: B:28:0x0165  */
    /* JADX WARN: Code duplicated, block: B:29:0x016a  */
    /* JADX WARN: Code duplicated, block: B:32:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:38:0x0202  */
    /* JADX WARN: Code duplicated, block: B:40:0x0260  */
    /* JADX WARN: Code duplicated, block: B:41:0x0263  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0263 -> B:17:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object updateGuest(com.disney.id.android.model.UpdateGuestRequest r28, com.disney.id.android.core.configuration.IdentityOptions r29, com.disney.id.android.telemetry.TelemetryEventKey r30, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ServiceGuestResult> r31) {
        /*
            Method dump skipped, instruction units count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.updateGuest(com.disney.id.android.model.UpdateGuestRequest, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x014b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0159  */
    /* JADX WARN: Code duplicated, block: B:29:0x015e  */
    /* JADX WARN: Code duplicated, block: B:33:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x0204  */
    /* JADX WARN: Code duplicated, block: B:40:0x0262  */
    /* JADX WARN: Code duplicated, block: B:41:0x0265  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0265 -> B:17:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object updateMarketing(com.disney.id.android.model.InlineNewsletterDetail r28, com.disney.id.android.core.configuration.IdentityOptions r29, com.disney.id.android.telemetry.TelemetryEventKey r30, kotlin.coroutines.Continuation<? super com.disney.id.android.session.MarketingResult> r31) {
        /*
            Method dump skipped, instruction units count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.updateMarketing(com.disney.id.android.model.InlineNewsletterDetail, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:39:0x021f  */
    /* JADX WARN: Code duplicated, block: B:41:0x028e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0291  */
    /* JADX WARN: Code duplicated, block: B:45:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0321  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0321 -> B:19:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object upgradeLegacyStreamingToken(java.lang.String r40, com.disney.id.android.model.Token r41, com.disney.id.android.telemetry.TelemetryEventKey r42, java.lang.String r43, kotlin.coroutines.Continuation<? super com.disney.id.android.session.TokenResult> r44) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 1417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.upgradeLegacyStreamingToken(java.lang.String, com.disney.id.android.model.Token, com.disney.id.android.telemetry.TelemetryEventKey, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:57:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x020f  */
    /* JADX WARN: Code duplicated, block: B:64:0x022d  */
    /* JADX WARN: Code duplicated, block: B:65:0x023f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0247  */
    /* JADX WARN: Code duplicated, block: B:69:0x0259  */
    /* JADX WARN: Code duplicated, block: B:71:0x0277  */
    /* JADX WARN: Code duplicated, block: B:73:0x027f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0292  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object upgradeLegacyStreamingTokenIfPresent(TelemetryEventKey telemetryEventKey, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02631 c02631;
        Token token;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        long j;
        String subject;
        C02631 c02632;
        com.disney.id.android.model.Token token2;
        TelemetryEventKey telemetryEventKey3;
        String str;
        boolean z2;
        long j2;
        TokenResult tokenResult;
        final TelemetryEventKey telemetryEventKey4;
        ServiceGuestResult serviceGuestResult;
        CommitResult commitResultCommitIfCurrent;
        final IdentitySession identitySession = this;
        if (continuation instanceof C02631) {
            c02631 = (C02631) continuation;
            int i = c02631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02631.label = i - Integer.MIN_VALUE;
            } else {
                c02631 = identitySession.new C02631(continuation);
            }
        } else {
            c02631 = identitySession.new C02631(continuation);
        }
        C02631 c02633 = c02631;
        Object objFetchGuest = c02633.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02633.label;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = c02633.J$0;
                z2 = c02633.Z$0;
                String str2 = (String) c02633.L$3;
                Token token3 = (Token) c02633.L$2;
                com.disney.id.android.model.Token token4 = (com.disney.id.android.model.Token) c02633.L$1;
                TelemetryEventKey telemetryEventKey5 = (TelemetryEventKey) c02633.L$0;
                ResultKt.throwOnFailure(objFetchGuest);
                str = str2;
                token = token3;
                telemetryEventKey3 = telemetryEventKey5;
                c02632 = c02633;
                token2 = token4;
                j = j3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = c02633.J$0;
                tokenResult = (TokenResult) c02633.L$4;
                TelemetryEventKey telemetryEventKey6 = (TelemetryEventKey) c02633.L$0;
                ResultKt.throwOnFailure(objFetchGuest);
                telemetryEventKey4 = telemetryEventKey6;
            }
            serviceGuestResult = (ServiceGuestResult) objFetchGuest;
            if (serviceGuestResult.getGuest() == null) {
                Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Failed to fetch guest after legacy streaming token upgrade during initialization", null, null, 12, null);
                if (telemetryEventKey4 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "guest(null)", null, null, 48, null);
                }
                return Unit.INSTANCE;
            }
            final Token token5 = tokenResult.getToken();
            final GuestWrapper guestWrapper = new GuestWrapper(serviceGuestResult.getGuest());
            commitResultCommitIfCurrent = identitySession.commitIfCurrent(j2, true, new Function0() { // from class: com.disney.id.android.session.f
                public final Object invoke() {
                    return Boolean.valueOf(IdentitySession.upgradeLegacyStreamingTokenIfPresent$lambda$96(this.a, token5, guestWrapper, telemetryEventKey4));
                }
            });
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "upgradeLegacyStreamingTokenIfPresent: session changed during upgrade (logout won) - keeping legacy token", null, null, 12, null);
            } else if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                Stumper.e$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Failed to save token and guest to storage after legacy streaming token upgrade", null, null, 12, null);
                if (telemetryEventKey4 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(save_after_upgrade_failed)", null, null, 48, null);
                }
                identitySession.withCommitLock(new Function0() { // from class: com.disney.id.android.session.g
                    public final Object invoke() {
                        return IdentitySession.upgradeLegacyStreamingTokenIfPresent$lambda$98(this.a, telemetryEventKey4);
                    }
                });
            } else {
                if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully saved upgraded token and guest, cleared legacy streaming token", null, null, 12, null);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objFetchGuest);
        Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Checking for legacy streaming token to upgrade via OAuth refresh", null, null, 12, null);
        com.disney.id.android.model.Token streamingToken = identitySession.getTokenHolder$IdentitySDK_release().getStreamingToken();
        if (streamingToken == null) {
            Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "No streaming token present to upgrade", null, null, 12, null);
            return Unit.INSTANCE;
        }
        token = StreamingTokenKt.toToken(streamingToken);
        boolean zIsLegacy$IdentitySDK_release = token.isLegacy$IdentitySDK_release();
        if (!zIsLegacy$IdentitySDK_release) {
            Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Found authenticated token in streaming token holder, clearing it", null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "streamingToken(is_unified)", null, null, 48, null);
            }
            clearLegacyStreamingToken(telemetryEventKey);
            return Unit.INSTANCE;
        }
        Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Detected legacy streaming token, attempting OAuth refresh upgrade", null, null, 12, null);
        if (telemetryEventKey != null) {
            z = zIsLegacy$IdentitySDK_release;
            telemetryEventKey2 = telemetryEventKey;
            Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "detected(legacy_streaming_token_on_init)", null, null, 54, null);
        } else {
            telemetryEventKey2 = telemetryEventKey;
            z = zIsLegacy$IdentitySDK_release;
        }
        j = identitySession.sessionEpoch.get();
        JWT accessJWT$IdentitySDK_release = token.getAccessJWT$IdentitySDK_release();
        if (accessJWT$IdentitySDK_release == null || (subject = accessJWT$IdentitySDK_release.getSubject()) == null) {
            Stumper.e$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Legacy streaming token missing SWID hint, cannot upgrade", null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "swid(missing)", null, null, 48, null);
            }
            return Unit.INSTANCE;
        }
        c02633.L$0 = telemetryEventKey2;
        c02633.L$1 = SpillingKt.nullOutSpilledVariable(streamingToken);
        c02633.L$2 = SpillingKt.nullOutSpilledVariable(token);
        c02633.L$3 = subject;
        c02633.Z$0 = z;
        c02633.J$0 = j;
        c02633.label = 1;
        TelemetryEventKey telemetryEventKey7 = telemetryEventKey2;
        c02632 = c02633;
        token2 = streamingToken;
        Object objUpgradeLegacyStreamingToken = identitySession.upgradeLegacyStreamingToken(subject, token2, telemetryEventKey7, "source(initialize)", c02632);
        if (objUpgradeLegacyStreamingToken != coroutine_suspended) {
            telemetryEventKey3 = telemetryEventKey;
            str = subject;
            objFetchGuest = objUpgradeLegacyStreamingToken;
            z2 = z;
        }
        return coroutine_suspended;
        TokenResult tokenResult2 = (TokenResult) objFetchGuest;
        if (tokenResult2.getToken() == null) {
            Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Legacy streaming token upgrade failed during initialization, keeping legacy token", null, null, 12, null);
            if (telemetryEventKey3 != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "upgrade(failed)", null, null, 48, null);
            }
            return Unit.INSTANCE;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Legacy streaming token upgrade successful during initialization", null, null, 12, null);
        if (telemetryEventKey3 != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, "upgraded(legacy_streaming_token_on_init)", null, null, 54, null);
        }
        TelemetryEventKey telemetryEventKey8 = telemetryEventKey3;
        c02632.L$0 = telemetryEventKey8;
        c02632.L$1 = SpillingKt.nullOutSpilledVariable(token2);
        c02632.L$2 = SpillingKt.nullOutSpilledVariable(token);
        c02632.L$3 = SpillingKt.nullOutSpilledVariable(str);
        c02632.L$4 = tokenResult2;
        c02632.Z$0 = z2;
        c02632.J$0 = j;
        c02632.label = 2;
        String str3 = str;
        identitySession = this;
        objFetchGuest = identitySession.fetchGuest(str3, null, telemetryEventKey8, null, c02632);
        if (objFetchGuest != coroutine_suspended) {
            j2 = j;
            tokenResult = tokenResult2;
            telemetryEventKey4 = telemetryEventKey8;
            serviceGuestResult = (ServiceGuestResult) objFetchGuest;
            if (serviceGuestResult.getGuest() == null) {
                Stumper.w$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Failed to fetch guest after legacy streaming token upgrade during initialization", null, null, 12, null);
                if (telemetryEventKey4 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "guest(null)", null, null, 48, null);
                }
                return Unit.INSTANCE;
            }
            final Token token6 = tokenResult.getToken();
            final GuestWrapper guestWrapper2 = new GuestWrapper(serviceGuestResult.getGuest());
            commitResultCommitIfCurrent = identitySession.commitIfCurrent(j2, true, new Function0() { // from class: com.disney.id.android.session.f
                public final Object invoke() {
                    return Boolean.valueOf(IdentitySession.upgradeLegacyStreamingTokenIfPresent$lambda$96(this.a, token6, guestWrapper2, telemetryEventKey4));
                }
            });
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "upgradeLegacyStreamingTokenIfPresent: session changed during upgrade (logout won) - keeping legacy token", null, null, 12, null);
            } else if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                Stumper.e$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Failed to save token and guest to storage after legacy streaming token upgrade", null, null, 12, null);
                if (telemetryEventKey4 != null) {
                    Telemetry.appendCodes$default(identitySession.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(save_after_upgrade_failed)", null, null, 48, null);
                }
                identitySession.withCommitLock(new Function0() { // from class: com.disney.id.android.session.g
                    public final Object invoke() {
                        return IdentitySession.upgradeLegacyStreamingTokenIfPresent$lambda$98(this.a, telemetryEventKey4);
                    }
                });
            } else {
                if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                Stumper.d$default(identitySession.getStumper$IdentitySDK_release(), TAG, "Successfully saved upgraded token and guest, cleared legacy streaming token", null, null, 12, null);
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // com.disney.id.android.session.Session
    public User user() {
        return getUserHolder$IdentitySDK_release().get();
    }

    @Override // com.disney.id.android.session.Session
    public <T> T withCommitLock(Function0<? extends T> block) {
        T t;
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.commitLock) {
            t = (T) block.invoke();
        }
        return t;
    }

    private final ConsentToken parseData(NetworkResponse.Success<OrchestrationResponse<ConsentTokenResponse>> success, TelemetryEventKey telemetryEventKey, TelemetryEventKey telemetryEventKey2) {
        ConsentToken createOneTrustToken;
        ConsentTokenResponse data = success.getBody().getData();
        if (data != null && (createOneTrustToken = data.getCreateOneTrustToken()) != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", null, null, 54, null);
            return createOneTrustToken;
        }
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_MISSING_CONSENT_TOKEN;
        Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "httpstatus(" + success.getCode() + "),missing(consentToken)", null, null, 48, null);
        if (telemetryEventKey2 != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, "missing(consentToken)", null, null, 48, null);
        }
        Stumper.error$default(getStumper$IdentitySDK_release(), TAG, "Missing data", null, null, 12, null);
        return null;
    }

    private final RegisteredDevice parseData(NetworkResponse.Success<OrchestrationResponse<RegisterIdentityDeviceResponse>> success, TelemetryEventKey telemetryEventKey) {
        RegisteredDevice registeredDevice;
        RegisterIdentityDeviceResponse data = success.getBody().getData();
        if (data != null && (registeredDevice = RegisteredDeviceKt.toRegisteredDevice(data)) != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", null, null, 54, null);
            return registeredDevice;
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND, "httpstatus(" + success.getCode() + "),missing(registeredDevice)", null, null, 48, null);
        Stumper.error$default(getStumper$IdentitySDK_release(), TAG, "Missing data", null, null, 12, null);
        return null;
    }

    /* JADX INFO: renamed from: parseData, reason: collision with other method in class */
    private final GuestWrapper m217parseData(NetworkResponse.Success<OrchestrationResponse<UpdateGuestResponse>> success, TelemetryEventKey telemetryEventKey) {
        com.disney.id.android.model.User updateUserBySwid;
        GraphGuest user;
        GuestWrapper guestWrapper;
        UpdateGuestResponse data = success.getBody().getData();
        if (data != null && (updateUserBySwid = data.getUpdateUserBySwid()) != null && (user = updateUserBySwid.getUser()) != null && (guestWrapper = user.toGuestWrapper()) != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "httpstatus(" + success.getCode() + ")", null, null, 54, null);
            return guestWrapper;
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND, "httpstatus(" + success.getCode() + "),missing(guest)", null, null, 48, null);
        Stumper.error$default(getStumper$IdentitySDK_release(), TAG, "Missing data", null, null, 12, null);
        return null;
    }
}
