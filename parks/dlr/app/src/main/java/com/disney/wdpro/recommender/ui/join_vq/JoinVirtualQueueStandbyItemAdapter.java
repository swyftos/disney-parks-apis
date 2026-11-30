package com.disney.wdpro.recommender.ui.join_vq;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.FacilityFacetIdKt;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.VQStringType;
import com.disney.wdpro.recommender.databinding.JoinVirtualQueueItemBinding;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.recommender.services.model.V3Queue;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 '2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003()'B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyViewItem;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyItemViewHolder;Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyViewItem;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Companion", "JoinVirtualQueueStandbyViewItem", "JoinVirtualQueueStandbyItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoinVirtualQueueStandbyItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVirtualQueueStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n295#2,2:118\n*S KotlinDebug\n*F\n+ 1 JoinVirtualQueueStandbyItemAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter\n*L\n89#1:118,2\n*E\n"})
public final class JoinVirtualQueueStandbyItemAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<JoinVirtualQueueStandbyItemViewHolder, JoinVirtualQueueStandbyViewItem> {
    public static final int VIEW_TYPE = 10063;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class JoinVirtualQueueStandbyItemViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final JoinVirtualQueueItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public JoinVirtualQueueStandbyItemViewHolder(@NotNull JoinVirtualQueueItemBinding joinVirtualQueueItemBinding) {
            Intrinsics.checkNotNullParameter(joinVirtualQueueItemBinding, "binding");
            LinearLayout root = joinVirtualQueueItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = joinVirtualQueueItemBinding;
        }

        @NotNull
        public final JoinVirtualQueueItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter$JoinVirtualQueueStandbyViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "queue", "Lcom/disney/wdpro/recommender/services/model/IQueue;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/IQueue;)V", "getQueue", "()Lcom/disney/wdpro/recommender/services/model/IQueue;", "setQueue", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class JoinVirtualQueueStandbyViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private IQueue queue;

        public JoinVirtualQueueStandbyViewItem(@NotNull IQueue iQueue) {
            Intrinsics.checkNotNullParameter(iQueue, "queue");
            this.queue = iQueue;
        }

        @NotNull
        public final IQueue getQueue() {
            return this.queue;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return JoinVirtualQueueStandbyItemAdapter.VIEW_TYPE;
        }

        public final void setQueue(@NotNull IQueue iQueue) {
            Intrinsics.checkNotNullParameter(iQueue, "<set-?>");
            this.queue = iQueue;
        }
    }

    public JoinVirtualQueueStandbyItemAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public JoinVirtualQueueStandbyItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JoinVirtualQueueItemBinding joinVirtualQueueItemBindingInflate = JoinVirtualQueueItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(joinVirtualQueueItemBindingInflate, "inflate(...)");
        return new JoinVirtualQueueStandbyItemViewHolder(joinVirtualQueueItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull JoinVirtualQueueStandbyItemViewHolder holder, @NotNull JoinVirtualQueueStandbyViewItem item) {
        Object next;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        JoinVirtualQueueItemBinding binding = holder.getBinding();
        binding.heightRestrictions.setVisibility(8);
        binding.subparkLocationContainer.setVisibility(8);
        binding.waitTimeContainer.setVisibility(8);
        binding.mustDoContainer.setVisibility(8);
        binding.joinQueueButton.setVisibility(8);
        if (item.getQueue().getExternalDefinitionId() != null) {
            String externalDefinitionId = item.getQueue().getExternalDefinitionId();
            if (externalDefinitionId != null) {
                Facility facility = getFacilityManager().getFacility(externalDefinitionId);
                String str = "";
                if (facility != null) {
                    binding.experienceName.setText(facility.getName());
                    String contentId = item.getQueue().getContentId();
                    if (contentId != null) {
                        String virtualQueueString = getThemer().getVirtualQueueString(VQStringType.NonAttractionSubpark, contentId);
                        String virtualQueueString2 = getThemer().getVirtualQueueString(VQStringType.NonAttractionLocatedAt, contentId);
                        if (!StringsKt.isBlank(virtualQueueString) && !StringsKt.isBlank(virtualQueueString2)) {
                            binding.subparkLocationLabel.setText(virtualQueueString2);
                            binding.subparkLocationDetail.setText(virtualQueueString);
                            str = virtualQueueString2 + " " + virtualQueueString;
                            binding.subparkLocationContainer.setVisibility(0);
                        }
                    }
                    com.disney.wdpro.support.util.b.z(binding.experienceName, new String[]{facility.getName()});
                    List facets = facility.getFacets();
                    Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
                    Iterator it = facets.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!FacilityFacetIdKt.isCategoryHeight(((FacilityFacet) next).getCategory()));
                    FacilityFacet facilityFacet = (FacilityFacet) next;
                    if (facilityFacet != null) {
                        binding.heightRestrictions.setText(facilityFacet.getValue());
                        binding.heightRestrictions.setVisibility(0);
                    }
                    float dimension = binding.experienceImage.getResources().getDimension(R.dimen.recommender_corner_radius_normal);
                    PicassoUtils picassoUtils = getPicassoUtils();
                    String listImageUrl = facility.getListImageUrl();
                    Intrinsics.checkNotNullExpressionValue(listImageUrl, "getListImageUrl(...)");
                    ImageView imageView = binding.experienceImage;
                    Intrinsics.checkNotNullExpressionValue(imageView, "experienceImage");
                    picassoUtils.loadRoundedCornerImage(listImageUrl, imageView, dimension, null);
                }
                com.disney.wdpro.support.util.b.z(binding.heightWaitTimeAccessibilityContainer, new String[]{binding.heightRestrictions.getText().toString(), str});
            }
        } else {
            holder.getBinding().experienceImage.setImageDrawable(h.f(binding.getRoot().getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
        }
        if (item.getQueue() instanceof V3Queue) {
            IQueue queue = item.getQueue();
            Intrinsics.checkNotNull(queue, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.V3Queue");
            if (Intrinsics.areEqual(((V3Queue) queue).isMustDo(), Boolean.TRUE)) {
                binding.mustDoIcon.setText(getThemer().getPeptasiaIcon(MerlinIconType.JoinVirtualQueueMustDoIcon));
                binding.mustDoMessage.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueMustDoMessage));
                binding.mustDoContainer.setContentDescription(holder.getBinding().mustDoMessage.getText());
                binding.mustDoContainer.setVisibility(0);
            }
        }
    }
}
