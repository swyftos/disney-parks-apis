package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailOrderItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.OrderInfo;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailOrderListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/OrderInfo;", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailOrderItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "bindData", "", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailOrderListAdapter extends ViewBindingBaseAdapter<OrderInfo, MyplanDetailOrderItemLayoutBinding> {
    private final Context context;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailOrderListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, MyplanDetailOrderItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailOrderItemLayoutBinding;", 0);
        }

        public final MyplanDetailOrderItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return MyplanDetailOrderItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailOrderListAdapter(Context context, List<OrderInfo> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(MyplanDetailOrderItemLayoutBinding binding, OrderInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        binding.titleTv.setText(item.getOrderInfoTitle());
        binding.descriptionTv.setText(item.getOrderInfoContent());
        binding.bottomDividerView.setVisibility(position == getItemCount() + (-1) ? 4 : 0);
    }
}
