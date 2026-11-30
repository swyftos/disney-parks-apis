package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanPurchasedItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanWishItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.HistoryPlanDetailGroupHeaderLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.HistoryPlanDetailDataResponse;
import com.disney.wdpro.myplanrevamp.model.ItemData;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00040123B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u001a\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J$\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\"H\u0002J\u001a\u0010&\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u001b2\u0006\u0010(\u001a\u00020)H\u0002J\u001a\u0010*\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u0010,\u001a\u00020\"H\u0002J\u001a\u0010-\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u00020)H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "historyPlanDetail", "Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailDataResponse;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailDataResponse;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "displayList", "", "", "getItemCount", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemViewType", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onBindViewHolder", "", "holder", "showBackgroundImage", "bgImageUrl", "", "bgLayout", "Landroid/view/View;", "showCardTitleTextDisplay", "colorString", "textString", "textView", "Landroid/widget/TextView;", "showIndexView", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "textview", "showFacilityImage", "imgUrl", "imageView", "Landroid/widget/ImageView;", "showFacilityName", "name", "nameTextview", "showCheckInIcon", "checkInIconUrl", "checkInImageView", "Companion", "GroupHeaderViewHolder", "CheckedInHolder", "PurchasedItemHolder", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HistoryPlanDetailGroupAdapter extends RecyclerView.Adapter {
    public static final int TYPE_GROUP_HEADER = 0;
    public static final int TYPE_ITEM_PURCHASED = 2;
    public static final int TYPE_ITEM_WISH_CHECK = 1;
    private final ACPUtils acpUtils;
    private final Context context;
    private List<Object> displayList;
    private final HistoryPlanDetailDataResponse historyPlanDetail;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter$CheckedInHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanWishItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanWishItemBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanWishItemBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/myplanrevamp/model/ItemData;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class CheckedInHolder extends RecyclerView.ViewHolder {
        private final CellMyplanWishItemBinding binding;
        final /* synthetic */ HistoryPlanDetailGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckedInHolder(HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter, CellMyplanWishItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = historyPlanDetailGroupAdapter;
            this.binding = itemBinding;
        }

        public final void bind(ItemData item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.itemCardView.setCardElevation(this.this$0.context.getResources().getDimension(R.dimen.margin_half));
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter = this.this$0;
            int itemOrder = item.getItemOrder();
            AppCompatTextView indexTv = this.binding.indexTv;
            Intrinsics.checkNotNullExpressionValue(indexTv, "indexTv");
            historyPlanDetailGroupAdapter.showIndexView(itemOrder, indexTv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter2 = this.this$0;
            String facilityImage = item.getFacilityImage();
            CircleImageView imageIv = this.binding.imageIv;
            Intrinsics.checkNotNullExpressionValue(imageIv, "imageIv");
            historyPlanDetailGroupAdapter2.showFacilityImage(facilityImage, imageIv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter3 = this.this$0;
            String facilityName = item.getFacilityName();
            MaterialTextView nameTv = this.binding.nameTv;
            Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
            historyPlanDetailGroupAdapter3.showFacilityName(facilityName, nameTv);
            if (!Intrinsics.areEqual(item.getCheckIn(), Boolean.TRUE)) {
                this.binding.rightFrameLayout.setVisibility(8);
                this.binding.checkedInIv.setVisibility(8);
                return;
            }
            this.binding.rightFrameLayout.setVisibility(0);
            this.binding.checkedInIv.setVisibility(0);
            this.binding.sortIv.setVisibility(8);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter4 = this.this$0;
            MyPlanListPage myPlanListPage = historyPlanDetailGroupAdapter4.acpUtils.getMyPlanListPage();
            String checkedInIcon = myPlanListPage != null ? myPlanListPage.getCheckedInIcon() : null;
            ImageView checkedInIv = this.binding.checkedInIv;
            Intrinsics.checkNotNullExpressionValue(checkedInIv, "checkedInIv");
            historyPlanDetailGroupAdapter4.showCheckInIcon(checkedInIcon, checkedInIv);
        }

        public final CellMyplanWishItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter$GroupHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/HistoryPlanDetailGroupHeaderLayoutBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/HistoryPlanDetailGroupHeaderLayoutBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/HistoryPlanDetailGroupHeaderLayoutBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "groupTitle", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class GroupHeaderViewHolder extends RecyclerView.ViewHolder {
        private final HistoryPlanDetailGroupHeaderLayoutBinding binding;
        final /* synthetic */ HistoryPlanDetailGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupHeaderViewHolder(HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter, HistoryPlanDetailGroupHeaderLayoutBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = historyPlanDetailGroupAdapter;
            this.binding = itemBinding;
        }

        public final void bind(String groupTitle, int position) {
            Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
            this.binding.verticalLine.setVisibility(position == 0 ? 8 : 0);
            this.binding.titleParkTv.setText(groupTitle);
        }

        public final HistoryPlanDetailGroupHeaderLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter$PurchasedItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanPurchasedItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/HistoryPlanDetailGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanPurchasedItemBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanPurchasedItemBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/myplanrevamp/model/ItemData;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class PurchasedItemHolder extends RecyclerView.ViewHolder {
        private final CellMyplanPurchasedItemBinding binding;
        final /* synthetic */ HistoryPlanDetailGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PurchasedItemHolder(HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter, CellMyplanPurchasedItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = historyPlanDetailGroupAdapter;
            this.binding = itemBinding;
        }

        public final void bind(ItemData item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.itemCardView.setCardElevation(this.this$0.context.getResources().getDimension(R.dimen.margin_half));
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter = this.this$0;
            String cardBackgroundImage = item.getCardBackgroundImage();
            ConstraintLayout clBgView = this.binding.clBgView;
            Intrinsics.checkNotNullExpressionValue(clBgView, "clBgView");
            historyPlanDetailGroupAdapter.showBackgroundImage(cardBackgroundImage, clBgView);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter2 = this.this$0;
            String cardHeaderFontColor = item.getCardHeaderFontColor();
            String availableTimeCardHeaderText = item.getAvailableTimeCardHeaderText();
            MaterialTextView availableTimeTv = this.binding.availableTimeTv;
            Intrinsics.checkNotNullExpressionValue(availableTimeTv, "availableTimeTv");
            historyPlanDetailGroupAdapter2.showCardTitleTextDisplay(cardHeaderFontColor, availableTimeCardHeaderText, availableTimeTv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter3 = this.this$0;
            String cardHeaderFontColor2 = item.getCardHeaderFontColor();
            String cardHeaderTitle = item.getCardHeaderTitle();
            MaterialTextView cardTitleTv = this.binding.cardTitleTv;
            Intrinsics.checkNotNullExpressionValue(cardTitleTv, "cardTitleTv");
            historyPlanDetailGroupAdapter3.showCardTitleTextDisplay(cardHeaderFontColor2, cardHeaderTitle, cardTitleTv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter4 = this.this$0;
            int itemOrder = item.getItemOrder();
            AppCompatTextView indexTv = this.binding.indexTv;
            Intrinsics.checkNotNullExpressionValue(indexTv, "indexTv");
            historyPlanDetailGroupAdapter4.showIndexView(itemOrder, indexTv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter5 = this.this$0;
            String facilityImage = item.getFacilityImage();
            CircleImageView imageIv = this.binding.imageIv;
            Intrinsics.checkNotNullExpressionValue(imageIv, "imageIv");
            historyPlanDetailGroupAdapter5.showFacilityImage(facilityImage, imageIv);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter6 = this.this$0;
            String facilityName = item.getFacilityName();
            MaterialTextView nameTv = this.binding.nameTv;
            Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
            historyPlanDetailGroupAdapter6.showFacilityName(facilityName, nameTv);
            if (!Intrinsics.areEqual(item.getCheckIn(), Boolean.TRUE)) {
                this.binding.checkedInIv.setVisibility(8);
                return;
            }
            this.binding.checkedInIv.setVisibility(0);
            HistoryPlanDetailGroupAdapter historyPlanDetailGroupAdapter7 = this.this$0;
            MyPlanListPage myPlanListPage = historyPlanDetailGroupAdapter7.acpUtils.getMyPlanListPage();
            String checkedInIcon = myPlanListPage != null ? myPlanListPage.getCheckedInIcon() : null;
            ImageView checkedInIv = this.binding.checkedInIv;
            Intrinsics.checkNotNullExpressionValue(checkedInIv, "checkedInIv");
            historyPlanDetailGroupAdapter7.showCheckInIcon(checkedInIcon, checkedInIv);
        }

        public final CellMyplanPurchasedItemBinding getBinding() {
            return this.binding;
        }
    }

    public HistoryPlanDetailGroupAdapter(Context context, HistoryPlanDetailDataResponse historyPlanDetail, ACPUtils acpUtils) {
        List<ItemData> planItems;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(historyPlanDetail, "historyPlanDetail");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.historyPlanDetail = historyPlanDetail;
        this.acpUtils = acpUtils;
        ArrayList arrayList = new ArrayList();
        List<ItemData> earlyEnterItems = historyPlanDetail.getEarlyEnterItems();
        if (earlyEnterItems != null && (!earlyEnterItems.isEmpty())) {
            String title = acpUtils.getMyPlanListPage().getEarlyEntryTip().getTitle();
            arrayList.add(title == null ? "" : title);
            List<ItemData> earlyEnterItems2 = historyPlanDetail.getEarlyEnterItems();
            Intrinsics.checkNotNull(earlyEnterItems2);
            arrayList.addAll(earlyEnterItems2);
        }
        List<ItemData> premierItems = historyPlanDetail.getPremierItems();
        if ((premierItems != null && (!premierItems.isEmpty())) || ((planItems = historyPlanDetail.getPlanItems()) != null && (!planItems.isEmpty()))) {
            String openPark = acpUtils.getMyPlanListPage().getOpenPark();
            arrayList.add(openPark == null ? "" : openPark);
            List<ItemData> premierItems2 = historyPlanDetail.getPremierItems();
            arrayList.addAll(premierItems2 == null ? CollectionsKt.emptyList() : premierItems2);
            List<ItemData> planItems2 = historyPlanDetail.getPlanItems();
            if (planItems2 != null) {
                List<ItemData> list = planItems2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList2.add(ItemData.copy$default((ItemData) obj, null, null, null, null, null, null, null, null, null, i2, 511, null));
                    i = i2;
                }
                arrayList.addAll(arrayList2);
            }
            String closePark = this.acpUtils.getMyPlanListPage().getClosePark();
            arrayList.add(closePark != null ? closePark : "");
        }
        this.displayList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBackgroundImage(String bgImageUrl, final View bgLayout) {
        if (TextUtils.isEmpty(bgImageUrl)) {
            return;
        }
        Glide.with(this.context).load(bgImageUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.adapters.HistoryPlanDetailGroupAdapter.showBackgroundImage.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                bgLayout.setBackground(resource);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCardTitleTextDisplay(String colorString, String textString, TextView textView) {
        textView.setText(textString);
        if (TextUtils.isEmpty(colorString)) {
            textView.setTextColor(this.context.getColor(R.color.shdr_mulan_gray_forty));
        } else {
            ViewUtils.INSTANCE.setTextColorStr(textView, colorString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCheckInIcon(String checkInIconUrl, final ImageView checkInImageView) {
        if (TextUtils.isEmpty(checkInIconUrl)) {
            checkInImageView.setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.icon_myplan_check_in);
        } else {
            Glide.with(this.context).load(checkInIconUrl).listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.adapters.HistoryPlanDetailGroupAdapter.showCheckInIcon.1
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    checkInImageView.setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.icon_myplan_check_in);
                    return true;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    return false;
                }
            }).into(checkInImageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFacilityImage(String imgUrl, ImageView imageView) {
        RequestManager requestManagerWith = Glide.with(this.context);
        if (imgUrl == null) {
            imgUrl = "";
        }
        requestManagerWith.load(imgUrl).placeholder(com.disney.wdpro.myplanrevamp.R.drawable.default_todo_list_icon).error(com.disney.wdpro.myplanrevamp.R.drawable.default_todo_list_icon).into(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFacilityName(String name, TextView nameTextview) {
        nameTextview.setText(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showIndexView(int index, TextView textview) {
        if (index <= 0) {
            textview.setVisibility(8);
        } else {
            textview.setVisibility(0);
            textview.setText(String.valueOf(index));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.displayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object obj = this.displayList.get(position);
        if (obj instanceof String) {
            return 0;
        }
        if (!(obj instanceof ItemData)) {
            throw new IllegalArgumentException("Unknown viewType");
        }
        Object obj2 = this.displayList.get(position);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.model.ItemData");
        String itemType = ((ItemData) obj2).getItemType();
        if (Intrinsics.areEqual(itemType, MyPlanConstants.PURCHASE_ITEM_KEY)) {
            return 2;
        }
        if (Intrinsics.areEqual(itemType, MyPlanConstants.WISH_ITEM_KEY)) {
            return 1;
        }
        throw new IllegalArgumentException("Unknown viewType");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof GroupHeaderViewHolder) {
            Object obj = this.displayList.get(position);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            ((GroupHeaderViewHolder) holder).bind((String) obj, position);
        } else if (holder instanceof CheckedInHolder) {
            Object obj2 = this.displayList.get(position);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.model.ItemData");
            ((CheckedInHolder) holder).bind((ItemData) obj2);
        } else if (holder instanceof PurchasedItemHolder) {
            Object obj3 = this.displayList.get(position);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.model.ItemData");
            ((PurchasedItemHolder) holder).bind((ItemData) obj3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            HistoryPlanDetailGroupHeaderLayoutBinding historyPlanDetailGroupHeaderLayoutBindingInflate = HistoryPlanDetailGroupHeaderLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(historyPlanDetailGroupHeaderLayoutBindingInflate, "inflate(...)");
            return new GroupHeaderViewHolder(this, historyPlanDetailGroupHeaderLayoutBindingInflate);
        }
        if (viewType == 1) {
            CellMyplanWishItemBinding cellMyplanWishItemBindingInflate = CellMyplanWishItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(cellMyplanWishItemBindingInflate, "inflate(...)");
            return new CheckedInHolder(this, cellMyplanWishItemBindingInflate);
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("Unknown holder");
        }
        CellMyplanPurchasedItemBinding cellMyplanPurchasedItemBindingInflate = CellMyplanPurchasedItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(cellMyplanPurchasedItemBindingInflate, "inflate(...)");
        return new PurchasedItemHolder(this, cellMyplanPurchasedItemBindingInflate);
    }
}
