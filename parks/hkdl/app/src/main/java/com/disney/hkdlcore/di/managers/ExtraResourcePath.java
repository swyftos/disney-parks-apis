package com.disney.hkdlcore.di.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bt\b\u0086\u0081\u0002\u0018\u0000 v2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001vB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\bu¨\u0006w"}, d2 = {"Lcom/disney/hkdlcore/di/managers/ExtraResourcePath;", C4Constants.LogDomain.DEFAULT, "path", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "TRANSLATIONS_GENERAL", "TRANSLATIONS_GENERAL_JA", "TRANSLATIONS_GENERAL_KO", "TRANSLATIONS_GENERAL_CN", "TRANSLATIONS_GENERAL_HK", "CHECKOUT", "CHECKOUT_JA", "CHECKOUT_KO", "CHECKOUT_CN", "CHECKOUT_HK", "TRANSLATION_COMMON", "TRANSLATION_COMMON_JA", "TRANSLATION_COMMON_KO", "TRANSLATION_COMMON_CN", "TRANSLATION_COMMON_HK", "COMMON_DETAIL", "COMMON_DETAIL_JA", "COMMON_DETAIL_KO", "COMMON_DETAIL_CN", "COMMON_DETAIL_HK", "COMMON_LISTING", "COMMON_LISTING_JA", "COMMON_LISTING_KO", "COMMON_LISTING_CN", "COMMON_LISTING_HK", "PROFILE_ORDER", "PROFILE_ORDER_JA", "PROFILE_ORDER_KO", "PROFILE_ORDER_CN", "PROFILE_ORDER_HK", "SUBMIT", "SUBMIT_JA", "SUBMIT_KO", "SUBMIT_CN", "SUBMIT_HK", "TERM", "TERM_JA", "TERM_KO", "TERM_CN", "TERM_HK", "VOUCHER", "VOUCHER_JA", "VOUCHER_KO", "VOUCHER_CN", "VOUCHER_HK", "PAYMENT_CHECK_OUT", "PAYMENT_CHECK_OUT_JA", "PAYMENT_CHECK_OUT_KO", "PAYMENT_CHECK_OUT_CN", "PAYMENT_CHECK_OUT_HK", "ENTITLEMENT", "ENTITLEMENT_JA", "ENTITLEMENT_KO", "ENTITLEMENT_CN", "ENTITLEMENT_HK", "TRANSLATION_ERROR", "TRANSLATION_ERROR_JA", "TRANSLATION_ERROR_KO", "TRANSLATION_ERROR_CN", "TRANSLATION_ERROR_HK", "REDEMPTION_LOCATION", "REDEMPTION_LOCATION_JA", "REDEMPTION_LOCATION_KO", "REDEMPTION_LOCATION_CN", "REDEMPTION_LOCATION_HK", "UI_A9_A9_STORE", "UI_A9_A9_STORE_JA", "UI_A9_A9_STORE_KO", "UI_A9_A9_STORE_CN", "UI_A9_A9_STORE_HK", "UI_DPA_DPA_STORE", "UI_DPA_DPA_STORE_JA", "UI_DPA_DPA_STORE_KO", "UI_DPA_DPA_STORE_CN", "UI_DPA_DPA_STORE_HK", "UI_GCI_GCI_STORE", "UI_GCI_GCI_STORE_JA", "UI_GCI_GCI_STORE_KO", "UI_GCI_GCI_STORE_CN", "UI_GCI_GCI_STORE_HK", "UI_JSR_JSR_STORE", "UI_JSR_JSR_STORE_JA", "UI_JSR_JSR_STORE_KO", "UI_JSR_JSR_STORE_CN", "UI_JSR_JSR_STORE_HK", "UI_LNS_LNS_STORE", "UI_LNS_LNS_STORE_JA", "UI_LNS_LNS_STORE_KO", "UI_LNS_LNS_STORE_CN", "UI_LNS_LNS_STORE_HK", "UI_MD_MD_STORE", "UI_MD_MD_STORE_JA", "UI_MD_MD_STORE_KO", "UI_MD_MD_STORE_CN", "UI_MD_MD_STORE_HK", "UI_MOBILE_ORDER", "UI_MOBILE_ORDER_JA", "UI_MOBILE_ORDER_KO", "UI_MOBILE_ORDER_CN", "UI_MOBILE_ORDER_HK", "UI_SD_SD_STORE", "UI_SD_SD_STORE_JA", "UI_SD_SD_STORE_KO", "UI_SD_SD_STORE_CN", "UI_SD_SD_STORE_HK", "UI_WT_WT_STORE", "UI_WT_WT_STORE_JA", "UI_WT_WT_STORE_KO", "UI_WT_WT_STORE_CN", "UI_WT_WT_STORE_HK", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum ExtraResourcePath {
    TRANSLATIONS_GENERAL("/property/hkdlapp/translations/general/property_.json"),
    TRANSLATIONS_GENERAL_JA("/property/hkdlapp/translations/general/property_ja.json"),
    TRANSLATIONS_GENERAL_KO("/property/hkdlapp/translations/general/property_ko.json"),
    TRANSLATIONS_GENERAL_CN("/property/hkdlapp/translations/general/property_zh_cn.json"),
    TRANSLATIONS_GENERAL_HK("/property/hkdlapp/translations/general/property_zh_hk.json"),
    CHECKOUT("/property/ui/common/checkout/property_.json"),
    CHECKOUT_JA("/property/ui/common/checkout/property_ja.json"),
    CHECKOUT_KO("/property/ui/common/checkout/property_ko.json"),
    CHECKOUT_CN("/property/ui/common/checkout/property_zh_cn.json"),
    CHECKOUT_HK("/property/ui/common/checkout/property_zh_hk.json"),
    TRANSLATION_COMMON("/property/ui/common/common/property_.json"),
    TRANSLATION_COMMON_JA("/property/ui/common/common/property_ja.json"),
    TRANSLATION_COMMON_KO("/property/ui/common/common/property_ko.json"),
    TRANSLATION_COMMON_CN("/property/ui/common/common/property_zh_cn.json"),
    TRANSLATION_COMMON_HK("/property/ui/common/common/property_zh_hk.json"),
    COMMON_DETAIL("/property/ui/common/detail/property_.json"),
    COMMON_DETAIL_JA("/property/ui/common/detail/property_ja.json"),
    COMMON_DETAIL_KO("/property/ui/common/detail/property_ko.json"),
    COMMON_DETAIL_CN("/property/ui/common/detail/property_zh_cn.json"),
    COMMON_DETAIL_HK("/property/ui/common/detail/property_zh_hk.json"),
    COMMON_LISTING("/property/ui/common/listing/property_.json"),
    COMMON_LISTING_JA("/property/ui/common/listing/property_ja.json"),
    COMMON_LISTING_KO("/property/ui/common/listing/property_ko.json"),
    COMMON_LISTING_CN("/property/ui/common/listing/property_zh_cn.json"),
    COMMON_LISTING_HK("/property/ui/common/listing/property_zh_hk.json"),
    PROFILE_ORDER("/property/ui/common/profile/orders/property_.json"),
    PROFILE_ORDER_JA("/property/ui/common/profile/orders/property_ja.json"),
    PROFILE_ORDER_KO("/property/ui/common/profile/orders/property_ko.json"),
    PROFILE_ORDER_CN("/property/ui/common/profile/orders/property_zh_cn.json"),
    PROFILE_ORDER_HK("/property/ui/common/profile/orders/property_zh_hk.json"),
    SUBMIT("/property/ui/common/submitted/property_.json"),
    SUBMIT_JA("/property/ui/common/submitted/property_ja.json"),
    SUBMIT_KO("/property/ui/common/submitted/property_ko.json"),
    SUBMIT_CN("/property/ui/common/submitted/property_zh_cn.json"),
    SUBMIT_HK("/property/ui/common/submitted/property_zh_hk.json"),
    TERM("/property/ui/common/tnc/property_.json"),
    TERM_JA("/property/ui/common/tnc/property_ja.json"),
    TERM_KO("/property/ui/common/tnc/property_ko.json"),
    TERM_CN("/property/ui/common/tnc/property_zh_cn.json"),
    TERM_HK("/property/ui/common/tnc/property_zh_hk.json"),
    VOUCHER("/property/ui/common/voucher/property_.json"),
    VOUCHER_JA("/property/ui/common/voucher/property_ja.json"),
    VOUCHER_KO("/property/ui/common/voucher/property_ko.json"),
    VOUCHER_CN("/property/ui/common/voucher/property_zh_cn.json"),
    VOUCHER_HK("/property/ui/common/voucher/property_zh_hk.json"),
    PAYMENT_CHECK_OUT("/property/payment/checkout/property_.json"),
    PAYMENT_CHECK_OUT_JA("/property/payment/checkout/property_ja.json"),
    PAYMENT_CHECK_OUT_KO("/property/payment/checkout/property_ko.json"),
    PAYMENT_CHECK_OUT_CN("/property/payment/checkout/property_zh_cn.json"),
    PAYMENT_CHECK_OUT_HK("/property/payment/checkout/property_zh_hk.json"),
    ENTITLEMENT("/property/entitlement/type/property_.json"),
    ENTITLEMENT_JA("/property/entitlement/type/property_ja.json"),
    ENTITLEMENT_KO("/property/entitlement/type/property_ko.json"),
    ENTITLEMENT_CN("/property/entitlement/type/property_zh_cn.json"),
    ENTITLEMENT_HK("/property/entitlement/type/property_zh_hk.json"),
    TRANSLATION_ERROR("/property/ui/response/error/property_.json"),
    TRANSLATION_ERROR_JA("/property/ui/response/error/property_ja.json"),
    TRANSLATION_ERROR_KO("/property/ui/response/error/property_ko.json"),
    TRANSLATION_ERROR_CN("/property/ui/response/error/property_zh_cn.json"),
    TRANSLATION_ERROR_HK("/property/ui/response/error/property_zh_hk.json"),
    REDEMPTION_LOCATION("/property/redemption/location/fnb/property_.json"),
    REDEMPTION_LOCATION_JA("/property/redemption/location/fnb/property_ja.json"),
    REDEMPTION_LOCATION_KO("/property/redemption/location/fnb/property_ko.json"),
    REDEMPTION_LOCATION_CN("/property/redemption/location/fnb/property_zh_cn.json"),
    REDEMPTION_LOCATION_HK("/property/redemption/location/fnb/property_zh_hk.json"),
    UI_A9_A9_STORE("/property/ui/a9/a9/store/property_.json"),
    UI_A9_A9_STORE_JA("/property/ui/a9/a9/store/property_ja.json"),
    UI_A9_A9_STORE_KO("/property/ui/a9/a9/store/property_ko.json"),
    UI_A9_A9_STORE_CN("/property/ui/a9/a9/store/property_zh_cn.json"),
    UI_A9_A9_STORE_HK("/property/ui/a9/a9/store/property_zh_hk.json"),
    UI_DPA_DPA_STORE("/property/ui/dpa/dpa/store/property_.json"),
    UI_DPA_DPA_STORE_JA("/property/ui/dpa/dpa/store/property_ja.json"),
    UI_DPA_DPA_STORE_KO("/property/ui/dpa/dpa/store/property_ko.json"),
    UI_DPA_DPA_STORE_CN("/property/ui/dpa/dpa/store/property_zh_cn.json"),
    UI_DPA_DPA_STORE_HK("/property/ui/dpa/dpa/store/property_zh_hk.json"),
    UI_GCI_GCI_STORE("/property/ui/gci/gci/store/property_.json"),
    UI_GCI_GCI_STORE_JA("/property/ui/gci/gci/store/property_ja.json"),
    UI_GCI_GCI_STORE_KO("/property/ui/gci/gci/store/property_ko.json"),
    UI_GCI_GCI_STORE_CN("/property/ui/gci/gci/store/property_zh_cn.json"),
    UI_GCI_GCI_STORE_HK("/property/ui/gci/gci/store/property_zh_hk.json"),
    UI_JSR_JSR_STORE("/property/ui/jsr/jsr/store/property_.json"),
    UI_JSR_JSR_STORE_JA("/property/ui/jsr/jsr/store/property_ja.json"),
    UI_JSR_JSR_STORE_KO("/property/ui/jsr/jsr/store/property_ko.json"),
    UI_JSR_JSR_STORE_CN("/property/ui/jsr/jsr/store/property_zh_cn.json"),
    UI_JSR_JSR_STORE_HK("/property/ui/jsr/jsr/store/property_zh_hk.json"),
    UI_LNS_LNS_STORE("/property/ui/lns/lns/store/property_.json"),
    UI_LNS_LNS_STORE_JA("/property/ui/lns/lns/store/property_ja.json"),
    UI_LNS_LNS_STORE_KO("/property/ui/lns/lns/store/property_ko.json"),
    UI_LNS_LNS_STORE_CN("/property/ui/lns/lns/store/property_zh_cn.json"),
    UI_LNS_LNS_STORE_HK("/property/ui/lns/lns/store/property_zh_hk.json"),
    UI_MD_MD_STORE("/property/ui/md/md/store/property_.json"),
    UI_MD_MD_STORE_JA("/property/ui/md/md/store/property_ja.json"),
    UI_MD_MD_STORE_KO("/property/ui/md/md/store/property_ko.json"),
    UI_MD_MD_STORE_CN("/property/ui/md/md/store/property_zh_cn.json"),
    UI_MD_MD_STORE_HK("/property/ui/md/md/store/property_zh_hk.json"),
    UI_MOBILE_ORDER("/property/ui/mobile/order/general/property_.json"),
    UI_MOBILE_ORDER_JA("/property/ui/mobile/order/general/property_ja.json"),
    UI_MOBILE_ORDER_KO("/property/ui/mobile/order/general/property_ko.json"),
    UI_MOBILE_ORDER_CN("/property/ui/mobile/order/general/property_zh_cn.json"),
    UI_MOBILE_ORDER_HK("/property/ui/mobile/order/general/property_zh_hk.json"),
    UI_SD_SD_STORE("/property/ui/sd/sd/store/property_.json"),
    UI_SD_SD_STORE_JA("/property/ui/sd/sd/store/property_ja.json"),
    UI_SD_SD_STORE_KO("/property/ui/sd/sd/store/property_ko.json"),
    UI_SD_SD_STORE_CN("/property/ui/sd/sd/store/property_zh_cn.json"),
    UI_SD_SD_STORE_HK("/property/ui/sd/sd/store/property_zh_hk.json"),
    UI_WT_WT_STORE("/property/ui/wt/wt/store/property_.json"),
    UI_WT_WT_STORE_JA("/property/ui/wt/wt/store/property_ja.json"),
    UI_WT_WT_STORE_KO("/property/ui/wt/wt/store/property_ko.json"),
    UI_WT_WT_STORE_CN("/property/ui/wt/wt/store/property_zh_cn.json"),
    UI_WT_WT_STORE_HK("/property/ui/wt/wt/store/property_zh_hk.json");

    private final String path;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/di/managers/ExtraResourcePath$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getAllResourceID", C4Constants.LogDomain.DEFAULT, "localFileStoragePath", "resourcePath", "Lcom/disney/hkdlcore/di/managers/ExtraResourcePath;", "getRawResourceID", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nExtraResourcePath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraResourcePath.kt\ncom/disney/hkdlcore/di/managers/ExtraResourcePath$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,303:1\n11561#2:304\n11896#2,3:305\n*S KotlinDebug\n*F\n+ 1 ExtraResourcePath.kt\ncom/disney/hkdlcore/di/managers/ExtraResourcePath$Companion\n*L\n144#1:304\n144#1:305,3\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ExtraResourcePath.values().length];
                try {
                    iArr[ExtraResourcePath.UI_A9_A9_STORE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ExtraResourcePath.UI_A9_A9_STORE_JA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ExtraResourcePath.UI_A9_A9_STORE_KO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ExtraResourcePath.UI_A9_A9_STORE_CN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ExtraResourcePath.UI_A9_A9_STORE_HK.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ExtraResourcePath.UI_DPA_DPA_STORE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ExtraResourcePath.UI_DPA_DPA_STORE_JA.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ExtraResourcePath.UI_DPA_DPA_STORE_KO.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ExtraResourcePath.UI_DPA_DPA_STORE_CN.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ExtraResourcePath.UI_DPA_DPA_STORE_HK.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ExtraResourcePath.UI_GCI_GCI_STORE.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ExtraResourcePath.UI_GCI_GCI_STORE_JA.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[ExtraResourcePath.UI_GCI_GCI_STORE_KO.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[ExtraResourcePath.UI_GCI_GCI_STORE_CN.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[ExtraResourcePath.UI_GCI_GCI_STORE_HK.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[ExtraResourcePath.UI_JSR_JSR_STORE.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[ExtraResourcePath.UI_JSR_JSR_STORE_JA.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[ExtraResourcePath.UI_JSR_JSR_STORE_KO.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[ExtraResourcePath.UI_JSR_JSR_STORE_CN.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[ExtraResourcePath.UI_JSR_JSR_STORE_HK.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[ExtraResourcePath.UI_LNS_LNS_STORE.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[ExtraResourcePath.UI_LNS_LNS_STORE_JA.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[ExtraResourcePath.UI_LNS_LNS_STORE_KO.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[ExtraResourcePath.UI_LNS_LNS_STORE_CN.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[ExtraResourcePath.UI_LNS_LNS_STORE_HK.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MD_MD_STORE.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MD_MD_STORE_JA.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MD_MD_STORE_KO.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MD_MD_STORE_CN.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MD_MD_STORE_HK.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MOBILE_ORDER.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MOBILE_ORDER_JA.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MOBILE_ORDER_KO.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MOBILE_ORDER_CN.ordinal()] = 34;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr[ExtraResourcePath.UI_MOBILE_ORDER_HK.ordinal()] = 35;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr[ExtraResourcePath.UI_SD_SD_STORE.ordinal()] = 36;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr[ExtraResourcePath.UI_SD_SD_STORE_JA.ordinal()] = 37;
                } catch (NoSuchFieldError unused37) {
                }
                try {
                    iArr[ExtraResourcePath.UI_SD_SD_STORE_KO.ordinal()] = 38;
                } catch (NoSuchFieldError unused38) {
                }
                try {
                    iArr[ExtraResourcePath.UI_SD_SD_STORE_CN.ordinal()] = 39;
                } catch (NoSuchFieldError unused39) {
                }
                try {
                    iArr[ExtraResourcePath.UI_SD_SD_STORE_HK.ordinal()] = 40;
                } catch (NoSuchFieldError unused40) {
                }
                try {
                    iArr[ExtraResourcePath.UI_WT_WT_STORE.ordinal()] = 41;
                } catch (NoSuchFieldError unused41) {
                }
                try {
                    iArr[ExtraResourcePath.UI_WT_WT_STORE_JA.ordinal()] = 42;
                } catch (NoSuchFieldError unused42) {
                }
                try {
                    iArr[ExtraResourcePath.UI_WT_WT_STORE_KO.ordinal()] = 43;
                } catch (NoSuchFieldError unused43) {
                }
                try {
                    iArr[ExtraResourcePath.UI_WT_WT_STORE_CN.ordinal()] = 44;
                } catch (NoSuchFieldError unused44) {
                }
                try {
                    iArr[ExtraResourcePath.UI_WT_WT_STORE_HK.ordinal()] = 45;
                } catch (NoSuchFieldError unused45) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATIONS_GENERAL.ordinal()] = 46;
                } catch (NoSuchFieldError unused46) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATIONS_GENERAL_JA.ordinal()] = 47;
                } catch (NoSuchFieldError unused47) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATIONS_GENERAL_KO.ordinal()] = 48;
                } catch (NoSuchFieldError unused48) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATIONS_GENERAL_CN.ordinal()] = 49;
                } catch (NoSuchFieldError unused49) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATIONS_GENERAL_HK.ordinal()] = 50;
                } catch (NoSuchFieldError unused50) {
                }
                try {
                    iArr[ExtraResourcePath.CHECKOUT.ordinal()] = 51;
                } catch (NoSuchFieldError unused51) {
                }
                try {
                    iArr[ExtraResourcePath.CHECKOUT_JA.ordinal()] = 52;
                } catch (NoSuchFieldError unused52) {
                }
                try {
                    iArr[ExtraResourcePath.CHECKOUT_KO.ordinal()] = 53;
                } catch (NoSuchFieldError unused53) {
                }
                try {
                    iArr[ExtraResourcePath.CHECKOUT_CN.ordinal()] = 54;
                } catch (NoSuchFieldError unused54) {
                }
                try {
                    iArr[ExtraResourcePath.CHECKOUT_HK.ordinal()] = 55;
                } catch (NoSuchFieldError unused55) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_COMMON.ordinal()] = 56;
                } catch (NoSuchFieldError unused56) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_COMMON_JA.ordinal()] = 57;
                } catch (NoSuchFieldError unused57) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_COMMON_KO.ordinal()] = 58;
                } catch (NoSuchFieldError unused58) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_COMMON_CN.ordinal()] = 59;
                } catch (NoSuchFieldError unused59) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_COMMON_HK.ordinal()] = 60;
                } catch (NoSuchFieldError unused60) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_DETAIL.ordinal()] = 61;
                } catch (NoSuchFieldError unused61) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_DETAIL_JA.ordinal()] = 62;
                } catch (NoSuchFieldError unused62) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_DETAIL_KO.ordinal()] = 63;
                } catch (NoSuchFieldError unused63) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_DETAIL_CN.ordinal()] = 64;
                } catch (NoSuchFieldError unused64) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_DETAIL_HK.ordinal()] = 65;
                } catch (NoSuchFieldError unused65) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_LISTING.ordinal()] = 66;
                } catch (NoSuchFieldError unused66) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_LISTING_JA.ordinal()] = 67;
                } catch (NoSuchFieldError unused67) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_LISTING_KO.ordinal()] = 68;
                } catch (NoSuchFieldError unused68) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_LISTING_CN.ordinal()] = 69;
                } catch (NoSuchFieldError unused69) {
                }
                try {
                    iArr[ExtraResourcePath.COMMON_LISTING_HK.ordinal()] = 70;
                } catch (NoSuchFieldError unused70) {
                }
                try {
                    iArr[ExtraResourcePath.PROFILE_ORDER.ordinal()] = 71;
                } catch (NoSuchFieldError unused71) {
                }
                try {
                    iArr[ExtraResourcePath.PROFILE_ORDER_JA.ordinal()] = 72;
                } catch (NoSuchFieldError unused72) {
                }
                try {
                    iArr[ExtraResourcePath.PROFILE_ORDER_KO.ordinal()] = 73;
                } catch (NoSuchFieldError unused73) {
                }
                try {
                    iArr[ExtraResourcePath.PROFILE_ORDER_CN.ordinal()] = 74;
                } catch (NoSuchFieldError unused74) {
                }
                try {
                    iArr[ExtraResourcePath.PROFILE_ORDER_HK.ordinal()] = 75;
                } catch (NoSuchFieldError unused75) {
                }
                try {
                    iArr[ExtraResourcePath.SUBMIT.ordinal()] = 76;
                } catch (NoSuchFieldError unused76) {
                }
                try {
                    iArr[ExtraResourcePath.SUBMIT_JA.ordinal()] = 77;
                } catch (NoSuchFieldError unused77) {
                }
                try {
                    iArr[ExtraResourcePath.SUBMIT_KO.ordinal()] = 78;
                } catch (NoSuchFieldError unused78) {
                }
                try {
                    iArr[ExtraResourcePath.SUBMIT_CN.ordinal()] = 79;
                } catch (NoSuchFieldError unused79) {
                }
                try {
                    iArr[ExtraResourcePath.SUBMIT_HK.ordinal()] = 80;
                } catch (NoSuchFieldError unused80) {
                }
                try {
                    iArr[ExtraResourcePath.TERM.ordinal()] = 81;
                } catch (NoSuchFieldError unused81) {
                }
                try {
                    iArr[ExtraResourcePath.TERM_JA.ordinal()] = 82;
                } catch (NoSuchFieldError unused82) {
                }
                try {
                    iArr[ExtraResourcePath.TERM_KO.ordinal()] = 83;
                } catch (NoSuchFieldError unused83) {
                }
                try {
                    iArr[ExtraResourcePath.TERM_CN.ordinal()] = 84;
                } catch (NoSuchFieldError unused84) {
                }
                try {
                    iArr[ExtraResourcePath.TERM_HK.ordinal()] = 85;
                } catch (NoSuchFieldError unused85) {
                }
                try {
                    iArr[ExtraResourcePath.VOUCHER.ordinal()] = 86;
                } catch (NoSuchFieldError unused86) {
                }
                try {
                    iArr[ExtraResourcePath.VOUCHER_JA.ordinal()] = 87;
                } catch (NoSuchFieldError unused87) {
                }
                try {
                    iArr[ExtraResourcePath.VOUCHER_KO.ordinal()] = 88;
                } catch (NoSuchFieldError unused88) {
                }
                try {
                    iArr[ExtraResourcePath.VOUCHER_CN.ordinal()] = 89;
                } catch (NoSuchFieldError unused89) {
                }
                try {
                    iArr[ExtraResourcePath.VOUCHER_HK.ordinal()] = 90;
                } catch (NoSuchFieldError unused90) {
                }
                try {
                    iArr[ExtraResourcePath.PAYMENT_CHECK_OUT.ordinal()] = 91;
                } catch (NoSuchFieldError unused91) {
                }
                try {
                    iArr[ExtraResourcePath.PAYMENT_CHECK_OUT_JA.ordinal()] = 92;
                } catch (NoSuchFieldError unused92) {
                }
                try {
                    iArr[ExtraResourcePath.PAYMENT_CHECK_OUT_KO.ordinal()] = 93;
                } catch (NoSuchFieldError unused93) {
                }
                try {
                    iArr[ExtraResourcePath.PAYMENT_CHECK_OUT_CN.ordinal()] = 94;
                } catch (NoSuchFieldError unused94) {
                }
                try {
                    iArr[ExtraResourcePath.PAYMENT_CHECK_OUT_HK.ordinal()] = 95;
                } catch (NoSuchFieldError unused95) {
                }
                try {
                    iArr[ExtraResourcePath.ENTITLEMENT.ordinal()] = 96;
                } catch (NoSuchFieldError unused96) {
                }
                try {
                    iArr[ExtraResourcePath.ENTITLEMENT_JA.ordinal()] = 97;
                } catch (NoSuchFieldError unused97) {
                }
                try {
                    iArr[ExtraResourcePath.ENTITLEMENT_KO.ordinal()] = 98;
                } catch (NoSuchFieldError unused98) {
                }
                try {
                    iArr[ExtraResourcePath.ENTITLEMENT_CN.ordinal()] = 99;
                } catch (NoSuchFieldError unused99) {
                }
                try {
                    iArr[ExtraResourcePath.ENTITLEMENT_HK.ordinal()] = 100;
                } catch (NoSuchFieldError unused100) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_ERROR.ordinal()] = 101;
                } catch (NoSuchFieldError unused101) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_ERROR_JA.ordinal()] = 102;
                } catch (NoSuchFieldError unused102) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_ERROR_KO.ordinal()] = 103;
                } catch (NoSuchFieldError unused103) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_ERROR_CN.ordinal()] = 104;
                } catch (NoSuchFieldError unused104) {
                }
                try {
                    iArr[ExtraResourcePath.TRANSLATION_ERROR_HK.ordinal()] = 105;
                } catch (NoSuchFieldError unused105) {
                }
                try {
                    iArr[ExtraResourcePath.REDEMPTION_LOCATION.ordinal()] = 106;
                } catch (NoSuchFieldError unused106) {
                }
                try {
                    iArr[ExtraResourcePath.REDEMPTION_LOCATION_JA.ordinal()] = 107;
                } catch (NoSuchFieldError unused107) {
                }
                try {
                    iArr[ExtraResourcePath.REDEMPTION_LOCATION_KO.ordinal()] = 108;
                } catch (NoSuchFieldError unused108) {
                }
                try {
                    iArr[ExtraResourcePath.REDEMPTION_LOCATION_CN.ordinal()] = 109;
                } catch (NoSuchFieldError unused109) {
                }
                try {
                    iArr[ExtraResourcePath.REDEMPTION_LOCATION_HK.ordinal()] = 110;
                } catch (NoSuchFieldError unused110) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final int getRawResourceID(ExtraResourcePath resourcePath) throws NoWhenBranchMatchedException {
            switch (WhenMappings.$EnumSwitchMapping$0[resourcePath.ordinal()]) {
                case 1:
                    return R.raw._webc_store_property_ui_a9_a9_store_property_;
                case 2:
                    return R.raw._webc_store_property_ui_a9_a9_store_property_ja;
                case 3:
                    return R.raw._webc_store_property_ui_a9_a9_store_property_ko;
                case 4:
                    return R.raw._webc_store_property_ui_a9_a9_store_property_zh_cn;
                case 5:
                    return R.raw._webc_store_property_ui_a9_a9_store_property_zh_hk;
                case 6:
                    return R.raw._webc_store_property_ui_dpa_dpa_store_property_;
                case 7:
                    return R.raw._webc_store_property_ui_dpa_dpa_store_property_ja;
                case 8:
                    return R.raw._webc_store_property_ui_dpa_dpa_store_property_ko;
                case 9:
                    return R.raw._webc_store_property_ui_dpa_dpa_store_property_zh_cn;
                case 10:
                    return R.raw._webc_store_property_ui_dpa_dpa_store_property_zh_hk;
                case 11:
                    return R.raw._webc_store_property_ui_gci_gci_store_property_;
                case 12:
                    return R.raw._webc_store_property_ui_gci_gci_store_property_ja;
                case 13:
                    return R.raw._webc_store_property_ui_gci_gci_store_property_ko;
                case 14:
                    return R.raw._webc_store_property_ui_gci_gci_store_property_zh_cn;
                case 15:
                    return R.raw._webc_store_property_ui_gci_gci_store_property_zh_hk;
                case 16:
                    return R.raw._webc_store_property_ui_jsr_jsr_store_property_;
                case 17:
                    return R.raw._webc_store_property_ui_jsr_jsr_store_property_ja;
                case 18:
                    return R.raw._webc_store_property_ui_jsr_jsr_store_property_ko;
                case 19:
                    return R.raw._webc_store_property_ui_jsr_jsr_store_property_zh_cn;
                case 20:
                    return R.raw._webc_store_property_ui_jsr_jsr_store_property_zh_hk;
                case 21:
                    return R.raw._webc_store_property_ui_lns_lns_store_property_;
                case 22:
                    return R.raw._webc_store_property_ui_lns_lns_store_property_ja;
                case 23:
                    return R.raw._webc_store_property_ui_lns_lns_store_property_ko;
                case 24:
                    return R.raw._webc_store_property_ui_lns_lns_store_property_zh_cn;
                case 25:
                    return R.raw._webc_store_property_ui_lns_lns_store_property_zh_hk;
                case 26:
                    return R.raw._webc_store_property_ui_md_md_store_property_;
                case 27:
                    return R.raw._webc_store_property_ui_md_md_store_property_ja;
                case 28:
                    return R.raw._webc_store_property_ui_md_md_store_property_ko;
                case 29:
                    return R.raw._webc_store_property_ui_md_md_store_property_zh_cn;
                case 30:
                    return R.raw._webc_store_property_ui_md_md_store_property_zh_hk;
                case C4Constants.LiteCoreError.DELTA_BASE_UNKNOWN /* 31 */:
                    return R.raw._webc_store_property_ui_mobile_order_general_property_;
                case 32:
                    return R.raw._webc_store_property_ui_mobile_order_general_property_ja;
                case C4Constants.LiteCoreError.UNUSED /* 33 */:
                    return R.raw._webc_store_property_ui_mobile_order_general_property_ko;
                case 34:
                    return R.raw._webc_store_property_ui_mobile_order_general_property_zh_cn;
                case 35:
                    return R.raw._webc_store_property_ui_mobile_order_general_property_zh_hk;
                case 36:
                    return R.raw._webc_store_property_ui_sd_sd_store_property_;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    return R.raw._webc_store_property_ui_sd_sd_store_property_ja;
                case 38:
                    return R.raw._webc_store_property_ui_sd_sd_store_property_ko;
                case 39:
                    return R.raw._webc_store_property_ui_sd_sd_store_property_zh_cn;
                case 40:
                    return R.raw._webc_store_property_ui_sd_sd_store_property_zh_hk;
                case 41:
                    return R.raw._webc_store_property_ui_wt_wt_store_property_;
                case 42:
                    return R.raw._webc_store_property_ui_wt_wt_store_property_ja;
                case 43:
                    return R.raw._webc_store_property_ui_wt_wt_store_property_ko;
                case 44:
                    return R.raw._webc_store_property_ui_wt_wt_store_property_zh_cn;
                case 45:
                    return R.raw._webc_store_property_ui_wt_wt_store_property_zh_hk;
                case 46:
                    return R.raw._property_hkdlapp_translations_general_property_;
                case 47:
                    return R.raw._property_hkdlapp_translations_general_property_ja;
                case C4Constants.EnumeratorFlags.DEFAULT /* 48 */:
                    return R.raw._property_hkdlapp_translations_general_property_ko;
                case 49:
                    return R.raw._property_hkdlapp_translations_general_property_zh_cn;
                case 50:
                    return R.raw._property_hkdlapp_translations_general_property_zh_hk;
                case 51:
                    return R.raw._property_ui_common_checkout_property_;
                case 52:
                    return R.raw._property_ui_common_checkout_property_ja;
                case 53:
                    return R.raw._property_ui_common_checkout_property_ko;
                case 54:
                    return R.raw._property_ui_common_checkout_property_zh_cn;
                case 55:
                    return R.raw._property_ui_common_checkout_property_zh_hk;
                case 56:
                    return R.raw._property_ui_common_common_property_;
                case 57:
                    return R.raw._property_ui_common_common_property_ja;
                case 58:
                    return R.raw._property_ui_common_common_property_ko;
                case 59:
                    return R.raw._property_ui_common_common_property_zh_cn;
                case 60:
                    return R.raw._property_ui_common_common_property_zh_hk;
                case 61:
                    return R.raw._property_ui_common_detail_property_;
                case 62:
                    return R.raw._property_ui_common_detail_property_ja;
                case 63:
                    return R.raw._property_ui_common_detail_property_ko;
                case 64:
                    return R.raw._property_ui_common_detail_property_zh_cn;
                case 65:
                    return R.raw._property_ui_common_detail_property_zh_hk;
                case 66:
                    return R.raw._property_ui_common_listing_property_;
                case 67:
                    return R.raw._property_ui_common_listing_property_ja;
                case 68:
                    return R.raw._property_ui_common_listing_property_ko;
                case 69:
                    return R.raw._property_ui_common_listing_property_zh_cn;
                case 70:
                    return R.raw._property_ui_common_listing_property_zh_hk;
                case 71:
                    return R.raw._property_ui_common_profile_orders_property_;
                case 72:
                    return R.raw._property_ui_common_profile_orders_property_ja;
                case 73:
                    return R.raw._property_ui_common_profile_orders_property_ko;
                case 74:
                    return R.raw._property_ui_common_profile_orders_property_zh_cn;
                case 75:
                    return R.raw._property_ui_common_profile_orders_property_zh_hk;
                case 76:
                    return R.raw._property_ui_common_submitted_property_;
                case 77:
                    return R.raw._property_ui_common_submitted_property_ja;
                case 78:
                    return R.raw._property_ui_common_submitted_property_ko;
                case 79:
                    return R.raw._property_ui_common_submitted_property_zh_cn;
                case 80:
                    return R.raw._property_ui_common_submitted_property_zh_hk;
                case 81:
                    return R.raw._property_ui_common_tnc_property_;
                case 82:
                    return R.raw._property_ui_common_tnc_property_ja;
                case 83:
                    return R.raw._property_ui_common_tnc_property_ko;
                case 84:
                    return R.raw._property_ui_common_tnc_property_zh_cn;
                case 85:
                    return R.raw._property_ui_common_tnc_property_zh_hk;
                case 86:
                    return R.raw._property_ui_common_voucher_property_;
                case 87:
                    return R.raw._property_ui_common_voucher_property_ja;
                case 88:
                    return R.raw._property_ui_common_voucher_property_ko;
                case 89:
                    return R.raw._property_ui_common_voucher_property_zh_cn;
                case 90:
                    return R.raw._property_ui_common_voucher_property_zh_hk;
                case 91:
                    return R.raw._property_payment_checkout_property_;
                case 92:
                    return R.raw._property_payment_checkout_property_ja;
                case 93:
                    return R.raw._property_payment_checkout_property_ko;
                case 94:
                    return R.raw._property_payment_checkout_property_zh_cn;
                case 95:
                    return R.raw._property_payment_checkout_property_zh_hk;
                case 96:
                    return R.raw._property_entitlement_type_property_;
                case 97:
                    return R.raw._property_entitlement_type_property_ja;
                case 98:
                    return R.raw._property_entitlement_type_property_ko;
                case 99:
                    return R.raw._property_entitlement_type_property_zh_cn;
                case 100:
                    return R.raw._property_entitlement_type_property_zh_hk;
                case C4Constants.HttpError.SWITCH_PROTOCOL /* 101 */:
                    return R.raw._property_ui_response_error_property_;
                case 102:
                    return R.raw._property_ui_response_error_property_ja;
                case 103:
                    return R.raw._property_ui_response_error_property_ko;
                case 104:
                    return R.raw._property_ui_response_error_property_zh_cn;
                case 105:
                    return R.raw._property_ui_response_error_property_zh_hk;
                case 106:
                    return R.raw._property_redemption_location_fnb_property_;
                case 107:
                    return R.raw._property_redemption_location_fnb_property_ja;
                case 108:
                    return R.raw._property_redemption_location_fnb_property_ko;
                case 109:
                    return R.raw._property_redemption_location_fnb_property_zh_cn;
                case 110:
                    return R.raw._property_redemption_location_fnb_property_zh_hk;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final String getAllResourceID() {
            ExtraResourcePath[] extraResourcePathArrValues = ExtraResourcePath.values();
            ArrayList arrayList = new ArrayList(extraResourcePathArrValues.length);
            for (ExtraResourcePath extraResourcePath : extraResourcePathArrValues) {
                arrayList.add(Integer.valueOf(ExtraResourcePath.INSTANCE.getRawResourceID(extraResourcePath)));
            }
            return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public final String localFileStoragePath(ExtraResourcePath resourcePath) {
            Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
            switch (WhenMappings.$EnumSwitchMapping$0[resourcePath.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case C4Constants.LiteCoreError.DELTA_BASE_UNKNOWN /* 31 */:
                case 32:
                case C4Constants.LiteCoreError.UNUSED /* 33 */:
                case 34:
                case 35:
                case 36:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                    return "_webc_store" + resourcePath.getPath();
                default:
                    return resourcePath.getPath();
            }
        }

        private Companion() {
        }
    }

    ExtraResourcePath(String str) {
        this.path = str;
    }

    public static EnumEntries<ExtraResourcePath> getEntries() {
        return $ENTRIES;
    }

    public final String getPath() {
        return this.path;
    }
}
