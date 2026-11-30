package com.disney.wdpro.park.analytics;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.permissions.a0;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 X2\u00020\u0001:\u0001YB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00190\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\"\u0010#Jo\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b+\u0010,Jo\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b0\u0010\u0018J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b3\u0010\u0015J?\u00108\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u0001042\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n042\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\n06¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\r¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u00020\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR2\u0010V\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130U0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/park/analytics/f;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Landroid/content/Context;)V", "Ljm/f;", "permissions", "", "q", "(Ljm/f;)Ljava/lang/String;", "Lcom/disney/wdpro/park/analytics/b;", "analyticsUserSettings", "", "k", "(Lcom/disney/wdpro/park/analytics/b;)Ljava/util/Map;", "moduleId", "", "o", "(Ljava/lang/String;)Ljava/util/List;", "id", "v", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "cardList", "", "A", "(Ljava/util/List;)V", "", "customPosition", "analyticsListValue", "d", "(ILjava/lang/String;Ljava/util/List;)V", "ctaText", "title", "imageRef", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "buttonType", a.TEMPLATE, "analyticsPageDetailName", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "dynamicModuleId", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "p", "s", "()Ljava/lang/String;", "r", "", "analytics", "", "forceAnalyticsKeys", "h", "(Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;", "m", "()Lcom/disney/wdpro/park/analytics/b;", "y", "(Lcom/disney/wdpro/park/analytics/b;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "l", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/park/monitor/a;", "analyticsUserSettingsCache", "Lcom/disney/wdpro/park/monitor/a;", "n", "()Lcom/disney/wdpro/park/monitor/a;", "setAnalyticsUserSettingsCache", "(Lcom/disney/wdpro/park/monitor/a;)V", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/a0;", "x", "()Lcom/disney/wdpro/support/permissions/a0;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/a0;)V", "Lkotlin/Pair;", "analyticsListValueMap", "Ljava/util/Map;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtil.kt\ncom/disney/wdpro/park/analytics/AnalyticsUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,334:1\n1878#2,3:335\n1#3:338\n561#4:339\n546#4,6:340\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtil.kt\ncom/disney/wdpro/park/analytics/AnalyticsUtil\n*L\n95#1:335,3\n230#1:339\n230#1:340,6\n*E\n"})
public class f {

    @NotNull
    private static final String BLUETOOTH_FORMAT = "Connect(%s);Scan(%s);Advertise(%s)";

    @NotNull
    private static final String BLUETOOTH_PERMISSION_DENIED = "0";

    @NotNull
    private static final String BLUETOOTH_PERMISSION_GRANTED = "1";

    @NotNull
    private static final String BLUETOOTH_PERMISSION_UNKNOWN = "Unkn";

    @NotNull
    private static final String DEFAULT_KEY = "default";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String LOCATION_GENERAL = "General";

    @NotNull
    private static final String LOCATION_PRECISE = "Precise";

    @NotNull
    private static final String SHOWCASE_LARGE_TEMPLATE_TYPE = "com.disney.dashboard.template.showcase_large";

    @NotNull
    private static final String VIDEO_CONTENT_HUB = "Content Hub";

    @NotNull
    private static final String VIDEO_HOME_SCREEN = "Homescreen";

    @NotNull
    private static final String VIDEO_MODULE = "com.disney.dashboard.module.video";

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Map<String, Pair<Integer, List<String>>> analyticsListValueMap;

    @Inject
    public com.disney.wdpro.park.monitor.a analyticsUserSettingsCache;

