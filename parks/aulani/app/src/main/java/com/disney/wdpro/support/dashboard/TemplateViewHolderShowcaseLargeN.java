package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003#$%B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0002J\u0016\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \f*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \f*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \f*\u0004\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "pool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "actionsView", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "kotlin.jvm.PlatformType", "adapter", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemAdapter;", "currentPosition", "", "getCurrentPosition", "()I", "item", "progress", "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView;", "rclrItems", "Landroidx/recyclerview/widget/RecyclerView;", "snapper", "Landroidx/recyclerview/widget/PagerSnapHelper;", "txvwTitle", "Landroid/widget/TextView;", "bind", "", "cardViewItem", "getCurrentPos", "onItemSelected", "position", "itemsCount", "ShowcaseItemAdapter", "ShowcaseItemViewHolder", "SmoothLinearLayoutManager", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderShowcaseLargeN extends ViewHolder<ShowcaseLargeNCardViewItem> {
    private final ActionHandler actionHandler;
    private final ActionsView actionsView;
    private final ShowcaseItemAdapter adapter;
    private ShowcaseLargeNCardViewItem item;
    private final CheckpointProgressView progress;
    private final RecyclerView rclrItems;
    private final PagerSnapHelper snapper;
    private final TextView txvwTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseLargeN(RecyclerView.RecycledViewPool recycledViewPool, View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(recycledViewPool, "pool");
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.tmpshowcase_n_items);
        this.rclrItems = recyclerViewFindViewById;
        this.txvwTitle = (TextView) view.findViewById(R.id.tmpshowcase_n_txvw_title);
        this.actionsView = (ActionsView) view.findViewById(R.id.tmpshowcase_n_vw_actions);
        CheckpointProgressView checkpointProgressView = (CheckpointProgressView) view.findViewById(R.id.tmpshowcase_n_progress);
        this.progress = checkpointProgressView;
        recyclerViewFindViewById.setRecycledViewPool(recycledViewPool);
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        pagerSnapHelper.attachToRecyclerView(recyclerViewFindViewById);
        this.snapper = pagerSnapHelper;
        ShowcaseItemAdapter showcaseItemAdapter = new ShowcaseItemAdapter();
        this.adapter = showcaseItemAdapter;
        recyclerViewFindViewById.setAdapter(showcaseItemAdapter);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        recyclerViewFindViewById.setLayoutManager(new SmoothLinearLayoutManager(context, 0, false));
        checkpointProgressView.setListener(new CheckpointProgressView.CheckpointListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.2
            @Override // com.disney.wdpro.support.dashboard.CheckpointProgressView.CheckpointListener
            public void onReached(int position) {
                TemplateViewHolderShowcaseLargeN.this.rclrItems.smoothScrollToPosition(TemplateViewHolderShowcaseLargeN.this.getCurrentPosition() + 1);
            }
        });
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.3
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Map<String, String> swipeAnalytics;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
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

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "orientation", "", "reverseLayout", "", "(Landroid/content/Context;IZ)V", "millisecondsPreInch", "", "smoothScrollToPosition", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "position", "SmoothScroller", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SmoothLinearLayoutManager extends LinearLayoutManager {
        private final float millisecondsPreInch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(Context context) {
            super(context, 1, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 130.0f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(Context context, int i, boolean z) {
            super(context, i, z);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 130.0f;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "recyclerView.context");
            SmoothScroller smoothScroller = new SmoothScroller(this, context);
            smoothScroller.setTargetPosition(position);
            startSmoothScroll((RecyclerView.SmoothScroller) smoothScroller);
        }

        /* JADX INFO: compiled from: CardAdapter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager$SmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "context", "Landroid/content/Context;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$SmoothLinearLayoutManager;Landroid/content/Context;)V", "calculateSpeedPerPixel", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "computeScrollVectorForPosition", "Landroid/graphics/PointF;", "targetPosition", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        private final class SmoothScroller extends LinearSmoothScroller {
            final /* synthetic */ SmoothLinearLayoutManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SmoothScroller(SmoothLinearLayoutManager smoothLinearLayoutManager, Context context) {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0 = smoothLinearLayoutManager;
            }

            public PointF computeScrollVectorForPosition(int targetPosition) {
                return this.this$0.computeScrollVectorForPosition(targetPosition);
            }

            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return this.this$0.millisecondsPreInch / displayMetrics.densityDpi;
            }
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u001c\u0010\u0012\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0014\u0010\u0016\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u0003H\u0016J\u0014\u0010\u0017\u001a\u00020\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;)V", "list", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "getItemCount", "", "getItemViewType", "position", "getRealItem", "realPosition", "getRealItemCount", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewRecycled", "submitList", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ShowcaseItemAdapter extends RecyclerView.Adapter<ShowcaseItemViewHolder> {
        private List<ShowcaseItem> list = CollectionsKt.emptyList();

        public int getItemCount() {
            return Integer.MAX_VALUE;
        }

        public ShowcaseItemAdapter() {
        }

        public final void submitList(List<ShowcaseItem> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            notifyDataSetChanged();
        }

        public int getItemViewType(int position) {
            return CardItem.Template.values().length;
        }

        public final int getRealItemCount() {
            return this.list.size();
        }

        public final ShowcaseItem getRealItem(int realPosition) {
            if (!this.list.isEmpty() && realPosition < getRealItemCount()) {
                return this.list.get(realPosition);
            }
            return null;
        }

        public ShowcaseItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            TemplateViewHolderShowcaseLargeN templateViewHolderShowcaseLargeN = TemplateViewHolderShowcaseLargeN.this;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.showcase_n_image, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…e_n_image, parent, false)");
            return new ShowcaseItemViewHolder(templateViewHolderShowcaseLargeN, viewInflate);
        }

        public void onBindViewHolder(ShowcaseItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<ShowcaseItem> list = this.list;
            holder.bind(list.get(position % list.size()));
        }

        public void onViewRecycled(ShowcaseItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewRecycled(holder);
            holder.clearLottieAnimationOnViewRecycled();
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN$ShowcaseItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseLargeN;Landroid/view/View;)V", "image", "Lcom/airbnb/lottie/LottieAnimationView;", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "bind", "", "clearLottieAnimationOnViewRecycled", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ShowcaseItemViewHolder extends RecyclerView.ViewHolder {
        private final LottieAnimationView image;
        private ShowcaseItem item;
        final /* synthetic */ TemplateViewHolderShowcaseLargeN this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowcaseItemViewHolder(final TemplateViewHolderShowcaseLargeN templateViewHolderShowcaseLargeN, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderShowcaseLargeN;
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.image);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "itemView.image");
            this.image = lottieAnimationViewFindViewById;
            lottieAnimationViewFindViewById.setClipToOutline(true);
            lottieAnimationViewFindViewById.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderShowcaseLargeN.ShowcaseItemViewHolder.1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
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

        public final void bind(ShowcaseItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            Context context = this.image.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "image.context");
            ImageUtils.loadImage$default(context, this.image, item.getImageDefinition(), Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, (ImageCallback) null, false, 112, (Object) null);
        }

        public final void clearLottieAnimationOnViewRecycled() {
            this.image.cancelAnimation();
            LottieDrawable drawable = this.image.getDrawable();
            if (drawable == null || !(drawable instanceof LottieDrawable)) {
                return;
            }
            drawable.clearComposition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentPosition() {
        return getCurrentPos();
    }

    private final int getCurrentPos() {
        View viewFindSnapView;
        RecyclerView.LayoutManager layoutManager = this.rclrItems.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = this.snapper.findSnapView(layoutManager)) == null) {
            return 0;
        }
        return this.rclrItems.getChildViewHolder(viewFindSnapView).getAdapterPosition();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(ShowcaseLargeNCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        this.item = cardViewItem;
        int size = cardViewItem.getCardItem().getItems().size();
        this.progress.setCheckpoints(size, false);
        this.progress.setCheckpoint(cardViewItem.getSelected(), false);
        this.adapter.submitList(cardViewItem.getCardItem().getItems());
        this.rclrItems.scrollToPosition((10000000 * size) + cardViewItem.getSelected());
        onItemSelected(cardViewItem.getSelected(), size);
    }

    public final void onItemSelected(int position, int itemsCount) {
        ShowcaseItem realItem = this.adapter.getRealItem(position);
        if (realItem != null) {
            this.txvwTitle.setText(realItem.getTitle().getText());
            this.actionsView.setActions(realItem.getPrimaryCta(), realItem.getSecondaryCta(), this.actionHandler, CommonExtensionsKt.isDeeplinkSame(realItem.getPrimaryCta(), realItem.getModuleCta()), CommonExtensionsKt.isDeeplinkSame(realItem.getSecondaryCta(), realItem.getModuleCta()));
            String string = this.txvwTitle.getContext().getResources().getString(R.string.accessibility_dashboard_feature_happenings_adjustable, realItem.getTitle().getText(), Integer.valueOf(position + 1), Integer.valueOf(itemsCount));
            Intrinsics.checkNotNullExpressionValue(string, "txvwTitle.context.resour…              itemsCount)");
            this.txvwTitle.setContentDescription(string);
        }
    }
}
