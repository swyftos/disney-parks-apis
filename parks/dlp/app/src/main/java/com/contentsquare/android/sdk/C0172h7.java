package com.contentsquare.android.sdk;

import android.app.Application;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent;
import com.contentsquare.android.internal.core.telemetry.event.CustomEvent;
import com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1;
import com.contentsquare.android.sdk.C0172h7;
import com.contentsquare.android.sdk.C0212l7;
import com.contentsquare.android.sdk.F;
import com.contentsquare.android.sdk.InterfaceC0102a7;
import com.contentsquare.android.sdk.Q2;
import com.contentsquare.android.sdk.T3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1855#2,2:279\n766#2:281\n857#2,2:282\n1855#2,2:284\n1855#2,2:286\n1855#2,2:288\n1855#2,2:290\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager\n*L\n213#1:279,2\n219#1:281\n219#1:282,2\n219#1:284,2\n263#1:286,2\n267#1:288,2\n271#1:290,2\n*E\n"})
public final class C0172h7 implements PreferencesStore.PreferencesStoreListener {

    @NotNull
    public final C0252p7 a;

    @NotNull
    public final LifecycleOwner b;

    @NotNull
    public final C0212l7 c;

    @NotNull
    public final C0142e7 d;

    @NotNull
    public final C0142e7 e;

    @NotNull
    public final A7 f;

    @NotNull
    public final F g;

    @NotNull
    public final J6 h;

    @NotNull
    public final Logger i;

    @NotNull
    public final ArrayList j;

    @NotNull
    public final ArrayList k;
    public long l;

    @Nullable
    public Long m;

    @NotNull
    public final CoroutineScope n;
    public boolean o;

    @NotNull
    public final TelemetryManager$lifecycleObserver$1 p;

