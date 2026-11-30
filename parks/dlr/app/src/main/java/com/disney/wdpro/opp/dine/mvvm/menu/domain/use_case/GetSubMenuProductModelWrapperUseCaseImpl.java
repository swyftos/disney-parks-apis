package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuFooterDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductCopyModel;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.SubMenuProductModelWrapper;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCase;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "categoryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parentCategoryName", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "menuCategory", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "buildSubMenuProductModelWrapper", "getProductRecyclerModelList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetSubMenuProductModelWrapperUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetSubMenuProductModelWrapperUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1878#2,3:71\n*S KotlinDebug\n*F\n+ 1 GetSubMenuProductModelWrapperUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCaseImpl\n*L\n52#1:71,3\n*E\n"})
public final class GetSubMenuProductModelWrapperUseCaseImpl implements GetSubMenuProductModelWrapperUseCase {
    public static final int $stable = 8;
    private String categoryId;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppSession oppSession;
    private String parentCategoryName;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityType.values().length];
            try {
                iArr[Facility.FacilityType.RESTAURANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityType.MERCHANDISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public GetSubMenuProductModelWrapperUseCaseImpl(@NotNull OppSession oppSession, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.oppSession = oppSession;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final SubMenuProductModelWrapper buildSubMenuProductModelWrapper(MenuCategory menuCategory) {
        MenuFooterDisclaimer.Builder builder = new MenuFooterDisclaimer.Builder();
        Facility.FacilityType facilityType = this.oppSession.getFacilityType();
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[facilityType.ordinal()];
        if (i == 1) {
            builder.withMOAllergies();
        } else if (i != 2) {
            Unit unit = Unit.INSTANCE;
        } else {
            builder.withMerchandiseAllergies();
        }
        return new SubMenuProductModelWrapper(getProductRecyclerModelList(menuCategory), builder.build());
    }

    private final List<MenuProductRecyclerModel> getProductRecyclerModelList(MenuCategory menuCategory) {
        String str;
        int size = menuCategory.getProductList().size();
        ArrayList arrayList = new ArrayList();
        Collection productList = menuCategory.getProductList();
        Intrinsics.checkNotNullExpressionValue(productList, "getProductList(...)");
        int i = 0;
        for (Object obj : productList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MenuProduct menuProduct = (MenuProduct) obj;
            String str2 = this.categoryId;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryId");
                str2 = null;
                str = null;
            } else {
                str = null;
            }
            String name = menuCategory.getName();
            String str3 = this.parentCategoryName;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentCategoryName");
            } else {
                str = str3;
            }
            MenuProductRecyclerModel menuProductRecyclerModelMapDomainProductToRecyclerModel = RecyclerModelMapper.mapDomainProductToRecyclerModel(menuProduct, str2, name, str, i2, size, menuCategory.isFeatured(), new MenuProductCopyModel(this.copyProvider.getMenuItemQualifiesAsSnack(), this.copyProvider.getMenuItemUnavailable()));
            Intrinsics.checkNotNullExpressionValue(menuProductRecyclerModelMapDomainProductToRecyclerModel, "mapDomainProductToRecyclerModel(...)");
            arrayList.add(menuProductRecyclerModelMapDomainProductToRecyclerModel);
            i = i2;
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetSubMenuProductModelWrapperUseCase
    @NotNull
    public SubMenuProductModelWrapper invoke(@NotNull String categoryId, @NotNull String parentCategoryName, @NotNull MenuCategory menuCategory) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(parentCategoryName, "parentCategoryName");
        Intrinsics.checkNotNullParameter(menuCategory, "menuCategory");
        this.categoryId = categoryId;
        this.parentCategoryName = parentCategoryName;
        return buildSubMenuProductModelWrapper(menuCategory);
    }
}
