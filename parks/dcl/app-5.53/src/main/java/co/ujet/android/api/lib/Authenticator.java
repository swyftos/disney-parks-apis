package co.ujet.android.api.lib;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetTokenCallback;
import co.ujet.android.UjetVersion;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.exception.AuthorizationException;
import co.ujet.android.api.lib.exception.JwtSigningException;
import co.ujet.android.api.response.MessageResponse;
import co.ujet.android.clean.data.auth.AuthTokenResponse;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.device.usecase.GetPhoneNumber;
import co.ujet.android.clean.domain.enduser.usecase.SaveEndUser;
import co.ujet.android.clean.entity.auth.AuthTokenRequestPayload;
import co.ujet.android.clean.entity.device.PhoneNumber;
import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.clean.util.AppExecutors;
import co.ujet.android.common.util.JwtUtil;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.UjetLogger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.UjetModule;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/api/lib/Authenticator;", "", "Companion", "OnAuthenticationListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nAuthenticator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Authenticator.kt\nco/ujet/android/api/lib/Authenticator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,511:1\n1863#2,2:512\n*S KotlinDebug\n*F\n+ 1 Authenticator.kt\nco/ujet/android/api/lib/Authenticator\n*L\n320#1:512,2\n*E\n"})
public final class Authenticator {
    public static Authenticator s;
    public final Configuration a;
    public final AppExecutors b;
    public final Serializer c;
    public final UseCaseHandler d;
    public final SaveEndUser e;
    public final GetPhoneNumber f;
    public final SharedPreferences g;
    public AuthToken h;
    public String i;
    public String j;
    public final ReentrantReadWriteLock k;
    public int l;
    public int m;
    public final ArrayList n;
    public final LocalBroadcastManager o;
    public int p;
    public String q;
    public final Uson r;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lco/ujet/android/api/lib/Authenticator$Companion;", "", "", "KEY_AUTH_TOKEN", "Ljava/lang/String;", "KEY_LOG_PROXY_AUTH_TOKEN", "KEY_LOG_PROXY_URL", "KEY_UUID", "SHARED_PREFERENCES_NAME", "Lco/ujet/android/api/lib/Authenticator;", "instance", "Lco/ujet/android/api/lib/Authenticator;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/lib/Authenticator$OnAuthenticationListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface OnAuthenticationListener {
        void a(AuthToken authToken);

        void a(Throwable th);
    }

    public Authenticator(Configuration configuration, Context context, AppExecutors appExecutors, Uson uson, UseCaseHandler useCaseHandler, SaveEndUser saveEndUser, GetPhoneNumber getPhoneNumber) {
        this.a = configuration;
        this.b = appExecutors;
        this.c = uson;
        this.d = useCaseHandler;
        this.e = saveEndUser;
        this.f = getPhoneNumber;
        SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.data.auth", 0);
        this.g = sharedPreferences;
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(context)");
        this.o = localBroadcastManager;
        Uson uson2 = new Uson();
        this.r = uson2;
        this.k = new ReentrantReadWriteLock();
        this.n = new ArrayList();
        this.h = (AuthToken) uson2.deserialize(sharedPreferences.getString("auth_token", null), AuthToken.class);
        this.i = sharedPreferences.getString("log_proxy_url", null);
        this.j = sharedPreferences.getString("log_proxy_auth_token", null);
    }

