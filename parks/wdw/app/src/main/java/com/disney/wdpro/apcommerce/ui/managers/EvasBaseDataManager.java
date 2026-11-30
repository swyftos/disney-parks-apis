package com.disney.wdpro.apcommerce.ui.managers;

import android.os.Bundle;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.ui.activities.APRenewalActivity;
import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.BlockoutFilterItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.APBlockoutConfigurationCMSContent;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AddOn;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.evas.RelationshipDetails;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes33.dex */
public abstract class EvasBaseDataManager implements APCommerceBaseDataManager {
    protected static final String ADDON_SUBTYPE = "AddOn Price";
    protected static final String ADMISSION_DAYS_LABEL = " Days of Admission";
    protected static final String ALL_ADMISSION_DAYS = "365";
    protected static final String AVATAR_SUFFIX = ";entityType=Avatar";
    protected static final int BLOCKOUT_NUMBER_OF_MONTHS = 12;
    protected static final String CALENDAR_LINK = "calendarLink_";
    protected static final String CATEGORY_ID = "AnnualPass";
    protected static final String DISPLAY_AGE_GROUP_ADULT = "10+";
    protected static final String DISPLAY_AGE_GROUP_ALL_AGES = "3+";
    protected static final String DISPLAY_AGE_GROUP_CHILD = "3-9";
    protected static final String DLR_HEADER_DESCRIPTION = "dlr-apRenewals-eligiblePassesInstructions-mobile";
    protected static final String DLR_HEADER_TITLE = "dlr-apRenewals-PassInstructionsTitle-mobile";
    protected static final String DLR_SALES_HEADER_DESCRIPTION = "dlr-ap-eligiblePassesInstructions-mobile";
    protected static final String DLR_SALES_HEADER_TITLE = "dlr-ap-eligiblePassesInstructionsTitle-mobile";
    protected static final String DOWNGRADE = "Downgrade";
    protected static final String DOWN_PAYMENT = "down_payment";
    protected static final String EVAR_36 = "eVar36=";
    protected static final String EVAR_37 = "eVar37=";
    protected static final String GROUP_GUEST_POLICY = "Guest Policy";
    protected static final String GROUP_TERMS_OF_USE = "Terms of Use";
    protected static final String HEADER_DESCRIPTION = "shortDescription";
    protected static final String HEADER_TITLE = "title";
    protected static final String JOIN_TOKEN = ";";
    protected static final String KEY_THEME_PARK = "theme-park";
    protected static final String LIST_TAG_REGEX = "<li>(.+?)</li>";
    protected static final String MONTHLY_PRICE = "monthly_price";
    protected static final String NA = "NA";
    protected static final String NO_BLOCKOUT_DATES_LABEL = "No Blockout Dates";
    protected static final String OPTION_AGE_GROUP_ADULT = "adult";
    protected static final String OPTION_AGE_GROUP_CHILD = "child";
    protected static final String OPTION_KEY_ADD_ONS = "addOns";
    protected static final String OPTION_KEY_AGE_GROUP = "ageGroup";
    protected static final String PIPE_TOKEN = "|";
    protected static final String PRODUCT_DESCRIPTION_SUFFIX = "-mobileListDescription";
    protected static final com.google.common.base.l PRODUCT_STRING_JOINER = com.google.common.base.l.k(APCommerceConstants.COMMA);
    protected static final String SAME = "Same";
    protected static final String STANDARD_NAME = "standardName";
    protected static final String SUBGROUP_RESERVATION_RESTRICTION = "Reservation Restriction";
    protected static final String SUBTOTAL_PRICE = "subtotal_price";
    protected static final String SUBTYPE_ADMISSION_DAYS = "Admission Days";
    protected static final String SUBTYPE_SAVINGS = "Savings";
    protected static final String TAX_PRICE = "tax_price";
    protected static final String TIX_PREFIX = "tix";
    protected static final String TOTAL_PRICE = "total_price";
    protected static final String TRIPLE_COLON = ":::";
    protected static final int TWO_DECIMAL_POINTS = 2;
    protected static final String UPGRADE = "Upgrade";
    protected static final String WDPRO_MOBILE_NAME = "wdproMobileName";
    protected static final String WDPRO_MOBILE_NAME_BRICK_AGE_GROUP_LABEL = "wdproMobileTicketBrickAgeGroupLabel";
    protected static final String WDPRO_MOBILE_SHORT_NAME = "wdproMobileShortName";
    protected static final String WDPRO_NAME = "wdproName";
    protected static final String WDW_HEADER_DESCRIPTION = "wdw-apRenewals-eligiblePassesInstructions-mobile";
    protected static final String WDW_HEADER_TITLE = "wdw-apRenewals-PassesInstructionsTitle-mobile";
    protected static final String WDW_SALES_HEADER_DESCRIPTION = "wdw-ap-eligiblePassesInstructions-mobile";
    protected static final String WDW_SALES_HEADER_TITLE = "wdw-ap-eligiblePassesInstructionsTitle-mobile";
    protected static final int ZERO_DECIMAL_POINTS = 0;
    protected Map<String, AddOn> addOnsMap;
    protected Map<String, AddonData> addonDataMap;
    protected Map<String, Affiliation> affiliationMap;
    protected APCommerceConfiguration apCommerceConfiguration;
    protected APCommerceResourceProvider apCommerceResourceProvider;
    protected AuthenticationManager authenticationManager;
    protected AvatarApiClient avatarApiClient;
    protected APBlockoutConfigurationCMSContent blockoutConfiguration;
    protected Map<String, String> blockoutEndDatesMap;
    protected Map<String, List<String>> blockoutMap;
    protected Bundle bundle;
    protected com.disney.wdpro.commons.j commonsEnvironment;
    protected Map<String, Description> descriptionMap;
    protected Map<String, Feature> featureMap;
    protected boolean payMonthly;
    protected Map<String, Policy> policyMap;
    protected Map<String, ProductInstance> productInstanceMap;
    protected Profile profile;
    protected List<String> profileIdTypes = q1.l(new String[]{"swid", "xid", "guid"});
    protected ProfileManager profileManager;
    protected Map<String, RelationshipDetails> relationshipDetailsMap;
    protected RemoteConfiguration remoteConfiguration;
    protected String selectedAffiliationId;
    protected Calendar sellableOnDate;
    protected String sessionId;
    protected String swid;
    protected TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient;
    protected x time;
    protected boolean updateFetchedData;

