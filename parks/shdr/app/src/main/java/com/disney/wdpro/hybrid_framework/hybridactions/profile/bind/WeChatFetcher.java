package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import androidx.fragment.app.FragmentActivity;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001b\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/WeChatFetcher;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher;", "Landroidx/fragment/app/FragmentActivity;", ActionFloatingViewItem.a, "Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "navigationEntriesProvider", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;)V", "", JThirdPlatFormInterface.KEY_PLATFORM, "()Ljava/lang/String;", "Lkotlin/Function2;", "", "", "onResult", "fetchCode", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;)V", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;)V", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "kotlin.jvm.PlatformType", "wxApi", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "getWxApi", "()Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeChatFetcher implements AuthCodeFetcher {
    private final FragmentActivity activity;
    private HybridNavigationEntriesProvider navigationEntriesProvider;
    private final IWXAPI wxApi;

    /* JADX WARN: Multi-variable type inference failed */
    public WeChatFetcher(FragmentActivity activity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.navigationEntriesProvider = hybridNavigationEntriesProvider;
        this.wxApi = WXAPIFactory.createWXAPI(activity, hybridNavigationEntriesProvider != null ? hybridNavigationEntriesProvider.getWechatAppId() : null, false);
    }

    public /* synthetic */ WeChatFetcher(FragmentActivity fragmentActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : hybridNavigationEntriesProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchCode$lambda$0(Function2 function2, BaseResp baseResp) {
        Intrinsics.checkNotNullParameter(baseResp, "baseResp");
        if (baseResp instanceof SendAuth.Resp) {
            int i = baseResp.errCode;
            if (i == -4 || i == -2) {
                function2.invoke(1010, "");
            } else if (i != 0) {
                function2.invoke(1001, "");
            } else {
                function2.invoke(0, ((SendAuth.Resp) baseResp).code);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public void fetchCode(FragmentActivity activity, final Function2 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!this.wxApi.isWXAppInstalled()) {
            onResult.invoke(404, "");
            return;
        }
        WeChatCallbackManager.INSTANCE.setCallback(new Function1() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.WeChatFetcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WeChatFetcher.fetchCode$lambda$0(onResult, (BaseResp) obj);
            }
        });
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo,snsapi_friend,snsapi_message,snsapi_contact";
        req.state = "none";
        this.wxApi.sendReq(req);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final HybridNavigationEntriesProvider getNavigationEntriesProvider() {
        return this.navigationEntriesProvider;
    }

    public final IWXAPI getWxApi() {
        return this.wxApi;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public String platform() {
        return "WECHAT";
    }

    public final void setNavigationEntriesProvider(HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        this.navigationEntriesProvider = hybridNavigationEntriesProvider;
    }
}
