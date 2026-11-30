package com.disney.wdpro.support.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase;
import com.disney.wdpro.support.dashboard.hub.TemplateHubCopy;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubDisclaimer;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacilityLarge;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFeatured;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubMenu;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubSectionHeader;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubShowcase;
import com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubTitleAndImage;
import com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderOngoingVirtualQueue;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderUpcomingVirtualQueue;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderVerticalModuleDashboardCard;
import com.disney.wdpro.support.dashboard.viewholder.TemplateViewHolderShowcaseBanner;
import com.squareup.picasso.Transformation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00030\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\"\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J\u001a\u0010\u001b\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016J\u001a\u0010\u001c\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016J\u001a\u0010\u001d\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "photopassCropper", "Lcom/squareup/picasso/Transformation;", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;Lcom/squareup/picasso/Transformation;)V", "getPhotopassCropper", "()Lcom/squareup/picasso/Transformation;", "constructVw", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "layoutResId", "", "getCardViewItem", "position", "getItemId", "", "getItemViewType", "onBindViewHolder", "", "holder", "onCreateViewHolder", "viewType", "onViewAttachedToWindow", "onViewDetachedFromWindow", "onViewRecycled", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CardAdapter extends ListAdapter<CardViewItem<?>, ViewHolder<CardViewItem<?>>> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DiffUtil.ItemCallback<CardViewItem<?>> DIFF_CALLBACK = new DiffUtil.ItemCallback<CardViewItem<?>>() { // from class: com.disney.wdpro.support.dashboard.CardAdapter$Companion$DIFF_CALLBACK$1
        public boolean areItemsTheSame(CardViewItem<?> oldItem, CardViewItem<?> newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getCardItem().getModuleId() == newItem.getCardItem().getModuleId();
        }

        public boolean areContentsTheSame(CardViewItem<?> oldItem, CardViewItem<?> newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.isContentTheSame(newItem);
        }
    };
    private final ActionHandler actionHandler;
    private final Transformation photopassCropper;

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardItem.Template.values().length];
            try {
                iArr[CardItem.Template.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardItem.Template.INLINE_2_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardItem.Template.SHOWCASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardItem.Template.SHOWCASE_SMALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CardItem.Template.HUB_MAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CardItem.Template.SHOWCASE_N.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CardItem.Template.TODAYS_INFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CardItem.Template.HUB_COPY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CardItem.Template.BIG_TWO_BUTTON.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CardItem.Template.PHOTOPASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CardItem.Template.TITLE_AND_ICON.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CardItem.Template.MAP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CardItem.Template.ORDERING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CardItem.Template.MULTILINE_TEXT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CardItem.Template.MULTI_CARD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CardItem.Template.ONBOARDING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[CardItem.Template.DOUBLE_CARD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[CardItem.Template.COUNTDOWN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[CardItem.Template.SHOWCASE_BANNER.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[CardItem.Template.HUB_IMAGE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[CardItem.Template.HUB_DISCLAIMER.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[CardItem.Template.HUB_MENU.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[CardItem.Template.HUB_FEATURED.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[CardItem.Template.HUB_TITLE_AND_IMAGE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[CardItem.Template.HUB_FACILITY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[CardItem.Template.HUB_FACILITY_LARGE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[CardItem.Template.UPCOMING_VIRTUAL_QUEUE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[CardItem.Template.ONGOING_VIRTUAL_QUEUE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[CardItem.Template.DLR_PARK_RESERVATION_SHOWCASE_SMALL.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[CardItem.Template.VERTICAL_MODULE.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[CardItem.Template.HUB_SECTION_HEADER.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[CardItem.Template.HUB_MULTI_VIDEOS.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[CardItem.Template.HUB_PREFERENCE.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[CardItem.Template.HUB_SHOWCASE.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[CardItem.Template.HUB_CAROUSEL_ITEMS.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[CardItem.Template.HUB_NAVIGATION_ITEMS.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ CardAdapter(ActionHandler actionHandler, Transformation transformation, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionHandler, (i & 2) != 0 ? null : transformation);
    }

    public final Transformation getPhotopassCropper() {
        return this.photopassCropper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardAdapter(ActionHandler actionHandler, Transformation transformation) {
        super(DIFF_CALLBACK);
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.photopassCropper = transformation;
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardAdapter$Companion;", "", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<CardViewItem<?>> getDIFF_CALLBACK() {
            return CardAdapter.DIFF_CALLBACK;
        }
    }

    public int getItemViewType(int position) {
        return ((CardViewItem) getItem(position)).getCardItem().getTemplateType().ordinal();
    }

    public long getItemId(int position) {
        return ((CardViewItem) getItem(position)).getCardItem().getModuleId().ordinal();
    }

    public final CardViewItem<?> getCardViewItem(int position) {
        Object item = super.getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "super.getItem(position)");
        return (CardViewItem) item;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public ViewHolder<CardViewItem<?>> onCreateViewHolder(ViewGroup parent, int viewType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (WhenMappings.$EnumSwitchMapping$0[CardItem.Template.values()[viewType].ordinal()]) {
            case 1:
                return new TemplateViewHolderImage(constructVw(parent, R.layout.template_image), this.actionHandler);
            case 2:
                return new TemplateViewHolderLogin(constructVw(parent, R.layout.template_login), this.actionHandler);
            case 3:
                return new TemplateViewHolderShowcase(constructVw(parent, R.layout.template_showcase), this.actionHandler);
            case 4:
                return new TemplateViewHolderShowcaseSmall(constructVw(parent, R.layout.template_showcase_small), this.actionHandler);
            case 5:
                return new TemplateViewHolderImage(constructVw(parent, R.layout.template_image), this.actionHandler);
            case 6:
                RecyclerView.RecycledViewPool recycledViewPool = ((RecyclerView) parent).getRecycledViewPool();
                Intrinsics.checkNotNullExpressionValue(recycledViewPool, "parent as RecyclerView).recycledViewPool");
                return new TemplateViewHolderShowcaseLargeN(recycledViewPool, constructVw(parent, R.layout.template_showcase_n), this.actionHandler);
            case 7:
                return new TemplateViewHolderTodaysInfo(constructVw(parent, R.layout.template_todays_info), this.actionHandler);
            case 8:
                return new TemplateHubCopy(constructVw(parent, R.layout.template_hub_description));
            case 9:
                return new TemplateViewHolderBigTwoButton(constructVw(parent, R.layout.template_big_two_button), this.actionHandler);
            case 10:
                return new TemplateViewHolderPhotoPass(constructVw(parent, R.layout.template_showcase), this.actionHandler, this.photopassCropper);
            case 11:
                return new TemplateTitleAndIcon(constructVw(parent, R.layout.template_title_and_icon), this.actionHandler);
            case 12:
                throw new IllegalArgumentException("Cannot render map as part of list");
            case 13:
                throw new IllegalArgumentException("Cannot render ordering as part of list");
            case 14:
                return new TemplateViewHolderMultilineText(constructVw(parent, R.layout.template_multiline_text));
            case 15:
                return new TemplateViewHolderMultiCard(constructVw(parent, R.layout.template_multicard), this.actionHandler, 0, 4, null);
            case 16:
                return new TemplateViewHolderOnboarding(constructVw(parent, R.layout.onboarding_card), this.actionHandler);
            case 17:
                return new TemplateViewHolderDoubleCard(constructVw(parent, R.layout.template_double_card), this.actionHandler);
            case 18:
                return new TemplateViewHolderCountdownShowcase(constructVw(parent, R.layout.template_countdown_showcase), this.actionHandler);
            case 19:
                return new TemplateViewHolderShowcaseBanner(constructVw(parent, R.layout.template_showcase_banner), this.actionHandler);
            case 20:
                return new TemplateViewHolderAnimatedImage(constructVw(parent, R.layout.template_animated_image));
            case 21:
                return new TemplateViewHolderHubDisclaimer(constructVw(parent, R.layout.template_hub_disclaimer));
            case 22:
                return new TemplateViewHolderHubMenu(constructVw(parent, R.layout.hub_menu_list_dynamic), this.actionHandler);
            case 23:
                return new TemplateViewHolderHubFeatured(constructVw(parent, R.layout.template_hub_featured), this.actionHandler);
            case 24:
                return new TemplateViewHolderHubTitleAndImage(constructVw(parent, R.layout.template_hub_title_and_image), this.actionHandler);
            case 25:
                return new TemplateViewHolderHubFacility(constructVw(parent, R.layout.template_hub_facility), this.actionHandler);
            case 26:
                return new TemplateViewHolderHubFacilityLarge(constructVw(parent, R.layout.template_hub_facility_large), this.actionHandler);
            case 27:
                return new TemplateViewHolderRecommenderUpcomingVirtualQueue(constructVw(parent, R.layout.template_recommender_upcoming_card), this.actionHandler);
            case 28:
                return new TemplateViewHolderRecommenderOngoingVirtualQueue(constructVw(parent, R.layout.template_recommender_ongoing_card), this.actionHandler);
            case 29:
                return new TemplateDLRParkReservations(constructVw(parent, R.layout.template_dlr_reservation_card), this.actionHandler);
            case 30:
                return new TemplateViewHolderVerticalModuleDashboardCard(constructVw(parent, R.layout.template_verticle_module_card), this.actionHandler);
            case 31:
                return new TemplateViewHolderHubSectionHeader(constructVw(parent, R.layout.template_hub_section_header), this.actionHandler);
            case 32:
                return new TemplateViewHolderMultiCard(constructVw(parent, R.layout.template_hub_multicard), this.actionHandler, 0, 4, null);
            case 33:
                return new TemplateViewHolderHubFeatured(constructVw(parent, R.layout.template_hub_featured), this.actionHandler);
            case 34:
                return new TemplateViewHolderHubShowcase(constructVw(parent, R.layout.template_showcase), this.actionHandler);
            case 35:
                return new TemplateViewHolderMultiCard(constructVw(parent, R.layout.template_hub_multicard), this.actionHandler, R.layout.showcase_n_multicard_carousel_thumb);
            case 36:
                return new TemplateViewHolderMultiCard(constructVw(parent, R.layout.template_hub_multicard), this.actionHandler, R.layout.showcase_n_multicard_navigation_item);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final View constructVw(ViewGroup parent, int layoutResId) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutResId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…youtResId, parent, false)");
        return viewInflate;
    }

    public void onBindViewHolder(ViewHolder<CardViewItem<?>> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
        holder.bind((CardViewItem) item);
        holder.setItemIndex(position);
    }

    public void onViewAttachedToWindow(ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder.getItemIndex() == -1 || holder.getItemIndex() >= getItemCount()) {
            return;
        }
        Object item = getItem(holder.getItemIndex());
        Intrinsics.checkNotNullExpressionValue(item, "getItem(holder.itemIndex)");
        holder.onViewAttached((CardViewItem) item);
    }

    public void onViewDetachedFromWindow(ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onViewDetached();
    }

    public void onViewRecycled(ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.clearLottieAnimationOnViewRecycled();
    }
}
