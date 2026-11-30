package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopy;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeBaseUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "remoteCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;)V", "restaurantListCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListCopy;", "getRestaurantListCopy$opp_dine_ui_release", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantListCopy;", "restaurantListCopy$delegate", "Lkotlin/Lazy;", "restaurantMapCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantMapCopy;", "getRestaurantMapCopy$opp_dine_ui_release", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$RestaurantMapCopy;", "restaurantMapCopy$delegate", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderHomeBaseUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyRepository remoteCopy;

    /* JADX INFO: renamed from: restaurantListCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy restaurantListCopy;

    /* JADX INFO: renamed from: restaurantMapCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy restaurantMapCopy;

    public MobileOrderHomeBaseUseCase(@NotNull MobileOrderCopyRepository mobileOrderCopyRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyRepository, "remoteCopy");
        this.remoteCopy = mobileOrderCopyRepository;
        this.restaurantListCopy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.d
            public final Object invoke() {
                return MobileOrderHomeBaseUseCase.restaurantListCopy_delegate$lambda$0(this.a);
            }
        });
        this.restaurantMapCopy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.e
            public final Object invoke() {
                return MobileOrderHomeBaseUseCase.restaurantMapCopy_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderCopy.RestaurantListCopy restaurantListCopy_delegate$lambda$0(MobileOrderHomeBaseUseCase mobileOrderHomeBaseUseCase) {
        MobileOrderCopy.Screens screens;
        MobileOrderCopy remoteCopy = mobileOrderHomeBaseUseCase.remoteCopy.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getRestaurantList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderCopy.RestaurantMapCopy restaurantMapCopy_delegate$lambda$0(MobileOrderHomeBaseUseCase mobileOrderHomeBaseUseCase) {
        MobileOrderCopy.Screens screens;
        MobileOrderCopy remoteCopy = mobileOrderHomeBaseUseCase.remoteCopy.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getMap();
    }

    @Nullable
    public final MobileOrderCopy.RestaurantListCopy getRestaurantListCopy$opp_dine_ui_release() {
        return (MobileOrderCopy.RestaurantListCopy) this.restaurantListCopy.getValue();
    }

    @Nullable
    public final MobileOrderCopy.RestaurantMapCopy getRestaurantMapCopy$opp_dine_ui_release() {
        return (MobileOrderCopy.RestaurantMapCopy) this.restaurantMapCopy.getValue();
    }
}
