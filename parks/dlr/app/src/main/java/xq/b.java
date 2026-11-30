package xq;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f*\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0011j\b\u0012\u0004\u0012\u00020\u0002`\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lxq/b;", "Ltq/b;", "Lxq/a;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lxq/d;", "configurationDAO", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "rawConfiguration", "a", "(Lxq/d;)Lxq/a;", "Lxq/d$c;", StringUtils.EMPTY, StringUtils.EMPTY, "Lxq/a$b;", "b", "(Lxq/d$c;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements tq.b<HawkeyeConfiguration> {
    private static final int DEFAULT_TOKEN_TTL = 86400;

    @NotNull
    private final MagicAccessDynamicData<HawkeyeRawConfigurationDocument> configurationDAO;

    public b(@NotNull MagicAccessDynamicData<HawkeyeRawConfigurationDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "configurationDAO");
        this.configurationDAO = magicAccessDynamicData;
    }

    private final HawkeyeConfiguration a(HawkeyeRawConfigurationDocument rawConfiguration) {
        Map<String, HawkeyeConfiguration.b> mapEmptyMap;
        Boolean isFeatureEnabled = rawConfiguration.getIsFeatureEnabled();
        boolean zBooleanValue = isFeatureEnabled != null ? isFeatureEnabled.booleanValue() : false;
        String minEnabledAppVersion = rawConfiguration.getMinEnabledAppVersion();
        if (minEnabledAppVersion == null) {
            minEnabledAppVersion = "7.8";
        }
        HawkeyeRawConfigurationDocument.ProductTypeConfig productTypes = rawConfiguration.getProductTypes();
        if (productTypes == null || (mapEmptyMap = b(productTypes)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new HawkeyeConfiguration(zBooleanValue, minEnabledAppVersion, mapEmptyMap);
    }

    private final Map<String, HawkeyeConfiguration.b> b(HawkeyeRawConfigurationDocument.ProductTypeConfig productTypeConfig) {
        HawkeyeRawConfigurationDocument.b.RawTokenFetchConfig tokenFetchingConfig;
        HawkeyeRawConfigurationDocument.b.RawTokenFetchConfig tokenFetchingConfig2;
        HawkeyeRawConfigurationDocument.b.RawTokenFetchConfig tokenFetchingConfig3;
        List<String> listA;
        List<String> listA2;
        List<String> listA3;
        List<String> listA4;
        List<String> listA5;
        List<String> listA6;
        List<String> listA7;
        List<String> listA8;
        List<String> listA9;
        List<String> listA10;
        List<String> listA11;
        List<String> listA12;
        List<String> listA13;
        List<String> listA14;
        List<String> listA15;
        List<String> listA16;
        HawkeyeRawConfigurationDocument.C0132d magicBand = productTypeConfig.getMagicBand();
        boolean zContains = (magicBand == null || (listA16 = magicBand.a()) == null) ? false : listA16.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.REPORT_LOST.getValue());
        HawkeyeRawConfigurationDocument.C0132d magicBand2 = productTypeConfig.getMagicBand();
        boolean zContains2 = (magicBand2 == null || (listA15 = magicBand2.a()) == null) ? false : listA15.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.DEACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d magicBand3 = productTypeConfig.getMagicBand();
        boolean zContains3 = (magicBand3 == null || (listA14 = magicBand3.a()) == null) ? false : listA14.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.ACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d magicBand4 = productTypeConfig.getMagicBand();
        HawkeyeConfiguration.b.SimpleMedia simpleMedia = new HawkeyeConfiguration.b.SimpleMedia(zContains, zContains2, zContains3, (magicBand4 == null || (listA13 = magicBand4.a()) == null) ? false : listA13.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.FOUND.getValue()));
        HawkeyeRawConfigurationDocument.C0132d admissionCards = productTypeConfig.getAdmissionCards();
        boolean zContains4 = (admissionCards == null || (listA12 = admissionCards.a()) == null) ? false : listA12.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.REPORT_LOST.getValue());
        HawkeyeRawConfigurationDocument.C0132d admissionCards2 = productTypeConfig.getAdmissionCards();
        boolean zContains5 = (admissionCards2 == null || (listA11 = admissionCards2.a()) == null) ? false : listA11.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.DEACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d admissionCards3 = productTypeConfig.getAdmissionCards();
        boolean zContains6 = (admissionCards3 == null || (listA10 = admissionCards3.a()) == null) ? false : listA10.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.ACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d admissionCards4 = productTypeConfig.getAdmissionCards();
        HawkeyeConfiguration.b.SimpleMedia simpleMedia2 = new HawkeyeConfiguration.b.SimpleMedia(zContains4, zContains5, zContains6, (admissionCards4 == null || (listA9 = admissionCards4.a()) == null) ? false : listA9.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.FOUND.getValue()));
        HawkeyeRawConfigurationDocument.C0132d mainEntrancePass = productTypeConfig.getMainEntrancePass();
        boolean zContains7 = (mainEntrancePass == null || (listA8 = mainEntrancePass.a()) == null) ? false : listA8.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.REPORT_LOST.getValue());
        HawkeyeRawConfigurationDocument.C0132d mainEntrancePass2 = productTypeConfig.getMainEntrancePass();
        boolean zContains8 = (mainEntrancePass2 == null || (listA7 = mainEntrancePass2.a()) == null) ? false : listA7.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.DEACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d mainEntrancePass3 = productTypeConfig.getMainEntrancePass();
        boolean zContains9 = (mainEntrancePass3 == null || (listA6 = mainEntrancePass3.a()) == null) ? false : listA6.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.ACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.C0132d mainEntrancePass4 = productTypeConfig.getMainEntrancePass();
        HawkeyeConfiguration.b.SimpleMedia simpleMedia3 = new HawkeyeConfiguration.b.SimpleMedia(zContains7, zContains8, zContains9, (mainEntrancePass4 == null || (listA5 = mainEntrancePass4.a()) == null) ? false : listA5.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.FOUND.getValue()));
        HawkeyeRawConfigurationDocument.b magicBandPlus = productTypeConfig.getMagicBandPlus();
        boolean zContains10 = (magicBandPlus == null || (listA4 = magicBandPlus.a()) == null) ? false : listA4.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.REPORT_LOST.getValue());
        HawkeyeRawConfigurationDocument.b magicBandPlus2 = productTypeConfig.getMagicBandPlus();
        boolean zContains11 = (magicBandPlus2 == null || (listA3 = magicBandPlus2.a()) == null) ? false : listA3.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.DEACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.b magicBandPlus3 = productTypeConfig.getMagicBandPlus();
        boolean zContains12 = (magicBandPlus3 == null || (listA2 = magicBandPlus3.a()) == null) ? false : listA2.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.ACTIVATE.getValue());
        HawkeyeRawConfigurationDocument.b magicBandPlus4 = productTypeConfig.getMagicBandPlus();
        boolean zContains13 = (magicBandPlus4 == null || (listA = magicBandPlus4.a()) == null) ? false : listA.contains(HawkeyeRawConfigurationDocument.Companion.EnumC0131a.FOUND.getValue());
        HawkeyeRawConfigurationDocument.b magicBandPlus5 = productTypeConfig.getMagicBandPlus();
        int bandConnectionTimeoutInSeconds = magicBandPlus5 != null ? magicBandPlus5.getBandConnectionTimeoutInSeconds() : 30;
        HawkeyeRawConfigurationDocument.b magicBandPlus6 = productTypeConfig.getMagicBandPlus();
        int bandConnectionTimeoutInSecondsAfterUpdate = magicBandPlus6 != null ? magicBandPlus6.getBandConnectionTimeoutInSecondsAfterUpdate() : 90;
        HawkeyeRawConfigurationDocument.b magicBandPlus7 = productTypeConfig.getMagicBandPlus();
        int lowBatteryLevelThreshold = magicBandPlus7 != null ? magicBandPlus7.getLowBatteryLevelThreshold() : 75;
        HawkeyeRawConfigurationDocument.b magicBandPlus8 = productTypeConfig.getMagicBandPlus();
        boolean enabled = (magicBandPlus8 == null || (tokenFetchingConfig3 = magicBandPlus8.getTokenFetchingConfig()) == null) ? false : tokenFetchingConfig3.getEnabled();
        HawkeyeRawConfigurationDocument.b magicBandPlus9 = productTypeConfig.getMagicBandPlus();
        int tokensTTLInSeconds = DEFAULT_TOKEN_TTL;
        int fetchIntervalInSeconds = (magicBandPlus9 == null || (tokenFetchingConfig2 = magicBandPlus9.getTokenFetchingConfig()) == null) ? DEFAULT_TOKEN_TTL : tokenFetchingConfig2.getFetchIntervalInSeconds();
        HawkeyeRawConfigurationDocument.b magicBandPlus10 = productTypeConfig.getMagicBandPlus();
        if (magicBandPlus10 != null && (tokenFetchingConfig = magicBandPlus10.getTokenFetchingConfig()) != null) {
            tokensTTLInSeconds = tokenFetchingConfig.getTokensTTLInSeconds();
        }
        HawkeyeConfiguration.b.MagicBandPlus.TokenFetchConfig tokenFetchConfig = new HawkeyeConfiguration.b.MagicBandPlus.TokenFetchConfig(enabled, fetchIntervalInSeconds, tokensTTLInSeconds);
        HawkeyeRawConfigurationDocument.b magicBandPlus11 = productTypeConfig.getMagicBandPlus();
        boolean isReassignAllowed = magicBandPlus11 != null ? magicBandPlus11.getIsReassignAllowed() : false;
        HawkeyeRawConfigurationDocument.b magicBandPlus12 = productTypeConfig.getMagicBandPlus();
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("MAGICBAND", simpleMedia), TuplesKt.to("ADMISSION_CARD", simpleMedia2), TuplesKt.to("MAIN_ENTRANCE_PASS", simpleMedia3), TuplesKt.to("MAGICBAND_PLUS", new HawkeyeConfiguration.b.MagicBandPlus(zContains10, zContains11, zContains12, zContains13, bandConnectionTimeoutInSeconds, bandConnectionTimeoutInSecondsAfterUpdate, lowBatteryLevelThreshold, tokenFetchConfig, isReassignAllowed, magicBandPlus12 != null ? magicBandPlus12.getIsPhotoPassPopupEnabled() : false))});
    }

    @Override // tq.b
    @NotNull
    public Result<HawkeyeConfiguration> getContent() {
        this.configurationDAO.refreshDocument();
        HawkeyeRawConfigurationDocument hawkeyeRawConfigurationDocument = (HawkeyeRawConfigurationDocument) this.configurationDAO.getDocument();
        return hawkeyeRawConfigurationDocument == null ? new Result.Failure(new MagicAccessDocumentNotFoundException(this.configurationDAO.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null)) : new Result.Success(a(hawkeyeRawConfigurationDocument));
    }
}
