package com.disney.wdpro.opp.dine.mvvm.home.data.map;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.datasources.mappers.k;
import com.disney.wdpro.facilityui.event.g;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.fragments.finder.d;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.facilityui.fragments.s3;
import com.disney.wdpro.facilityui.fragments.t3;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.support.dashboard.Action;
import gp.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qo.e;
import so.m;
import so.o;
import so.q;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ_\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00192\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b%\u0010&J=\u0010'\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b'\u0010(J9\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderPinMapper;", "Lcom/disney/wdpro/facilityui/datasources/mappers/k;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/fragments/t3;", "oppPinBubbleCtaProvider", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/business/u;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/fragments/t3;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/facilityui/fragments/finder/d;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lcom/disney/wdpro/facilityui/fragments/r3;", "cta", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "analyticsMap", "Lso/l;", "transformCta", "(Lcom/disney/wdpro/facilityui/fragments/r3;Ljava/util/Map;)Lso/l;", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "primaryCta", "secondaryCTA", "Lso/k;", "fetchFinderMapListItem", "(Lgp/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lso/l;Lso/l;Ljava/util/Map;)Lso/k;", "generateMODetailScreenNavigationEntry", "(Landroid/content/Context;Lgp/x;Ljava/util/Map;)Lso/l;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "mobileOrderLocation", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "pinConfigurations", "Lso/o;", "transform", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/disney/wdpro/facility/flex/ItemDTO;)Lso/o;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/business/u;", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/fragments/t3;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPinMapper extends k {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final u facilityLocationRule;

    @NotNull
    private final v facilityStatusRule;

    @NotNull
    private final t3 oppPinBubbleCtaProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderPinMapper(@NotNull Context context, @NotNull u uVar, @NotNull v vVar, @Named("OPP_PIN_BUBBLE_CONFIGURATION") @NotNull t3 t3Var, @NotNull LiveConfigurations liveConfigurations, @NotNull l lVar, @NotNull d dVar, @NotNull y0 y0Var) {
        super(dVar, lVar, liveConfigurations, vVar, y0Var);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(t3Var, "oppPinBubbleCtaProvider");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.context = context;
        this.facilityLocationRule = uVar;
        this.facilityStatusRule = vVar;
        this.oppPinBubbleCtaProvider = t3Var;
    }

    private final so.k fetchFinderMapListItem(final x finderItem, i waitTimes, g schedules, so.l primaryCta, so.l secondaryCTA, final Map<String, String> analyticsMap) {
        String id = finderItem.getId();
        String name = finderItem.getName();
        String finderIcon = finderItem.getFinderIcon(this.context);
        String smallImageUrl = finderItem.getSmallImageUrl();
        String strC = this.facilityLocationRule.c(finderItem, 0);
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.map.b
            public final Object invoke() {
                return MobileOrderPinMapper.fetchFinderMapListItem$lambda$0(this.a, finderItem, analyticsMap);
            }
        });
        return new so.d(id, name, finderIcon, smallImageUrl, strC, this.facilityStatusRule.f(finderItem, waitTimes, schedules), (CharSequence) null, this.facilityStatusRule.g(finderItem, waitTimes, schedules), (CharSequence) null, this.facilityStatusRule.d(finderItem, waitTimes, schedules), this.facilityStatusRule.e(finderItem, waitTimes, schedules), (String) null, (CharSequence) null, primaryCta, secondaryCTA, lazy, (String) null, false, (String) null, (String) null, (String) null, 2037824, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ so.k fetchFinderMapListItem$default(MobileOrderPinMapper mobileOrderPinMapper, x xVar, i iVar, g gVar, so.l lVar, so.l lVar2, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = null;
        }
        if ((i & 4) != 0) {
            gVar = null;
        }
        if ((i & 8) != 0) {
            lVar = null;
        }
        if ((i & 16) != 0) {
            lVar2 = null;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        return mobileOrderPinMapper.fetchFinderMapListItem(xVar, iVar, gVar, lVar, lVar2, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final so.l fetchFinderMapListItem$lambda$0(MobileOrderPinMapper mobileOrderPinMapper, x xVar, Map map) {
        return mobileOrderPinMapper.generateMODetailScreenNavigationEntry(mobileOrderPinMapper.context, xVar, map);
    }

    private final so.l generateMODetailScreenNavigationEntry(Context context, x finderItem, Map<String, String> analyticsMap) {
        if (finderItem == null) {
            return null;
        }
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MobileOrderFinderDetailsActivity.INSTANCE.createIntentForMobileOrderFacility(context, finderItem)).withAnimations(new com.disney.wdpro.support.anim.g()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return new so.l(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, (Integer) null, (Integer) null, (m) null, new Action.NavigationCall(intentNavigationEntryM), (Function0) null, analyticsMap, (String) null, 174, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ so.l generateMODetailScreenNavigationEntry$default(MobileOrderPinMapper mobileOrderPinMapper, Context context, x xVar, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            xVar = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return mobileOrderPinMapper.generateMODetailScreenNavigationEntry(context, xVar, map);
    }

    public static /* synthetic */ o transform$default(MobileOrderPinMapper mobileOrderPinMapper, MobileOrderLocation mobileOrderLocation, i iVar, g gVar, ItemDTO itemDTO, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = null;
        }
        if ((i & 4) != 0) {
            gVar = null;
        }
        if ((i & 8) != 0) {
            itemDTO = null;
        }
        return mobileOrderPinMapper.transform(mobileOrderLocation, iVar, gVar, itemDTO);
    }

    private final so.l transformCta(r3 cta, Map<String, String> analyticsMap) {
        Map mutableMap;
        Map mapPlus = null;
        if (cta.d() == null || cta.e() == null) {
            return null;
        }
        String strD = cta.d();
        if (strD == null) {
            strD = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str = strD;
        NavigationEntry navigationEntryE = cta.e();
        Intrinsics.checkNotNull(navigationEntryE);
        Action.NavigationCall navigationCall = new Action.NavigationCall(navigationEntryE);
        Function0 function0B = cta.b();
        if (analyticsMap != null && (mutableMap = MapsKt.toMutableMap(analyticsMap)) != null) {
            mapPlus = MapsKt.plus(mutableMap, cta.a());
        }
        return new so.l(str, (Integer) null, (Integer) null, cta.f() == s3.GET_DIRECTION ? m.GET_DIRECTION : m.CUSTOM, navigationCall, function0B, mapPlus, (String) null, 134, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final o transform(@NotNull MobileOrderLocation mobileOrderLocation, @Nullable i waitTimes, @Nullable g schedules, @Nullable ItemDTO pinConfigurations) {
        String finderIcon;
        IconDTO icon;
        String backgroundColor;
        Intrinsics.checkNotNullParameter(mobileOrderLocation, "mobileOrderLocation");
        x finderItem = mobileOrderLocation.getFinderItem();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(e.a.b(e.Companion, finderItem, (String) null, 2, (Object) null));
        r3 pinBubbleCTAConfig = mobileOrderLocation.hasAvailability() ? this.oppPinBubbleCtaProvider.getPinBubbleCTAConfig(this.context, finderItem) : null;
        so.l lVarTransformCta = pinBubbleCTAConfig != null ? transformCta(pinBubbleCTAConfig, linkedHashMap) : null;
        List listSplit$default = (pinConfigurations == null || (backgroundColor = pinConfigurations.getBackgroundColor()) == null) ? null : StringsKt.split$default(backgroundColor, new String[]{","}, false, 0, 6, (Object) null);
        String str = listSplit$default != null ? (String) CollectionsKt.firstOrNull(listSplit$default) : null;
        String str2 = listSplit$default != null ? (String) CollectionsKt.lastOrNull(listSplit$default) : null;
        so.k kVarFetchFinderMapListItem = fetchFinderMapListItem(finderItem, waitTimes, schedules, lVarTransformCta, null, linkedHashMap);
        double latitude = finderItem.getLatitude();
        double longitude = finderItem.getLongitude();
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (pinConfigurations == null || (icon = pinConfigurations.getIcon()) == null || (finderIcon = icon.getHexCharacter()) == null) {
            finderIcon = finderItem.getFinderIcon(this.context);
        }
        return new o(latitude, longitude, id, finderIcon, (String) null, linkedHashMap, q.RecommenderPin, kVarFetchFinderMapListItem, finderItem.facilityBounds(), pinConfigurations != null ? pinConfigurations.getIconColor() : null, str, str2, finderItem.getFacilityType().name());
    }
}
