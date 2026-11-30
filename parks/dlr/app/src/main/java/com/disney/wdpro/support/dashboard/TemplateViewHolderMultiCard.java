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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.service.utils.Constants;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n*\u0001/\b\u0007\u0018\u0000 D2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\bDEFGHIJKB!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u00101\u001a\u00020\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u00103\u001a\u00020\u00162\n\u00102\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\b\u00104\u001a\u00020\u0016H\u0016J\u0012\u00105\u001a\u00020\u00162\b\b\u0002\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u00020\u0016H\u0002J\u0010\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0014H\u0002J\u0014\u0010;\u001a\u00020\u00162\n\u0010<\u001a\u00060=R\u00020\u0000H\u0002J6\u0010>\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140$\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140$\u0018\u00010?2\u0006\u0010A\u001a\u00020BH\u0002J\u0014\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00060\u001aR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0018\u00010)R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0018\u00010+R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u0006L"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "multiItemResId", "", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;I)V", "navigationItemDimens", "Lkotlin/Pair;", "getNavigationItemDimens", "()Lkotlin/Pair;", "navigationItemDimens$delegate", "Lkotlin/Lazy;", "pendingAnimations", "Ljava/util/Hashtable;", "Landroid/widget/ImageView;", "Lkotlin/Function0;", "", "gifAnimator", "Lcom/disney/wdpro/support/dashboard/LinearGifAnimator;", "itemAdapter", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemAdapter;", "itemListVw", "Landroidx/recyclerview/widget/RecyclerView;", "titleVw", "Landroid/widget/TextView;", "subtitleVw", "actionsVw", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "itemListSize", "allVisibleItems", "", "carouselVerticalPadding", "carouselHelper", "Lcom/disney/wdpro/support/dashboard/HubCarouselHelper;", "dynamicOffsetDecorator", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$DynamicOffsetDecorator;", "itemDecoration", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemDecorator;", "roundedCornerRadius", "", "snapPositionChangeListener", "com/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$snapPositionChangeListener$1", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$snapPositionChangeListener$1;", "bind", "cardViewItem", "onViewAttached", "onViewDetached", "onViewUpdated", "isLogSwipeAnalytics", "", "resetViews", "resetView", "imgView", "recycleView", "holder", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "getVisibilityData", "Lkotlin/Triple;", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "computeNavigationItemDimens", "Companion", "CarouselItemViewHolder", "NavigationItemViewHolder", "VideoItemViewHolder", "ItemViewHolder", "ItemAdapter", "ItemDecorator", "DynamicOffsetDecorator", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2120:1\n1#2:2121\n774#3:2122\n865#3,2:2123\n1869#3,2:2125\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard\n*L\n1574#1:2122\n1574#1:2123,2\n1587#1:2125,2\n*E\n"})
public final class TemplateViewHolderMultiCard extends ViewHolder<CardViewItem<MultiCardItemBase>> {
    public static final int HUB_NAVIGATION_ITEM_COUNT = 4;

    @NotNull
    private static final String SCREEN_VARIANT = "screen.variant";

    @NotNull
    private final ActionHandler actionHandler;

    @Nullable
    private ActionsView actionsVw;

    @Nullable
    private List<? extends ImageView> allVisibleItems;

    @NotNull
    private final HubCarouselHelper carouselHelper;
    private final int carouselVerticalPadding;

    @Nullable
    private DynamicOffsetDecorator dynamicOffsetDecorator;

    @NotNull
    private final LinearGifAnimator gifAnimator;

    @NotNull
    private final ItemAdapter itemAdapter;

    @Nullable
    private ItemDecorator itemDecoration;
    private int itemListSize;

    @NotNull
    private final RecyclerView itemListVw;
    private final int multiItemResId;

