package com.disney.wdpro.profile_ui.wallet.web;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.lightbox.LightBoxToken;
import com.disney.wdpro.profile_ui.wallet.rest.TokenData;
import java.net.HttpCookie;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WalletUIWebManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Ljava/net/HttpCookie;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1$cookies$1", f = "WalletUIWebManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WalletUIWebManager$loadWebView$1$cookies$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends HttpCookie>>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $accessToken;
    final /* synthetic */ Ref.ObjectRef<String> $walletToken;
    int label;
    final /* synthetic */ WalletUIWebManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WalletUIWebManager$loadWebView$1$cookies$1(Ref.ObjectRef<String> objectRef, WalletUIWebManager walletUIWebManager, Ref.ObjectRef<String> objectRef2, Continuation<? super WalletUIWebManager$loadWebView$1$cookies$1> continuation) {
        super(2, continuation);
        this.$walletToken = objectRef;
        this.this$0 = walletUIWebManager;
        this.$accessToken = objectRef2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WalletUIWebManager$loadWebView$1$cookies$1(this.$walletToken, this.this$0, this.$accessToken, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<HttpCookie>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TokenData tokenData = new TokenData();
        WalletUIWebManager walletUIWebManager = this.this$0;
        tokenData.setPaymentClientId(walletUIWebManager.profileConfig.getWalletIdConfig().getPaymentClientId());
        tokenData.setWalletApiKey(walletUIWebManager.profileConfig.getWalletIdConfig().getWalletApiKey());
        tokenData.setWalletUseHyperion(Boxing.boxBoolean(walletUIWebManager.profileConfig.getWalletIdConfig().getWalletUseHyperion()));
        tokenData.setWalletClientLocale(walletUIWebManager.profileConfig.getWalletIdConfig().getLocale());
        tokenData.setWalletIdentifier(new TokenData.WalletIdentifier());
        TokenData.WalletIdentifier walletIdentifier = tokenData.getWalletIdentifier();
        if (walletIdentifier != null) {
            walletIdentifier.setIdType(walletUIWebManager.profileConfig.getWalletIdConfig().getIdType());
        }
        TokenData.WalletIdentifier walletIdentifier2 = tokenData.getWalletIdentifier();
        if (walletIdentifier2 != null) {
            walletIdentifier2.setIdValue(walletUIWebManager.lightBoxSessionManager.getGuestSwid());
        }
        DLog.d("WalletID: obtaining wallet token. tokenData " + tokenData, new Object[0]);
        this.$walletToken.element = this.this$0.walletIdApiClient.getWalletToken$profile_ui_release(tokenData).getJwt();
        DLog.d("WalletID: wallet token: " + this.$walletToken.element, new Object[0]);
        Ref.ObjectRef<String> objectRef = this.$accessToken;
        LightBoxToken token = this.this$0.lightBoxSessionManager.getToken();
        Intrinsics.checkNotNull(token);
        String accessToken = token.getAccessToken();
        Intrinsics.checkNotNull(accessToken);
        objectRef.element = accessToken;
        Object obj2 = this.$accessToken.element;
        String str2 = null;
        if (obj2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessToken");
            str = null;
        } else {
            str = (String) obj2;
        }
        DLog.d("WalletID: access token: " + str + ", swid: " + this.this$0.lightBoxSessionManager.getGuestSwid(), new Object[0]);
        HttpCookie httpCookie = new HttpCookie("__d_wallet_token", (String) this.$walletToken.element);
        Object obj3 = this.$accessToken.element;
        if (obj3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessToken");
        } else {
            str2 = (String) obj3;
        }
        return CollectionsKt.listOf(new HttpCookie[]{httpCookie, new HttpCookie("__d_wallet_auth", str2)});
    }
}
