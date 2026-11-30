package com.disney.wdpro.eservices_ui.key.utils;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ByteArrayHelper;", ByteArrayHelper.EMPTY_STRING, "<init>", "()V", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ByteArrayHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String FORMAT_DOOR_ID = "%d";
    private static final int FORMAT_LENGTH = 2;

    @NotNull
    private static final String FORMAT_PAYLOAD = "%02x";
    private static final int FORMAT_START = 0;
    private static final int NUM_BASE = 16;
    private static final int USE_LENGTH = 8;
    private static final int USE_LOCATION = 6;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ByteArrayHelper$Companion;", ByteArrayHelper.EMPTY_STRING, "<init>", "()V", "USE_LOCATION", ByteArrayHelper.EMPTY_STRING, "USE_LENGTH", "FORMAT_START", "FORMAT_LENGTH", "EMPTY_STRING", ByteArrayHelper.EMPTY_STRING, "FORMAT_DOOR_ID", "FORMAT_PAYLOAD", "NUM_BASE", "doorId", "payload", ByteArrayHelper.EMPTY_STRING, "partialResult", "openingStatusPayloadAsString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String openingStatusPayloadAsString(byte[] payload) {
            String str = ByteArrayHelper.EMPTY_STRING;
            for (byte b : payload) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(ByteArrayHelper.FORMAT_PAYLOAD, Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str = str + str2;
            }
            return str;
        }

        private final String partialResult(byte[] payload) {
            String strOpeningStatusPayloadAsString = openingStatusPayloadAsString(payload);
            ReaderResultDataFormat readerResultDataFormatFromInt = ReaderResultDataFormat.Unknown;
            if (strOpeningStatusPayloadAsString.length() < 14) {
                return ByteArrayHelper.EMPTY_STRING;
            }
            String strSubstring = strOpeningStatusPayloadAsString.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() > 0) {
                readerResultDataFormatFromInt = ReaderResultDataFormat.INSTANCE.fromInt(Integer.parseInt(strSubstring));
            }
            if (readerResultDataFormatFromInt != ReaderResultDataFormat.Standard) {
                return ByteArrayHelper.EMPTY_STRING;
            }
            String strSubstring2 = strOpeningStatusPayloadAsString.substring(6, 14);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring2;
        }

        @JvmStatic
        @NotNull
        public final String doorId(@NotNull byte[] payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            String strPartialResult = partialResult(payload);
            if (strPartialResult.length() <= 0) {
                return ByteArrayHelper.EMPTY_STRING;
            }
            int i = Integer.parseInt(strPartialResult, CharsKt.checkRadix(16));
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(ByteArrayHelper.FORMAT_DOOR_ID, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private Companion() {
        }
    }

    private ByteArrayHelper() {
    }

    @JvmStatic
    @NotNull
    public static final String doorId(@NotNull byte[] bArr) {
        return INSTANCE.doorId(bArr);
    }
}