    public static final void a(final Authenticator authenticator, final int i, final String str) {
        boolean z;
        String str2;
        synchronized (authenticator) {
            z = i < authenticator.l;
        }
        if (z) {
            return;
        }
        if (str == null || str.length() == 0 || !JwtUtil.a(str)) {
            Logger.f("JWT of auth token is invalid", new Object[0]);
            authenticator.a(i, new JwtSigningException("JWT doesn't have a payload"));
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.split("\\.")[1], 8);
            str2 = bArrDecode == null ? null : new String(bArrDecode, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        AuthTokenRequestPayload authTokenRequestPayload = (AuthTokenRequestPayload) authenticator.c.deserialize(str2, AuthTokenRequestPayload.class);
        if (authTokenRequestPayload == null) {
            Logger.f("Auth token request payload doesn't exist", new Object[0]);
            authenticator.a(i, new JwtSigningException("JWT doesn't have a payload"));
            return;
        }
        String strC = authTokenRequestPayload.c();
        if (strC == null) {
            strC = authenticator.c();
        }
        Intrinsics.checkNotNullExpressionValue(strC, "payload.name ?: getUserName()");
        final EndUser endUser = new EndUser(authTokenRequestPayload.b(), strC, authTokenRequestPayload.a(), authTokenRequestPayload.d());
        authenticator.d.a(authenticator.e, new SaveEndUser.RequestValues(endUser));
        if (TextUtils.isEmpty(endUser.c())) {
            authenticator.g.edit().remove("user_name").apply();
        }
        authenticator.d.a(authenticator.f, new GetPhoneNumber.RequestValues(), new UseCase.UseCaseCallback<GetPhoneNumber.ResponseValue>() { // from class: co.ujet.android.api.lib.Authenticator$onRequestToken$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetPhoneNumber.ResponseValue responseValue = (GetPhoneNumber.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                PhoneNumber phoneNumber = responseValue.a;
                Intrinsics.checkNotNullExpressionValue(phoneNumber, "response.phoneNumber");
                this.a.a(i, str, endUser, phoneNumber.a());
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.a(i, str, endUser, null);
            }
        });
    }

