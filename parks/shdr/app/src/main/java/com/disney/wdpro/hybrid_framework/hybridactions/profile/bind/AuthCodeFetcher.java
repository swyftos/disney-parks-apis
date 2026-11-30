package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import androidx.fragment.app.FragmentActivity;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.baidu.mapapi.search.route.v2.drive.DriveRouteConstant;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher;", "", "", JThirdPlatFormInterface.KEY_PLATFORM, "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", ActionFloatingViewItem.a, "Lkotlin/Function2;", "", "", "onResult", "fetchCode", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;)V", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AuthCodeFetcher {
    public static final int CANCEL = -1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int NOT_INSTALL = -2;
    public static final int SUCCESS = 0;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher$Companion;", "", "<init>", "()V", "registry", "", "", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/bind/AuthCodeFetcher;", "get", JThirdPlatFormInterface.KEY_PLATFORM, "register", "", "instance", DriveRouteConstant.ErrorMsg.SUCCESS, "", "CANCEL", "NOT_INSTALL", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public static final int CANCEL = -1;
        public static final int NOT_INSTALL = -2;
        public static final int SUCCESS = 0;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<String, AuthCodeFetcher> registry = new LinkedHashMap();

        private Companion() {
        }

        public final AuthCodeFetcher get(String platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            return registry.get(platform);
        }

        public final void register(AuthCodeFetcher instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            registry.put(instance.platform(), instance);
        }
    }

    void fetchCode(FragmentActivity activity, Function2 onResult);

    String platform();
}
