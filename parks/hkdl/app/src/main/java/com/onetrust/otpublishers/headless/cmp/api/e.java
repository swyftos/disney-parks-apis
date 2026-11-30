package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class e extends SuspendLambda implements Function2<p0, Continuation<? super JSONObject>, Object> {
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ b l;
    public final /* synthetic */ OTPublishersHeadlessSDK m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, b bVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.j = str;
        this.k = str2;
        this.l = bVar;
        this.m = oTPublishersHeadlessSDK;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        String str = this.j;
        String str2 = this.k;
        return new e(this.m, this.l, str, str2, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.equals(this.j, "PC", true)) {
            String str = this.k;
            this.l.getClass();
            Intrinsics.checkNotNullParameter(str, "environment");
            String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/preferences";
            Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", "url");
            if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", ".io", ".dev", true);
            }
            return new v(this.l.a).h(strReplace, this.m);
        }
        String str2 = this.k;
        this.l.getClass();
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strReplace2 = "https://mobile-data.onetrust.io/cfw/cmp/v1/vendors";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", "url");
        if (str2.length() != 0 && (StringsKt.equals(str2, "dev", true) || StringsKt.equals(str2, "qa", true))) {
            strReplace2 = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", ".io", ".dev", true);
        }
        return new v(this.l.a).r(strReplace2, this.m);
    }
}
