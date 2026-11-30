package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.SearchListItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanViewAnimatorUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchFinderItemModel;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.ArrayListMultimap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0007J \u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0007H\u0016J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSearchListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchFinderItemModel;", "Lcom/disney/wdpro/myplanrevamp/databinding/SearchListItemLayoutBinding;", "context", "Landroid/content/Context;", "maximumAddLimit", "", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "dataList", "", "<init>", "(Landroid/content/Context;ILcom/disney/wdpro/facilityui/business/FacilityLocationRule;Ljava/util/List;)V", "checkTotal", "onCheckBoxListener", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSearchListAdapter$OnCheckBoxListener;", FinderInfoWindowDialogFragment.FACILITY_FACETS, "Lcom/google/common/collect/ArrayListMultimap;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "setOnCheckBoxListener", "", "setFacets", "setCheckTotal", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getCheckboxViewOnClickListener", "Landroid/view/View$OnClickListener;", "checkboxIv", "Landroid/widget/ImageView;", "isShowDescriptionTv", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "OnCheckBoxListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSearchListAdapter extends ViewBindingBaseAdapter<MyPlanSearchFinderItemModel, SearchListItemLayoutBinding> {
    private int checkTotal;
    private final Context context;
    private final List<MyPlanSearchFinderItemModel> dataList;
    private ArrayListMultimap<String, FacilityFacet> facilityFacets;
    private final FacilityLocationRule facilityLocationRule;
    private final int maximumAddLimit;
    private OnCheckBoxListener onCheckBoxListener;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanSearchListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, SearchListItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/SearchListItemLayoutBinding;", 0);
        }

        public final SearchListItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return SearchListItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSearchListAdapter$OnCheckBoxListener;", "", "onCheckItem", "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchFinderItemModel;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnCheckBoxListener {
        void onCheckItem(MyPlanSearchFinderItemModel item, int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanSearchListAdapter(Context context, int i, FacilityLocationRule facilityLocationRule, List<MyPlanSearchFinderItemModel> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
        this.maximumAddLimit = i;
        this.facilityLocationRule = facilityLocationRule;
        this.dataList = dataList;
    }

    private final View.OnClickListener getCheckboxViewOnClickListener(final ImageView checkboxIv, final MyPlanSearchFinderItemModel item, final int position) {
        return new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanSearchListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanSearchListAdapter.getCheckboxViewOnClickListener$lambda$3(item, this, position, checkboxIv, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void getCheckboxViewOnClickListener$lambda$3(final MyPlanSearchFinderItemModel myPlanSearchFinderItemModel, final MyPlanSearchListAdapter myPlanSearchListAdapter, final int i, ImageView imageView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanSearchFinderItemModel.setSelected(!myPlanSearchFinderItemModel.isSelected());
        if (!myPlanSearchFinderItemModel.isSelected()) {
            OnCheckBoxListener onCheckBoxListener = myPlanSearchListAdapter.onCheckBoxListener;
            if (onCheckBoxListener != null) {
                onCheckBoxListener.onCheckItem(myPlanSearchFinderItemModel, i);
            }
        } else if (myPlanSearchListAdapter.checkTotal >= myPlanSearchListAdapter.maximumAddLimit) {
            OnCheckBoxListener onCheckBoxListener2 = myPlanSearchListAdapter.onCheckBoxListener;
            if (onCheckBoxListener2 != null) {
                onCheckBoxListener2.onCheckItem(myPlanSearchFinderItemModel, i);
            }
        } else {
            imageView.setImageResource(R.drawable.icon_myplan_add_check);
            MyPlanViewAnimatorUtils.INSTANCE.setupAnimation(imageView, new Function0() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanSearchListAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return MyPlanSearchListAdapter.getCheckboxViewOnClickListener$lambda$3$lambda$2(this.f$0, myPlanSearchFinderItemModel, i);
                }
            }).start();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCheckboxViewOnClickListener$lambda$3$lambda$2(MyPlanSearchListAdapter myPlanSearchListAdapter, MyPlanSearchFinderItemModel myPlanSearchFinderItemModel, int i) {
        OnCheckBoxListener onCheckBoxListener = myPlanSearchListAdapter.onCheckBoxListener;
        if (onCheckBoxListener != null) {
            onCheckBoxListener.onCheckItem(myPlanSearchFinderItemModel, i);
        }
        return Unit.INSTANCE;
    }

    private final boolean isShowDescriptionTv(Facility.FacilityDataType entityType) {
        return CollectionsKt.listOf((Object[]) new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.ENTERTAINMENT, Facility.FacilityDataType.SHOPPING, Facility.FacilityDataType.EVENTS, Facility.FacilityDataType.DINING}).contains(entityType);
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(SearchListItemLayoutBinding binding, MyPlanSearchFinderItemModel item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
        TextView defaultPreviewTv = binding.defaultPreviewTv;
        Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
        CircleImageView previewIv = binding.previewIv;
        Intrinsics.checkNotNullExpressionValue(previewIv, "previewIv");
        myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, previewIv, item.getFinderItem());
        binding.titleTv.setText(item.getFinderItem().getName());
        if (item.isAdded()) {
            binding.addedTv.setVisibility(0);
            binding.descriptionTv.setVisibility(8);
            binding.checkboxIv.setVisibility(8);
            binding.checkboxClickView.setVisibility(8);
            binding.closeStatusTv.setVisibility(8);
            return;
        }
        binding.addedTv.setVisibility(8);
        binding.descriptionTv.setVisibility(8);
        binding.checkboxIv.setVisibility(0);
        binding.checkboxClickView.setVisibility(0);
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facilityFacets;
        if (arrayListMultimap != null) {
            String facilityLocationLabel$default = FinderItemUtils.getFacilityLocationLabel$default(FinderItemUtils.INSTANCE, this.context, item.getFinderItem(), this.facilityLocationRule, arrayListMultimap, false, 16, null);
            MaterialTextView materialTextView = binding.descriptionTv;
            Facility.FacilityDataType type = item.getFinderItem().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            materialTextView.setVisibility((!isShowDescriptionTv(type) || facilityLocationLabel$default == null || facilityLocationLabel$default.length() == 0) ? 8 : 0);
            binding.descriptionTv.setText(facilityLocationLabel$default);
        }
        binding.checkboxIv.setImageResource(item.isSelected() ? R.drawable.icon_myplan_add_check : R.drawable.icon_myplan_add_uncheck);
        AppCompatImageView checkboxIv = binding.checkboxIv;
        Intrinsics.checkNotNullExpressionValue(checkboxIv, "checkboxIv");
        View.OnClickListener checkboxViewOnClickListener = getCheckboxViewOnClickListener(checkboxIv, item, position);
        binding.checkboxClickView.setOnClickListener(checkboxViewOnClickListener);
        binding.checkboxIv.setOnClickListener(checkboxViewOnClickListener);
        binding.closeStatusTv.setVisibility(TextUtils.isEmpty(item.getCloseCopy()) ? 8 : 0);
        binding.closeStatusTv.setText(item.getCloseCopy());
    }

    public final void setCheckTotal(int checkTotal) {
        this.checkTotal = checkTotal;
    }

    public final void setFacets(ArrayListMultimap<String, FacilityFacet> facilityFacets) {
        Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
        this.facilityFacets = facilityFacets;
        notifyDataSetChanged();
    }

    public final void setOnCheckBoxListener(OnCheckBoxListener onCheckBoxListener) {
        Intrinsics.checkNotNullParameter(onCheckBoxListener, "onCheckBoxListener");
        this.onCheckBoxListener = onCheckBoxListener;
    }
}
