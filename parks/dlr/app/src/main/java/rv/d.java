package rv;

import com.disney.wdpro.hawkeye.ui.hub.manage.HawkeyeManageScreenFragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lrv/d;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/b;", "supportedMediaTypeScreenFactory", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "", "a", "()Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 0;

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = HawkeyeManageScreenFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.factory.a b(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.factory.b supportedMediaTypeScreenFactory) {
        Intrinsics.checkNotNullParameter(supportedMediaTypeScreenFactory, "supportedMediaTypeScreenFactory");
        return supportedMediaTypeScreenFactory;
    }

    @NotNull
    public final MAAssetType c() {
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, new MAColorType.MAHexColor("#306CCF"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }
}
