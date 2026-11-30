package com.disney.wdpro.support.acp.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyEntry;", "Ljava/io/Serializable;", "<init>", "()V", MapBundleKey.MapObjKey.OBJ_SL_VISI, "", "getVisible", "()Z", "title", "", "getTitle", "()Ljava/lang/String;", "text", "getText", "buttonText", "getButtonText", "buttonColor", "getButtonColor", "buttonFontColor", "getButtonFontColor", "validFrom", "getValidFrom", "validTo", "getValidTo", "isVisible", "getDateLong", "", RtspHeaders.DATE, "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyEntry implements Serializable {
    private final String buttonColor;
    private final String buttonFontColor;
    private final String buttonText;
    private final String text;
    private final String title;
    private final String validFrom;
    private final String validTo;
    private final boolean visible;

    private final long getDateLong(String date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        try {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT00:00"));
            return simpleDateFormat.parse(StringsKt.trim(date).toString()).getTime();
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
            return System.currentTimeMillis();
        }
    }

    public final String getButtonColor() {
        return this.buttonColor;
    }

    public final String getButtonFontColor() {
        return this.buttonFontColor;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getValidFrom() {
        return this.validFrom;
    }

    public final String getValidTo() {
        return this.validTo;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean isVisible() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.validFrom;
        if (str != null && this.validTo != null) {
            return this.visible && jCurrentTimeMillis >= getDateLong(str) && jCurrentTimeMillis <= getDateLong(this.validTo);
        }
        if (str != null) {
            return this.visible && jCurrentTimeMillis >= getDateLong(str);
        }
        String str2 = this.validTo;
        if (str2 != null) {
            return this.visible && jCurrentTimeMillis <= getDateLong(str2);
        }
        return this.visible;
    }
}
