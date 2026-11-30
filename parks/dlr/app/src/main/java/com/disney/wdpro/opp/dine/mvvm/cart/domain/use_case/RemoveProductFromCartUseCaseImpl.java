package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;)V", "getRepository", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoveProductFromCartUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveProductFromCartUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,23:1\n1869#2,2:24\n*S KotlinDebug\n*F\n+ 1 RemoveProductFromCartUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCaseImpl\n*L\n14#1:24,2\n*E\n"})
public final class RemoveProductFromCartUseCaseImpl implements RemoveProductFromCartUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCartRepository repository;

    @Inject
    public RemoveProductFromCartUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        this.repository = mobileOrderCartRepository;
    }

    @NotNull
    public final MobileOrderCartRepository getRepository() {
        return this.repository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase
    public boolean invoke(@NotNull List<String> uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        ArrayList arrayList = new ArrayList();
        for (String str : uuids) {
            if (this.repository.removeCartItem(str) == null) {
                arrayList.add(str);
            }
        }
        return arrayList.isEmpty();
    }
}
