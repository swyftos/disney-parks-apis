package com.disney.wdpro.park.checklist;

import androidx.lifecycle.r0;
import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p30.MessageDto;
import p30.TabDataDto;
import p30.TabDto;
import p30.UiDto;
import q30.ChecklistModel;
import q30.Group;
import q30.Item;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J/\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001bH\u0002¢\u0006\u0004\b\"\u0010#J;\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\r\u001a\u00020\u000b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*JC\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0,2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001bH\u0002¢\u0006\u0004\b-\u0010.JC\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0,2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001bH\u0002¢\u0006\u0004\b/\u0010.J\u001f\u00102\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103JK\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001bH\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010*J\u0015\u00109\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b;\u0010:J%\u0010>\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u000200¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020!¢\u0006\u0004\b@\u0010AJ#\u0010D\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0'¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\bF\u0010GJ%\u0010H\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u00101\u001a\u000200¢\u0006\u0004\bH\u0010?J\u001d\u0010I\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\bI\u0010GJ\r\u0010J\u001a\u00020!¢\u0006\u0004\bJ\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR*\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010LR$\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/park/checklist/b;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "Lq30/a;", "Lcom/disney/wdpro/park/checklist/c;", p30.a.DOC_TYPE_VALUE, "<init>", "(Lcom/disney/wdpro/analytics/k;Landroidx/lifecycle/r0;)V", "", "format", HubCampaignActivity.TAB_ID, "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "q", "(Ljava/lang/String;)Ljava/lang/String;", "r", "D", "Lp30/r;", "o", "(Ljava/lang/String;)Lp30/r;", "n", "c", "sList", "", "x", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "label", "action", "map", "", "A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "formatMap", "s", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "", "Lq30/c;", "p", "(Ljava/lang/String;)Ljava/util/List;", "itemId", "", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "u", "", "toggle", "z", "(Ljava/lang/String;Z)Ljava/lang/String;", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/util/Map;", "w", "()Ljava/util/Map;", "d", "l", "(Ljava/lang/String;)V", "h", "groupId", "expand", "k", "(Ljava/lang/String;Ljava/lang/String;Z)V", "m", "()V", "Lq30/d;", "visibleItems", "B", "(Ljava/lang/String;Ljava/util/List;)V", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "j", "C", "Lcom/disney/wdpro/analytics/k;", "Landroidx/lifecycle/r0;", "visibleItemsTrackData", "Lkotlin/Pair;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistAnalytics.kt\ncom/disney/wdpro/park/checklist/ChecklistAnalytics\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,361:1\n434#2:362\n507#2,5:363\n1#3:368\n1#3:391\n216#4,2:369\n216#4,2:371\n216#4,2:373\n216#4,2:375\n216#4,2:377\n136#4,9:381\n216#4:390\n217#4:392\n145#4:393\n1869#5,2:379\n*S KotlinDebug\n*F\n+ 1 ChecklistAnalytics.kt\ncom/disney/wdpro/park/checklist/ChecklistAnalytics\n*L\n60#1:362\n60#1:363,5\n342#1:391\n98#1:369,2\n143#1:371,2\n195#1:373,2\n222#1:375,2\n242#1:377,2\n342#1:381,9\n342#1:390\n342#1:392\n342#1:393\n279#1:379,2\n*E\n"})
public final class b {

    @NotNull
    public static final String CHECKLIST_TOTAL_KEY = "checklisttotal";

    @NotNull
    public static final String COLLAPSE = "Collapse";

    @NotNull
    private static final String DEFAULT_ITEM_ANALYTICS_LIST_VALUE = "%s:unknown:unknown:All";

    @NotNull
    public static final String EXPAND = "Expand";

    @NotNull
    public static final String FILTER_EXPERIENCE_KEY = "filter.experience";

    @NotNull
    public static final String FLOW_NAME_KEY = "flow.name";

    @NotNull
    public static final String OFF = "Off";

    @NotNull
    public static final String ON = "On";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final r0<Pair<ChecklistModel, ChecklistError>> checklist;

    @Nullable
    private Pair<String, String> visibleItemsTrackData;
    public static final int $stable = 8;

