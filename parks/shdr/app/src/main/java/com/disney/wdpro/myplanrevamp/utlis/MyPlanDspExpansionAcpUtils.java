package com.disney.wdpro.myplanrevamp.utlis;

import com.disney.wdpro.support.acp.ACPUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\tB\u001d\b\u0004\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDspExpansionAcpUtils;", "", "map", "", "", "<init>", "(Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "DSPCancelListCopy", "Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDspExpansionAcpUtils$DSPCancelListCopy;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MyPlanDspExpansionAcpUtils {
    private final Map<String, String> map;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDspExpansionAcpUtils$DSPCancelListCopy;", "Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "title", "getTitle", "confirmButton", "getConfirmButton", "successDialogTitle", "getSuccessDialogTitle", "successDialogMessage", "getSuccessDialogMessage", "successDialogActiveButton", "getSuccessDialogActiveButton", "successDialogInactiveButton", "getSuccessDialogInactiveButton", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DSPCancelListCopy extends MyPlanDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public DSPCancelListCopy(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getConfirmButton() {
            String str = getMap().get("sbp.cancel.confirmButton");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("sbp.cancel.pageName");
            return str == null ? "" : str;
        }

        public final String getSuccessDialogActiveButton() {
            String str = getMap().get("sbp.cancel.successDialog.activeButton");
            return str == null ? "" : str;
        }

        public final String getSuccessDialogInactiveButton() {
            String str = getMap().get("sbp.cancel.successDialog.inactiveButton");
            return str == null ? "" : str;
        }

        public final String getSuccessDialogMessage() {
            String str = getMap().get("sbp.cancel.successDialog.message");
            return str == null ? "" : str;
        }

        public final String getSuccessDialogTitle() {
            String str = getMap().get("sbp.cancel.successDialog.title");
            return str == null ? "" : str;
        }

        public final String getTitle() {
            String str = getMap().get("sbp.cancel.title");
            return str == null ? "" : str;
        }
    }

    private MyPlanDspExpansionAcpUtils(Map<String, String> map) {
        this.map = map;
    }

    public /* synthetic */ MyPlanDspExpansionAcpUtils(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    protected final Map<String, String> getMap() {
        return this.map;
    }
}
