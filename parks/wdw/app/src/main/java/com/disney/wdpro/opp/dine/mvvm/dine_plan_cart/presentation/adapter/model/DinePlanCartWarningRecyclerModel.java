package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartWarningBannerDA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isShowWithAnimation", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningBannerCopyModel;", "copyModel", "<init>", "(Ljava/lang/String;ZLcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningBannerCopyModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getCategoryName", "()Ljava/lang/String;", "Z", "()Z", "setShowWithAnimation", "(Z)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningBannerCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningBannerCopyModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartWarningRecyclerModel extends b {
    public static final int $stable = 8;

    @Nullable
    private final String categoryName;

    @Nullable
    private final DinePlanCartWarningBannerCopyModel copyModel;
    private boolean isShowWithAnimation;

    public DinePlanCartWarningRecyclerModel(@Nullable String str, boolean z, @Nullable DinePlanCartWarningBannerCopyModel dinePlanCartWarningBannerCopyModel) {
        super(false, 1, (DefaultConstructorMarker) null);
        this.categoryName = str;
        this.isShowWithAnimation = z;
        this.copyModel = dinePlanCartWarningBannerCopyModel;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    public final DinePlanCartWarningBannerCopyModel getCopyModel() {
        return this.copyModel;
    }

    public int getViewType() {
        return DinePlanCartWarningBannerDA.VIEW_TYPE;
    }

    /* JADX INFO: renamed from: isShowWithAnimation, reason: from getter */
    public final boolean getIsShowWithAnimation() {
        return this.isShowWithAnimation;
    }

    public final void setShowWithAnimation(boolean z) {
        this.isShowWithAnimation = z;
    }
}
