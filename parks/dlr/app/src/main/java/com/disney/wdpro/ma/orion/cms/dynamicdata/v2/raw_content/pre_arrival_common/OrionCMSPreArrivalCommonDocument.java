package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B½\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0004\u0012\b\u00100\u001a\u0004\u0018\u00010\u0004\u0012\b\u00101\u001a\u0004\u0018\u00010\u0004\u0012\b\u00102\u001a\u0004\u0018\u000103\u0012\b\u00104\u001a\u0004\u0018\u00010\u0004\u0012\b\u00105\u001a\u0004\u0018\u000106\u0012\b\u00107\u001a\u0004\u0018\u000108\u0012\b\u00109\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b<\u0010=J\b\u0010w\u001a\u00020xH\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010?R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010?R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010?R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010?R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010?R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010?R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010?R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010?R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010?R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010?R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010?R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010?R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010?R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010?R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0013\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010?R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010?R\u0013\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010?R\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0013\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010?R\u0013\u0010)\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010?R\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0013\u0010,\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010?R\u0013\u0010-\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u0010?R\u0013\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010?R\u0013\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010?R\u0013\u00100\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010?R\u0013\u00101\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010?R\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0013\u00104\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010?R\u0013\u00105\u001a\u0004\u0018\u000106¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0013\u00107\u001a\u0004\u0018\u000108¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u00109\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010?R\u0013\u0010:\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010?R\u0013\u0010;\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010?¨\u0006y"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "bundleHeading", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "changeTimeText", "checkoutButton", "confirm", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Confirm;", "continueButton", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonCta;", "datePickedTitle", "duration", "editButton", "editTimeText", "firstAvailableTime", "guest", "importantDetailsText", "lightningLaneHeading", "loadAnimation", "multiPass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/MultiPass;", "newTimeButton", "oneClick", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "parkCloseHours", "parkOpenHours", "party", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonParty;", "partySelectHeading", "pass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Pass;", "perGuest", "premier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Premier;", "previouslyBooked", "priceMayVaryCopy", "productTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "pullToRefreshLastUpdate", "pullToRefreshTitle", "purchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "redeemTimeText", "reviewHeading", "savedSelections", "searchHour", "selectedPlan", "showtimeStart", "singlePass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/SinglePass;", "standbyCopy", "subtotal", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Subtotal;", "selectExperience", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonSelectExperience;", "timeChangeCollapsed", "timeChangeExpanded", "viewMyDayButton", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Confirm;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonCta;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/MultiPass;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonParty;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Pass;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Premier;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/SinglePass;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Subtotal;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonSelectExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;)V", "getBundleHeading", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getChangeTimeText", "getCheckoutButton", "getConfirm", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Confirm;", "getContinueButton", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonCta;", "getDatePickedTitle", "getDuration", "getEditButton", "getEditTimeText", "getFirstAvailableTime", "getGuest", "getImportantDetailsText", "getLightningLaneHeading", "getLoadAnimation", "getMultiPass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/MultiPass;", "getNewTimeButton", "getOneClick", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "getParkCloseHours", "getParkOpenHours", "getParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonParty;", "getPartySelectHeading", "getPass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Pass;", "getPerGuest", "getPremier", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Premier;", "getPreviouslyBooked", "getPriceMayVaryCopy", "getProductTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "getPullToRefreshLastUpdate", "getPullToRefreshTitle", "getPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "getRedeemTimeText", "getReviewHeading", "getSavedSelections", "getSearchHour", "getSelectedPlan", "getShowtimeStart", "getSinglePass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/SinglePass;", "getStandbyCopy", "getSubtotal", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Subtotal;", "getSelectExperience", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/CommonSelectExperience;", "getTimeChangeCollapsed", "getTimeChangeExpanded", "getViewMyDayButton", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSPreArrivalCommonDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Container bundleHeading;

    @Nullable
    private final Container changeTimeText;

    @Nullable
    private final Container checkoutButton;

    @Nullable
    private final Confirm confirm;

    @Nullable
    private final Container continueButton;

    @Nullable
    private final CommonCta cta;

    @Nullable
    private final Container datePickedTitle;

    @Nullable
    private final Container duration;

    @NotNull
    private final Container editButton;

    @Nullable
    private final Container editTimeText;

    @Nullable
    private final Container firstAvailableTime;

    @Nullable
    private final Container guest;

    @Nullable
    private final Container importantDetailsText;

    @Nullable
    private final Container lightningLaneHeading;

    @Nullable
    private final Container loadAnimation;

    @Nullable
    private final MultiPass multiPass;

    @Nullable
    private final Container newTimeButton;

    @Nullable
    private final OneClickContainer oneClick;

    @Nullable
    private final Container parkCloseHours;

    @Nullable
    private final Container parkOpenHours;

    @Nullable
    private final CommonParty party;

    @Nullable
    private final Container partySelectHeading;

    @Nullable
    private final Pass pass;

    @Nullable
    private final Container perGuest;

    @Nullable
    private final Premier premier;

    @Nullable
    private final Container previouslyBooked;

    @Nullable
    private final Container priceMayVaryCopy;

    @Nullable
    private final ProductTitle productTitle;

    @Nullable
    private final Container pullToRefreshLastUpdate;

    @Nullable
    private final Container pullToRefreshTitle;

    @Nullable
    private final Purchase purchase;

    @Nullable
    private final Container redeemTimeText;

    @Nullable
    private final Container reviewHeading;

    @Nullable
    private final Container savedSelections;

    @Nullable
    private final Container searchHour;

    @Nullable
    private final CommonSelectExperience selectExperience;

    @Nullable
    private final Container selectedPlan;

    @Nullable
    private final Container showtimeStart;

    @Nullable
    private final SinglePass singlePass;

    @Nullable
    private final Container standbyCopy;

    @Nullable
    private final Subtotal subtotal;

    @Nullable
    private final Container timeChangeCollapsed;

    @Nullable
    private final Container timeChangeExpanded;

    @Nullable
    private final Container viewMyDayButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionCMSPreArrivalCommonDocument(@Nullable Container container, @Nullable Container container2, @Nullable Container container3, @Nullable Confirm confirm, @Nullable Container container4, @Nullable CommonCta commonCta, @Nullable Container container5, @Nullable Container container6, @NotNull Container container7, @Nullable Container container8, @Nullable Container container9, @Nullable Container container10, @Nullable Container container11, @Nullable Container container12, @Nullable Container container13, @Nullable MultiPass multiPass, @Nullable Container container14, @Nullable OneClickContainer oneClickContainer, @Nullable Container container15, @Nullable Container container16, @Nullable CommonParty commonParty, @Nullable Container container17, @Nullable Pass pass, @Nullable Container container18, @Nullable Premier premier, @Nullable Container container19, @Nullable Container container20, @Nullable ProductTitle productTitle, @Nullable Container container21, @Nullable Container container22, @Nullable Purchase purchase, @Nullable Container container23, @Nullable Container container24, @Nullable Container container25, @Nullable Container container26, @Nullable Container container27, @Nullable Container container28, @Nullable SinglePass singlePass, @Nullable Container container29, @Nullable Subtotal subtotal, @Nullable CommonSelectExperience commonSelectExperience, @Nullable Container container30, @Nullable Container container31, @Nullable Container container32) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(container7, "editButton");
        this.bundleHeading = container;
        this.changeTimeText = container2;
        this.checkoutButton = container3;
        this.confirm = confirm;
        this.continueButton = container4;
        this.cta = commonCta;
        this.datePickedTitle = container5;
        this.duration = container6;
        this.editButton = container7;
        this.editTimeText = container8;
        this.firstAvailableTime = container9;
        this.guest = container10;
        this.importantDetailsText = container11;
        this.lightningLaneHeading = container12;
        this.loadAnimation = container13;
        this.multiPass = multiPass;
        this.newTimeButton = container14;
        this.oneClick = oneClickContainer;
        this.parkCloseHours = container15;
        this.parkOpenHours = container16;
        this.party = commonParty;
        this.partySelectHeading = container17;
        this.pass = pass;
        this.perGuest = container18;
        this.premier = premier;
        this.previouslyBooked = container19;
        this.priceMayVaryCopy = container20;
        this.productTitle = productTitle;
        this.pullToRefreshLastUpdate = container21;
        this.pullToRefreshTitle = container22;
        this.purchase = purchase;
        this.redeemTimeText = container23;
        this.reviewHeading = container24;
        this.savedSelections = container25;
        this.searchHour = container26;
        this.selectedPlan = container27;
        this.showtimeStart = container28;
        this.singlePass = singlePass;
        this.standbyCopy = container29;
        this.subtotal = subtotal;
        this.selectExperience = commonSelectExperience;
        this.timeChangeCollapsed = container30;
        this.timeChangeExpanded = container31;
        this.viewMyDayButton = container32;
    }

    @Nullable
    public final Container getBundleHeading() {
        return this.bundleHeading;
    }

    @Nullable
    public final Container getChangeTimeText() {
        return this.changeTimeText;
    }

    @Nullable
    public final Container getCheckoutButton() {
        return this.checkoutButton;
    }

    @Nullable
    public final Confirm getConfirm() {
        return this.confirm;
    }

    @Nullable
    public final Container getContinueButton() {
        return this.continueButton;
    }

    @Nullable
    public final CommonCta getCta() {
        return this.cta;
    }

    @Nullable
    public final Container getDatePickedTitle() {
        return this.datePickedTitle;
    }

    @Nullable
    public final Container getDuration() {
        return this.duration;
    }

    @NotNull
    public final Container getEditButton() {
        return this.editButton;
    }

    @Nullable
    public final Container getEditTimeText() {
        return this.editTimeText;
    }

    @Nullable
    public final Container getFirstAvailableTime() {
        return this.firstAvailableTime;
    }

    @Nullable
    public final Container getGuest() {
        return this.guest;
    }

    @Nullable
    public final Container getImportantDetailsText() {
        return this.importantDetailsText;
    }

    @Nullable
    public final Container getLightningLaneHeading() {
        return this.lightningLaneHeading;
    }

    @Nullable
    public final Container getLoadAnimation() {
        return this.loadAnimation;
    }

    @Nullable
    public final MultiPass getMultiPass() {
        return this.multiPass;
    }

    @Nullable
    public final Container getNewTimeButton() {
        return this.newTimeButton;
    }

    @Nullable
    public final OneClickContainer getOneClick() {
        return this.oneClick;
    }

    @Nullable
    public final Container getParkCloseHours() {
        return this.parkCloseHours;
    }

    @Nullable
    public final Container getParkOpenHours() {
        return this.parkOpenHours;
    }

    @Nullable
    public final CommonParty getParty() {
        return this.party;
    }

    @Nullable
    public final Container getPartySelectHeading() {
        return this.partySelectHeading;
    }

    @Nullable
    public final Pass getPass() {
        return this.pass;
    }

    @Nullable
    public final Container getPerGuest() {
        return this.perGuest;
    }

    @Nullable
    public final Premier getPremier() {
        return this.premier;
    }

    @Nullable
    public final Container getPreviouslyBooked() {
        return this.previouslyBooked;
    }

    @Nullable
    public final Container getPriceMayVaryCopy() {
        return this.priceMayVaryCopy;
    }

    @Nullable
    public final ProductTitle getProductTitle() {
        return this.productTitle;
    }

    @Nullable
    public final Container getPullToRefreshLastUpdate() {
        return this.pullToRefreshLastUpdate;
    }

    @Nullable
    public final Container getPullToRefreshTitle() {
        return this.pullToRefreshTitle;
    }

    @Nullable
    public final Purchase getPurchase() {
        return this.purchase;
    }

    @Nullable
    public final Container getRedeemTimeText() {
        return this.redeemTimeText;
    }

    @Nullable
    public final Container getReviewHeading() {
        return this.reviewHeading;
    }

    @Nullable
    public final Container getSavedSelections() {
        return this.savedSelections;
    }

    @Nullable
    public final Container getSearchHour() {
        return this.searchHour;
    }

    @Nullable
    public final CommonSelectExperience getSelectExperience() {
        return this.selectExperience;
    }

    @Nullable
    public final Container getSelectedPlan() {
        return this.selectedPlan;
    }

    @Nullable
    public final Container getShowtimeStart() {
        return this.showtimeStart;
    }

    @Nullable
    public final SinglePass getSinglePass() {
        return this.singlePass;
    }

    @Nullable
    public final Container getStandbyCopy() {
        return this.standbyCopy;
    }

    @Nullable
    public final Subtotal getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final Container getTimeChangeCollapsed() {
        return this.timeChangeCollapsed;
    }

    @Nullable
    public final Container getTimeChangeExpanded() {
        return this.timeChangeExpanded;
    }

    @Nullable
    public final Container getViewMyDayButton() {
        return this.viewMyDayButton;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
