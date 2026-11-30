package com.disney.wdpro.dlr.settings;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0010\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007J,\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0010\b\u0000\u0010\u000e\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0082\b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dlr/settings/DLRSecretConfigFlutterBridge;", "", "<init>", "()V", "toFlutterMap", "", "", "config", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "applyFlutterSetting", "", "key", "value", "enumValueOrNull", "T", "", "(Ljava/lang/Object;)Ljava/lang/Enum;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDLRSecretConfigFlutterBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DLRSecretConfigFlutterBridge.kt\ncom/disney/wdpro/dlr/settings/DLRSecretConfigFlutterBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n101#1:112\n101#1:114\n101#1:116\n101#1:118\n101#1:120\n101#1:122\n101#1:124\n101#1:126\n101#1:128\n101#1:130\n101#1:132\n101#1:134\n101#1:136\n101#1:138\n101#1:140\n1#2:113\n1#2:115\n1#2:117\n1#2:119\n1#2:121\n1#2:123\n1#2:125\n1#2:127\n1#2:129\n1#2:131\n1#2:133\n1#2:135\n1#2:137\n1#2:139\n1#2:141\n1#2:142\n*S KotlinDebug\n*F\n+ 1 DLRSecretConfigFlutterBridge.kt\ncom/disney/wdpro/dlr/settings/DLRSecretConfigFlutterBridge\n*L\n76#1:112\n77#1:114\n78#1:116\n80#1:118\n81#1:120\n82#1:122\n83#1:124\n84#1:126\n88#1:128\n89#1:130\n90#1:132\n91#1:134\n92#1:136\n93#1:138\n94#1:140\n76#1:113\n77#1:115\n78#1:117\n80#1:119\n81#1:121\n82#1:123\n83#1:125\n84#1:127\n88#1:129\n89#1:131\n90#1:133\n91#1:135\n92#1:137\n93#1:139\n94#1:141\n*E\n"})
public final class DLRSecretConfigFlutterBridge {

    @NotNull
    public static final DLRSecretConfigFlutterBridge INSTANCE = new DLRSecretConfigFlutterBridge();

