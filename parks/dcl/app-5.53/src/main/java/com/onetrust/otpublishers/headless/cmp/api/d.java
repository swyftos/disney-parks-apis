package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.twilio.voice.EventKeys;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ a c;
    public final /* synthetic */ OTPublishersHeadlessSDK d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.a = str;
        this.b = str2;
        this.c = aVar;
        this.d = oTPublishersHeadlessSDK;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        String str = this.a;
        String str2 = this.b;
        return new d(this.d, this.c, str, str2, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.equals(this.a, "PC", true)) {
            String str = this.b;
            this.c.getClass();
            Intrinsics.checkNotNullParameter(str, "environment");
            String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/preferences";
            Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", EventKeys.URL);
            if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", ".io", ".dev", true);
            }
            return new p(this.c.a).b(strReplace, this.d);
        }
        String str2 = this.b;
        this.c.getClass();
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strReplace2 = "https://mobile-data.onetrust.io/cfw/cmp/v1/vendors";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", EventKeys.URL);
        if (str2.length() != 0 && (StringsKt.equals(str2, "dev", true) || StringsKt.equals(str2, "qa", true))) {
            strReplace2 = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", ".io", ".dev", true);
        }
        return new p(this.c.a).c(strReplace2, this.d);
    }
}
