package com.disney.wdpro.media_player_lib.banner.controller.gravity;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager;
import com.disney.wdpro.support.views.gravity_rotation.RotationHandler;
import com.disney.wdpro.support.views.gravity_rotation.imp.GravityRotationImageView;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseGravityManagerController implements BannerController {
    private BaseBanner<?> banner;
    protected GravityRotationManager manager;
    private boolean showCover;

    private final GravityImageAgency getGravityImageAgency(int i) {
        RecyclerView recyclerView;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (recyclerView = baseBanner.getRecyclerView()) == null || i <= -1 || recyclerView.isComputingLayout()) {
            return null;
        }
        Object objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        if (objFindViewHolderForLayoutPosition instanceof GravityImageAgency) {
            return (GravityImageAgency) objFindViewHolderForLayoutPosition;
        }
        return null;
    }

    private final void managerImage(List list) {
        GravityRotationManager manager = getManager();
        GravityRotationImageView[] gravityRotationImageViewArr = (GravityRotationImageView[]) list.toArray(new GravityRotationImageView[0]);
        manager.attachHandler(true, (RotationHandler[]) Arrays.copyOf(gravityRotationImageViewArr, gravityRotationImageViewArr.length));
    }

    private final void tryManageImage() {
        final BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null) {
            return;
        }
        baseBanner.getRecyclerView().postDelayed(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.controller.gravity.BaseGravityManagerController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaseGravityManagerController.tryManageImage$lambda$1(this.f$0, baseBanner);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryManageImage$lambda$1(BaseGravityManagerController baseGravityManagerController, BaseBanner baseBanner) {
        GravityImageAgency gravityImageAgency = baseGravityManagerController.getGravityImageAgency(baseBanner.getCurrentPosition());
        if (gravityImageAgency == null) {
            return;
        }
        baseGravityManagerController.managerImage(gravityImageAgency.images());
    }

    protected final BaseBanner getBanner() {
        return this.banner;
    }

    protected final GravityRotationManager getManager() {
        GravityRotationManager gravityRotationManager = this.manager;
        if (gravityRotationManager != null) {
            return gravityRotationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("manager");
        return null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        Context context = banner.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setManager(new GravityRotationManager(context, banner.getLifecycleOwner()));
        tryManageImage();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStart() {
        if (this.showCover) {
            getManager().startAll();
        } else {
            getManager().pauseAll();
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStop() {
        getManager().pauseAll();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        this.banner = null;
        GravityRotationManager manager = getManager();
        manager.clearHandler();
        manager.pauseAll();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.showCover) {
            getManager().startAll();
        } else {
            getManager().pauseAll();
        }
        getManager().clearHandler();
        tryManageImage();
    }

    protected final void setBanner(BaseBanner baseBanner) {
        this.banner = baseBanner;
    }

    protected final void setManager(GravityRotationManager gravityRotationManager) {
        Intrinsics.checkNotNullParameter(gravityRotationManager, "<set-?>");
        this.manager = gravityRotationManager;
    }

    protected final void setShowCover(boolean z) {
        this.showCover = z;
    }
}
