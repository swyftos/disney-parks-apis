package com.disney.wdpro.recommender.ui.join_vq;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.FacilityFacetIdKt;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.VQStringType;
import com.disney.wdpro.recommender.databinding.JoinVirtualQueueItemBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.recommender.services.model.V3Queue;
import com.disney.wdpro.recommender.ui.lottie.KaleidoscopeMenuExtKt;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004<=>;B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006?"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemActions;)V", "Landroid/widget/Button;", ScanAndGoConstantsKt.BUTTON_ROLE, "Lcom/disney/wdpro/recommender/services/model/IQueue;", "queue", "", "determineJoinQueueButtonState", "(Landroid/widget/Button;Lcom/disney/wdpro/recommender/services/model/IQueue;)V", "Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;", "binding", "showLoading", "(Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemViewHolder;Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueViewItem;)V", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "", "loadingQueueId", "Ljava/lang/String;", "getLoadingQueueId", "()Ljava/lang/String;", "setLoadingQueueId", "(Ljava/lang/String;)V", "Companion", "JoinVirtualQueueItemActions", "JoinVirtualQueueViewItem", "JoinVirtualQueueItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoinVirtualQueueItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVirtualQueueItemAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1#2:223\n295#3,2:224\n*S KotlinDebug\n*F\n+ 1 JoinVirtualQueueItemAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter\n*L\n114#1:224,2\n*E\n"})
public final class JoinVirtualQueueItemAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<JoinVirtualQueueItemViewHolder, JoinVirtualQueueViewItem> {
    public static final int VIEW_TYPE = 10061;

    @NotNull
    private final JoinVirtualQueueItemActions actions;

    @Inject
    public FacilityManager facilityManager;

