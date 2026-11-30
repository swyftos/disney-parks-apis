package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailFacilityItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.DetailListModel;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/DetailListModel;", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailFacilityItemLayoutBinding;", "context", "Landroid/content/Context;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "dataList", "", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;Ljava/util/List;)V", "onItemListener", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailListAdapter$OnItemListener;", "setOnItemListener", "", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "appendArrowIcon", "", "text", "", "buildFacetsTag", "Landroid/text/SpannableStringBuilder;", "facetList", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "OnItemListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailListAdapter extends ViewBindingBaseAdapter<DetailListModel, MyplanDetailFacilityItemLayoutBinding> {
    private final Context context;
    private final FacetCategoryConfig facetCategoryConfig;
    private OnItemListener onItemListener;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, MyplanDetailFacilityItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailFacilityItemLayoutBinding;", 0);
        }

        public final MyplanDetailFacilityItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return MyplanDetailFacilityItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailListAdapter$OnItemListener;", "", "onMapBtnClick", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnItemListener {
        void onMapBtnClick(FinderItem finderItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailListAdapter(Context context, FacetCategoryConfig facetCategoryConfig, List<DetailListModel> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
        this.facetCategoryConfig = facetCategoryConfig;
    }

    private final CharSequence appendArrowIcon(String text) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(text).append((CharSequence) " ");
        int length = spannableStringBuilderAppend.length();
        spannableStringBuilderAppend.append((CharSequence) " ");
        spannableStringBuilderAppend.setSpan(new ImageSpan(this.context, R.drawable.ic_arrow_right, 2), length, spannableStringBuilderAppend.length(), 33);
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return spannableStringBuilderAppend;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindData$lambda$2$lambda$1(MyPlanDetailListAdapter myPlanDetailListAdapter, DetailListModel detailListModel, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemListener onItemListener = myPlanDetailListAdapter.onItemListener;
        if (onItemListener != null) {
            onItemListener.onMapBtnClick(detailListModel.getFinderItem());
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final SpannableStringBuilder buildFacetsTag(List<FacilityFacet> facetList) {
        List<FacilityFacet> listFilterByCategory = FacilityFacet.filterByCategory(facetList, this.facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.HEIGHT));
        Intrinsics.checkNotNullExpressionValue(listFilterByCategory, "filterByCategory(...)");
        List<FacilityFacet> listFilterByCategory2 = FacilityFacet.filterByCategory(facetList, this.facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.THRILL_LEVEL));
        Intrinsics.checkNotNullExpressionValue(listFilterByCategory2, "filterByCategory(...)");
        List listPlus = CollectionsKt.plus((Collection) listFilterByCategory, (Iterable) listFilterByCategory2);
        ArrayList arrayList = new ArrayList();
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            String value = ((FacilityFacet) it.next()).getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int color = this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_nine);
        int color2 = this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eight);
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) obj);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), length, spannableStringBuilder.length(), 33);
            if (i != CollectionsKt.getLastIndex(arrayList)) {
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " | ");
                spannableStringBuilder.setSpan(new ForegroundColorSpan(color2), length2, spannableStringBuilder.length(), 33);
            }
            i = i2;
        }
        return spannableStringBuilder;
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(MyplanDetailFacilityItemLayoutBinding binding, final DetailListModel item, int position) {
        CharSequence charSequenceAppendArrowIcon;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
        TextView defaultPreviewTv = binding.defaultPreviewTv;
        Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
        CircleImageView previewIv = binding.previewIv;
        Intrinsics.checkNotNullExpressionValue(previewIv, "previewIv");
        myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, previewIv, item.getFinderItem());
        MaterialTextView materialTextView = binding.titleTv;
        String name = item.getFinderItem().getName();
        if (name == null || (charSequenceAppendArrowIcon = appendArrowIcon(name)) == null) {
            charSequenceAppendArrowIcon = "";
        }
        materialTextView.setText(charSequenceAppendArrowIcon);
        MaterialTextView materialTextView2 = binding.titleTv;
        String name2 = item.getFinderItem().getName();
        materialTextView2.setVisibility((name2 == null || name2.length() == 0) ? 8 : 0);
        MaterialTextView materialTextView3 = binding.showTimeTv;
        String subtitle = item.getSubtitle();
        materialTextView3.setText(subtitle != null ? subtitle : "");
        MaterialTextView materialTextView4 = binding.showTimeTv;
        String subtitle2 = item.getSubtitle();
        materialTextView4.setVisibility((subtitle2 == null || subtitle2.length() == 0) ? 8 : 0);
        binding.bottomDividerView.setVisibility(position == getItemCount() + (-1) ? 8 : 0);
        SpannableStringBuilder spannableStringBuilderBuildFacetsTag = buildFacetsTag(item.getFacetList());
        binding.tagTv.setText(spannableStringBuilderBuildFacetsTag);
        binding.tagTv.setVisibility(spannableStringBuilderBuildFacetsTag.length() != 0 ? 0 : 8);
        binding.mapTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailListAdapter.bindData$lambda$2$lambda$1(this.f$0, item, view);
            }
        });
    }

    public final void setOnItemListener(OnItemListener onItemListener) {
        Intrinsics.checkNotNullParameter(onItemListener, "onItemListener");
        this.onItemListener = onItemListener;
    }
}
