package com.coroutines.auth.api;

import com.coroutines.InMobileException;
import com.coroutines.InMobileFailedException;
import com.coroutines.InMobileNetworkException;
import com.coroutines.InvalidResponseException;
import com.coroutines.auth.webauthn.AuthenticatorAssertionResponse;
import com.coroutines.auth.webauthn.AuthenticatorAttestationResponse;
import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialForAssertion;
import com.coroutines.auth.webauthn.PublicKeyCredentialForAttestation;
import com.coroutines.auth.webauthn.PublicKeyCredentialRequestOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialUserEntity;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jq0.f1;
import jq0.y0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.Call;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.s0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J-\u0010\u0018\u001a\u0002H\u0019\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0082Hø\u0001\u0000¢\u0006\u0002\u0010\u0017J1\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#J#\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J1\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010+J!\u0010,\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010.R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/inmobile/auth/api/AFAServerApi;", "", "siteConfig", "Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "logger", "Lcom/inmobile/sse/logging/Bio$Companion;", "(Lcom/inmobile/auth/api/AuthenticatorSiteConfig;Lcom/inmobile/sse/logging/Bio$Companion;)V", "authenticationURL", "Lokhttp3/HttpUrl;", "fidoCookieJar", "Lcom/inmobile/auth/api/AFAServerApi$FidoCookieJar;", "httpClient", "Lokhttp3/OkHttpClient;", "json", "Lkotlinx/serialization/json/Json;", "registrationUrl", "getSiteConfig", "()Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "afaCall", "Lcom/inmobile/auth/api/AFAResponse;", "url", "requestMessage", "Lcom/inmobile/auth/api/AFARequest;", "(Lokhttp3/HttpUrl;Lcom/inmobile/auth/api/AFARequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afaCallForResponseType", "ExpectedResponseType", "authenticationFinish", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "afaToken", "", "credentialId", "userHandle", "", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "(Ljava/lang/String;Ljava/lang/String;[BLcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticationStart", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registrationFinish", "authenticatorResponse", "Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "userEntity", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registrationStart", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "(Ljava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "FidoCookieJar", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAFAServerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApi\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,251:1\n167#1,5:252\n167#1,5:257\n167#1,5:262\n167#1,5:267\n113#2:272\n123#2:275\n32#3:273\n32#3:276\n80#4:274\n80#4:277\n*S KotlinDebug\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApi\n*L\n69#1:252,5\n96#1:257,5\n121#1:262,5\n146#1:267,5\n178#1:272\n193#1:275\n178#1:273\n193#1:276\n178#1:274\n193#1:277\n*E\n"})
public final class AFAServerApi {

    @NotNull
    private static final Companion Companion;

    @Deprecated
    @NotNull
    private static final MediaType mediaTypeJson;

    /* JADX INFO: renamed from: ѐ04500450ѐѐ04500450, reason: contains not printable characters */
    public static int f5010450045004500450 = 19;

    /* JADX INFO: renamed from: ѐ0450ѐ0450ѐ04500450, reason: contains not printable characters */
    public static int f5020450045004500450 = 0;

    /* JADX INFO: renamed from: ѐ0450ѐѐѐ04500450, reason: contains not printable characters */
    public static int f503045004500450 = 1;

    /* JADX INFO: renamed from: ѐѐ0450ѐѐ04500450, reason: contains not printable characters */
    public static int f504045004500450 = 2;

    @NotNull
    private final HttpUrl authenticationURL;

    @NotNull
    private final FidoCookieJar fidoCookieJar;

    @NotNull
    private final OkHttpClient httpClient;

    @NotNull
    private final Json json;

    @NotNull
    private final s0.a logger;

    @NotNull
    private final HttpUrl registrationUrl;

