package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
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

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/d5;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "config", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "b", "(Lcom/disney/wdpro/android/mdx/application/di/c5;)Ljava/util/Map;", "key", "value", C4Constants.LogDomain.DEFAULT, "a", "(Lcom/disney/wdpro/android/mdx/application/di/c5;Ljava/lang/String;Ljava/lang/Object;)V", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMDXSecretConfigFlutterBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MDXSecretConfigFlutterBridge.kt\ncom/disney/wdpro/android/mdx/application/di/MDXSecretConfigFlutterBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n130#1:141\n130#1:143\n130#1:145\n130#1:147\n130#1:149\n130#1:151\n130#1:153\n130#1:155\n130#1:157\n130#1:159\n130#1:161\n130#1:163\n130#1:165\n130#1:167\n130#1:169\n1#2:142\n1#2:144\n1#2:146\n1#2:148\n1#2:150\n1#2:152\n1#2:154\n1#2:156\n1#2:158\n1#2:160\n1#2:162\n1#2:164\n1#2:166\n1#2:168\n1#2:170\n1#2:171\n*S KotlinDebug\n*F\n+ 1 MDXSecretConfigFlutterBridge.kt\ncom/disney/wdpro/android/mdx/application/di/MDXSecretConfigFlutterBridge\n*L\n102#1:141\n103#1:143\n104#1:145\n106#1:147\n107#1:149\n108#1:151\n109#1:153\n110#1:155\n114#1:157\n115#1:159\n116#1:161\n117#1:163\n118#1:165\n119#1:167\n120#1:169\n102#1:142\n103#1:144\n104#1:146\n106#1:148\n107#1:150\n108#1:152\n109#1:154\n110#1:156\n114#1:158\n115#1:160\n116#1:162\n117#1:164\n118#1:166\n119#1:168\n120#1:170\n*E\n"})
public final class d5 {

    @NotNull
    public static final d5 INSTANCE = new d5();

