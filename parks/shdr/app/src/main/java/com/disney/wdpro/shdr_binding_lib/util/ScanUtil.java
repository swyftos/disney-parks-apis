package com.disney.wdpro.shdr_binding_lib.util;

import com.disney.wdpro.support.acp.model.FeatureValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tJ\b\u0010\r\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/util/ScanUtil;", "", "<init>", "()V", "schemaPrefix", "", "schemaSuffix", "paramsRegex", "shareFeatureValue", "Lcom/disney/wdpro/support/acp/model/FeatureValue;", "setShareFeatureValue", "", "featureValue", "getShareFeatureValue", "getVid", "vidSource", "extractVidFromUrl", "url", "ScanResultType", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScanUtil {
    public static final ScanUtil INSTANCE = new ScanUtil();
    public static final String paramsRegex = ".+";
    public static final String schemaPrefix = "HTTPS://";
    public static final String schemaSuffix = "VID=";
    private static FeatureValue shareFeatureValue;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/util/ScanUtil$ScanResultType;", "", "<init>", "(Ljava/lang/String;I)V", "VALID_VID", "HTTP_URL", "OTHER", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ScanResultType {
        VALID_VID,
        HTTP_URL,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    private ScanUtil() {
    }

    public final String extractVidFromUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, schemaSuffix, 0, true, 2, (Object) null);
        if (iIndexOf$default == -1) {
            return "";
        }
        int i = iIndexOf$default + 4;
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) url, '&', i, false, 4, (Object) null));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        String strSubstring = url.substring(i, numValueOf != null ? numValueOf.intValue() : url.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final FeatureValue getShareFeatureValue() {
        return shareFeatureValue;
    }

    public final String getVid(String vidSource) {
        Intrinsics.checkNotNullParameter(vidSource, "vidSource");
        return StringsKt.contains((CharSequence) vidSource, (CharSequence) schemaSuffix, true) ? extractVidFromUrl(vidSource) : vidSource;
    }

    public final void setShareFeatureValue(FeatureValue featureValue) {
        shareFeatureValue = featureValue;
    }
}