    @NotNull
    public int q;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.h7$a */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PreferencesKey.values().length];
            try {
                iArr[PreferencesKey.RAW_CONFIGURATION_AS_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreferencesKey.FORGET_ME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1] */
    public C0172h7(Application application, PreferencesStore preferencesStore, LifecycleOwner lifecycleOwner, C0212l7 c0212l7, J6 j6, DeviceInfo deviceInfo, Configuration configuration) {
        C0252p7 c0252p7 = new C0252p7();
        C0142e7 c0142e7 = new C0142e7();
        C0142e7 c0142e8 = new C0142e7();
        A7 a7 = new A7();
        F f = new F(0);
        HttpConnection httpConnection = new HttpConnection();
        FileStorageUtil fileStorageUtil = new FileStorageUtil();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(c0252p7, "telemetryReportProcessor");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(c0212l7, "telemetryPolicy");
        Intrinsics.checkNotNullParameter(c0142e7, "customEventCollector");
        Intrinsics.checkNotNullParameter(c0142e8, "apiUsageCollector");
        Intrinsics.checkNotNullParameter(a7, "timeCollector");
        Intrinsics.checkNotNullParameter(f, "appLifeCycleEventCollector");
        Intrinsics.checkNotNullParameter(j6, "staticCollector");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        this.a = c0252p7;
        this.b = lifecycleOwner;
        this.c = c0212l7;
        this.d = c0142e7;
        this.e = c0142e8;
        this.f = a7;
        this.g = f;
        this.h = j6;
        this.i = new Logger("TelemetryManager");
        this.j = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = System.currentTimeMillis();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.n = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceNewSingleThreadExecutor));
        this.o = true;
        this.p = new DefaultLifecycleObserver() { // from class: com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1

            @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1$onStop$1", f = "TelemetryManager.kt", i = {}, l = {SyslogConstants.LOG_AUTHPRIV, Currencies.BZD}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1855#2,2:279\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n*L\n79#1:279,2\n*E\n"})
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public Iterator a;
                public int b;
                public final /* synthetic */ C0172h7 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C0172h7 c0172h7, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.c = c0172h7;
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.c, continuation);
                }

                public final Object invoke(Object obj, Object obj2) {
                    return new a(this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Iterator it;
                    String str;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.b;
                    try {
                        if (i != 0) {
                            if (i == 1) {
                                it = this.a;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            C0212l7 c0212l7 = this.c.c;
                            c0212l7.a.putBoolean(PreferencesKey.TELEMETRY_IS_REPORT_SENT, true);
                            c0212l7.a.putLong(PreferencesKey.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, System.currentTimeMillis());
                            c0212l7.a.putLong(PreferencesKey.TELEMETRY_CUSTOMER_APP_CODE_VERSION, c0212l7.b.getBuildInformation().getApplicationVersionCode());
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        it = this.c.j.iterator();
                        while (it.hasNext()) {
                            InterfaceC0102a7 interfaceC0102a7 = (InterfaceC0102a7) it.next();
                            this.a = it;
                            this.b = 1;
                            if (interfaceC0102a7.a(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (((T3) this.c.c.c.getValue()).b()) {
                            switch (((T3) this.c.c.c.getValue()).a()) {
                                case 1:
                                    str = "install";
                                    break;
                                case 2:
                                    str = "update";
                                    break;
                                case 3:
                                    str = "fortnightly";
                                    break;
                                case 4:
                                    str = "forced";
                                    break;
                                case 5:
                                    str = "config";
                                    break;
                                case 6:
                                    str = "rejected";
                                    break;
                                default:
                                    throw null;
                            }
                            C0172h7 c0172h7 = this.c;
                            this.a = null;
                            this.b = 2;
                            if (C0172h7.a(c0172h7, str, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            C0212l7 c0212l8 = this.c.c;
                            c0212l8.a.putBoolean(PreferencesKey.TELEMETRY_IS_REPORT_SENT, true);
                            c0212l8.a.putLong(PreferencesKey.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, System.currentTimeMillis());
                            c0212l8.a.putLong(PreferencesKey.TELEMETRY_CUSTOMER_APP_CODE_VERSION, c0212l8.b.getBuildInformation().getApplicationVersionCode());
                        }
                    } catch (Throwable th) {
                        Q2.a(this.c.i, "Telemetry onStop life cycle event failed", th);
                    }
                    return Unit.INSTANCE;
                }
            }

            public final void onCreate(@NotNull LifecycleOwner lifecycleOwner2) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                try {
                    F f2 = this.a.g;
                    f2.getClass();
                    f2.a(new AppLifeCycleEvent("start", 1L));
                } catch (Throwable th) {
                    Q2.a(this.a.i, "Telemetry onCreate life cycle event failed", th);
                }
            }

            public final void onStart(@NotNull LifecycleOwner lifecycleOwner2) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                try {
                    C0172h7 c0172h7 = this.a;
                    if (c0172h7.o) {
                        c0172h7.o = false;
                        return;
                    }
                    c0172h7.a();
                    F f2 = this.a.g;
                    f2.c = ((Number) f2.a.invoke()).longValue();
                    f2.a(new AppLifeCycleEvent("foreground", 1L));
                } catch (Throwable th) {
                    Q2.a(this.a.i, "Telemetry onStart life cycle event failed", th);
                }
            }

            public final void onStop(@NotNull LifecycleOwner lifecycleOwner2) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                F f2 = this.a.g;
                f2.a(new AppLifeCycleEvent("duration", ((Number) f2.a.invoke()).longValue() - f2.c));
                f2.a(new AppLifeCycleEvent("background", 1L));
                C0172h7 c0172h7 = this.a;
                BuildersKt.launch$default(c0172h7.n, (CoroutineContext) null, (CoroutineStart) null, new a(c0172h7, null), 3, (Object) null);
            }
        };
        this.q = 2;
        try {
            preferencesStore.registerOnChangedListener(this);
            a(new K6(j6));
            a(new C0218m3(new C0228n3(HttpConnection.INSTANCE.getResponseFlow()), preferencesStore));
            a(new C0122c7(c0142e7, new C0152f7(fileStorageUtil, application, "custom")));
            a(new C0338y7(a7, new C0291t7(application, fileStorageUtil)));
            a(new D(f, new C0152f7(fileStorageUtil, application, "life_cycle")));
            a(new C0149f4(c0142e8, new C0152f7(fileStorageUtil, application, "api_usage"), preferencesStore));
            C0112b7 c0112b7 = new C0112b7(httpConnection, deviceInfo, configuration);
            Intrinsics.checkNotNullParameter(c0112b7, "subscriber");
            if (arrayList.contains(c0112b7)) {
                return;
            }
            arrayList.add(c0112b7);
        } catch (Throwable th) {
            Q2.a(this.i, "Failed to initialize Telemetry service", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1 A[LOOP:1: B:34:0x00cb->B:36:0x00d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119 A[LOOP:3: B:42:0x0113->B:44:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0145 A[LOOP:4: B:47:0x013f->B:49:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x017e A[LOOP:5: B:51:0x0178->B:53:0x017e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0196 A[LOOP:6: B:55:0x0190->B:57:0x0196, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(C0172h7 c0172h7, String str, Continuation continuation) throws JSONException {
        C0192j7 c0192j7;
        C0172h7 c0172h8;
        Iterator it;
        String str2;
        String str3;
        Long l;
        long jCurrentTimeMillis;
        C0232n7 c0232n7;
        C0252p7 c0252p7;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ArrayList arrayList;
        JSONObject jSONObject3;
        ArrayList arrayList2;
        Iterator<String> itKeys;
        Iterator it2;
        Iterator it3;
        Iterator<String> itKeys2;
        Iterator<String> itKeys3;
        c0172h7.getClass();
        if (continuation instanceof C0192j7) {
            c0192j7 = (C0192j7) continuation;
            int i = c0192j7.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0192j7.f = i - Integer.MIN_VALUE;
            } else {
                c0192j7 = new C0192j7(c0172h7, continuation);
            }
        } else {
            c0192j7 = new C0192j7(c0172h7, continuation);
        }
        Object obj = c0192j7.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0192j7.f;
        if (i2 != 0) {
            if (i2 == 1) {
                it = c0192j7.c;
                String str4 = c0192j7.b;
                C0172h7 c0172h9 = c0192j7.a;
                ResultKt.throwOnFailure(obj);
                str2 = str4;
                c0172h8 = c0172h9;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str5 = c0192j7.b;
                c0172h8 = c0192j7.a;
                ResultKt.throwOnFailure(obj);
                str3 = str5;
            }
            l = c0172h8.m;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c0252p7 = c0172h8.a;
            c0252p7.getClass();
            jSONObject = new JSONObject();
            jSONObject2 = new JSONObject();
            ArrayList<JSONObject> arrayList3 = c0252p7.a;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (JSONObject jSONObject4 : arrayList3) {
                itKeys3 = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "event.keys()");
                while (itKeys3.hasNext()) {
                    String next = itKeys3.next();
                    jSONObject2.put(next, jSONObject4.get(next));
                }
                arrayList.add(Unit.INSTANCE);
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put("properties", jSONObject2);
            jSONObject3 = new JSONObject();
            ArrayList<JSONObject> arrayList4 = c0252p7.b;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (JSONObject jSONObject5 : arrayList4) {
                itKeys2 = jSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "event.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject3.put(next2, jSONObject5.get(next2));
                }
                arrayList2.add(Unit.INSTANCE);
            }
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("performance", jSONObject3);
            itKeys = c0252p7.c.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "networkEvent.keys()");
            while (itKeys.hasNext()) {
                String next3 = itKeys.next();
                jSONObject.put(next3, c0252p7.c.get(next3));
            }
            jSONObject.put("time", c0252p7.d);
            jSONObject.put("lifecycle", c0252p7.e);
            jSONObject.put("public", c0252p7.f);
            c0232n7 = new C0232n7(jSONObject, c0172h8.l, jCurrentTimeMillis, str3);
            it2 = c0172h8.k.iterator();
            while (it2.hasNext()) {
                ((AbstractC0281s7) it2.next()).b(c0232n7);
            }
            c0172h8.l = jCurrentTimeMillis;
            it3 = c0172h8.j.iterator();
            while (it3.hasNext()) {
                ((InterfaceC0102a7) it3.next()).c();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        c0172h8 = c0172h7;
        it = c0172h7.j.iterator();
        str2 = str;
        while (it.hasNext()) {
            InterfaceC0102a7 interfaceC0102a7 = (InterfaceC0102a7) it.next();
            c0192j7.a = c0172h8;
            c0192j7.b = str2;
            c0192j7.c = it;
            c0192j7.f = 1;
            if (interfaceC0102a7.a(c0192j7) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0252p7 c0252p8 = c0172h8.a;
        ArrayList arrayList5 = c0172h8.j;
        c0192j7.a = c0172h8;
        c0192j7.b = str2;
        c0192j7.c = null;
        c0192j7.f = 2;
        if (c0252p8.a(arrayList5, c0192j7) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str2;
        l = c0172h8.m;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c0252p7 = c0172h8.a;
        c0252p7.getClass();
        jSONObject = new JSONObject();
        jSONObject2 = new JSONObject();
        ArrayList<JSONObject> arrayList6 = c0252p7.a;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        while (r4.hasNext()) {
            itKeys3 = jSONObject4.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys3, "event.keys()");
            while (itKeys3.hasNext()) {
                String next4 = itKeys3.next();
                jSONObject2.put(next4, jSONObject4.get(next4));
            }
            arrayList.add(Unit.INSTANCE);
        }
        Unit unit3 = Unit.INSTANCE;
        jSONObject.put("properties", jSONObject2);
        jSONObject3 = new JSONObject();
        ArrayList<JSONObject> arrayList7 = c0252p7.b;
        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        while (r4.hasNext()) {
            itKeys2 = jSONObject5.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "event.keys()");
            while (itKeys2.hasNext()) {
                String next5 = itKeys2.next();
                jSONObject3.put(next5, jSONObject5.get(next5));
            }
            arrayList2.add(Unit.INSTANCE);
        }
        Unit unit4 = Unit.INSTANCE;
        jSONObject.put("performance", jSONObject3);
        itKeys = c0252p7.c.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "networkEvent.keys()");
        while (itKeys.hasNext()) {
            String next6 = itKeys.next();
            jSONObject.put(next6, c0252p7.c.get(next6));
        }
        jSONObject.put("time", c0252p7.d);
        jSONObject.put("lifecycle", c0252p7.e);
        jSONObject.put("public", c0252p7.f);
        c0232n7 = new C0232n7(jSONObject, c0172h8.l, jCurrentTimeMillis, str3);
        it2 = c0172h8.k.iterator();
        while (it2.hasNext()) {
            ((AbstractC0281s7) it2.next()).b(c0232n7);
        }
        c0172h8.l = jCurrentTimeMillis;
        it3 = c0172h8.j.iterator();
        while (it3.hasNext()) {
            ((InterfaceC0102a7) it3.next()).c();
        }
        return Unit.INSTANCE;
    }

    public final void b() {
        if (this.q == 2) {
            this.q = 1;
            this.l = System.currentTimeMillis();
            this.m = null;
            this.i.d("Telemetry service started");
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                ((InterfaceC0102a7) it.next()).start();
            }
            this.b.getLifecycle().addObserver(this.p);
            return;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((InterfaceC0102a7) obj).a() == 2) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0102a7) it2.next()).start();
        }
    }

    @Override // com.contentsquare.android.core.features.preferences.PreferencesStore.PreferencesStoreListener
    public final void onPreferenceChanged(@NotNull PreferencesKey preferencesKey) {
        Intrinsics.checkNotNullParameter(preferencesKey, Action.KEY_ATTRIBUTE);
        int i = a.a[preferencesKey.ordinal()];
        if (i == 1 || i == 2) {
            a();
        }
    }

    public final <T> void a(@NotNull String str, @NotNull T t) {
        Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(t, "value");
        this.d.a(new CustomEvent(str, t.toString()));
    }

    public final void a() {
        try {
            if (((T3) this.c.d.getValue()).b()) {
                b();
            } else {
                this.m = Long.valueOf(System.currentTimeMillis());
                this.q = 2;
                C0252p7 c0252p7 = this.a;
                c0252p7.a.clear();
                c0252p7.b.clear();
                c0252p7.c = new JSONObject();
                c0252p7.d = new JSONObject();
                c0252p7.e = new JSONObject();
                c0252p7.f = new JSONObject();
                BuildersKt.launch$default(this.n, (CoroutineContext) null, (CoroutineStart) null, new C0202k7(this, null), 3, (Object) null);
                this.i.d("Telemetry service stopped");
            }
        } catch (Throwable th) {
            Q2.a(this.i, "Failed to start Telemetry service", th);
        }
    }

    public final void a(@NotNull InterfaceC0102a7 interfaceC0102a7) {
        Intrinsics.checkNotNullParameter(interfaceC0102a7, "collectorAgent");
        if (this.j.contains(interfaceC0102a7)) {
            return;
        }
        this.j.add(interfaceC0102a7);
    }
}
