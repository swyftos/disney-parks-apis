package com.disney.wdpro.opp.dine.data.services.util;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.settings.f;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\u0010\u001a\u00020\u000f2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\n2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0013J+\u0010\u0017\u001a\u00020\u000f2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00152\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/util/OppServicesCrashHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/o;Landroid/content/Context;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "map", "facilityId", "productId", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "", "addNullModifierSharedFields", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "recordNullModifierGroupEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "recordNullModifierCategoryEvent", "", "eventName", "recordCustomEvent", "(Ljava/util/Map;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/settings/f;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppServicesCrashHelper {

    @NotNull
    public static final String CATEGORY = "category";

    @NotNull
    public static final String GROUP = "group";

    @NotNull
    public static final String MODIFIER_MAPPING_DESCRIPTION = "Logged when there is an error mapping the VN menu";

    @NotNull
    public static final String OPP_EVENT_TYPE = "Mobile_OrderPayPickUp";

    @NotNull
    public static final String OPP_MAP_MENU_EVENT_NAME = "MapMenu";

    @NotNull
    public static final String OPP_SERVICES_ERROR_DESCRIPTION = "errorDescription";

    @NotNull
    public static final String OPP_SERVICES_ERROR_ENVIRONMENT = "environment";

    @NotNull
    public static final String OPP_SERVICES_ERROR_FACILITY_ID = "facilityId";

    @NotNull
    public static final String OPP_SERVICES_ERROR_MODIFIER_TYPE = "modifierType";

    @NotNull
    public static final String OPP_SERVICES_ERROR_PRODUCT_ID = "productId";

    @NotNull
    public static final String OPP_SERVICES_ERROR_PRODUCT_NAME = "productName";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final f secretConfig;
    public static final int $stable = 8;

    @Inject
    public OppServicesCrashHelper(@NotNull o oVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.crashHelper = oVar;
        this.secretConfig = new f(context, (String) null, 2, (DefaultConstructorMarker) null).fetch();
    }

    private final void addNullModifierSharedFields(HashMap<String, Object> map, String facilityId, String productId, String productName) {
        map.put(OPP_SERVICES_ERROR_DESCRIPTION, MODIFIER_MAPPING_DESCRIPTION);
        map.put(OPP_SERVICES_ERROR_ENVIRONMENT, this.secretConfig.getSelectedEnvironment());
        map.put("facilityId", facilityId);
        map.put("productId", productId);
        map.put(OPP_SERVICES_ERROR_PRODUCT_NAME, productName);
    }

    public final void recordCustomEvent(@NotNull Map<String, ? extends Object> map, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.crashHelper.recordCustomEvent(OPP_EVENT_TYPE, eventName, map);
    }

    public final void recordNullModifierCategoryEvent(@NotNull String facilityId, @NotNull String productId, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, OPP_SERVICES_ERROR_PRODUCT_NAME);
        HashMap<String, Object> map = new HashMap<>();
        addNullModifierSharedFields(map, facilityId, productId, productName);
        map.put(OPP_SERVICES_ERROR_MODIFIER_TYPE, CATEGORY);
        recordCustomEvent(map, OPP_MAP_MENU_EVENT_NAME);
    }

    public final void recordNullModifierGroupEvent(@NotNull String facilityId, @NotNull String productId, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, OPP_SERVICES_ERROR_PRODUCT_NAME);
        HashMap<String, Object> map = new HashMap<>();
        addNullModifierSharedFields(map, facilityId, productId, productName);
        map.put(OPP_SERVICES_ERROR_MODIFIER_TYPE, GROUP);
        recordCustomEvent(map, OPP_MAP_MENU_EVENT_NAME);
    }
}
