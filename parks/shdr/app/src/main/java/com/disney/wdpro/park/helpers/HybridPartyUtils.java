package com.disney.wdpro.park.helpers;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/park/helpers/HybridPartyUtils;", "", "<init>", "()V", "DATE_FORMAT_NORMAL", "", "COMMERCE_PARTY_URL", "getCurrentDate", "PartyTypeEnum", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridPartyUtils {
    public static final String COMMERCE_PARTY_URL = "/commerce/party";
    private static final String DATE_FORMAT_NORMAL = "yyyy-MM-dd";
    public static final HybridPartyUtils INSTANCE = new HybridPartyUtils();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/helpers/HybridPartyUtils$PartyTypeEnum;", "Ljava/io/Serializable;", "", "suffix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSuffix", "()Ljava/lang/String;", "PARTY_MANAGE", "PARTY_MANAGE_FROM_PLAN", MyPlanConstants.SMED, MyPlanConstants.DSP, "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum PartyTypeEnum implements Serializable {
        PARTY_MANAGE(""),
        PARTY_MANAGE_FROM_PLAN("?source_from=plan.create_party"),
        SMED("?module=SMED"),
        DSP("?module=DSP");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String suffix;

        PartyTypeEnum(String str) {
            this.suffix = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getSuffix() {
            return this.suffix;
        }
    }

    private HybridPartyUtils() {
    }

    public final String getCurrentDate() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
