package com.disney.wdpro.digital_key_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: ByteArrayHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/ByteArrayHelper;", "", "()V", "EMPTY_STRING", "", "FORMAT_DOOR_ID", "FORMAT_LENGTH", "", "FORMAT_PAYLOAD", "FORMAT_START", "NUM_BASE", "USE_LENGTH", "USE_LOCATION", "doorId", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "", "openingStatusPayloadAsString", "partialResult", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ByteArrayHelper {
    private static final String EMPTY_STRING = "";
    private static final String FORMAT_DOOR_ID = "%d";
    private static final int FORMAT_LENGTH = 2;
    private static final String FORMAT_PAYLOAD = "%02x";
    private static final int FORMAT_START = 0;
    public static final ByteArrayHelper INSTANCE = new ByteArrayHelper();
    private static final int NUM_BASE = 16;
    private static final int USE_LENGTH = 8;
    private static final int USE_LOCATION = 6;

    private ByteArrayHelper() {
    }

    @JvmStatic
    public static final String doorId(byte[] payload) {
        if (payload != null) {
            String strPartialResult = INSTANCE.partialResult(payload);
            if (strPartialResult.length() > 0) {
                int i = Integer.parseInt(strPartialResult, CharsKt.checkRadix(16));
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(FORMAT_DOOR_ID, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                return str;
            }
        }
        return "";
    }

    private final String partialResult(byte[] payload) {
        String strOpeningStatusPayloadAsString = openingStatusPayloadAsString(payload);
        ReaderResultDataFormat readerResultDataFormatFromInt = ReaderResultDataFormat.Unknown;
        if (strOpeningStatusPayloadAsString.length() >= 14) {
            String strSubstring = strOpeningStatusPayloadAsString.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (strSubstring.length() > 0) {
                readerResultDataFormatFromInt = ReaderResultDataFormat.INSTANCE.fromInt(Integer.parseInt(strSubstring));
            }
            if (readerResultDataFormatFromInt == ReaderResultDataFormat.Standard) {
                String strSubstring2 = strOpeningStatusPayloadAsString.substring(6, 14);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
            return "";
        }
        return "";
    }

    private final String openingStatusPayloadAsString(byte[] payload) {
        String string = "";
        for (byte b : payload) {
            StringBuilder sbAppend = new StringBuilder().append(string);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(FORMAT_PAYLOAD, Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            string = sbAppend.append(str).toString();
        }
        return string;
    }
}
