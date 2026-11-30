package com.disney.wdpro.recommender.domain;

import android.graphics.Bitmap;
import co.l;
import co.m;
import co.n;
import co.o;
import co.q;
import co.r;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.MapCalloutItem;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapPinModel;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "Lco/o;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description;", RecommenderThemerConstants.DESCRIPTION, "Lco/n;", "mapDescriptionToMapPinInfoModelDescriptionItem", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description;)Lco/n;", "Lcom/disney/wdpro/facility/model/CTA;", "cta", "Lco/l;", "mapCtaToMapPinCTA", "(Lcom/disney/wdpro/facility/model/CTA;)Lco/l;", "input", "map", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;)Lco/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionMapPinsToMapPinsModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMapPinsToMapPinsModelMapper.kt\ncom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1563#2:63\n1634#2,3:64\n*S KotlinDebug\n*F\n+ 1 OrionMapPinsToMapPinsModelMapper.kt\ncom/disney/wdpro/recommender/domain/OrionMapPinsToMapPinsModelMapper\n*L\n32#1:63\n32#1:64,3\n*E\n"})
public final class OrionMapPinsToMapPinsModelMapper implements ModelMapper<OrionMapPinModel, o> {
    public static final int $stable = 0;

    @Inject
    public OrionMapPinsToMapPinsModelMapper() {
    }

    private final l mapCtaToMapPinCTA(CTA cta) {
        String text = cta.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String deeplink = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
        return new l(text, (Integer) null, (Integer) null, (m) null, new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
    }

    private final n mapDescriptionToMapPinInfoModelDescriptionItem(MapCalloutItem.Description description) {
        return new n((CharSequence) null, description.getTitle(), description.getSubtitle());
    }

    @NotNull
    public o map(@NotNull OrionMapPinModel input) {
        ArrayList arrayList;
        CTA moduleCta;
        CTA secondaryCta;
        CTA primaryCta;
        List descriptionItems;
        Intrinsics.checkNotNullParameter(input, "input");
        double latitude = input.getLatitude();
        double longitude = input.getLongitude();
        String uniqueId = input.getUniqueId();
        String iconId = input.getIconId();
        String pinLabel = input.getPinLabel();
        q qVar = q.RecommenderPin;
        MapCalloutItem mapPinCalloutItem = input.getMapPinCalloutItem();
        String headerText = mapPinCalloutItem != null ? mapPinCalloutItem.getHeaderText() : null;
        MapCalloutItem mapPinCalloutItem2 = input.getMapPinCalloutItem();
        String headerIcon = mapPinCalloutItem2 != null ? mapPinCalloutItem2.getHeaderIcon() : null;
        MapCalloutItem mapPinCalloutItem3 = input.getMapPinCalloutItem();
        String title = mapPinCalloutItem3 != null ? mapPinCalloutItem3.getTitle() : null;
        MapCalloutItem mapPinCalloutItem4 = input.getMapPinCalloutItem();
        String subtitle = mapPinCalloutItem4 != null ? mapPinCalloutItem4.getSubtitle() : null;
        MapCalloutItem mapPinCalloutItem5 = input.getMapPinCalloutItem();
        ImageDefinition imageDefinition = new ImageDefinition(mapPinCalloutItem5 != null ? mapPinCalloutItem5.getPrimaryImageUrl() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        MapCalloutItem mapPinCalloutItem6 = input.getMapPinCalloutItem();
        if (mapPinCalloutItem6 == null || (descriptionItems = mapPinCalloutItem6.getDescriptionItems()) == null) {
            arrayList = null;
        } else {
            List list = descriptionItems;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(mapDescriptionToMapPinInfoModelDescriptionItem((MapCalloutItem.Description) it.next()));
            }
            arrayList = arrayList2;
        }
        MapCalloutItem mapPinCalloutItem7 = input.getMapPinCalloutItem();
        l lVarMapCtaToMapPinCTA = (mapPinCalloutItem7 == null || (primaryCta = mapPinCalloutItem7.getPrimaryCta()) == null) ? null : mapCtaToMapPinCTA(primaryCta);
        MapCalloutItem mapPinCalloutItem8 = input.getMapPinCalloutItem();
        l lVarMapCtaToMapPinCTA2 = (mapPinCalloutItem8 == null || (secondaryCta = mapPinCalloutItem8.getSecondaryCta()) == null) ? null : mapCtaToMapPinCTA(secondaryCta);
        MapCalloutItem mapPinCalloutItem9 = input.getMapPinCalloutItem();
        return new o(latitude, longitude, uniqueId, iconId, pinLabel, (Map) null, qVar, new r(headerText, headerIcon, title, subtitle, imageDefinition, (String) null, "", arrayList, lVarMapCtaToMapPinCTA, lVarMapCtaToMapPinCTA2, (mapPinCalloutItem9 == null || (moduleCta = mapPinCalloutItem9.getModuleCta()) == null) ? null : LazyKt.lazyOf(mapCtaToMapPinCTA(moduleCta)), (String) null, (String) null, 6176, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 7968, (DefaultConstructorMarker) null);
    }
}
