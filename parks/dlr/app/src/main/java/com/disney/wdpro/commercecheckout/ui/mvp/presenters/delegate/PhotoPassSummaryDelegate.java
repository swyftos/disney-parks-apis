package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.bookingservices.model.PhotopassCheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020#J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082D¢\u0006\u0002\n\u0000R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/delegate/PhotoPassSummaryDelegate;", "", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;", "resourceProvider", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "checkoutResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "priceHelper", "Lcom/disney/wdpro/bookingservices/helper/PriceHelper;", "navigationHandler", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "<init>", "(Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;Lcom/disney/wdpro/bookingservices/helper/PriceHelper;Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;)V", "getCheckoutBody", "()Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;", "getResourceProvider", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "getCheckoutResourceManager", "()Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "getPriceHelper", "()Lcom/disney/wdpro/bookingservices/helper/PriceHelper;", "getNavigationHandler", "()Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "defaultId", "", "importantDetailsList", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "Lkotlin/collections/ArrayList;", "getImportantDetailsList", "()Ljava/util/ArrayList;", "setImportantDetailsList", "(Ljava/util/ArrayList;)V", "init", "", "setupView", "moduleView", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassSummaryModuleView;", "navigateToImportantDetails", "addImportantDetailsFromPolicies", "ticketOrderItem", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$TicketOrderItem;", "buildImportantDetailsItem", "policyItem", "Lcom/disney/wdpro/bookingservices/model/PolicyItem;", "getTotalPrice", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassSummaryDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassSummaryDelegate.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/delegate/PhotoPassSummaryDelegate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1869#2,2:92\n*S KotlinDebug\n*F\n+ 1 PhotoPassSummaryDelegate.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/delegate/PhotoPassSummaryDelegate\n*L\n33#1:92,2\n*E\n"})
public final class PhotoPassSummaryDelegate {

    @NotNull
    private final PhotopassCheckoutBody checkoutBody;

    @NotNull
    private final CheckoutResourceManager checkoutResourceManager;

    @NotNull
    private final String defaultId;

    @NotNull
    private ArrayList<ImportantDetails> importantDetailsList;

    @NotNull
    private final CheckoutNavigationHandler navigationHandler;

    @NotNull
    private final PriceHelper priceHelper;

    @NotNull
    private final CommerceCheckoutResourceProvider resourceProvider;

