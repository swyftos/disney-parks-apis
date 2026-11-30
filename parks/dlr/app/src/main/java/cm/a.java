package cm;

import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.Messaging;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00070\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0015J#\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\n2\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u001e2\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 J=\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010'R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010'R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010'R\u0014\u0010.\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010'R\u0014\u0010/\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010'R\u0014\u00100\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010'R\u0014\u00101\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010'R\u0014\u00102\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010'R\u0014\u00103\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010'R\u0014\u00104\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u0010'R\u0014\u00105\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u0010'¨\u00066"}, d2 = {"Lcm/a;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "", "data", "trackValue", "", "f", "(Ljava/util/Map;Ljava/lang/String;)V", "sendingSystem", "messageId", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", "d", "(Landroid/content/Intent;)V", "h", "(Ljava/util/Map;)V", "g", "Landroid/os/Bundle;", "b", "(Landroid/os/Bundle;)Ljava/util/Map;", "i", "(Ljava/util/Map;Landroid/content/Intent;)V", "", "e", "(Ljava/util/Map;)Z", "a", "(Landroid/content/Intent;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "NOTIFICATION_USER_INFO", "Ljava/lang/String;", "KEY_DELIVERY_ID", "KEY_BROAD_LOG_ID", "KEY_LOCAL_DELIVERY_ID", "KEY_LOCAL_BROAD_LOG_ID", "KEY_SENDING_SYSTEM", "SENDING_SYSTEM_ACC", "ACTION_TRACKING_ACS", "ACTION_TRACKING_ACC", "KEY_AJO_XDM", "KEY_AJO_TITLE", "ACTION_CLICKED", "ACTION_OPENED", "ACTION_IMPRESSION", "ACTION_DISMISS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdobeNotificationTrackingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdobeNotificationTrackingHelper.kt\ncom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,188:1\n1285#2,2:189\n1299#2,4:191\n126#3:195\n153#3,3:196\n*S KotlinDebug\n*F\n+ 1 AdobeNotificationTrackingHelper.kt\ncom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper\n*L\n128#1:189,2\n128#1:191,4\n163#1:195\n163#1:196,3\n*E\n"})
public final class a {

    @NotNull
    private final String ACTION_CLICKED;

    @NotNull
    private final String ACTION_DISMISS;

    @NotNull
    private final String ACTION_IMPRESSION;

    @NotNull
    private final String ACTION_OPENED;

    @NotNull
    private final String ACTION_TRACKING_ACC;

    @NotNull
    private final String ACTION_TRACKING_ACS;

    @NotNull
    private final String KEY_AJO_TITLE;

    @NotNull
    private final String KEY_AJO_XDM;

    @NotNull
    private final String KEY_BROAD_LOG_ID;

    @NotNull
    private final String KEY_DELIVERY_ID;

    @NotNull
    private final String KEY_LOCAL_BROAD_LOG_ID;

    @NotNull
    private final String KEY_LOCAL_DELIVERY_ID;

    @NotNull
    private final String KEY_SENDING_SYSTEM;

    @NotNull
    private final String NOTIFICATION_USER_INFO;

    @NotNull
    private final String SENDING_SYSTEM_ACC;

    @NotNull
    private final k analyticsHelper;

    @Inject
    public a(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
        this.NOTIFICATION_USER_INFO = "NOTIFICATION_USER_INFO";
        this.KEY_DELIVERY_ID = "_dId";
        this.KEY_BROAD_LOG_ID = "_mId";
        this.KEY_LOCAL_DELIVERY_ID = "deliveryId";
        this.KEY_LOCAL_BROAD_LOG_ID = "broadlogId";
        this.KEY_SENDING_SYSTEM = "sendingSystem";
        this.SENDING_SYSTEM_ACC = "ACC";
        this.ACTION_TRACKING_ACS = "tracking";
        this.ACTION_TRACKING_ACC = "trackingACC";
        this.KEY_AJO_XDM = "_xdm";
        this.KEY_AJO_TITLE = "adb_title";
        this.ACTION_CLICKED = "2";
        this.ACTION_OPENED = AnalyticsContextData.NUMBER_ONE;
        this.ACTION_IMPRESSION = "7";
        this.ACTION_DISMISS = TrackActions.DISMISS_ACTION;
    }

