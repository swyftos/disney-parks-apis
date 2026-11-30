package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.myplanrevamp.databinding.AddMyplanCategoryItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.GroupBean;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002J \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/AddMyPlanCategoryAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "Lcom/disney/wdpro/myplanrevamp/databinding/AddMyplanCategoryItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "updateItem", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "newItem", "bindData", "binding", MapController.ITEM_LAYER_TAG, "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddMyPlanCategoryAdapter extends ViewBindingBaseAdapter<GroupBean, AddMyplanCategoryItemLayoutBinding> {
    private final Context context;
    private final List<GroupBean> dataList;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.AddMyPlanCategoryAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, AddMyplanCategoryItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/AddMyplanCategoryItemLayoutBinding;", 0);
        }

        public final AddMyplanCategoryItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return AddMyplanCategoryItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMyPlanCategoryAdapter(Context context, List<GroupBean> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
        this.dataList = dataList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(AddMyplanCategoryItemLayoutBinding binding, GroupBean item, int position) {
        Context context;
        int i;
        Context context2;
        int i2;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        binding.categoryTv.setText(item.getName());
        MaterialTextView materialTextView = binding.categoryTv;
        if (item.getIsSelected()) {
            context = this.context;
            i = R.color.shdr_mulan_activate_blue;
        } else {
            context = this.context;
            i = R.color.shdr_mulan_text_color;
        }
        materialTextView.setTextColor(context.getColor(i));
        binding.categoryTv.setTypeface(null, item.getIsSelected() ? 1 : 0);
        ConstraintLayout constraintLayout = binding.categoryCL;
        if (item.getIsSelected()) {
            context2 = this.context;
            i2 = R.color.white;
        } else {
            context2 = this.context;
            i2 = com.disney.wdpro.myplanrevamp.R.color.category_list_item_default_bg;
        }
        constraintLayout.setBackgroundColor(context2.getColor(i2));
        if (item.getNumber() > 0) {
            binding.numberTv.setText(String.valueOf(item.getNumber()));
            binding.numberTv.setVisibility(0);
        } else {
            binding.numberTv.setVisibility(4);
        }
        if (item.getIsPreviousSelectedItem()) {
            binding.topView.setVisibility(8);
            binding.bottomView.setVisibility(0);
            binding.bottomDividerView.setVisibility(8);
        } else if (item.getIsNextSelectedItem()) {
            binding.topView.setVisibility(0);
            binding.bottomView.setVisibility(8);
            binding.bottomDividerView.setVisibility(position == getItemCount() + (-1) ? 8 : 0);
        } else {
            binding.topView.setVisibility(8);
            binding.bottomView.setVisibility(8);
            binding.bottomDividerView.setVisibility((item.getIsSelected() || position == getItemCount() + (-1)) ? 8 : 0);
        }
    }

    public final void updateItem(int position, GroupBean newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (position < 0 || position >= this.dataList.size()) {
            return;
        }
        this.dataList.set(position, newItem);
        notifyItemChanged(position);
    }
}