    @NotNull
    private final AuthenticatorSiteConfig siteConfig;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/auth/api/AFAServerApi$Companion;", "", "()V", "mediaTypeJson", "Lokhttp3/MediaType;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobile/auth/api/AFAServerApi$FidoCookieJar;", "Lokhttp3/CookieJar;", "()V", "sessionCookies", "Ljava/util/LinkedHashSet;", "Lokhttp3/Cookie;", "Lkotlin/collections/LinkedHashSet;", "loadForRequest", "", "url", "Lokhttp3/HttpUrl;", "saveFromResponse", "", "cookies", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAFAServerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApi$FidoCookieJar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n766#2:252\n857#2,2:253\n766#2:255\n857#2,2:256\n*S KotlinDebug\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApi$FidoCookieJar\n*L\n218#1:252\n218#1:253,2\n223#1:255\n223#1:256,2\n*E\n"})
    private static final class FidoCookieJar implements CookieJar {

        @NotNull
        private static final String sessionCookieName = "fido2-session-id";

        /* JADX INFO: renamed from: ѐ0450ѐѐ045004500450, reason: contains not printable characters */
        public static int f5050450045004500450 = 0;

        /* JADX INFO: renamed from: ѐѐ04500450045004500450, reason: contains not printable characters */
        public static int f50604500450045004500450 = 2;

        /* JADX INFO: renamed from: ѐѐ0450ѐ045004500450, reason: contains not printable characters */
        public static int f5070450045004500450 = 1;

        /* JADX INFO: renamed from: ѐѐѐѐ045004500450, reason: contains not printable characters */
        public static int f508045004500450 = 65;

        @NotNull
        private final LinkedHashSet<Cookie> sessionCookies = new LinkedHashSet<>();

        static {
            int i = f508045004500450;
            if (((f5070450045004500450 + i) * i) % f50604500450045004500450 != f5050450045004500450) {
                f508045004500450 = m8800450045004500450();
                f5050450045004500450 = m8800450045004500450();
            }
        }

        /* JADX INFO: renamed from: ѐ04500450ѐ045004500450, reason: contains not printable characters */
        public static int m87804500450045004500450() {
            return 2;
        }

        /* JADX INFO: renamed from: ѐ0450ѐ0450045004500450, reason: contains not printable characters */
        public static int m87904500450045004500450() {
            return 0;
        }

        /* JADX INFO: renamed from: ѐѐѐ0450045004500450, reason: contains not printable characters */
        public static int m8800450045004500450() {
            return 87;
        }

        /* JADX INFO: renamed from: ѻ047Bѻѻѻѻѻ, reason: contains not printable characters */
        public static int m881047B() {
            return 1;
        }

        @NotNull
        public List<Cookie> loadForRequest(@NotNull HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            CollectionsKt.removeAll(this.sessionCookies, AFAServerApi$FidoCookieJar$loadForRequest$1.INSTANCE);
            int i = f508045004500450;
            if (((f5070450045004500450 + i) * i) % m87804500450045004500450() != f5050450045004500450) {
                f508045004500450 = m8800450045004500450();
                f5050450045004500450 = m8800450045004500450();
            }
            LinkedHashSet<Cookie> linkedHashSet = this.sessionCookies;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (((Cookie) obj).matches(url)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public void saveFromResponse(@NotNull final HttpUrl url, @NotNull List<Cookie> cookies) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(cookies, "cookies");
            List<Cookie> list = cookies;
            final ArrayList arrayList = new ArrayList();
            int i = f508045004500450;
            if (((f5070450045004500450 + i) * i) % f50604500450045004500450 != f5050450045004500450) {
                f508045004500450 = m8800450045004500450();
                f5050450045004500450 = 34;
            }
            for (Object obj : list) {
                if (Intrinsics.areEqual(((Cookie) obj).name(), sessionCookieName)) {
                    arrayList.add(obj);
                }
            }
            CollectionsKt.removeAll(this.sessionCookies, new Function1<Cookie, Boolean>() { // from class: com.inmobile.auth.api.AFAServerApi$FidoCookieJar$saveFromResponse$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: ѻ047B047B047Bѻѻѻ, reason: contains not printable characters */
                public static int m886047B047B047B() {
                    return 0;
                }

                /* JADX INFO: renamed from: ѻ047Bѻѻ047Bѻѻ, reason: contains not printable characters */
                public static int m887047B047B() {
                    return 2;
                }

                /* JADX INFO: renamed from: ѻѻ047B047Bѻѻѻ, reason: contains not printable characters */
                public static int m888047B047B() {
                    return 28;
                }

                /* JADX INFO: renamed from: ѻѻѻѻ047Bѻѻ, reason: contains not printable characters */
                public static int m889047B() {
                    return 1;
                }

                @NotNull
                public final Boolean invoke(@NotNull Cookie cookie) {
                    Intrinsics.checkNotNullParameter(cookie, "existingCookie");
                    List<Cookie> list2 = arrayList;
                    HttpUrl httpUrl = url;
                    boolean z = false;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (((m888047B047B() + m889047B()) * m888047B047B()) % m887047B047B() != m886047B047B047B()) {
                                int iM888047B047B = m888047B047B();
                                int iM889047B = (iM888047B047B * (m889047B() + iM888047B047B)) % m887047B047B();
                            }
                            if (Intrinsics.areEqual(cookie.name(), ((Cookie) it.next()).name()) && cookie.matches(httpUrl)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    int iM888047B047B = m888047B047B();
                    int iM889047B = (iM888047B047B * (m889047B() + iM888047B047B)) % m887047B047B();
                    Boolean boolInvoke = invoke((Cookie) obj2);
                    int iM888047B047B2 = ((m888047B047B() + m889047B()) * m888047B047B()) % m887047B047B();
                    m886047B047B047B();
                    return boolInvoke;
                }
            });
            int i2 = f508045004500450;
            if ((i2 * (m881047B() + i2)) % f50604500450045004500450 != 0) {
                f508045004500450 = m8800450045004500450();
                f5050450045004500450 = m8800450045004500450();
            }
            CollectionsKt.addAll(this.sessionCookies, arrayList);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.auth.api.AFAServerApi$afaCall$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.api.AFAServerApi", f = "AFAServerApi.kt", i = {0, 0}, l = {182}, m = "afaCall", n = {OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_GUEST_TEMPLATE_SINGULAR, "url"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ѻ047B047Bѻ047Bѻѻ, reason: contains not printable characters */
        public static int m890047B047B047B() {
            return 1;
        }

        /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻѻ, reason: contains not printable characters */
        public static int m891047B047B() {
            return 3;
        }

        /* JADX INFO: renamed from: ѻѻѻ047B047Bѻѻ, reason: contains not printable characters */
        public static int m892047B047B() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            int i = this.label;
            int iM891047B047B = m891047B047B();
            int iM890047B047B047B = (iM891047B047B * (m890047B047B047B() + iM891047B047B)) % m892047B047B();
            this.label = i | Integer.MIN_VALUE;
            AFAServerApi aFAServerApi = AFAServerApi.this;
            int iM891047B047B2 = m891047B047B();
            int iM890047B047B047B2 = (iM891047B047B2 * (m890047B047B047B() + iM891047B047B2)) % m892047B047B();
            return AFAServerApi.access$afaCall(aFAServerApi, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.auth.api.AFAServerApi$authenticationFinish$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.api.AFAServerApi", f = "AFAServerApi.kt", i = {}, l = {252}, m = "authenticationFinish", n = {}, s = {})
    static final class C00971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00971(Continuation<? super C00971> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ѻ047B047B047B047Bѻѻ, reason: contains not printable characters */
        public static int m893047B047B047B047B() {
            return 1;
        }

        /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻѻ, reason: contains not printable characters */
        public static int m894047B047B047B() {
            return 76;
        }

        /* JADX INFO: renamed from: ѻѻ047B047B047Bѻѻ, reason: contains not printable characters */
        public static int m895047B047B047B() {
            return 0;
        }

        /* JADX INFO: renamed from: ѻѻѻѻѻ047Bѻ, reason: contains not printable characters */
        public static int m896047B() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            int iM894047B047B047B = ((m894047B047B047B() + m893047B047B047B047B()) * m894047B047B047B()) % m896047B();
            m895047B047B047B();
            this.label |= Integer.MIN_VALUE;
            AFAServerApi aFAServerApi = AFAServerApi.this;
            int iM894047B047B047B2 = ((m894047B047B047B() + m893047B047B047B047B()) * m894047B047B047B()) % m896047B();
            m895047B047B047B();
            return aFAServerApi.authenticationFinish(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.auth.api.AFAServerApi$authenticationStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.api.AFAServerApi", f = "AFAServerApi.kt", i = {}, l = {252}, m = "authenticationStart", n = {}, s = {})
    static final class C00981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00981(Continuation<? super C00981> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ѻ047B047Bѻѻ047Bѻ, reason: contains not printable characters */
        public static int m897047B047B047B() {
            return 2;
        }

        /* JADX INFO: renamed from: ѻ047Bѻѻѻ047Bѻ, reason: contains not printable characters */
        public static int m898047B047B() {
            return 96;
        }

        /* JADX INFO: renamed from: ѻѻ047Bѻѻ047Bѻ, reason: contains not printable characters */
        public static int m899047B047B() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM898047B047B = m898047B047B();
            int iM899047B047B = (iM898047B047B * (m899047B047B() + iM898047B047B)) % m897047B047B047B();
            this.result = obj;
            int i = this.label | Integer.MIN_VALUE;
            int iM898047B047B2 = m898047B047B();
            int iM899047B047B2 = (iM898047B047B2 * (m899047B047B() + iM898047B047B2)) % m897047B047B047B();
            this.label = i;
            return AFAServerApi.this.authenticationStart(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.auth.api.AFAServerApi$registrationFinish$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.api.AFAServerApi", f = "AFAServerApi.kt", i = {0, 0}, l = {252}, m = "registrationFinish", n = {"userEntity", "url"}, s = {"L$0", "L$1"})
    static final class C00991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ѻ047B047Bѻ047B047Bѻ, reason: contains not printable characters */
        public static int m904047B047B047B047B() {
            return 2;
        }

        /* JADX INFO: renamed from: ѻ047Bѻѻ047B047Bѻ, reason: contains not printable characters */
        public static int m905047B047B047B() {
            return 0;
        }

        /* JADX INFO: renamed from: ѻѻ047Bѻ047B047Bѻ, reason: contains not printable characters */
        public static int m906047B047B047B() {
            return 1;
        }

        /* JADX INFO: renamed from: ѻѻѻѻ047B047Bѻ, reason: contains not printable characters */
        public static int m907047B047B() {
            return 35;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            AFAServerApi aFAServerApi = AFAServerApi.this;
            int iM907047B047B = ((m907047B047B() + m906047B047B047B()) * m907047B047B()) % m904047B047B047B047B();
            m905047B047B047B();
            return aFAServerApi.registrationFinish(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.auth.api.AFAServerApi$registrationStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.auth.api.AFAServerApi", f = "AFAServerApi.kt", i = {}, l = {252}, m = "registrationStart", n = {}, s = {})
    static final class C01001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ѻ047B047B047B047B047Bѻ, reason: contains not printable characters */
        public static int m908047B047B047B047B047B() {
            return 2;
        }

        /* JADX INFO: renamed from: ѻ047Bѻ047B047B047Bѻ, reason: contains not printable characters */
        public static int m909047B047B047B047B() {
            return 0;
        }

        /* JADX INFO: renamed from: ѻѻ047B047B047B047Bѻ, reason: contains not printable characters */
        public static int m910047B047B047B047B() {
            return 1;
        }

        /* JADX INFO: renamed from: ѻѻѻ047B047B047Bѻ, reason: contains not printable characters */
        public static int m911047B047B047B() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM911047B047B047B = ((m911047B047B047B() + m910047B047B047B047B()) * m911047B047B047B()) % m908047B047B047B047B047B();
            m909047B047B047B047B();
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            AFAServerApi aFAServerApi = AFAServerApi.this;
            int iM911047B047B047B2 = ((m911047B047B047B() + m910047B047B047B047B()) * m911047B047B047B()) % m908047B047B047B047B047B();
            m909047B047B047B047B();
            return aFAServerApi.registrationStart(null, null, this);
        }
    }

    static {
        int i = f5010450045004500450;
        if ((i * (f503045004500450 + i)) % f504045004500450 != 0) {
            f5010450045004500450 = m87704500450();
            f5020450045004500450 = 81;
        }
        Companion = new Companion(null);
        MediaType.Companion companion = MediaType.Companion;
        int i2 = f5010450045004500450;
        if (((f503045004500450 + i2) * i2) % f504045004500450 != f5020450045004500450) {
            f5010450045004500450 = m87704500450();
            f5020450045004500450 = m87704500450();
        }
        mediaTypeJson = companion.get(Constants.Network.ContentType.JSON);
    }

    public AFAServerApi(@NotNull AuthenticatorSiteConfig authenticatorSiteConfig, @NotNull s0.a aVar) {
        Intrinsics.checkNotNullParameter(authenticatorSiteConfig, "siteConfig");
        Intrinsics.checkNotNullParameter(aVar, "logger");
        this.siteConfig = authenticatorSiteConfig;
        this.logger = aVar;
        FidoCookieJar fidoCookieJar = new FidoCookieJar();
        this.fidoCookieJar = fidoCookieJar;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        y0.a.a(builder);
        builder.cookieJar(fidoCookieJar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(40L, timeUnit);
        builder.connectTimeout(40L, timeUnit);
        this.httpClient = builder.build();
        this.json = JsonKt.Json$default((Json) null, AFAServerApi$json$1.INSTANCE, 1, (Object) null);
        HttpUrl.Companion companion = HttpUrl.Companion;
        this.registrationUrl = companion.get(authenticatorSiteConfig.getRegistrationURL());
        this.authenticationURL = companion.get(authenticatorSiteConfig.getAuthenticationURL());
    }

    public static final /* synthetic */ Object access$afaCall(AFAServerApi aFAServerApi, HttpUrl httpUrl, AFARequest aFARequest, Continuation continuation) {
        int iM87704500450 = m87704500450();
        if ((iM87704500450 * (f503045004500450 + iM87704500450)) % m87404500450045004500450() != 0) {
            if (((m87704500450() + f503045004500450) * m87704500450()) % f504045004500450 != f5020450045004500450) {
                f5010450045004500450 = m87704500450();
                f5020450045004500450 = m87704500450();
            }
            f5010450045004500450 = m87704500450();
            f5020450045004500450 = m87704500450();
        }
        return aFAServerApi.afaCall(httpUrl, aFARequest, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object afaCall(HttpUrl httpUrl, AFARequest aFARequest, Continuation<? super AFAResponse> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String strString;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                int i3 = f5010450045004500450;
                if ((i3 * (f503045004500450 + i3)) % m87404500450045004500450() != 0) {
                    f5010450045004500450 = 45;
                    f5020450045004500450 = 17;
                }
                ResultKt.throwOnFailure(objAwait);
                Request.Builder builder = new Request.Builder();
                builder.url(httpUrl);
                RequestBody.Companion companion = RequestBody.Companion;
                Json json = this.json;
                KSerializer kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(AFARequest.class));
                Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                builder.post(companion.create(json.encodeToString(kSerializerSerializer, aFARequest), mediaTypeJson));
                Request requestBuild = OkHttp3Instrumentation.build(builder);
                OkHttpClient okHttpClient = this.httpClient;
                Call callNewCall = okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = httpUrl;
                anonymousClass1.label = 1;
                objAwait = AFAServerApiKt.await(callNewCall, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                httpUrl = (HttpUrl) anonymousClass1.L$1;
                this = (AFAServerApi) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            Response response = (Closeable) objAwait;
            try {
                Response response2 = response;
                if (!response2.isSuccessful()) {
                    ResponseBody responseBodyBody = response2.body();
                    if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                        strString = "(empty)";
                    }
                    this.logger.h("FIDO server error from " + httpUrl + ": Status " + response2.code() + ", body " + strString, new Object[0]);
                    throw new InMobileNetworkException("FIDO server at " + httpUrl + " was unable to fulfill our request: code: " + response2.code() + ComposeSessionReplayConstants.Formats.COLON_SPACE + strString, null, 2, null);
                }
                ResponseBody responseBodyBody2 = response2.body();
                if (responseBodyBody2 == null) {
                    InMobileNetworkException inMobileNetworkException = new InMobileNetworkException("FIDO server at " + httpUrl + " returned an unexpectedly empty response", null, 2, null);
                    int i4 = f5010450045004500450;
                    if ((i4 * (f503045004500450 + i4)) % f504045004500450 == 0) {
                        throw inMobileNetworkException;
                    }
                    f5010450045004500450 = m87704500450();
                    f5020450045004500450 = m87704500450();
                    throw inMobileNetworkException;
                }
                Json json2 = this.json;
                String strString2 = responseBodyBody2.string();
                KSerializer kSerializerSerializer2 = SerializersKt.serializer(json2.getSerializersModule(), Reflection.typeOf(AFAResponse.class));
                Intrinsics.checkNotNull(kSerializerSerializer2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                Object objDecodeFromString = json2.decodeFromString(kSerializerSerializer2, strString2);
                int i5 = f5010450045004500450;
                if (((f503045004500450 + i5) * i5) % f504045004500450 != f5020450045004500450) {
                    f5010450045004500450 = m87704500450();
                    f5020450045004500450 = 9;
                }
                CloseableKt.closeFinally(response, (Throwable) null);
                return objDecodeFromString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            if (e instanceof InMobileException) {
                throw e;
            }
            String message = e.getMessage();
            if (message == null) {
                message = "Unspecified error";
            }
            throw new InMobileFailedException("An error was encountered while attempting to communicate with FIDO server at " + httpUrl + ComposeSessionReplayConstants.Formats.COLON_SPACE + message, null, 2, null);
        }
    }

    private final /* synthetic */ <ExpectedResponseType extends AFAResponse> Object afaCallForResponseType(HttpUrl httpUrl, AFARequest aFARequest, Continuation<? super ExpectedResponseType> continuation) throws Exception {
        InlineMarker.mark(0);
        Object objAfaCall = afaCall(httpUrl, aFARequest, continuation);
        int i = f5010450045004500450;
        if (((f503045004500450 + i) * i) % f504045004500450 != m8750450045004500450()) {
            f5010450045004500450 = 58;
            f5020450045004500450 = m87704500450();
        }
        InlineMarker.mark(1);
        AFAResponse aFAResponse = (AFAResponse) objAfaCall;
        Intrinsics.reifiedOperationMarker(2, "ExpectedResponseType");
        if (aFAResponse != null) {
            if (((m87704500450() + f503045004500450) * m87704500450()) % f504045004500450 != f5020450045004500450) {
                f5010450045004500450 = m87704500450();
                f5020450045004500450 = m87704500450();
            }
            return aFAResponse;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(aFAResponse.getClass()).getSimpleName();
        Intrinsics.reifiedOperationMarker(4, "ExpectedResponseType");
        throw new InvalidResponseException("Server returned a " + simpleName + " when a " + Reflection.getOrCreateKotlinClass(AFAResponse.class).getSimpleName() + " was expected.", null, 2, null);
    }

    /* JADX INFO: renamed from: ѐ045004500450ѐ04500450, reason: contains not printable characters */
    public static int m87404500450045004500450() {
        return 2;
    }

    /* JADX INFO: renamed from: ѐѐ04500450ѐ04500450, reason: contains not printable characters */
    public static int m8750450045004500450() {
        return 0;
    }

    /* JADX INFO: renamed from: ѐѐѐ0450ѐ04500450, reason: contains not printable characters */
    public static int m876045004500450() {
        return 1;
    }

    /* JADX INFO: renamed from: ѐѐѐѐѐ04500450, reason: contains not printable characters */
    public static int m87704500450() {
        return 37;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object authenticationFinish(@NotNull String str, @NotNull String str2, @NotNull byte[] bArr, @NotNull AuthenticatorAssertionResponse authenticatorAssertionResponse, @NotNull Continuation<? super PublicKeyCredentialUserEntity> continuation) throws Exception {
        C00971 c00971;
        AFAResponse aFAResponse;
        if (continuation instanceof C00971) {
            c00971 = (C00971) continuation;
            int i = c00971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00971.label = i - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuation);
            }
        } else {
            c00971 = new C00971(continuation);
        }
        Object objAfaCall = c00971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00971.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAfaCall);
            PublicKeyCredentialForAssertion publicKeyCredentialForAssertion = new PublicKeyCredentialForAssertion(str2, "public-key", (Boolean) null, (JsonObject) null, authenticatorAssertionResponse, 4, (DefaultConstructorMarker) null);
            HttpUrl httpUrl = this.authenticationURL;
            AFAAuthenticationResultRequest aFAAuthenticationResultRequest = new AFAAuthenticationResultRequest(new AFAAuthenticationResultRequest.Data(str, bArr, publicKeyCredentialForAssertion));
            c00971.label = 1;
            objAfaCall = afaCall(httpUrl, aFAAuthenticationResultRequest, c00971);
            if (objAfaCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAfaCall);
        }
        AFAResponse aFAResponse2 = (AFAResponse) objAfaCall;
        if (aFAResponse2 instanceof AFAResultResponse) {
            aFAResponse = aFAResponse2;
        } else {
            int i3 = f5010450045004500450;
            if (((f503045004500450 + i3) * i3) % f504045004500450 != f5020450045004500450) {
                f5010450045004500450 = m87704500450();
                f5020450045004500450 = m87704500450();
            }
            aFAResponse = null;
        }
        AFAResultResponse aFAResultResponse = (AFAResultResponse) aFAResponse;
        if (aFAResultResponse != null) {
            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = new PublicKeyCredentialUserEntity(aFAResultResponse.getData().getUsername(), aFAResultResponse.getData().getUserAccountId(), aFAResultResponse.getData().getUsername());
            int i4 = f5010450045004500450;
            if (((f503045004500450 + i4) * i4) % m87404500450045004500450() != f5020450045004500450) {
                f5010450045004500450 = m87704500450();
                f5020450045004500450 = 29;
            }
            return publicKeyCredentialUserEntity;
        }
        throw new InvalidResponseException("Server returned a " + Reflection.getOrCreateKotlinClass(aFAResponse2.getClass()).getSimpleName() + " when a " + Reflection.getOrCreateKotlinClass(AFAResultResponse.class).getSimpleName() + " was expected.", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object authenticationStart(@NotNull String str, @Nullable byte[] bArr, @NotNull Continuation<? super PublicKeyCredentialRequestOptions> continuation) throws Exception {
        C00981 c00981;
        if (continuation instanceof C00981) {
            c00981 = (C00981) continuation;
            int i = c00981.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00981.label = i - Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(continuation);
            }
        } else {
            c00981 = new C00981(continuation);
        }
        Object objAfaCall = c00981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00981.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAfaCall);
            HttpUrl httpUrl = this.authenticationURL;
            AFAAuthenticationChallengeRequest aFAAuthenticationChallengeRequest = new AFAAuthenticationChallengeRequest(new AFAAuthenticationChallengeRequest.Data(str, bArr));
            c00981.label = 1;
            objAfaCall = afaCall(httpUrl, aFAAuthenticationChallengeRequest, c00981);
            if (objAfaCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = f5010450045004500450;
            if (((f503045004500450 + i3) * i3) % f504045004500450 != f5020450045004500450) {
                int iM87704500450 = m87704500450();
                int i4 = f5010450045004500450;
                if (((f503045004500450 + i4) * i4) % f504045004500450 != m8750450045004500450()) {
                    f5010450045004500450 = 83;
                    f5020450045004500450 = 31;
                }
                f5010450045004500450 = iM87704500450;
                f5020450045004500450 = m87704500450();
            }
            ResultKt.throwOnFailure(objAfaCall);
        }
        AFAResponse aFAResponse = (AFAResponse) objAfaCall;
        AFAAuthenticationChallengeResponse aFAAuthenticationChallengeResponse = (AFAAuthenticationChallengeResponse) (!(aFAResponse instanceof AFAAuthenticationChallengeResponse) ? null : aFAResponse);
        if (aFAAuthenticationChallengeResponse != null) {
            return aFAAuthenticationChallengeResponse.getData().getGetCredOptions();
        }
        throw new InvalidResponseException("Server returned a " + Reflection.getOrCreateKotlinClass(aFAResponse.getClass()).getSimpleName() + " when a " + Reflection.getOrCreateKotlinClass(AFAAuthenticationChallengeResponse.class).getSimpleName() + " was expected.", null, 2, null);
    }

    @NotNull
    public final AuthenticatorSiteConfig getSiteConfig() {
        AuthenticatorSiteConfig authenticatorSiteConfig = this.siteConfig;
        int iM87704500450 = m87704500450();
        int i = f503045004500450;
        int i2 = f5010450045004500450;
        if ((i2 * (m876045004500450() + i2)) % f504045004500450 != 0) {
            f5010450045004500450 = 82;
            f503045004500450 = m87704500450();
        }
        if ((iM87704500450 * (i + iM87704500450)) % f504045004500450 != 0) {
            f503045004500450 = 48;
        }
        return authenticatorSiteConfig;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object registrationFinish(@NotNull String str, @NotNull String str2, @NotNull AuthenticatorAttestationResponse authenticatorAttestationResponse, @NotNull PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, @NotNull Continuation<? super PublicKeyCredentialUserEntity> continuation) throws Exception {
        C00991 c00991;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2;
        HttpUrl httpUrl;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            int i = c00991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00991.label = i - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        Object obj = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00991.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int i3 = f5010450045004500450;
            if ((i3 * (m876045004500450() + i3)) % f504045004500450 != 0) {
                f5010450045004500450 = 33;
                f503045004500450 = 83;
            }
            PublicKeyCredentialForAttestation publicKeyCredentialForAttestation = new PublicKeyCredentialForAttestation(str2, "public-key", (Boolean) null, new JsonObject(MapsKt.emptyMap()), authenticatorAttestationResponse, 4, (DefaultConstructorMarker) null);
            HttpUrl httpUrl2 = this.registrationUrl;
            AFARegistrationResultRequest aFARegistrationResultRequest = new AFARegistrationResultRequest(new AFARegistrationResultRequest.Data(str, publicKeyCredentialUserEntity.getId(), publicKeyCredentialForAttestation));
            int i4 = f5010450045004500450;
            if ((i4 * (m876045004500450() + i4)) % f504045004500450 != 0) {
                f5010450045004500450 = m87704500450();
                f503045004500450 = m87704500450();
            }
            publicKeyCredentialUserEntity2 = publicKeyCredentialUserEntity;
            c00991.L$0 = publicKeyCredentialUserEntity2;
            c00991.L$1 = httpUrl2;
            c00991.label = 1;
            Object objAfaCall = afaCall(httpUrl2, aFARegistrationResultRequest, c00991);
            if (objAfaCall == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAfaCall;
            httpUrl = httpUrl2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpUrl = (HttpUrl) c00991.L$1;
            publicKeyCredentialUserEntity2 = (PublicKeyCredentialUserEntity) c00991.L$0;
            ResultKt.throwOnFailure(obj);
        }
        AFAResponse aFAResponse = (AFAResponse) obj;
        AFAResultResponse aFAResultResponse = (AFAResultResponse) (!(aFAResponse instanceof AFAResultResponse) ? null : aFAResponse);
        if (aFAResultResponse == null) {
            throw new InvalidResponseException("Server returned a " + Reflection.getOrCreateKotlinClass(aFAResponse.getClass()).getSimpleName() + " when a " + Reflection.getOrCreateKotlinClass(AFAResultResponse.class).getSimpleName() + " was expected.", null, 2, null);
        }
        if (Arrays.equals(publicKeyCredentialUserEntity2.getId(), aFAResultResponse.getData().getUserAccountId())) {
            return publicKeyCredentialUserEntity2;
        }
        String strE = f1.e(aFAResultResponse.getData().getUserAccountId());
        String strE2 = f1.e(publicKeyCredentialUserEntity2.getId());
        s0.a.h(httpUrl + " returned user " + strE + ", but " + strE2 + " was expected", new Object[0]);
        throw new InvalidResponseException("Authentication server returned an invalid response", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object registrationStart(@NotNull String str, @NotNull PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, @NotNull Continuation<? super PublicKeyCredentialCreationOptions> continuation) throws Exception {
        C01001 c01001;
        AFAResponse aFAResponse;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object objAfaCall = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01001.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAfaCall);
            int i3 = f5010450045004500450;
            if ((i3 * (f503045004500450 + i3)) % f504045004500450 != 0) {
                f5010450045004500450 = m87704500450();
                f503045004500450 = m87704500450();
            }
            HttpUrl httpUrl = this.registrationUrl;
            AFARegistrationChallengeRequest aFARegistrationChallengeRequest = new AFARegistrationChallengeRequest(new AFARegistrationChallengeRequest.Data(str, publicKeyCredentialUserEntity.getId(), publicKeyCredentialUserEntity.getName(), publicKeyCredentialUserEntity.getDisplayName()));
            c01001.label = 1;
            objAfaCall = afaCall(httpUrl, aFARegistrationChallengeRequest, c01001);
            if (objAfaCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAfaCall);
        }
        AFAResponse aFAResponse2 = (AFAResponse) objAfaCall;
        if (aFAResponse2 instanceof AFARegistrationChallengeResponse) {
            aFAResponse = aFAResponse2;
        } else {
            int i4 = f5010450045004500450;
            if ((i4 * (m876045004500450() + i4)) % f504045004500450 != 0) {
                f5010450045004500450 = m87704500450();
                f503045004500450 = 92;
            }
            aFAResponse = null;
        }
        AFARegistrationChallengeResponse aFARegistrationChallengeResponse = (AFARegistrationChallengeResponse) aFAResponse;
        if (aFARegistrationChallengeResponse != null) {
            return aFARegistrationChallengeResponse.getData().getCreateCredOptions();
        }
        throw new InvalidResponseException("Server returned a " + Reflection.getOrCreateKotlinClass(aFAResponse2.getClass()).getSimpleName() + " when a " + Reflection.getOrCreateKotlinClass(AFARegistrationChallengeResponse.class).getSimpleName() + " was expected.", null, 2, null);
    }

    public /* synthetic */ AFAServerApi(AuthenticatorSiteConfig authenticatorSiteConfig, s0.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticatorSiteConfig, (i & 2) != 0 ? s0.a : aVar);
    }
}