    private final String c(String sendingSystem, String messageId) {
        try {
            if (Intrinsics.areEqual(this.SENDING_SYSTEM_ACC, sendingSystem)) {
                return Integer.toHexString(Integer.parseInt(messageId));
            }
        } catch (NumberFormatException unused) {
        }
        return messageId;
    }

    private final void f(Map<String, String> data, String trackValue) {
        if (data == null || data.isEmpty()) {
            return;
        }
        String str = data.get(this.KEY_DELIVERY_ID);
        if (str == null) {
            str = data.get(this.KEY_LOCAL_DELIVERY_ID);
        }
        String str2 = data.get(this.KEY_BROAD_LOG_ID);
        if (str2 == null) {
            str2 = data.get(this.KEY_LOCAL_BROAD_LOG_ID);
        }
        String str3 = data.get(this.KEY_SENDING_SYSTEM);
        boolean z = str3 != null && Intrinsics.areEqual(str3, this.SENDING_SYSTEM_ACC);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str2 == null) {
            return;
        }
        linkedHashMap.put("deliveryId", str);
        linkedHashMap.put("broadlogId", c(str3, str2));
        linkedHashMap.put("sendingSystem", str3);
        linkedHashMap.put("action", trackValue);
        linkedHashMap.put("actionType", trackValue);
        this.analyticsHelper.b(z ? this.ACTION_TRACKING_ACS : this.ACTION_TRACKING_ACC, linkedHashMap);
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append("Notification tracked to ACS. Event: ");
            sb.append(trackValue);
            return;
        }
        linkedHashMap.put(this.KEY_DELIVERY_ID, str);
        linkedHashMap.put(this.KEY_BROAD_LOG_ID, str2);
        if (Intrinsics.areEqual(trackValue, this.ACTION_CLICKED)) {
            CampaignClassic.c(linkedHashMap);
        } else if (Intrinsics.areEqual(trackValue, this.ACTION_IMPRESSION)) {
            CampaignClassic.d(linkedHashMap);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Notification tracked to ACC. Event: ");
        sb2.append(trackValue);
    }

    @Nullable
    public final Intent a(@Nullable Intent intent, @Nullable String messageId, @Nullable Map<String, String> data) {
        if (intent == null) {
            return intent;
        }
        Bundle bundle = new Bundle();
        if (data != null) {
            ArrayList arrayList = new ArrayList(data.size());
            for (Map.Entry<String, String> entry : data.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
                arrayList.add(Unit.INSTANCE);
            }
        }
        intent.putExtras(bundle);
        if (data != null && messageId != null) {
            Messaging.d(intent, messageId, data);
        }
        return intent;
    }

    @NotNull
    public final Map<String, String> b(@Nullable Bundle bundle) {
        if (bundle == null) {
            return MapsKt.emptyMap();
        }
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        Set<String> set = setKeySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            Object obj2 = bundle.get((String) obj);
            linkedHashMap.put(obj, obj2 != null ? obj2.toString() : null);
        }
        return linkedHashMap;
    }

    public final void d(@NotNull Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(this.NOTIFICATION_USER_INFO)) == null) {
            return;
        }
        Map<String, String> map = (Map) obj;
        f(map, this.ACTION_CLICKED);
        f(map, this.ACTION_OPENED);
    }

    public final boolean e(@Nullable Map<String, String> data) {
        if (data == null || !data.containsKey(this.KEY_AJO_XDM)) {
            return data != null && data.containsKey(this.KEY_AJO_TITLE);
        }
        return true;
    }

    public final void g(@Nullable Intent intent) {
        if (intent == null) {
            return;
        }
        Map<String, String> mapB = b(intent.getExtras());
        if (e(mapB)) {
            Messaging.j(intent, false, this.ACTION_DISMISS);
        } else {
            f(mapB, this.ACTION_CLICKED);
        }
    }

    public final void h(@NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        e(data);
        if (e(data)) {
            return;
        }
        f(data, this.ACTION_IMPRESSION);
    }

    public final void i(@Nullable Map<String, String> data, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        e(data);
        if (data == null) {
            return;
        }
        if (e(data)) {
            Messaging.j(intent, true, (String) null);
        } else {
            f(data, this.ACTION_CLICKED);
            f(data, this.ACTION_OPENED);
        }
    }
}
