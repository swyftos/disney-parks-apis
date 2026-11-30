package com.disney.wdpro.park.analytics;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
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
import q80.a0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00190\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\"\u0010#Jo\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b+\u0010,Jo\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b.\u0010/Jo\u00101\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b2\u0010\u0018J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b5\u0010\u0015J?\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u0001062\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n062\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\n08¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\r¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR2\u0010X\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130W0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/park/analytics/f;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Landroid/content/Context;)V", "Lwo/f;", "permissions", "", "s", "(Lwo/f;)Ljava/lang/String;", "Lcom/disney/wdpro/park/analytics/b;", "analyticsUserSettings", "", "m", "(Lcom/disney/wdpro/park/analytics/b;)Ljava/util/Map;", "moduleId", "", "q", "(Ljava/lang/String;)Ljava/util/List;", "id", "x", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "cardList", "", "C", "(Ljava/util/List;)V", "", "customPosition", "analyticsListValue", "d", "(ILjava/lang/String;Ljava/util/List;)V", "ctaText", "title", "imageRef", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "buttonType", "templateType", "analyticsPageDetailName", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "dynamicModuleId", "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "ctaOrder", "f", "r", "u", "()Ljava/lang/String;", "t", "", "analytics", "", "forceAnalyticsKeys", "j", "(Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;", "o", "()Lcom/disney/wdpro/park/analytics/b;", "A", "(Lcom/disney/wdpro/park/analytics/b;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Landroid/content/Context;", "Lqm/j;", "analyticsHelper", "Lqm/j;", "n", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "Lo20/a;", "analyticsUserSettingsCache", "Lo20/a;", "p", "()Lo20/a;", "setAnalyticsUserSettingsCache", "(Lo20/a;)V", "Lq80/a0;", "permissionsUtil", "Lq80/a0;", "z", "()Lq80/a0;", "setPermissionsUtil", "(Lq80/a0;)V", "Lkotlin/Pair;", "analyticsListValueMap", "Ljava/util/Map;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtil.kt\ncom/disney/wdpro/park/analytics/AnalyticsUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,334:1\n1878#2,3:335\n1#3:338\n561#4:339\n546#4,6:340\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtil.kt\ncom/disney/wdpro/park/analytics/AnalyticsUtil\n*L\n95#1:335,3\n230#1:339\n230#1:340,6\n*E\n"})
public class f {

    @Inject
    public qm.j analyticsHelper;
    private final Map<String, Pair<Integer, List<String>>> analyticsListValueMap;

    @Inject
    public o20.a analyticsUserSettingsCache;
    private final Context context;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public a0 permissionsUtil;
    public static final int $stable = 8;

    @Inject
    public f(LiveConfigurations liveConfigurations, Context context) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(context, "context");
        this.liveConfigurations = liveConfigurations;
        this.context = context;
        this.analyticsListValueMap = new LinkedHashMap();
    }

    public static /* synthetic */ void B(f fVar, AnalyticsUserSettings analyticsUserSettings, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendUserSettings");
        }
        if ((i & 1) != 0) {
            analyticsUserSettings = fVar.o();
        }
        fVar.A(analyticsUserSettings);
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

    public static /* synthetic */ Map g(f fVar, String str, String str2, String str3, CardItem.Module module, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildCarouselCTAsAnalyticsMap");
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

    public static /* synthetic */ Map k(f fVar, String str, String str2, String str3, CardItem.Module module, String str4, String str5, String str6, String str7, int i, Object obj) {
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
        return fVar.h(str, str2, str3, module, str4, str5, str6, str7);
    }

    public static /* synthetic */ Map l(f fVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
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
        return fVar.i(str, str2, str3, str4, str5, str6, str7, str8);
    }

    private final Map<String, String> m(AnalyticsUserSettings analyticsUserSettings) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("location.info", analyticsUserSettings.getLocationInfo()), TuplesKt.to("bluetooth", analyticsUserSettings.getBluetoothEnabled()), TuplesKt.to("optin", analyticsUserSettings.getOptin()), TuplesKt.to("bluetooth.background", analyticsUserSettings.getBluetoothBackground()), TuplesKt.to("location.device", analyticsUserSettings.getLocationDevice()), TuplesKt.to("location.precise", analyticsUserSettings.getLocationPrecise())});
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    private final List<String> q(String moduleId) {
        String str;
        Map analyticsListValuesMap = this.liveConfigurations.getAnalyticsListValuesMap();
        if (analyticsListValuesMap == null) {
            str = "Undefined:Undefined:Undefined";
        } else {
            str = (String) analyticsListValuesMap.get(moduleId);
            if (str == null) {
                str = (String) analyticsListValuesMap.get("default");
            }
            if (str == null) {
                str = "Undefined:Undefined:Undefined";
            }
        }
        return CollectionsKt.listOf(str);
    }

    private final String s(wo.f permissions) {
        if (Build.VERSION.SDK_INT > 30) {
            return z().l(this.context, permissions) ? "1" : "0";
        }
        return "Unkn";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        final int iIntValue = ((Number) pair.component1()).intValue();
        return CollectionsKt.joinToString$default((List) pair.component2(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.e
            public final Object invoke(Object obj) {
                return f.w(iIntValue, (String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence w(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "sList");
        return i + ":" + str;
    }

    private final String x(String id) {
        String strJoinToString$default;
        synchronized (this.analyticsListValueMap) {
            try {
                Pair<Integer, List<String>> pair = this.analyticsListValueMap.get(id);
                if (pair != null) {
                    final int iIntValue = ((Number) pair.component1()).intValue();
                    strJoinToString$default = CollectionsKt.joinToString$default((List) pair.component2(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.c
                        public final Object invoke(Object obj) {
                            return f.y(iIntValue, (String) obj);
                        }
                    }, 30, (Object) null);
                    if (strJoinToString$default == null) {
                        strJoinToString$default = CollectionsKt.joinToString$default(q(id), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(q(id), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence y(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "sList");
        return i + ":" + str;
    }

    @JvmOverloads
    public final void A(AnalyticsUserSettings analyticsUserSettings) {
        Intrinsics.checkNotNullParameter(analyticsUserSettings, "analyticsUserSettings");
        p().b(analyticsUserSettings);
        n().b("User Settings", m(analyticsUserSettings));
    }

    public final void C(List<? extends CardViewItem<? extends CardItem>> cardList) {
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
                        analyticsSListValues = q(cardViewItem.getCardItem().getDynamicModuleId());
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

    public final void d(int customPosition, String moduleId, List<String> analyticsListValue) {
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

    public final Map<String, String> f(String ctaText, String title, String imageRef, CardItem.Module moduleId, String buttonType, String templateType, String analyticsPageDetailName, String ctaOrder) {
        String id;
        String string;
        Pair pair = TuplesKt.to("action", "ModuleClick");
        Pair pair2 = TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "Dashboard");
        String str = "";
        String str2 = buttonType == null ? "" : buttonType;
        if (ctaText == null) {
            ctaText = "";
        }
        Pair pair3 = TuplesKt.to("link.type", str2 + ":" + ctaText);
        Pair pair4 = TuplesKt.to("page.detailname", analyticsPageDetailName == null ? "" : analyticsPageDetailName);
        if (moduleId == null || (id = moduleId.getId()) == null) {
            id = "None";
        }
        Pair pair5 = TuplesKt.to("contentid", id);
        if (title != null && (string = StringsKt.trim(title).toString()) != null) {
            str = string;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to("s.list1", ":" + str)});
        if (imageRef != null && imageRef.length() != 0) {
            mapMutableMapOf.put(MmdpAnalyticsConstants.KEY_ASSET_ID, r(imageRef));
        }
        if (templateType != null && templateType.length() != 0) {
            mapMutableMapOf.put("templateType", templateType);
        }
        if (ctaOrder != null && ctaOrder.length() != 0) {
            mapMutableMapOf.put("ctaOrder", ctaOrder);
        }
        return mapMutableMapOf;
    }

    public final Map<String, String> h(String ctaText, String title, String imageRef, CardItem.Module moduleId, String buttonType, String templateType, String analyticsPageDetailName, String analyticsListValue) {
        return i(ctaText, title, imageRef, moduleId != null ? moduleId.getId() : null, buttonType, templateType, analyticsPageDetailName, analyticsListValue);
    }

    public final Map<String, String> i(String ctaText, String title, String imageRef, String dynamicModuleId, String buttonType, String templateType, String analyticsPageDetailName, String analyticsListValue) {
        String string;
        Pair pair = TuplesKt.to("action", "ModuleClick");
        Pair pair2 = TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "Dashboard");
        String str = "";
        if (buttonType == null) {
            buttonType = "";
        }
        if (ctaText == null) {
            ctaText = "";
        }
        Pair pair3 = TuplesKt.to("link.type", buttonType + ":" + ctaText);
        if (analyticsPageDetailName == null) {
            analyticsPageDetailName = "";
        }
        Pair pair4 = TuplesKt.to("page.detailname", analyticsPageDetailName);
        Pair pair5 = TuplesKt.to("contentid", dynamicModuleId == null ? "None" : dynamicModuleId);
        if (analyticsListValue != null && (string = StringsKt.trim(analyticsListValue).toString()) != null) {
            str = string;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to("s.list1", ":" + str)});
        if (imageRef != null && imageRef.length() != 0) {
            mapMutableMapOf.put(MmdpAnalyticsConstants.KEY_ASSET_ID, r(imageRef));
        }
        if (templateType != null && templateType.length() != 0) {
            mapMutableMapOf.put("templateType", templateType);
        }
        if (dynamicModuleId == null || dynamicModuleId.length() == 0 || !StringsKt.startsWith$default(dynamicModuleId, "com.disney.dashboard.module.video", false, 2, (Object) null) || !Intrinsics.areEqual(templateType, "com.disney.dashboard.template.showcase_large")) {
            mapMutableMapOf.put("discovery.source", "Homescreen");
            return mapMutableMapOf;
        }
        mapMutableMapOf.put("discovery.source", "Content Hub");
        return mapMutableMapOf;
    }

    public final Map<String, String> j(Map<String, String> analytics, Set<String> forceAnalyticsKeys) {
        String strX;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : analytics.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "action") && !Intrinsics.areEqual(entry.getKey(), "brazeContentCard")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(linkedHashMap);
        if (!forceAnalyticsKeys.contains("s.list1") && (strX = x(mutableMap.get("contentid"))) != null) {
            mutableMap.put("s.list1", strX);
        }
        return mutableMap;
    }

    public final qm.j n() {
        qm.j jVar = this.analyticsHelper;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final AnalyticsUserSettings o() {
        String str;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        boolean zK = z().k(this.context);
        boolean zJ = z().j();
        boolean zAreNotificationsEnabled = notificationManagerCompatFrom.areNotificationsEnabled();
        boolean zL = z().l(this.context, wo.f.LOCATION_COURSE);
        boolean zL2 = z().l(this.context, wo.f.LOCATION);
        boolean z = androidx.core.content.a.checkSelfPermission(this.context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        if (zL && z) {
            str = "Always";
        } else {
            str = zL ? "While in Use" : "Never";
        }
        String str2 = str;
        String strS = s(wo.f.BLUETOOTH_CONNECT);
        String strS2 = s(wo.f.BLUETOOTH_SCAN);
        String strS3 = s(wo.f.BLUETOOTH_ADVERTISE);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("Connect(%s);Scan(%s);Advertise(%s)", Arrays.copyOf(new Object[]{strS, strS2, strS3}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return new AnalyticsUserSettings(str2, str3, a.a(zAreNotificationsEnabled), zJ ? "Bluetooth On" : "Bluetooth Off", zK ? "Location ON" : "Location OFF", zL2 ? "Precise" : "General");
    }

    public final o20.a p() {
        o20.a aVar = this.analyticsUserSettingsCache;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUserSettingsCache");
        return null;
    }

    public final String r(String imageRef) {
        if (imageRef == null) {
            return "None";
        }
        Uri uri = Uri.parse(imageRef);
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
        return lastPathSegment == null ? "None" : lastPathSegment;
    }

    public final List<String> t(String moduleId) {
        List<String> listQ;
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        synchronized (this.analyticsListValueMap) {
            try {
                Pair<Integer, List<String>> pair = this.analyticsListValueMap.get(moduleId);
                if (pair == null || (listQ = (List) pair.getSecond()) == null) {
                    listQ = q(moduleId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQ;
    }

    public final String u() {
        String strJoinToString$default;
        synchronized (this.analyticsListValueMap) {
            strJoinToString$default = CollectionsKt.joinToString$default(this.analyticsListValueMap.values(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.analytics.d
                public final Object invoke(Object obj) {
                    return f.v((Pair) obj);
                }
            }, 30, (Object) null);
        }
        return strJoinToString$default;
    }

    public final a0 z() {
        a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }
}
