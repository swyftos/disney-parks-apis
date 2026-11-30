package com.onetrust.otpublishers.headless.cmp.api;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$performNetworkCall$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class e extends SuspendLambda implements Function2<p0, Continuation<? super JSONObject>, Object> {
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ b q;
    public final /* synthetic */ OTPublishersHeadlessSDK r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, b bVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.o = str;
        this.p = str2;
        this.q = bVar;
        this.r = oTPublishersHeadlessSDK;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        String str = this.o;
        String str2 = this.p;
        return new e(this.r, this.q, str, str2, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (StringsKt.equals(this.o, "PC", true)) {
            String str = this.p;
            this.q.getClass();
            Intrinsics.checkNotNullParameter(str, "environment");
            String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/preferences";
            Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", ItineraryHybridActivity.URL_PARAM);
            if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
                strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/preferences", ".io", ".dev", true);
            }
            return new v(this.q.a).h(strReplace, this.r);
        }
        String str2 = this.p;
        this.q.getClass();
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strReplace2 = "https://mobile-data.onetrust.io/cfw/cmp/v1/vendors";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", ItineraryHybridActivity.URL_PARAM);
        if (str2.length() != 0 && (StringsKt.equals(str2, "dev", true) || StringsKt.equals(str2, "qa", true))) {
            strReplace2 = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/vendors", ".io", ".dev", true);
        }
        return new v(this.q.a).r(strReplace2, this.r);
    }
}
