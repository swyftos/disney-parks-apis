package com.disney.wdpro.support.dashboard.module.onboarding;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ModelsKt;
import com.disney.wdpro.support.dashboard.OnboardingCardViewItem;
import com.disney.wdpro.support.dashboard.OnboardingItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.HyperionButton;
import com.tekartik.sqflite.Constant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderOnboarding.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004=>?@B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0002H\u0016J*\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\"2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010$H\u0002J \u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0010\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000fH\u0002J\b\u00102\u001a\u00020\u000bH\u0002J\u0016\u00103\u001a\u00020\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0002J\u0016\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000bJ\u0018\u0010:\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00022\u0006\u00108\u001a\u00020\u000bH\u0002J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u000bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "adapter", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemAdapter;", "currentPosition", "", "getCurrentPosition", "()I", "imageOrder", "", "itemBackgrounds", "", "Landroid/graphics/drawable/Drawable;", "onboardingCardViewItem", "paginator", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "rclrItems", "Landroidx/recyclerview/widget/RecyclerView;", "snapper", "Landroidx/recyclerview/widget/PagerSnapHelper;", "swipeStartPosition", "swiped", "", "bind", "", "cardViewItem", "buildAnalyticMap", "", "ctaAnalytics", "", "buildScrollbarSegment", "Landroid/widget/ImageView;", "context", "Landroid/content/Context;", "res", "count", "findFirstItemNotOptedIn", "startPos", "skipPos", "findItemId", "index", "findItemIndex", "itemId", "getCurrentPos", "loadGradients", "items", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "onItemSelected", "position", "itemCount", "setSelectedItemId", "syncPaginator", "currentPos", "Companion", "OnboardingItemAdapter", "OnboardingItemViewHolder", "SmoothLinearLayoutManager", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderOnboarding extends ViewHolder<OnboardingCardViewItem> {
    public static final float BOTH_MARGINS = 32.0f;
    public static final long COMPLETED_DURATION = 1000;
    public static final String IMAGE_ORDER_FORMAT = "%d:%d";
    public static final float MARGIN = 16.0f;
    public static final int OPTED_IN = -1;
    public static final int SWIPE_POS_UNDEFINED = -1;
    private final ActionHandler actionHandler;
    private final OnboardingItemAdapter adapter;
    private String imageOrder;
    private final List<Drawable> itemBackgrounds;
    private OnboardingCardViewItem onboardingCardViewItem;
    private final LinearLayout paginator;
    private final RecyclerView rclrItems;
    private final PagerSnapHelper snapper;
    private int swipeStartPosition;
    private boolean swiped;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderOnboarding(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.wizard_items);
        this.rclrItems = recyclerViewFindViewById;
        this.paginator = (LinearLayout) view.findViewById(R.id.paginator);
        this.itemBackgrounds = new ArrayList();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(IMAGE_ORDER_FORMAT, Arrays.copyOf(new Object[]{0, 0}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        this.imageOrder = str;
        this.swipeStartPosition = -1;
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        pagerSnapHelper.attachToRecyclerView(recyclerViewFindViewById);
        this.snapper = pagerSnapHelper;
        OnboardingItemAdapter onboardingItemAdapter = new OnboardingItemAdapter();
        this.adapter = onboardingItemAdapter;
        recyclerViewFindViewById.setAdapter(onboardingItemAdapter);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        recyclerViewFindViewById.setLayoutManager(new SmoothLinearLayoutManager(context, 0, false));
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding.2
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Map<String, String> swipeAnalytics;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (newState != 0) {
                    if (newState == 1 && TemplateViewHolderOnboarding.this.getCurrentPosition() != -1) {
                        TemplateViewHolderOnboarding templateViewHolderOnboarding = TemplateViewHolderOnboarding.this;
                        templateViewHolderOnboarding.swipeStartPosition = templateViewHolderOnboarding.getCurrentPosition();
                        TemplateViewHolderOnboarding.this.swiped = true;
                        return;
                    }
                    return;
                }
                OnboardingCardViewItem onboardingCardViewItem = TemplateViewHolderOnboarding.this.onboardingCardViewItem;
                if (onboardingCardViewItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                    onboardingCardViewItem = null;
                }
                TemplateViewHolderOnboarding templateViewHolderOnboarding2 = TemplateViewHolderOnboarding.this;
                if (templateViewHolderOnboarding2.getCurrentPosition() != -1) {
                    templateViewHolderOnboarding2.setSelectedItemId(onboardingCardViewItem, templateViewHolderOnboarding2.getCurrentPosition());
                    templateViewHolderOnboarding2.onItemSelected(templateViewHolderOnboarding2.getCurrentPosition(), onboardingCardViewItem.getCardItem().getItems().size());
                    if (!templateViewHolderOnboarding2.swiped || templateViewHolderOnboarding2.swipeStartPosition == -1 || templateViewHolderOnboarding2.swipeStartPosition == templateViewHolderOnboarding2.getCurrentPosition()) {
                        return;
                    }
                    templateViewHolderOnboarding2.swiped = false;
                    templateViewHolderOnboarding2.swipeStartPosition = -1;
                    OnboardingItem realItem = templateViewHolderOnboarding2.adapter.getRealItem(templateViewHolderOnboarding2.getCurrentPosition());
                    if (realItem == null || (swipeAnalytics = realItem.getSwipeAnalytics()) == null) {
                        return;
                    }
                    templateViewHolderOnboarding2.actionHandler.handleAction(new Action.AnalyticsAction(false, 1, null), templateViewHolderOnboarding2.buildAnalyticMap(swipeAnalytics));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentPosition() {
        return getCurrentPos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedItemId(OnboardingCardViewItem cardViewItem, int position) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Integer numValueOf = Integer.valueOf(position + 1);
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        String str = String.format(IMAGE_ORDER_FORMAT, Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(onboardingCardViewItem.getCardItem().getItems().size())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        this.imageOrder = str;
        cardViewItem.setSelectedItemId(findItemId(position));
    }

    private final int getCurrentPos() {
        View viewFindSnapView;
        RecyclerView.LayoutManager layoutManager = this.rclrItems.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = this.snapper.findSnapView(layoutManager)) == null) {
            return 0;
        }
        return this.rclrItems.getChildViewHolder(viewFindSnapView).getAdapterPosition();
    }

    private final ImageView buildScrollbarSegment(Context context, int res, int count) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(res);
        imageView.setAdjustViewBounds(true);
        imageView.setLayoutParams((ViewGroup.LayoutParams) new LinearLayoutCompat.LayoutParams((Resources.getSystem().getDisplayMetrics().widthPixels - ViewUtil.convertDpToPixel(32.0f, context)) / count, ViewUtil.convertDpToPixel(3.0f, context)));
        return imageView;
    }

    private final void syncPaginator(int currentPos) {
        this.paginator.removeAllViews();
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
        if (items.size() == 1) {
            this.paginator.setVisibility(8);
            ((RecyclerView.ViewHolder) this).itemView.invalidate();
            return;
        }
        this.paginator.setVisibility(0);
        int size = items.size();
        for (int i = 0; i < size; i++) {
            int i2 = R.drawable.onboarding_scrollbar_off;
            if (i == currentPos) {
                i2 = R.drawable.onboarding_scrollbar_on;
            }
            LinearLayout linearLayout = this.paginator;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "paginator.context");
            linearLayout.addView(buildScrollbarSegment(context, i2, items.size()));
        }
    }

    private final int findItemIndex(String itemId) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        int i = 0;
        for (Object obj : onboardingCardViewItem.getCardItem().getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((OnboardingItem) obj).getId(), itemId)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String findItemId(int index) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        return onboardingCardViewItem.getCardItem().getItems().get(index).getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int findFirstItemNotOptedIn(int startPos, int skipPos) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
        int size = startPos;
        do {
            if (!items.get(size).getOptedIn() && size != skipPos) {
                return size;
            }
            size = (size + 1) % items.size();
        } while (size != startPos);
        return -1;
    }

    private final void loadGradients(List<OnboardingItem> items) {
        this.itemBackgrounds.clear();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OnboardingItem onboardingItem = (OnboardingItem) obj;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(onboardingItem.getStartGradientColor()), Color.parseColor(onboardingItem.getEndGradientColor())});
            gradientDrawable.setCornerRadius(0.0f);
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.itemBackgrounds.add(i, gradientDrawable);
            i = i2;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(OnboardingCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        this.onboardingCardViewItem = cardViewItem;
        loadGradients(cardViewItem.getCardItem().getItems());
        int size = cardViewItem.getCardItem().getItems().size();
        this.adapter.submitList(cardViewItem.getCardItem().getItems());
        if (cardViewItem.getSelectedItemId().length() == 0) {
            int iFindFirstItemNotOptedIn = findFirstItemNotOptedIn(0, -1);
            if (iFindFirstItemNotOptedIn != -1) {
                setSelectedItemId(cardViewItem, iFindFirstItemNotOptedIn);
            } else {
                setSelectedItemId(cardViewItem, cardViewItem.getCardItem().getItems().size() - 1);
            }
        }
        int iFindItemIndex = findItemIndex(cardViewItem.getSelectedItemId());
        this.rclrItems.scrollToPosition(iFindItemIndex);
        onItemSelected(iFindItemIndex, size);
    }

    public final void onItemSelected(int position, int itemCount) {
        syncPaginator(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> buildAnalyticMap(Map<String, String> ctaAnalytics) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ctaAnalytics != null) {
            linkedHashMap.putAll(ctaAnalytics);
        }
        linkedHashMap.put(AnalyticsConstants.IMAGEORDER, this.imageOrder);
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: TemplateViewHolderOnboarding.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "orientation", "", "reverseLayout", "", "(Landroid/content/Context;IZ)V", "millisecondsPreInch", "", "smoothScrollToPosition", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "position", "SmoothScroller", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SmoothLinearLayoutManager extends LinearLayoutManager {
        private final float millisecondsPreInch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(Context context) {
            super(context, 1, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 50.0f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(Context context, int i, boolean z) {
            super(context, i, z);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 50.0f;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "recyclerView.context");
            SmoothScroller smoothScroller = new SmoothScroller(this, context);
            smoothScroller.setTargetPosition(position);
            startSmoothScroll((RecyclerView.SmoothScroller) smoothScroller);
        }

        /* JADX INFO: compiled from: TemplateViewHolderOnboarding.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager$SmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "context", "Landroid/content/Context;", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager;Landroid/content/Context;)V", "calculateSpeedPerPixel", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "computeScrollVectorForPosition", "Landroid/graphics/PointF;", "targetPosition", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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

    /* JADX INFO: compiled from: TemplateViewHolderOnboarding.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0014\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;)V", "list", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "getItemCount", "", "getRealItem", "realPosition", "getRealItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitList", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class OnboardingItemAdapter extends RecyclerView.Adapter<OnboardingItemViewHolder> {
        private List<OnboardingItem> list = CollectionsKt.emptyList();

        public OnboardingItemAdapter() {
        }

        public final void submitList(List<OnboardingItem> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            notifyDataSetChanged();
        }

        public final int getRealItemCount() {
            return this.list.size();
        }

        public final OnboardingItem getRealItem(int realPosition) {
            if (!this.list.isEmpty() && realPosition < getRealItemCount()) {
                return this.list.get(realPosition);
            }
            return null;
        }

        public int getItemCount() {
            return getRealItemCount();
        }

        public OnboardingItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            TemplateViewHolderOnboarding templateViewHolderOnboarding = TemplateViewHolderOnboarding.this;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.onboarding_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…ding_item, parent, false)");
            return new OnboardingItemViewHolder(templateViewHolderOnboarding, viewInflate);
        }

        public void onBindViewHolder(OnboardingItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.list.get(position), position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TemplateViewHolderOnboarding.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 J2\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0#2\u0006\u0010$\u001a\u00020\u001a2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010#H\u0002J\u0010\u0010\u0005\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u0012H\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u0012H\u0002J\u0018\u0010+\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\u0018\u0010,\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020 H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0007*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;Landroid/view/View;)V", Constant.PARAM_CANCEL, "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "cancelHit", "Landroid/widget/FrameLayout;", "card_item", "Landroidx/constraintlayout/widget/ConstraintLayout;", "description", "Landroid/widget/TextView;", "image", "onboardingItem", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "primaryCta", "Lcom/disney/wdpro/support/views/HyperionButton;", "scrollbarPadding", "title", "typefaceSpan", "Lcom/disney/wdpro/support/dashboard/module/onboarding/CustomTypefaceSpan;", "appendPeptasiaIcon", "", "text", "", "icon", "autoSwipe", "", "item", "pos", "", "bind", "buildAnalyticMap", "", "linkType", "ctaAnalytics", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/dashboard/Action;", "setComplete", "button", "setNotComplete", "setNotOptedIn", "setOptedIn", "setPrimaryCtaStyle", "updateView", "position", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    final class OnboardingItemViewHolder extends RecyclerView.ViewHolder {
        private final ImageView cancel;
        private final FrameLayout cancelHit;
        private final ConstraintLayout card_item;
        private final TextView description;
        private final ImageView image;
        private OnboardingItem onboardingItem;
        private final HyperionButton primaryCta;
        private final FrameLayout scrollbarPadding;
        final /* synthetic */ TemplateViewHolderOnboarding this$0;
        private final TextView title;
        private final CustomTypefaceSpan typefaceSpan;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingItemViewHolder(TemplateViewHolderOnboarding templateViewHolderOnboarding, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderOnboarding;
            this.card_item = view.findViewById(R.id.card_item);
            ImageView imageView = (ImageView) view.findViewById(R.id.opt_in_image);
            Intrinsics.checkNotNullExpressionValue(imageView, "itemView.opt_in_image");
            this.image = imageView;
            this.title = (TextView) view.findViewById(R.id.title);
            this.description = (TextView) view.findViewById(R.id.description);
            this.primaryCta = (HyperionButton) view.findViewById(R.id.primaryCta);
            this.cancel = (ImageView) view.findViewById(R.id.cancel);
            this.cancelHit = (FrameLayout) view.findViewById(R.id.cancel_hit);
            this.scrollbarPadding = (FrameLayout) view.findViewById(R.id.scrollbar_padding);
            this.typefaceSpan = new CustomTypefaceSpan(Typeface.create(ResourcesCompat.getFont(view.getContext(), R.font.peptasia), 0));
            imageView.setClipToOutline(true);
        }

        private final void setNotComplete(HyperionButton button) {
            button.setBackgroundResource(R.drawable.onboarding_cta_bg_selector_not_complete);
            button.setTextColor(ContextCompat.getColorStateList(button.getContext(), R.color.onboarding_cta_color_selector_not_complete));
        }

        private final void setComplete(HyperionButton button) {
            button.setBackgroundResource(R.drawable.onboarding_cta_bg_selector_complete);
            button.setTextColor(ContextCompat.getColorStateList(button.getContext(), R.color.onboarding_cta_color_selector_complete));
        }

        private final void setNotOptedIn(HyperionButton button, OnboardingItem item) {
            button.setEnabled(true);
            button.getBackground().setColorFilter(null);
            button.setText(item.getPrimaryCta().getText().getText());
            button.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            button.setContentDescription(item.getPrimaryCta().getText().getAccessibilityText());
            setNotComplete(button);
        }

        private final void setOptedIn(HyperionButton button, OnboardingItem item) {
            button.setEnabled(false);
            button.setText(item.getPrimaryCtaCompleted().getText().getText());
            button.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_checkmark, 0, 0, 0);
            button.setCompoundDrawablePadding(ViewUtil.convertDpToPixel(10.0f, this.primaryCta.getContext()));
            button.setContentDescription(item.getPrimaryCtaCompleted().getText().getAccessibilityText());
            setComplete(button);
        }

        private final void setPrimaryCtaStyle(OnboardingItem item) {
            HyperionButton hyperionButton = this.primaryCta;
            if (item.getOptedIn()) {
                Intrinsics.checkNotNullExpressionValue(hyperionButton, "this");
                setOptedIn(hyperionButton, item);
            } else {
                Intrinsics.checkNotNullExpressionValue(hyperionButton, "this");
                setNotOptedIn(hyperionButton, item);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0050  */
        private final void updateView(int position) {
            ((RecyclerView.ViewHolder) this).itemView.setBackground((Drawable) this.this$0.itemBackgrounds.get(position));
            OnboardingCardViewItem onboardingCardViewItem = this.this$0.onboardingCardViewItem;
            OnboardingCardViewItem onboardingCardViewItem2 = null;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
            if (position == items.size() - 1) {
                OnboardingCardViewItem onboardingCardViewItem3 = this.this$0.onboardingCardViewItem;
                if (onboardingCardViewItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                } else {
                    onboardingCardViewItem2 = onboardingCardViewItem3;
                }
                if (onboardingCardViewItem2.getCardItem().getCloseButtonOnLastCard()) {
                    this.cancel.setVisibility(0);
                } else {
                    this.cancel.setVisibility(4);
                }
            } else {
                this.cancel.setVisibility(4);
            }
            if (items.size() == 1) {
                this.scrollbarPadding.setVisibility(8);
            } else {
                this.scrollbarPadding.setVisibility(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> buildAnalyticMap(String linkType, Map<String, String> ctaAnalytics) {
            Map<String, String> mapBuildAnalyticMap = this.this$0.buildAnalyticMap(ctaAnalytics);
            mapBuildAnalyticMap.put(AnalyticsConstants.LINK_TYPE, linkType);
            return mapBuildAnalyticMap;
        }

        private final void cancel(Action action) {
            SharedPreferenceUtility.putBoolean(((RecyclerView.ViewHolder) this).itemView.getContext(), ModelsKt.PREF_ONBOARDING_CLOSED, true);
            ActionHandler actionHandler = this.this$0.actionHandler;
            OnboardingItem onboardingItem = this.onboardingItem;
            if (onboardingItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingItem");
                onboardingItem = null;
            }
            actionHandler.handleAction(action, buildAnalyticMap("SecondaryButton:Dismiss", onboardingItem.getCloseCta().getAnalytics()));
        }

        private final CharSequence appendPeptasiaIcon(String text, String icon) {
            Integer intOrNull;
            String string = (icon == null || (intOrNull = StringsKt.toIntOrNull(icon, 16)) == null) ? null : Character.valueOf((char) intOrNull.intValue()).toString();
            if (string != null) {
                SpannableString spannableString = new SpannableString(text + string);
                spannableString.setSpan(this.typefaceSpan, text.length(), text.length() + 1, 33);
                return spannableString;
            }
            DLog.e("Unable to convert Peptasia icon string: " + string, new Object[0]);
            return text;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void autoSwipe(OnboardingItem item, int pos) {
            OnboardingCardViewItem onboardingCardViewItem = this.this$0.onboardingCardViewItem;
            OnboardingCardViewItem onboardingCardViewItem2 = null;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            onboardingCardViewItem.setActionDone(false);
            int iFindFirstItemNotOptedIn = this.this$0.findFirstItemNotOptedIn(pos, -1);
            DLog.d("FTUE_DEBUG: pos=" + pos + " nextPosition=" + iFindFirstItemNotOptedIn, new Object[0]);
            if (iFindFirstItemNotOptedIn == -1) {
                cancel(item.getCloseCta().getAction());
                return;
            }
            if (iFindFirstItemNotOptedIn != pos) {
                DLog.d("FTUE_DEBUG: AUTOSWIPE to nextPosition=" + iFindFirstItemNotOptedIn, new Object[0]);
                this.this$0.rclrItems.smoothScrollToPosition(iFindFirstItemNotOptedIn);
                TemplateViewHolderOnboarding templateViewHolderOnboarding = this.this$0;
                OnboardingCardViewItem onboardingCardViewItem3 = templateViewHolderOnboarding.onboardingCardViewItem;
                if (onboardingCardViewItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                } else {
                    onboardingCardViewItem2 = onboardingCardViewItem3;
                }
                templateViewHolderOnboarding.setSelectedItemId(onboardingCardViewItem2, iFindFirstItemNotOptedIn);
            }
        }

        public final void bind(final OnboardingItem item, final int pos) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.onboardingItem = item;
            updateView(pos);
            final CTA closeCta = item.getCloseCta();
            this.cancel.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TemplateViewHolderOnboarding.OnboardingItemViewHolder.bind$lambda$2$lambda$1(this.f$0, closeCta, view);
                }
            });
            String imageRef = item.getImageDefinition().getImageRef();
            if (imageRef != null) {
                Context context = this.image.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "image.context");
                ImageUtils.loadImage$default(context, imageRef, this.image, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
            }
            Text title = item.getTitle();
            this.title.setText(title.getText());
            this.title.setContentDescription(title.getAccessibilityText());
            final CTA subtitle = item.getSubtitle();
            final TemplateViewHolderOnboarding templateViewHolderOnboarding = this.this$0;
            this.description.setText(appendPeptasiaIcon(subtitle.getText().getText(), subtitle.getIcon()));
            this.description.setContentDescription(subtitle.getText().getAccessibilityText());
            if (subtitle.getIcon() != null) {
                this.description.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$4$1$1
                    @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                    public void onDebouncedClick(View v) {
                        templateViewHolderOnboarding.actionHandler.handleAction(subtitle.getAction(), this.buildAnalyticMap("AdditionalCTA:MoreInformation", subtitle.getAnalytics()));
                    }
                });
            }
            final CTA primaryCta = item.getPrimaryCta();
            final TemplateViewHolderOnboarding templateViewHolderOnboarding2 = this.this$0;
            OnboardingCardViewItem onboardingCardViewItem = templateViewHolderOnboarding2.onboardingCardViewItem;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            DLog.d("FTUE_DEBUG: pos=" + pos + " isActionDone=" + onboardingCardViewItem.isActionDone() + " cardId=" + onboardingCardViewItem.getSelectedItemId(), new Object[0]);
            if (item.getOptedIn() && Intrinsics.areEqual(onboardingCardViewItem.getSelectedItemId(), templateViewHolderOnboarding2.findItemId(pos)) && onboardingCardViewItem.isActionDone()) {
                if (onboardingCardViewItem.isActionDone()) {
                    HyperionButton hyperionButton = this.primaryCta;
                    if (hyperionButton != null) {
                        Intrinsics.checkNotNullExpressionValue(hyperionButton, "primaryCta");
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((RecyclerView.ViewHolder) this).itemView.getContext(), android.R.anim.fade_in);
                        animationLoadAnimation.setDuration(1000L);
                        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$5$1$1$1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                this.this$0.autoSwipe(item, pos);
                            }
                        });
                        hyperionButton.startAnimation(animationLoadAnimation);
                    }
                } else {
                    autoSwipe(item, pos);
                }
            }
            setPrimaryCtaStyle(item);
            this.primaryCta.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$5$2
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View v) {
                    OnboardingCardViewItem onboardingCardViewItem2 = templateViewHolderOnboarding2.onboardingCardViewItem;
                    if (onboardingCardViewItem2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                        onboardingCardViewItem2 = null;
                    }
                    onboardingCardViewItem2.setActionDone(false);
                    templateViewHolderOnboarding2.actionHandler.handleAction(primaryCta.getAction(), this.buildAnalyticMap("PrimaryButton:" + item.getPrimaryCta().getText().getText(), primaryCta.getAnalytics()));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1(OnboardingItemViewHolder onboardingItemViewHolder, CTA cta, View view) {
            Intrinsics.checkNotNullParameter(onboardingItemViewHolder, "this$0");
            Intrinsics.checkNotNullParameter(cta, "$cta");
            onboardingItemViewHolder.cancel(cta.getAction());
        }
    }
}
