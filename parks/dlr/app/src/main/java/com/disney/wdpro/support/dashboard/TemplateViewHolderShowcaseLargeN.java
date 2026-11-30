package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.r;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-./B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0018\u0010\u0018\u001a\u00060\u0017R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\r¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "Landroidx/recyclerview/widget/RecyclerView$w;", "pool", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$w;Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "getCurrentPos", "()I", "cardViewItem", "", "bind", "(Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;)V", "position", "itemsCount", "onItemSelected", "(II)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemAdapter;", "adapter", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "rclrItems", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "txvwTitle", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "actionsView", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView;", "progress", "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView;", "Landroidx/recyclerview/widget/v;", "snapper", "Landroidx/recyclerview/widget/v;", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "getCurrentPosition", "currentPosition", "SmoothLinearLayoutManager", "ShowcaseItemAdapter", "ShowcaseItemViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n1#2:2121\n*E\n"})
public final class TemplateViewHolderShowcaseLargeN extends ViewHolder<ShowcaseLargeNCardViewItem> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ActionsView actionsView;

    @NotNull
    private final ShowcaseItemAdapter adapter;

    @Nullable
    private ShowcaseLargeNCardViewItem item;

    @NotNull
    private final CheckpointProgressView progress;

    @NotNull
    private final RecyclerView rclrItems;

    @NotNull
    private final v snapper;

    @NotNull
    private final TextView txvwTitle;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J#\u0010\u0019\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;)V", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "list", "", "submitList", "(Ljava/util/List;)V", "", "position", "getItemViewType", "(I)I", "getRealItemCount", "()I", "realPosition", "getRealItem", "(I)Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;I)V", "onViewRecycled", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;)V", "Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ShowcaseItemAdapter extends RecyclerView.h<ShowcaseItemViewHolder> {

        @NotNull
        private List<ShowcaseItem> list = CollectionsKt.emptyList();

        public ShowcaseItemAdapter() {
        }

        public int getItemCount() {
            return Integer.MAX_VALUE;
        }

        public int getItemViewType(int position) {
            return CardItem.Template.values().length;
        }

        @Nullable
        public final ShowcaseItem getRealItem(int realPosition) {
            if (this.list.isEmpty() || realPosition >= getRealItemCount()) {
                return null;
            }
            return this.list.get(realPosition);
        }

        public final int getRealItemCount() {
            return this.list.size();
        }

        public final void submitList(@NotNull List<ShowcaseItem> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            notifyDataSetChanged();
        }

        public void onBindViewHolder(@NotNull ShowcaseItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<ShowcaseItem> list = this.list;
            holder.bind(list.get(position % list.size()));
        }

        @NotNull
        public ShowcaseItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            TemplateViewHolderShowcaseLargeN templateViewHolderShowcaseLargeN = TemplateViewHolderShowcaseLargeN.this;
            View viewInflate = layoutInflaterFrom.inflate(h70.i.showcase_n_image, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ShowcaseItemViewHolder(templateViewHolderShowcaseLargeN, viewInflate);
        }

        public void onViewRecycled(@NotNull ShowcaseItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewRecycled(holder);
            holder.clearLottieAnimationOnViewRecycled();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "item", "", "bind", "(Lcom/disney/wdpro/support/dashboard/ShowcaseItem;)V", "clearLottieAnimationOnViewRecycled", "()V", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "Lcom/airbnb/lottie/LottieAnimationView;", "image", "Lcom/airbnb/lottie/LottieAnimationView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ShowcaseItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LottieAnimationView image;
        private ShowcaseItem item;
        final /* synthetic */ TemplateViewHolderShowcaseLargeN this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowcaseItemViewHolder(@NotNull final TemplateViewHolderShowcaseLargeN templateViewHolderShowcaseLargeN, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderShowcaseLargeN;
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.image);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
            LottieAnimationView lottieAnimationView = lottieAnimationViewFindViewById;
            this.image = lottieAnimationView;
            lottieAnimationView.setClipToOutline(true);
            lottieAnimationView.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.ShowcaseItemViewHolder.1
                @Override // com.disney.wdpro.support.views.n
                public void onDebouncedClick(View v) {
                    ShowcaseItem showcaseItem = ShowcaseItemViewHolder.this.item;
                    if (showcaseItem == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("item");
                        showcaseItem = null;
                    }
                    CTA moduleCta = showcaseItem.getModuleCta();
                    if (moduleCta != null) {
                        templateViewHolderShowcaseLargeN.actionHandler.handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                }
            });
        }

        public final void bind(@NotNull ShowcaseItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            Context context = this.image.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            r.j(context, this.image, item.getImageDefinition(), Integer.valueOf(h70.e.card_placeholder), null, null, false, 112, null);
        }

        public final void clearLottieAnimationOnViewRecycled() {
            this.image.l();
            com.airbnb.lottie.p drawable = this.image.getDrawable();
            if (drawable == null || !(drawable instanceof com.airbnb.lottie.p)) {
                return;
            }
            drawable.x();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseLargeN(@NotNull RecyclerView.w wVar, @NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(wVar, "pool");
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.tmpshowcase_n_items);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.rclrItems = recyclerView;
        View viewFindViewById = view.findViewById(h70.g.tmpshowcase_n_txvw_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.txvwTitle = (TextView) viewFindViewById;
        Object objFindViewById = view.findViewById(h70.g.tmpshowcase_n_vw_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.actionsView = (ActionsView) objFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.tmpshowcase_n_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CheckpointProgressView checkpointProgressView = (CheckpointProgressView) viewFindViewById2;
        this.progress = checkpointProgressView;
        recyclerView.setRecycledViewPool(wVar);
        v vVar = new v();
        vVar.attachToRecyclerView(recyclerView);
        this.snapper = vVar;
        ShowcaseItemAdapter showcaseItemAdapter = new ShowcaseItemAdapter();
        this.adapter = showcaseItemAdapter;
        recyclerView.setAdapter(showcaseItemAdapter);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new SmoothLinearLayoutManager(context, 0, false));
        checkpointProgressView.setListener(new CheckpointProgressView.CheckpointListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.2
            @Override // com.disney.wdpro.support.dashboard.CheckpointProgressView.CheckpointListener
            public void onReached(int position) {
                TemplateViewHolderShowcaseLargeN.this.rclrItems.smoothScrollToPosition(TemplateViewHolderShowcaseLargeN.this.getCurrentPosition() + 1);
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.3
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Map<String, String> swipeAnalytics;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 0) {
                    ShowcaseLargeNCardViewItem showcaseLargeNCardViewItem = TemplateViewHolderShowcaseLargeN.this.item;
                    if (showcaseLargeNCardViewItem != null) {
                        TemplateViewHolderShowcaseLargeN templateViewHolderShowcaseLargeN = TemplateViewHolderShowcaseLargeN.this;
                        if (templateViewHolderShowcaseLargeN.getCurrentPosition() != -1) {
                            showcaseLargeNCardViewItem.setSelected(templateViewHolderShowcaseLargeN.getCurrentPosition() % templateViewHolderShowcaseLargeN.adapter.getRealItemCount());
                            templateViewHolderShowcaseLargeN.onItemSelected(showcaseLargeNCardViewItem.getSelected(), showcaseLargeNCardViewItem.getCardItem().getItems().size());
                            if (templateViewHolderShowcaseLargeN.progress.getCheckpoint() != showcaseLargeNCardViewItem.getSelected()) {
                                templateViewHolderShowcaseLargeN.progress.setCheckpoint(showcaseLargeNCardViewItem.getSelected(), false);
                            }
                        }
                    }
                    TemplateViewHolderShowcaseLargeN.this.progress.resume();
                    return;
                }
                if (newState != 1) {
                    TemplateViewHolderShowcaseLargeN.this.progress.pause();
                    return;
                }
                if (TemplateViewHolderShowcaseLargeN.this.getCurrentPosition() != -1) {
                    ShowcaseItem realItem = TemplateViewHolderShowcaseLargeN.this.adapter.getRealItem(TemplateViewHolderShowcaseLargeN.this.getCurrentPosition() % TemplateViewHolderShowcaseLargeN.this.adapter.getRealItemCount());
                    if (realItem != null && (swipeAnalytics = realItem.getSwipeAnalytics()) != null) {
                        TemplateViewHolderShowcaseLargeN.this.actionHandler.handleAction(new Action.AnalyticsAction(false, 1, null), swipeAnalytics);
                    }
                    TemplateViewHolderShowcaseLargeN.this.progress.pause();
                }
            }
        });
    }

    private final int getCurrentPos() {
        View viewFindSnapView;
        RecyclerView.q layoutManager = this.rclrItems.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = this.snapper.findSnapView(layoutManager)) == null) {
            return 0;
        }
        return this.rclrItems.getChildViewHolder(viewFindSnapView).getAdapterPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentPosition() {
        return getCurrentPos();
    }

    public final void onItemSelected(int position, int itemsCount) {
        ShowcaseItem realItem = this.adapter.getRealItem(position);
        if (realItem != null) {
            this.txvwTitle.setText(realItem.getTitle().getText());
            this.actionsView.setActions(realItem.getPrimaryCta(), realItem.getSecondaryCta(), this.actionHandler, com.disney.wdpro.support.extensions.a.a(realItem.getPrimaryCta(), realItem.getModuleCta()), com.disney.wdpro.support.extensions.a.a(realItem.getSecondaryCta(), realItem.getModuleCta()));
            String string = this.txvwTitle.getContext().getResources().getString(h70.l.accessibility_dashboard_feature_happenings_adjustable);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.txvwTitle.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{realItem.getTitle().getText(), Integer.valueOf(position + 1), Integer.valueOf(itemsCount)}));
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "orientation", "", "reverseLayout", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "position", "", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;I)V", "", "millisecondsPreInch", "F", "SmoothScroller", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SmoothLinearLayoutManager extends LinearLayoutManager {
        public static final int $stable = 8;
        private final float millisecondsPreInch;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager$SmoothScroller;", "Landroidx/recyclerview/widget/p;", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager;Landroid/content/Context;)V", "", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "(I)Landroid/graphics/PointF;", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "calculateSpeedPerPixel", "(Landroid/util/DisplayMetrics;)F", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private final class SmoothScroller extends androidx.recyclerview.widget.p {
            final /* synthetic */ SmoothLinearLayoutManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SmoothScroller(@NotNull SmoothLinearLayoutManager smoothLinearLayoutManager, Context context) {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0 = smoothLinearLayoutManager;
            }

            protected float calculateSpeedPerPixel(@NotNull DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return this.this$0.millisecondsPreInch / displayMetrics.densityDpi;
            }

            @Nullable
            public PointF computeScrollVectorForPosition(int targetPosition) {
                return this.this$0.computeScrollVectorForPosition(targetPosition);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(@NotNull Context context) {
            super(context, 1, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 130.0f;
        }

        public void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @Nullable RecyclerView.c0 state, int position) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SmoothScroller smoothScroller = new SmoothScroller(this, context);
            smoothScroller.setTargetPosition(position);
            startSmoothScroll(smoothScroller);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(@NotNull Context context, int i, boolean z) {
            super(context, i, z);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 130.0f;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull ShowcaseLargeNCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.item = cardViewItem;
        int size = cardViewItem.getCardItem().getItems().size();
        this.progress.setCheckpoints(size, false);
        this.progress.setCheckpoint(cardViewItem.getSelected(), false);
        this.adapter.submitList(cardViewItem.getCardItem().getItems());
        this.rclrItems.scrollToPosition((10000000 * size) + cardViewItem.getSelected());
        onItemSelected(cardViewItem.getSelected(), size);
    }
}
