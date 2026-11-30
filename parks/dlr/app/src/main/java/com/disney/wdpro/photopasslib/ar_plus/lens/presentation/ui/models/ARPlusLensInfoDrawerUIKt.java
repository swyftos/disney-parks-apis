package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import com.disney.wdpro.photopass.services.dto.CBAffiliationTag;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBGate;
import com.disney.wdpro.photopass.services.dto.CBGatings;
import com.disney.wdpro.photopass.services.dto.CBInfoDrawer;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBLocation;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBRegion;
import com.disney.wdpro.photopass.services.dto.CBText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¨\u0006\n"}, d2 = {"transformToARPlusInfoUI", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "id", "", "iconUri", "findGatesForLens", "", "Lcom/disney/wdpro/photopass/services/dto/CBGate;", "gateRestrictions", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensInfoDrawerUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensInfoDrawerUI.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUIKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n295#2,2:81\n1617#2,9:83\n1869#2:92\n1870#2:94\n1626#2:95\n1869#2:97\n295#2,2:98\n1870#2:100\n1#3:93\n1#3:96\n*S KotlinDebug\n*F\n+ 1 ARPlusLensInfoDrawerUI.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUIKt\n*L\n41#1:81,2\n61#1:83,9\n61#1:92\n61#1:94\n61#1:95\n73#1:97\n74#1:98,2\n73#1:100\n61#1:93\n*E\n"})
public final class ARPlusLensInfoDrawerUIKt {
    private static final List<CBGate> findGatesForLens(List<String> list, List<CBGate> list2) {
        Object next;
        ArrayList arrayList = new ArrayList();
        List<String> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            list = null;
        }
        if (list != null) {
            for (String str : list) {
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((CBGate) next).getId(), str));
                    CBGate cBGate = (CBGate) next;
                    if (cBGate != null) {
                        arrayList.add(cBGate);
                    }
                }
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0139  */
    /* JADX WARN: Code duplicated, block: B:84:0x013f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:90:0x0155  */
    @Nullable
    public static final ARPlusLensInfoDrawerUI transformToARPlusInfoUI(@NotNull CBCameraScreenDocument cBCameraScreenDocument, @NotNull String str, @NotNull String str2) {
        Object next;
        String src;
        String accessibility;
        String text;
        CBCta cBCta;
        List list;
        Set setEmptySet;
        List gates;
        List<CBGate> listEmptyList;
        CBGatings gating;
        List gates2;
        CBCta locationCTA;
        CBText title;
        String text2;
        CBText text3;
        Intrinsics.checkNotNullParameter(cBCameraScreenDocument, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "iconUri");
        List lenses = cBCameraScreenDocument.getLenses();
        if (lenses != null) {
            Iterator it = lenses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CBLens) next).getLensId(), str));
            CBLens cBLens = (CBLens) next;
            if (cBLens != null) {
                CBInfoDrawer infoDrawer = cBLens.getInfoDrawer();
                if (infoDrawer == null) {
                    return null;
                }
                CBMedia image = infoDrawer.getImage();
                String str3 = "";
                if (image == null || (src = image.getSrc()) == null) {
                    src = "";
                }
                CBMedia image2 = infoDrawer.getImage();
                if (image2 == null || (accessibility = image2.getAccessibility()) == null) {
                    accessibility = "";
                }
                CBText name = infoDrawer.getName();
                CBText description = infoDrawer.getDescription();
                Boolean boolIsGeolocated = cBLens.isGeolocated();
                boolean zBooleanValue = boolIsGeolocated != null ? boolIsGeolocated.booleanValue() : false;
                List affiliations = cBLens.getAffiliations();
                if (affiliations == null) {
                    affiliations = CollectionsKt.emptyList();
                }
                String str4 = accessibility;
                CBAffiliationTag affiliationTag = infoDrawer.getAffiliationTag();
                CBLocation location = infoDrawer.getLocation();
                if (location == null || (text3 = location.getText()) == null || (text = text3.getText()) == null) {
                    text = "";
                }
                CBLocation location2 = infoDrawer.getLocation();
                if (location2 != null && (locationCTA = location2.getLocationCTA()) != null && (title = locationCTA.getTitle()) != null && (text2 = title.getText()) != null) {
                    str3 = text2;
                }
                Boolean hasTip = cBLens.getHasTip();
                boolean zBooleanValue2 = hasTip != null ? hasTip.booleanValue() : false;
                CBCta tipsCTA = infoDrawer.getTipsCTA();
                CBInfoDrawer infoDrawer2 = cBLens.getInfoDrawer();
                CBCta shareCTA = infoDrawer2 != null ? infoDrawer2.getShareCTA() : null;
                Boolean useBiometricData = cBLens.getUseBiometricData();
                boolean zBooleanValue3 = useBiometricData != null ? useBiometricData.booleanValue() : false;
                Boolean shouldShowShare = cBLens.getShouldShowShare();
                boolean zBooleanValue4 = shouldShowShare != null ? shouldShowShare.booleanValue() : false;
                String str5 = str3;
                List list2 = affiliations;
                CBCta cBCta2 = shareCTA;
                CBGatings gating2 = cBCameraScreenDocument.getGating();
                List regions = cBLens.getRegions();
                if (regions != null) {
                    list = null;
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = regions.iterator();
                    while (it2.hasNext()) {
                        CBCta cBCta3 = tipsCTA;
                        String id = ((CBRegion) it2.next()).getId();
                        if (id != null) {
                            arrayList.add(id);
                        }
                        tipsCTA = cBCta3;
                    }
                    cBCta = tipsCTA;
                    setEmptySet = CollectionsKt.toSet(arrayList);
                    if (setEmptySet == null) {
                    }
                    gates = cBLens.getGates();
                    if (gates == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        gating = cBCameraScreenDocument.getGating();
                        if (gating != null) {
                            gates2 = gating.getGates();
                        } else {
                            gates2 = list;
                        }
                        listEmptyList = findGatesForLens(gates, gates2);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    return new ARPlusLensInfoDrawerUI(str, src, str4, name, description, zBooleanValue, list2, affiliationTag, text, str5, zBooleanValue2, cBCta, cBCta2, zBooleanValue3, zBooleanValue4, gating2, setEmptySet, str2, listEmptyList);
                }
                cBCta = tipsCTA;
                list = null;
                setEmptySet = SetsKt.emptySet();
                gates = cBLens.getGates();
                if (gates == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    gating = cBCameraScreenDocument.getGating();
                    if (gating != null) {
                        gates2 = gating.getGates();
                    } else {
                        gates2 = list;
                    }
                    listEmptyList = findGatesForLens(gates, gates2);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                return new ARPlusLensInfoDrawerUI(str, src, str4, name, description, zBooleanValue, list2, affiliationTag, text, str5, zBooleanValue2, cBCta, cBCta2, zBooleanValue3, zBooleanValue4, gating2, setEmptySet, str2, listEmptyList);
            }
        }
        return null;
    }
}