    public final String b() {
        String string = this.g.getString(MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.g.edit().putString(MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, string2).apply();
        return string2;
    }

    public final String c() {
        String string = this.g.getString("user_name", null);
        if (string != null) {
            return string;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd HH:mm", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(Date())");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strA = a.a(new Object[]{str}, 1, "Mobile User - %s", "format(...)");
        this.g.edit().putString("user_name", strA).apply();
        return strA;
    }

    public final void d() {
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorRemove2;
        SharedPreferences.Editor editorRemove3;
        this.k.writeLock().lock();
        try {
            this.h = null;
            SharedPreferences.Editor editorEdit = this.g.edit();
            if (editorEdit != null && (editorRemove = editorEdit.remove("auth_token")) != null && (editorRemove2 = editorRemove.remove("log_proxy_url")) != null && (editorRemove3 = editorRemove2.remove("log_proxy_auth_token")) != null) {
                editorRemove3.apply();
            }
            this.k.writeLock().unlock();
            synchronized (this) {
                this.p = 0;
                this.q = null;
                Unit unit = Unit.INSTANCE;
            }
            Logger.b("Invalidated auth token", new Object[0]);
        } catch (Throwable th) {
            this.k.writeLock().unlock();
            throw th;
        }
    }

    public final synchronized boolean e() {
        return this.m < this.l;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e3  */
    /* JADX WARN: Type inference failed for: r5v14, types: [co.ujet.android.api.lib.Authenticator$updateAuthTokenAndLogProxyConfigurations$1, java.lang.Object] */
    public static final void a(final Authenticator authenticator, int i, int i2, String str, EndUser endUser, String str2, String str3) {
        boolean z;
        String message;
        boolean z2;
        Integer endUserId;
        String str4;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences.Editor editorPutString3;
        UjetLogger ujetLogger;
        synchronized (authenticator) {
            z = i < authenticator.l;
        }
        if (z) {
            return;
        }
        if (i2 < 400) {
            AuthTokenResponse authTokenResponse = (AuthTokenResponse) authenticator.c.deserialize(str, AuthTokenResponse.class);
            String authToken = authTokenResponse != null ? authTokenResponse.getAuthToken() : null;
            if (authToken == null || authToken.length() == 0 || !JwtUtil.a(authToken)) {
                z2 = false;
            } else {
                try {
                    byte[] bArrDecode = Base64.decode(authToken.split("\\.")[1], 8);
                    str4 = bArrDecode == null ? null : new String(bArrDecode, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                }
                AuthTokenPayload authTokenPayload = (AuthTokenPayload) authenticator.c.deserialize(str4, AuthTokenPayload.class);
                if (authTokenPayload == null) {
                    z2 = false;
                } else {
                    authenticator.k.writeLock().lock();
                    try {
                        authenticator.h = new AuthToken(authToken, authTokenPayload);
                        String logProxyUrl = authTokenResponse.getLogProxyUrl();
                        String logProxyAuthToken = authTokenResponse.getLogProxyAuthToken();
                        ?? r5 = new Function2<String, String, Unit>() { // from class: co.ujet.android.api.lib.Authenticator$updateAuthTokenAndLogProxyConfigurations$1
                            {
                                super(2);
                            }

                            public final Object invoke(Object obj, Object obj2) {
                                String str5 = (String) obj;
                                String str6 = (String) obj2;
                                Intrinsics.checkNotNullParameter(str5, "proxyUrl");
                                Intrinsics.checkNotNullParameter(str6, "proxyAuthToken");
                                int i3 = Logger.a;
                                Intrinsics.checkNotNullParameter(str5, "logProxyUrl");
                                Intrinsics.checkNotNullParameter(str6, "logProxyAuthToken");
                                UjetLogger ujetLogger2 = Logger.c;
                                if (ujetLogger2 != null) {
                                    Intrinsics.checkNotNullParameter(str5, "proxyUrl");
                                    Intrinsics.checkNotNullParameter(str6, "proxyAuthToken");
                                    ujetLogger2.g = str5;
                                    ujetLogger2.h = str6;
                                    ujetLogger2.a();
                                }
                                Authenticator authenticator2 = this.a;
                                authenticator2.i = str5;
                                authenticator2.j = str6;
                                return Unit.INSTANCE;
                            }
                        };
                        Intrinsics.checkNotNullParameter(authenticator, "<this>");
                        Intrinsics.checkNotNullParameter((Object) r5, "block");
                        if (((Unit) ((logProxyUrl == null || logProxyAuthToken == null) ? null : r5.invoke(logProxyUrl, logProxyAuthToken))) == null && (ujetLogger = Logger.c) != null) {
                            ujetLogger.i = false;
                        }
                        SharedPreferences.Editor editorEdit = authenticator.g.edit();
                        if (editorEdit != null && (editorPutString = editorEdit.putString("auth_token", authenticator.r.serialize(authenticator.h))) != null && (editorPutString2 = editorPutString.putString("log_proxy_url", authenticator.i)) != null && (editorPutString3 = editorPutString2.putString("log_proxy_auth_token", authenticator.j)) != null) {
                            editorPutString3.apply();
                        }
                        authenticator.k.writeLock().unlock();
                        z2 = true;
                    } catch (Throwable th) {
                        authenticator.k.writeLock().unlock();
                        throw th;
                    }
                }
            }
            message = null;
        } else {
            UjetLogger ujetLogger2 = Logger.c;
            if (ujetLogger2 != null) {
                ujetLogger2.i = false;
            }
            MessageResponse messageResponse = (MessageResponse) authenticator.c.deserialize(str, MessageResponse.class);
            if (messageResponse == null || (message = messageResponse.getMessage()) == null) {
                message = "unknown reason";
            }
            Logger.f("Failed to authenticate by %s", message);
            z2 = false;
        }
        int i3 = Logger.a;
        AuthToken authToken2 = authenticator.h;
        if (z2 && authToken2 != null) {
            AuthTokenPayload payload = authToken2.getPayload();
            authenticator.d.a(authenticator.e, new SaveEndUser.RequestValues(new EndUser((payload == null || (endUserId = payload.getEndUserId()) == null) ? 0 : endUserId.intValue(), endUser.c(), endUser.d(), endUser.b(), endUser.e())));
            authenticator.a(i, authToken2);
            Logger.b("Authenticated", new Object[0]);
            return;
        }
        String str5 = authenticator.q;
        if (str5 == null || str5.length() == 0) {
            authenticator.a(i, (message == null || !StringsKt.contains$default(message, "token is invalid", false, 2, (Object) null)) ? new AuthorizationException(message) : new JwtSigningException(message));
            return;
        }
        authenticator.p = 0;
        authenticator.q = null;
        authenticator.a(i, str2, endUser, str3);
        Logger.b("Failed to authenticate may be caused by InAppIvr nonce expiration", new Object[0]);
    }

    public final synchronized void a() {
        int i;
        try {
            if (e()) {
                return;
            }
            final int i2 = this.l + 1;
            this.l = i2;
            this.b.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.Authenticator$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Authenticator.a(this.f$0, i2);
                }
            });
            if (TextUtils.isEmpty(this.q) || (i = this.p) == 0) {
                Logger.b("Begin to authenticate", new Object[0]);
            } else {
                Logger.b("Begin to authenticate with call id: %d, nonce: %s", Integer.valueOf(i), this.q);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void a(final Authenticator authenticator, final int i) {
        Intrinsics.checkNotNullParameter(authenticator, "this$0");
        authenticator.getClass();
        HashMap map = new HashMap();
        map.put("name", authenticator.c());
        UjetInternal.getUjetRequestListener().onSignPayloadRequest(map, UjetPayloadType.AuthToken, new UjetTokenCallback() { // from class: co.ujet.android.api.lib.Authenticator$requestSignedPayload$1
            @Override // co.ujet.android.UjetTokenCallback
            public final void onError() {
                Authenticator authenticator2 = this.a;
                authenticator2.m = Math.max(authenticator2.m, i);
                this.a.o.sendBroadcast(new Intent("co.ujet.broadcast.close_sdk"));
            }

            @Override // co.ujet.android.UjetTokenCallback
            public final void onToken(String str) {
                Authenticator.a(this.a, i, str);
            }
        });
    }

    public final void a(final int i, final Throwable th) {
        this.b.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.Authenticator$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Authenticator.a(this.f$0, i, th);
            }
        });
    }

