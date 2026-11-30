package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.google.gson.Gson;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\b\u001a%\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f¢\u0006\u0002\u0010\r\u001a\u000e\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001\u001a \u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u0001¨\u0006\u0012"}, d2 = {"toFormattedString", "", "Ljava/util/Date;", "context", "Landroid/content/Context;", "time", "Lcom/disney/wdpro/commons/Time;", "toJson", "", "toObj", "J", "c", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "getVidSuffix", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "getDspDisplayName", "guestName", "dlr-fastpass-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SHDRDSPExtensUtilsKt {
    public static final String getDspDisplayName(Context context, String str, String vid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vid, "vid");
        if (str == null) {
            str = null;
        } else if (str.length() == 0) {
            str = context.getString(R.string.dlr_fp_default_name);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        return str + " " + getVidSuffix(vid);
    }

    public static final String getVidSuffix(String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        int length = vid.length();
        if (length < 4) {
            return "";
        }
        String strSubstring = vid.substring(length - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String toFormattedString(Date date, Context context, Time time) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        String date12or24Hour = DateTimeUtil.formatDate12or24Hour(context, time, date);
        Intrinsics.checkNotNullExpressionValue(date12or24Hour, "formatDate12or24Hour(...)");
        return date12or24Hour;
    }

    public static final String toJson(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String json = new Gson().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final <J> J toObj(String str, Class<J> c) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        return (J) new Gson().fromJson(str, (Class) c);
    }
}
