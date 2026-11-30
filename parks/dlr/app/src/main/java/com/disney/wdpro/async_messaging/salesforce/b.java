package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;
import android.content.res.Resources;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u0000 /2\u00020\u0001:\u00010B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0087@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b \u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R#\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010\u001b¨\u00061"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/b;", "", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/async_messaging/analytics/b;", "adobe", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/async_messaging/analytics/b;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/monitor/l;)V", "", "l", "()V", "", "e", "()Ljava/lang/String;", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Landroid/location/Address;", "h", PassesResourceConstants.AffiliationConstants.NAME, "i", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/utils/e;", "commonsLocationUtils", "m", "(Lcom/disney/wdpro/commons/utils/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/async_messaging/analytics/b;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/commons/monitor/l;", "", "parameters", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "sde", "Ljava/lang/String;", "getSde", "j", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBusinessParameters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessParameters.kt\ncom/disney/wdpro/async_messaging/salesforce/BusinessParameters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n"})
public final class b {

    @NotNull
    public static final String KEY_ADOBE = "Adobe_Session_ID";

    @NotNull
    public static final String KEY_CITY = "City";

    @NotNull
    public static final String KEY_COUNTRY = "Country";

    @NotNull
    public static final String KEY_DEVICE = "Device_Type";

    @NotNull
    public static final String KEY_IN_PARK = "In_Park";

    @NotNull
    public static final String KEY_LANGUAGE = "Language";

    @NotNull
    public static final String KEY_MOBILE_DESKTOP = "Mobile_or_Desktop";

    @NotNull
    public static final String KEY_STATE = "State";

    @NotNull
    public static final String KEY_SWID = "SWID";

    @NotNull
    public static final String KEY_URL = "URL";

    @NotNull
    public static final String KEY_WIFI_MOBILE = "Wifi_or_Mobile";

    @NotNull
    private final com.disney.wdpro.async_messaging.analytics.b adobe;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final Map<String, String> parameters;

