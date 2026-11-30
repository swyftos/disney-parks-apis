package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performPCOrVendorCall$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class f extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    public final /* synthetic */ String o;
    public final /* synthetic */ b p;
    public final /* synthetic */ OTPublishersHeadlessSDK q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, b bVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Continuation continuation) {
        super(2, continuation);
        this.o = str;
        this.p = bVar;
        this.q = oTPublishersHeadlessSDK;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new f(this.o, this.p, this.q, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws JSONException {
        JSONObject jSONObjectR;
        String string;
        String string2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.equals(this.o, "PC", true)) {
            this.p.getClass();
            jSONObjectR = new v(this.p.a).h(com.onetrust.otpublishers.headless.cmp.h.d("", "https://mobile-data.onetrust.io/cfw/cmp/v1/preferences"), this.q);
            OTLogger.c("PC", "PC data: " + jSONObjectR);
        } else if (StringsKt.equals(this.o, "VL", true)) {
            this.p.getClass();
            jSONObjectR = new v(this.p.a).r(com.onetrust.otpublishers.headless.cmp.h.d("", "https://mobile-data.onetrust.io/cfw/cmp/v1/vendors"), this.q);
            OTLogger.c("VL", "VL data:" + jSONObjectR);
        } else {
            jSONObjectR = TuplesKt.to((Object) null, (Object) null);
        }
        if (jSONObjectR != null && (string = jSONObjectR.toString()) != null && string.length() != 0) {
            JSONObject jSONObject = new JSONObject(jSONObjectR.toString());
            OTLogger.c("data", "json data : " + jSONObject.opt(this.o));
            Object objOpt = jSONObject.opt(this.o);
            if (objOpt != null && (string2 = objOpt.toString()) != null) {
                return string2;
            }
        }
        return "";
    }
}
