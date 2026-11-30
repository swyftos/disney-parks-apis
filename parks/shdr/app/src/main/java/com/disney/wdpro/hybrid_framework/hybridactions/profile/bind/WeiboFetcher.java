package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import androidx.fragment.app.FragmentActivity;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.share_lib.WeiboShareUtils;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/WeiboFetcher;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher;", "<init>", "()V", "", JThirdPlatFormInterface.KEY_PLATFORM, "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", ActionFloatingViewItem.a, "Lkotlin/Function2;", "", "", "onResult", "fetchCode", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;)V", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeiboFetcher implements AuthCodeFetcher {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchCode$lambda$1$lambda$0(Function2 function2, Integer num, String str) {
        if (num != null && num.intValue() == 0) {
            function2.invoke(0, str);
        } else if (num != null && num.intValue() == -1) {
            function2.invoke(1010, "");
        } else if (num != null && num.intValue() == -2) {
            function2.invoke(404, "");
        } else {
            function2.invoke(1001, "");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public void fetchCode(FragmentActivity activity, final Function2 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        WeiboShareUtils companion = WeiboShareUtils.INSTANCE.getInstance();
        companion.initWeiBoSdk(activity);
        companion.startAuth(activity, new Function2() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.WeiboFetcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WeiboFetcher.fetchCode$lambda$1$lambda$0(onResult, (Integer) obj, (String) obj2);
            }
        });
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher
    public String platform() {
        return "WEIBO";
    }
}
