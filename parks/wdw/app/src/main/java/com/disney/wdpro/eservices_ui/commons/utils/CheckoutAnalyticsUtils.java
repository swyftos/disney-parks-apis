package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckOutDetailsData;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.ContentElements;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0017\u0018\u0000 82\u00020\u0001:\u00018B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJY\u0010\u0010\u001aB\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r \u000e* \u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0018\u00010\u000f0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b\u0010\u0010\u0011Jm\u0010\u0010\u001aB\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r \u000e* \u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0018\u00010\u000f0\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0012¢\u0006\u0004\b\u0010\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\rH\u0012¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0012H\u0012¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010(J\u0019\u0010*\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b*\u0010(J\u0019\u0010+\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010(J\u0019\u0010,\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b,\u0010(JA\u0010/\u001a\u00020&2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\b\u0010.\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b1\u0010(J\u0019\u00102\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b2\u0010(J-\u00103\u001a\u00020&2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CheckoutAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "checkOutDetailsData", "", "", "kotlin.jvm.PlatformType", "", "getBasicKeys", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;)Ljava/util/Map;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "balance", "screenTitle", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getProductKeyValue", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/lang/String;", "getVariant", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;)Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;", "contentElements", "getLinkType", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/ContentElements;)Ljava/lang/String;", "action", AccessManager.DEFAULT_STATE, "getAction", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getAssetViewWindow", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)I", "", "trackCheckOutVisible", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;)V", "trackCheckOutStartCTA", "trackCheckOutContinueCTA", "trackCheckOutCancelCTA", "trackCheckoutCompleted", "title", ResortConfigurationModel.MB_DESC_KEY, "trackCheckoutLoadError", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackCheckoutUpdateError", "trackCheckoutUpdateRetryCTA", "trackCheckoutLoadRetryCTA", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckoutAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutAnalyticsUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/CheckoutAnalyticsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public class CheckoutAnalyticsUtils {

    @NotNull
    private static final String ALERT_MSG_KEY = "alert.message";

    @NotNull
    private static final String CHECKOUT_ACTION = "ModuleView_Checkout";

    @NotNull
    private static final String CHECKOUT_COMPLETE_ACTION = "ModuleView_CheckoutSuccess";

    @NotNull
    private static final String CHECKOUT_CONTINUE_ACTION = "ModuleClick_CheckoutContinue";

    @NotNull
    private static final String CHECKOUT_ERROR = "CHECKOUT_ERROR";

    @NotNull
    private static final String CHECKOUT_ERROR_ACTION = "ModuleView_CheckoutError";

    @NotNull
    private static final String CHECKOUT_ERROR_RETRY_ACTION = "ModuleClick_CheckoutError";

    @NotNull
    private static final String CHECKOUT_NOT_YET_ACTION = "ModuleClick_CheckoutNotYet";

    @NotNull
    private static final String CHECKOUT_START_ACTION = "ModuleClick_StartCheckout";

    @NotNull
    private static final String CONFIRMATION_KEY = "confirmation";

    @NotNull
    private static final String LINK_CATEGORY_FOLIO_DETAIL = "ResortDetailFolio";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    private static final String LINK_CATEGORY_RESORT_DETAIL = "ResortDetail";

    @NotNull
    private static final String LINK_TYPE_DEFAULT_VALUE = "Please Try Again";

    @NotNull
    private static final String LINK_TYPE_KEY = "link.type";

    @NotNull
    private static final String LINK_TYPE_TEMPLATE = "CheckoutError:%s";

    @NotNull
    private static final String NULL_STRING = "null";

    @NotNull
    private static final String PAGE_VARIANT_DISABLED = "Disabled";

    @NotNull
    private static final String PAGE_VARIANT_ENABLED = "Enabled";

    @NotNull
    private static final String PAGE_VARIANT_KEY = "page.variant";

    @NotNull
    private static final String POST_CHECKOUT = "POST_CHECKOUT";

    @NotNull
    private static final String PRODUCTS_KEY = "&&products";

    @NotNull
    private static final String PRODUCT_TEMPLATE = "res;%s;%s;0.00;;eVar15=%s|eVar16=%s:%sA:%sC:%sI:%sS|eVar17=%s|eVar18=%s|eVar19=%s";

    @NotNull
    private static final String QUOTE_KEY = "event.checkoutreviewquote";

    @NotNull
    private static final String USER_ALERT_KEY = "user.alert";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final x time;

    @Inject
    public CheckoutAnalyticsUtils(@NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
    }

    private String getAction(String action, String str) {
        if (action != null) {
            if (StringsKt.trim(action).toString().length() == 0) {
                action = str;
            }
            if (action != null) {
                return action;
            }
        }
        return str;
    }

    private int getAssetViewWindow(ResortItem resortItem) {
        return (int) this.dateTimeUtils.getDifferenceInDays(this.time.w(), resortItem.getStartDateTime());
    }

    private Map<String, String> getBasicKeys(CheckOutDetailsData checkOutDetailsData) {
        return getBasicKeys(checkOutDetailsData != null ? checkOutDetailsData.getResortItem() : null, checkOutDetailsData != null ? checkOutDetailsData.getBalance() : null, checkOutDetailsData != null ? checkOutDetailsData.getScreenTitle() : null);
    }

    private String getLinkType(ContentElements contentElements) {
        String retryButtonText;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        if (contentElements == null || (retryButtonText = contentElements.getRetryButtonText()) == null) {
            retryButtonText = LINK_TYPE_DEFAULT_VALUE;
        }
        String str = String.format(LINK_TYPE_TEMPLATE, Arrays.copyOf(new Object[]{retryButtonText}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private String getProductKeyValue(ResortItem resortItem) {
        if (resortItem == null) {
            return "null";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String name = resortItem.getName();
        PartyMix partyMix = resortItem.getPartyMix();
        Integer numValueOf = Integer.valueOf(partyMix != null ? partyMix.getNumberOfGuests() : 0);
        String confirmationNumber = resortItem.getConfirmationNumber();
        PartyMix partyMix2 = resortItem.getPartyMix();
        Integer numValueOf2 = Integer.valueOf(partyMix2 != null ? partyMix2.getNumberOfGuests() : 0);
        PartyMix partyMix3 = resortItem.getPartyMix();
        Integer numValueOf3 = Integer.valueOf(partyMix3 != null ? partyMix3.getAdults() : 0);
        PartyMix partyMix4 = resortItem.getPartyMix();
        int children = partyMix4 != null ? partyMix4.getChildren() : 0;
        PartyMix partyMix5 = resortItem.getPartyMix();
        Integer numValueOf4 = Integer.valueOf(children + (partyMix5 != null ? partyMix5.getJunior() : 0));
        PartyMix partyMix6 = resortItem.getPartyMix();
        Integer numValueOf5 = Integer.valueOf(partyMix6 != null ? partyMix6.getInfants() : 0);
        PartyMix partyMix7 = resortItem.getPartyMix();
        String str = String.format(PRODUCT_TEMPLATE, Arrays.copyOf(new Object[]{name, numValueOf, confirmationNumber, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Integer.valueOf(partyMix7 != null ? partyMix7.getSenior() : 0), String.valueOf(getAssetViewWindow(resortItem)), this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getStartDateTime()), Long.valueOf(this.dateTimeUtils.getDifferenceInDays(resortItem.getStartDateTime(), resortItem.getEndDateTime()))}, 11));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private String getVariant(CheckOutDetailsData checkOutDetailsData) {
        String lowerCase;
        CheckoutDetails checkoutDetails;
        String checkoutSectionStatus;
        if (checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (checkoutSectionStatus = checkoutDetails.getCheckoutSectionStatus()) == null) {
            lowerCase = null;
        } else {
            lowerCase = checkoutSectionStatus.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return (!Intrinsics.areEqual(lowerCase, CheckoutDetails.ACTIVE) && Intrinsics.areEqual(lowerCase, CheckoutDetails.DISABLED)) ? PAGE_VARIANT_DISABLED : PAGE_VARIANT_ENABLED;
    }

    public void trackCheckOutCancelCTA(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        this.analyticsHelper.b(getAction((checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null) ? null : contentElements.getCancelAnalyticsTrackAction(), CHECKOUT_NOT_YET_ACTION), basicKeys);
    }

    public void trackCheckOutContinueCTA(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        this.analyticsHelper.b(getAction((checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null) ? null : contentElements.getConfirmAnalyticsTrackAction(), CHECKOUT_CONTINUE_ACTION), basicKeys);
    }

    public void trackCheckOutStartCTA(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        this.analyticsHelper.b(getAction((checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null) ? null : contentElements.getAnalyticsTrackAction(), CHECKOUT_START_ACTION), basicKeys);
    }

    public void trackCheckOutVisible(@Nullable CheckOutDetailsData checkOutDetailsData) {
        String title;
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        String description;
        ContentElements contentElements2;
        CheckoutDetails checkoutDetails2;
        CheckoutDetails checkoutDetails3;
        ContentElements contentElements3;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        String str = "null";
        if (checkOutDetailsData == null || (checkoutDetails3 = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements3 = checkoutDetails3.getContentElements()) == null || (title = contentElements3.getTitle()) == null) {
            title = "null";
        }
        basicKeys.put(USER_ALERT_KEY, title);
        if (!Intrinsics.areEqual((checkOutDetailsData == null || (checkoutDetails2 = checkOutDetailsData.getCheckoutDetails()) == null) ? null : checkoutDetails2.getCheckoutSectionStatus(), POST_CHECKOUT) ? !(checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null || (description = contentElements.getDescription()) == null) : !((contentElements2 = checkOutDetailsData.getCheckoutDetails().getContentElements()) == null || (description = contentElements2.getSuccessTitle()) == null)) {
            str = description;
        }
        basicKeys.put("alert.message", str);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        this.analyticsHelper.b(CHECKOUT_ACTION, basicKeys);
    }

    public void trackCheckoutCompleted(@Nullable CheckOutDetailsData checkOutDetailsData) {
        String successTitle;
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        CheckoutDetails checkoutDetails2;
        ContentElements contentElements2;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        if (checkOutDetailsData == null || (checkoutDetails2 = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements2 = checkoutDetails2.getContentElements()) == null || (successTitle = contentElements2.getSuccessTitle()) == null) {
            successTitle = "null";
        }
        basicKeys.put(USER_ALERT_KEY, successTitle);
        String strRemoveHTML = ConversionUtilsKt.removeHTML((checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null) ? null : contentElements.getSuccessMessage());
        basicKeys.put("alert.message", strRemoveHTML != null ? strRemoveHTML : "null");
        this.analyticsHelper.b(CHECKOUT_COMPLETE_ACTION, basicKeys);
    }

    public void trackCheckoutLoadError(@Nullable ResortItem resortItem, @Nullable String balance, @Nullable String title, @Nullable String description, @Nullable String screenTitle) {
        Map<String, String> basicKeys = getBasicKeys(resortItem, balance, screenTitle);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(USER_ALERT_KEY, CHECKOUT_ERROR);
        if (description == null) {
            description = "null";
        }
        basicKeys.put("alert.message", description);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(null));
        this.analyticsHelper.b(CHECKOUT_ERROR_ACTION, basicKeys);
    }

    public void trackCheckoutLoadRetryCTA(@Nullable ResortItem resortItem, @Nullable String balance, @Nullable String screenTitle) {
        Map<String, String> basicKeys = getBasicKeys(resortItem, balance, screenTitle);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(LINK_TYPE_KEY, getLinkType(null));
        this.analyticsHelper.b(CHECKOUT_ERROR_RETRY_ACTION, basicKeys);
    }

    public void trackCheckoutUpdateError(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        basicKeys.put(USER_ALERT_KEY, CHECKOUT_ERROR);
        String strRemoveHTML = ConversionUtilsKt.removeHTML((checkOutDetailsData == null || (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) == null || (contentElements = checkoutDetails.getContentElements()) == null) ? null : contentElements.getErrorMessageText());
        if (strRemoveHTML == null) {
            strRemoveHTML = "null";
        }
        basicKeys.put("alert.message", strRemoveHTML);
        basicKeys.put(PAGE_VARIANT_KEY, getVariant(checkOutDetailsData));
        this.analyticsHelper.b(CHECKOUT_ERROR_ACTION, basicKeys);
    }

    public void trackCheckoutUpdateRetryCTA(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ContentElements contentElements;
        CheckoutDetails checkoutDetails2;
        Map<String, String> basicKeys = getBasicKeys(checkOutDetailsData);
        Intrinsics.checkNotNull(basicKeys);
        String retryAnalyticsTrackAction = null;
        basicKeys.put(LINK_TYPE_KEY, getLinkType((checkOutDetailsData == null || (checkoutDetails2 = checkOutDetailsData.getCheckoutDetails()) == null) ? null : checkoutDetails2.getContentElements()));
        k kVar = this.analyticsHelper;
        if (checkOutDetailsData != null && (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) != null && (contentElements = checkoutDetails.getContentElements()) != null) {
            retryAnalyticsTrackAction = contentElements.getRetryAnalyticsTrackAction();
        }
        kVar.b(getAction(retryAnalyticsTrackAction, CHECKOUT_ERROR_RETRY_ACTION), basicKeys);
    }

    private Map<String, String> getBasicKeys(ResortItem resortItem, String balance, String screenTitle) {
        String name;
        String confirmationNumber;
        Map<String, String> mapR = this.analyticsHelper.r();
        String str = "null";
        if (Intrinsics.areEqual(screenTitle, CheckOutView.SCREEN_TITLE_FOLIO)) {
            Intrinsics.checkNotNull(mapR);
            mapR.put("link.category", LINK_CATEGORY_FOLIO_DETAIL);
            if (balance == null) {
                balance = "null";
            }
            mapR.put(QUOTE_KEY, balance);
        } else {
            Intrinsics.checkNotNull(mapR);
            mapR.put("link.category", "ResortDetail");
        }
        if (resortItem == null || (name = resortItem.getName()) == null) {
            name = "null";
        }
        mapR.put("page.detailname", name);
        if (resortItem != null && (confirmationNumber = resortItem.getConfirmationNumber()) != null) {
            str = confirmationNumber;
        }
        mapR.put(CONFIRMATION_KEY, str);
        mapR.put("&&products", getProductKeyValue(resortItem));
        return mapR;
    }
}
