package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import android.graphics.Bitmap;
import co.FinderMapListItem;
import co.MapPinCTA;
import co.MapPinModel;
import co.m;
import co.r;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.q3;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.util.n;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.collect.x0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.q;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J{\u0010*\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b*\u0010+JC\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010%H\u0002¢\u0006\u0004\b-\u0010.J/\u0010/\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010%H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u00102JW\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\u0010(\u001a\u0004\u0018\u00010'2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b7\u00108Jk\u00109\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0%2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\u0010(\u001a\u0004\u0018\u00010'2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u001c\u0010B\u001a\n A*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "Lcom/disney/wdpro/facilityui/datasources/mappers/k;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/business/u;Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/facilityui/fragments/finder/d;)V", "Lcom/disney/wdpro/facilityui/fragments/p3;", "cta", "", "", "analyticsMap", "Lco/l;", "transformCta", "(Lcom/disney/wdpro/facilityui/fragments/p3;Ljava/util/Map;)Lco/l;", "Lro/x;", "finderItem", "primaryCta", "secondaryCTA", "Lco/k;", "e", "(Lro/x;Lco/l;Lco/l;)Lco/k;", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "Lcom/google/common/collect/x0;", com.disney.wdpro.facilityui.maps.d.ANCESTORS, "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "globalAnalyticsMap", "c", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lco/l;Lco/l;Lcom/google/common/collect/x0;Lro/q;Ljava/util/Map;)Lco/k;", "", "h", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/google/common/collect/x0;)Ljava/lang/CharSequence;", "f", "(Lro/x;Lcom/google/common/collect/x0;)Lro/x;", "g", "(Lro/x;)Ljava/lang/String;", "b", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "pinConfigurations", "Lco/o;", "i", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/disney/wdpro/facility/flex/ItemDTO;Lro/q;Ljava/util/Map;)Lco/o;", "j", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/google/common/collect/x0;Lcom/disney/wdpro/facility/flex/ItemDTO;Lro/q;Ljava/util/Map;)Lco/o;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/business/u;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "sortingPattern", "Ljava/util/regex/Pattern;", "", "sortingMap", "Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderMapPinMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapPinMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/FinderMapPinMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,294:1\n1586#2:295\n1661#2,3:296\n566#3:299\n551#3,6:300\n*S KotlinDebug\n*F\n+ 1 FinderMapPinMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/FinderMapPinMapper\n*L\n68#1:295\n68#1:296,3\n98#1:299\n98#1:300,6\n*E\n"})
public final class i extends k {

    @NotNull
    private final Context context;

    @NotNull
    private final y0 facilityConfig;

    @NotNull
    private final u facilityLocationRule;

    @NotNull
    private final v facilityStatusRule;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final Map<String, String> sortingMap;
    private final Pattern sortingPattern;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(@NotNull Context context, @NotNull u uVar, @NotNull y0 y0Var, @NotNull v vVar, @NotNull LiveConfigurations liveConfigurations, @NotNull l lVar, @NotNull com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        super(dVar, lVar, liveConfigurations, vVar, y0Var);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        this.context = context;
        this.facilityLocationRule = uVar;
        this.facilityConfig = y0Var;
        this.facilityStatusRule = vVar;
        this.liveConfigurations = liveConfigurations;
        this.sortingPattern = Pattern.compile(context.getString(n2.finder_list_sorter_english_regex));
        this.sortingMap = new LinkedHashMap();
    }

    private final String b(x finderItem) {
        String strReplaceAll = this.sortingPattern.matcher(finderItem.getName()).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strReplaceAll.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim(lowerCase).toString();
    }

