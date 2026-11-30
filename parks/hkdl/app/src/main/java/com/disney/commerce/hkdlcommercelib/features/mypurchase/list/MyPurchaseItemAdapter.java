package com.disney.commerce.hkdlcommercelib.features.mypurchase.list;

import android.view.LayoutInflater;
import android.view.View;
import androidx.navigation.n0;
import androidx.navigation.v2;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAItemUsageStatus;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/list/MyPurchaseItemAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "status", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;)V", "getStatus", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/DPAItemUsageStatus;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "onBindViewHolder", C4Constants.LogDomain.DEFAULT, "holder", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "position", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyPurchaseItemAdapter extends HKDLBaseAdapter<MyPurchaseResponse> {
    public static final int $stable = 8;
    private final DPAItemUsageStatus status;
    private final MyPurchaseViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPurchaseItemAdapter(DPAItemUsageStatus dPAItemUsageStatus, MyPurchaseViewModel myPurchaseViewModel) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.b
            public final Object invoke(Object obj, Object obj2) {
                return MyPurchaseItemAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MyPurchaseItemAdapter._init_$lambda$1((HKDLViewHolder) obj, (MyPurchaseResponse) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        Intrinsics.checkNotNullParameter(dPAItemUsageStatus, "status");
        Intrinsics.checkNotNullParameter(myPurchaseViewModel, "viewModel");
        this.status = dPAItemUsageStatus;
        this.viewModel = myPurchaseViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceDpaBasketItemBinding commerceDpaBasketItemBindingInflate = CommerceDpaBasketItemBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceDpaBasketItemBindingInflate, "inflate(...)");
        return commerceDpaBasketItemBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(HKDLViewHolder hKDLViewHolder, MyPurchaseResponse myPurchaseResponse, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(myPurchaseResponse, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding");
        CommerceDpaBasketItemBinding commerceDpaBasketItemBinding = (CommerceDpaBasketItemBinding) binding;
        ViewXKt.bind(commerceDpaBasketItemBinding, myPurchaseResponse, Integer.valueOf(i));
        View view = commerceDpaBasketItemBinding.vSeparatorTop;
        Intrinsics.checkNotNullExpressionValue(view, "vSeparatorTop");
        ViewKt.visibleGone(view, i != 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(MyPurchaseItemAdapter myPurchaseItemAdapter, int i, View view) {
        Intrinsics.checkNotNull(view);
        n0 n0VarA = v2.a(view);
        MyPurchaseListFragmentDirections.ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment actionMyPurchaseListFragmentToDPAPurchaseRecordFragment = MyPurchaseListFragmentDirections.actionMyPurchaseListFragmentToDPAPurchaseRecordFragment(myPurchaseItemAdapter.getData().get(i));
        Intrinsics.checkNotNullExpressionValue(actionMyPurchaseListFragmentToDPAPurchaseRecordFragment, "actionMyPurchaseListFrag…rchaseRecordFragment(...)");
        n0VarA.M(actionMyPurchaseListFragmentToDPAPurchaseRecordFragment);
        myPurchaseItemAdapter.viewModel.getAnalyticsTracker().trackAction(null, "ViewPurchasedItem", MapsKt.mapOf(TuplesKt.to("link.category", "MyPurchases")));
    }

    public final DPAItemUsageStatus getStatus() {
        return this.status;
    }

    public final MyPurchaseViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
    public void onBindViewHolder(HKDLViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        s9.a binding = holder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding");
        ((CommerceDpaBasketItemBinding) binding).getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.list.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPurchaseItemAdapter.onBindViewHolder$lambda$0$0(this.a, position, view);
            }
        });
    }
}
