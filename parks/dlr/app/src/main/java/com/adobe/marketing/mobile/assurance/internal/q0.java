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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0015B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R&\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/q0;", "Ljava/lang/Runnable;", "", "orgId", "clientId", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Lcom/adobe/marketing/mobile/assurance/internal/u0;", "Lld/o;", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "callback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "Lld/x;", "b", "()Lld/x;", "networkRequest", "", "c", "(Lld/x;)V", "run", "()V", "a", "Ljava/lang/String;", "Lcom/adobe/marketing/mobile/AdobeCallback;", "d", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String orgId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String clientId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final AdobeCallback<u0<ld.o, f>> callback;

    public q0(@NotNull String str, @NotNull String str2, @NotNull AdobeCallback<u0<ld.o, f>> adobeCallback) {
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(str2, "clientId");
        Intrinsics.checkNotNullParameter(adobeCallback, "callback");
        this.orgId = str;
        this.clientId = str2;
        this.callback = adobeCallback;
    }

    private final ld.x b() {
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("orgId", this.orgId), TuplesKt.to("clientId", this.clientId)});
        Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/json"), TuplesKt.to("Content-Type", "application/json")});
        String string = JSONObjectInstrumentation.toString(new JSONObject(mapMapOf));
        Intrinsics.checkNotNullExpressionValue(string, "jsonBody.toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        ld.r rVar = ld.r.POST;
        h hVar = h.a;
        return new ld.x("https://device.griffon.adobe.com/device/status", rVar, bytes, mapMapOf2, hVar.a(), hVar.b());
    }

    private final void c(ld.x networkRequest) {
        ld.k0.f().h().a(networkRequest, new ld.w() { // from class: com.adobe.marketing.mobile.assurance.internal.p0
            @Override // ld.w
            public final void a(ld.o oVar) {
                q0.d(this.a, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(q0 q0Var, ld.o oVar) {
        Intrinsics.checkNotNullParameter(q0Var, "this$0");
        if (oVar == null) {
            q0Var.callback.b(new u0.a(f.UNEXPECTED_ERROR));
            return;
        }
        int responseCode = oVar.getResponseCode();
        if (responseCode == 201 || responseCode == 200) {
            q0Var.callback.b(new u0.b(oVar));
        } else {
            ld.t.e("Assurance", "QuickConnectDeviceStatusChecker", "Device status check failed with code : " + responseCode + " and message: " + oVar.c() + '.', new Object[0]);
            q0Var.callback.b(new u0.a(f.DEVICE_STATUS_REQUEST_FAILED));
        }
        oVar.close();
    }

    @Override // java.lang.Runnable
    public void run() {
        ld.x xVarB;
        try {
            xVarB = b();
        } catch (Exception e) {
            ld.t.e("Assurance", "QuickConnectDeviceStatusChecker", "Exception attempting to build request. " + e.getMessage(), new Object[0]);
            xVarB = null;
        }
        if (xVarB == null) {
            this.callback.b(new u0.a(f.STATUS_CHECK_REQUEST_MALFORMED));
        } else {
            c(xVarB);
        }
    }
}
