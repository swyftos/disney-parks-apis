package com.disney.wdpro.photopass.services.utils;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bf\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010E\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010GR\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010GR\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010GR\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/disney/wdpro/photopass/services/utils/PhotoPassConstants;", "", "<init>", "()V", "ID_REQUEST", "", "CONVERSATION_ID_FORMAT", "CONVERSATION_ID", "APP_IDENTIFIER", "PLATFORM_IDENTIFIER", "ANDROID_PLATFORM", "PAGE_SIZE", "ENCOUNTER_SIZE", "ACCEPT_LANGUAGE", "ENCOUNTER_DESCENDING", "MEDIA_GUEST_PREFIX", "BUSINESS_MICROSERVICE", "PREVIEW_WALL", "DASHBOARD_FILTER", "EZPRINTS_DCUSTOMER", "EZPRINTS_SERVICES", "EZPRINTS_SAVE", "EZPRINTS_TIMEOUT", "LAL_MICROSERVICE_PATH", "LAL_AR_MODEL_PATH", "LAL_MODEL_PATH", "LAL_NAME_PATH", "LAL_NAMES_PATH", "LAL_PREVIEW_PHOTO_PATH", "LAL_ELIGIBLE_PHOTO_PATH", "LAL_STOCK_PHOTO_PATH", "LAL_ELIGIBLE_GUEST_PREFIX", "LAL_FEATURED_ONLY_PREFIX", "LAL_SHARE_ID_PREFIX", "LAL_GUEST_PATH", "LAL_AR_PLUS", "ARPLUS_BUSINESS_MICROSERVICES_PATH", "ARPLUS_PATH", "ARPLUS_ELIGIBLE_PATH", "ARPLUS_GUEST_PATH", "STORYBOOK_BUSINESS_MICROSERVICES_PATH", "STORYBOOK_PATH", "STORYBOOK_ELIGIBLE_PATH", "STORYBOOK_ELIGIBLE_MEDIA_PATH", "STORYBOOK_GUEST_PATH", "STORYBOOK_MEDIA_LIST_MICROSERVICE_PATH", "STORYBOOK_MEDIA_STORYBOOKING_ELIGIBILITY", "STORYBOOK_AUTOMATED_UI_PATH", "STORYBOOK_AUTOMATED_VERSION_PATH", "STORYBOOK_MANUAL_PATH", "STORYBOOK_AUTOMATED_PATH", "STORYBOOK_FILTERED_TEMPLATE_ELIGIBILITY", "TITUS_PHOTOPASS_API_PATH", "TITUS_ONE_CLICK_PATH", "TITUS_PRODUCT_PATH", "TITUS_SKU_PATH", "TITUS_ORDER_PATH", "TITUS_ITEM_PATH", "TITUS_SALES_PATH", "TITUS_SESSION_INIT_PATH", "TITUS_CHECKOUT_CONFIRM_PATH", "TITUS_HEADER_DATE", "TITUS_HEADER_PRODUCT_SKU", "TITUS_HEADER_ORDER_ID", "TITUS_CORRELATION_ID_KEY", "TITUS_USER_AGENT", "TITUS_USER_AGENT_FORMAT", "TITUS_USER_AGENT_VALUE", "TITUS_X_USER_ID", "TITUS_FIND_PRODUCT_BY_ID_URL", "getTITUS_FIND_PRODUCT_BY_ID_URL", "()Ljava/lang/String;", "TITUS_ADD_ITEM_TO_ORDER_URL", "getTITUS_ADD_ITEM_TO_ORDER_URL", "TITUS_INIT_PAYMENT_SESSION_URL", "getTITUS_INIT_PAYMENT_SESSION_URL", "TITUS_CONFIRM_ORDER_URL", "getTITUS_CONFIRM_ORDER_URL", "EXPIRATION_MEDIA_LIST_MICROSERVICE_PATH", "EXPIRATION_VERSION_PATH", "EXPIRATION_ELIGIBLE_PATH", "EXPIRATION_EXTENSION_PATH", "COMMERCE_MICROSERVICE_PATH", "COMMERCE_VERSION_PATH", "COMMERCE_PATH", "COMMERCE_GUEST_PATH", "COMMERCE_PRODUCT_PATH", "COMMERCE_PRODUCT_EXTENSION", "INPUT_PARSING_DATE_FORMAT", "DISPLAY_SELECTED_DATE_FORMAT", "DISPLAY_SELECTED_DATE_TIME_FORMAT", "DISPLAY_VIRTUAL_PREVIEW_WALL_DATE_FORMAT", "ACTIVATE_ENTITLEMENT_DATE_FORMAT", "ONE_CLICK_PURCHASE_DATE_FORMAT", "STORE_ID_KEY", "STORE_ID_VALUE", "AFFILIATIONS_KEY", "AFFILIATIONS_VALUE", "REQUESTOR_ID_KEY", "REQUESTOR_ID_VALUE", "DESTINATION_ID_KEY", "DESTINATION_ID_VALUE", "PRICE_GRID_TYPE_KEY", "PRICE_GRID_TYPE_VALUE", "CATEGORY_KEY", "CATEGORY_VALUE", "MEDIA_REPORTING_SERVICE_PATH", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class PhotoPassConstants {

    @NotNull
    public static final String ACCEPT_LANGUAGE = "Accept-Language";

    @NotNull
    public static final String ACTIVATE_ENTITLEMENT_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ssXXX";

    @NotNull
    public static final String AFFILIATIONS_KEY = "affiliations";

    @NotNull
    public static final String AFFILIATIONS_VALUE = "STD_GST";

    @NotNull
    public static final String ANDROID_PLATFORM = "ANDROID";

    @NotNull
    public static final String APP_IDENTIFIER = "source-appl-id";

    @NotNull
    public static final String ARPLUS_BUSINESS_MICROSERVICES_PATH = "business-microservice";

    @NotNull
    public static final String ARPLUS_ELIGIBLE_PATH = "eligible";

    @NotNull
    public static final String ARPLUS_GUEST_PATH = "guest";

    @NotNull
    public static final String ARPLUS_PATH = "ar-plus";

    @NotNull
    public static final String BUSINESS_MICROSERVICE = "business-microservice";

    @NotNull
    public static final String CATEGORY_KEY = "category";

    @NotNull
    public static final String CATEGORY_VALUE = "PhotoPass";

    @NotNull
    public static final String COMMERCE_GUEST_PATH = "guest";

    @NotNull
    public static final String COMMERCE_MICROSERVICE_PATH = "commerce-microservice";

    @NotNull
    public static final String COMMERCE_PATH = "commerce";

    @NotNull
    public static final String COMMERCE_PRODUCT_EXTENSION = "extension";

    @NotNull
    public static final String COMMERCE_PRODUCT_PATH = "product";

    @NotNull
    public static final String COMMERCE_VERSION_PATH = "v1";

    @NotNull
    public static final String CONVERSATION_ID = "Conversation-Id";

    @NotNull
    public static final String CONVERSATION_ID_FORMAT = "conversation-id-%d";

    @NotNull
    public static final String DASHBOARD_FILTER = "dashboard";

    @NotNull
    public static final String DESTINATION_ID_KEY = "destinationId";

    @NotNull
    public static final String DESTINATION_ID_VALUE = "80007798";

    @NotNull
    public static final String DISPLAY_SELECTED_DATE_FORMAT = "EEEE, MMM dd, yyyy";

    @NotNull
    public static final String DISPLAY_SELECTED_DATE_TIME_FORMAT = "MMMM dd, yyyy • hh:mm a";

    @NotNull
    public static final String DISPLAY_VIRTUAL_PREVIEW_WALL_DATE_FORMAT = "EE, MMM dd, hh:mm a";

    @NotNull
    public static final String ENCOUNTER_DESCENDING = "Encounter-Descending";

    @NotNull
    public static final String ENCOUNTER_SIZE = "Encounter-Size";

    @NotNull
    public static final String EXPIRATION_ELIGIBLE_PATH = "eligible";

    @NotNull
    public static final String EXPIRATION_EXTENSION_PATH = "extension";

    @NotNull
    public static final String EXPIRATION_MEDIA_LIST_MICROSERVICE_PATH = "media-list-microservice";

    @NotNull
    public static final String EXPIRATION_VERSION_PATH = "v2";

    @NotNull
    public static final String EZPRINTS_DCUSTOMER = "dcustomer";

    @NotNull
    public static final String EZPRINTS_SAVE = "save?eswid=";

    @NotNull
    public static final String EZPRINTS_SERVICES = "services";

    @NotNull
    public static final String EZPRINTS_TIMEOUT = "8000";

    @NotNull
    public static final String ID_REQUEST = "photopass/%s";

    @NotNull
    public static final String INPUT_PARSING_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @NotNull
    public static final PhotoPassConstants INSTANCE = new PhotoPassConstants();

    @NotNull
    public static final String LAL_AR_MODEL_PATH = "ar-model-exp";

    @NotNull
    public static final String LAL_AR_PLUS = "ar-plus";

    @NotNull
    public static final String LAL_ELIGIBLE_GUEST_PREFIX = "eligible/guest";

    @NotNull
    public static final String LAL_ELIGIBLE_PHOTO_PATH = "eligible-media";

    @NotNull
    public static final String LAL_FEATURED_ONLY_PREFIX = "featuredOnly";

    @NotNull
    public static final String LAL_GUEST_PATH = "guest";

    @NotNull
    public static final String LAL_MICROSERVICE_PATH = "media-list-microservice";

    @NotNull
    public static final String LAL_MODEL_PATH = "cinderella-castle";

    @NotNull
    public static final String LAL_NAMES_PATH = "legacies";

    @NotNull
    public static final String LAL_NAME_PATH = "legacy";

    @NotNull
    public static final String LAL_PREVIEW_PHOTO_PATH = "preview";

    @NotNull
    public static final String LAL_SHARE_ID_PREFIX = "shareId";

    @NotNull
    public static final String LAL_STOCK_PHOTO_PATH = "stock-media";

    @NotNull
    public static final String MEDIA_GUEST_PREFIX = "media/guest";

    @NotNull
    public static final String MEDIA_REPORTING_SERVICE_PATH = "media-reporting-service/reporting/v1";

    @NotNull
    public static final String ONE_CLICK_PURCHASE_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final String PAGE_SIZE = "Pagesize";

    @NotNull
    public static final String PLATFORM_IDENTIFIER = "x-app-id";

    @NotNull
    public static final String PREVIEW_WALL = "preview-wall";

    @NotNull
    public static final String PRICE_GRID_TYPE_KEY = "priceGridType";

    @NotNull
    public static final String PRICE_GRID_TYPE_VALUE = "regular";

    @NotNull
    public static final String REQUESTOR_ID_KEY = "requestorId";

    @NotNull
    public static final String REQUESTOR_ID_VALUE = "mobile";

    @NotNull
    public static final String STORE_ID_KEY = "storeId";

    @NotNull
    public static final String STORE_ID_VALUE = "wdw_mobile";

    @NotNull
    public static final String STORYBOOK_AUTOMATED_PATH = "automated";

    @NotNull
    public static final String STORYBOOK_AUTOMATED_UI_PATH = "ui";

    @NotNull
    public static final String STORYBOOK_AUTOMATED_VERSION_PATH = "v1";

    @NotNull
    public static final String STORYBOOK_BUSINESS_MICROSERVICES_PATH = "business-microservice";

    @NotNull
    public static final String STORYBOOK_ELIGIBLE_MEDIA_PATH = "eligible-media";

    @NotNull
    public static final String STORYBOOK_ELIGIBLE_PATH = "eligible";

    @NotNull
    public static final String STORYBOOK_FILTERED_TEMPLATE_ELIGIBILITY = "media-storybooking-template-eligibility";

    @NotNull
    public static final String STORYBOOK_GUEST_PATH = "guest";

    @NotNull
    public static final String STORYBOOK_MANUAL_PATH = "manual";

    @NotNull
    public static final String STORYBOOK_MEDIA_LIST_MICROSERVICE_PATH = "media-list-microservice";

    @NotNull
    public static final String STORYBOOK_MEDIA_STORYBOOKING_ELIGIBILITY = "media-storybooking-eligibility";

    @NotNull
    public static final String STORYBOOK_PATH = "storybook";

    @NotNull
    private static final String TITUS_ADD_ITEM_TO_ORDER_URL;

    @NotNull
    private static final String TITUS_CHECKOUT_CONFIRM_PATH = "checkout-confirm";

    @NotNull
    private static final String TITUS_CONFIRM_ORDER_URL;

    @NotNull
    public static final String TITUS_CORRELATION_ID_KEY = "Correlation-Id";

    @NotNull
    private static final String TITUS_FIND_PRODUCT_BY_ID_URL;

    @NotNull
    public static final String TITUS_HEADER_DATE = "Date";

    @NotNull
    public static final String TITUS_HEADER_ORDER_ID = "Order-Id";

    @NotNull
    public static final String TITUS_HEADER_PRODUCT_SKU = "Product-Sku";

    @NotNull
    private static final String TITUS_INIT_PAYMENT_SESSION_URL;

    @NotNull
    private static final String TITUS_ITEM_PATH = "item";

    @NotNull
    private static final String TITUS_ONE_CLICK_PATH = "one-click";

    @NotNull
    private static final String TITUS_ORDER_PATH = "order";

    @NotNull
    private static final String TITUS_PHOTOPASS_API_PATH = "photopass-api";

    @NotNull
    private static final String TITUS_PRODUCT_PATH = "product";

    @NotNull
    private static final String TITUS_SALES_PATH = "sales";

    @NotNull
    private static final String TITUS_SESSION_INIT_PATH = "session-init";

    @NotNull
    private static final String TITUS_SKU_PATH = "SKU";

    @NotNull
    public static final String TITUS_USER_AGENT = "User-Agent";

    @NotNull
    public static final String TITUS_USER_AGENT_FORMAT = "%s-%d";

    @NotNull
    public static final String TITUS_USER_AGENT_VALUE = "ANDROID";

    @NotNull
    public static final String TITUS_X_USER_ID = "x-user-id";

    static {
        PhotoPassServicesUtil photoPassServicesUtil = PhotoPassServicesUtil.INSTANCE;
        TITUS_FIND_PRODUCT_BY_ID_URL = photoPassServicesUtil.buildURL(TITUS_PHOTOPASS_API_PATH, TITUS_ONE_CLICK_PATH, "product", TITUS_SKU_PATH);
        TITUS_ADD_ITEM_TO_ORDER_URL = photoPassServicesUtil.buildURL(TITUS_PHOTOPASS_API_PATH, TITUS_ONE_CLICK_PATH, TITUS_ORDER_PATH, TITUS_ITEM_PATH);
        TITUS_INIT_PAYMENT_SESSION_URL = photoPassServicesUtil.buildURL(TITUS_PHOTOPASS_API_PATH, TITUS_ONE_CLICK_PATH, TITUS_SALES_PATH, TITUS_SESSION_INIT_PATH);
        TITUS_CONFIRM_ORDER_URL = photoPassServicesUtil.buildURL(TITUS_PHOTOPASS_API_PATH, TITUS_ONE_CLICK_PATH, TITUS_SALES_PATH, TITUS_CHECKOUT_CONFIRM_PATH);
    }

    private PhotoPassConstants() {
    }

    @NotNull
    public final String getTITUS_ADD_ITEM_TO_ORDER_URL() {
        return TITUS_ADD_ITEM_TO_ORDER_URL;
    }

    @NotNull
    public final String getTITUS_CONFIRM_ORDER_URL() {
        return TITUS_CONFIRM_ORDER_URL;
    }

    @NotNull
    public final String getTITUS_FIND_PRODUCT_BY_ID_URL() {
        return TITUS_FIND_PRODUCT_BY_ID_URL;
    }

    @NotNull
    public final String getTITUS_INIT_PAYMENT_SESSION_URL() {
        return TITUS_INIT_PAYMENT_SESSION_URL;
    }
}
