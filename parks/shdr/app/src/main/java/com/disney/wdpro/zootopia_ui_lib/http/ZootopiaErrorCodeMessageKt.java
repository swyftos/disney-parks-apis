package com.disney.wdpro.zootopia_ui_lib.http;

import android.content.Context;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0002*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\t\u001a\u00020\u0002*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"getErrorCodeType", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "getErrorMessage", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCode;", "getResourceString", "", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaErrorCodeMessageKt {
    public static final ZootopiaApiErrorCodeStyle getErrorCodeType(String str, Context context, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        ZootopiaApiErrorCode zootopiaApiErrorCode = ZootopiaApiErrorCode.INVALIDTICKET;
        if (Intrinsics.areEqual(str, zootopiaApiErrorCode.getCode())) {
            return new ZootopiaApiErrorCodeStyle.InvalidTicket(getResourceString(zootopiaApiErrorCode.getDefaultErrorHintId(), context), acpUtils);
        }
        ZootopiaApiErrorCode zootopiaApiErrorCode2 = ZootopiaApiErrorCode.NONPARKENTRY;
        if (Intrinsics.areEqual(str, zootopiaApiErrorCode2.getCode())) {
            return new ZootopiaApiErrorCodeStyle.NonParkEntry(getErrorMessage(zootopiaApiErrorCode2, context), acpUtils);
        }
        ZootopiaApiErrorCode zootopiaApiErrorCode3 = ZootopiaApiErrorCode.TICKETALREADYUSED;
        if (Intrinsics.areEqual(str, zootopiaApiErrorCode3.getCode())) {
            return new ZootopiaApiErrorCodeStyle.TicketAlreadyUsed(getErrorMessage(zootopiaApiErrorCode3, context), acpUtils);
        }
        ZootopiaApiErrorCode zootopiaApiErrorCode4 = ZootopiaApiErrorCode.ZIDNOTFOUND;
        if (Intrinsics.areEqual(str, zootopiaApiErrorCode4.getCode())) {
            return new ZootopiaApiErrorCodeStyle.ZidNotFound(getErrorMessage(zootopiaApiErrorCode4, context), acpUtils);
        }
        ZootopiaApiErrorCode zootopiaApiErrorCode5 = ZootopiaApiErrorCode.ZIDHASACTIVATED;
        if (Intrinsics.areEqual(str, zootopiaApiErrorCode5.getCode())) {
            return new ZootopiaApiErrorCodeStyle.ZidHasActivated(getErrorMessage(zootopiaApiErrorCode5, context), acpUtils);
        }
        return null;
    }

    public static final String getErrorMessage(ZootopiaApiErrorCode zootopiaApiErrorCode, Context context) {
        Intrinsics.checkNotNullParameter(zootopiaApiErrorCode, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return getResourceString(zootopiaApiErrorCode.getDefaultErrorHintId(), context);
    }

    public static final String getResourceString(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getResources().getString(i);
        } catch (Exception unused) {
            return "";
        }
    }
}