    private DLRSecretConfigFlutterBridge() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void applyFlutterSetting(@NotNull DLRSecretConfig config, @NotNull String key, @Nullable Object value) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        int iIntValue;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.park.settings.v.a(config, key, value);
        switch (key.hashCode()) {
            case -2144298086:
                if (key.equals("hybridMenuMinAppVersionOverride")) {
                    config.setHybridMenuMinAppVersionOverride(value instanceof String ? (String) value : null);
                    break;
                }
                break;
            case -1806532972:
                if (key.equals("mooArrivalWindowTimeRange")) {
                    String str = value instanceof String ? (String) value : null;
                    if (str != null) {
                        config.setMooArrivalWindowTimeRange(str);
                        break;
                    }
                }
                break;
            case -1081465615:
                if (key.equals("isUnifiedCheckoutBypassPaymentEnabled")) {
                    Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                    if (bool != null) {
                        config.setUnifiedCheckoutBypassPaymentEnabled(bool.booleanValue());
                    }
                    break;
                }
                break;
            case -1045784887:
                if (key.equals("arPlusExploreState")) {
                    try {
                        Result.Companion companion = Result.Companion;
                        String str2 = value instanceof String ? (String) value : null;
                        obj = Result.constructor-impl(str2 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str2));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj) ? null : obj));
                    if (bVar != null) {
                        config.setArPlusExploreState(bVar);
                        break;
                    }
                    break;
                }
                break;
            case -944498594:
                if (key.equals("isUnifiedCheckoutUseMockEnabled")) {
                    Boolean bool2 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool2 != null) {
                        config.setUnifiedCheckoutUseMockEnabled(bool2.booleanValue());
                    }
                    break;
                }
                break;
            case -786194440:
                if (key.equals("recommenderGenieVASMockDataState")) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        String str3 = value instanceof String ? (String) value : null;
                        obj2 = Result.constructor-impl(str3 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str3));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar2 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj2) ? null : obj2));
                    if (bVar2 != null) {
                        config.setRecommenderGenieVASMockDataState(bVar2);
                        break;
                    }
                    break;
                }
                break;
            case -765972082:
                if (key.equals("locationRegionParentId")) {
                    String str4 = value instanceof String ? (String) value : null;
                    if (str4 != null) {
                        config.setLocationRegionParentId(str4);
                        break;
                    }
                }
                break;
            case -733527351:
                if (key.equals("magicBleFeatureState")) {
                    try {
                        Result.Companion companion5 = Result.Companion;
                        String str5 = value instanceof String ? (String) value : null;
                        obj3 = Result.constructor-impl(str5 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str5));
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar3 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj3) ? null : obj3));
                    if (bVar3 != null) {
                        config.setMagicBleFeatureState(bVar3);
                        break;
                    }
                    break;
                }
                break;
            case -379923561:
                if (key.equals("unifiedCheckoutSpecialEventsState")) {
                    try {
                        Result.Companion companion7 = Result.Companion;
                        String str6 = value instanceof String ? (String) value : null;
                        obj4 = Result.constructor-impl(str6 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str6));
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.Companion;
                        obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar4 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj4) ? null : obj4));
                    if (bVar4 != null) {
                        config.setUnifiedCheckoutSpecialEventsState(bVar4);
                        break;
                    }
                    break;
                }
                break;
            case -42171346:
                if (key.equals("lensesGroupId")) {
                    try {
                        Result.Companion companion9 = Result.Companion;
                        String str7 = value instanceof String ? (String) value : null;
                        obj5 = Result.constructor-impl(str7 == null ? null : xk.a.valueOf(str7));
                    } catch (Throwable th5) {
                        Result.Companion companion10 = Result.Companion;
                        obj5 = Result.constructor-impl(ResultKt.createFailure(th5));
                    }
                    xk.a aVar = (xk.a) ((Enum) (Result.isFailure-impl(obj5) ? null : obj5));
                    if (aVar != null) {
                        config.setLensesGroupId(aVar);
                        break;
                    }
                    break;
                }
                break;
            case 18172828:
                if (key.equals("unifiedCheckoutTicketModsState")) {
                    try {
                        Result.Companion companion11 = Result.Companion;
                        String str8 = value instanceof String ? (String) value : null;
                        obj6 = Result.constructor-impl(str8 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str8));
                    } catch (Throwable th6) {
                        Result.Companion companion12 = Result.Companion;
                        obj6 = Result.constructor-impl(ResultKt.createFailure(th6));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar5 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj6) ? null : obj6));
                    if (bVar5 != null) {
                        config.setUnifiedCheckoutTicketModsState(bVar5);
                        break;
                    }
                    break;
                }
                break;
            case 126482754:
                if (key.equals("arPlusUnlockState")) {
                    try {
                        Result.Companion companion13 = Result.Companion;
                        String str9 = value instanceof String ? (String) value : null;
                        obj7 = Result.constructor-impl(str9 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str9));
                    } catch (Throwable th7) {
                        Result.Companion companion14 = Result.Companion;
                        obj7 = Result.constructor-impl(ResultKt.createFailure(th7));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar6 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj7) ? null : obj7));
                    if (bVar6 != null) {
                        config.setArPlusUnlockState(bVar6);
                        break;
                    }
                    break;
                }
                break;
            case 837179461:
                if (key.equals("magicBleAdvertiseOutsideGeofenceState")) {
                    try {
                        Result.Companion companion15 = Result.Companion;
                        String str10 = value instanceof String ? (String) value : null;
                        obj8 = Result.constructor-impl(str10 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str10));
                    } catch (Throwable th8) {
                        Result.Companion companion16 = Result.Companion;
                        obj8 = Result.constructor-impl(ResultKt.createFailure(th8));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar7 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj8) ? null : obj8));
                    if (bVar7 != null) {
                        config.setMagicBleAdvertiseOutsideGeofenceState(bVar7);
                        break;
                    }
                    break;
                }
                break;
            case 885125968:
                if (key.equals("mooAutomaticEnvironmentSelected")) {
                    Boolean bool3 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool3 != null) {
                        config.setMooAutomaticEnvironmentSelected(bool3.booleanValue());
                    }
                    break;
                }
                break;
            case 978437153:
                if (key.equals("oppVnSelectedEnvironmentIndex")) {
                    Integer num = value instanceof Integer ? (Integer) value : null;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        Long l = value instanceof Long ? (Long) value : null;
                        Integer numValueOf = l != null ? Integer.valueOf((int) l.longValue()) : null;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        }
                    }
                    config.setOppVnSelectedEnvironmentIndex(iIntValue);
                    break;
                }
                break;
            case 1085350629:
                if (key.equals("locationRegionsFeatureState")) {
                    try {
                        Result.Companion companion17 = Result.Companion;
                        String str11 = value instanceof String ? (String) value : null;
                        obj9 = Result.constructor-impl(str11 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str11));
                    } catch (Throwable th9) {
                        Result.Companion companion18 = Result.Companion;
                        obj9 = Result.constructor-impl(ResultKt.createFailure(th9));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar8 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj9) ? null : obj9));
                    if (bVar8 != null) {
                        config.setLocationRegionsFeatureState(bVar8);
                        break;
                    }
                    break;
                }
                break;
            case 1292141878:
                if (key.equals("unifiedCheckoutTicketUpgradesState")) {
                    try {
                        Result.Companion companion19 = Result.Companion;
                        String str12 = value instanceof String ? (String) value : null;
                        obj10 = Result.constructor-impl(str12 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str12));
                    } catch (Throwable th10) {
                        Result.Companion companion20 = Result.Companion;
                        obj10 = Result.constructor-impl(ResultKt.createFailure(th10));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar9 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj10) ? null : obj10));
                    if (bVar9 != null) {
                        config.setUnifiedCheckoutTicketUpgradesState(bVar9);
                        break;
                    }
                    break;
                }
                break;
            case 1322471465:
                if (key.equals("unifiedCheckoutTicketSalesState")) {
                    try {
                        Result.Companion companion21 = Result.Companion;
                        String str13 = value instanceof String ? (String) value : null;
                        obj11 = Result.constructor-impl(str13 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str13));
                    } catch (Throwable th11) {
                        Result.Companion companion22 = Result.Companion;
                        obj11 = Result.constructor-impl(ResultKt.createFailure(th11));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar10 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj11) ? null : obj11));
                    if (bVar10 != null) {
                        config.setUnifiedCheckoutTicketSalesState(bVar10);
                        break;
                    }
                    break;
                }
                break;
            case 1375465958:
                if (key.equals("arPlusState")) {
                    try {
                        Result.Companion companion23 = Result.Companion;
                        String str14 = value instanceof String ? (String) value : null;
                        obj12 = Result.constructor-impl(str14 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str14));
                    } catch (Throwable th12) {
                        Result.Companion companion24 = Result.Companion;
                        obj12 = Result.constructor-impl(ResultKt.createFailure(th12));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar11 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj12) ? null : obj12));
                    if (bVar11 != null) {
                        config.setArPlusState(bVar11);
                        break;
                    }
                    break;
                }
                break;
            case 1773258215:
                if (key.equals("mooPreviewMenuEnabled")) {
                    Boolean bool4 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool4 != null) {
                        config.setMooPreviewMenuEnabled(bool4.booleanValue());
                    }
                    break;
                }
                break;
            case 1816677592:
                if (key.equals("vpwFeatureState")) {
                    try {
                        Result.Companion companion25 = Result.Companion;
                        String str15 = value instanceof String ? (String) value : null;
                        obj13 = Result.constructor-impl(str15 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str15));
                    } catch (Throwable th13) {
                        Result.Companion companion26 = Result.Companion;
                        obj13 = Result.constructor-impl(ResultKt.createFailure(th13));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar12 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj13) ? null : obj13));
                    if (bVar12 != null) {
                        config.setVpwFeatureState(bVar12);
                        break;
                    }
                    break;
                }
                break;
            case 1917634470:
                if (key.equals("unifiedCheckoutMemoryMakerState")) {
                    try {
                        Result.Companion companion27 = Result.Companion;
                        String str16 = value instanceof String ? (String) value : null;
                        obj14 = Result.constructor-impl(str16 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str16));
                    } catch (Throwable th14) {
                        Result.Companion companion28 = Result.Companion;
                        obj14 = Result.constructor-impl(ResultKt.createFailure(th14));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar13 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj14) ? null : obj14));
                    if (bVar13 != null) {
                        config.setUnifiedCheckoutMemoryMakerState(bVar13);
                        break;
                    }
                    break;
                }
                break;
            case 1919197924:
                if (key.equals("detailViewSecureState")) {
                    try {
                        Result.Companion companion29 = Result.Companion;
                        String str17 = value instanceof String ? (String) value : null;
                        obj15 = Result.constructor-impl(str17 == null ? null : com.disney.wdpro.commons.settings.f.b.valueOf(str17));
                    } catch (Throwable th15) {
                        Result.Companion companion30 = Result.Companion;
                        obj15 = Result.constructor-impl(ResultKt.createFailure(th15));
                    }
                    com.disney.wdpro.commons.settings.f.b bVar14 = (com.disney.wdpro.commons.settings.f.b) ((Enum) (Result.isFailure-impl(obj15) ? null : obj15));
                    if (bVar14 != null) {
                        config.setDetailViewSecureState(bVar14);
                        break;
                    }
                    break;
                }
                break;
            case 1946564617:
                if (key.equals("overrideHawkeyeEnabled")) {
                    Boolean bool5 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool5 != null) {
                        config.setOverrideHawkeyeEnabled(bool5.booleanValue());
                    }
                    break;
                }
                break;
            case 1971599245:
                if (key.equals("photopassDscribeDoc")) {
                    String str18 = value instanceof String ? (String) value : null;
                    if (str18 != null) {
                        config.setPhotopassDscribeDoc(str18);
                        break;
                    }
                }
                break;
        }
    }

    private final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(Object value) {
        Object obj;
        Enum enumValueOf;
        try {
            Result.Companion companion = Result.Companion;
            String str = value instanceof String ? (String) value : null;
            if (str == null) {
                enumValueOf = null;
            } else {
                Intrinsics.reifiedOperationMarker(5, "T");
                enumValueOf = Enum.valueOf(null, str);
            }
            obj = Result.constructor-impl(enumValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (T) (Result.isFailure-impl(obj) ? null : obj);
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Object> toFlutterMap(@NotNull DLRSecretConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map mapA = com.disney.wdpro.park.settings.w.a(config);
        Pair pair = TuplesKt.to("mooPreviewMenuEnabled", Boolean.valueOf(config.getMooPreviewMenuEnabled()));
        Pair pair2 = TuplesKt.to("mooAutomaticEnvironmentSelected", Boolean.valueOf(config.getMooAutomaticEnvironmentSelected()));
        Pair pair3 = TuplesKt.to("mooArrivalWindowTimeRange", config.getMooArrivalWindowTimeRange());
        Pair pair4 = TuplesKt.to("oppVnSelectedEnvironmentIndex", Integer.valueOf(config.getOppVnSelectedEnvironmentIndex()));
        Pair pair5 = TuplesKt.to("magicBleFeatureState", config.getMagicBleFeatureState().name());
        Pair pair6 = TuplesKt.to("magicBleAdvertiseOutsideGeofenceState", config.getMagicBleAdvertiseOutsideGeofenceState().name());
        Pair pair7 = TuplesKt.to("locationRegionsFeatureState", config.getLocationRegionsFeatureState().name());
        Pair pair8 = TuplesKt.to("locationRegionParentId", config.getLocationRegionParentId());
        Pair pair9 = TuplesKt.to("unifiedCheckoutTicketSalesState", config.getUnifiedCheckoutTicketSalesState().name());
        Pair pair10 = TuplesKt.to("unifiedCheckoutTicketModsState", config.getUnifiedCheckoutTicketModsState().name());
        Pair pair11 = TuplesKt.to("unifiedCheckoutTicketUpgradesState", config.getUnifiedCheckoutTicketUpgradesState().name());
        Pair pair12 = TuplesKt.to("unifiedCheckoutSpecialEventsState", config.getUnifiedCheckoutSpecialEventsState().name());
        Pair pair13 = TuplesKt.to("unifiedCheckoutMemoryMakerState", config.getUnifiedCheckoutMemoryMakerState().name());
        Pair pair14 = TuplesKt.to("isUnifiedCheckoutUseMockEnabled", Boolean.valueOf(config.getIsUnifiedCheckoutUseMockEnabled()));
        Pair pair15 = TuplesKt.to("isUnifiedCheckoutBypassPaymentEnabled", Boolean.valueOf(config.getIsUnifiedCheckoutBypassPaymentEnabled()));
        Pair pair16 = TuplesKt.to("photopassDscribeDoc", config.getPhotopassDscribeDoc());
        Pair pair17 = TuplesKt.to("recommenderGenieVASMockDataState", config.getRecommenderGenieVASMockDataState().name());
        Pair pair18 = TuplesKt.to("lensesGroupId", config.getLensesGroupId().name());
        Pair pair19 = TuplesKt.to("arPlusState", config.getArPlusState().name());
        Pair pair20 = TuplesKt.to("arPlusExploreState", config.getArPlusExploreState().name());
        Pair pair21 = TuplesKt.to("arPlusUnlockState", config.getArPlusUnlockState().name());
        Pair pair22 = TuplesKt.to("vpwFeatureState", config.getVpwFeatureState().name());
        Pair pair23 = TuplesKt.to("detailViewSecureState", config.getDetailViewSecureState().name());
        Pair pair24 = TuplesKt.to("overrideHawkeyeEnabled", Boolean.valueOf(config.getOverrideHawkeyeEnabled()));
        String hybridMenuMinAppVersionOverride = config.getHybridMenuMinAppVersionOverride();
        if (hybridMenuMinAppVersionOverride == null) {
            hybridMenuMinAppVersionOverride = "";
        }
        return MapsKt.plus(mapA, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, TuplesKt.to("hybridMenuMinAppVersionOverride", hybridMenuMinAppVersionOverride)}));
    }
}
