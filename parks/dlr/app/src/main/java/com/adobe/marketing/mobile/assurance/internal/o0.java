package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.AdobeCallback;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0016B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/o0;", "Ljava/lang/Runnable;", "", "orgId", "clientId", "deviceName", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Lcom/adobe/marketing/mobile/assurance/internal/u0;", "Lld/o;", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "callback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "Lld/x;", "b", "()Lld/x;", "networkRequest", "", "c", "(Lld/x;)V", "run", "()V", "a", "Ljava/lang/String;", "d", "Lcom/adobe/marketing/mobile/AdobeCallback;", "e", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String orgId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String clientId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String deviceName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final AdobeCallback<u0<ld.o, f>> callback;

    public o0(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdobeCallback<u0<ld.o, f>> adobeCallback) {
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(str2, "clientId");
        Intrinsics.checkNotNullParameter(str3, "deviceName");
        Intrinsics.checkNotNullParameter(adobeCallback, "callback");
        this.orgId = str;
        this.clientId = str2;
        this.deviceName = str3;
        this.callback = adobeCallback;
    }

    private final ld.x b() {
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/json"), TuplesKt.to("Content-Type", "application/json")});
        String string = JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("orgId", this.orgId), TuplesKt.to("deviceName", this.deviceName), TuplesKt.to("clientId", this.clientId)})));
        Intrinsics.checkNotNullExpressionValue(string, "jsonBody.toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        ld.r rVar = ld.r.POST;
        h hVar = h.a;
        return new ld.x("https://device.griffon.adobe.com/device/create", rVar, bytes, mapMapOf, hVar.a(), hVar.b());
    }

    private final void c(ld.x networkRequest) {
        ld.k0.f().h().a(networkRequest, new ld.w() { // from class: com.adobe.marketing.mobile.assurance.internal.n0
            @Override // ld.w
            public final void a(ld.o oVar) {
                o0.d(this.a, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(o0 o0Var, ld.o oVar) {
        Intrinsics.checkNotNullParameter(o0Var, "this$0");
        if (oVar == null) {
            o0Var.callback.b(new u0.a(f.UNEXPECTED_ERROR));
            return;
        }
        int responseCode = oVar.getResponseCode();
        if (responseCode == 201 || 200 == responseCode) {
            ld.t.a("Assurance", "Assurance", "Registration request succeeded: %s", Integer.valueOf(responseCode));
            o0Var.callback.b(new u0.b(oVar));
        } else {
            ld.t.e("Assurance", "QuickConnectDeviceCreator", "Device registration failed with code : " + responseCode + " and message: " + oVar.c() + '.', new Object[0]);
            o0Var.callback.b(new u0.a(f.CREATE_DEVICE_REQUEST_FAILED));
        }
        oVar.close();
    }

    @Override // java.lang.Runnable
    public void run() {
        ld.x xVarB;
        try {
            xVarB = b();
        } catch (Exception e) {
            ld.t.e("Assurance", "QuickConnectDeviceCreator", "Exception attempting to build request. " + e.getMessage(), new Object[0]);
            xVarB = null;
        }
        if (xVarB == null) {
            this.callback.b(new u0.a(f.CREATE_DEVICE_REQUEST_MALFORMED));
        } else {
            c(xVarB);
        }
    }
}
