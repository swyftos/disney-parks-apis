package com.disney.wdpro.mstemplate.utils;

import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/FormatExt;", "", "<init>", "()V", "", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "", "getTime", "(I)Ljava/lang/String;", "", "time", "microsecond2Time", "(J)Ljava/lang/String;", "sec2Time", "format", "objectFormat2String", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FormatExt {
    public static final FormatExt INSTANCE = new FormatExt();

    private FormatExt() {
    }

    private final String getTime(int i) {
        if (i < 0 || i >= 10) {
            return String.valueOf(i);
        }
        return "0" + i;
    }

    public static /* synthetic */ String objectFormat2String$default(FormatExt formatExt, Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = "%.1f";
        }
        return formatExt.objectFormat2String(obj, str);
    }

    public final String microsecond2Time(long time) {
        return sec2Time((int) (((double) ((time * 1.0f) / PlaybackException.CUSTOM_ERROR_CODE_BASE)) + 1.0E-4d));
    }

    public final String objectFormat2String(Object time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return objectFormat2String$default(this, time, null, 2, null);
    }

    public final String objectFormat2String(Object time, String format) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(format, "format");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ENGLISH, format, Arrays.copyOf(new Object[]{time}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String sec2Time(int time) {
        if (time <= 0) {
            return "00:00";
        }
        int i = time / 3600;
        String str = getTime((time % 3600) / 60) + ":" + getTime(time % 60);
        if (i >= 100 || i <= 0) {
            return i >= 100 ? "99:59:59" : str;
        }
        return getTime(i) + ":" + str;
    }
}
