package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import java.util.Collection;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetCartEntryUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCartEntryUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n295#2,2:21\n*S KotlinDebug\n*F\n+ 1 GetCartEntryUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase\n*L\n15#1:21,2\n*E\n"})
public final class GetCartEntryUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public GetCartEntryUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        this.repository = mobileOrderDinePlanCartRepository;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m105invokeIoAF18A(@NotNull String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Collection cartEntryList = this.repository.getCart().getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        Iterator it = cartEntryList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CartEntry) next).getId(), id));
        CartEntry cartEntry = (CartEntry) next;
        if (cartEntry != null) {
            return Result.constructor-impl(cartEntry);
        }
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new Throwable("CartEntry with id " + id + " not found among the cart entries")));
    }
}
