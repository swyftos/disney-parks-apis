package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.twilio.voice.EventKeys;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performPCOrVendorCall$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ a b;
    public final /* synthetic */ OTPublishersHeadlessSDK c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, a aVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Continuation continuation) {
        super(2, continuation);
        this.a = str;
        this.b = aVar;
        this.c = oTPublishersHeadlessSDK;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws JSONException {
        JSONObject jSONObjectC;
        String string;
        String string2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.equals(this.a, "PC", true)) {
            this.b.getClass();
            jSONObjectC = new p(this.b.a).b(com.onetrust.otpublishers.headless.cmp.h.a("", "https://mobile-data.onetrust.io/cfw/cmp/v1/preferences"), this.c);
            OTLogger.a("PC", "PC data: " + jSONObjectC);
        } else if (StringsKt.equals(this.a, "VL", true)) {
            this.b.getClass();
            jSONObjectC = new p(this.b.a).c(com.onetrust.otpublishers.headless.cmp.h.a("", "https://mobile-data.onetrust.io/cfw/cmp/v1/vendors"), this.c);
            OTLogger.a("VL", "VL data:" + jSONObjectC);
        } else {
            jSONObjectC = TuplesKt.to((Object) null, (Object) null);
        }
        if (jSONObjectC != null && (string = jSONObjectC.toString()) != null && string.length() != 0) {
            JSONObject jSONObject = new JSONObject(jSONObjectC.toString());
            OTLogger.a(EventKeys.DATA, "json data : " + jSONObject.opt(this.a));
            Object objOpt = jSONObject.opt(this.a);
            if (objOpt != null && (string2 = objOpt.toString()) != null) {
                return string2;
            }
        }
        return "";
    }
}
