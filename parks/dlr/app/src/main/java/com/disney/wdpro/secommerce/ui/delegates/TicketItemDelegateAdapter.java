package com.disney.wdpro.secommerce.ui.delegates;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.ui.linkhelper.RichTextView;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.PricePerAgeGroup;
import com.disney.wdpro.secommerce.ui.views.PricePerGroupView;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.ImageUtil;
import com.disney.wdpro.secommerce.util.TextUtils;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.model.Affiliations;
import com.google.common.base.y;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class TicketItemDelegateAdapter implements com.disney.wdpro.commons.adapter.c<BrickViewHolder, BrickItem> {
    private boolean configurationScreen = true;
    private int currentBrickCount;
    private boolean isUserAuthenticated;
    private LearnMoreClickListener learnMoreListener;
    private String priceHeaderStatusText;
    private String selectedAffiliation;
    private SpecialEventCommerceConfiguration specialEventCommerceConfiguration;
    private SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;
    private TicketBrickListener ticketBrickListener;
    private List<String> userAffiliationList;

    public class BrickViewHolder extends RecyclerView.g0 implements View.OnClickListener {
        public TextView adultPricing;
        public TextView adultPricingHeader;
        public BrickItem brickItem;
        public TextView childPricing;
        public TextView childPricingHeader;
        public LinearLayout datePricingHeader;
        public TextView description;
        public LinearLayout descriptionAndLearnMoreView;
        public RichTextView eventDate;
        public ImageView eventImage;
        public TextView eventName;
        public LinearLayout eventTitle;
        public CardView layoutFrontCard;
        public TextView learnMoreCTA;
        public TextView parkName;
        public LinearLayout priceGroup;
        public TextView priceHeaderStatus;
        public LinearLayout pricingDateGroup;
        public String ticketAffiliation;
        public View viewFront;

        public BrickViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.special_event_ticket_brick_view_item, viewGroup, false));
            this.layoutFrontCard = ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_front_card);
            this.eventTitle = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_event_title);
            this.eventName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_event_name);
            this.parkName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_park_name);
            this.eventDate = (RichTextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_scheduled_date);
            this.datePricingHeader = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.date_pricing_header);
            this.priceHeaderStatus = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_price_header_status);
            this.childPricing = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_child_price);
            this.adultPricing = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_adult_price);
            this.adultPricingHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_adult_price_header);
            this.childPricingHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_child_price_header);
            this.eventImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_image);
            this.priceGroup = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_price_group);
            this.viewFront = ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_front);
            this.descriptionAndLearnMoreView = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_description_and_learn_more_cta);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_view_description);
            this.learnMoreCTA = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_ticket_brick_learn_more_cta);
            this.pricingDateGroup = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_pricing_date_group);
            this.layoutFrontCard.setOnClickListener(this);
            if (TicketItemDelegateAdapter.this.configurationScreen) {
                this.learnMoreCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.delegates.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$new$0(view);
                    }
                });
                this.pricingDateGroup.setVisibility(8);
                customAccessibilityContentDescription(this.layoutFrontCard);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            if (TicketItemDelegateAdapter.this.learnMoreListener == null || getAdapterPosition() == -1) {
                return;
            }
            TicketItemDelegateAdapter.this.learnMoreListener.openDetails();
        }

        public void customAccessibilityContentDescription(View view) {
            r0.n0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.secommerce.ui.delegates.TicketItemDelegateAdapter.BrickViewHolder.1
                public void onInitializeAccessibilityNodeInfo(View view2, j jVar) {
                    super.onInitializeAccessibilityNodeInfo(view2, jVar);
                    jVar.h0(j.a.i);
                    jVar.r0(false);
                    jVar.u0(BrickViewHolder.this.eventTitle.getContentDescription());
                }
            });
        }

        public Context getContext() {
            return ((RecyclerView.g0) this).itemView.getContext();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            if (TicketItemDelegateAdapter.this.ticketBrickListener != null) {
                TicketItemDelegateAdapter.this.ticketBrickListener.onBrickPositionClicked(adapterPosition, iArr[1]);
            }
        }

        public void populate(BrickItem brickItem) {
            boolean z;
            String text;
            this.brickItem = brickItem;
            String ticketStatus = brickItem.getTicketStatus();
            this.ticketAffiliation = TicketItemDelegateAdapter.this.configurationScreen ? TicketItemDelegateAdapter.this.selectedAffiliation : TicketItemDelegateAdapter.this.getTicketAvailableAffiliation(brickItem);
            if (ticketStatus.equals(SpecialEventCommerceConstants.NOT_MARKETABLE)) {
                z = false;
            } else {
                z = true;
                switch (ticketStatus) {
                    case "SOLD_OUT":
                        TicketItemDelegateAdapter.this.priceHeaderStatusText = brickItem.getSoldOutLabelString();
                        break;
                    case "NOT_AVAILABLE":
                        TicketItemDelegateAdapter.this.priceHeaderStatusText = brickItem.getNotAvailableLabelString();
                        break;
                    case "COMING_SOON":
                        TicketItemDelegateAdapter.this.priceHeaderStatusText = brickItem.getComingSoonLabelString();
                        break;
                    case "SELLABLE":
                        if (!com.disney.wdpro.commons.utils.d.b(brickItem.getLowestPricesByAffiliationMap()) && !com.disney.wdpro.commons.utils.d.b(brickItem.getLowestPriceCalendarMap())) {
                            TicketItemDelegateAdapter.this.priceHeaderStatusText = brickItem.getPricesPlusTaxFromLabel();
                            TicketItemDelegateAdapter.this.buildPricePerGroup(this.priceGroup, brickItem.getLowestPricesByAffiliationMap().get(this.ticketAffiliation), brickItem.getAdultLabelString(), brickItem.getChildLabelString(), brickItem.getChildLabelAccessibilityString(), brickItem.getAllAgesLabelString(), getContext());
                            break;
                        } else {
                            TicketItemDelegateAdapter.this.priceHeaderStatusText = brickItem.getComingSoonLabelString();
                            ticketStatus = SpecialEventCommerceConstants.COMING_SOON;
                            break;
                        }
                        break;
                }
                ImageUtil.loadImage(this.eventImage, brickItem.getEventImageURL(), R.drawable.card_placeholder);
                this.eventName.setText(brickItem.getEventName());
                if (brickItem.getParkName() == null || y.b(brickItem.getParkName().getText())) {
                    this.parkName.setVisibility(8);
                } else {
                    this.parkName.setText(brickItem.getParkName().getText());
                    this.parkName.setVisibility(0);
                }
                this.priceHeaderStatus.setText(TicketItemDelegateAdapter.this.priceHeaderStatusText);
                this.priceGroup.setVisibility(8);
                this.eventDate.setMovementMethod(LinkMovementMethod.getInstance());
                if (brickItem.getMobileListDescription() != null) {
                    this.eventDate.setText(TextUtils.createLinkifySpannableFromString(brickItem.getMobileListDescription().getText()));
                } else if (brickItem.getListDescription() != null) {
                    this.eventDate.setText(TextUtils.createLinkifySpannableFromString(brickItem.getListDescription().getText()));
                } else if (!y.b(brickItem.getEventStartDate()) && !y.b(brickItem.getEventEndDate())) {
                    this.eventDate.setText(DateTimeUtil.getFormattedSpecialEventDates(brickItem.getEventStartDate(), brickItem.getEventEndDate(), brickItem.getSelectDatesLabelString(), brickItem.getSelectDatesRangeLabelString(), TicketItemDelegateAdapter.this.specialEventCommerceConfiguration.getThemePark().getLocale()));
                }
                if (ticketStatus.equals(SpecialEventCommerceConstants.SELLABLE)) {
                    this.priceGroup.setVisibility(0);
                }
                ((RecyclerView.g0) this).itemView.setTag(brickItem);
                if (TicketItemDelegateAdapter.this.configurationScreen) {
                    if (brickItem.getLearnMore() != null) {
                        text = TextUtils.stringSplitter(brickItem.getLearnMore().getText(), SpecialEventCommerceConstants.SPLITTER_START)[0];
                    } else {
                        text = brickItem.getDescription() != null ? brickItem.getDescription().getText() : null;
                    }
                    String text2 = brickItem.getLearnMoreLink() != null ? brickItem.getLearnMoreLink().getText() : brickItem.getLearnMoreLabelString();
                    if (!y.b(text)) {
                        this.description.setText(TextUtils.createSpannedFromHtml(text).toString().trim());
                        this.learnMoreCTA.setText(text2);
                        com.disney.wdpro.facility.flex.b.g(this.learnMoreCTA, brickItem.getLearnMoreAccessibilityLabelString().replace("[event]", this.eventName.getText().toString()));
                        this.viewFront.setBackgroundColor(getContext().getResources().getColor(R.color.panel_gray));
                        this.descriptionAndLearnMoreView.setVisibility(0);
                    }
                }
                if (com.disney.wdpro.facility.flex.b.r(((RecyclerView.g0) this).itemView.getContext()).t()) {
                    setupContentDescription();
                }
            }
            this.layoutFrontCard.setVisibility(z ? 0 : 8);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void setBrickViewElementsAccessibilityFocus(boolean z) {
            this.eventImage.setFocusable(z);
            this.eventImage.setImportantForAccessibility(1);
            this.eventTitle.setFocusable(z);
            this.eventTitle.setImportantForAccessibility(1);
            this.eventDate.setFocusable(z);
            this.eventDate.setImportantForAccessibility(1);
            this.datePricingHeader.setFocusable(z);
            this.datePricingHeader.setImportantForAccessibility(1);
            this.priceHeaderStatus.setImportantForAccessibility(1);
            this.description.setFocusable(z);
            this.learnMoreCTA.setFocusable(z);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:50:0x019d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x01d2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x0200 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x01a5 A[SYNTHETIC] */
        public void setupContentDescription() {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext());
            if (TicketItemDelegateAdapter.this.configurationScreen) {
                setBrickViewElementsAccessibilityFocus(true);
                dVar.f(this.eventName.getText().toString());
                dVar.m(this.parkName.getText().toString());
                this.eventTitle.setContentDescription(dVar.toString());
                this.eventImage.setContentDescription(this.brickItem.getEventImageAlt());
                com.disney.wdpro.facility.flex.b.g(this.learnMoreCTA, this.brickItem.getLearnMoreAccessibilityLabelString().replace("[event]", this.eventName.getText().toString()));
                return;
            }
            dVar.f(((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.special_event_header_title));
            if (TicketItemDelegateAdapter.this.isUserAuthenticated) {
                dVar.j(getAdapterPosition() + 1, TicketItemDelegateAdapter.this.currentBrickCount);
            } else {
                dVar.j(getAdapterPosition() - 1, TicketItemDelegateAdapter.this.currentBrickCount);
            }
            dVar.f(this.brickItem.getEventImageAlt());
            dVar.m(this.parkName.getText().toString());
            dVar.m(this.eventName.getText().toString());
            dVar.m(this.eventDate.getText().toString());
            if (!TicketItemDelegateAdapter.this.priceHeaderStatusText.equals(this.brickItem.getPricesPlusTaxFromLabel())) {
                this.priceHeaderStatus.setImportantForAccessibility(1);
                TextView textView = this.priceHeaderStatus;
                com.disney.wdpro.facility.flex.b.g(textView, textView.getText().toString());
                this.eventImage.setContentDescription(dVar.toString());
                return;
            }
            dVar.m(this.priceHeaderStatus.getText().toString());
            if (!com.disney.wdpro.commons.utils.d.a(this.brickItem.getLowestPricesByAffiliationMap().get(this.ticketAffiliation)) && !this.brickItem.getLowestPricesByAffiliationMap().get(this.ticketAffiliation).isEmpty() && !y.b(this.brickItem.getEventStartDate()) && !y.b(this.brickItem.getEventEndDate()) && this.brickItem.isSellable()) {
                for (PricePerAgeGroup pricePerAgeGroup : this.brickItem.getLowestPricesByAffiliationMap().get(this.ticketAffiliation)) {
                    String ageGroup = pricePerAgeGroup.getAgeGroup();
                    ageGroup.getClass();
                    byte b = -1;
                    switch (ageGroup) {
                        case "allAges":
                            b = 0;
                        case "adult":
                            b = 1;
                        case "child":
                            b = 2;
                        default:
                            switch (b) {
                                case 0:
                                    dVar.m(this.brickItem.getAllAgesLabelString());
                                    dVar.m(String.format(((RecyclerView.g0) this).itemView.getContext().getString(R.string.ticket_brick_price_prefix), pricePerAgeGroup.getPricing().getSubtotal().toPlainString()));
                                    break;
                                case 1:
                                    dVar.m(this.brickItem.getAdultLabelString());
                                    dVar.m(String.format(((RecyclerView.g0) this).itemView.getContext().getString(R.string.ticket_brick_price_prefix), pricePerAgeGroup.getPricing().getSubtotal().toPlainString()));
                                    break;
                                case 2:
                                    dVar.m(this.brickItem.getChildLabelAccessibilityString());
                                    dVar.m(String.format(((RecyclerView.g0) this).itemView.getContext().getString(R.string.ticket_brick_price_prefix), pricePerAgeGroup.getPricing().getSubtotal().toPlainString()));
                                    break;
                                default:
                                    throw new RuntimeException("Cannot determine age group text!");
                            }
                    }
                }
            }
            this.eventImage.setContentDescription(dVar.toString());
            ImageView imageView = this.eventImage;
            com.disney.wdpro.facility.flex.b.g(imageView, imageView.getContentDescription().toString());
        }
    }

    public interface LearnMoreClickListener {
        void openDetails();
    }

    public interface TicketBrickListener {
        void onBrickPositionClicked(int i, int i2);
    }

    public TicketItemDelegateAdapter(TicketBrickListener ticketBrickListener, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, List<String> list) {
        this.ticketBrickListener = ticketBrickListener;
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.userAffiliationList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildPricePerGroup(LinearLayout linearLayout, List<PricePerAgeGroup> list, String str, String str2, String str3, String str4, Context context) {
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        if (list != null) {
            int i = 0;
            for (PricePerAgeGroup pricePerAgeGroup : list) {
                PricePerGroupView pricePerGroupView = new PricePerGroupView(context, i);
                pricePerGroupView.setPrice(pricePerAgeGroup.getPricing().getSubtotal().toPlainString());
                pricePerGroupView.setAgeGroup(pricePerAgeGroup.getAgeGroup(), str, str2, str3, str4, this.configurationScreen);
                linearLayout.addView(pricePerGroupView);
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTicketAvailableAffiliation(BrickItem brickItem) {
        BigDecimal price = BigDecimal.ZERO;
        List<String> list = this.userAffiliationList;
        String key = SpecialEventCommerceConstants.STD_GST;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (brickItem.getTicketAffiliations().contains(it.next().replace(Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue(), SpecialEventCommerceConstants.APH))) {
                    Map<String, List<PricePerAgeGroup>> lowestPricesByAffiliationMap = brickItem.getLowestPricesByAffiliationMap();
                    if (!com.disney.wdpro.commons.utils.d.b(lowestPricesByAffiliationMap)) {
                        for (Map.Entry<String, List<PricePerAgeGroup>> entry : lowestPricesByAffiliationMap.entrySet()) {
                            for (PricePerAgeGroup pricePerAgeGroup : entry.getValue()) {
                                if (!pricePerAgeGroup.getAgeGroup().equals(SpecialEventCommerceConstants.CHILD) && (price.equals(BigDecimal.ZERO) || pricePerAgeGroup.getPrice().floatValue() < price.floatValue())) {
                                    price = pricePerAgeGroup.getPrice();
                                    key = entry.getKey();
                                }
                            }
                        }
                    }
                }
            }
        }
        return key;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setSelectedAffiliation(String str) {
        this.selectedAffiliation = str;
    }

    public void setTicketBrickItemCount(int i, boolean z, List<String> list) {
        this.currentBrickCount = i;
        this.isUserAuthenticated = z;
        this.userAffiliationList = list;
    }

    public BrickViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new BrickViewHolder(viewGroup);
    }

    public void onBindViewHolder(BrickViewHolder brickViewHolder, BrickItem brickItem) {
        brickViewHolder.populate(brickItem);
    }

    public TicketItemDelegateAdapter(LearnMoreClickListener learnMoreClickListener, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, String str) {
        this.learnMoreListener = learnMoreClickListener;
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.selectedAffiliation = str;
    }
}
