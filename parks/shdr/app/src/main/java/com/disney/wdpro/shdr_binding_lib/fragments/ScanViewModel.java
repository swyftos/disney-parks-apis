package com.disney.wdpro.shdr_binding_lib.fragments;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.shdr_binding_lib.util.ScanUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FeatureValue;
import com.disney.wdpro.support.acp.model.FormattingPattern;
import com.disney.wdpro.support.acp.model.PatternValue;
import com.disney.wdpro.support.acp.model.ScanFeatureData;
import com.disney.wdpro.support.acp.model.ScanFeatureType;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u0019J\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\rJ\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanViewModel;", "Landroidx/lifecycle/ViewModel;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "maxCountOfScan", "", "getMaxCountOfScan", "()I", "setMaxCountOfScan", "(I)V", "entryPoint", "", "getEntryPoint", "()Ljava/lang/String;", "setEntryPoint", "(Ljava/lang/String;)V", "featureValue", "Lcom/disney/wdpro/support/acp/model/FeatureValue;", "getFeatureValue", "()Lcom/disney/wdpro/support/acp/model/FeatureValue;", "setFeatureValue", "(Lcom/disney/wdpro/support/acp/model/FeatureValue;)V", "init", "", ScanFragment.KEY_FEATURE, "isMultiScanMode", "", "setFormattingPatternForFeatureValue", "getScanResultWithType", "Lkotlin/Pair;", "Lcom/disney/wdpro/shdr_binding_lib/util/ScanUtil$ScanResultType;", "scanResult", "isVidAvailable", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ScanViewModel extends ViewModel {
    private final ACPUtils acpUtils;
    private String entryPoint;
    private FeatureValue featureValue;
    private int maxCountOfScan;

    @Inject
    public ScanViewModel(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        this.maxCountOfScan = 1;
        this.entryPoint = "";
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final FeatureValue getFeatureValue() {
        return this.featureValue;
    }

    public final FeatureValue getFeatureValue(String feature) {
        ScanFeatureData scanFeatureData;
        Object next;
        FeatureValue value;
        FeatureValue value2;
        Object next2;
        FeatureValue value3;
        Intrinsics.checkNotNullParameter(feature, "feature");
        List<ScanFeatureData> scanFeatureData2 = this.acpUtils.getScanFeatureData();
        if (scanFeatureData2 != null) {
            Iterator<T> it = scanFeatureData2.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                value3 = ((ScanFeatureData) next2).getValue();
            } while (!Intrinsics.areEqual(value3 != null ? value3.getName() : null, feature));
            scanFeatureData = (ScanFeatureData) next2;
        } else {
            scanFeatureData = null;
        }
        if (scanFeatureData != null && (value2 = scanFeatureData.getValue()) != null) {
            return value2;
        }
        List<ScanFeatureData> scanFeatureData3 = this.acpUtils.getScanFeatureData();
        if (scanFeatureData3 != null) {
            Iterator<T> it2 = scanFeatureData3.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                value = ((ScanFeatureData) next).getValue();
            } while (!Intrinsics.areEqual(value != null ? value.getName() : null, ScanFeatureType.SINGLE.getType()));
            ScanFeatureData scanFeatureData4 = (ScanFeatureData) next;
            if (scanFeatureData4 != null) {
                return scanFeatureData4.getValue();
            }
        }
        return null;
    }

    public final int getMaxCountOfScan() {
        return this.maxCountOfScan;
    }

    public final Pair getScanResultWithType(String scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (StringsKt.contains((CharSequence) scanResult, (CharSequence) ScanUtil.schemaSuffix, true)) {
            String strExtractVidFromUrl = ScanUtil.INSTANCE.extractVidFromUrl(scanResult);
            if (isVidAvailable(strExtractVidFromUrl)) {
                return TuplesKt.to(strExtractVidFromUrl, ScanUtil.ScanResultType.VALID_VID);
            }
        }
        if (StringsKt.startsWith(scanResult, ScanUtil.schemaPrefix, true)) {
            return TuplesKt.to(scanResult, ScanUtil.ScanResultType.HTTP_URL);
        }
        return isVidAvailable(scanResult) ? TuplesKt.to(scanResult, ScanUtil.ScanResultType.VALID_VID) : TuplesKt.to(scanResult, ScanUtil.ScanResultType.OTHER);
    }

    public final void init(String entryPoint, int maxCountOfScan, String feature) {
        Integer maxScanNumber;
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(feature, "feature");
        ScanUtil scanUtil = ScanUtil.INSTANCE;
        scanUtil.setShareFeatureValue(null);
        int iIntValue = 1;
        if (feature.length() > 0) {
            FeatureValue featureValue = getFeatureValue(feature);
            if (featureValue == null) {
                return;
            } else {
                this.featureValue = featureValue;
            }
        } else if (maxCountOfScan > 1) {
            FeatureValue featureValue2 = getFeatureValue(ScanFeatureType.MULTIPLE.getType());
            if (featureValue2 == null) {
                return;
            }
            this.featureValue = featureValue2;
            featureValue2.setMaxScanNumber(Integer.valueOf(maxCountOfScan));
        } else {
            FeatureValue featureValue3 = getFeatureValue(ScanFeatureType.SINGLE.getType());
            if (featureValue3 == null) {
                return;
            } else {
                this.featureValue = featureValue3;
            }
        }
        scanUtil.setShareFeatureValue(this.featureValue);
        setFormattingPatternForFeatureValue();
        this.entryPoint = entryPoint;
        FeatureValue featureValue4 = this.featureValue;
        if (featureValue4 != null && (maxScanNumber = featureValue4.getMaxScanNumber()) != null) {
            iIntValue = maxScanNumber.intValue();
        }
        this.maxCountOfScan = iIntValue;
    }

    public final boolean isMultiScanMode() {
        return this.maxCountOfScan > 1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    public final boolean isVidAvailable(String vid) {
        String vidExtractorReg;
        Intrinsics.checkNotNullParameter(vid, "vid");
        FeatureValue featureValue = this.featureValue;
        if (featureValue == null || (vidExtractorReg = featureValue.getVidExtractorReg()) == null) {
            vidExtractorReg = ScanUtil.paramsRegex;
        } else {
            if (StringsKt.isBlank(vidExtractorReg)) {
                vidExtractorReg = null;
            }
            if (vidExtractorReg == null) {
                vidExtractorReg = ScanUtil.paramsRegex;
            }
        }
        return new Regex(vidExtractorReg).matches(vid);
    }

    public final void setEntryPoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entryPoint = str;
    }

    public final void setFeatureValue(FeatureValue featureValue) {
        this.featureValue = featureValue;
    }

    public final void setFormattingPatternForFeatureValue() {
        FormattingPattern formattingPattern;
        FeatureValue featureValue = this.featureValue;
        if (!(featureValue != null ? Intrinsics.areEqual(featureValue.getUsingCustomFormatPattern(), Boolean.FALSE) : false)) {
            FeatureValue featureValue2 = this.featureValue;
            List<PatternValue> pattern = null;
            if ((featureValue2 != null ? featureValue2.getFormattingPattern() : null) != null) {
                FeatureValue featureValue3 = this.featureValue;
                if (featureValue3 != null && (formattingPattern = featureValue3.getFormattingPattern()) != null) {
                    pattern = formattingPattern.getPattern();
                }
                List<PatternValue> list = pattern;
                if (!(list == null || list.isEmpty())) {
                    return;
                }
            }
        }
        FeatureValue featureValue4 = this.featureValue;
        if (featureValue4 != null) {
            featureValue4.setFormattingPattern(this.acpUtils.getFormattingPattern());
        }
    }

    public final void setMaxCountOfScan(int i) {
        this.maxCountOfScan = i;
    }
}
