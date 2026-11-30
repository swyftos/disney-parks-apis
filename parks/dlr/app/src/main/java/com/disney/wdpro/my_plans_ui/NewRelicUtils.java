package com.disney.wdpro.my_plans_ui;

import com.google.common.base.y;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bJ4\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/NewRelicUtils;", "", "<init>", "()V", "addStringToBeTracked", "", "attributes", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "attributeKey", "attributeValue", "getBaseAttributes", AttributeName.ATTRIBUTE_ACTION_TYPE, "environment", "EventType", "EventName", "AttributeName", "AttributeValue", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NewRelicUtils {

    @NotNull
    public static final NewRelicUtils INSTANCE = new NewRelicUtils();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/NewRelicUtils$AttributeName;", "", "<init>", "()V", "ATTRIBUTE_LAND_NAME", "", "ATTRIBUTE_ENVIRONMENT", "ATTRIBUTE_SWID", "ATTRIBUTE_PLAN_ID", "ATTRIBUTE_FACILITY_ID", "ATTRIBUTE_PLAN_NAME", "ATTRIBUTE_PARK_NAME", "ATTRIBUTE_PHONE_NUMBER_TYPE", "ATTRIBUTE_PROCESS_DURATION", "ATTRIBUTE_COMPONENT_NAME_VALUE", "ATTRIBUTE_COMPONENT_VERSION", "ATTRIBUTE_ACTION_TYPE", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AttributeName {

        @NotNull
        public static final String ATTRIBUTE_ACTION_TYPE = "actionType";

        @NotNull
        public static final String ATTRIBUTE_COMPONENT_NAME_VALUE = "component";

        @NotNull
        public static final String ATTRIBUTE_COMPONENT_VERSION = "componentVersion";

        @NotNull
        public static final String ATTRIBUTE_ENVIRONMENT = "serviceEnvironment";

        @NotNull
        public static final String ATTRIBUTE_FACILITY_ID = "facilityId";

        @NotNull
        public static final String ATTRIBUTE_LAND_NAME = "land";

        @NotNull
        public static final String ATTRIBUTE_PARK_NAME = "park";

        @NotNull
        public static final String ATTRIBUTE_PHONE_NUMBER_TYPE = "phoneNumberType";

        @NotNull
        public static final String ATTRIBUTE_PLAN_ID = "itineraryItemId";

        @NotNull
        public static final String ATTRIBUTE_PLAN_NAME = "itemName";

        @NotNull
        public static final String ATTRIBUTE_PROCESS_DURATION = "processDuration";

        @NotNull
        public static final String ATTRIBUTE_SWID = "swid";

        @NotNull
        public static final AttributeName INSTANCE = new AttributeName();

        private AttributeName() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/NewRelicUtils$AttributeValue;", "", "<init>", "()V", "PHONE_TYPE_LOCAL", "", "PHONE_TYPE_FACILITY", "COMPONENT_NAME", "ACTION_TYPE_SYSTEM_LOG", "ACTION_TYPE_SYSTEM_ERROR", "ACTION_TYPE_USER", "ACTION_TYPE_SYSTEM_WARNING", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AttributeValue {

        @NotNull
        public static final String ACTION_TYPE_SYSTEM_ERROR = "systemError";

        @NotNull
        public static final String ACTION_TYPE_SYSTEM_LOG = "systemLog";

        @NotNull
        public static final String ACTION_TYPE_SYSTEM_WARNING = "systemWarning";

        @NotNull
        public static final String ACTION_TYPE_USER = "systemUser";

        @NotNull
        public static final String COMPONENT_NAME = "myPlansUI";

        @NotNull
        public static final AttributeValue INSTANCE = new AttributeValue();

        @NotNull
        public static final String PHONE_TYPE_FACILITY = "facilityPhone";

        @NotNull
        public static final String PHONE_TYPE_LOCAL = "localPhone";

        private AttributeValue() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/NewRelicUtils$EventName;", "", "<init>", "()V", "EEC_DETAIL_SCREEN_ERROR", "", "EVENT_NAME_EEC_CANCELLATION_PHONE", "EVENT_NAME_ITINERARY_CACHE_FETCH", "EVENT_NAME_ITINERARY_SERVICE_CALL", "EVENT_NAME_RECYCLER_VIEW_IOOBE", "EVENT_NAME_EEC_IN_DB_NOT_FOUND", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EventName {

        @NotNull
        public static final String EEC_DETAIL_SCREEN_ERROR = "EEC Detail Screen Error";

        @NotNull
        public static final String EVENT_NAME_EEC_CANCELLATION_PHONE = "EEC Cancellation Phone";

        @NotNull
        public static final String EVENT_NAME_EEC_IN_DB_NOT_FOUND = "Enchanting Extras Plan not found in Database";

        @NotNull
        public static final String EVENT_NAME_ITINERARY_CACHE_FETCH = "Itinerary Cache Fetch";

        @NotNull
        public static final String EVENT_NAME_ITINERARY_SERVICE_CALL = "Itinerary Service Call Completed";

        @NotNull
        public static final String EVENT_NAME_RECYCLER_VIEW_IOOBE = "Recycler View Index Out Of Bound Exception";

        @NotNull
        public static final EventName INSTANCE = new EventName();

        private EventName() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/NewRelicUtils$EventType;", "", "<init>", "()V", "EVENT_TYPE_MY_PLANS", "", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EventType {

        @NotNull
        public static final String EVENT_TYPE_MY_PLANS = "Mobile_Itinerary";

        @NotNull
        public static final EventType INSTANCE = new EventType();

        private EventType() {
        }
    }

    private NewRelicUtils() {
    }

    @JvmStatic
    @NotNull
    public static final HashMap<String, Object> getBaseAttributes(@NotNull String actionType, @NotNull String environment) {
        Intrinsics.checkNotNullParameter(actionType, AttributeName.ATTRIBUTE_ACTION_TYPE);
        Intrinsics.checkNotNullParameter(environment, "environment");
        HashMap<String, Object> map = new HashMap<>();
        NewRelicUtils newRelicUtils = INSTANCE;
        newRelicUtils.addStringToBeTracked(map, AttributeName.ATTRIBUTE_COMPONENT_NAME_VALUE, AttributeValue.COMPONENT_NAME);
        newRelicUtils.addStringToBeTracked(map, AttributeName.ATTRIBUTE_COMPONENT_VERSION, BuildConfig.VERSION_NAME);
        newRelicUtils.addStringToBeTracked(map, AttributeName.ATTRIBUTE_ENVIRONMENT, environment);
        newRelicUtils.addStringToBeTracked(map, AttributeName.ATTRIBUTE_ACTION_TYPE, actionType);
        return map;
    }

    public final void addStringToBeTracked(@NotNull HashMap<String, Object> attributes, @NotNull String attributeKey, @NotNull String attributeValue) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(attributeKey, "attributeKey");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        if (y.b(attributeValue)) {
            return;
        }
        attributes.put(attributeKey, attributeValue);
    }
}
