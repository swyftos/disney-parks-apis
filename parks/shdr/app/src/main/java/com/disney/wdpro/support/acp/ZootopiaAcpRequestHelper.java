package com.disney.wdpro.support.acp;

import com.disney.wdpro.httpclient.OAuthApiClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/acp/ZootopiaAcpRequestHelper;", "", "<init>", "()V", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaAcpRequestHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile boolean isRequesting;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/acp/ZootopiaAcpRequestHelper$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "httpApiClient", "", "zootopiaAcpUrl", "Lcom/disney/wdpro/support/acp/model/ZootopiaAcpResponse;", "kotlin.jvm.PlatformType", "sendRequest", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/acp/model/ACPData;", "", "onSuccess", "", "onFailure", "retrieveZootopiaACP", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "retrieveGlimmerACP", "", "isRequesting", "Z", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object sendRequest(OAuthApiClient oAuthApiClient, String str, Continuation continuation) {
            return BuildersKt.withContext(Dispatchers.getIO(), new ZootopiaAcpRequestHelper$Companion$sendRequest$2(oAuthApiClient, str, null), continuation);
        }

        public final void retrieveGlimmerACP(OAuthApiClient httpApiClient, String zootopiaAcpUrl, Function1 onSuccess, Function1 onFailure) {
            Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
            Intrinsics.checkNotNullParameter(zootopiaAcpUrl, "zootopiaAcpUrl");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ZootopiaAcpRequestHelper$Companion$retrieveGlimmerACP$1(httpApiClient, zootopiaAcpUrl, onSuccess, onFailure, null), 3, null);
        }

        public final void retrieveZootopiaACP(OAuthApiClient httpApiClient, String zootopiaAcpUrl, Function1 onSuccess, Function1 onFailure) {
            Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
            Intrinsics.checkNotNullParameter(zootopiaAcpUrl, "zootopiaAcpUrl");
            if (ZootopiaAcpRequestHelper.isRequesting) {
                return;
            }
            ZootopiaAcpRequestHelper.isRequesting = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1(httpApiClient, zootopiaAcpUrl, onSuccess, onFailure, null), 3, null);
        }
    }

    public static final void retrieveGlimmerACP(OAuthApiClient oAuthApiClient, String str, Function1 function1, Function1 function2) {
        INSTANCE.retrieveGlimmerACP(oAuthApiClient, str, function1, function2);
    }

    public static final void retrieveZootopiaACP(OAuthApiClient oAuthApiClient, String str, Function1 function1, Function1 function2) {
        INSTANCE.retrieveZootopiaACP(oAuthApiClient, str, function1, function2);
    }
}
