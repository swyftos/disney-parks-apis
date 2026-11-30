package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0001+\u0018\u0000 D2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\bCDEFGHIJB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u00100\u001a\u00020'2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u00102\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001fH\u0002J6\u00103\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u0001042\u0006\u00106\u001a\u000207H\u0002J\u0014\u00108\u001a\u00020'2\n\u00101\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\b\u00109\u001a\u00020'H\u0016J\u0012\u0010:\u001a\u00020'2\b\b\u0002\u0010;\u001a\u00020<H\u0002J\u0014\u0010=\u001a\u00020'2\n\u0010>\u001a\u00060?R\u00020\u0000H\u0002J\u0010\u0010@\u001a\u00020'2\u0006\u0010A\u001a\u00020\u000fH\u0002J\b\u0010B\u001a\u00020'H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0018\u00010\u0014R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00060\u0018R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0018\u00010\u001aR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "multiItemResId", "", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;I)V", "actionsVw", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "allVisibleItems", "", "Landroid/widget/ImageView;", "carouselHelper", "Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "carouselVerticalPadding", "dynamicOffsetDecorator", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$DynamicOffsetDecorator;", "gifAnimator", "Lcom/disney/wdpro/support/dashboard/LinearGifAnimator;", "itemAdapter", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemAdapter;", "itemDecoration", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemDecorator;", "itemListSize", "itemListVw", "Landroidx/recyclerview/widget/RecyclerView;", "navigationItemDimens", "Lkotlin/Pair;", "getNavigationItemDimens", "()Lkotlin/Pair;", "navigationItemDimens$delegate", "Lkotlin/Lazy;", "pendingAnimations", "Ljava/util/Hashtable;", "Lkotlin/Function0;", "", "roundedCornerRadius", "", "snapPositionChangeListener", "com/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$snapPositionChangeListener$1", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$snapPositionChangeListener$1;", "subtitleVw", "Landroid/widget/TextView;", "titleVw", "bind", "cardViewItem", "computeNavigationItemDimens", "getVisibilityData", "Lkotlin/Triple;", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "onViewAttached", "onViewDetached", "onViewUpdated", "isLogSwipeAnalytics", "", "recycleView", "holder", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "resetView", "imgView", "resetViews", "CarouselItemViewHolder", "Companion", "DynamicOffsetDecorator", "ItemAdapter", "ItemDecorator", "ItemViewHolder", "NavigationItemViewHolder", "VideoItemViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderMultiCard extends ViewHolder<CardViewItem<MultiCardItemBase>> {
    private static final TemplateViewHolderMultiCard$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new DiffUtil.ItemCallback<ShowcaseItem>() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$Companion$DIFF_CALLBACK$1
        public boolean areItemsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areContentsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };
    public static final int HUB_NAVIGATION_ITEM_COUNT = 4;
    private static final String SCREEN_VARIANT = "screen.variant";
    private final ActionHandler actionHandler;
    private ActionsView actionsVw;
    private List<? extends ImageView> allVisibleItems;
    private final HubCarouselHelper carouselHelper;
    private final int carouselVerticalPadding;
    private DynamicOffsetDecorator dynamicOffsetDecorator;
    private final LinearGifAnimator gifAnimator;
    private final ItemAdapter itemAdapter;
    private ItemDecorator itemDecoration;
    private int itemListSize;
    private final RecyclerView itemListVw;
    private final int multiItemResId;

    /* JADX INFO: renamed from: navigationItemDimens$delegate, reason: from kotlin metadata */
    private final Lazy navigationItemDimens;
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;
    private final float roundedCornerRadius;
    private final TemplateViewHolderMultiCard$snapPositionChangeListener$1 snapPositionChangeListener;
    private TextView subtitleVw;
    private TextView titleVw;

    public /* synthetic */ TemplateViewHolderMultiCard(View view, ActionHandler actionHandler, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, actionHandler, (i2 & 4) != 0 ? R.layout.showcase_n_multicard_item_thumb : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$snapPositionChangeListener$1] */
    public TemplateViewHolderMultiCard(View view, ActionHandler actionHandler, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.multiItemResId = i;
        this.navigationItemDimens = LazyKt.lazy(new Function0<Pair<? extends Integer, ? extends Integer>>() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$navigationItemDimens$2
            {
                super(0);
            }

            public final Pair<Integer, Integer> invoke() {
                return this.this$0.computeNavigationItemDimens();
            }
        });
        Hashtable<ImageView, Function0<Unit>> hashtable = new Hashtable<>();
        this.pendingAnimations = hashtable;
        this.gifAnimator = new LinearGifAnimator(hashtable);
        RecyclerView.Adapter itemAdapter = new ItemAdapter();
        this.itemAdapter = itemAdapter;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.tmp_item_lst);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "itemView.findViewById(R.id.tmp_item_lst)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.itemListVw = recyclerView;
        this.titleVw = (TextView) view.findViewById(R.id.tmp_txvw_title);
        this.subtitleVw = (TextView) view.findViewById(R.id.tmp_txvw_subtitle);
        this.actionsVw = (ActionsView) view.findViewById(R.id.tmpshowcase_n_vw_actions);
        this.carouselVerticalPadding = view.getResources().getDimensionPixelSize(R.dimen.margin_xsmall) * 2;
        HubCarouselHelper.Companion companion = HubCarouselHelper.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        this.carouselHelper = companion.getInstance(context);
        this.roundedCornerRadius = view.getResources().getDimension(R.dimen.dashboard_image_view_round);
        ?? r1 = new OnSnapPositionChangeListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$snapPositionChangeListener$1
            @Override // com.disney.wdpro.support.dashboard.OnSnapPositionChangeListener
            public void onSnapPositionChanged(int position) {
                this.this$0.onViewUpdated(true);
            }
        };
        this.snapPositionChangeListener = r1;
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        FirstItemSnapHelper firstItemSnapHelper = new FirstItemSnapHelper();
        firstItemSnapHelper.attachToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new SnapScrollListener((OnSnapPositionChangeListener) r1, firstItemSnapHelper));
        if (i == R.layout.showcase_n_multicard_navigation_item) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
            DynamicOffsetDecorator dynamicOffsetDecorator = new DynamicOffsetDecorator(this, context2, R.dimen.margin_normal, ((Number) getNavigationItemDimens().getSecond()).intValue());
            this.dynamicOffsetDecorator = dynamicOffsetDecorator;
            recyclerView.addItemDecoration(dynamicOffsetDecorator);
        } else {
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "itemView.context");
            ItemDecorator itemDecorator = new ItemDecorator(this, context3, R.dimen.margin_normal, R.dimen.margin_small);
            this.itemDecoration = itemDecorator;
            recyclerView.addItemDecoration(itemDecorator);
        }
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setAdapter(itemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> getNavigationItemDimens() {
        return (Pair) this.navigationItemDimens.getValue();
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$CarouselItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "imageWrapperVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "placeHolderVw", "Landroid/widget/TextView;", "subtitleVw", "textWrapperVw", "titleVw", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class CarouselItemViewHolder extends ItemViewHolder {
        private final ConstraintLayout imageWrapperVw;
        private final TextView placeHolderVw;
        private final TextView subtitleVw;
        private final ConstraintLayout textWrapperVw;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;
        private final TextView titleVw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselItemViewHolder(final TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.image_wrapper);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.findViewById(R.id.image_wrapper)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            this.imageWrapperVw = constraintLayout;
            View viewFindViewById = view.findViewById(R.id.place_holder_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.place_holder_vw)");
            this.placeHolderVw = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.title_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.title_vw)");
            TextView textView = (TextView) viewFindViewById2;
            this.titleVw = textView;
            View viewFindViewById3 = view.findViewById(R.id.subtitle_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.subtitle_vw)");
            TextView textView2 = (TextView) viewFindViewById3;
            this.subtitleVw = textView2;
            ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.text_wrapper);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "itemView.findViewById(R.id.text_wrapper)");
            ConstraintLayout constraintLayout2 = constraintLayoutFindViewById2;
            this.textWrapperVw = constraintLayout2;
            TextViewCompat.setLineHeight(textView, view.getResources().getDimensionPixelSize(R.dimen.hub_carousel_title_line_height));
            TextViewCompat.setLineHeight(textView2, view.getResources().getDimensionPixelSize(R.dimen.hub_carousel_subtitle_line_height));
            constraintLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$CarouselItemViewHolder$topRoundedCorners$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight() + ((int) templateViewHolderMultiCard.roundedCornerRadius), templateViewHolderMultiCard.roundedCornerRadius);
                }
            });
            constraintLayout.setClipToOutline(true);
            constraintLayout2.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$CarouselItemViewHolder$bottomRoundedCorners$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0 - ((int) templateViewHolderMultiCard.roundedCornerRadius), view2.getWidth(), view2.getHeight(), templateViewHolderMultiCard.roundedCornerRadius);
                }
            });
            constraintLayout2.setClipToOutline(true);
        }

        @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard.ItemViewHolder
        public void bind(ShowcaseItem item, int position) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, position);
            this.textWrapperVw.setBackgroundColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), item.getBackgroundColorHex(), R.color.default_img_placeholder_bg_color));
            ImageDefinition imageDefinition = item.getImageDefinition();
            TextView textView = this.placeHolderVw;
            String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            textView.setText(placeHolderPeptasia);
            this.placeHolderVw.setTextColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), R.color.default_img_placeholder_text_color));
            this.placeHolderVw.setBackgroundColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), R.color.default_img_placeholder_bg_color));
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
            ImageUtils.loadImage$default(context, getItemThumb(), imageDefinition, (Integer) null, (Drawable) null, (ImageCallback) null, false, 120, (Object) null);
            this.imageWrapperVw.setContentDescription(getItemThumb().getContext().getResources().getString(R.string.accessibility_hub_image, imageDefinition.getAccessibilityText()));
            Text title = item.getTitle();
            this.titleVw.setText(title.getText());
            this.titleVw.setTextColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), title.getTextColorHex(), R.color.black));
            AccessibilityUtil.setTextViewContentDescription(this.titleVw, title.getAccessibilityText(), (Boolean) true);
            TextView textView2 = this.subtitleVw;
            Text subtitle = item.getSubtitle();
            if (subtitle != null) {
                this.subtitleVw.setText(subtitle.getText());
                this.subtitleVw.setContentDescription(subtitle.getAccessibilityText());
                this.subtitleVw.setTextColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), subtitle.getTextColorHex(), R.color.black));
                iIntValue = ((Number) 0).intValue();
            } else {
                iIntValue = 8;
            }
            textView2.setVisibility(iIntValue);
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$NavigationItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "placeHolderVw", "Landroid/widget/TextView;", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class NavigationItemViewHolder extends ItemViewHolder {
        private final TextView placeHolderVw;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationItemViewHolder(TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            View viewFindViewById = view.findViewById(R.id.place_holder_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.place_holder_vw)");
            this.placeHolderVw = (TextView) viewFindViewById;
            view.getLayoutParams().width = ((Number) templateViewHolderMultiCard.getNavigationItemDimens().getFirst()).intValue();
            view.getLayoutParams().height = ((Number) templateViewHolderMultiCard.getNavigationItemDimens().getFirst()).intValue();
            view.setClipToOutline(true);
        }

        @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard.ItemViewHolder
        public void bind(ShowcaseItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, position);
            ImageDefinition imageDefinition = item.getImageDefinition();
            TextView textView = this.placeHolderVw;
            String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            textView.setText(placeHolderPeptasia);
            this.placeHolderVw.setTextColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), R.color.default_img_placeholder_text_color));
            this.placeHolderVw.setBackgroundColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), R.color.default_img_placeholder_bg_color));
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
            ImageUtils.loadImage$default(context, getItemThumb(), imageDefinition, (Integer) null, (Drawable) null, (ImageCallback) null, false, 120, (Object) null);
            getItemThumb().setVisibility(URLUtil.isValidUrl(imageDefinition.getImageRef()) ? 0 : 8);
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(getItemThumb().getContext().getResources().getString(R.string.accessibility_hub_button, imageDefinition.getAccessibilityText()));
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$VideoItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "playButton", "Landroid/widget/ImageView;", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class VideoItemViewHolder extends ItemViewHolder {
        private final ImageView playButton;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoItemViewHolder(final TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            this.playButton = (ImageView) view.findViewById(R.id.play_button);
            LottieAnimationView itemThumb = getItemThumb();
            itemThumb.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$VideoItemViewHolder$1$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), templateViewHolderMultiCard.roundedCornerRadius);
                }
            });
            itemThumb.setClipToOutline(true);
        }

        @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard.ItemViewHolder
        public void bind(ShowcaseItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, position);
            if (getItemThumb().getTag() == null) {
                getItemThumb().setTag(new DrawablePayload());
            }
            Object tag = getItemThumb().getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            DrawablePayload drawablePayload = (DrawablePayload) tag;
            drawablePayload.resetFields();
            drawablePayload.setHasGif(item.getImageDefinition().getImageRef() != null);
            loadImages(item.getImageDefinition());
            String accessibilityText = item.getTitle().getAccessibilityText();
            if (accessibilityText != null) {
                String string = getItemThumb().getContext().getResources().getString(R.string.accessibility_dashboard_muticard_item, accessibilityText, Integer.valueOf(position + 1), Integer.valueOf(this.this$0.itemListSize));
                Intrinsics.checkNotNullExpressionValue(string, "itemThumb.context.resour…            itemListSize)");
                ((RecyclerView.ViewHolder) this).itemView.setContentDescription(string);
            }
            ImageView imageView = this.playButton;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(item.isShowPlayButton() ? 0 : 8);
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b¦\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0004R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "firstGifFrameTarget", "Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "Landroid/graphics/Bitmap;", "getFirstGifFrameTarget", "()Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "setFirstGifFrameTarget", "(Lcom/disney/wdpro/support/dashboard/HybridImageTarget;)V", "gifTarget", "Landroid/graphics/drawable/Drawable;", "getGifTarget", "setGifTarget", "itemThumb", "Lcom/airbnb/lottie/LottieAnimationView;", "getItemThumb", "()Lcom/airbnb/lottie/LottieAnimationView;", "requestManager", "Lcom/bumptech/glide/RequestManager;", "getRequestManager", "()Lcom/bumptech/glide/RequestManager;", "staticImageTarget", "getStaticImageTarget", "setStaticImageTarget", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "loadImages", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public abstract class ItemViewHolder extends RecyclerView.ViewHolder {
        private HybridImageTarget<Bitmap> firstGifFrameTarget;
        private HybridImageTarget<Drawable> gifTarget;
        private final LottieAnimationView itemThumb;
        private final RequestManager requestManager;
        private HybridImageTarget<Drawable> staticImageTarget;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.multicard_item_thumb);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "itemView.findViewById(R.id.multicard_item_thumb)");
            LottieAnimationView lottieAnimationView = lottieAnimationViewFindViewById;
            this.itemThumb = lottieAnimationView;
            RequestManager requestManagerWith = Glide.with(view.getContext());
            Intrinsics.checkNotNullExpressionValue(requestManagerWith, "with(itemView.context)");
            this.requestManager = requestManagerWith;
            view.setTag(lottieAnimationView);
        }

        public final LottieAnimationView getItemThumb() {
            return this.itemThumb;
        }

        public final RequestManager getRequestManager() {
            return this.requestManager;
        }

        public final HybridImageTarget<Bitmap> getFirstGifFrameTarget() {
            return this.firstGifFrameTarget;
        }

        public final void setFirstGifFrameTarget(HybridImageTarget<Bitmap> hybridImageTarget) {
            this.firstGifFrameTarget = hybridImageTarget;
        }

        public final HybridImageTarget<Drawable> getGifTarget() {
            return this.gifTarget;
        }

        public final void setGifTarget(HybridImageTarget<Drawable> hybridImageTarget) {
            this.gifTarget = hybridImageTarget;
        }

        public final HybridImageTarget<Drawable> getStaticImageTarget() {
            return this.staticImageTarget;
        }

        public final void setStaticImageTarget(HybridImageTarget<Drawable> hybridImageTarget) {
            this.staticImageTarget = hybridImageTarget;
        }

        public void bind(final ShowcaseItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
            view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$ItemViewHolder$bind$1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View v) {
                    CTA moduleCta = item.getModuleCta();
                    if (moduleCta != null) {
                        templateViewHolderMultiCard.actionHandler.handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                }
            });
        }

        protected final void loadImages(ImageDefinition imageDefinition) {
            Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
            RequestManager requestManagerWith = Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext());
            Intrinsics.checkNotNullExpressionValue(requestManagerWith, "with(itemView.context)");
            String imageRef = imageDefinition.getImageRef();
            boolean z = true;
            if (imageRef != null) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
                this.firstGifFrameTarget = requestManagerWith.asBitmap().placeholder(R.drawable.card_placeholder).load(imageRef).into(new HybridImageTarget(this.itemThumb, ImageTargetType.GifFrame.INSTANCE, templateViewHolderMultiCard.pendingAnimations, true));
                this.gifTarget = requestManagerWith.load(imageRef).into(new HybridImageTarget(this.itemThumb, ImageTargetType.Gif.INSTANCE, templateViewHolderMultiCard.pendingAnimations, false, 8, null));
            }
            RequestBuilder requestBuilderPlaceholder = requestManagerWith.load(imageDefinition.getImageFallback()).placeholder(R.drawable.card_placeholder);
            ImageView imageView = this.itemThumb;
            ImageTargetType.StaticImage staticImage = ImageTargetType.StaticImage.INSTANCE;
            Hashtable hashtable = this.this$0.pendingAnimations;
            String imageRef2 = imageDefinition.getImageRef();
            if (imageRef2 != null && imageRef2.length() != 0) {
                z = false;
            }
            this.staticImageTarget = requestBuilderPlaceholder.into(new HybridImageTarget(imageView, staticImage, hashtable, z));
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\f\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0014\u0010\u0010\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0003R\u00020\u0004H\u0016J\u0014\u0010\u0011\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0003R\u00020\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;)V", "getItemAt", "position", "", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewDetachedFromWindow", "onViewRecycled", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ItemAdapter extends ListAdapter<ShowcaseItem, ItemViewHolder> {
        public ItemAdapter() {
            super(TemplateViewHolderMultiCard.DIFF_CALLBACK);
        }

        public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(TemplateViewHolderMultiCard.this.multiItemResId, parent, false);
            int i = TemplateViewHolderMultiCard.this.multiItemResId;
            if (i == R.layout.showcase_n_multicard_item_thumb) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard = TemplateViewHolderMultiCard.this;
                Intrinsics.checkNotNullExpressionValue(viewInflate, "itemView");
                return new VideoItemViewHolder(templateViewHolderMultiCard, viewInflate);
            }
            if (i == R.layout.showcase_n_multicard_carousel_thumb) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard2 = TemplateViewHolderMultiCard.this;
                Intrinsics.checkNotNullExpressionValue(viewInflate, "itemView");
                return new CarouselItemViewHolder(templateViewHolderMultiCard2, viewInflate);
            }
            if (i != R.layout.showcase_n_multicard_navigation_item) {
                throw new IllegalArgumentException("The multiItemResId is not supported");
            }
            TemplateViewHolderMultiCard templateViewHolderMultiCard3 = TemplateViewHolderMultiCard.this;
            Intrinsics.checkNotNullExpressionValue(viewInflate, "itemView");
            return new NavigationItemViewHolder(templateViewHolderMultiCard3, viewInflate);
        }

        public void onBindViewHolder(ItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
            holder.bind((ShowcaseItem) item, position);
        }

        public final ShowcaseItem getItemAt(int position) {
            Object item = super.getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "super.getItem(position)");
            return (ShowcaseItem) item;
        }

        public void onViewDetachedFromWindow(ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewDetachedFromWindow(holder);
            TemplateViewHolderMultiCard.this.resetView(holder.getItemThumb());
        }

        public void onViewRecycled(ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewRecycled(holder);
            TemplateViewHolderMultiCard.this.recycleView(holder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J \u0010(\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "edgeMargin", "", "internalMargin", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/content/Context;II)V", "blurRadius", "", "edgeMarginPx", "effectiveShadowColorPreAndroid9", "internalMarginPx", AppMeasurementSdk.ConditionalUserProperty.VALUE, "shadowColor", "getShadowColor", "()Ljava/lang/Integer;", "setShadowColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "shadowOpacity", "shadowPaint", "Landroid/graphics/Paint;", "shapeAppearanceModel", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "drawShadowForAndroidPieOnwards", "", "c", "Landroid/graphics/Canvas;", "vw", "Landroid/view/View;", "drawShadowForPreAndroidPie", "getItemOffsets", "outRect", "Landroid/graphics/Rect;", "view", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "onDraw", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    final class ItemDecorator extends RecyclerView.ItemDecoration {
        private final float blurRadius;
        private final Context context;
        private final int edgeMargin;
        private final int edgeMarginPx;
        private int effectiveShadowColorPreAndroid9;
        private final int internalMargin;
        private final int internalMarginPx;
        private Integer shadowColor;
        private final int shadowOpacity;
        private final Paint shadowPaint;
        private final ShapeAppearanceModel shapeAppearanceModel;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        public ItemDecorator(TemplateViewHolderMultiCard templateViewHolderMultiCard, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = templateViewHolderMultiCard;
            this.context = context;
            this.edgeMargin = i;
            this.internalMargin = i2;
            this.internalMarginPx = context.getResources().getDimensionPixelSize(i2);
            this.edgeMarginPx = context.getResources().getDimensionPixelSize(i);
            this.blurRadius = context.getResources().getDimension(R.dimen.multi_item_shadow_blur_radius);
            this.shadowPaint = new Paint(0);
            this.shadowOpacity = 51;
            ShapeAppearanceModel shapeAppearanceModelBuild = new ShapeAppearanceModel().toBuilder().setAllCorners(0, templateViewHolderMultiCard.roundedCornerRadius).build();
            Intrinsics.checkNotNullExpressionValue(shapeAppearanceModelBuild, "ShapeAppearanceModel().t…ndedCornerRadius).build()");
            this.shapeAppearanceModel = shapeAppearanceModelBuild;
            this.effectiveShadowColorPreAndroid9 = context.getResources().getColor(R.color.multi_item_default_shadow_color, context.getTheme());
        }

        public final Integer getShadowColor() {
            return this.shadowColor;
        }

        public final void setShadowColor(Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                this.shadowPaint.setShadowLayer(this.blurRadius, 0.0f, 0.0f, ColorUtils.setAlphaComponent(iIntValue, this.shadowOpacity));
                this.effectiveShadowColorPreAndroid9 = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(iIntValue, this.shadowOpacity), ColorUtils.setAlphaComponent(-1, this.shadowOpacity));
            }
            this.shadowColor = num;
        }

        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = this.edgeMarginPx;
                return;
            }
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
                outRect.left = this.internalMarginPx;
                outRect.right = this.edgeMarginPx;
            } else {
                outRect.left = this.internalMarginPx;
            }
        }

        public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.onDraw(c, parent, state);
            TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2 templateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2 = new TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2(this);
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            if (layoutManager != null) {
                int childCount = layoutManager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = layoutManager.getChildAt(i);
                    if (childAt != null) {
                        Intrinsics.checkNotNullExpressionValue(childAt, "it");
                        templateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2.invoke(c, childAt);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void drawShadowForAndroidPieOnwards(Canvas c, View vw) {
            TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
            c.drawRoundRect(new RectF(vw.getLeft(), vw.getTop(), vw.getRight(), vw.getBottom()), templateViewHolderMultiCard.roundedCornerRadius, templateViewHolderMultiCard.roundedCornerRadius, this.shadowPaint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void drawShadowForPreAndroidPie(Canvas c, View vw) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.shapeAppearanceModel);
            materialShapeDrawable.setShadowCompatibilityMode(2);
            materialShapeDrawable.setShadowColor(this.effectiveShadowColorPreAndroid9);
            materialShapeDrawable.setShadowRadius((int) this.blurRadius);
            vw.setBackground((Drawable) materialShapeDrawable);
        }
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$DynamicOffsetDecorator;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "edgeMargin", "", "internalMarginPx", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/content/Context;II)V", "edgeMarginPx", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class DynamicOffsetDecorator extends RecyclerView.ItemDecoration {
        private final int edgeMargin;
        private final int edgeMarginPx;
        private final int internalMarginPx;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        public DynamicOffsetDecorator(TemplateViewHolderMultiCard templateViewHolderMultiCard, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = templateViewHolderMultiCard;
            this.edgeMargin = i;
            this.internalMarginPx = i2;
            this.edgeMarginPx = context.getResources().getDimensionPixelSize(i);
        }

        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = this.edgeMarginPx;
                return;
            }
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
                outRect.left = this.internalMarginPx;
                outRect.right = this.edgeMarginPx;
            } else {
                outRect.left = this.internalMarginPx;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<MultiCardItemBase> cardViewItem) {
        Text title;
        String text;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        MultiCardItemBase multiCardItemBase = (MultiCardItemBase) cardViewItem.getCardItem();
        ItemDecorator itemDecorator = this.itemDecoration;
        if (itemDecorator != null) {
            itemDecorator.setShadowColor(Integer.valueOf(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), multiCardItemBase.getItemShadowColorHex(), R.color.multi_item_default_shadow_color)));
        }
        ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), multiCardItemBase.getBackgroundColorHex(), R.color.white));
        TextView textView = this.titleVw;
        if (textView != null) {
            Text title2 = multiCardItemBase.getTitle();
            textView.setText(title2 != null ? title2.getText() : null);
        }
        TextView textView2 = this.subtitleVw;
        if (textView2 != null) {
            Text subtitle = multiCardItemBase.getSubtitle();
            textView2.setText(subtitle != null ? subtitle.getText() : null);
        }
        Text title3 = multiCardItemBase.getTitle();
        if ((title3 != null ? title3.getText() : null) != null) {
            View view2 = (ConstraintLayout) view.findViewById(R.id.tmp_multicard_wrapper);
            String[] strArr = new String[2];
            title = multiCardItemBase.getTitle();
            if (title != null) {
                text = title.getText();
            } else {
                text = null;
            }
            strArr[0] = text;
            Text subtitle2 = multiCardItemBase.getSubtitle();
            strArr[1] = subtitle2 != null ? subtitle2.getText() : null;
            AccessibilityUtil.setCompositeViewContentDescription(view2, strArr);
        } else {
            Text subtitle3 = multiCardItemBase.getSubtitle();
            if ((subtitle3 != null ? subtitle3.getText() : null) != null) {
                View view3 = (ConstraintLayout) view.findViewById(R.id.tmp_multicard_wrapper);
                String[] strArr2 = new String[2];
                title = multiCardItemBase.getTitle();
                if (title != null) {
                    text = title.getText();
                } else {
                    text = null;
                }
                strArr2[0] = text;
                Text subtitle4 = multiCardItemBase.getSubtitle();
                strArr2[1] = subtitle4 != null ? subtitle4.getText() : null;
                AccessibilityUtil.setCompositeViewContentDescription(view3, strArr2);
            }
        }
        ActionsView actionsView = this.actionsVw;
        if (actionsView != null) {
            ActionsView.setActions$default(actionsView, multiCardItemBase.getPrimaryCta(), multiCardItemBase.getSecondaryCta(), this.actionHandler, false, false, 24, null);
        }
        if (this.multiItemResId == R.layout.showcase_n_multicard_carousel_thumb) {
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = this.carouselHelper.calculateItemHeight(multiCardItemBase.getItems()) + this.carouselVerticalPadding;
        }
        this.itemAdapter.submitList(multiCardItemBase.getItems());
        this.itemListSize = this.itemAdapter.getItemCount();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.onViewAttached(cardViewItem);
        onViewUpdated$default(this, false, 1, null);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewDetached() {
        super.onViewDetached();
        resetViews();
        this.pendingAnimations.clear();
    }

    static /* synthetic */ void onViewUpdated$default(TemplateViewHolderMultiCard templateViewHolderMultiCard, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        templateViewHolderMultiCard.onViewUpdated(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public final void onViewUpdated(final boolean isLogSwipeAnalytics) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.itemListVw.getLayoutManager();
        if (linearLayoutManager == null) {
            return;
        }
        Triple<List<ImageView>, List<ShowcaseItem>, List<ImageView>> visibilityData = getVisibilityData(linearLayoutManager);
        if (visibilityData != null) {
            this.allVisibleItems = (List) visibilityData.getThird();
            resetViews();
            this.pendingAnimations.clear();
            LinearGifAnimator linearGifAnimator = this.gifAnimator;
            Iterable iterable = (Iterable) visibilityData.getFirst();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Object tag = ((ImageView) next).getTag();
                DrawablePayload drawablePayload = tag instanceof DrawablePayload ? (DrawablePayload) tag : null;
                if (drawablePayload != null ? drawablePayload.getHasGif() : false) {
                    arrayList.add(next);
                }
            }
            linearGifAnimator.animate(arrayList);
            if (isLogSwipeAnalytics) {
                ActionHandler actionHandler = this.actionHandler;
                Action.AnalyticsAction analyticsAction = new Action.AnalyticsAction(false, 1, null);
                Map<String, String> swipeAnalytics = ((ShowcaseItem) ((List) visibilityData.getSecond()).get(0)).getSwipeAnalytics();
                actionHandler.handleAction(analyticsAction, swipeAnalytics != null ? MapsKt.plus(swipeAnalytics, MapsKt.mapOf(TuplesKt.to("screen.variant", String.valueOf(((List) visibilityData.getFirst()).size())))) : null);
                return;
            }
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.post(new Runnable() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TemplateViewHolderMultiCard.onViewUpdated$lambda$11(this.f$0, isLogSwipeAnalytics);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewUpdated$lambda$11(TemplateViewHolderMultiCard templateViewHolderMultiCard, boolean z) {
        Intrinsics.checkNotNullParameter(templateViewHolderMultiCard, "this$0");
        templateViewHolderMultiCard.onViewUpdated(z);
    }

    private final void resetViews() {
        List<? extends ImageView> list = this.allVisibleItems;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                resetView((ImageView) it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetView(ImageView imgView) {
        Object tag = imgView.getTag();
        if (tag instanceof DrawablePayload) {
            DrawablePayload drawablePayload = (DrawablePayload) tag;
            GifDrawable gifDrawable = drawablePayload.getGifDrawable();
            if (gifDrawable != null && gifDrawable.isRunning()) {
                gifDrawable.stop();
            }
            if (drawablePayload.getFirstFrame() != null) {
                imgView.setImageBitmap(drawablePayload.getFirstFrame());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recycleView(ItemViewHolder holder) {
        holder.getItemThumb().setImageDrawable((Drawable) null);
        Target firstGifFrameTarget = holder.getFirstGifFrameTarget();
        if (firstGifFrameTarget != null) {
            holder.getRequestManager().clear(firstGifFrameTarget);
        }
        Target gifTarget = holder.getGifTarget();
        if (gifTarget != null) {
            holder.getRequestManager().clear(gifTarget);
        }
        holder.getRequestManager().clear(holder.getStaticImageTarget());
    }

    private final Triple<List<ImageView>, List<ShowcaseItem>, List<ImageView>> getVisibilityData(LinearLayoutManager layoutManager) {
        View viewFindViewByPosition;
        View viewFindViewByPosition2;
        int iFindFirstCompletelyVisibleItemPosition = layoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition >= this.itemAdapter.getItemCount()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
            int i = iFindFirstCompletelyVisibleItemPosition;
            while (true) {
                View viewFindViewByPosition3 = layoutManager.findViewByPosition(i);
                if (viewFindViewByPosition3 != null) {
                    Object tag = viewFindViewByPosition3.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.widget.ImageView");
                    arrayList.add((ImageView) tag);
                }
                arrayList2.add(this.itemAdapter.getItemAt(i));
                if (i == iFindLastCompletelyVisibleItemPosition) {
                    break;
                }
                i++;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList);
        int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != iFindFirstCompletelyVisibleItemPosition && (viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
            Object tag2 = viewFindViewByPosition2.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.widget.ImageView");
            arrayList3.add(0, (ImageView) tag2);
        }
        int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition != iFindLastCompletelyVisibleItemPosition && (viewFindViewByPosition = layoutManager.findViewByPosition(iFindLastVisibleItemPosition)) != null) {
            Object tag3 = viewFindViewByPosition.getTag();
            Intrinsics.checkNotNull(tag3, "null cannot be cast to non-null type android.widget.ImageView");
            arrayList3.add((ImageView) tag3);
        }
        return new Triple<>(CollectionsKt.toList(arrayList), CollectionsKt.toList(arrayList2), CollectionsKt.toList(arrayList3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> computeNavigationItemDimens() {
        Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
        int screenWidth = ViewUtil.getScreenWidth(((RecyclerView.ViewHolder) this).itemView.getContext());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.margin_normal) * 2;
        int dimensionPixelSize2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.hub_navigation_item_min_width);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.margin_small);
        int i = screenWidth - dimensionPixelSize;
        int i2 = (i - (dimensionPixelSize3 * 3)) / 4;
        if (i2 < dimensionPixelSize2) {
            return new Pair<>(Integer.valueOf(dimensionPixelSize2), Integer.valueOf((i - (dimensionPixelSize2 * 4)) / 3));
        }
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(dimensionPixelSize3));
    }
}