    private final co.k c(final x finderItem, com.disney.wdpro.facilityui.event.i waitTimes, com.disney.wdpro.facilityui.event.g schedules, MapPinCTA primaryCta, MapPinCTA secondaryCTA, x0<String, x> ancestors, final q facilityFilter, final Map<String, String> globalAnalyticsMap) {
        String id = finderItem.getId();
        String name = finderItem.getName();
        String strE1 = finderItem.E1(this.context);
        String strS0 = finderItem.S0();
        String strC = this.facilityLocationRule.c(finderItem, 0);
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.datasources.mappers.h
            public final Object invoke() {
                return i.d(this.a, finderItem, facilityFilter, globalAnalyticsMap);
            }
        });
        FinderMapListItem finderMapListItem = new FinderMapListItem(id, name, strE1, strS0, strC, h(finderItem, waitTimes, schedules, ancestors), null, this.facilityStatusRule.g(finderItem, waitTimes, schedules), getPartySize(finderItem, waitTimes), this.facilityStatusRule.d(finderItem, waitTimes, schedules), this.facilityStatusRule.e(finderItem, waitTimes, schedules), null, null, primaryCta, secondaryCTA, lazy, null, false, g(finderItem), null, null, 1775680, null);
        getFastPassDetails(this.context, finderItem, waitTimes, finderMapListItem);
        return finderMapListItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA d(i iVar, x xVar, q qVar, Map map) {
        return iVar.generateDetailScreenNavigationEntry(iVar.context, xVar, qVar, map, 2);
    }

    private final co.k e(x finderItem, MapPinCTA primaryCta, MapPinCTA secondaryCTA) {
        return new r(null, null, finderItem.getName(), this.facilityLocationRule.c(finderItem, 0), new ImageDefinition(finderItem.S0(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), finderItem.E1(this.context), null, null, primaryCta, secondaryCTA, null, null, null, 6144, null);
    }

    private final x f(x finderItem, x0<String, x> ancestors) {
        x xVar = (ancestors == null || ancestors.get(finderItem.n1()) == null) ? null : (x) ancestors.get(finderItem.n1());
        return xVar == null ? finderItem : xVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String g(x finderItem) throws NoWhenBranchMatchedException {
        String strB = n.INSTANCE.b(finderItem);
        if (strB == null) {
            return b(finderItem);
        }
        boolean zContainsKey = this.sortingMap.containsKey(strB);
        if (zContainsKey) {
            String str = this.sortingMap.get(strB);
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (zContainsKey) {
            throw new NoWhenBranchMatchedException();
        }
        String strB2 = b(finderItem);
        this.sortingMap.put(strB, strB2);
        return strB2;
    }

    private final CharSequence h(x finderItem, com.disney.wdpro.facilityui.event.i waitTimes, com.disney.wdpro.facilityui.event.g schedules, x0<String, x> ancestors) {
        if (waitTimes == null || schedules == null) {
            return null;
        }
        return this.facilityStatusRule.f(f(finderItem, ancestors), waitTimes, schedules);
    }

    private final MapPinCTA transformCta(PinBubbleCTAFacilityConfig cta, Map<String, String> analyticsMap) {
        Map mutableMap;
        Map mapPlus = null;
        if (cta.getLabel() == null || cta.e() == null) {
            return null;
        }
        String label = cta.getLabel();
        Action.NavigationCall navigationCall = new Action.NavigationCall(cta.e());
        Function0<Unit> function0B = cta.b();
        if (analyticsMap != null && (mutableMap = MapsKt.toMutableMap(analyticsMap)) != null) {
            mapPlus = MapsKt.plus(mutableMap, cta.a());
        }
        return new MapPinCTA(label, null, null, cta.getType() == q3.GET_DIRECTION ? m.GET_DIRECTION : m.CUSTOM, navigationCall, function0B, mapPlus, null, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, null);
    }

    @NotNull
    public final MapPinModel i(@NotNull x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules, @Nullable ItemDTO pinConfigurations, @Nullable q facilityFilter, @Nullable Map<String, String> globalAnalyticsMap) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        x0<String, x> x0VarH = com.disney.wdpro.facilityui.adapters.d.h(CollectionsKt.listOf(finderItem));
        Intrinsics.checkNotNull(x0VarH);
        return j(finderItem, waitTimes, schedules, x0VarH, pinConfigurations, facilityFilter, globalAnalyticsMap);
    }

    @NotNull
    public final MapPinModel j(@NotNull x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules, @NotNull x0<String, x> ancestors, @Nullable ItemDTO pinConfigurations, @Nullable q facilityFilter, @Nullable Map<String, String> globalAnalyticsMap) {
        LinkedHashMap linkedHashMap;
        co.k kVarC;
        String strE1;
        IconDTO icon;
        MapPinCTA mapPinCTATransformCta;
        String backgroundColor;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(ancestors, com.disney.wdpro.facilityui.maps.d.ANCESTORS);
        if (globalAnalyticsMap != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(ao.e.Companion.b(ao.e.INSTANCE, finderItem, null, 2, null));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : globalAnalyticsMap.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "page.detailname")) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap2.putAll(linkedHashMap3);
            linkedHashMap = linkedHashMap2;
        } else {
            linkedHashMap = null;
        }
        PinBubbleCTAFacilityConfig pinBubbleCTA = waitTimes != null ? this.facilityConfig.getPinBubbleCTA(finderItem, true, waitTimes) : null;
        MapPinCTA mapPinCTATransformCta2 = pinBubbleCTA != null ? transformCta(pinBubbleCTA, linkedHashMap) : null;
        List listSplit$default = (pinConfigurations == null || (backgroundColor = pinConfigurations.getBackgroundColor()) == null) ? null : StringsKt.split$default(backgroundColor, new String[]{","}, false, 0, 6, (Object) null);
        String str = listSplit$default != null ? (String) CollectionsKt.firstOrNull(listSplit$default) : null;
        String str2 = listSplit$default != null ? (String) CollectionsKt.lastOrNull(listSplit$default) : null;
        if (Facility.FacilityDataType.AUDIO_TOUR == finderItem.v1().getDatabaseType()) {
            PinBubbleCTAFacilityConfig pinBubbleCTA2 = this.facilityConfig.getPinBubbleCTA(finderItem, true, waitTimes, q3.GET_DIRECTION);
            kVarC = e(finderItem, mapPinCTATransformCta2, (pinBubbleCTA2 == null || (mapPinCTATransformCta = transformCta(pinBubbleCTA2, linkedHashMap)) == null) ? null : MapPinCTA.b(mapPinCTATransformCta, null, null, Integer.valueOf(h2.secondary_cta_arrow), null, null, null, null, null, 251, null));
        } else {
            kVarC = c(finderItem, waitTimes, schedules, mapPinCTATransformCta2, null, ancestors, facilityFilter, globalAnalyticsMap);
        }
        co.k kVar = kVarC;
        double latitude = finderItem.getLatitude();
        double longitude = finderItem.getLongitude();
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (pinConfigurations == null || (icon = pinConfigurations.getIcon()) == null || (strE1 = icon.getHexCharacter()) == null) {
            strE1 = finderItem.E1(this.context);
        }
        return new MapPinModel(latitude, longitude, id, strE1, getWaitTimesStatus(finderItem, waitTimes), linkedHashMap, getWaitTimesStatus(finderItem, waitTimes) != null ? co.q.WaitTimePin : co.q.RecommenderPin, kVar, finderItem.u(), pinConfigurations != null ? pinConfigurations.getIconColor() : null, str, str2, finderItem.v1().name());
    }
}
