package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.SimpleCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.FullPaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.QuantitySelectorItem;
import com.disney.wdpro.apcommerce.ui.model.ReviewImportantDetailsCheckboxItem;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.google.common.base.t;
import com.google.common.collect.e0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AnnualPassPaymentOptionAdapter extends BasePaymentOptionAdapter implements PartyMixDelegateAdapter.PartyMixDelegateListener, ReviewImportantDetailsCheckboxDelegateAdapter.ReviewImportantDetailsCheckboxListener {
    private static final int DELEGATES_INIT_SIZE = 7;
    private static final String DVC_ID = "DVC";
    private static final int DVC_MAX_SELECTED_PASSES = 8;
    private static final String SORCERER_PASS_TYPE_ID = "disney-sorcerer-pass";
    private String affiliationId;
    private APCommerceResourceProvider apCommerceResourceProvider;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private BaseCardDelegateAdapter.AnnualPassCardListener cardListener;
    private FullPaymentOptionItem fullPaymentOptionItem;
    private boolean hasTriggeredAtLastCount;
    private boolean isWDW;
    private ArrayList<Integer> itemSelectorIndeces;
    private AnnualPassPaymentOptionListener listener;
    private final PassesResourceManager passesResourceManager;
    private MultiplePaymentOption paymentOptionItem;
    private RecyclerView recyclerView;
    private RemoteConfiguration remoteConfiguration;
    private ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem;
    private String selectedProductTypeId;

    public interface AnnualPassPaymentOptionListener extends BasePaymentOptionAdapter.PaymentOptionAdapterListener {
        void onPartyTicketSelectorChange(QuantitySelectorItem quantitySelectorItem);

        void onPaymentTypeChanged(boolean z);

        void onResidentCheckboxCheckedChange(boolean z);

        void onReviewImportantDetailsCheckedChange(boolean z);

        void onReviewImportantDetailsLinkClick();
    }

    public AnnualPassPaymentOptionAdapter(AnnualPassPaymentOptionListener annualPassPaymentOptionListener, BaseCardDelegateAdapter.AnnualPassCardListener annualPassCardListener, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, boolean z) {
        super(annualPassPaymentOptionListener, passesResourceManager);
        this.hasTriggeredAtLastCount = false;
        this.selectedProductTypeId = "";
        this.cardListener = annualPassCardListener;
        this.listener = annualPassPaymentOptionListener;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.isWDW = z;
        initDelegates();
    }

    private boolean isPartyMixNotEmpty() {
        return e0.p(((e) this).items).d(new t<g>() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.AnnualPassPaymentOptionAdapter.1
            public boolean apply(g gVar) {
                return gVar != null && gVar.getViewType() == 500 && ((QuantitySelectorItem) gVar).getValue() > 0;
            }
        });
    }

    private boolean isReviewImportantDetailsAccepted() {
        ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem = this.reviewImportantDetailsCheckboxItem;
        return reviewImportantDetailsCheckboxItem == null || reviewImportantDetailsCheckboxItem.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initPartyMix$0(int i) {
        return ((e) this).items.get(i) instanceof QuantitySelectorItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$updateDVCQuantityLimit$1(Integer num) {
        return ((QuantitySelectorItem) ((e) this).items.get(num.intValue())).getValue();
    }

    private void updateDVCQuantityLimit() {
        if (this.affiliationId.equals(DVC_ID) && this.selectedProductTypeId.equals(SORCERER_PASS_TYPE_ID) && this.isWDW) {
            int iSum = this.itemSelectorIndeces.stream().mapToInt(new ToIntFunction() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.a
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return this.a.lambda$updateDVCQuantityLimit$1((Integer) obj);
                }
            }).sum();
            if (iSum == 0 || this.hasTriggeredAtLastCount) {
                this.hasTriggeredAtLastCount = false;
                updatePlusButtonEnable(true);
            } else if (iSum >= 8) {
                this.hasTriggeredAtLastCount = true;
                updatePlusButtonEnable(false);
            }
        }
    }

    private void updatePlusButtonEnable(boolean z) {
        for (int i = 0; i < ((e) this).items.size(); i++) {
            RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(i);
            if (g0VarFindViewHolderForAdapterPosition instanceof PartyMixDelegateAdapter.PartyMixViewHolder) {
                ((PartyMixDelegateAdapter.PartyMixViewHolder) g0VarFindViewHolderForAdapterPosition).updatePlusButtonEnabled(z);
            }
        }
    }

    public void addAnnualPass(AnnualPassItem annualPassItem) {
        if (annualPassItem == null) {
            return;
        }
        this.selectedProductTypeId = annualPassItem.getProductTypeId();
        addViewTypeOnceAndNotify(annualPassItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter
    protected int getDelegatesInitialSize() {
        return 7;
    }

    protected void initDelegates() {
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(500, new PartyMixDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.ANNUAL_PASS_ITEM, new SimpleCardDelegateAdapter(R.layout.item_annual_pass_select_payment_card, this.cardListener, this.passesResourceManager, this.remoteConfiguration, this.appVersionUtils));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.FULL_PAYMENT_ITEM, new FullPaymentDelegateAdapter(this.passesResourceManager, this.analyticsCommerceFlow));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.REVIEW_IMPORTANT_DETAILS_CHECKBOX_ITEM, new ReviewImportantDetailsCheckboxDelegateAdapter(this));
    }

    public void initPartyMix(List<QuantitySelectorItem> list) {
        TitleAndDescriptionTextItem titleAndDescriptionTextItem = new TitleAndDescriptionTextItem();
        if (this.analyticsCommerceFlow == AnalyticsCommerceFlow.AP_RENEW) {
            titleAndDescriptionTextItem.setTitle(this.passesResourceManager.getRenewalsPassDetails("title"));
            titleAndDescriptionTextItem.setDescription(this.passesResourceManager.getRenewalsPassDetails("description"));
        } else {
            titleAndDescriptionTextItem.setTitle(this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.SELECT_NUMBER_OF_PASSES));
            titleAndDescriptionTextItem.setDescription(this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.CHILDREN_UNDER_THREE_LABEL));
        }
        ((e) this).items.add(titleAndDescriptionTextItem);
        ((e) this).items.addAll(list);
        this.itemSelectorIndeces = (ArrayList) IntStream.range(0, ((e) this).items.size()).filter(new IntPredicate() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.b
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return this.a.lambda$initPartyMix$0(i);
            }
        }).boxed().collect(Collectors.toCollection(new Supplier() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        }));
        updateDVCQuantityLimit();
    }

    public void initPaymentOptions(PaymentOptionItem paymentOptionItem) {
        if (paymentOptionItem instanceof MultiplePaymentOption) {
            MultiplePaymentOption multiplePaymentOption = (MultiplePaymentOption) paymentOptionItem;
            this.paymentOptionItem = multiplePaymentOption;
            this.isPayMonthly = multiplePaymentOption.isPayMonthly();
            super.initPaymentOptions(this.paymentOptionItem);
            return;
        }
        if (paymentOptionItem instanceof FullPaymentOptionItem) {
            FullPaymentOptionItem fullPaymentOptionItem = (FullPaymentOptionItem) paymentOptionItem;
            this.fullPaymentOptionItem = fullPaymentOptionItem;
            ((e) this).items.add(fullPaymentOptionItem);
        }
    }

    public void initReviewImportantDetailsCheckbox(String str, String str2) {
        ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem = new ReviewImportantDetailsCheckboxItem(str, str2);
        this.reviewImportantDetailsCheckboxItem = reviewImportantDetailsCheckboxItem;
        ((e) this).items.add(reviewImportantDetailsCheckboxItem);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onAttachedToRecyclerView(recyclerView);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.ReviewImportantDetailsCheckboxDelegateAdapter.ReviewImportantDetailsCheckboxListener
    public void onCheckboxChanged(boolean z) {
        ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem = this.reviewImportantDetailsCheckboxItem;
        if (reviewImportantDetailsCheckboxItem != null) {
            reviewImportantDetailsCheckboxItem.setChecked(z);
        }
        AnnualPassPaymentOptionListener annualPassPaymentOptionListener = this.listener;
        if (annualPassPaymentOptionListener != null) {
            annualPassPaymentOptionListener.onReviewImportantDetailsCheckedChange(z);
        }
        updateReviewAndPurchase();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.ReviewImportantDetailsCheckboxDelegateAdapter.ReviewImportantDetailsCheckboxListener
    public void onLinkClick() {
        AnnualPassPaymentOptionListener annualPassPaymentOptionListener = this.listener;
        if (annualPassPaymentOptionListener != null) {
            annualPassPaymentOptionListener.onReviewImportantDetailsLinkClick();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.PartyMixDelegateAdapter.PartyMixDelegateListener
    public void onPartyMixQuantityChange(int i, int i2) {
        if (this.listener != null) {
            QuantitySelectorItem quantitySelectorItem = (QuantitySelectorItem) ((e) this).items.get(i);
            quantitySelectorItem.setValue(i2);
            this.listener.onPartyTicketSelectorChange(quantitySelectorItem);
            updateReviewAndPurchase();
            updateDVCQuantityLimit();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter, com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionListener
    public void onPayFullSelected(MultiplePaymentOption multiplePaymentOption) {
        super.onPayFullSelected(multiplePaymentOption);
        AnnualPassPaymentOptionListener annualPassPaymentOptionListener = this.listener;
        if (annualPassPaymentOptionListener != null) {
            annualPassPaymentOptionListener.onPaymentTypeChanged(false);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter, com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionListener
    public void onPayMonthlySelected(MultiplePaymentOption multiplePaymentOption, boolean z) {
        super.onPayMonthlySelected(multiplePaymentOption, z);
        AnnualPassPaymentOptionListener annualPassPaymentOptionListener = this.listener;
        if (annualPassPaymentOptionListener != null) {
            annualPassPaymentOptionListener.onPaymentTypeChanged(true);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter, com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionListener
    public void onResidentCheckboxStateChange(boolean z, MultiplePaymentOption multiplePaymentOption) {
        super.onResidentCheckboxStateChange(z, multiplePaymentOption);
        AnnualPassPaymentOptionListener annualPassPaymentOptionListener = this.listener;
        if (annualPassPaymentOptionListener != null) {
            annualPassPaymentOptionListener.onResidentCheckboxCheckedChange(z);
        }
    }

    public void refreshContinueButtonState() {
        updateReviewAndPurchase();
    }

    public void setAffiliationId(String str) {
        this.affiliationId = str;
    }

    public void setResidentCheckboxAccepted(boolean z) {
        MultiplePaymentOption multiplePaymentOption = this.paymentOptionItem;
        if (multiplePaymentOption == null || multiplePaymentOption.isAcceptTermsSelected() == z) {
            return;
        }
        this.paymentOptionItem.setAcceptTermsSelected(z);
        this.isResidentAndAdult = z;
        notifyItemChanged(((e) this).items.indexOf(this.paymentOptionItem));
        updateReviewAndPurchase();
    }

    public void setReviewImportantDetailsAccepted(boolean z) {
        ReviewImportantDetailsCheckboxItem reviewImportantDetailsCheckboxItem = this.reviewImportantDetailsCheckboxItem;
        if (reviewImportantDetailsCheckboxItem == null || reviewImportantDetailsCheckboxItem.isChecked() == z) {
            return;
        }
        this.reviewImportantDetailsCheckboxItem.setChecked(z);
        notifyItemChanged(((e) this).items.indexOf(this.reviewImportantDetailsCheckboxItem));
        updateReviewAndPurchase();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter
    protected boolean shouldEnableReviewAndPurchase() {
        return isPartyMixNotEmpty() && isReviewImportantDetailsAccepted() && ((this.paymentOptionItem != null && this.fullPaymentOptionItem == null && super.shouldEnableReviewAndPurchase()) || (this.fullPaymentOptionItem != null && this.paymentOptionItem == null));
    }

    public void updatePrice(PaymentOptionItem paymentOptionItem) {
        if (paymentOptionItem instanceof MultiplePaymentOption) {
            this.paymentOptionItem.updateValues((MultiplePaymentOption) paymentOptionItem);
            this.paymentOptionItem.setPayMonthly(this.isPayMonthly);
            notifyItemChanged(((e) this).items.indexOf(this.paymentOptionItem));
        } else if (paymentOptionItem instanceof FullPaymentOptionItem) {
            this.fullPaymentOptionItem.setPrice(((FullPaymentOptionItem) paymentOptionItem).getPrice());
            notifyItemChanged(((e) this).items.indexOf(this.fullPaymentOptionItem));
        }
        updateReviewAndPurchase();
    }
}
