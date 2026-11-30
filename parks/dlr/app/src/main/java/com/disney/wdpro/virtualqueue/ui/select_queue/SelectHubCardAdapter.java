package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.content.Context;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectHubActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.databinding.VqSelectHubItemBinding;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\"#!B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewItem;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewHolder;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewItem;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "Landroid/content/Context;", "Companion", "SelectHubCardViewItem", "SelectHubCardViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectHubCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectHubCardAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class SelectHubCardAdapter implements com.disney.wdpro.commons.adapter.c<SelectHubCardViewHolder, SelectHubCardViewItem> {
    public static final int VIEW_TYPE = 13004;

    @NotNull
    private final SelectHubActions actions;

    @NotNull
    private final Context context;

    @NotNull
    private final FacilityUtils facilityUtils;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final VirtualQueueAnalytics vqAnalytics;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectHubItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqSelectHubItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqSelectHubItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectHubCardViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqSelectHubItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectHubCardViewHolder(@NotNull VqSelectHubItemBinding vqSelectHubItemBinding) {
            Intrinsics.checkNotNullParameter(vqSelectHubItemBinding, "binding");
            ConstraintLayout root = vqSelectHubItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqSelectHubItemBinding;
        }

        @NotNull
        public final VqSelectHubItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubCardAdapter$SelectHubCardViewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "hub", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/Hub;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "getHub", "()Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectHubCardViewItem implements g {
        public static final int $stable = 8;

        @NotNull
        private final Hub hub;

        public SelectHubCardViewItem(@NotNull Hub hub) {
            Intrinsics.checkNotNullParameter(hub, "hub");
            this.hub = hub;
        }

        @NotNull
        public final Hub getHub() {
            return this.hub;
        }

        public int getViewType() {
            return 13004;
        }
    }

    public SelectHubCardAdapter(@NotNull SelectHubActions selectHubActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull PicassoUtils picassoUtils, @NotNull FacilityUtils facilityUtils, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(selectHubActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "vqAnalytics");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        this.actions = selectHubActions;
        this.vqThemer = virtualQueueThemer;
        this.vqAnalytics = virtualQueueAnalytics;
        this.picassoUtils = picassoUtils;
        this.facilityUtils = facilityUtils;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$3(SelectHubCardAdapter selectHubCardAdapter, Hub hub, String str) {
        selectHubCardAdapter.actions.showHubQueues(hub);
        selectHubCardAdapter.vqAnalytics.trackSelectHubAction(hub, str);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SelectHubCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqSelectHubItemBinding vqSelectHubItemBindingInflate = VqSelectHubItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqSelectHubItemBindingInflate, "inflate(...)");
        return new SelectHubCardViewHolder(vqSelectHubItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull SelectHubCardViewHolder holder, @NotNull SelectHubCardViewItem item) throws NoWhenBranchMatchedException {
        String string$default;
        int i;
        Object obj;
        String listImageUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final Hub hub = item.getHub();
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        VQImageUrlType vQImageUrlType = VQImageUrlType.HubThumbUrlData;
        String contentId = hub.getContentId();
        if (contentId == null) {
            contentId = "";
        }
        String imageUrl = virtualQueueThemer.getImageUrl(vQImageUrlType, contentId);
        Facility facility = this.facilityUtils.getFacility(hub.getExternalDefinitionId());
        String str = (facility == null || (listImageUrl = facility.getListImageUrl()) == null) ? "" : listImageUrl;
        VirtualQueueThemer virtualQueueThemer2 = this.vqThemer;
        VQIconType vQIconType = VQIconType.SelectQueueThumbIcon;
        String contentId2 = hub.getContentId();
        if (contentId2 == null) {
            contentId2 = "";
        }
        Spanned peptasiaIcon = virtualQueueThemer2.getPeptasiaIcon(vQIconType, contentId2);
        VqSelectHubItemBinding binding = holder.getBinding();
        binding.hubName.setText(hub.getName());
        String description = hub.getDescription();
        if (description != null && description.length() != 0) {
            string$default = hub.getDescription();
        } else {
            VirtualQueueThemer virtualQueueThemer3 = this.vqThemer;
            VQStringType vQStringType = VQStringType.HubDescription;
            String contentId3 = hub.getContentId();
            string$default = VirtualQueueThemer.getString$default(virtualQueueThemer3, vQStringType, contentId3 == null ? "" : contentId3, false, 4, null);
        }
        VqSelectHubItemBinding vqSelectHubItemBinding = string$default.length() == 0 ? binding : null;
        if (vqSelectHubItemBinding != null) {
            vqSelectHubItemBinding.hubDescription.setVisibility(8);
        } else {
            binding.hubDescription.setVisibility(0);
            binding.hubDescription.setText(string$default);
            Unit unit = Unit.INSTANCE;
        }
        VirtualQueueThemer virtualQueueThemer4 = this.vqThemer;
        VQStringType vQStringType2 = VQStringType.HubSubPark;
        String contentId4 = hub.getContentId();
        final String string$default2 = VirtualQueueThemer.getString$default(virtualQueueThemer4, vQStringType2, contentId4 == null ? "" : contentId4, false, 4, null);
        if (!StringsKt.isBlank(string$default2)) {
            binding.locatedAtLabel.setVisibility(0);
            TextView textView = binding.locatedAtLabel;
            VirtualQueueThemer virtualQueueThemer5 = this.vqThemer;
            VQStringType vQStringType3 = VQStringType.HubLocatedAt;
            String contentId5 = hub.getContentId();
            textView.setText(VirtualQueueThemer.getString$default(virtualQueueThemer5, vQStringType3, contentId5 == null ? "" : contentId5, false, 4, null));
            binding.locatedAtLabelValue.setVisibility(0);
            binding.locatedAtLabelValue.setText(string$default2);
        } else {
            binding.locatedAtLabel.setVisibility(8);
            binding.locatedAtLabelValue.setVisibility(8);
        }
        if (imageUrl.length() > 0) {
            PicassoUtils picassoUtils = this.picassoUtils;
            ImageView imageView = binding.hubImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "hubImage");
            PicassoUtils.loadImage$default(picassoUtils, imageUrl, imageView, new PicassoUtils.CircleTransform(), binding.hubImagePlaceHolder, null, 16, null);
            binding.hubImage.setVisibility(0);
            binding.hubIcon.setVisibility(8);
            i = 0;
            obj = null;
        } else {
            i = 0;
            if (str.length() > 0) {
                PicassoUtils picassoUtils2 = this.picassoUtils;
                ImageView imageView2 = binding.hubImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "hubImage");
                obj = null;
                PicassoUtils.loadImage$default(picassoUtils2, str, imageView2, new PicassoUtils.CircleTransform(), binding.hubImagePlaceHolder, null, 16, null);
                binding.hubImage.setVisibility(0);
                binding.hubIcon.setVisibility(8);
            } else {
                obj = null;
                if (peptasiaIcon.length() > 0) {
                    binding.hubIcon.setText(peptasiaIcon);
                    binding.hubImage.setVisibility(8);
                    binding.hubIcon.setVisibility(0);
                }
            }
        }
        Button button = binding.joinButton;
        VirtualQueueThemer virtualQueueThemer6 = this.vqThemer;
        VQStringType vQStringType4 = VQStringType.HubMainCta;
        String contentId6 = hub.getContentId();
        button.setText(VirtualQueueThemer.getString$default(virtualQueueThemer6, vQStringType4, contentId6 == null ? "" : contentId6, false, 4, null));
        Button button2 = binding.joinButton;
        Intrinsics.checkNotNullExpressionValue(button2, "joinButton");
        CommonExtensionsKt.setOnDebouncedClickListener$default(button2, i, new Function0() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.a
            public final Object invoke() {
                return SelectHubCardAdapter.onBindViewHolder$lambda$0$3(this.a, hub, string$default2);
            }
        }, 1, obj);
    }
}
