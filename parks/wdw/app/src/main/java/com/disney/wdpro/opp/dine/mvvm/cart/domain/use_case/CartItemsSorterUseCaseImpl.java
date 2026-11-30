package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u001e\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0006H\u0016R4\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCase;", "<init>", "()V", "cartItemOrder", "Ljava/util/ArrayList;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/collections/ArrayList;", "getCartItemOrder$annotations", "getCartItemOrder", "()Ljava/util/ArrayList;", "setCartItemOrder", "(Ljava/util/ArrayList;)V", "uuidModify", "sortItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "items", "initCartItemOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "removeItems", "uuids", "uuid", "uuidToModify", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCartItemsSorterUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartItemsSorterUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1056#2:49\n1869#2,2:50\n*S KotlinDebug\n*F\n+ 1 CartItemsSorterUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCaseImpl\n*L\n18#1:49\n25#1:50,2\n*E\n"})
public final class CartItemsSorterUseCaseImpl implements CartItemsSorterUseCase {
    public static final int $stable = 8;

    @NotNull
    private ArrayList<String> cartItemOrder = new ArrayList<>();

    @NotNull
    private String uuidModify = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;

    public static /* synthetic */ void getCartItemOrder$annotations() {
    }

    private final void initCartItemOrder(List<MobileOrderCartItemModel> items) {
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            String str = ((MobileOrderCartItemModel) it.next()).getUuids().get(0);
            if (!this.cartItemOrder.contains(str)) {
                int iIndexOf = this.cartItemOrder.indexOf(this.uuidModify);
                if (iIndexOf >= 0) {
                    this.cartItemOrder.remove(this.uuidModify);
                    this.cartItemOrder.add(iIndexOf, str);
                } else {
                    this.cartItemOrder.add(str);
                }
            }
        }
        this.uuidModify = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    @NotNull
    public final ArrayList<String> getCartItemOrder() {
        return this.cartItemOrder;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCase
    public void removeItems(@NotNull List<String> uuids, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.cartItemOrder.removeAll(CollectionsKt.toSet(CollectionsKt.plus(uuids, uuid)));
    }

    public final void setCartItemOrder(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.cartItemOrder = arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCase
    @NotNull
    public List<MobileOrderCartItemModel> sortItems(@NotNull List<MobileOrderCartItemModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        initCartItemOrder(items);
        return CollectionsKt.sortedWith(items, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCaseImpl$sortItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i;
                int i2 = 0;
                String str = ((MobileOrderCartItemModel) t).getUuids().get(0);
                Iterator<String> it = this.this$0.getCartItemOrder().iterator();
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next(), str)) {
                        break;
                    }
                    i3++;
                }
                Integer numValueOf = Integer.valueOf(i3);
                String str2 = ((MobileOrderCartItemModel) t2).getUuids().get(0);
                Iterator<String> it2 = this.this$0.getCartItemOrder().iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), str2)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i));
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCase
    public void uuidToModify(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuidModify = uuid;
    }
}
