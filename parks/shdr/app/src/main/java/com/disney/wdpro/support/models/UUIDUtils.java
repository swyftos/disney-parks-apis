package com.disney.wdpro.support.models;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/models/UUIDUtils;", "", "<init>", "()V", "uuid", "", "getUuid", "()Ljava/lang/String;", "chars", "", "getChars", "()[Ljava/lang/String;", "setChars", "([Ljava/lang/String;)V", "[Ljava/lang/String;", SessionDescription.ATTR_LENGTH, "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UUIDUtils {
    public static final UUIDUtils INSTANCE = new UUIDUtils();
    private static String[] chars = {"a", "b", "c", "d", "e", "f", UIProperty.g, "h", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "j", "k", CmcdData.Factory.STREAM_TYPE_LIVE, NBSSpanMetricUnit.Minute, "n", "o", "p", "q", UIProperty.r, "s", "t", "u", "v", "w", "x", "y", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "0", "1", "2", "3", "4", "5", "6", "7", "8", DbParams.GZIP_DATA_ENCRYPT, "A", NBSSpanMetricUnit.Byte, "C", "D", "E", "F", "G", "H", "I", "J", "K", FacialPassConstants.PHOTO_LOW_QULITY, "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};

    private UUIDUtils() {
    }

    public final String[] getChars() {
        return chars;
    }

    public final String getUuid() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new Regex(Constants.STRIP_LINE).replace(string, "");
    }

    public final String getUuid(int length) {
        StringBuilder sb = new StringBuilder(UUID.randomUUID().toString());
        while (sb.length() < length) {
            sb.append(UUID.randomUUID().toString());
        }
        String strSubstring = sb.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void setChars(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        chars = strArr;
    }
}
