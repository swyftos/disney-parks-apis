package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopy;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFilterToggleModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFiltersModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeBaseUseCase;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "remoteCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "localCopy", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFiltersModel;", "quickFiltersScreen", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase$QuickFiltersScreen;", "getCountFilters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "QuickFiltersScreen", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetQuickFiltersUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetQuickFiltersUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1563#2:64\n1634#2,3:65\n*S KotlinDebug\n*F\n+ 1 GetQuickFiltersUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase\n*L\n24#1:64\n24#1:65,3\n*E\n"})
public final class GetQuickFiltersUseCase extends MobileOrderHomeBaseUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final MobileOrderHomeResourceWrapper localCopy;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/GetQuickFiltersUseCase$QuickFiltersScreen;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "LIST", "MAP", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum QuickFiltersScreen {
        LIST,
        MAP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<QuickFiltersScreen> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickFiltersScreen.values().length];
            try {
                iArr[QuickFiltersScreen.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickFiltersScreen.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetQuickFiltersUseCase(@NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull MobileOrderCopyRepository mobileOrderCopyRepository, @NotNull MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper) {
        super(mobileOrderCopyRepository);
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyRepository, "remoteCopy");
        Intrinsics.checkNotNullParameter(mobileOrderHomeResourceWrapper, "localCopy");
        this.filtersRepository = mobileOrderFiltersRepository;
        this.localCopy = mobileOrderHomeResourceWrapper;
    }

    private final String getCountFilters() {
        int iCountFiltersApplied = this.filtersRepository.countFiltersApplied();
        return iCountFiltersApplied > 0 ? this.localCopy.getCountFiltersParenthesis(iCountFiltersApplied) : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    public static /* synthetic */ QuickFiltersModel invoke$default(GetQuickFiltersUseCase getQuickFiltersUseCase, QuickFiltersScreen quickFiltersScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            quickFiltersScreen = QuickFiltersScreen.LIST;
        }
        return getQuickFiltersUseCase.invoke(quickFiltersScreen);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final QuickFiltersModel invoke(@NotNull QuickFiltersScreen quickFiltersScreen) throws NoWhenBranchMatchedException {
        String viewFiltersText;
        String hideFiltersText;
        String showListText;
        Intrinsics.checkNotNullParameter(quickFiltersScreen, "quickFiltersScreen");
        List<MobileOrderFilter> quickFilters = this.filtersRepository.getQuickFilters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(quickFilters, 10));
        for (MobileOrderFilter mobileOrderFilter : quickFilters) {
            arrayList.add(new QuickFilterToggleModel(mobileOrderFilter.getId(), mobileOrderFilter.getOrder(), mobileOrderFilter.getName(), mobileOrderFilter.getEnable(), mobileOrderFilter.getRetainState()));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[quickFiltersScreen.ordinal()];
        String quickFiltersTitle = null;
        if (i == 1) {
            MobileOrderCopy.RestaurantListCopy restaurantListCopy$opp_dine_ui_release = getRestaurantListCopy$opp_dine_ui_release();
            if (restaurantListCopy$opp_dine_ui_release != null) {
                quickFiltersTitle = restaurantListCopy$opp_dine_ui_release.getQuickFiltersTitle();
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            MobileOrderCopy.RestaurantMapCopy restaurantMapCopy$opp_dine_ui_release = getRestaurantMapCopy$opp_dine_ui_release();
            if (restaurantMapCopy$opp_dine_ui_release != null) {
                quickFiltersTitle = restaurantMapCopy$opp_dine_ui_release.getQuickFiltersTitle();
            }
        }
        if (quickFiltersTitle == null) {
            quickFiltersTitle = this.localCopy.getQuickFiltersText();
        }
        String countFilters = getCountFilters();
        MobileOrderCopy.RestaurantMapCopy restaurantMapCopy$opp_dine_ui_release2 = getRestaurantMapCopy$opp_dine_ui_release();
        if (restaurantMapCopy$opp_dine_ui_release2 == null || (viewFiltersText = restaurantMapCopy$opp_dine_ui_release2.getViewFilters()) == null) {
            viewFiltersText = this.localCopy.getViewFiltersText();
        }
        String str = viewFiltersText + " " + countFilters;
        MobileOrderCopy.RestaurantMapCopy restaurantMapCopy$opp_dine_ui_release3 = getRestaurantMapCopy$opp_dine_ui_release();
        if (restaurantMapCopy$opp_dine_ui_release3 == null || (hideFiltersText = restaurantMapCopy$opp_dine_ui_release3.getHideFilters()) == null) {
            hideFiltersText = this.localCopy.getHideFiltersText();
        }
        String str2 = hideFiltersText + " " + countFilters;
        MobileOrderCopy.RestaurantMapCopy restaurantMapCopy$opp_dine_ui_release4 = getRestaurantMapCopy$opp_dine_ui_release();
        if (restaurantMapCopy$opp_dine_ui_release4 == null || (showListText = restaurantMapCopy$opp_dine_ui_release4.getShowList()) == null) {
            showListText = this.localCopy.getShowListText();
        }
        if (quickFiltersScreen == QuickFiltersScreen.LIST) {
            quickFiltersTitle = quickFiltersTitle + " " + countFilters;
        }
        return new QuickFiltersModel(str, str2, showListText, quickFiltersTitle, arrayList);
    }
}
