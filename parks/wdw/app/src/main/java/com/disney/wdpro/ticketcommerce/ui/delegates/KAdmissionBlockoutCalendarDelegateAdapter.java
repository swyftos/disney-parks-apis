package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.mvp.models.BlockoutDate;
import com.disney.wdpro.ticketcommerce.mvp.utils.BlockoutDateUtilities;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerGroup;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.model.TicketCardBack;
import com.disney.wdpro.ticketcommerce.ui.model.TicketCardFront;
import com.disney.wdpro.ticketcommerce.ui.util.BlockoutDatesLinkClickableSpan;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.disney.wdpro.ticketcommerce.ui.views.PricePerGroupView;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.WebTagHandler;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0002EFB\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u0014J#\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00032\n\u0010\f\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b&\u0010'J/\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0\u0017H\u0002¢\u0006\u0004\b/\u00100J3\u00104\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"012\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00107\u001a\u00060\u0002R\u00020\u00002\u0006\u00106\u001a\u00020\u0015H\u0016¢\u0006\u0004\b7\u00108J#\u00109\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b9\u0010\u0014J#\u0010:\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0003H\u0004¢\u0006\u0004\b:\u0010\u0014J#\u0010;\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b;\u0010\u0014J\u001d\u0010=\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\"2\u0006\u0010<\u001a\u00020\"¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\"2\u0006\u0010<\u001a\u00020\"¢\u0006\u0004\b?\u0010>R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\bR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010D¨\u0006G"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;", "ticketCardListener", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;)V", "Lcom/disney/wdpro/support/accessibility/e;", "accessibilityProvider", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;Lcom/disney/wdpro/support/accessibility/e;)V", "holder", "", "isFlipped", "", "setCardVisibility", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;Z)V", "item", "bindFrontCard", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;)V", "Landroid/view/ViewGroup;", "viewGroup", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerGroup;", "pricePerGroups", "Landroid/content/Context;", "context", "buildPricesPerGroup", "(Landroid/view/ViewGroup;Ljava/util/List;Landroid/content/Context;)V", "bindBackCard", "productType", "setupBackOfBrickDescription", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;)V", "", "getBackOfBrickTitle", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;)Ljava/lang/String;", "admissionBenefits", "bindAdmissionBenefits", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;Ljava/lang/String;)V", "offerName", "linkText", "desription", "Landroid/text/Spanned;", "getBlockoutDatesApplyLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spanned;", "accessibilityList", "buildAccessibilityStringFromList", "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "", "Landroid/content/res/Resources;", "resources", "addPricePerGroupToAccessibilityList", "(Ljava/util/List;Ljava/util/List;Landroid/content/res/Resources;)V", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;", "onBindViewHolder", "bindBlockoutDatesApplyLink", "onBindViewHolderAccessibility", "description", "onBlockoutDatesLinkClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "onBlockoutDatesApplyLinkClicked", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;", "getTicketCardListener", "()Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;", "setTicketCardListener", "Lcom/disney/wdpro/support/accessibility/e;", "TicketViewHolder", "KTicketCardListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KAdmissionBlockoutCalendarDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TicketViewHolder, ProductType>, com.disney.wdpro.commons.adapter.a<TicketViewHolder, ProductType> {

    @Nullable
    private com.disney.wdpro.support.accessibility.e<ProductType> accessibilityProvider;

    @Nullable
    private KTicketCardListener ticketCardListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$KTicketCardListener;", "", "onCardPositionClicked", "", "position", "", "selectedViewYPosition", "onBlockoutDatesLinkClicked", "offername", "", "description", "onBlockoutDatesApplyLinkClicked", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface KTicketCardListener {
        void onBlockoutDatesApplyLinkClicked(@NotNull String offername, @NotNull String description);

        void onBlockoutDatesLinkClicked(@NotNull String offername, @NotNull String description);

        void onCardPositionClicked(int position, int selectedViewYPosition);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010&R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter$TicketViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "", "isTicketConfigurationScreen", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KAdmissionBlockoutCalendarDelegateAdapter;Landroid/view/ViewGroup;Z)V", "Landroid/view/View;", "view", "", "goToTicketConfigurationScreen", "(Landroid/view/View;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardFront;", "ticketCardFront", "Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardFront;", "getTicketCardFront", "()Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardFront;", "Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardBack;", "ticketCardBack", "Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardBack;", "getTicketCardBack", "()Lcom/disney/wdpro/ticketcommerce/ui/model/TicketCardBack;", "Landroid/widget/LinearLayout;", "benefitLayout", "Landroid/widget/LinearLayout;", "getBenefitLayout", "()Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "ticketDescription", "Landroid/widget/TextView;", "getTicketDescription", "()Landroid/widget/TextView;", "ticketDescriptionConfigurationCard", "getTicketDescriptionConfigurationCard", "blockoutDatesLink", "getBlockoutDatesLink", "setBlockoutDatesLink", "(Landroid/widget/TextView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TicketViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout benefitLayout;

        @NotNull
        private TextView blockoutDatesLink;
        final /* synthetic */ KAdmissionBlockoutCalendarDelegateAdapter this$0;

        @NotNull
        private final TicketCardBack ticketCardBack;

        @NotNull
        private final TicketCardFront ticketCardFront;

        @NotNull
        private final TextView ticketDescription;

        @NotNull
        private final TextView ticketDescriptionConfigurationCard;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public TicketViewHolder(@NotNull KAdmissionBlockoutCalendarDelegateAdapter kAdmissionBlockoutCalendarDelegateAdapter, ViewGroup viewGroup) {
            this(kAdmissionBlockoutCalendarDelegateAdapter, viewGroup, false, 2, null);
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(TicketViewHolder ticketViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ticketViewHolder.goToTicketConfigurationScreen(view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(TicketViewHolder ticketViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ticketViewHolder.goToTicketConfigurationScreen(view);
        }

        private final void goToTicketConfigurationScreen(View view) {
            int adapterPosition = getAdapterPosition();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            if (this.this$0.getTicketCardListener() != null) {
                KTicketCardListener ticketCardListener = this.this$0.getTicketCardListener();
                Intrinsics.checkNotNull(ticketCardListener);
                ticketCardListener.onCardPositionClicked(adapterPosition, iArr[1]);
            }
        }

        @NotNull
        public final LinearLayout getBenefitLayout() {
            return this.benefitLayout;
        }

        @NotNull
        public final TextView getBlockoutDatesLink() {
            return this.blockoutDatesLink;
        }

        @NotNull
        public final Context getContext() {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return context;
        }

        @NotNull
        public final TicketCardBack getTicketCardBack() {
            return this.ticketCardBack;
        }

        @NotNull
        public final TicketCardFront getTicketCardFront() {
            return this.ticketCardFront;
        }

        @NotNull
        public final TextView getTicketDescription() {
            return this.ticketDescription;
        }

        @NotNull
        public final TextView getTicketDescriptionConfigurationCard() {
            return this.ticketDescriptionConfigurationCard;
        }

        public final void setBlockoutDatesLink(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.blockoutDatesLink = textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public TicketViewHolder(@NotNull KAdmissionBlockoutCalendarDelegateAdapter kAdmissionBlockoutCalendarDelegateAdapter, ViewGroup viewGroup, boolean z) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = kAdmissionBlockoutCalendarDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.linear_layout_benefit_items);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.benefitLayout = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.blockout_dates_text_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.blockoutDatesLink = (TextView) viewFindViewById2;
            Context context = getContext();
            TicketCardFront ticketCardFront = new TicketCardFront(context, z);
            this.ticketCardFront = ticketCardFront;
            TicketCardBack ticketCardBack = new TicketCardBack(context);
            this.ticketCardBack = ticketCardBack;
            ticketCardBack.getContinueButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KAdmissionBlockoutCalendarDelegateAdapter.TicketViewHolder._init_$lambda$0(this.a, view);
                }
            });
            if (z) {
                ticketCardBack.getContinueButton().setVisibility(8);
            }
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ticketDescription = (TextView) viewFindViewById3;
            View viewFindViewById4 = ticketCardFront.findViewById(R.id.configure_ticket_card_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ticketDescriptionConfigurationCard = (TextView) viewFindViewById4;
            ticketCardFront.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KAdmissionBlockoutCalendarDelegateAdapter.TicketViewHolder._init_$lambda$1(this.a, view);
                }
            });
        }

        public /* synthetic */ TicketViewHolder(KAdmissionBlockoutCalendarDelegateAdapter kAdmissionBlockoutCalendarDelegateAdapter, ViewGroup viewGroup, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(kAdmissionBlockoutCalendarDelegateAdapter, viewGroup, (i & 2) != 0 ? false : z);
        }
    }

    public KAdmissionBlockoutCalendarDelegateAdapter(@Nullable KTicketCardListener kTicketCardListener) {
        this.ticketCardListener = kTicketCardListener;
    }

    private final void addPricePerGroupToAccessibilityList(List<? extends PricePerGroup> pricePerGroups, List<String> accessibilityList, Resources resources) {
        for (PricePerGroup pricePerGroup : pricePerGroups) {
            String ageGroupForAccessibility = TicketCommerceAccessibilityUtils.getAgeGroupForAccessibility(resources, pricePerGroup.getAgeGroup());
            Intrinsics.checkNotNullExpressionValue(ageGroupForAccessibility, "getAgeGroupForAccessibility(...)");
            accessibilityList.add(ageGroupForAccessibility);
            String formattedPrice = pricePerGroup.getFormattedPrice();
            Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
            accessibilityList.add(formattedPrice);
        }
    }

    private final void bindAdmissionBenefits(TicketViewHolder holder, String admissionBenefits) {
        holder.getBenefitLayout().removeAllViews();
        Context context = holder.getContext();
        if (admissionBenefits != null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_admission_benefit, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewInflate;
            textView.setText(TextUtils.createSpannedFromHtml(admissionBenefits, new WebTagHandler()));
            holder.getBenefitLayout().addView(textView);
        }
    }

    private final void bindBackCard(TicketViewHolder holder, ProductType item) {
        if (!y.b(item.getTicketDaysText())) {
            holder.getTicketCardBack().setTicketDaysText(item.getTicketDaysText());
        }
        holder.getTicketCardBack().setTitle(getBackOfBrickTitle(item));
        setupBackOfBrickDescription(item, holder);
        TicketCardBack ticketCardBack = holder.getTicketCardBack();
        List<PricePerGroup> pricesPerGroup = item.getPricesPerGroup();
        Intrinsics.checkNotNullExpressionValue(pricesPerGroup, "getPricesPerGroup(...)");
        buildPricesPerGroup(ticketCardBack, pricesPerGroup, holder.getContext());
    }

    private final void bindFrontCard(TicketViewHolder holder, ProductType item) {
        if (y.b(item.getTicketDaysText())) {
            holder.getTicketCardFront().hideTicketDaysText();
        } else {
            holder.getTicketCardFront().setTicketDays(item.getTicketDaysText());
        }
        holder.getTicketCardFront().setTitle(item.getTitle());
        TicketCardFront ticketCardFront = holder.getTicketCardFront();
        List<PricePerGroup> pricesPerGroup = item.getPricesPerGroup();
        Intrinsics.checkNotNullExpressionValue(pricesPerGroup, "getPricesPerGroup(...)");
        buildPricesPerGroup(ticketCardFront, pricesPerGroup, holder.getContext());
    }

    private final String buildAccessibilityStringFromList(Context context, List<String> accessibilityList) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        Iterator<String> it = accessibilityList.iterator();
        while (it.hasNext()) {
            dVar.m(it.next());
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void buildPricesPerGroup(ViewGroup viewGroup, List<? extends PricePerGroup> pricePerGroups, Context context) {
        boolean z = viewGroup instanceof TicketCardFront;
        if (z) {
            ((TicketCardFront) viewGroup).removePricePerGroup();
        } else {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.TicketCardBack");
            ((TicketCardBack) viewGroup).removePricePerGroup();
        }
        for (PricePerGroup pricePerGroup : pricePerGroups) {
            PricePerGroupView pricePerGroupView = new PricePerGroupView(context);
            pricePerGroupView.setAgeGroup(pricePerGroup.getAgeGroup());
            if (z) {
                ((TicketCardFront) viewGroup).addPricePerGroup(pricePerGroupView);
                pricePerGroupView.setPrice(pricePerGroup.getPriceDifference() != null ? pricePerGroup.getPriceDifference() : pricePerGroup.getFormattedPrice());
                if (pricePerGroup.getPriceDifferenceDescription() != null) {
                    pricePerGroupView.setStepperPrice(pricePerGroup.getPriceDifferenceDescription());
                }
            } else {
                View viewFindViewById = pricePerGroupView.findViewById(R.id.price_per_group_layout);
                Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
                ((LinearLayout) viewFindViewById).setGravity(8388611);
                pricePerGroupView.setPrice(pricePerGroup.getFormattedPrice());
                pricePerGroupView.findViewById(R.id.price_per_group_layout).setPadding(0, 0, 0, (int) context.getResources().getDimension(R.dimen.margin_small));
                ((TicketCardBack) viewGroup).addPricePerGroup(pricePerGroupView);
            }
        }
    }

    private final String getBackOfBrickTitle(ProductType productType) {
        String title;
        String str;
        BlockoutDate blockoutDate = productType.getBlockoutDate();
        if (y.b(blockoutDate.getBackOfBrickTitle())) {
            title = productType.getTitle();
            str = "getTitle(...)";
        } else {
            title = blockoutDate.getBackOfBrickTitle();
            str = "getBackOfBrickTitle(...)";
        }
        Intrinsics.checkNotNullExpressionValue(title, str);
        return title;
    }

    private final Spanned getBlockoutDatesApplyLink(Context context, String offerName, String linkText, String desription) {
        Spannable spannableCreateClickableSpannableFromHtml = TextUtils.createClickableSpannableFromHtml(linkText, 0, linkText.length(), new BlockoutDatesLinkClickableSpan(context, offerName, desription, new BlockoutDatesLinkClickableSpan.LinkEvent() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.h
            @Override // com.disney.wdpro.ticketcommerce.ui.util.BlockoutDatesLinkClickableSpan.LinkEvent
            public final void onSpanClicked(String str, String str2) {
                KAdmissionBlockoutCalendarDelegateAdapter.getBlockoutDatesApplyLink$lambda$0(this.a, str, str2);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(spannableCreateClickableSpannableFromHtml, "createClickableSpannableFromHtml(...)");
        return spannableCreateClickableSpannableFromHtml;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBlockoutDatesApplyLink$lambda$0(KAdmissionBlockoutCalendarDelegateAdapter kAdmissionBlockoutCalendarDelegateAdapter, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "offerName");
        Intrinsics.checkNotNullParameter(str2, "description");
        kAdmissionBlockoutCalendarDelegateAdapter.onBlockoutDatesApplyLinkClicked(str, str2);
    }

    private final void setCardVisibility(TicketViewHolder holder, boolean isFlipped) {
        holder.getTicketCardBack().setVisibility(isFlipped ? 0 : 8);
        holder.getTicketCardFront().setVisibility(isFlipped ? 8 : 0);
    }

    private final void setupBackOfBrickDescription(ProductType productType, TicketViewHolder holder) {
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        BlockoutDate blockoutDate = productType.getBlockoutDate();
        if (!BlockoutDateUtilities.isBackOfBrickLinkEnabled(blockoutDate)) {
            holder.getTicketCardBack().setDisclaimerPolicies(TextUtils.createSpannedFromHtml(y.b(blockoutDate.getBackOfBrickBody()) ? productType.getBackDescription() : blockoutDate.getBackOfBrickBody()));
            return;
        }
        String backOfBrickBody = blockoutDate.getBackOfBrickBody();
        Intrinsics.checkNotNullExpressionValue(backOfBrickBody, "getBackOfBrickBody(...)");
        String linkText = blockoutDate.getLinkText();
        Intrinsics.checkNotNullExpressionValue(linkText, "getLinkText(...)");
        String strReplace$default = StringsKt.replace$default(backOfBrickBody, BlockoutDate.LINK_TEXT_TOKEN, linkText, false, 4, (Object) null);
        String string = TextUtils.createSpannedFromHtml(strReplace$default).toString();
        Pattern patternCompile = Pattern.compile(blockoutDate.getLinkText());
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Matcher matcher = patternCompile.matcher(lowerCase);
        if (matcher.find()) {
            BlockoutDatesLinkClickableSpan blockoutDatesLinkClickableSpan = new BlockoutDatesLinkClickableSpan(context, TextUtils.createSpannedFromHtml(getBackOfBrickTitle(productType)).toString(), blockoutDate.getBackOfBrickDescription(), new BlockoutDatesLinkClickableSpan.LinkEvent() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.i
                @Override // com.disney.wdpro.ticketcommerce.ui.util.BlockoutDatesLinkClickableSpan.LinkEvent
                public final void onSpanClicked(String str, String str2) {
                    KAdmissionBlockoutCalendarDelegateAdapter.setupBackOfBrickDescription$lambda$0(this.a, str, str2);
                }
            });
            Spannable spannableCreateClickableSpannableFromHtml = TextUtils.createClickableSpannableFromHtml(strReplace$default, matcher.start(), matcher.end(), blockoutDatesLinkClickableSpan);
            Intrinsics.checkNotNullExpressionValue(spannableCreateClickableSpannableFromHtml, "createClickableSpannableFromHtml(...)");
            holder.getTicketCardBack().setDisclaimerPolicies(spannableCreateClickableSpannableFromHtml);
            holder.getTicketCardBack().setAccessibilityPolicies(blockoutDatesLinkClickableSpan);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBackOfBrickDescription$lambda$0(KAdmissionBlockoutCalendarDelegateAdapter kAdmissionBlockoutCalendarDelegateAdapter, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "offerName");
        Intrinsics.checkNotNullParameter(str2, "description");
        kAdmissionBlockoutCalendarDelegateAdapter.onBlockoutDatesLinkClicked(str, str2);
    }

    protected final void bindBlockoutDatesApplyLink(@NotNull TicketViewHolder holder, @NotNull ProductType productType) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(productType, "productType");
        boolean zIsLinkApplyEnabled = BlockoutDateUtilities.isLinkApplyEnabled(productType.getBlockoutDate());
        if (zIsLinkApplyEnabled) {
            String string = holder.getBlockoutDatesLink().getText().toString();
            Context context = holder.getContext();
            String string2 = TextUtils.createSpannedFromHtml(productType.getTitle()).toString();
            String description = productType.getBlockoutDate().getDescription();
            Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
            holder.getBlockoutDatesLink().setText(getBlockoutDatesApplyLink(context, string2, string, description));
            holder.getBlockoutDatesLink().setMovementMethod(LinkMovementMethod.getInstance());
        }
        holder.getBlockoutDatesLink().setVisibility(zIsLinkApplyEnabled ? 0 : 8);
    }

    @Nullable
    protected final KTicketCardListener getTicketCardListener() {
        return this.ticketCardListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void onBlockoutDatesApplyLinkClicked(@NotNull String offerName, @NotNull String description) {
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(description, "description");
        KTicketCardListener kTicketCardListener = this.ticketCardListener;
        Intrinsics.checkNotNull(kTicketCardListener);
        kTicketCardListener.onBlockoutDatesApplyLinkClicked(offerName, description);
    }

    public final void onBlockoutDatesLinkClicked(@NotNull String offerName, @NotNull String description) {
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(description, "description");
        KTicketCardListener kTicketCardListener = this.ticketCardListener;
        Intrinsics.checkNotNull(kTicketCardListener);
        kTicketCardListener.onBlockoutDatesLinkClicked(offerName, description);
    }

    protected final void setTicketCardListener(@Nullable KTicketCardListener kTicketCardListener) {
        this.ticketCardListener = kTicketCardListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KAdmissionBlockoutCalendarDelegateAdapter(@Nullable KTicketCardListener kTicketCardListener, @NotNull com.disney.wdpro.support.accessibility.e<ProductType> eVar) {
        this(kTicketCardListener);
        Intrinsics.checkNotNullParameter(eVar, "accessibilityProvider");
        this.accessibilityProvider = eVar;
    }

    public void onBindViewHolderAccessibility(@NotNull TicketViewHolder holder, @NotNull ProductType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Resources resources = context.getResources();
        if (!item.isConfigurationScreenCard()) {
            ArrayList arrayListI = q1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            String ticketDaysText = holder.getTicketCardFront().getTicketDaysText();
            Intrinsics.checkNotNullExpressionValue(ticketDaysText, "getTicketDaysText(...)");
            arrayListI.add(ticketDaysText);
            String title = holder.getTicketCardFront().getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            arrayListI.add(title);
            List<PricePerGroup> pricesPerGroup = item.getPricesPerGroup();
            Intrinsics.checkNotNullExpressionValue(pricesPerGroup, "getPricesPerGroup(...)");
            Intrinsics.checkNotNull(resources);
            addPricePerGroupToAccessibilityList(pricesPerGroup, arrayListI, resources);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
            dVar.f(holder.getTicketCardFront().getTitle());
            dVar.m(context.getString(R.string.ticket_sales_more_details_accessibility));
            dVar.m(context.getString(R.string.ticket_sales_more_details_state_collapsed));
            holder.getTicketCardFront().getRotationView().setContentDescription(dVar.toString());
        }
        ArrayList arrayListI2 = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        String ticketDayText = holder.getTicketCardBack().getTicketDayText();
        Intrinsics.checkNotNullExpressionValue(ticketDayText, "getTicketDayText(...)");
        arrayListI2.add(ticketDayText);
        String title2 = holder.getTicketCardBack().getTitle();
        Intrinsics.checkNotNullExpressionValue(title2, "getTitle(...)");
        arrayListI2.add(title2);
        String disclaimerPolicies = holder.getTicketCardBack().getDisclaimerPolicies();
        Intrinsics.checkNotNullExpressionValue(disclaimerPolicies, "getDisclaimerPolicies(...)");
        arrayListI2.add(disclaimerPolicies);
        List<PricePerGroup> pricesPerGroup2 = item.getPricesPerGroup();
        Intrinsics.checkNotNullExpressionValue(pricesPerGroup2, "getPricesPerGroup(...)");
        Intrinsics.checkNotNull(resources);
        addPricePerGroupToAccessibilityList(pricesPerGroup2, arrayListI2, resources);
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(context);
        dVar2.m(context.getString(R.string.ticket_sales_return_accessibility));
        dVar2.m(context.getString(R.string.ticket_sales_returns_state_expanded));
        holder.getTicketCardBack().getRotationView().setContentDescription(dVar2.toString());
        View viewFindViewById = holder.getTicketCardBack().findViewById(R.id.layout_back_card_view);
        Intrinsics.checkNotNull(context);
        com.disney.wdpro.support.util.b.C(viewFindViewById, new String[]{buildAccessibilityStringFromList(context, arrayListI2)});
    }

    @NotNull
    public TicketViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TicketViewHolder(this, parent, false, 2, null);
    }

    public void onBindViewHolder(@NotNull TicketViewHolder holder, @NotNull ProductType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        bindBackCard(holder, item);
        bindFrontCard(holder, item);
        bindAdmissionBenefits(holder, item.getAdmissionBenefits());
        bindBlockoutDatesApplyLink(holder, item);
        if (!item.isConfigurationScreenCard()) {
            holder.getTicketDescription().setText(TextUtils.createSpannedFromHtml(item.getDescription().toString(), new WebTagHandler()));
        }
        setCardVisibility(holder, item.isFlipped());
    }
}
