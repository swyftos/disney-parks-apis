package dy;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingFragment;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010(¨\u0006+"}, d2 = {"Ldy/g;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "", "isPrimaryGuest", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bandAsset", "", hy.c.PRODUCT_ID, "launchedFromManageMedia", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;ZLcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Z)V", "Lay/b;", "g", "()Lay/b;", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "d", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "c", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "f", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "a", "()Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "e", "()Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @Nullable
    private final MAAssetType bandAsset;
    private final boolean isPrimaryGuest;
    private final boolean launchedFromManageMedia;

    @NotNull
    private final u lifecycle;

    @NotNull
    private final String productId;

    public g(@NotNull androidx.appcompat.app.d dVar, @NotNull u uVar, boolean z, @Nullable MAAssetType mAAssetType, @NotNull String str, boolean z2) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(str, hy.c.PRODUCT_ID);
        this.activity = dVar;
        this.lifecycle = uVar;
        this.isPrimaryGuest = z;
        this.bandAsset = mAAssetType;
        this.productId = str;
        this.launchedFromManageMedia = z2;
    }

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = HawkeyePairingFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MABannerFactory b() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> c() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MAHeaderHelper d() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final HawkeyeLinkingFlowPassThroughInformation e() {
        return new HawkeyeLinkingFlowPassThroughInformation(this.launchedFromManageMedia, this.isPrimaryGuest, this.productId, this.bandAsset);
    }

    @NotNull
    public final MAAccessibilityManager f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final ay.b g() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new ay.d(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new ay.c(fVar);
    }
}