    private d5() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void a(@NotNull c5 config, @NotNull String key, @Nullable Object value) {
        int iIntValue;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        int iIntValue2;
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
            case -2141043282:
                if (key.equals("useSoftLaunchEnabledForDineWebApi")) {
                    Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                    if (bool != null) {
                        config.y0(bool.booleanValue());
                    }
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
            case -1755767785:
                if (key.equals("friendsTtl")) {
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
                    config.v0(iIntValue);
                    break;
                }
                break;
            case -1081465615:
                if (key.equals("isUnifiedCheckoutBypassPaymentEnabled")) {
                    Boolean bool2 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool2 != null) {
                        config.setUnifiedCheckoutBypassPaymentEnabled(bool2.booleanValue());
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
            case -1001480509:
                if (key.equals("useSoftLaunchEnabledForFolioWebApi")) {
                    Boolean bool3 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool3 != null) {
                        config.z0(bool3.booleanValue());
                    }
                    break;
                }
                break;
            case -995501940:
                if (key.equals("photoPassAbTesting")) {
                    Boolean bool4 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool4 != null) {
                        config.x0(bool4.booleanValue());
                    }
                    break;
                }
                break;
            case -944498594:
                if (key.equals("isUnifiedCheckoutUseMockEnabled")) {
                    Boolean bool5 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool5 != null) {
                        config.setUnifiedCheckoutUseMockEnabled(bool5.booleanValue());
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
                        obj5 = Result.constructor-impl(str7 == null ? null : yk.a.valueOf(str7));
                    } catch (Throwable th5) {
                        Result.Companion companion10 = Result.Companion;
                        obj5 = Result.constructor-impl(ResultKt.createFailure(th5));
                    }
                    yk.a aVar = (yk.a) ((Enum) (Result.isFailure-impl(obj5) ? null : obj5));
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
            case 64741157:
                if (key.equals("useSoftLaunchEnabledForItineraryWebApi")) {
                    Boolean bool6 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool6 != null) {
                        config.A0(bool6.booleanValue());
                    }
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
            case 324829381:
                if (key.equals("debugPicasso")) {
                    Boolean bool7 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool7 != null) {
                        config.t0(bool7.booleanValue());
                    }
                    break;
                }
                break;
            case 368564257:
                if (key.equals("overrideEligibility")) {
                    Boolean bool8 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool8 != null) {
                        config.setOverrideEligibility(bool8.booleanValue());
                    }
                    break;
                }
                break;
            case 714301200:
                if (key.equals("debugFragments")) {
                    Boolean bool9 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool9 != null) {
                        config.s0(bool9.booleanValue());
                    }
                    break;
                }
                break;
            case 770528972:
                if (key.equals("useSoftLaunchEnabledForRoomCheckInWebApi")) {
                    Boolean bool10 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool10 != null) {
                        config.B0(bool10.booleanValue());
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
                    Boolean bool11 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool11 != null) {
                        config.setMooAutomaticEnvironmentSelected(bool11.booleanValue());
                    }
                    break;
                }
                break;
            case 978437153:
                if (key.equals("oppVnSelectedEnvironmentIndex")) {
                    Integer num2 = value instanceof Integer ? (Integer) value : null;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        Long l2 = value instanceof Long ? (Long) value : null;
                        Integer numValueOf2 = l2 != null ? Integer.valueOf((int) l2.longValue()) : null;
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        }
                    }
                    config.setOppVnSelectedEnvironmentIndex(iIntValue2);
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
            case 1230821455:
                if (key.equals("overrideThemeVisibility")) {
                    Boolean bool12 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool12 != null) {
                        config.setOverrideThemeVisibility(bool12.booleanValue());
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
            case 1519858332:
                if (key.equals("env2Enabled")) {
                    Boolean bool13 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool13 != null) {
                        config.u0(bool13.booleanValue());
                    }
                    break;
                }
                break;
            case 1773258215:
                if (key.equals("mooPreviewMenuEnabled")) {
                    Boolean bool14 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool14 != null) {
                        config.setMooPreviewMenuEnabled(bool14.booleanValue());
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
            case 1840170803:
                if (key.equals("overrideMagicMobileIsActive")) {
                    Boolean bool15 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool15 != null) {
                        config.setOverrideMagicMobileIsActive(bool15.booleanValue());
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
                    Boolean bool16 = value instanceof Boolean ? (Boolean) value : null;
                    if (bool16 != null) {
                        config.w0(bool16.booleanValue());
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

    @JvmStatic
    @NotNull
    public static final Map<String, Object> b(@NotNull c5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map mapA = com.disney.wdpro.park.settings.w.a(config);
        Pair pair = TuplesKt.to("useSoftLaunchEnabledForItineraryWebApi", Boolean.valueOf(config.getUseSoftLaunchEnabledForItineraryWebApi()));
        Pair pair2 = TuplesKt.to("useSoftLaunchEnabledForRoomCheckInWebApi", Boolean.valueOf(config.getUseSoftLaunchEnabledForRoomCheckInWebApi()));
        Pair pair3 = TuplesKt.to("useSoftLaunchEnabledForDineWebApi", Boolean.valueOf(config.getUseSoftLaunchEnabledForDineWebApi()));
        Pair pair4 = TuplesKt.to("useSoftLaunchEnabledForFolioWebApi", Boolean.valueOf(config.getUseSoftLaunchEnabledForFolioWebApi()));
        Pair pair5 = TuplesKt.to("env2Enabled", Boolean.valueOf(config.getEnv2Enabled()));
        Pair pair6 = TuplesKt.to("photoPassAbTesting", Boolean.valueOf(config.getPhotoPassAbTesting()));
        Pair pair7 = TuplesKt.to("debugPicasso", Boolean.valueOf(config.getDebugPicasso()));
        Pair pair8 = TuplesKt.to("debugFragments", Boolean.valueOf(config.getDebugFragments()));
        Pair pair9 = TuplesKt.to("friendsTtl", Integer.valueOf(config.getFriendsTtl()));
        Pair pair10 = TuplesKt.to("mooPreviewMenuEnabled", Boolean.valueOf(config.getMooPreviewMenuEnabled()));
        Pair pair11 = TuplesKt.to("mooAutomaticEnvironmentSelected", Boolean.valueOf(config.getMooAutomaticEnvironmentSelected()));
        Pair pair12 = TuplesKt.to("mooArrivalWindowTimeRange", config.getMooArrivalWindowTimeRange());
        Pair pair13 = TuplesKt.to("oppVnSelectedEnvironmentIndex", Integer.valueOf(config.getOppVnSelectedEnvironmentIndex()));
        Pair pair14 = TuplesKt.to("magicBleFeatureState", config.getMagicBleFeatureState().name());
        Pair pair15 = TuplesKt.to("magicBleAdvertiseOutsideGeofenceState", config.getMagicBleAdvertiseOutsideGeofenceState().name());
        Pair pair16 = TuplesKt.to("locationRegionsFeatureState", config.getLocationRegionsFeatureState().name());
        Pair pair17 = TuplesKt.to("locationRegionParentId", config.getLocationRegionParentId());
        Pair pair18 = TuplesKt.to("unifiedCheckoutTicketSalesState", config.getUnifiedCheckoutTicketSalesState().name());
        Pair pair19 = TuplesKt.to("unifiedCheckoutTicketModsState", config.getUnifiedCheckoutTicketModsState().name());
        Pair pair20 = TuplesKt.to("unifiedCheckoutTicketUpgradesState", config.getUnifiedCheckoutTicketUpgradesState().name());
        Pair pair21 = TuplesKt.to("unifiedCheckoutSpecialEventsState", config.getUnifiedCheckoutSpecialEventsState().name());
        Pair pair22 = TuplesKt.to("unifiedCheckoutMemoryMakerState", config.getUnifiedCheckoutMemoryMakerState().name());
        Pair pair23 = TuplesKt.to("isUnifiedCheckoutUseMockEnabled", Boolean.valueOf(config.getIsUnifiedCheckoutUseMockEnabled()));
        Pair pair24 = TuplesKt.to("isUnifiedCheckoutBypassPaymentEnabled", Boolean.valueOf(config.getIsUnifiedCheckoutBypassPaymentEnabled()));
        Pair pair25 = TuplesKt.to("photopassDscribeDoc", config.getPhotopassDscribeDoc());
        Pair pair26 = TuplesKt.to("recommenderGenieVASMockDataState", config.getRecommenderGenieVASMockDataState().name());
        Pair pair27 = TuplesKt.to("vpwFeatureState", config.getVpwFeatureState().name());
        Pair pair28 = TuplesKt.to("detailViewSecureState", config.getDetailViewSecureState().name());
        Pair pair29 = TuplesKt.to("lensesGroupId", config.getLensesGroupId().name());
        Pair pair30 = TuplesKt.to("arPlusState", config.getArPlusState().name());
        Pair pair31 = TuplesKt.to("arPlusExploreState", config.getArPlusExploreState().name());
        Pair pair32 = TuplesKt.to("arPlusUnlockState", config.getArPlusUnlockState().name());
        Pair pair33 = TuplesKt.to("overrideHawkeyeEnabled", Boolean.valueOf(config.getOverrideHawkeyeEnabled()));
        Pair pair34 = TuplesKt.to("overrideEligibility", Boolean.valueOf(config.getOverrideEligibility()));
        Pair pair35 = TuplesKt.to("overrideMagicMobileIsActive", Boolean.valueOf(config.getOverrideMagicMobileIsActive()));
        Pair pair36 = TuplesKt.to("overrideThemeVisibility", Boolean.valueOf(config.getOverrideThemeVisibility()));
        String hybridMenuMinAppVersionOverride = config.getHybridMenuMinAppVersionOverride();
        if (hybridMenuMinAppVersionOverride == null) {
            hybridMenuMinAppVersionOverride = C4Constants.LogDomain.DEFAULT;
        }
        return MapsKt.plus(mapA, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, TuplesKt.to("hybridMenuMinAppVersionOverride", hybridMenuMinAppVersionOverride)}));
    }
}