    public PhotoPassSummaryDelegate(@NotNull PhotopassCheckoutBody photopassCheckoutBody, @NotNull CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, @NotNull CheckoutResourceManager checkoutResourceManager, @NotNull PriceHelper priceHelper, @NotNull CheckoutNavigationHandler checkoutNavigationHandler) {
        Intrinsics.checkNotNullParameter(photopassCheckoutBody, "checkoutBody");
        Intrinsics.checkNotNullParameter(commerceCheckoutResourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(checkoutResourceManager, "checkoutResourceManager");
        Intrinsics.checkNotNullParameter(priceHelper, "priceHelper");
        Intrinsics.checkNotNullParameter(checkoutNavigationHandler, "navigationHandler");
        this.checkoutBody = photopassCheckoutBody;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutResourceManager = checkoutResourceManager;
        this.priceHelper = priceHelper;
        this.navigationHandler = checkoutNavigationHandler;
        this.defaultId = ImportantDetailsHandler.DEFAULT_ID;
        this.importantDetailsList = new ArrayList<>();
    }

    private final void addImportantDetailsFromPolicies(PhotopassCheckoutBody.TicketOrderItem ticketOrderItem) {
        TicketOrderItem ticketOrderItem2;
        List ticketOrderItemList = this.checkoutBody.getTicketOrderItemList();
        if (!Intrinsics.areEqual((ticketOrderItemList == null || (ticketOrderItem2 = (TicketOrderItem) CollectionsKt.firstOrNull(ticketOrderItemList)) == null) ? null : ticketOrderItem2.getProductTypeId(), AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY)) {
            this.importantDetailsList.add(buildImportantDetailsItem(new PolicyItem(this.resourceProvider.getPhotopassSummaryTagline() + " " + this.resourceProvider.getPhotopassSummaryTitle(), "", (List) null)));
        }
        Iterator it = ticketOrderItem.getImportantDetails().iterator();
        while (it.hasNext()) {
            this.importantDetailsList.add(buildImportantDetailsItem((PolicyItem) it.next()));
        }
    }

    private final ImportantDetails buildImportantDetailsItem(PolicyItem policyItem) {
        ImportantDetails importantDetails = new ImportantDetails(policyItem.getPolicyTitle(), policyItem.getPolicyBody(), this.defaultId);
        if (policyItem.getLinks() != null) {
            ArrayList arrayListI = n1.i();
            for (PolicyItem.Link link : policyItem.getLinks()) {
                arrayListI.add(new GeneralDynamicDescription.DescriptionLinkContent(link.getStartPosition(), link.getEndPosition(), link.getLink(), link.getType()));
            }
            importantDetails.setDescriptionLinkContentList(arrayListI);
        }
        return importantDetails;
    }

    private final String getTotalPrice() {
        return this.priceHelper.getDisplayPrice(((PhotopassCheckoutBody.TicketOrderItem) this.checkoutBody.getProductList().get(0)).getTotal());
    }

    @NotNull
    public final PhotopassCheckoutBody getCheckoutBody() {
        return this.checkoutBody;
    }

    @NotNull
    public final CheckoutResourceManager getCheckoutResourceManager() {
        return this.checkoutResourceManager;
    }

    @NotNull
    public final ArrayList<ImportantDetails> getImportantDetailsList() {
        return this.importantDetailsList;
    }

    @NotNull
    public final CheckoutNavigationHandler getNavigationHandler() {
        return this.navigationHandler;
    }

    @NotNull
    public final PriceHelper getPriceHelper() {
        return this.priceHelper;
    }

    @NotNull
    public final CommerceCheckoutResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }

    public final void init() {
        Iterator it = this.checkoutBody.getProductList().iterator();
        while (it.hasNext()) {
            addImportantDetailsFromPolicies((PhotopassCheckoutBody.TicketOrderItem) it.next());
        }
    }

    public final void navigateToImportantDetails() {
        this.navigationHandler.navigateToImportantDetails(this.resourceProvider.getImportantDetailsHeader(), this.importantDetailsList, "");
    }

    public final void setImportantDetailsList(@NotNull ArrayList<ImportantDetails> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.importantDetailsList = arrayList;
    }

    public final void setupView(@NotNull PhotoPassSummaryModuleView moduleView) {
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        String photopassSummaryTagline = this.resourceProvider.getPhotopassSummaryTagline();
        String photopassSummaryTitle = this.resourceProvider.getPhotopassSummaryTitle();
        Intrinsics.checkNotNullExpressionValue(photopassSummaryTitle, "getPhotopassSummaryTitle(...)");
        String photopassSummaryDescription = this.resourceProvider.getPhotopassSummaryDescription();
        String string = this.checkoutResourceManager.getString(this.checkoutBody, CheckoutCouchbaseConstants.PAYMENT_SUMMARY_TOTAL);
        if (string.length() == 0) {
            string = this.resourceProvider.getApSummaryTotalText();
        }
        String str = string;
        Intrinsics.checkNotNullExpressionValue(str, "ifEmpty(...)");
        moduleView.setSummaryInformation(photopassSummaryTagline, photopassSummaryTitle, photopassSummaryDescription, str, getTotalPrice());
        String photopassSummaryDate = this.resourceProvider.getPhotopassSummaryDate();
        Intrinsics.checkNotNullExpressionValue(photopassSummaryDate, "getPhotopassSummaryDate(...)");
        boolean z = photopassSummaryDate.length() == 0;
        moduleView.makeDateViewVisible(!z);
        if (z) {
            return;
        }
        String photopassSummaryDate2 = this.resourceProvider.getPhotopassSummaryDate();
        Intrinsics.checkNotNullExpressionValue(photopassSummaryDate2, "getPhotopassSummaryDate(...)");
        moduleView.setDate(photopassSummaryDate2);
    }
}
