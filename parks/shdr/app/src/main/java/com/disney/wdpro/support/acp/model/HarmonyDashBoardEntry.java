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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010 \u001a\u00020\u0005J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000bH\u0002J\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u001bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\r¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyDashBoardEntry;", "Ljava/io/Serializable;", "<init>", "()V", MapBundleKey.MapObjKey.OBJ_SL_VISI, "", "getVisible", "()Z", "needProperty", "getNeedProperty", "entryButtonText", "", "getEntryButtonText", "()Ljava/lang/String;", "validFrom", "getValidFrom", "validTo", "getValidTo", "entryButtonFontColor", "getEntryButtonFontColor", "entryButtonBGColor", "getEntryButtonBGColor", "background", "getBackground", "needHalfBoard", "getNeedHalfBoard", "halfBoardPrecent", "", "getHalfBoardPrecent", "()F", "entryButtonImage", "getEntryButtonImage", "isVisible", "getDateLong", "", RtspHeaders.DATE, "isHalfBoard", "anchorBoardFloat", "isNeedProperty", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyDashBoardEntry implements Serializable {
    private final String background;
    private final String entryButtonBGColor;
    private final String entryButtonFontColor;
    private final String entryButtonImage;
    private final String entryButtonText;
    private final float halfBoardPrecent;
    private final boolean needHalfBoard;
    private final boolean needProperty;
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

    public final float anchorBoardFloat() {
        return this.halfBoardPrecent / 100;
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getEntryButtonBGColor() {
        return this.entryButtonBGColor;
    }

    public final String getEntryButtonFontColor() {
        return this.entryButtonFontColor;
    }

    public final String getEntryButtonImage() {
        return this.entryButtonImage;
    }

    public final String getEntryButtonText() {
        return this.entryButtonText;
    }

    public final float getHalfBoardPrecent() {
        return this.halfBoardPrecent;
    }

    public final boolean getNeedHalfBoard() {
        return this.needHalfBoard;
    }

    public final boolean getNeedProperty() {
        return this.needProperty;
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

    public final boolean isHalfBoard() {
        return this.needHalfBoard && isVisible();
    }

    public final boolean isNeedProperty() {
        return this.needProperty;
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
