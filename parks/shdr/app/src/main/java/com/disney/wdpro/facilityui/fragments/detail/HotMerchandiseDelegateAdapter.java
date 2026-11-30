package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.databinding.FinderDetailHorizontalListItemBinding;
import com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.DishImage;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.MerchandiseInfo;
import com.disney.wdpro.facilityui.model.MerchandiseItem;
import com.disney.wdpro.facilityui.util.CenterLayoutManager;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002!\"B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u001c\u0010\u0017\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/BaseHotListDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter$HotMerchandiseViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "<init>", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "listener", "Lcom/disney/wdpro/facilityui/fragments/FinderDetailNavigatorListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dataSize", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "viewModel", "setHotListSmoothScrollToPosition", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "buildBannerDataBeanList", "", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "merchandiseList", "", "Lcom/disney/wdpro/facilityui/model/MerchandiseItem;", "HotMerchandiseViewHolder", "FacilityHotMerchandiseSubListAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotMerchandiseDelegateAdapter implements BaseHotListDelegateAdapter<HotMerchandiseViewHolder, FinderDetailViewModel> {
    private int dataSize;
    private final FacilityUIManager facilityUIManager;
    private FinderDetailNavigatorListener listener;
    private RecyclerView recyclerView;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter$FacilityHotMerchandiseSubListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/MerchandiseItem;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter;Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityHotMerchandiseSubListAdapter extends FacilityBaseAdapter<MerchandiseItem> {
        final /* synthetic */ HotMerchandiseDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityHotMerchandiseSubListAdapter(HotMerchandiseDelegateAdapter hotMerchandiseDelegateAdapter, Context context, int i, List<MerchandiseItem> data) {
            super(context, i, data);
            Intrinsics.checkNotNullParameter(data, "data");
            this.this$0 = hotMerchandiseDelegateAdapter;
            Intrinsics.checkNotNull(context);
        }

        @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
        public void convert(FacilityBaseHolder holderFacility, int position) {
            Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
            MerchandiseItem merchandiseItem = getData().get(position);
            View view = holderFacility.itemView;
            view.findViewById(R.id.leftDividerLineView).setVisibility(position == 0 ? 0 : 8);
            ((TextView) view.findViewById(R.id.titleTextView)).setText(merchandiseItem.getTitle());
            List<DishImage> image = merchandiseItem.getImage();
            if (image == null || !(!image.isEmpty())) {
                return;
            }
            RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) view.findViewById(R.id.imageView);
            roundedCornerImageView.setCornerRadius(8);
            RequestManager requestManagerWith = Glide.with(view.getContext());
            List<DishImage> image2 = merchandiseItem.getImage();
            Intrinsics.checkNotNull(image2);
            requestManagerWith.load(image2.get(0).getUrl()).into(roundedCornerImageView);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter$HotMerchandiseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/HotMerchandiseDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HotMerchandiseViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailHorizontalListItemBinding binding;
        final /* synthetic */ HotMerchandiseDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotMerchandiseViewHolder(HotMerchandiseDelegateAdapter hotMerchandiseDelegateAdapter, FinderDetailHorizontalListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = hotMerchandiseDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailHorizontalListItemBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public HotMerchandiseDelegateAdapter(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        this.facilityUIManager = facilityUIManager;
        this.dataSize = -1;
    }

    private final List<BannerDataBean> buildBannerDataBeanList(FinderItem finderItem, List<MerchandiseItem> merchandiseList) {
        ArrayList arrayList = new ArrayList();
        for (MerchandiseItem merchandiseItem : merchandiseList) {
            String title = merchandiseItem.getTitle();
            List<DishImage> image = merchandiseItem.getImage();
            Intrinsics.checkNotNull(image);
            String url = image.get(0).getUrl();
            List<DishImage> image2 = merchandiseItem.getImage();
            Intrinsics.checkNotNull(image2);
            FinderItem finderItem2 = finderItem;
            BannerDataBean bannerDataBeanBuildBannerDataBean = FinderAdapterUtils.buildBannerDataBean(finderItem2, url, BannerMediaType.IMAGE, title, url, image2.get(0).getUrl());
            Intrinsics.checkNotNull(bannerDataBeanBuildBannerDataBean);
            arrayList.add(bannerDataBeanBuildBannerDataBean);
            finderItem = finderItem2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$1(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(HotMerchandiseDelegateAdapter hotMerchandiseDelegateAdapter, FinderDetailViewModel finderDetailViewModel, List list, int i) {
        FacilityUIManager facilityUIManager = hotMerchandiseDelegateAdapter.facilityUIManager;
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        facilityUIManager.sendFinderDetailHotListItemClickEvent(hotMerchandiseDelegateAdapter.buildBannerDataBeanList(finderItem, list), BaseHotListDelegateAdapter.HotListTag.HOT_MERCHANDISE_TAG, i);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(HotMerchandiseViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(HotMerchandiseViewHolder holder, final FinderDetailViewModel viewModel) {
        MerchandiseInfo merchandiseInfo;
        List<MerchandiseItem> item;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Object context = holder.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener");
        this.listener = (FinderDetailNavigatorListener) context;
        this.recyclerView = holder.getBinding().recyclerView;
        FinderDetailModel finderDetailModel = viewModel.getFinderDetailModel();
        Integer numValueOf = (finderDetailModel == null || (merchandiseInfo = finderDetailModel.getMerchandiseInfo()) == null || (item = merchandiseInfo.getItem()) == null) ? null : Integer.valueOf(item.size());
        Intrinsics.checkNotNull(numValueOf);
        this.dataSize = numValueOf.intValue();
        MerchandiseInfo merchandiseInfo2 = viewModel.getFinderDetailModel().getMerchandiseInfo();
        FinderDetailHorizontalListItemBinding binding = holder.getBinding();
        String title = merchandiseInfo2.getTitle();
        if (title != null) {
            binding.titleBar.setTitleText(title);
        }
        if (merchandiseInfo2.getItem() != null) {
            binding.recyclerView.setLayoutManager(new CenterLayoutManager(binding.getRoot().getContext(), 0, false));
            binding.recyclerView.setNestedScrollingEnabled(false);
            List<MerchandiseItem> item2 = merchandiseInfo2.getItem();
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.MerchandiseItem>");
            final List listAsMutableList = TypeIntrinsics.asMutableList(item2);
            FacilityHotMerchandiseSubListAdapter facilityHotMerchandiseSubListAdapter = new FacilityHotMerchandiseSubListAdapter(this, binding.getRoot().getContext(), R.layout.hot_merchandise_item_layout, listAsMutableList);
            facilityHotMerchandiseSubListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.HotMerchandiseDelegateAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HotMerchandiseDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$1(((Integer) obj).intValue()));
                }
            });
            facilityHotMerchandiseSubListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.HotMerchandiseDelegateAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotMerchandiseDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(this.f$0, viewModel, listAsMutableList, ((Integer) obj).intValue());
                }
            });
            binding.recyclerView.setAdapter(facilityHotMerchandiseSubListAdapter);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public HotMerchandiseViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailHorizontalListItemBinding finderDetailHorizontalListItemBindingInflate = FinderDetailHorizontalListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailHorizontalListItemBindingInflate, "inflate(...)");
        return new HotMerchandiseViewHolder(this, finderDetailHorizontalListItemBindingInflate);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.BaseHotListDelegateAdapter
    public void setHotListSmoothScrollToPosition(int position) {
        RecyclerView recyclerView;
        if (position == -1 || position >= this.dataSize || (recyclerView = this.recyclerView) == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(position);
    }
}