    protected EvasBaseDataManager(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar) {
        this.ticketsAndPassesTmsApiClient = ticketsAndPassesTmsApiClient;
        this.apCommerceConfiguration = aPCommerceConfiguration;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.avatarApiClient = avatarApiClient;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.commonsEnvironment = jVar;
    }

    private Map<String, String> getAddonPriceMap(String str) {
        Map<String, Feature> map = this.featureMap;
        if (map == null || map.isEmpty()) {
            throw new IllegalArgumentException("Feature information missing.");
        }
        HashMap mapT = t1.t();
        for (Map.Entry<String, ProductInstance> entry : this.productInstanceMap.entrySet()) {
            if (entry.getValue().getFeatureIds().d()) {
                for (String str2 : (List) entry.getValue().getFeatureIds().c()) {
                    if (this.featureMap.get(str2).getSubType().contentEquals(ADDON_SUBTYPE) && str2.contains(str)) {
                        if (!this.featureMap.get(str2).getValue().d()) {
                            mapT.put(entry.getValue().getProductTypeId(), "0.00");
                            break;
                        }
                        mapT.put(entry.getValue().getProductTypeId(), (String) this.featureMap.get(str2).getValue().c());
                        break;
                    }
                }
                if (mapT.get(entry.getValue().getProductTypeId()) == null) {
                    mapT.put(entry.getValue().getProductTypeId(), "0.00");
                }
            }
        }
        return mapT;
    }

    private List<Calendar> getCurrentBlockoutDates(Calendar calendar, List<String> list) throws ParseException {
        ArrayList arrayListI = q1.i();
        SimpleDateFormat simpleDateFormatY = this.time.y();
        if (list != null) {
            for (String str : list) {
                Calendar calendarX = this.time.x();
                calendarX.setTime(simpleDateFormatY.parse(str));
                if (!calendarX.before(calendar)) {
                    arrayListI.add(calendarX);
                }
            }
        }
        return arrayListI;
    }

    protected void clearCachedData() {
    }