    @Nullable
    private String sde;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.salesforce.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/b$a;", "", "<init>", "()V", "Ljava/util/Locale;", "b", "()Ljava/util/Locale;", "locale", "", "a", "(Ljava/util/Locale;)Ljava/lang/String;", "KEY_SWID", "Ljava/lang/String;", "KEY_ADOBE", "KEY_CITY", "KEY_STATE", "KEY_COUNTRY", "KEY_IN_PARK", "KEY_DEVICE", "KEY_WIFI_MOBILE", "KEY_URL", "KEY_MOBILE_DESKTOP", "KEY_LANGUAGE", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nBusinessParameters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessParameters.kt\ncom/disney/wdpro/async_messaging/salesforce/BusinessParameters$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull Locale locale) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            String language = locale.getLanguage();
            String country = locale.getCountry();
            if (country.length() == 0) {
                Intrinsics.checkNotNull(language);
                Locale locale2 = Locale.US;
                Intrinsics.checkNotNullExpressionValue(locale2, "US");
                country = language.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(country, "toUpperCase(...)");
            }
            Intrinsics.checkNotNull(country);
            Locale locale3 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale3, "US");
            String upperCase = country.toUpperCase(locale3);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return language + APCommerceConstants.UNDERLINE + upperCase;
        }

        @NotNull
        public final Locale b() {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            Intrinsics.checkNotNull(locale);
            return locale;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.salesforce.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.BusinessParameters", f = "BusinessParameters.kt", i = {}, l = {167}, m = "reverseLocationLookup", n = {}, s = {}, v = 1)
    static final class C0025b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0025b(Continuation<? super C0025b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.h(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0005\u001a(\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u0001 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Landroid/location/Address;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.BusinessParameters$reverseLocationLookup$addresses$1", f = "BusinessParameters.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super List<Address>>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Location locationC = b.this.locationMonitor.c(true);
            Geocoder geocoder = new Geocoder(b.this.context, Locale.US);
            if (locationC == null) {
                return null;
            }
            try {
                return geocoder.getFromLocation(locationC.getLatitude(), locationC.getLongitude(), 1);
            } catch (IOException | NullPointerException unused) {
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<Address>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.BusinessParameters", f = "BusinessParameters.kt", i = {}, l = {152}, m = "updateAddress", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.k(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.BusinessParameters", f = "BusinessParameters.kt", i = {0}, l = {RecyclerViewConstants.SELECTED_PASSES_SECTION}, m = "updateParameters", n = {"commonsLocationUtils"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.m(null, this);
        }
    }

    @Inject
    public b(@NotNull Context context, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull com.disney.wdpro.async_messaging.analytics.b bVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(bVar, "adobe");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        this.context = context;
        this.authenticationManager = fVar;
        this.adobe = bVar;
        this.ioDispatcher = l0Var;
        this.locationMonitor = lVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.parameters = linkedHashMap;
        linkedHashMap.put(KEY_MOBILE_DESKTOP, "mobile");
        i("feature/menu");
        l();
    }

    private final String e() throws JSONException {
        String str = this.sde;
        if (str != null) {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() >= 1) {
                Object obj = jSONArray.get(0);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("lead") : null;
                if (jSONObject2 != null) {
                    return jSONObject2.getString("leadId");
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation<? super List<? extends Address>> continuation) {
        C0025b c0025b;
        if (continuation instanceof C0025b) {
            c0025b = (C0025b) continuation;
            int i = c0025b.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0025b.label = i - Integer.MIN_VALUE;
            } else {
                c0025b = new C0025b(continuation);
            }
        } else {
            c0025b = new C0025b(continuation);
        }
        Object objG = c0025b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0025b.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            c cVar = new c(null);
            c0025b.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, cVar, c0025b);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        List list = (List) objG;
        if (list != null) {
            return list;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objH = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            dVar.label = 1;
            objH = h(dVar);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objH);
        }
        List list = (List) objH;
        if (list == null || list.isEmpty()) {
            this.parameters.put(KEY_CITY, "");
            this.parameters.put(KEY_STATE, "");
            this.parameters.put(KEY_COUNTRY, "");
        } else {
            Address address = (Address) CollectionsKt.first(list);
            this.parameters.put(KEY_CITY, address.getLocality());
            this.parameters.put(KEY_STATE, address.getAdminArea());
            this.parameters.put(KEY_COUNTRY, address.getCountryName());
        }
        return Unit.INSTANCE;
    }

    private final void l() {
        Map<String, String> map = this.parameters;
        Companion companion = INSTANCE;
        map.put(KEY_LANGUAGE, companion.a(companion.b()));
    }

    @Nullable
    public final String f() {
        Object systemService = this.context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
        if (networkInfo != null && Intrinsics.areEqual(networkInfo.getState().toString(), "CONNECTED")) {
            return "wifi";
        }
        if (networkInfo2 == null || !Intrinsics.areEqual(networkInfo2.getState().toString(), "CONNECTED")) {
            return null;
        }
        return "mobile";
    }

    @NotNull
    public final Map<String, String> g() {
        return this.parameters;
    }

    public final void i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        this.parameters.put(KEY_URL, name);
    }

    public final void j(@Nullable String str) {
        this.sde = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object m(@NotNull com.disney.wdpro.commons.utils.e eVar, @NotNull Continuation<? super Unit> continuation) throws JSONException {
        e eVar2;
        if (continuation instanceof e) {
            eVar2 = (e) continuation;
            int i = eVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar2.label = i - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(continuation);
            }
        } else {
            eVar2 = new e(continuation);
        }
        Object obj = eVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            l();
            Map<String, String> map = this.parameters;
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = "";
            }
            map.put(KEY_SWID, userSwid);
            Map<String, String> map2 = this.parameters;
            String strF = f();
            if (strF == null) {
                strF = "";
            }
            map2.put(KEY_WIFI_MOBILE, strF);
            Map<String, String> map3 = this.parameters;
            String campaignId = this.adobe.getCampaignId();
            map3.put(KEY_ADOBE, campaignId != null ? campaignId : "");
            eVar2.L$0 = eVar;
            eVar2.label = 1;
            if (k(eVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (com.disney.wdpro.commons.utils.e) eVar2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.parameters.put(KEY_IN_PARK, String.valueOf(com.disney.wdpro.commons.utils.e.b(eVar, false, false, 3, (Object) null)));
        this.parameters.put(KEY_DEVICE, "Android " + Build.VERSION.SDK_INT);
        String strE = e();
        if (strE != null) {
            this.parameters.put(KEY_URL, strE);
        }
        return Unit.INSTANCE;
    }
}