    public b(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull r0<Pair<ChecklistModel, ChecklistError>> r0Var) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(r0Var, p30.a.DOC_TYPE_VALUE);
        this.analyticsHelper = kVar;
        this.checklist = r0Var;
    }

    private final void A(String label, String action, Map<String, String> map) {
        if (action == null || action.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        } else {
            this.analyticsHelper.b(action, map);
        }
    }

    private final String D(String tabId, String format) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(format, Arrays.copyOf(new Object[]{q(tabId)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String b(String format, String tabId) {
        List<Group> listD = d(tabId);
        int iA = listD != null ? q30.b.a(listD) : 0;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(format, Arrays.copyOf(new Object[]{String.valueOf(iA)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String c(String tabId) {
        String action;
        DynamicAnalyticsDTO analytics;
        TabDto tabDtoO = o(tabId);
        if (tabDtoO == null || (analytics = tabDtoO.getAnalytics()) == null || (action = analytics.getAction()) == null) {
            action = "";
        }
        if (action.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        }
        return action;
    }

    private final List<Group> d(String tabId) {
        ChecklistModel checklistModel;
        ChecklistModel checklistModel2;
        if (Intrinsics.areEqual(tabId, "explore")) {
            Pair pair = (Pair) this.checklist.getValue();
            if (pair == null || (checklistModel2 = (ChecklistModel) pair.getFirst()) == null) {
                return null;
            }
            return checklistModel2.b();
        }
        Pair pair2 = (Pair) this.checklist.getValue();
        if (pair2 == null || (checklistModel = (ChecklistModel) pair2.getFirst()) == null) {
            return null;
        }
        return checklistModel.a();
    }

    private final String e(String format, String tabId) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        List<Group> listD = d(tabId);
        String str = String.format(format, Arrays.copyOf(new Object[]{String.valueOf(listD != null ? q30.b.b(listD, new Function1() { // from class: com.disney.wdpro.park.checklist.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b.f((Item) obj));
            }
        }) : 0)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return Intrinsics.areEqual(item.getIsActive(), Boolean.TRUE);
    }

    private final String n(String tabId) {
        String state;
        ChecklistModel checklistModel;
        UiDto ui;
        DynamicAnalyticsDTO analytics;
        Pair pair = (Pair) this.checklist.getValue();
        if (pair == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (ui = checklistModel.getUi()) == null || (analytics = ui.getAnalytics()) == null || (state = analytics.getState()) == null) {
            state = "";
        }
        if (state.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(state, Arrays.copyOf(new Object[]{r(tabId)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final TabDto o(String tabId) {
        ChecklistModel checklistModel;
        UiDto ui;
        TabDataDto tabData;
        List<TabDto> listC;
        Pair pair = (Pair) this.checklist.getValue();
        Object obj = null;
        if (pair == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (ui = checklistModel.getUi()) == null || (tabData = ui.getTabData()) == null || (listC = tabData.c()) == null) {
            return null;
        }
        for (Object obj2 : listC) {
            if (Intrinsics.areEqual(((TabDto) obj2).getId(), tabId)) {
                obj = obj2;
                break;
            }
        }
        return (TabDto) obj;
    }

    private final List<Group> p(String tabId) {
        ChecklistModel checklistModel;
        ChecklistModel checklistModel2;
        if (Intrinsics.areEqual(tabId, "explore")) {
            Pair pair = (Pair) this.checklist.getValue();
            if (pair == null || (checklistModel2 = (ChecklistModel) pair.getFirst()) == null) {
                return null;
            }
            return checklistModel2.b();
        }
        Pair pair2 = (Pair) this.checklist.getValue();
        if (pair2 == null || (checklistModel = (ChecklistModel) pair2.getFirst()) == null) {
            return null;
        }
        return checklistModel.a();
    }

    private final String q(String tabId) {
        String text;
        TextDTO title;
        TabDto tabDtoO = o(tabId);
        if (tabDtoO == null || (title = tabDtoO.getTitle()) == null || (text = title.getText()) == null) {
            text = "";
        }
        if (text.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        }
        return text;
    }

    private final String r(String tabId) throws IOException {
        String lowerCase = q(tabId).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    private final Map<String, String> s(String tabId, Map<String, String> formatMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (formatMap == null) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
            return linkedHashMap;
        }
        for (Map.Entry<String, String> entry : formatMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), com.disney.wdpro.park.analytics.a.VIEW_TYPE)) {
                String value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(com.disney.wdpro.park.analytics.a.VIEW_TYPE, D(tabId, value));
                }
            } else {
                String value2 = entry.getValue();
                if (value2 != null) {
                    linkedHashMap.put(entry.getKey(), value2);
                }
            }
        }
        return linkedHashMap;
    }

    private final Map<String, String> t(String tabId, String itemId, Map<String, String> formatMap, boolean toggle) {
        String value;
        Map<String, String> mapV = v(tabId, itemId, formatMap);
        if (formatMap != null) {
            for (Map.Entry<String, String> entry : formatMap.entrySet()) {
                String key = entry.getKey();
                if (Intrinsics.areEqual(key, com.disney.wdpro.park.analytics.a.LINK_TYPE)) {
                    String value2 = entry.getValue();
                    if (value2 != null) {
                        mapV.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, z(value2, toggle));
                    }
                } else if (Intrinsics.areEqual(key, "s.list1") && (value = entry.getValue()) != null) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    List<Group> listP = p(tabId);
                    String str = String.format(value, Arrays.copyOf(new Object[]{listP != null ? q30.b.e(listP, itemId) : null}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    mapV.put("s.list1", str);
                }
            }
        }
        return mapV;
    }

    private final Map<String, String> u(String tabId, String itemId, Map<String, String> formatMap) {
        String value;
        Map<String, String> mapV = v(tabId, itemId, formatMap);
        if (formatMap != null) {
            for (Map.Entry<String, String> entry : formatMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), com.disney.wdpro.park.analytics.a.LINK_TYPE) && (value = entry.getValue()) != null) {
                    mapV.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, value);
                }
            }
        }
        return mapV;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x001c A[SYNTHETIC] */
    private final Map<String, String> v(String tabId, String itemId, Map<String, String> formatMap) {
        Group groupC;
        TextDTO name;
        ImageDefinition media;
        String value;
        List<Group> listP = p(tabId);
        Item itemD = listP != null ? q30.b.d(listP, itemId) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (formatMap == null) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
            return linkedHashMap;
        }
        for (Map.Entry<String, String> entry : formatMap.entrySet()) {
            String key = entry.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1618252573) {
                if (iHashCode != -704775157) {
                    if (iHashCode == 744378784 && key.equals(FILTER_EXPERIENCE_KEY)) {
                        String value2 = entry.getValue();
                        if (value2 != null) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            List<Group> listP2 = p(tabId);
                            String str = String.format(value2, Arrays.copyOf(new Object[]{(listP2 == null || (groupC = q30.b.c(listP2, itemId)) == null || (name = groupC.getName()) == null) ? null : name.getText()}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            linkedHashMap.put(FILTER_EXPERIENCE_KEY, str);
                        }
                    } else {
                        value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(entry.getKey(), value);
                        }
                    }
                } else if (key.equals("assetid")) {
                    String value3 = entry.getValue();
                    if (value3 != null) {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String str2 = String.format(value3, Arrays.copyOf(new Object[]{(itemD == null || (media = itemD.getMedia()) == null) ? null : media.getImageRef()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        linkedHashMap.put("assetid", str2);
                    }
                } else {
                    value = entry.getValue();
                    if (value != null) {
                        linkedHashMap.put(entry.getKey(), value);
                    }
                }
            } else if (key.equals(com.disney.wdpro.park.analytics.a.VIEW_TYPE)) {
                String value4 = entry.getValue();
                if (value4 != null) {
                    linkedHashMap.put(com.disney.wdpro.park.analytics.a.VIEW_TYPE, D(tabId, value4));
                }
            } else {
                value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(entry.getKey(), value);
                }
            }
        }
        return linkedHashMap;
    }

    private final Map<String, String> w() {
        Pair<String, String> pair = this.visibleItemsTrackData;
        if (pair != null) {
            return x((String) pair.getFirst(), (String) pair.getSecond());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Map<String, String> x(String tabId, String sList) {
        String str;
        ChecklistModel checklistModel;
        UiDto ui;
        DynamicAnalyticsDTO analytics;
        Pair pair = (Pair) this.checklist.getValue();
        Map data = (pair == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (ui = checklistModel.getUi()) == null || (analytics = ui.getAnalytics()) == null) ? null : analytics.getData();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (data == null) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
            return linkedHashMap;
        }
        for (Map.Entry entry : data.entrySet()) {
            String str2 = (String) entry.getKey();
            switch (str2.hashCode()) {
                case -1618252573:
                    if (str2.equals(com.disney.wdpro.park.analytics.a.VIEW_TYPE)) {
                        String str3 = (String) entry.getValue();
                        if (str3 != null) {
                            linkedHashMap.put(com.disney.wdpro.park.analytics.a.VIEW_TYPE, D(tabId, str3));
                        }
                    } else {
                        str = (String) entry.getValue();
                        if (str != null) {
                            linkedHashMap.put(entry.getKey(), str);
                        }
                    }
                    break;
                case -1368841890:
                    if (str2.equals(CHECKLIST_TOTAL_KEY)) {
                        String str4 = (String) entry.getValue();
                        if (str4 != null) {
                            linkedHashMap.put(CHECKLIST_TOTAL_KEY, b(str4, tabId));
                        }
                    } else {
                        str = (String) entry.getValue();
                        if (str != null) {
                            linkedHashMap.put(entry.getKey(), str);
                        }
                    }
                    break;
                case 403631640:
                    if (str2.equals("s.list1")) {
                        String str5 = (String) entry.getValue();
                        if (str5 != null) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str6 = String.format(str5, Arrays.copyOf(new Object[]{sList == null ? "" : sList}, 1));
                            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                            linkedHashMap.put("s.list1", str6);
                        }
                    } else {
                        str = (String) entry.getValue();
                        if (str != null) {
                            linkedHashMap.put(entry.getKey(), str);
                        }
                    }
                    break;
                case 1754237360:
                    if (str2.equals("search.results")) {
                        String str7 = (String) entry.getValue();
                        if (str7 != null) {
                            linkedHashMap.put("search.results", e(str7, tabId));
                        }
                    } else {
                        str = (String) entry.getValue();
                        if (str != null) {
                            linkedHashMap.put(entry.getKey(), str);
                        }
                    }
                    break;
                default:
                    str = (String) entry.getValue();
                    if (str != null) {
                        linkedHashMap.put(entry.getKey(), str);
                    }
                    break;
            }
        }
        return linkedHashMap;
    }

    static /* synthetic */ Map y(b bVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return bVar.x(str, str2);
    }

    private final String z(String format, boolean toggle) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(format, Arrays.copyOf(new Object[]{toggle ? ON : OFF}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x0099, please report this as an issue */
    public final void B(@NotNull String tabId, @NotNull List<Item> visibleItems) {
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(visibleItems, "visibleItems");
        Pair<String, String> pair = this.visibleItemsTrackData;
        if (!Intrinsics.areEqual(tabId, pair != null ? (String) pair.getFirst() : null)) {
            m();
        }
        for (Item item : visibleItems) {
            String analyticsListValue = item.getAnalyticsListValue();
            if (analyticsListValue == null) {
                analyticsListValue = DEFAULT_ITEM_ANALYTICS_LIST_VALUE;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            List<Group> listD = d(tabId);
            String str = String.format(analyticsListValue, Arrays.copyOf(new Object[]{listD != null ? q30.b.e(listD, item.getId()) : null}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format(analyticsListValue, Arrays.copyOf(new Object[]{""}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            Pair<String, String> pair2 = this.visibleItemsTrackData;
            String string = pair2 != null ? (String) pair2.getSecond() : null;
            if (string == null) {
                string = str;
            } else {
                if (!StringsKt.contains$default(string, str2, false, 2, (Object) null)) {
                    StringBuilder sb = new StringBuilder();
                    StringsKt.append(sb, new String[]{string, ",", str});
                    string = sb.toString();
                }
                if (string == null) {
                    string = str;
                }
            }
            this.visibleItemsTrackData = new Pair<>(tabId, string);
        }
    }

    public final void C() {
        Map data;
        ChecklistModel checklistModel;
        UiDto ui;
        MessageDto errorMessage;
        Pair pair = (Pair) this.checklist.getValue();
        DynamicAnalyticsDTO analytics = (pair == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (ui = checklistModel.getUi()) == null || (errorMessage = ui.getErrorMessage()) == null) ? null : errorMessage.getAnalytics();
        if (analytics == null || (data = analytics.getData()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : data.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Pair pair2 = str2 != null ? TuplesKt.to(str, str2) : null;
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        Map<String, String> map = MapsKt.toMap(arrayList);
        if (map != null) {
            A("onError", analytics.getAction(), map);
        }
    }

    public final void g(@NotNull String tabId, @NotNull String itemId, boolean toggle) {
        String action;
        Item itemD;
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        List<Group> listP = p(tabId);
        DynamicAnalytics checkboxAnalytics = (listP == null || (itemD = q30.b.d(listP, itemId)) == null) ? null : itemD.getCheckboxAnalytics();
        if (checkboxAnalytics == null || (action = checkboxAnalytics.getAction()) == null) {
            action = "";
        }
        String string = action.toString();
        A("onCheckboxClick: " + tabId + ": " + itemId, string, t(tabId, itemId, checkboxAnalytics != null ? checkboxAnalytics.getData() : null, toggle));
    }

    public final void h(@NotNull String tabId) {
        DynamicAnalyticsDTO analytics;
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        TabDto tabDtoO = o(tabId);
        A("onClickTab: " + tabId, c(tabId), s(tabId, (tabDtoO == null || (analytics = tabDtoO.getAnalytics()) == null) ? null : analytics.getData()));
    }

    public final void i(@NotNull String tabId, @NotNull String itemId) {
        String str;
        Map analytics;
        Item itemD;
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        List<Group> listP = p(tabId);
        CTA moduleCta = (listP == null || (itemD = q30.b.d(listP, itemId)) == null) ? null : itemD.getModuleCta();
        if (moduleCta == null || (analytics = moduleCta.getAnalytics()) == null || (str = (String) analytics.get("action")) == null) {
            str = "";
        }
        String string = str.toString();
        A("onContentClick: " + tabId + ": " + itemId, string, u(tabId, itemId, moduleCta != null ? moduleCta.getAnalytics() : null));
    }

    public final void j(@NotNull String tabId, @NotNull String itemId) {
        Map analytics;
        Item itemD;
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        List<Group> listP = p(tabId);
        String str = null;
        CTA cta = (listP == null || (itemD = q30.b.d(listP, itemId)) == null) ? null : itemD.getCta();
        Map<String, String> mapU = u(tabId, itemId, cta != null ? cta.getAnalytics() : null);
        String str2 = "onCtaClick: " + tabId + ": " + itemId;
        if (cta != null && (analytics = cta.getAnalytics()) != null) {
            str = (String) analytics.get("action");
        }
        A(str2, str, mapU);
    }

    public final void k(@NotNull String tabId, @NotNull String groupId, boolean expand) {
        Group group;
        String action;
        DynamicAnalytics analytics;
        DynamicAnalytics analytics2;
        Object next;
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        List<Group> listP = p(tabId);
        Map<String, String> data = null;
        if (listP != null) {
            Iterator<T> it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Group) next).getId(), groupId));
            group = (Group) next;
        } else {
            group = null;
        }
        if (group == null || (analytics2 = group.getAnalytics()) == null || (action = analytics2.getAction()) == null) {
            action = "";
        }
        if (action.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        }
        String str = expand ? EXPAND : COLLAPSE;
        String str2 = "onHeader: " + tabId + ": " + groupId + " action: " + action;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(action, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        if (group != null && (analytics = group.getAnalytics()) != null) {
            data = analytics.getData();
        }
        A(str2, str3, s(tabId, data));
    }

    public final void l(@NotNull String tabId) {
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Map mapY = y(this, tabId, null, 2, null);
        String strN = n(tabId);
        if (strN.length() == 0) {
            new com.disney.wdpro.park.dashsecure.c("analytics content");
        } else {
            this.analyticsHelper.d(strN, Reflection.getOrCreateKotlinClass(b.class).getSimpleName(), mapY);
        }
    }

    public final void m() {
        String impressionAction;
        ChecklistModel checklistModel;
        UiDto ui;
        DynamicAnalyticsDTO analytics;
        ChecklistModel checklistModel2;
        UiDto ui2;
        Map<String, String> mapW = w();
        if (mapW != null) {
            Pair pair = (Pair) this.checklist.getValue();
            if (pair == null || (checklistModel2 = (ChecklistModel) pair.getFirst()) == null || (ui2 = checklistModel2.getUi()) == null || (impressionAction = ui2.getImpressionAction()) == null) {
                Pair pair2 = (Pair) this.checklist.getValue();
                impressionAction = (pair2 == null || (checklistModel = (ChecklistModel) pair2.getFirst()) == null || (ui = checklistModel.getUi()) == null || (analytics = ui.getAnalytics()) == null) ? null : analytics.getImpressionAction();
            }
            if (impressionAction != null) {
                this.analyticsHelper.b(impressionAction, mapW);
            }
        }
        this.visibleItemsTrackData = null;
    }
}