    public void generateAddonDataMap() {
        this.addonDataMap = t1.t();
        Map<String, AddOn> map = this.addOnsMap;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, AddOn> entry : this.addOnsMap.entrySet()) {
            this.addonDataMap.put(entry.getKey(), new AddonData(entry.getKey(), entry.getValue(), getAddonPriceMap(entry.getKey())));
        }
    }

    protected AgeGroup getAgeGroupObject(String str) {
        str.getClass();
        if (str.equals(OPTION_AGE_GROUP_ADULT)) {
            return AgeGroup.ADULT;
        }
        return !str.equals(OPTION_AGE_GROUP_CHILD) ? AgeGroup.ALL_AGES : AgeGroup.CHILD;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BlockoutCalendarDataAccessor
    public List<n80.e> getBlockoutDateRanges(String str) throws ParseException {
        ArrayList arrayListI = q1.i();
        List<Calendar> currentBlockoutDates = getCurrentBlockoutDates(this.time.x(), this.blockoutMap.get(str));
        if (!currentBlockoutDates.isEmpty()) {
            this.time.x().add(2, 12);
            Calendar calendarX = this.time.x();
            calendarX.setTime(currentBlockoutDates.get(0).getTime());
            Calendar calendarX2 = this.time.x();
            calendarX2.setTime(calendarX.getTime());
            Calendar calendar = currentBlockoutDates.get(currentBlockoutDates.size() - 1);
            for (Calendar calendar2 : currentBlockoutDates) {
                if (calendarX2.compareTo(calendar2) != 0) {
                    calendarX2.add(5, -1);
                    arrayListI.add(new n80.e(calendarX, calendarX2));
                    calendarX = this.time.x();
                    calendarX.setTime(calendar2.getTime());
                    calendarX2 = calendar2;
                }
                if (calendar2.compareTo(calendar) == 0) {
                    arrayListI.add(new n80.e(calendarX, calendarX2));
                    return arrayListI;
                }
                calendarX2.add(5, 1);
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BlockoutCalendarDataAccessor
    public String getBlockoutEndDate(String str) {
        return this.blockoutEndDatesMap.get(str);
    }

    public List<BlockoutFilterItem> getBlockoutFilterItems() {
        ArrayList arrayListI = q1.i();
        HashSet hashSetG = w2.g();
        Iterator<String> it = getProductInstanceIds().iterator();
        while (it.hasNext()) {
            ProductInstance productInstance = this.productInstanceMap.get(it.next());
            String productTypeId = productInstance.getProductTypeId();
            String text = getEntitlementName(productInstance, WDPRO_MOBILE_SHORT_NAME).getText();
            String text2 = getEntitlementName(productInstance, WDPRO_MOBILE_NAME).getText();
            String featureDescription = getFeatureDescription((List) productInstance.getFeatureIds().g(q1.i()), SUBTYPE_ADMISSION_DAYS);
            if (!hashSetG.contains(productTypeId) && !text.isEmpty()) {
                arrayListI.add(new BlockoutFilterItem(text, text2, productTypeId, featureDescription));
                hashSetG.add(productTypeId);
            }
        }
        return arrayListI;
    }

    protected abstract String getCategoryId();

    protected abstract Map<String, Price> getCumulativePricing();

    protected List<String> getDescriptions(String str) {
        ArrayList arrayListI = q1.i();
        String text = this.descriptionMap.get(str).getText();
        if (text != null) {
            Matcher matcher = Pattern.compile(LIST_TAG_REGEX).matcher(text);
            while (matcher.find()) {
                arrayListI.add(matcher.group(1));
            }
        }
        return arrayListI;
    }

    protected String getDisplayAgeGroup(String str) {
        str.getClass();
        if (str.equals(OPTION_AGE_GROUP_ADULT)) {
            return DISPLAY_AGE_GROUP_ADULT;
        }
        return !str.equals(OPTION_AGE_GROUP_CHILD) ? DISPLAY_AGE_GROUP_ALL_AGES : DISPLAY_AGE_GROUP_CHILD;
    }

    protected Name getEntitlementName(ProductInstance productInstance, String str) {
        Name name = (Name) productInstance.getNames().get(STANDARD_NAME);
        if (productInstance.getNames().containsKey(str)) {
            name = (Name) productInstance.getNames().get(str);
        }
        return name != null ? name : new Name();
    }

    protected String getFeatureDescription(List<String> list, String str) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Feature feature = this.featureMap.get(it.next());
            if (feature.getSubType().equalsIgnoreCase(str)) {
                return feature.getDescription();
            }
        }
        return "";
    }

    protected abstract ResponseEvent getNewResponseEvent();

    protected List<String> getOptionByType(String str, String str2) {
        ArrayList arrayListI = q1.i();
        if (this.productInstanceMap.get(str) != null && this.productInstanceMap.get(str).getOptions().d()) {
            for (Option option : (List) this.productInstanceMap.get(str).getOptions().c()) {
                if (option.getOptionType().equals(str2)) {
                    return option.getOptionValue();
                }
            }
        }
        return arrayListI;
    }

    public boolean getPaymentPlan() {
        return this.payMonthly;
    }

    protected abstract Map<String, Price> getPerItemPriceMap(String str, String str2);

    protected List<String> getPolicyIdsFromGroup(Iterable<String> iterable, final String str) {
        return g0.q(iterable).k(new t<String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager.1
            public boolean apply(String str2) {
                return EvasBaseDataManager.this.policyMap.get(str2).getGroup().equalsIgnoreCase(str);
            }
        }).u();
    }

    protected List<String> getPolicyIdsWithoutReservationRestriction(Iterable<String> iterable) {
        return g0.q(iterable).k(new t<String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager.2
            public boolean apply(String str) {
                return !EvasBaseDataManager.this.policyMap.get(str).getSubgroup().equalsIgnoreCase(EvasBaseDataManager.SUBGROUP_RESERVATION_RESTRICTION);
            }
        }).u();
    }

    protected String getPolicyString(Iterable<String> iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(retrieveAllPolicyText(this.policyMap.get(it.next())) + APCommerceConstants.HTML_BREAK);
        }
        return sb.toString();
    }

    protected String getPolicyStringWithHeaders(Map<String, List<String>> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            sb.append(String.format(APCommerceConstants.POLICY_HEADER_FORMAT, entry.getKey()));
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                sb.append(retrieveAllPolicyText(this.policyMap.get(it.next())) + APCommerceConstants.HTML_BREAK);
            }
        }
        return sb.toString();
    }

    protected abstract List<String> getProductInstanceIds();

    protected String getProductPriceLevelChange(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        int iCompareTo = bigDecimal.compareTo(bigDecimal2);
        if (iCompareTo != -1) {
            return iCompareTo != 1 ? SAME : UPGRADE;
        }
        return DOWNGRADE;
    }

    protected abstract List<String> getSelectedProductInstanceIdList();

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BlockoutCalendarDataAccessor
    public p<Feature> getStaticCalendarFeature(String str) {
        Map<String, Feature> map = this.featureMap;
        if (map != null) {
            if (map.containsKey(CALENDAR_LINK + str)) {
                Feature feature = this.featureMap.get(CALENDAR_LINK + str);
                if (feature.getValue().d() && feature.getDescriptions().d()) {
                    return p.e(feature);
                }
            }
        }
        return p.a();
    }

    protected String getTopPriorityAffiliationId() {
        int priorityOrder = Integer.MAX_VALUE;
        String str = "";
        for (Map.Entry<String, Affiliation> entry : this.affiliationMap.entrySet()) {
            if (entry.getValue().getPriorityOrder() < priorityOrder && productMapContains(entry.getKey())) {
                String key = entry.getKey();
                str = key;
                priorityOrder = entry.getValue().getPriorityOrder();
            }
        }
        return str;
    }

    protected boolean hasAddOns(String str) {
        return !com.disney.wdpro.commons.utils.d.a(getOptionByType(str, OPTION_KEY_ADD_ONS));
    }

    protected boolean hasBlockoutDates(String str) {
        if (this.blockoutMap.containsKey(str)) {
            return !this.blockoutMap.get(str).isEmpty();
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager
    public void initialize(Bundle bundle) {
        this.bundle = bundle;
        this.updateFetchedData = true;
        this.swid = this.authenticationManager.getUserSwid();
        if (bundle != null) {
            this.sellableOnDate = (Calendar) bundle.getSerializable(APRenewalActivity.KEY_ARG_SELLABLE_ON_DATE);
        }
    }

    protected boolean isDLR() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR;
    }

    public boolean isEligibleForMonthlyPayment() {
        if (!Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPMonthlyPayment", Boolean.class))) {
            return false;
        }
        Iterator<String> it = getSelectedProductInstanceIdList().iterator();
        while (it.hasNext()) {
            if (!this.productInstanceMap.get(it.next()).isMonthlyPaymentEligible()) {
                return false;
            }
        }
        return true;
    }

    protected boolean isWDW() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW;
    }

    protected DisplayNames makeDisplayNames(ProductInstance productInstance) {
        Name entitlementName = getEntitlementName(productInstance, WDPRO_MOBILE_NAME_BRICK_AGE_GROUP_LABEL);
        HashMap mapT = t1.t();
        mapT.put(WDPRO_MOBILE_NAME, new DisplayNameMap.DisplayName(entitlementName.getText(), entitlementName.getHtml()));
        return new DisplayNames(new DisplayNames.TicketTitle(new DisplayNameMap(mapT)), (DisplayNames.AssignTicketAgeGroupLabels) null);
    }

    protected abstract boolean productMapContains(String str);

    protected abstract ResponseEvent recreateResponse();

    protected String retrieveAllPolicyText(Policy policy) {
        StringBuilder sb = new StringBuilder();
        Iterator it = policy.getDescriptions().values().iterator();
        while (it.hasNext()) {
            sb.append(((Description) it.next()).getText());
        }
        return sb.toString();
    }

    public void setPayMonthly(boolean z) {
        this.payMonthly = z;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }
}
