package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import au.GetProductsV1Payload;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import fu.GuestProduct;
import fu.GuestProductsResponse;
import fu.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0011\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\u000ej\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f`\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "mapper", "<init>", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", StringUtils.EMPTY, "guestId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaCategory", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGetGuestProductRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetGuestProductRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/repository/HawkeyeGetGuestProductRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n295#2,2:60\n1617#2,9:62\n1869#2:71\n1870#2:73\n1626#2:74\n1#3:72\n1#3:75\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetGuestProductRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/repository/HawkeyeGetGuestProductRepositoryImpl\n*L\n45#1:60,2\n46#1:62,9\n46#1:71\n46#1:73\n46#1:74\n46#1:72\n*E\n"})
public final class b implements a {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final ModelMapper<Product, HawkeyeGuestProduct> mapper;

    @Inject
    public b(@NotNull xt.a aVar, @NotNull ModelMapper<Product, HawkeyeGuestProduct> modelMapper) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.apiClient = aVar;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.domain.guest_products.repository.a
    @Nullable
    public Object a(@NotNull String str, @NotNull HawkeyeGuestProduct.b bVar, @NotNull Continuation<? super Result<? extends List<HawkeyeGuestProduct>>> continuation) throws NoWhenBranchMatchedException {
        List<Product> listB;
        try {
            Object obj = null;
            Result.Success result = ResultKt.toResult(this.apiClient.c().b(new GetProductsV1Payload(new GetProductsV1Payload.PathParameters(str), new GetProductsV1Payload.QueryParameters(bVar.getValue(), null))));
            if (!(result instanceof Result.Success)) {
                if (result instanceof Result.Failure) {
                    return result;
                }
                throw new NoWhenBranchMatchedException();
            }
            List<GuestProduct> listA = ((GuestProductsResponse) result.getData()).a();
            if (listA != null) {
                for (Object obj2 : listA) {
                    if (Intrinsics.areEqual(((GuestProduct) obj2).getGuestId(), str)) {
                        obj = obj2;
                        break;
                    }
                }
                GuestProduct guestProduct = (GuestProduct) obj;
                if (guestProduct != null && (listB = guestProduct.b()) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listB.iterator();
                    while (it.hasNext()) {
                        HawkeyeGuestProduct hawkeyeGuestProduct = (HawkeyeGuestProduct) this.mapper.map((Product) it.next());
                        if (hawkeyeGuestProduct != null) {
                            arrayList.add(hawkeyeGuestProduct);
                        }
                    }
                    return new Result.Success(arrayList);
                }
            }
            return new Result.Failure(new Exception("Invalid response"));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
