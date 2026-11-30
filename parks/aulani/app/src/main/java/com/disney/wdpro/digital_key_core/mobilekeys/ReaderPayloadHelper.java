package com.disney.wdpro.digital_key_core.mobilekeys;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.deeplink.DeepLinkFinder;
import com.disney.wdpro.digital_key_core.R;
import com.disney.wdpro.digital_key_core.utils.DeadboltDoorError;
import com.disney.wdpro.digital_key_core.utils.Error;
import com.disney.wdpro.digital_key_core.utils.WrongDoorError;
import com.disney.wdpro.dlog.DLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: ReaderPayloadHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0003\u0017\u0018\u0019B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0012\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0011J \u0010\u0014\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper;", "", "()V", "openingErrors", "", "", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "containsData", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "", "getUnlockErrorCode", "isDoorUnlocked", "isUnlockSuccessful", "loadErrorsMap", "", "openingStatusPayloadAsString", "", "parseResult", "resultString", "partialResult", DeepLinkFinder.LOCATION_PARAMETER, "length", "Companion", "UnlockErrorReason", "UnlockReason", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ReaderPayloadHelper {
    private static final int FORMAT_LENGTH = 2;
    private static final int FORMAT_START = 0;
    private static final String OPENING_STATUS_FORMAT = "%02x";
    private static final int RADIX = 16;
    private static final int UNLOCK_REASON_LENGTH = 1;
    private static final int UNLOCK_REASON_LOCATION = 2;
    private Map<Integer, Error> openingErrors;

    @Inject
    public ReaderPayloadHelper() {
        loadErrorsMap();
    }

    /* JADX INFO: compiled from: ReaderPayloadHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper$UnlockReason;", "", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface UnlockReason {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int NOT_APPLICABLE = -1;
        public static final int OPENED_BY_GUEST_KEY = 0;
        public static final int OPENED_BY_SPECIAL_KEY = 2;
        public static final int OPENED_BY_STAFF_KEY = 1;

        /* JADX INFO: compiled from: ReaderPayloadHelper.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper$UnlockReason$Companion;", "", "()V", "NOT_APPLICABLE", "", "OPENED_BY_GUEST_KEY", "OPENED_BY_SPECIAL_KEY", "OPENED_BY_STAFF_KEY", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int NOT_APPLICABLE = -1;
            public static final int OPENED_BY_GUEST_KEY = 0;
            public static final int OPENED_BY_SPECIAL_KEY = 2;
            public static final int OPENED_BY_STAFF_KEY = 1;

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: ReaderPayloadHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper$UnlockErrorReason;", "", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface UnlockErrorReason {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int KEY_BLOCKED_BECAUSE_OF_DEAD_BOLT = 72;
        public static final int KEY_BLOCKED_BECAUSE_OF_DOOR_BATTERY_LEVEL = 74;
        public static final int KEY_BLOCKED_BECAUSE_OF_ROOM_PRIVACY_SETTINGS = 73;
        public static final int KEY_BLOCKED_BY_ACCESS_RULES = 78;
        public static final int KEY_BLOCKED_BY_ANTI_PASSBACK_FUNCTION = 75;
        public static final int KEY_GROUP_IS_BLOCKED = 68;
        public static final int KEY_HAS_EXPIRED = 66;
        public static final int KEY_HAS_NO_ACCESS_TO_THIS_FACILITY = 70;
        public static final int KEY_HAS_NO_ACCESS_TO_THIS_ROOM = 69;
        public static final int KEY_IS_CANCELLED = 67;
        public static final int KEY_IS_NOT_VALID_YET = 65;
        public static final int KEY_IS_OVERRIDEN = 64;
        public static final int KEY_NOT_VALID_AT_THIS_TIME_OF_DAY = 71;
        public static final int KEY_REFUSED_BECAUSE_DOOR_IS_NOT_LOCKED = 76;
        public static final int KEY_REFUSED_DUE_TO_PIN_LOCK = 77;
        public static final int NOT_APPLICABLE = -1;

        /* JADX INFO: compiled from: ReaderPayloadHelper.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper$UnlockErrorReason$Companion;", "", "()V", "KEY_BLOCKED_BECAUSE_OF_DEAD_BOLT", "", "KEY_BLOCKED_BECAUSE_OF_DOOR_BATTERY_LEVEL", "KEY_BLOCKED_BECAUSE_OF_ROOM_PRIVACY_SETTINGS", "KEY_BLOCKED_BY_ACCESS_RULES", "KEY_BLOCKED_BY_ANTI_PASSBACK_FUNCTION", "KEY_GROUP_IS_BLOCKED", "KEY_HAS_EXPIRED", "KEY_HAS_NO_ACCESS_TO_THIS_FACILITY", "KEY_HAS_NO_ACCESS_TO_THIS_ROOM", "KEY_IS_CANCELLED", "KEY_IS_NOT_VALID_YET", "KEY_IS_OVERRIDEN", "KEY_NOT_VALID_AT_THIS_TIME_OF_DAY", "KEY_REFUSED_BECAUSE_DOOR_IS_NOT_LOCKED", "KEY_REFUSED_DUE_TO_PIN_LOCK", "NOT_APPLICABLE", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int KEY_BLOCKED_BECAUSE_OF_DEAD_BOLT = 72;
            public static final int KEY_BLOCKED_BECAUSE_OF_DOOR_BATTERY_LEVEL = 74;
            public static final int KEY_BLOCKED_BECAUSE_OF_ROOM_PRIVACY_SETTINGS = 73;
            public static final int KEY_BLOCKED_BY_ACCESS_RULES = 78;
            public static final int KEY_BLOCKED_BY_ANTI_PASSBACK_FUNCTION = 75;
            public static final int KEY_GROUP_IS_BLOCKED = 68;
            public static final int KEY_HAS_EXPIRED = 66;
            public static final int KEY_HAS_NO_ACCESS_TO_THIS_FACILITY = 70;
            public static final int KEY_HAS_NO_ACCESS_TO_THIS_ROOM = 69;
            public static final int KEY_IS_CANCELLED = 67;
            public static final int KEY_IS_NOT_VALID_YET = 65;
            public static final int KEY_IS_OVERRIDEN = 64;
            public static final int KEY_NOT_VALID_AT_THIS_TIME_OF_DAY = 71;
            public static final int KEY_REFUSED_BECAUSE_DOOR_IS_NOT_LOCKED = 76;
            public static final int KEY_REFUSED_DUE_TO_PIN_LOCK = 77;
            public static final int NOT_APPLICABLE = -1;

            private Companion() {
            }
        }
    }

    private final void loadErrorsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.openingErrors = linkedHashMap;
        linkedHashMap.put(64, new Error("A64", true, null, 4, null));
        linkedHashMap.put(65, new Error("A65", false, null, 4, null));
        linkedHashMap.put(66, new Error("A66", false, null, 4, null));
        linkedHashMap.put(67, new Error("A67", false, null, 4, null));
        linkedHashMap.put(68, new Error("A68", false, null, 4, null));
        linkedHashMap.put(69, new WrongDoorError("A69", true, Integer.valueOf(R.string.wrong_room_error_text)));
        linkedHashMap.put(70, new Error("A70", false, null, 4, null));
        linkedHashMap.put(71, new Error("A71", false, null, 4, null));
        linkedHashMap.put(72, new DeadboltDoorError("A72", true, Integer.valueOf(R.string.door_deadbolt)));
        linkedHashMap.put(73, new Error("A73", false, null, 4, null));
        linkedHashMap.put(74, new Error("A74", false, null, 4, null));
        linkedHashMap.put(75, new Error("A75", false, null, 4, null));
        linkedHashMap.put(77, new Error("A77", false, null, 4, null));
        linkedHashMap.put(78, new Error("A78", true, null, 4, null));
        linkedHashMap.put(-1, new Error("A-1", true, null, 4, null));
    }

    public final boolean isUnlockSuccessful(byte[] payload) {
        return containsData(payload) && isDoorUnlocked(payload);
    }

    public final Error getUnlockErrorCode(byte[] payload) {
        String strPartialResult = partialResult(payload, 2, 1);
        Map<Integer, Error> map = this.openingErrors;
        Error error = map != null ? map.get(Integer.valueOf(parseResult(strPartialResult))) : null;
        if (error != null) {
            return error;
        }
        Map<Integer, Error> map2 = this.openingErrors;
        Error error2 = map2 != null ? map2.get(-1) : null;
        Intrinsics.checkNotNull(error2);
        return error2;
    }

    private final boolean containsData(byte[] payload) {
        if (payload != null) {
            if (!(payload.length == 0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isDoorUnlocked(byte[] payload) {
        int result = parseResult(partialResult(payload, 2, 1));
        return result == 0 || result == 1 || result == 2 || result == 76;
    }

    public final String partialResult(byte[] payload, int location, int length) {
        if (payload == null) {
            return "";
        }
        String strOpeningStatusPayloadAsString = openingStatusPayloadAsString(payload);
        int i = location * 2;
        ResultFormat resultFormat = new ResultFormat(-1);
        int i2 = (length * 2) + i;
        if (strOpeningStatusPayloadAsString.length() < i2) {
            return "";
        }
        String strSubstring = strOpeningStatusPayloadAsString.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        if (strSubstring.length() > 0) {
            resultFormat = resultFormat.fromInt(Integer.parseInt(strSubstring));
        }
        if (resultFormat.getReaderResultValue() == 1) {
            String strSubstring2 = strOpeningStatusPayloadAsString.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring2;
        }
        String strValueOf = String.valueOf(-1);
        Intrinsics.checkNotNullExpressionValue(strValueOf, "{\n                java.l…RMAT_ERROR)\n            }");
        return strValueOf;
    }

    private final String openingStatusPayloadAsString(byte[] payload) {
        String string = "";
        for (byte b : payload) {
            StringBuilder sbAppend = new StringBuilder().append(string);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(OPENING_STATUS_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            string = sbAppend.append(str).toString();
        }
        return string;
    }

    public final int parseResult(String resultString) {
        Intrinsics.checkNotNullParameter(resultString, "resultString");
        try {
            return Integer.parseInt(resultString, CharsKt.checkRadix(16));
        } catch (NumberFormatException e) {
            DLog.d(e.getMessage(), new Object[0]);
            return 0;
        }
    }
}