    /* JADX INFO: renamed from: navigationItemDimens$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navigationItemDimens;

    @NotNull
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;
    private final float roundedCornerRadius;

    @NotNull
    private final TemplateViewHolderMultiCard$snapPositionChangeListener$1 snapPositionChangeListener;

    @Nullable
    private TextView subtitleVw;

    @Nullable
    private TextView titleVw;
    public static final int $stable = 8;

    @NotNull
    private static final TemplateViewHolderMultiCard$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new androidx.recyclerview.widget.h.f<ShowcaseItem>() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$CarouselItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "imageWrapperVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "placeHolderVw", "Landroid/widget/TextView;", "titleVw", "subtitleVw", "textWrapperVw", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CarouselItemViewHolder extends ItemViewHolder {

        @NotNull
        private final ConstraintLayout imageWrapperVw;

        @NotNull
        private final TextView placeHolderVw;

        @NotNull
        private final TextView subtitleVw;

        @NotNull
        private final ConstraintLayout textWrapperVw;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        @NotNull
        private final TextView titleVw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselItemViewHolder(@NotNull final TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.image_wrapper);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            this.imageWrapperVw = constraintLayout;
            View viewFindViewById = view.findViewById(h70.g.place_holder_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.placeHolderVw = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(h70.g.title_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById2;
            this.titleVw = textView;
            View viewFindViewById3 = view.findViewById(h70.g.subtitle_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById3;
            this.subtitleVw = textView2;
            ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(h70.g.text_wrapper);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout2 = constraintLayoutFindViewById2;
            this.textWrapperVw = constraintLayout2;
            androidx.core.widget.i.k(textView, view.getResources().getDimensionPixelSize(h70.d.hub_carousel_title_line_height));
            androidx.core.widget.i.k(textView2, view.getResources().getDimensionPixelSize(h70.d.hub_carousel_subtitle_line_height));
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
        public void bind(@NotNull ShowcaseItem item, int position) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, position);
            this.textWrapperVw.setBackgroundColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), item.getBackgroundColorHex(), h70.c.default_img_placeholder_bg_color));
            ImageDefinition imageDefinition = item.getImageDefinition();
            TextView textView = this.placeHolderVw;
            String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            textView.setText(placeHolderPeptasia);
            this.placeHolderVw.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), h70.c.default_img_placeholder_text_color));
            this.placeHolderVw.setBackgroundColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), h70.c.default_img_placeholder_bg_color));
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            r.j(context, getItemThumb(), imageDefinition, null, null, null, false, 120, null);
            String string = getItemThumb().getContext().getResources().getString(h70.l.accessibility_hub_image);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.imageWrapperVw.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{imageDefinition.getAccessibilityText()}));
            Text title = item.getTitle();
            this.titleVw.setText(title.getText());
            this.titleVw.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), title.getTextColorHex(), h70.c.black));
            com.disney.wdpro.facility.flex.b.D(this.titleVw, title.getAccessibilityText(), Boolean.TRUE);
            TextView textView2 = this.subtitleVw;
            Text subtitle = item.getSubtitle();
            if (subtitle != null) {
                this.subtitleVw.setText(subtitle.getText());
                this.subtitleVw.setContentDescription(subtitle.getAccessibilityText());
                this.subtitleVw.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), subtitle.getTextColorHex(), h70.c.black));
                Integer num = 0;
                iIntValue = num.intValue();
            } else {
                iIntValue = 8;
            }
            textView2.setVisibility(iIntValue);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$DynamicOffsetDecorator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/content/Context;", "context", "", "edgeMargin", "internalMarginPx", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/content/Context;II)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "edgeMarginPx", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class DynamicOffsetDecorator extends RecyclerView.p {
        private final int edgeMargin;
        private final int edgeMarginPx;
        private final int internalMarginPx;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        public DynamicOffsetDecorator(@NotNull TemplateViewHolderMultiCard templateViewHolderMultiCard, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = templateViewHolderMultiCard;
            this.edgeMargin = i;
            this.internalMarginPx = i2;
            this.edgeMarginPx = context.getResources().getDimensionPixelSize(i);
        }

        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = this.edgeMarginPx;
                return;
            }
            RecyclerView.h adapter = parent.getAdapter();
            if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
                outRect.left = this.internalMarginPx;
            } else {
                outRect.left = this.internalMarginPx;
                outRect.right = this.edgeMarginPx;
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;I)V", "getItemAt", "(I)Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "onViewDetachedFromWindow", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;)V", "onViewRecycled", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ItemAdapter extends androidx.recyclerview.widget.r<ShowcaseItem, ItemViewHolder> {
        public ItemAdapter() {
            super(TemplateViewHolderMultiCard.DIFF_CALLBACK);
        }

        @NotNull
        public final ShowcaseItem getItemAt(int position) {
            Object item = super.getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            return (ShowcaseItem) item;
        }

        public void onBindViewHolder(@NotNull ItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bind((ShowcaseItem) item, position);
        }

        @NotNull
        public ItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(TemplateViewHolderMultiCard.this.multiItemResId, parent, false);
            int i = TemplateViewHolderMultiCard.this.multiItemResId;
            if (i == h70.i.showcase_n_multicard_item_thumb) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard = TemplateViewHolderMultiCard.this;
                Intrinsics.checkNotNull(viewInflate);
                return new VideoItemViewHolder(templateViewHolderMultiCard, viewInflate);
            }
            if (i == h70.i.showcase_n_multicard_carousel_thumb) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard2 = TemplateViewHolderMultiCard.this;
                Intrinsics.checkNotNull(viewInflate);
                return new CarouselItemViewHolder(templateViewHolderMultiCard2, viewInflate);
            }
            if (i != h70.i.showcase_n_multicard_navigation_item) {
                throw new IllegalArgumentException("The multiItemResId is not supported");
            }
            TemplateViewHolderMultiCard templateViewHolderMultiCard3 = TemplateViewHolderMultiCard.this;
            Intrinsics.checkNotNull(viewInflate);
            return new NavigationItemViewHolder(templateViewHolderMultiCard3, viewInflate);
        }

        public void onViewDetachedFromWindow(@NotNull ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewDetachedFromWindow(holder);
            TemplateViewHolderMultiCard.this.resetView(holder.getItemThumb());
        }

        public void onViewRecycled(@NotNull ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewRecycled(holder);
            TemplateViewHolderMultiCard.this.recycleView(holder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001dR.\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/content/Context;", "context", "", "edgeMargin", "internalMargin", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/content/Context;II)V", "Landroid/graphics/Canvas;", "c", "Landroid/view/View;", "vw", "", "drawShadowForAndroidPieOnwards", "(Landroid/graphics/Canvas;Landroid/view/View;)V", "drawShadowForPreAndroidPie", "Landroid/graphics/Rect;", "outRect", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Landroid/content/Context;", "I", "internalMarginPx", "edgeMarginPx", "", "blurRadius", "F", "Landroid/graphics/Paint;", "shadowPaint", "Landroid/graphics/Paint;", "shadowOpacity", "Ly90/n;", "shapeAppearanceModel", "Ly90/n;", "effectiveShadowColorPreAndroid9", Constants.VALUE, "shadowColor", "Ljava/lang/Integer;", "getShadowColor", "()Ljava/lang/Integer;", "setShadowColor", "(Ljava/lang/Integer;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ItemDecorator extends RecyclerView.p {
        private final float blurRadius;

        @NotNull
        private final Context context;
        private final int edgeMargin;
        private final int edgeMarginPx;
        private int effectiveShadowColorPreAndroid9;
        private final int internalMargin;
        private final int internalMarginPx;

        @Nullable
        private Integer shadowColor;
        private final int shadowOpacity;

        @NotNull
        private final Paint shadowPaint;

        @NotNull
        private final y90.n shapeAppearanceModel;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        public ItemDecorator(@NotNull TemplateViewHolderMultiCard templateViewHolderMultiCard, Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = templateViewHolderMultiCard;
            this.context = context;
            this.edgeMargin = i;
            this.internalMargin = i2;
            this.internalMarginPx = context.getResources().getDimensionPixelSize(i2);
            this.edgeMarginPx = context.getResources().getDimensionPixelSize(i);
            this.blurRadius = context.getResources().getDimension(h70.d.multi_item_shadow_blur_radius);
            this.shadowPaint = new Paint(0);
            this.shadowOpacity = 51;
            y90.n nVarM = new y90.n().w().q(0, templateViewHolderMultiCard.roundedCornerRadius).m();
            Intrinsics.checkNotNullExpressionValue(nVarM, "build(...)");
            this.shapeAppearanceModel = nVarM;
            this.effectiveShadowColorPreAndroid9 = context.getResources().getColor(h70.c.multi_item_default_shadow_color, context.getTheme());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void drawShadowForAndroidPieOnwards(Canvas c, View vw) {
            TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
            c.drawRoundRect(new RectF(vw.getLeft(), vw.getTop(), vw.getRight(), vw.getBottom()), templateViewHolderMultiCard.roundedCornerRadius, templateViewHolderMultiCard.roundedCornerRadius, this.shadowPaint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void drawShadowForPreAndroidPie(Canvas c, View vw) {
            y90.i iVar = new y90.i(this.shapeAppearanceModel);
            iVar.p0(2);
            iVar.o0(this.effectiveShadowColorPreAndroid9);
            iVar.q0((int) this.blurRadius);
            vw.setBackground(iVar);
        }

        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == 0) {
                outRect.left = this.edgeMarginPx;
                return;
            }
            RecyclerView.h adapter = parent.getAdapter();
            if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
                outRect.left = this.internalMarginPx;
            } else {
                outRect.left = this.internalMarginPx;
                outRect.right = this.edgeMarginPx;
            }
        }

        @Nullable
        public final Integer getShadowColor() {
            return this.shadowColor;
        }

        public void onDraw(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.onDraw(c, parent, state);
            TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2 templateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2 = new TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2(this);
            RecyclerView.q layoutManager = parent.getLayoutManager();
            if (layoutManager != null) {
                int childCount = layoutManager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = layoutManager.getChildAt(i);
                    if (childAt != null) {
                        templateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2.invoke(c, childAt);
                    }
                }
            }
        }

        public final void setShadowColor(@Nullable Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                this.shadowPaint.setShadowLayer(this.blurRadius, 0.0f, 0.0f, m4.d.l(iIntValue, this.shadowOpacity));
                this.effectiveShadowColorPreAndroid9 = m4.d.h(m4.d.l(iIntValue, this.shadowOpacity), m4.d.l(-1, this.shadowOpacity));
            }
            this.shadowColor = num;
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R*\u0010'\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "item", "", "position", "", "bind", "(Lcom/disney/wdpro/support/dashboard/ShowcaseItem;I)V", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "loadImages", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "itemThumb", "Lcom/airbnb/lottie/LottieAnimationView;", "getItemThumb", "()Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/bumptech/glide/k;", "requestManager", "Lcom/bumptech/glide/k;", "getRequestManager", "()Lcom/bumptech/glide/k;", "Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "Landroid/graphics/Bitmap;", "firstGifFrameTarget", "Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "getFirstGifFrameTarget", "()Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "setFirstGifFrameTarget", "(Lcom/disney/wdpro/support/dashboard/HybridImageTarget;)V", "Landroid/graphics/drawable/Drawable;", "gifTarget", "getGifTarget", "setGifTarget", "staticImageTarget", "getStaticImageTarget", "setStaticImageTarget", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public abstract class ItemViewHolder extends RecyclerView.g0 {

        @Nullable
        private HybridImageTarget<Bitmap> firstGifFrameTarget;

        @Nullable
        private HybridImageTarget<Drawable> gifTarget;

        @NotNull
        private final LottieAnimationView itemThumb;

        @NotNull
        private final com.bumptech.glide.k requestManager;

        @Nullable
        private HybridImageTarget<Drawable> staticImageTarget;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.multicard_item_thumb);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
            LottieAnimationView lottieAnimationView = lottieAnimationViewFindViewById;
            this.itemThumb = lottieAnimationView;
            com.bumptech.glide.k kVarT = com.bumptech.glide.b.t(view.getContext());
            Intrinsics.checkNotNullExpressionValue(kVarT, "with(...)");
            this.requestManager = kVarT;
            view.setTag(lottieAnimationView);
        }

        public void bind(@NotNull final ShowcaseItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = ((RecyclerView.g0) this).itemView;
            final TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
            view.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$ItemViewHolder$bind$1
                @Override // com.disney.wdpro.support.views.n
                public void onDebouncedClick(View v) {
                    CTA moduleCta = item.getModuleCta();
                    if (moduleCta != null) {
                        templateViewHolderMultiCard.actionHandler.handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                }
            });
        }

        @Nullable
        public final HybridImageTarget<Bitmap> getFirstGifFrameTarget() {
            return this.firstGifFrameTarget;
        }

        @Nullable
        public final HybridImageTarget<Drawable> getGifTarget() {
            return this.gifTarget;
        }

        @NotNull
        public final LottieAnimationView getItemThumb() {
            return this.itemThumb;
        }

        @NotNull
        public final com.bumptech.glide.k getRequestManager() {
            return this.requestManager;
        }

        @Nullable
        public final HybridImageTarget<Drawable> getStaticImageTarget() {
            return this.staticImageTarget;
        }

        protected final void loadImages(@NotNull ImageDefinition imageDefinition) {
            Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
            com.bumptech.glide.k kVarT = com.bumptech.glide.b.t(((RecyclerView.g0) this).itemView.getContext());
            Intrinsics.checkNotNullExpressionValue(kVarT, "with(...)");
            String imageRef = imageDefinition.getImageRef();
            boolean z = true;
            if (imageRef != null) {
                TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
                this.firstGifFrameTarget = kVarT.b().Y(h70.e.card_placeholder).K0(imageRef).A0(new HybridImageTarget(this.itemThumb, ImageTargetType.GifFrame.INSTANCE, templateViewHolderMultiCard.pendingAnimations, true));
                this.gifTarget = kVarT.l(imageRef).A0(new HybridImageTarget(this.itemThumb, ImageTargetType.Gif.INSTANCE, templateViewHolderMultiCard.pendingAnimations, false, 8, null));
            }
            com.bumptech.glide.j jVarY = kVarT.l(imageDefinition.getImageFallback()).Y(h70.e.card_placeholder);
            LottieAnimationView lottieAnimationView = this.itemThumb;
            ImageTargetType.StaticImage staticImage = ImageTargetType.StaticImage.INSTANCE;
            Hashtable hashtable = this.this$0.pendingAnimations;
            String imageRef2 = imageDefinition.getImageRef();
            if (imageRef2 != null && imageRef2.length() != 0) {
                z = false;
            }
            this.staticImageTarget = jVarY.A0(new HybridImageTarget(lottieAnimationView, staticImage, hashtable, z));
        }

        public final void setFirstGifFrameTarget(@Nullable HybridImageTarget<Bitmap> hybridImageTarget) {
            this.firstGifFrameTarget = hybridImageTarget;
        }

        public final void setGifTarget(@Nullable HybridImageTarget<Drawable> hybridImageTarget) {
            this.gifTarget = hybridImageTarget;
        }

        public final void setStaticImageTarget(@Nullable HybridImageTarget<Drawable> hybridImageTarget) {
            this.staticImageTarget = hybridImageTarget;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$NavigationItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "placeHolderVw", "Landroid/widget/TextView;", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$NavigationItemViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2120:1\n257#2,2:2121\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$NavigationItemViewHolder\n*L\n1286#1:2121,2\n*E\n"})
    public final class NavigationItemViewHolder extends ItemViewHolder {

        @NotNull
        private final TextView placeHolderVw;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationItemViewHolder(@NotNull TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            View viewFindViewById = view.findViewById(h70.g.place_holder_vw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.placeHolderVw = (TextView) viewFindViewById;
            view.getLayoutParams().width = ((Number) templateViewHolderMultiCard.getNavigationItemDimens().getFirst()).intValue();
            view.getLayoutParams().height = ((Number) templateViewHolderMultiCard.getNavigationItemDimens().getFirst()).intValue();
            view.setClipToOutline(true);
        }

        @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard.ItemViewHolder
        public void bind(@NotNull ShowcaseItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, position);
            ImageDefinition imageDefinition = item.getImageDefinition();
            TextView textView = this.placeHolderVw;
            String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            textView.setText(placeHolderPeptasia);
            this.placeHolderVw.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), h70.c.default_img_placeholder_text_color));
            this.placeHolderVw.setBackgroundColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), h70.c.default_img_placeholder_bg_color));
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            r.j(context, getItemThumb(), imageDefinition, null, null, null, false, 120, null);
            getItemThumb().setVisibility(URLUtil.isValidUrl(imageDefinition.getImageRef()) ? 0 : 8);
            String string = getItemThumb().getContext().getResources().getString(h70.l.accessibility_hub_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ((RecyclerView.g0) this).itemView.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{imageDefinition.getAccessibilityText()}));
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$VideoItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard$ItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultiCard;Landroid/view/View;)V", "playButton", "Landroid/widget/ImageView;", "bind", "", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "position", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class VideoItemViewHolder extends ItemViewHolder {

        @Nullable
        private final ImageView playButton;
        final /* synthetic */ TemplateViewHolderMultiCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoItemViewHolder(@NotNull final TemplateViewHolderMultiCard templateViewHolderMultiCard, View view) {
            super(templateViewHolderMultiCard, view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderMultiCard;
            this.playButton = (ImageView) view.findViewById(h70.g.play_button);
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
        public void bind(@NotNull ShowcaseItem item, int position) {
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
                TemplateViewHolderMultiCard templateViewHolderMultiCard = this.this$0;
                String string = getItemThumb().getContext().getString(h70.l.accessibility_dashboard_muticard_item);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ((RecyclerView.g0) this).itemView.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{accessibilityText, Integer.valueOf(position + 1), Integer.valueOf(templateViewHolderMultiCard.itemListSize)}));
            }
            ImageView imageView = this.playButton;
            if (imageView != null) {
                imageView.setVisibility(item.isShowPlayButton() ? 0 : 8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.disney.wdpro.support.dashboard.OnSnapPositionChangeListener, com.disney.wdpro.support.dashboard.TemplateViewHolderMultiCard$snapPositionChangeListener$1] */
    public TemplateViewHolderMultiCard(@NotNull View view, @NotNull ActionHandler actionHandler, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.multiItemResId = i;
        this.navigationItemDimens = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.p
            public final Object invoke() {
                return this.a.computeNavigationItemDimens();
            }
        });
        Hashtable<ImageView, Function0<Unit>> hashtable = new Hashtable<>();
        this.pendingAnimations = hashtable;
        this.gifAnimator = new LinearGifAnimator(hashtable);
        ItemAdapter itemAdapter = new ItemAdapter();
        this.itemAdapter = itemAdapter;
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.tmp_item_lst);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.itemListVw = recyclerView;
        this.titleVw = (TextView) view.findViewById(h70.g.tmp_txvw_title);
        this.subtitleVw = (TextView) view.findViewById(h70.g.tmp_txvw_subtitle);
        this.actionsVw = (ActionsView) view.findViewById(h70.g.tmpshowcase_n_vw_actions);
        this.carouselVerticalPadding = view.getResources().getDimensionPixelSize(h70.d.margin_xsmall) * 2;
        HubCarouselHelper.Companion companion = HubCarouselHelper.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.carouselHelper = companion.getInstance(context);
        this.roundedCornerRadius = view.getResources().getDimension(h70.d.dashboard_image_view_round);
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
        recyclerView.addOnScrollListener(new SnapScrollListener(r1, firstItemSnapHelper));
        if (i == h70.i.showcase_n_multicard_navigation_item) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            DynamicOffsetDecorator dynamicOffsetDecorator = new DynamicOffsetDecorator(this, context2, h70.d.margin_normal, ((Number) getNavigationItemDimens().getSecond()).intValue());
            this.dynamicOffsetDecorator = dynamicOffsetDecorator;
            recyclerView.addItemDecoration(dynamicOffsetDecorator);
        } else {
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ItemDecorator itemDecorator = new ItemDecorator(this, context3, h70.d.margin_normal, h70.d.margin_small);
            this.itemDecoration = itemDecorator;
            recyclerView.addItemDecoration(itemDecorator);
        }
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator((RecyclerView.n) null);
        recyclerView.setAdapter(itemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> computeNavigationItemDimens() {
        Resources resources = ((RecyclerView.g0) this).itemView.getContext().getResources();
        int iM = e0.m(((RecyclerView.g0) this).itemView.getContext());
        int dimensionPixelSize = resources.getDimensionPixelSize(h70.d.margin_normal) * 2;
        int dimensionPixelSize2 = ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelSize(h70.d.hub_navigation_item_min_width);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(h70.d.margin_small);
        int i = iM - dimensionPixelSize;
        int i2 = (i - (dimensionPixelSize3 * 3)) / 4;
        if (i2 >= dimensionPixelSize2) {
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf(dimensionPixelSize3));
        }
        return new Pair<>(Integer.valueOf(dimensionPixelSize2), Integer.valueOf((i - (dimensionPixelSize2 * 4)) / 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> getNavigationItemDimens() {
        return (Pair) this.navigationItemDimens.getValue();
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
        if (visibilityData == null) {
            ((RecyclerView.g0) this).itemView.post(new Runnable() { // from class: com.disney.wdpro.support.dashboard.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onViewUpdated(isLogSwipeAnalytics);
                }
            });
            return;
        }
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
            actionHandler.handleAction(analyticsAction, swipeAnalytics != null ? MapsKt.plus(swipeAnalytics, MapsKt.mapOf(TuplesKt.to(SCREEN_VARIANT, String.valueOf(((List) visibilityData.getFirst()).size())))) : null);
        }
    }

    static /* synthetic */ void onViewUpdated$default(TemplateViewHolderMultiCard templateViewHolderMultiCard, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        templateViewHolderMultiCard.onViewUpdated(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recycleView(ItemViewHolder holder) {
        holder.getItemThumb().setImageDrawable((Drawable) null);
        HybridImageTarget<Bitmap> firstGifFrameTarget = holder.getFirstGifFrameTarget();
        if (firstGifFrameTarget != null) {
            holder.getRequestManager().f(firstGifFrameTarget);
        }
        HybridImageTarget<Drawable> gifTarget = holder.getGifTarget();
        if (gifTarget != null) {
            holder.getRequestManager().f(gifTarget);
        }
        holder.getRequestManager().f(holder.getStaticImageTarget());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetView(ImageView imgView) {
        Object tag = imgView.getTag();
        if (tag instanceof DrawablePayload) {
            DrawablePayload drawablePayload = (DrawablePayload) tag;
            kh.c gifDrawable = drawablePayload.getGifDrawable();
            if (gifDrawable != null) {
                gifDrawable.stop();
            }
            if (drawablePayload.getFirstFrame() != null) {
                imgView.setImageBitmap(drawablePayload.getFirstFrame());
            }
        }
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

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<MultiCardItemBase> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        MultiCardItemBase multiCardItemBase = (MultiCardItemBase) cardViewItem.getCardItem();
        ItemDecorator itemDecorator = this.itemDecoration;
        if (itemDecorator != null) {
            itemDecorator.setShadowColor(Integer.valueOf(e0.b(((RecyclerView.g0) this).itemView.getContext(), multiCardItemBase.getItemShadowColorHex(), h70.c.multi_item_default_shadow_color)));
        }
        View view = ((RecyclerView.g0) this).itemView;
        view.setBackgroundColor(e0.b(view.getContext(), multiCardItemBase.getBackgroundColorHex(), h70.c.white));
        TextView textView = this.titleVw;
        if (textView != null) {
            Text title = multiCardItemBase.getTitle();
            textView.setText(title != null ? title.getText() : null);
        }
        TextView textView2 = this.subtitleVw;
        if (textView2 != null) {
            Text subtitle = multiCardItemBase.getSubtitle();
            textView2.setText(subtitle != null ? subtitle.getText() : null);
        }
        ActionsView actionsView = this.actionsVw;
        if (actionsView != null) {
            ActionsView.setActions$default(actionsView, multiCardItemBase.getPrimaryCta(), multiCardItemBase.getSecondaryCta(), this.actionHandler, false, false, 24, null);
        }
        if (this.multiItemResId == h70.i.showcase_n_multicard_carousel_thumb) {
            ((RecyclerView.g0) this).itemView.getLayoutParams().height = this.carouselHelper.calculateItemHeight(multiCardItemBase.getItems()) + this.carouselVerticalPadding;
        }
        this.itemAdapter.submitList(multiCardItemBase.getItems());
        this.itemListSize = this.itemAdapter.getItemCount();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(@NotNull CardViewItem<?> cardViewItem) {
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

    public /* synthetic */ TemplateViewHolderMultiCard(View view, ActionHandler actionHandler, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, actionHandler, (i2 & 4) != 0 ? h70.i.showcase_n_multicard_item_thumb : i);
    }
}