    @Nullable
    private String loadingQueueId;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemActions;", "", "joinVirtualQueueItemSelected", "", RecommenderServiceConstants.QUEUE_ID, "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface JoinVirtualQueueItemActions {
        void joinVirtualQueueItemSelected(@NotNull String queueId);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/JoinVirtualQueueItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class JoinVirtualQueueItemViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final JoinVirtualQueueItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public JoinVirtualQueueItemViewHolder(@NotNull JoinVirtualQueueItemBinding joinVirtualQueueItemBinding) {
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "queue", "Lcom/disney/wdpro/recommender/services/model/IQueue;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/IQueue;)V", "getQueue", "()Lcom/disney/wdpro/recommender/services/model/IQueue;", "setQueue", "shouldHideBottomDivider", "", "getShouldHideBottomDivider", "()Z", "setShouldHideBottomDivider", "(Z)V", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class JoinVirtualQueueViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private IQueue queue;
        private boolean shouldHideBottomDivider;

        public JoinVirtualQueueViewItem(@NotNull IQueue iQueue) {
            Intrinsics.checkNotNullParameter(iQueue, "queue");
            this.queue = iQueue;
            this.shouldHideBottomDivider = true;
        }

        @NotNull
        public final IQueue getQueue() {
            return this.queue;
        }

        public final boolean getShouldHideBottomDivider() {
            return this.shouldHideBottomDivider;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return JoinVirtualQueueItemAdapter.VIEW_TYPE;
        }

        public final void setQueue(@NotNull IQueue iQueue) {
            Intrinsics.checkNotNullParameter(iQueue, "<set-?>");
            this.queue = iQueue;
        }

        public final void setShouldHideBottomDivider(boolean z) {
            this.shouldHideBottomDivider = z;
        }
    }

    public JoinVirtualQueueItemAdapter(@NotNull Context context, @NotNull JoinVirtualQueueItemActions joinVirtualQueueItemActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(joinVirtualQueueItemActions, "actions");
        this.actions = joinVirtualQueueItemActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void determineJoinQueueButtonState(Button button, IQueue queue) {
        Boolean boolIsAcceptingJoins = queue.isAcceptingJoins();
        Boolean bool = Boolean.TRUE;
        button.setText(Intrinsics.areEqual(boolIsAcceptingJoins, bool) ? getThemer().getString(MerlinStringType.JoinVirtualQueueJoinCta) : getThemer().getString(MerlinStringType.JoinVirtualQueueConfirmPartyCta));
        button.setEnabled(Intrinsics.areEqual(queue.isAcceptingJoins(), bool) || Intrinsics.areEqual(queue.isAcceptingPartyCreation(), bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$2(JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter, JoinVirtualQueueViewItem joinVirtualQueueViewItem, JoinVirtualQueueItemBinding joinVirtualQueueItemBinding, JoinVirtualQueueItemViewHolder joinVirtualQueueItemViewHolder, View view) {
        if (joinVirtualQueueItemAdapter.loadingQueueId == null) {
            String queueId = joinVirtualQueueViewItem.getQueue().getQueueId();
            if (queueId != null) {
                joinVirtualQueueItemAdapter.actions.joinVirtualQueueItemSelected(queueId);
            }
            if ((joinVirtualQueueViewItem.getQueue() instanceof V3Queue) && joinVirtualQueueItemAdapter.getThemer().getBoolean(MerlinBooleanType.UseQuickFlow)) {
                joinVirtualQueueItemBinding.joinQueueButton.setVisibility(8);
                joinVirtualQueueItemAdapter.showLoading(joinVirtualQueueItemViewHolder.getBinding());
                joinVirtualQueueItemAdapter.loadingQueueId = joinVirtualQueueViewItem.getQueue().getQueueId();
            }
        }
    }

    private final void showLoading(JoinVirtualQueueItemBinding binding) {
        binding.quickFlowStatusContainer.setVisibility(0);
        binding.quickFlowUnavailableIcon.setVisibility(8);
        binding.quickFlowStatusText.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowLoadingText));
        binding.quickFlowLoadingAnimationView.setVisibility(0);
        binding.quickFlowLoadingAnimationView.u();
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

    @Nullable
    public final String getLoadingQueueId() {
        return this.loadingQueueId;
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

    public final void setLoadingQueueId(@Nullable String str) {
        this.loadingQueueId = str;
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
    public JoinVirtualQueueItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JoinVirtualQueueItemBinding joinVirtualQueueItemBindingInflate = JoinVirtualQueueItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(joinVirtualQueueItemBindingInflate, "inflate(...)");
        return new JoinVirtualQueueItemViewHolder(joinVirtualQueueItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull final JoinVirtualQueueItemViewHolder holder, @NotNull final JoinVirtualQueueViewItem item) {
        Object next;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        final JoinVirtualQueueItemBinding binding = holder.getBinding();
        binding.heightRestrictions.setVisibility(8);
        binding.subparkLocationContainer.setVisibility(8);
        binding.waitTimeContainer.setVisibility(8);
        binding.mustDoContainer.setVisibility(8);
        binding.joinQueueButton.setVisibility(8);
        binding.quickFlowStatusContainer.setVisibility(8);
        LottieAnimationView lottieAnimationView = binding.quickFlowLoadingAnimationView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "quickFlowLoadingAnimationView");
        KaleidoscopeMenuExtKt.loadLottieOrDefault(lottieAnimationView, getThemer().getLottieUrl(getThemer().getString(MerlinStringType.CommonLottieLoader)), true);
        if (item.getQueue().getWaitTime() != null) {
            Integer waitTime = item.getQueue().getWaitTime();
            int iIntValue = waitTime != null ? waitTime.intValue() : 0;
            Integer physicalWaitTime = item.getQueue().getPhysicalWaitTime();
            int iMax = Math.max(iIntValue + (physicalWaitTime != null ? physicalWaitTime.intValue() : 0), 5);
            binding.waitTimeLabel.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueWaitTimeDescription));
            binding.waitTimeDetail.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueWaitTimeDetail, MapsKt.mapOf(TuplesKt.to("waittime", Integer.valueOf(iMax)))));
            binding.waitTimeContainer.setVisibility(0);
        }
        binding.experienceName.setText(item.getQueue().getName());
        String contentId = item.getQueue().getContentId();
        String str = "";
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
        com.disney.wdpro.support.util.b.z(binding.experienceName, new String[]{item.getQueue().getName()});
        if (item.getQueue().getExternalDefinitionId() != null) {
            String externalDefinitionId = item.getQueue().getExternalDefinitionId();
            if (externalDefinitionId != null) {
                Facility facility = getFacilityManager().getFacility(externalDefinitionId);
                if (facility != null) {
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
                        holder.getBinding().heightRestrictions.setText(facilityFacet.getValue());
                        holder.getBinding().heightRestrictions.setVisibility(0);
                    }
                    float dimension = holder.getBinding().experienceImage.getResources().getDimension(R.dimen.recommender_corner_radius_normal);
                    PicassoUtils picassoUtils = getPicassoUtils();
                    String listImageUrl = facility.getListImageUrl();
                    Intrinsics.checkNotNullExpressionValue(listImageUrl, "getListImageUrl(...)");
                    ImageView imageView = holder.getBinding().experienceImage;
                    Intrinsics.checkNotNullExpressionValue(imageView, "experienceImage");
                    picassoUtils.loadRoundedCornerImage(listImageUrl, imageView, dimension, null);
                }
                com.disney.wdpro.support.util.b.z(binding.heightWaitTimeAccessibilityContainer, new String[]{str, binding.heightRestrictions.getText().toString(), ((Object) binding.waitTimeLabel.getText()) + " " + ((Object) binding.waitTimeDetail.getText())});
            }
        } else {
            binding.experienceImage.setImageDrawable(h.f(binding.getRoot().getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
        }
        if (item.getQueue() instanceof V3Queue) {
            IQueue queue = item.getQueue();
            Intrinsics.checkNotNull(queue, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.V3Queue");
            if (Intrinsics.areEqual(((V3Queue) queue).isMustDo(), Boolean.TRUE)) {
                binding.mustDoIcon.setText(getThemer().getPeptasiaIcon(MerlinIconType.JoinVirtualQueueMustDoIcon));
                binding.mustDoMessage.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueMustDoMessage));
                binding.mustDoContainer.setContentDescription(binding.mustDoMessage.getText());
                binding.mustDoContainer.setVisibility(0);
            }
        }
        Button button = binding.joinQueueButton;
        Intrinsics.checkNotNullExpressionValue(button, "joinQueueButton");
        determineJoinQueueButtonState(button, item.getQueue());
        Boolean boolIsAcceptingJoins = item.getQueue().isAcceptingJoins();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsAcceptingJoins, bool) || Intrinsics.areEqual(item.getQueue().isAcceptingPartyCreation(), bool)) {
            binding.joinQueueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.join_vq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JoinVirtualQueueItemAdapter.onBindViewHolder$lambda$0$2(this.a, item, binding, holder, view);
                }
            });
        }
        binding.joinQueueButton.setContentDescription(getThemer().getString(MerlinStringType.JoinVirtualQueueJoinCtaAccessibility, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, holder.getBinding().experienceName.getText()))));
        binding.joinQueueButton.setVisibility(0);
        if ((item.getQueue() instanceof V3Queue) && getThemer().getBoolean(MerlinBooleanType.UseQuickFlow)) {
            IQueue queue2 = item.getQueue();
            Intrinsics.checkNotNull(queue2, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.V3Queue");
            V3Queue v3Queue = (V3Queue) queue2;
            if (Intrinsics.areEqual(v3Queue.getQueueId(), this.loadingQueueId)) {
                binding.joinQueueButton.setVisibility(8);
                showLoading(holder.getBinding());
            } else if (Intrinsics.areEqual(v3Queue.isUnavailable(), bool)) {
                binding.joinQueueButton.setVisibility(8);
                binding.quickFlowLoadingAnimationView.setVisibility(8);
                binding.quickFlowStatusContainer.setVisibility(0);
                binding.quickFlowUnavailableIcon.setVisibility(0);
                binding.quickFlowUnavailableIcon.setText(getThemer().getPeptasiaIcon(MerlinIconType.JoinVirtualQueueQuickFlowErrorIcon));
                binding.quickFlowStatusText.setText(getThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowUnavailableText));
            } else if (Intrinsics.areEqual(v3Queue.isJoined(), bool)) {
                binding.joinQueueButton.setVisibility(8);
            }
        }
        if (item.getShouldHideBottomDivider()) {
            binding.experienceDividerBottom.setVisibility(8);
        }
    }
}