    @NotNull
    private final Context context;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Inject
    public a0 permissionsUtil;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull LiveConfigurations liveConfigurations, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(context, "context");
        this.liveConfigurations = liveConfigurations;
        this.context = context;
        this.analyticsListValueMap = new LinkedHashMap();
    }

    public static /* synthetic */ void e(f fVar, int i, String str, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addModuleAnalytics");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        fVar.d(i, str, list);
    }

    public static /* synthetic */ Map i(f fVar, String str, String str2, String str3, CardItem.Module module, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDashboardCardAnalyticsMap");
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = str2;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        return fVar.f(str, str2, str3, module, str4, str5, str6, str7);
    }

    public static /* synthetic */ Map j(f fVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDashboardCardAnalyticsMap");
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = str2;
        }
        if ((i & 128) != 0) {
            str8 = null;
        }
        return fVar.g(str, str2, str3, str4, str5, str6, str7, str8);
    }

    private final Map<String, String> k(AnalyticsUserSettings analyticsUserSettings) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(a.USER_SETTINGS_LOCATION_INFO, analyticsUserSettings.getLocationInfo()), TuplesKt.to(a.USER_SETTINGS_BLUETOOTH, analyticsUserSettings.getBluetoothEnabled()), TuplesKt.to(a.USER_SETTINGS_OPTIN, analyticsUserSettings.getOptin()), TuplesKt.to(a.USER_SETTINGS_BLUETOOTH_BACKGROUND, analyticsUserSettings.getBluetoothBackground()), TuplesKt.to(a.USER_SETTINGS_LOCATION_DEVICE, analyticsUserSettings.getLocationDevice()), TuplesKt.to(a.USER_SETTINGS_LOCATION_PRECISE, analyticsUserSettings.getLocationPrecise())});
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    private final List<String> o(String moduleId) {
        String str;
        Map analyticsListValuesMap = this.liveConfigurations.getAnalyticsListValuesMap();
        if (analyticsListValuesMap == null) {
            str = a.UNDEFINED;
        } else {
            str = (String) analyticsListValuesMap.get(moduleId);
            if (str == null) {
                str = (String) analyticsListValuesMap.get(DEFAULT_KEY);
            }
            if (str == null) {
                str = a.UNDEFINED;
            }
        }
        return CollectionsKt.listOf(str);
    }

    private final String q(jm.f permissions) {
        if (Build.VERSION.SDK_INT > 30) {
            return x().l(this.context, permissions) ? BLUETOOTH_PERMISSION_GRANTED : BLUETOOTH_PERMISSION_DENIED;
        }
        return BLUETOOTH_PERMISSION_UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        final int iIntValue = ((Number) pair.component1()).intValue();
        return CollectionsKt.joinToString$default((List) pair.component2(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.e
            public final Object invoke(Object obj) {
                return f.u(iIntValue, (String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "sList");
        return i + ":" + str;
    }

    private final String v(String id) {
        String strJoinToString$default;
        synchronized (this.analyticsListValueMap) {
            try {
                Pair<Integer, List<String>> pair = this.analyticsListValueMap.get(id);
                if (pair != null) {
                    final int iIntValue = ((Number) pair.component1()).intValue();
                    strJoinToString$default = CollectionsKt.joinToString$default((List) pair.component2(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.c
                        public final Object invoke(Object obj) {
                            return f.w(iIntValue, (String) obj);
                        }
                    }, 30, (Object) null);
                    if (strJoinToString$default == null) {
                        strJoinToString$default = CollectionsKt.joinToString$default(o(id), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(o(id), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence w(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "sList");
        return i + ":" + str;
    }

    public static /* synthetic */ void z(f fVar, AnalyticsUserSettings analyticsUserSettings, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendUserSettings");
        }
        if ((i & 1) != 0) {
            analyticsUserSettings = fVar.m();
        }
        fVar.y(analyticsUserSettings);
    }

    public final void A(@NotNull List<? extends CardViewItem<? extends CardItem>> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        synchronized (this.analyticsListValueMap) {
            try {
                this.analyticsListValueMap.clear();
                int i = 0;
                for (Object obj : cardList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CardViewItem cardViewItem = (CardViewItem) obj;
                    Map<String, Pair<Integer, List<String>>> map = this.analyticsListValueMap;
                    String dynamicModuleId = cardViewItem.getCardItem().getDynamicModuleId();
                    Integer numValueOf = Integer.valueOf(i2);
                    List<String> analyticsSListValues = cardViewItem.getCardItem().getAnalyticsSListValues();
                    if (analyticsSListValues == null) {
                        analyticsSListValues = o(cardViewItem.getCardItem().getDynamicModuleId());
                    }
                    map.put(dynamicModuleId, TuplesKt.to(numValueOf, analyticsSListValues));
                    i = i2;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(int customPosition, @NotNull String moduleId, @NotNull List<String> analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(analyticsListValue, "analyticsListValue");
        synchronized (this.analyticsListValueMap) {
            try {
                if (!this.analyticsListValueMap.containsKey(moduleId)) {
                    this.analyticsListValueMap.put(moduleId, TuplesKt.to(Integer.valueOf(customPosition), analyticsListValue));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final Map<String, String> f(@Nullable String ctaText, @Nullable String title, @Nullable String imageRef, @Nullable CardItem.Module moduleId, @Nullable String buttonType, @Nullable String templateType, @Nullable String analyticsPageDetailName, @Nullable String analyticsListValue) {
        return g(ctaText, title, imageRef, moduleId != null ? moduleId.getId() : null, buttonType, templateType, analyticsPageDetailName, analyticsListValue);
    }

    @NotNull
    public final Map<String, String> g(@Nullable String ctaText, @Nullable String title, @Nullable String imageRef, @Nullable String dynamicModuleId, @Nullable String buttonType, @Nullable String templateType, @Nullable String analyticsPageDetailName, @Nullable String analyticsListValue) {
        String string;
        Pair pair = TuplesKt.to("action", "ModuleClick");
        Pair pair2 = TuplesKt.to("link.category", "Dashboard");
        String str = "";
        if (buttonType == null) {
            buttonType = "";
        }
        if (ctaText == null) {
            ctaText = "";
        }
        Pair pair3 = TuplesKt.to(a.LINK_TYPE, buttonType + ":" + ctaText);
        if (analyticsPageDetailName == null) {
            analyticsPageDetailName = "";
        }
        Pair pair4 = TuplesKt.to(a.PAGE_DETAILNAME, analyticsPageDetailName);
        Pair pair5 = TuplesKt.to(a.MODULE_ID, dynamicModuleId == null ? "None" : dynamicModuleId);
        if (analyticsListValue != null && (string = StringsKt.trim(analyticsListValue).toString()) != null) {
            str = string;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to("s.list1", ":" + str)});
        if (imageRef != null && imageRef.length() != 0) {
            mapMutableMapOf.put("assetid", p(imageRef));
        }
        if (templateType != null && templateType.length() != 0) {
            mapMutableMapOf.put(a.TEMPLATE, templateType);
        }
        if (dynamicModuleId == null || dynamicModuleId.length() == 0 || !StringsKt.startsWith$default(dynamicModuleId, VIDEO_MODULE, false, 2, (Object) null) || !Intrinsics.areEqual(templateType, SHOWCASE_LARGE_TEMPLATE_TYPE)) {
            mapMutableMapOf.put(a.VIDEO_DISCOVERY_SOURCE, VIDEO_HOME_SCREEN);
            return mapMutableMapOf;
        }
        mapMutableMapOf.put(a.VIDEO_DISCOVERY_SOURCE, VIDEO_CONTENT_HUB);
        return mapMutableMapOf;
    }

    @Nullable
    public final Map<String, String> h(@NotNull Map<String, String> analytics, @NotNull Set<String> forceAnalyticsKeys) {
        String strV;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : analytics.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "action") && !Intrinsics.areEqual(entry.getKey(), a.BRAZE_CONTENT_CARD)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(linkedHashMap);
        if (!forceAnalyticsKeys.contains("s.list1") && (strV = v(mutableMap.get(a.MODULE_ID))) != null) {
            mutableMap.put("s.list1", strV);
        }
        return mutableMap;
    }

    @NotNull
    public final com.disney.wdpro.analytics.k l() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final AnalyticsUserSettings m() {
        String str;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        boolean zK = x().k(this.context);
        boolean zJ = x().j();
        boolean zAreNotificationsEnabled = notificationManagerCompatFrom.areNotificationsEnabled();
        boolean zL = x().l(this.context, jm.f.LOCATION_COURSE);
        boolean zL2 = x().l(this.context, jm.f.LOCATION);
        boolean z = androidx.core.content.a.checkSelfPermission(this.context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        if (zL && z) {
            str = a.PERMISSION_ALWAYS;
        } else {
            str = zL ? a.PERMISSION_WHILE_IN_USE : a.PERMISSION_NEVER;
        }
        String str2 = str;
        String strQ = q(jm.f.BLUETOOTH_CONNECT);
        String strQ2 = q(jm.f.BLUETOOTH_SCAN);
        String strQ3 = q(jm.f.BLUETOOTH_ADVERTISE);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(BLUETOOTH_FORMAT, Arrays.copyOf(new Object[]{strQ, strQ2, strQ3}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return new AnalyticsUserSettings(str2, str3, a.a(zAreNotificationsEnabled), zJ ? a.BLUETOOTH_ON : a.BLUETOOTH_OFF, zK ? a.LOCATION_ON : a.LOCATION_OFF, zL2 ? LOCATION_PRECISE : LOCATION_GENERAL);
    }

    @NotNull
    public final com.disney.wdpro.park.monitor.a n() {
        com.disney.wdpro.park.monitor.a aVar = this.analyticsUserSettingsCache;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUserSettingsCache");
        return null;
    }

    @NotNull
    public final String p(@Nullable String imageRef) {
        if (imageRef == null) {
            return "None";
        }
        Uri uri = Uri.parse(imageRef);
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
        return lastPathSegment == null ? "None" : lastPathSegment;
    }

    @NotNull
    public final List<String> r(@NotNull String moduleId) {
        List<String> listO;
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.analyticsListValueMap) {
            try {
                Pair<Integer, List<String>> pair = this.analyticsListValueMap.get(moduleId);
                if (pair == null || (listO = (List) pair.getSecond()) == null) {
                    listO = o(moduleId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listO;
    }

    @NotNull
    public final String s() {
        String strJoinToString$default;
        synchronized (this.analyticsListValueMap) {
            strJoinToString$default = CollectionsKt.joinToString$default(this.analyticsListValueMap.values(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.d
                public final Object invoke(Object obj) {
                    return f.t((Pair) obj);
                }
            }, 30, (Object) null);
        }
        return strJoinToString$default;
    }

    @NotNull
    public final a0 x() {
        a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    @JvmOverloads
    public final void y(@NotNull AnalyticsUserSettings analyticsUserSettings) {
        Intrinsics.checkNotNullParameter(analyticsUserSettings, "analyticsUserSettings");
        n().b(analyticsUserSettings);
        l().b(a.USER_SETTINGS_ACTION, k(analyticsUserSettings));
    }
}
