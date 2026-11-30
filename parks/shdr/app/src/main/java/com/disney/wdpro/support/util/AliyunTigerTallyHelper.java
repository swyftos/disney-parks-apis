package com.disney.wdpro.support.util;

import android.content.Context;
import com.aliyun.TigerTally.TTInitListener;
import com.aliyun.TigerTally.TigerTallyAPI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/util/AliyunTigerTallyHelper;", "", "<init>", "()V", "KEY_ALI_TIGER_TALLY", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "initSDK", "", "context", "Landroid/content/Context;", "onComplete", "Lkotlin/Function0;", "generateWHashValue", "url", "generateWTokenValue", "whash", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AliyunTigerTallyHelper {
    private static final String KEY_ALI_TIGER_TALLY = "2ecIxhLRbDLOiw3Hp7b2sZrdHgxfhAKb7Bc39x2ltwUQkKHe7K2UB_g2INGwCHWttH1nfm2T0wxPTECrColpkowERZscUKT-IX_bIAl39UCfQaRcLe9wE-JdwjrIzQSG2hOfLgnr6c6XHPA-qWuIqKaIDdtZSJxxWRcc0gdiVOc=";
    public static final AliyunTigerTallyHelper INSTANCE = new AliyunTigerTallyHelper();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.AliyunTigerTallyHelper$initSDK$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.util.AliyunTigerTallyHelper$initSDK$1", f = "AliyunTigerTallyHelper.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0 $onComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$onComplete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int iInit = TigerTallyAPI.init(this.$context, "2ecIxhLRbDLOiw3Hp7b2sZrdHgxfhAKb7Bc39x2ltwUQkKHe7K2UB_g2INGwCHWttH1nfm2T0wxPTECrColpkowERZscUKT-IX_bIAl39UCfQaRcLe9wE-JdwjrIzQSG2hOfLgnr6c6XHPA-qWuIqKaIDdtZSJxxWRcc0gdiVOc=", TigerTallyAPI.TT_NO_IDENTIFY_DATA, new HashMap(), (TTInitListener) null);
                StringBuilder sb = new StringBuilder();
                sb.append("tiger tally init: ");
                sb.append(iInit);
                return Unit.INSTANCE;
            } finally {
                Function0 function0 = this.$onComplete;
                if (function0 != null) {
                    function0.mo3339invoke();
                }
            }
        }
    }

    private AliyunTigerTallyHelper() {
    }

    public static final void initSDK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initSDK$default(context, null, 2, null);
    }

    public static final void initSDK(Context context, Function0 onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(context, onComplete, null), 3, null);
    }

    public static /* synthetic */ void initSDK$default(Context context, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        initSDK(context, function0);
    }

    public final String generateWHashValue(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        TigerTallyAPI.RequestType requestType = TigerTallyAPI.RequestType.GET;
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = url.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strVmpHash = TigerTallyAPI.vmpHash(requestType, bytes);
        Intrinsics.checkNotNullExpressionValue(strVmpHash, "vmpHash(...)");
        return strVmpHash;
    }

    public final String generateWTokenValue(String whash) {
        Intrinsics.checkNotNullParameter(whash, "whash");
        byte[] bytes = whash.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strVmpSign = TigerTallyAPI.vmpSign(1, bytes);
        Intrinsics.checkNotNullExpressionValue(strVmpSign, "vmpSign(...)");
        return strVmpSign;
    }
}
