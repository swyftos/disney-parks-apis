package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.AdobeCallback;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u001e B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010$R*\u0010-\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u0019\u001a\u0004\b*\u0010+R6\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010.2\f\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010.8\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010/\u0012\u0004\b2\u0010\u0019\u001a\u0004\b0\u00101R6\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u0001042\f\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u0001048\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\b\u0016\u00105\u0012\u0004\b8\u0010\u0019\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/t0;", "", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "assuranceSharedStateManager", "Ljava/util/concurrent/ScheduledExecutorService;", "executorService", "Lcom/adobe/marketing/mobile/assurance/internal/m0;", "quickConnectCallback", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/d0;Ljava/util/concurrent/ScheduledExecutorService;Lcom/adobe/marketing/mobile/assurance/internal/m0;)V", "", "orgId", "clientId", "Lcom/adobe/marketing/mobile/assurance/internal/u0;", "Lld/o;", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "response", "", "h", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/u0;)V", "jsonString", "Lcom/adobe/marketing/mobile/assurance/internal/t0$b;", "g", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/assurance/internal/t0$b;", "f", "()V", "i", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "a", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "b", "Ljava/util/concurrent/ScheduledExecutorService;", "Lcom/adobe/marketing/mobile/assurance/internal/m0;", "", "I", "retryCount", "", "<set-?>", "e", "Z", "isActive$assurance_phoneRelease", "()Z", "isActive$assurance_phoneRelease$annotations", "isActive", "Ljava/util/concurrent/Future;", "Ljava/util/concurrent/Future;", "getDeviceCreationTaskHandle$assurance_phoneRelease", "()Ljava/util/concurrent/Future;", "getDeviceCreationTaskHandle$assurance_phoneRelease$annotations", "deviceCreationTaskHandle", "Ljava/util/concurrent/ScheduledFuture;", "Ljava/util/concurrent/ScheduledFuture;", "getDeviceStatusTaskHandle$assurance_phoneRelease", "()Ljava/util/concurrent/ScheduledFuture;", "getDeviceStatusTaskHandle$assurance_phoneRelease$annotations", "deviceStatusTaskHandle", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickConnectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickConnectManager.kt\ncom/adobe/marketing/mobile/assurance/internal/QuickConnectManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d0 assuranceSharedStateManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ScheduledExecutorService executorService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final m0 quickConnectCallback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile int retryCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private volatile boolean isActive;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Future<?> deviceCreationTaskHandle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private ScheduledFuture<?> deviceStatusTaskHandle;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.t0$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/t0$b;", "", "", "sessionId", NotificationUtils.KEY_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QuickConnectSessionDetails {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String sessionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String token;

        public QuickConnectSessionDetails(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "sessionId");
            Intrinsics.checkNotNullParameter(str2, NotificationUtils.KEY_TOKEN);
            this.sessionId = str;
            this.token = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickConnectSessionDetails)) {
                return false;
            }
            QuickConnectSessionDetails quickConnectSessionDetails = (QuickConnectSessionDetails) other;
            return Intrinsics.areEqual(this.sessionId, quickConnectSessionDetails.sessionId) && Intrinsics.areEqual(this.token, quickConnectSessionDetails.token);
        }

        public int hashCode() {
            return (this.sessionId.hashCode() * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuickConnectSessionDetails(sessionId=" + this.sessionId + ", token=" + this.token + ')';
        }
    }

    public t0(@NotNull d0 d0Var, @NotNull ScheduledExecutorService scheduledExecutorService, @NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "assuranceSharedStateManager");
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "executorService");
        Intrinsics.checkNotNullParameter(m0Var, "quickConnectCallback");
        this.assuranceSharedStateManager = d0Var;
        this.executorService = scheduledExecutorService;
        this.quickConnectCallback = m0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(t0 t0Var, String str, String str2, u0 u0Var) {
        Intrinsics.checkNotNullParameter(t0Var, "this$0");
        Intrinsics.checkNotNullParameter(str, "$orgId");
        Intrinsics.checkNotNullParameter(str2, "$clientId");
        Intrinsics.checkNotNullExpressionValue(u0Var, "response");
        t0Var.h(str, str2, u0Var);
    }

    private final void f() {
        Future<?> future = this.deviceCreationTaskHandle;
        if (future != null) {
            future.cancel(true);
            ld.t.e("Assurance", "QuickConnectManager", "QuickConnect device creation task cancelled", new Object[0]);
            Unit unit = Unit.INSTANCE;
        }
        this.deviceCreationTaskHandle = null;
        ScheduledFuture<?> scheduledFuture = this.deviceStatusTaskHandle;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            ld.t.a("Assurance", "QuickConnectManager", "QuickConnect device status task cancelled", new Object[0]);
            Unit unit2 = Unit.INSTANCE;
        }
        this.deviceStatusTaskHandle = null;
        this.retryCount = 0;
        this.isActive = false;
    }

    private final QuickConnectSessionDetails g(String jsonString) {
        if (jsonString != null && jsonString.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONTokener(jsonString));
                String strOptString = jSONObject.optString("sessionUuid");
                String strOptString2 = jSONObject.optString(NotificationUtils.KEY_TOKEN);
                if (!ae.m.a(strOptString) && !ae.m.a(strOptString2) && !StringsKt.equals("null", strOptString, true) && !StringsKt.equals("null", strOptString2, true)) {
                    Intrinsics.checkNotNullExpressionValue(strOptString, "sessionUUID");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, NotificationUtils.KEY_TOKEN);
                    return new QuickConnectSessionDetails(strOptString, strOptString2);
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private final void h(String orgId, String clientId, u0<ld.o, f> response) {
        if (!(response instanceof u0.b)) {
            if (response instanceof u0.a) {
                ld.t.e("Assurance", "QuickConnectManager", "Device status check request failed.", new Object[0]);
                this.quickConnectCallback.a((f) ((u0.a) response).a());
                f();
                return;
            }
            return;
        }
        QuickConnectSessionDetails quickConnectSessionDetailsG = g(ae.k.a(((ld.o) ((u0.b) response).a()).getInputStream()));
        if (quickConnectSessionDetailsG != null) {
            ld.t.e("Assurance", "QuickConnectManager", "Received session details.", new Object[0]);
            this.quickConnectCallback.onSuccess(quickConnectSessionDetailsG.getSessionId(), quickConnectSessionDetailsG.getToken());
            f();
        } else {
            if (!this.isActive) {
                ld.t.e("Assurance", "QuickConnectManager", "Will not retry. QuickConnect workflow already cancelled.", new Object[0]);
                return;
            }
            this.retryCount++;
            if (this.retryCount < 300) {
                ld.t.e("Assurance", "QuickConnectManager", "Will retry device status check.", new Object[0]);
                d(orgId, clientId);
            } else {
                ld.t.e("Assurance", "QuickConnectManager", "Will not retry. Maximum allowed retries for status check have been reached.", new Object[0]);
                this.quickConnectCallback.a(f.RETRY_LIMIT_REACHED);
                f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(t0 t0Var, String str, String str2, u0 u0Var) {
        Intrinsics.checkNotNullParameter(t0Var, "this$0");
        Intrinsics.checkNotNullParameter(str, "$orgId");
        Intrinsics.checkNotNullParameter(str2, "$clientId");
        if (u0Var instanceof u0.b) {
            t0Var.d(str, str2);
        } else if (u0Var instanceof u0.a) {
            t0Var.quickConnectCallback.a((f) ((u0.a) u0Var).a());
            t0Var.f();
        }
    }

    public final void c() {
        f();
    }

    public final void d(@NotNull final String orgId, @NotNull final String clientId) {
        Intrinsics.checkNotNullParameter(orgId, "orgId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.deviceStatusTaskHandle = this.executorService.schedule(new q0(orgId, clientId, new AdobeCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.s0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                t0.e(this.a, orgId, clientId, (u0) obj);
            }
        }), h.a.c(), TimeUnit.MILLISECONDS);
    }

    public final void i() {
        if (this.isActive) {
            return;
        }
        this.isActive = true;
        final String strE = this.assuranceSharedStateManager.e(false);
        final String strC = this.assuranceSharedStateManager.c();
        String strB = ld.k0.f().e().b();
        ld.t.e("Assurance", "QuickConnectManager", "Attempting to register device with deviceName:" + strB + ", orgId: " + strE + ", clientId: " + strC + '.', new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strB, "deviceName");
        this.deviceCreationTaskHandle = this.executorService.submit(new o0(strE, strC, strB, new AdobeCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.r0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                t0.j(this.a, strE, strC, (u0) obj);
            }
        }));
    }
}
