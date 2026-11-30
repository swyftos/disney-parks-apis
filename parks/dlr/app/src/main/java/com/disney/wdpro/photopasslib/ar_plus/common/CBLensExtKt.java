package com.disney.wdpro.photopasslib.ar_plus.common;

import com.disney.media.ar.plus.model.DisneyBadge;
import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.media.ar.plus.model.DisneyLensLocation;
import com.disney.media.ar.plus.model.common.ARPlusText;
import com.disney.wdpro.photopass.services.dto.CBBadges;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBInfoDrawer;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBLensPreview;
import com.disney.wdpro.photopass.services.dto.CBLocation;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"mapToDisneyLens", "", "Lcom/disney/media/ar/plus/model/DisneyLens;", "Lcom/disney/wdpro/photopass/services/dto/CBLens;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBLensExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLensExt.kt\ncom/disney/wdpro/photopasslib/ar_plus/common/CBLensExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1563#2:37\n1634#2,3:38\n*S KotlinDebug\n*F\n+ 1 CBLensExt.kt\ncom/disney/wdpro/photopasslib/ar_plus/common/CBLensExtKt\n*L\n13#1:37\n13#1:38,3\n*E\n"})
public final class CBLensExtKt {
    @NotNull
    public static final List<DisneyLens> mapToDisneyLens(@NotNull List<CBLens> list) {
        DisneyBadge disneyBadge;
        CBLocation location;
        CBCta locationCTA;
        CBText title;
        String text;
        CBLocation location2;
        CBText text2;
        String text3;
        CBLocation location3;
        CBMedia icon;
        String src;
        CBMedia media;
        String src2;
        String src3;
        CBText name;
        CBText name2;
        CBMedia geolocationBadge;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<CBLens> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (CBLens cBLens : list2) {
            CBBadges badges = cBLens.getBadges();
            String accessibility = null;
            if (badges == null || (geolocationBadge = badges.getGeolocationBadge()) == null) {
                disneyBadge = new DisneyBadge((String) null, (String) null, 3, (DefaultConstructorMarker) null);
            } else {
                String src4 = geolocationBadge.getSrc();
                if (src4 == null) {
                    src4 = "";
                }
                String accessibility2 = geolocationBadge.getAccessibility();
                if (accessibility2 == null) {
                    accessibility2 = "";
                }
                disneyBadge = new DisneyBadge(src4, accessibility2);
            }
            DisneyBadge disneyBadge2 = disneyBadge;
            String lensId = cBLens.getLensId();
            String str = lensId == null ? "" : lensId;
            CBInfoDrawer infoDrawer = cBLens.getInfoDrawer();
            String text4 = (infoDrawer == null || (name2 = infoDrawer.getName()) == null) ? null : name2.getText();
            if (text4 == null) {
                text4 = "";
            }
            CBInfoDrawer infoDrawer2 = cBLens.getInfoDrawer();
            if (infoDrawer2 != null && (name = infoDrawer2.getName()) != null) {
                accessibility = name.getAccessibility();
            }
            if (accessibility == null) {
                accessibility = "";
            }
            ARPlusText aRPlusText = new ARPlusText(text4, accessibility);
            String deeplink = cBLens.getDeeplink();
            String str2 = deeplink == null ? "" : deeplink;
            Boolean frontCameraEnabled = cBLens.getFrontCameraEnabled();
            boolean zBooleanValue = false;
            boolean zBooleanValue2 = frontCameraEnabled != null ? frontCameraEnabled.booleanValue() : false;
            CBMedia carouselIcon = cBLens.getCarouselIcon();
            String str3 = (carouselIcon == null || (src3 = carouselIcon.getSrc()) == null) ? "" : src3;
            Boolean shouldBeHidden = cBLens.getShouldBeHidden();
            boolean zBooleanValue3 = shouldBeHidden != null ? shouldBeHidden.booleanValue() : false;
            Long lensUnlockedSeconds = cBLens.getLensUnlockedSeconds();
            long jLongValue = lensUnlockedSeconds != null ? lensUnlockedSeconds.longValue() : 0L;
            CBLensPreview lensPreview = cBLens.getLensPreview();
            String str4 = (lensPreview == null || (media = lensPreview.getMedia()) == null || (src2 = media.getSrc()) == null) ? "" : src2;
            CBInfoDrawer infoDrawer3 = cBLens.getInfoDrawer();
            String str5 = (infoDrawer3 == null || (location3 = infoDrawer3.getLocation()) == null || (icon = location3.getIcon()) == null || (src = icon.getSrc()) == null) ? "" : src;
            CBInfoDrawer infoDrawer4 = cBLens.getInfoDrawer();
            String str6 = (infoDrawer4 == null || (location2 = infoDrawer4.getLocation()) == null || (text2 = location2.getText()) == null || (text3 = text2.getText()) == null) ? "" : text3;
            CBInfoDrawer infoDrawer5 = cBLens.getInfoDrawer();
            String str7 = (infoDrawer5 == null || (location = infoDrawer5.getLocation()) == null || (locationCTA = location.getLocationCTA()) == null || (title = locationCTA.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
            Boolean boolIsGeolocated = cBLens.isGeolocated();
            if (boolIsGeolocated != null) {
                zBooleanValue = boolIsGeolocated.booleanValue();
            }
            arrayList.add(new DisneyLens(str, aRPlusText, str2, zBooleanValue2, str3, zBooleanValue3, jLongValue, str4, new DisneyLensLocation(str5, str6, str7, zBooleanValue, disneyBadge2)));
        }
        return arrayList;
    }
}