    public static final void a(Authenticator authenticator, int i, Throwable th) {
        Intrinsics.checkNotNullParameter(authenticator, "this$0");
        Intrinsics.checkNotNullParameter(th, "$throwable");
        int iMax = Math.max(authenticator.m, i);
        authenticator.m = iMax;
        if (iMax < authenticator.l) {
            return;
        }
        Iterator it = authenticator.n.iterator();
        while (it.hasNext()) {
            ((OnAuthenticationListener) it.next()).a(th);
        }
    }

    public final void a(final int i, final AuthToken authToken) {
        UjetLogger ujetLogger;
        AuthTokenPayload payload = authToken.getPayload();
        if (payload == null) {
            return;
        }
        Integer endUserId = payload.getEndUserId();
        int iIntValue = endUserId != null ? endUserId.intValue() : 0;
        if (iIntValue != 0 && (ujetLogger = Logger.c) != null) {
            ujetLogger.e = iIntValue == 0 ? null : String.valueOf(iIntValue);
        }
        if (payload.getSubdomain() != null) {
            int i2 = Logger.a;
            String subdomain = payload.getSubdomain();
            UjetLogger ujetLogger2 = Logger.c;
            if (ujetLogger2 != null) {
                ujetLogger2.f = subdomain;
                ujetLogger2.b.setSubdomain(subdomain);
            }
        }
        this.b.b.execute(new Runnable() { // from class: co.ujet.android.api.lib.Authenticator$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Authenticator.a(this.f$0, i, authToken);
            }
        });
    }

    public static final void a(Authenticator authenticator, int i, AuthToken authToken) {
        Intrinsics.checkNotNullParameter(authenticator, "this$0");
        Intrinsics.checkNotNullParameter(authToken, "$authToken");
        int iMax = Math.max(authenticator.m, i);
        authenticator.m = iMax;
        if (iMax < authenticator.l) {
            return;
        }
        Iterator it = authenticator.n.iterator();
        while (it.hasNext()) {
            ((OnAuthenticationListener) it.next()).a(authToken);
        }
    }

    public final void a(int i, String str, EndUser endUser, String str2) {
        boolean z;
        String str3;
        String str4;
        String string;
        synchronized (this) {
            z = i < this.l;
        }
        if (z) {
            return;
        }
        String str5 = this.a.a;
        String strOnRequestPushToken = UjetInternal.getUjetRequestListener().onRequestPushToken();
        String strB = b();
        String str6 = Configuration.Companion.a().t;
        Integer numValueOf = Integer.valueOf(this.p);
        String str7 = this.q;
        JSONArray jSONArray = new JSONArray();
        Iterator it = EntryPointFactory.INSTANCE.provideEntryPoints(UjetModule.class).iterator();
        while (it.hasNext()) {
            jSONArray.put(((UjetModule) it.next()).getModuleName());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            str3 = str;
            try {
                JSONObject jSONObjectPut = new JSONObject().put("company_id", str5).put("token", str3);
                JSONObject jSONObjectPut2 = new JSONObject().put("device_type", "android").put("device_token", strOnRequestPushToken).put("device_uuid", strB).put("app_identifier", str6);
                str4 = str2;
                try {
                    JSONObject jSONObjectPut3 = jSONObject.put("end_user", jSONObjectPut.put("device", jSONObjectPut2.putOpt("phone_number", str4).put("modules", jSONArray)));
                    if (str7 != null) {
                        jSONObjectPut3.putOpt("nonce", str7).putOpt("call_id", numValueOf);
                    }
                    string = jSONObjectPut3 == null ? jSONObjectPut3.toString() : JSONObjectInstrumentation.toString(jSONObjectPut3);
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                    string = null;
                }
            } catch (JSONException e2) {
                e = e2;
                str4 = str2;
                e.printStackTrace();
                string = null;
                HttpRequest.Builder builderA = new HttpRequest.Builder(this.a.c, "auth/token", HttpMethod.Post).a("Ujet-Sdk-Version", UjetVersion.BUILD);
                builderA.g = string;
                builderA.a("Content-Type", "application/json; charset=UTF-8");
                HttpRequest httpRequestA = builderA.a();
                ExecutorService executorService = this.b.a;
                Authenticator$requestAuthToken$1 authenticator$requestAuthToken$1 = new Authenticator$requestAuthToken$1(this, i, endUser, str3, str4);
                Intrinsics.checkNotNullParameter(httpRequestA, "httpRequest");
                executorService.execute(new HttpProcessor(httpRequestA, true, authenticator$requestAuthToken$1));
            }
        } catch (JSONException e3) {
            e = e3;
            str3 = str;
        }
        HttpRequest.Builder builderA2 = new HttpRequest.Builder(this.a.c, "auth/token", HttpMethod.Post).a("Ujet-Sdk-Version", UjetVersion.BUILD);
        builderA2.g = string;
        builderA2.a("Content-Type", "application/json; charset=UTF-8");
        HttpRequest httpRequestA2 = builderA2.a();
        ExecutorService executorService2 = this.b.a;
        Authenticator$requestAuthToken$1 authenticator$requestAuthToken$2 = new Authenticator$requestAuthToken$1(this, i, endUser, str3, str4);
        Intrinsics.checkNotNullParameter(httpRequestA2, "httpRequest");
        executorService2.execute(new HttpProcessor(httpRequestA2, true, authenticator$requestAuthToken$2));
    }
}
