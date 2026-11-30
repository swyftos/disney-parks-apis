package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetAllCartEntriesIdUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAllCartEntriesIdUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,17:1\n1563#2:18\n1634#2,3:19\n*S KotlinDebug\n*F\n+ 1 GetAllCartEntriesIdUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase\n*L\n14#1:18\n14#1:19,3\n*E\n"})
public final class GetAllCartEntriesIdUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public GetAllCartEntriesIdUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        this.repository = mobileOrderDinePlanCartRepository;
    }

    @NotNull
    public final List<String> invoke() {
        Collection cartEntryList = this.repository.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        Collection collection = cartEntryList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((CartEntry) it.next()).getId());
        }
        return arrayList;
    }
}
