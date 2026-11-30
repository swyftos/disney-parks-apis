package com.disney.wdpro.profile_ui.wallet.web;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.wallet.rest.TokenData;
import java.net.HttpCookie;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Ljava/net/HttpCookie;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1$cookies$1", f = "WalletUIWebManager.kt", i = {0}, l = {143}, m = "invokeSuspend", n = {"tokenData"}, s = {"L$0"}, v = 1)
final class WalletUIWebManager$loadWebView$1$cookies$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HttpCookie>>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $accessToken;
    final /* synthetic */ Ref.ObjectRef<String> $walletToken;
    Object L$0;
    Object L$1;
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

    public final Object invokeSuspend(Object obj) throws IdentityException {
        Ref.ObjectRef<String> objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TokenData tokenData = new TokenData();
            WalletUIWebManager walletUIWebManager = this.this$0;
            tokenData.setPaymentClientId(walletUIWebManager.profileConfig.getWalletIdConfig().getPaymentClientId());
            tokenData.setWalletApiKey(walletUIWebManager.profileConfig.getWalletIdConfig().getWalletApiKey());
            tokenData.setWalletUseHyperion(Boxing.boxBoolean(walletUIWebManager.profileConfig.getWalletIdConfig().getWalletUseHyperion()));
            tokenData.setWalletClientLocale(walletUIWebManager.disneyLocale.toString());
            tokenData.setWalletIdentifier(new TokenData.WalletIdentifier());
            TokenData.WalletIdentifier walletIdentifier = tokenData.getWalletIdentifier();
            if (walletIdentifier != null) {
                walletIdentifier.setIdType(walletUIWebManager.profileConfig.getWalletIdConfig().getIdType());
            }
            TokenData.WalletIdentifier walletIdentifier2 = tokenData.getWalletIdentifier();
            if (walletIdentifier2 != null) {
                walletIdentifier2.setIdValue(walletUIWebManager.identityManager.getGuestSwid());
            }
            this.$walletToken.element = this.this$0.walletIdApiClient.getWalletToken$profile_ui_release(tokenData).getJwt();
            Objects.toString(this.$walletToken.element);
            Ref.ObjectRef<String> objectRef2 = this.$accessToken;
            IdentityManager identityManager = this.this$0.identityManager;
            this.L$0 = SpillingKt.nullOutSpilledVariable(tokenData);
            this.L$1 = objectRef2;
            this.label = 1;
            obj = IdentityManager.getToken$default(identityManager, false, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNull(obj);
        String accessToken = ((IdentityToken) obj).getAccessToken();
        Intrinsics.checkNotNull(accessToken);
        objectRef.element = accessToken;
        Object obj2 = this.$accessToken.element;
        if (obj2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessToken");
        }
        this.this$0.identityManager.getGuestSwid();
        HttpCookie httpCookie = new HttpCookie("__d_wallet_token", (String) this.$walletToken.element);
        Object obj3 = this.$accessToken.element;
        if (obj3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessToken");
        } else {
            str = (String) obj3;
        }
        return CollectionsKt.listOf(new HttpCookie[]{httpCookie, new HttpCookie("__d_wallet_auth", str)});
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<HttpCookie>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
