package com.disney.wdpro.support.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.secommerce.util.RecyclerViewConstants;
import com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase;
import com.disney.wdpro.support.dashboard.das.TemplateViewHolderDasCard;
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
import com.disney.wdpro.support.dashboard.multisinglepass.TemplateViewHolderShowcaseLargeVariant1;
import com.disney.wdpro.support.dashboard.multisinglepass.VerticalPassesModuleViewHolder;
import com.disney.wdpro.support.dashboard.orderstatus.TemplateViewHolderOrderStatus;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderOngoingVirtualQueue;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderUpcomingVirtualQueue;
import com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderVerticalModuleDashboardCard;
import com.disney.wdpro.support.dashboard.viewholder.TemplateViewHolderHomeScreenBanner;
import com.disney.wdpro.support.dashboard.viewholder.TemplateViewHolderShowcaseBanner;
import com.disney.wdpro.support.ftue.a0;
import com.squareup.picasso.j0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 (2\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00030\u0001:\u0001(B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00032\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010!J!\u0010#\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "Lcom/squareup/picasso/j0;", "photopassCropper", "<init>", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;Lcom/squareup/picasso/j0;)V", "Landroid/view/ViewGroup;", "parent", "", "layoutResId", "Landroid/view/View;", "constructVw", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "position", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "getCardViewItem", "(I)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/ViewHolder;", "holder", "", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/ViewHolder;I)V", "onViewAttachedToWindow", "(Lcom/disney/wdpro/support/dashboard/ViewHolder;)V", "onViewDetachedFromWindow", "onViewRecycled", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/squareup/picasso/j0;", "getPhotopassCropper", "()Lcom/squareup/picasso/j0;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CardAdapter extends r<CardViewItem<?>, ViewHolder<CardViewItem<?>>> {

    @NotNull
    private final ActionHandler actionHandler;

    @Nullable
    private final j0 photopassCropper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final androidx.recyclerview.widget.h.f<CardViewItem<?>> DIFF_CALLBACK = new androidx.recyclerview.widget.h.f<CardViewItem<?>>() { // from class: com.disney.wdpro.support.dashboard.CardAdapter$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(CardViewItem<?> oldItem, CardViewItem<?> newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.isContentTheSame(newItem);
        }

        public boolean areItemsTheSame(CardViewItem<?> oldItem, CardViewItem<?> newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getCardItem().getModuleId() == newItem.getCardItem().getModuleId();
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/h$f;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/h$f;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final androidx.recyclerview.widget.h.f<CardViewItem<?>> getDIFF_CALLBACK() {
            return CardAdapter.DIFF_CALLBACK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
                iArr[CardItem.Template.HOME_SCREEN_BANNER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[CardItem.Template.HUB_IMAGE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[CardItem.Template.HUB_DISCLAIMER.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[CardItem.Template.HUB_MENU.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[CardItem.Template.HUB_FEATURED.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[CardItem.Template.HUB_TITLE_AND_IMAGE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[CardItem.Template.HUB_FACILITY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[CardItem.Template.HUB_FACILITY_LARGE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[CardItem.Template.UPCOMING_VIRTUAL_QUEUE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[CardItem.Template.ONGOING_VIRTUAL_QUEUE.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[CardItem.Template.DLR_PARK_RESERVATION_SHOWCASE_SMALL.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[CardItem.Template.VERTICAL_MODULE.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[CardItem.Template.VERTICAL_PASSES_CONTAINER_MODULE.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[CardItem.Template.HUB_SECTION_HEADER.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[CardItem.Template.HUB_MULTI_VIDEOS.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[CardItem.Template.HUB_PREFERENCE.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[CardItem.Template.HUB_SHOWCASE.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[CardItem.Template.HUB_CAROUSEL_ITEMS.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[CardItem.Template.HUB_NAVIGATION_ITEMS.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[CardItem.Template.SHOWCASE_LARGE_VARIANT1.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[CardItem.Template.CAROUSEL_CTAS.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[CardItem.Template.ORDER_STATUS.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[CardItem.Template.DAS_CARD.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ CardAdapter(ActionHandler actionHandler, j0 j0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionHandler, (i & 2) != 0 ? null : j0Var);
    }

    private final View constructVw(ViewGroup parent, int layoutResId) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutResId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @NotNull
    public final CardViewItem<?> getCardViewItem(int position) {
        Object item = super.getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return (CardViewItem) item;
    }

    public long getItemId(int position) {
        return ((CardViewItem) getItem(position)).getCardItem().getModuleId().ordinal();
    }

    public int getItemViewType(int position) {
        return ((CardViewItem) getItem(position)).getCardItem().getTemplateType().ordinal();
    }

    @Nullable
    public final j0 getPhotopassCropper() {
        return this.photopassCropper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardAdapter(@NotNull ActionHandler actionHandler, @Nullable j0 j0Var) {
        super(DIFF_CALLBACK);
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.photopassCropper = j0Var;
    }

    public void onBindViewHolder(@NotNull ViewHolder<CardViewItem<?>> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind((CardViewItem) item);
        holder.setItemIndex(position);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public ViewHolder<CardViewItem<?>> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (WhenMappings.$EnumSwitchMapping$0[CardItem.Template.values()[viewType].ordinal()]) {
            case 1:
                return new TemplateViewHolderImage(constructVw(parent, h70.i.template_image), this.actionHandler);
            case 2:
                return new TemplateViewHolderLogin(constructVw(parent, h70.i.template_login), this.actionHandler);
            case 3:
                return new TemplateViewHolderShowcase(constructVw(parent, h70.i.template_showcase), this.actionHandler);
            case 4:
                return new TemplateViewHolderShowcaseSmall(constructVw(parent, h70.i.template_showcase_small), this.actionHandler);
            case 5:
                return new TemplateViewHolderImage(constructVw(parent, h70.i.template_image), this.actionHandler);
            case RecyclerViewConstants.IMPORTANT_DETAILS_ITEM /* 6 */:
                RecyclerView.w recycledViewPool = ((RecyclerView) parent).getRecycledViewPool();
                Intrinsics.checkNotNullExpressionValue(recycledViewPool, "getRecycledViewPool(...)");
                return new TemplateViewHolderShowcaseLargeN(recycledViewPool, constructVw(parent, h70.i.template_showcase_n), this.actionHandler);
            case RecyclerViewConstants.CALENDAR_ITEM /* 7 */:
                return new TemplateViewHolderTodaysInfo(constructVw(parent, h70.i.template_todays_info), this.actionHandler);
            case 8:
                return new TemplateHubCopy(constructVw(parent, h70.i.template_hub_description), this.actionHandler);
            case 9:
                return new TemplateViewHolderBigTwoButton(constructVw(parent, h70.i.template_big_two_button), this.actionHandler);
            case 10:
                return new TemplateViewHolderPhotoPass(constructVw(parent, h70.i.template_showcase), this.actionHandler, this.photopassCropper);
            case RecyclerViewConstants.SUBTOTAL_ITEM /* 11 */:
                return new TemplateTitleAndIcon(constructVw(parent, h70.i.template_title_and_icon), this.actionHandler);
            case RecyclerViewConstants.PARTY_MIX_TITLE_DESCRIPTION /* 12 */:
                throw new IllegalArgumentException("Cannot render map as part of list");
            case RecyclerViewConstants.CONTINUE_BUTTON_ITEM /* 13 */:
                throw new IllegalArgumentException("Cannot render ordering as part of list");
            case RecyclerViewConstants.AUTHENTICATION_CTA_ITEM /* 14 */:
                return new TemplateViewHolderMultilineText(constructVw(parent, h70.i.template_multiline_text));
            case 15:
                return new TemplateViewHolderMultiCard(constructVw(parent, h70.i.template_multicard), this.actionHandler, 0, 4, null);
            case 16:
                return new TemplateViewHolderOnboarding(constructVw(parent, h70.i.onboarding_card), this.actionHandler);
            case RecyclerViewConstants.LIST_EVENT_DATE_ITEM /* 17 */:
                return new TemplateViewHolderDoubleCard(constructVw(parent, h70.i.template_double_card), this.actionHandler);
            case 18:
                return new TemplateViewHolderCountdownShowcase(constructVw(parent, h70.i.template_countdown_showcase), this.actionHandler);
            case RecyclerViewConstants.LEARN_MORE_ITEM /* 19 */:
                return new TemplateViewHolderShowcaseBanner(constructVw(parent, h70.i.template_showcase_banner), this.actionHandler);
            case 20:
                return new TemplateViewHolderHomeScreenBanner(constructVw(parent, h70.i.template_home_screen_banner), this.actionHandler);
            case 21:
                return new TemplateViewHolderAnimatedImage(constructVw(parent, h70.i.template_animated_image));
            case 22:
                return new TemplateViewHolderHubDisclaimer(constructVw(parent, h70.i.template_hub_disclaimer));
            case 23:
                return new TemplateViewHolderHubMenu(constructVw(parent, h70.i.hub_menu_list_dynamic), this.actionHandler);
            case 24:
                return new TemplateViewHolderHubFeatured(constructVw(parent, h70.i.template_hub_featured), this.actionHandler);
            case 25:
                return new TemplateViewHolderHubTitleAndImage(constructVw(parent, h70.i.template_hub_title_and_image), this.actionHandler);
            case 26:
                return new TemplateViewHolderHubFacility(constructVw(parent, h70.i.template_hub_facility), this.actionHandler);
            case 27:
                return new TemplateViewHolderHubFacilityLarge(constructVw(parent, h70.i.template_hub_facility_large), this.actionHandler);
            case 28:
                return new TemplateViewHolderRecommenderUpcomingVirtualQueue(constructVw(parent, h70.i.template_recommender_upcoming_card), this.actionHandler);
            case 29:
                return new TemplateViewHolderRecommenderOngoingVirtualQueue(constructVw(parent, h70.i.template_recommender_ongoing_card), this.actionHandler);
            case TemplateViewHolderOrderStatus.REDEMPTION_STATUS_30 /* 30 */:
                return new TemplateDLRParkReservations(constructVw(parent, h70.i.template_dlr_reservation_card), this.actionHandler);
            case 31:
                return new TemplateViewHolderVerticalModuleDashboardCard(constructVw(parent, h70.i.template_verticle_module_card), this.actionHandler);
            case 32:
                return new VerticalPassesModuleViewHolder(constructVw(parent, h70.i.template_vertical_passes_module), this.actionHandler);
            case 33:
                return new TemplateViewHolderHubSectionHeader(constructVw(parent, h70.i.template_hub_section_header), this.actionHandler);
            case 34:
                return new TemplateViewHolderMultiCard(constructVw(parent, h70.i.template_hub_multicard), this.actionHandler, 0, 4, null);
            case 35:
                return new TemplateViewHolderHubFeatured(constructVw(parent, h70.i.template_hub_featured), this.actionHandler);
            case 36:
                return new TemplateViewHolderHubShowcase(constructVw(parent, h70.i.template_showcase), this.actionHandler);
            case 37:
                return new TemplateViewHolderMultiCard(constructVw(parent, h70.i.template_hub_multicard), this.actionHandler, h70.i.showcase_n_multicard_carousel_thumb);
            case 38:
                return new TemplateViewHolderMultiCard(constructVw(parent, h70.i.template_hub_multicard), this.actionHandler, h70.i.showcase_n_multicard_navigation_item);
            case 39:
                return new TemplateViewHolderShowcaseLargeVariant1(constructVw(parent, h70.i.template_showcase_large_variant1), this.actionHandler);
            case a0.IMAGE_PADDING /* 40 */:
                return new TemplateViewHolderCarouselCTAs(constructVw(parent, h70.i.template_carousel_cta), this.actionHandler, h70.i.template_carousel_cta_item);
            case 41:
                return new TemplateViewHolderOrderStatus(constructVw(parent, h70.i.template_carousel_container), this.actionHandler, h70.i.template_order_status_card_item);
            case 42:
                return new TemplateViewHolderDasCard(constructVw(parent, h70.i.template_carousel_container), this.actionHandler);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public void onViewAttachedToWindow(@NotNull ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewAttachedToWindow(holder);
        if (holder.getItemIndex() == -1 || holder.getItemIndex() >= getItemCount()) {
            return;
        }
        Object item = getItem(holder.getItemIndex());
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.onViewAttached((CardViewItem) item);
    }

    public void onViewDetachedFromWindow(@NotNull ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewDetachedFromWindow(holder);
        holder.onViewDetached();
    }

    public void onViewRecycled(@NotNull ViewHolder<CardViewItem<?>> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.clearLottieAnimationOnViewRecycled();
    }
}
