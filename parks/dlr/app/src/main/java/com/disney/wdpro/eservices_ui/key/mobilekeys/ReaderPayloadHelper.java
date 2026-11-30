package com.disney.wdpro.eservices_ui.key.mobilekeys;

import com.disney.wdpro.eservices_ui.commons.dto.DigitalKeyStrings;
import com.disney.wdpro.eservices_ui.commons.dto.UnlockStrings;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.utils.Error;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u0018\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J \u0010\u0019\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper;", "", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;)V", "openingErrors", "", "", "Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "loadErrorsMap", "", "wrongErrorMessage", "", "getWrongErrorMessage", "()Ljava/lang/String;", "deadBoltErrorMessage", "getDeadBoltErrorMessage", "isUnlockSuccessful", "", "payload", "", "getUnlockErrorCode", "containsData", "isDoorUnlocked", "partialResult", "location", "length", "openingStatusPayloadAsString", "parseResult", "resultString", "UnlockReason", "UnlockErrorReason", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReaderPayloadHelper {
    private static final int FORMAT_LENGTH = 2;
    private static final int FORMAT_START = 0;

    @NotNull
    private static final String OPENING_STATUS_FORMAT = "%02x";
    private static final int RADIX = 16;
    private static final int UNLOCK_REASON_LENGTH = 1;
    private static final int UNLOCK_REASON_LOCATION = 2;

    @Nullable
    private Map<Integer, Error> openingErrors;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper$UnlockErrorReason;", "", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface UnlockErrorReason {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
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

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper$UnlockErrorReason$Companion;", "", "<init>", "()V", "KEY_IS_OVERRIDEN", "", "KEY_IS_NOT_VALID_YET", "KEY_HAS_EXPIRED", "KEY_IS_CANCELLED", "KEY_GROUP_IS_BLOCKED", "KEY_HAS_NO_ACCESS_TO_THIS_ROOM", "KEY_HAS_NO_ACCESS_TO_THIS_FACILITY", "KEY_NOT_VALID_AT_THIS_TIME_OF_DAY", "KEY_BLOCKED_BECAUSE_OF_DEAD_BOLT", "KEY_BLOCKED_BECAUSE_OF_ROOM_PRIVACY_SETTINGS", "KEY_BLOCKED_BECAUSE_OF_DOOR_BATTERY_LEVEL", "KEY_BLOCKED_BY_ANTI_PASSBACK_FUNCTION", "KEY_REFUSED_BECAUSE_DOOR_IS_NOT_LOCKED", "KEY_REFUSED_DUE_TO_PIN_LOCK", "KEY_BLOCKED_BY_ACCESS_RULES", "NOT_APPLICABLE", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper$UnlockReason;", "", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    public @interface UnlockReason {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int NOT_APPLICABLE = -1;
        public static final int OPENED_BY_GUEST_KEY = 0;
        public static final int OPENED_BY_SPECIAL_KEY = 2;
        public static final int OPENED_BY_STAFF_KEY = 1;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper$UnlockReason$Companion;", "", "<init>", "()V", "OPENED_BY_GUEST_KEY", "", "OPENED_BY_STAFF_KEY", "OPENED_BY_SPECIAL_KEY", "NOT_APPLICABLE", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Inject
    public ReaderPayloadHelper(@NotNull ResortConfigurationHelper resortConfigurationHelper) {
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        this.resortConfigurationHelper = resortConfigurationHelper;
        loadErrorsMap();
    }

    private final boolean containsData(byte[] payload) {
        if (payload != null) {
            if (!(payload.length == 0)) {
                return true;
            }
        }
        return false;
    }

    private final String getDeadBoltErrorMessage() {
        UnlockStrings unlockStrings;
        DigitalKeyStrings digitalKeyStrings = this.resortConfigurationHelper.getDigitalKeyStrings();
        if (digitalKeyStrings == null || (unlockStrings = digitalKeyStrings.getUnlockStrings()) == null) {
            return null;
        }
        return unlockStrings.getErrorDeadBolt();
    }

    private final boolean isDoorUnlocked(byte[] payload) {
        int result = parseResult(partialResult(payload, 2, 1));
        return result == 0 || result == 1 || result == 2 || result == 76;
    }

    private final void loadErrorsMap() {
        HashMap map = new HashMap();
        this.openingErrors = map;
        map.put(64, new Error("A64", true, R.string.wrong_room_error_text, getWrongErrorMessage(), null, null, 48, null));
        map.put(65, new Error("A65", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(66, new Error("A66", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(67, new Error("A67", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(68, new Error("A68", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(69, new Error("A69", true, R.string.wrong_room_error_text, getWrongErrorMessage(), null, null, 48, null));
        map.put(70, new Error("A70", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(71, new Error("A71", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(72, new Error("A72", true, R.string.door_deadbolt, getDeadBoltErrorMessage(), null, null, 48, null));
        map.put(73, new Error("A73", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(74, new Error("A74", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(75, new Error("A75", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(77, new Error("A77", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(78, new Error("A78", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        map.put(-1, new Error("A-1", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
    }

    private final String openingStatusPayloadAsString(byte[] payload) {
        String str = "";
        for (byte b : payload) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(OPENING_STATUS_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str + str2;
        }
        return str;
    }

    @NotNull
    public final Error getUnlockErrorCode(@Nullable byte[] payload) {
        String strPartialResult = partialResult(payload, 2, 1);
        Map<Integer, Error> map = this.openingErrors;
        Intrinsics.checkNotNull(map);
        Error error = map.get(Integer.valueOf(parseResult(strPartialResult)));
        if (error != null) {
            return error;
        }
        Map<Integer, Error> map2 = this.openingErrors;
        Intrinsics.checkNotNull(map2);
        Error error2 = map2.get(-1);
        Intrinsics.checkNotNull(error2);
        return error2;
    }

    @Nullable
    public final String getWrongErrorMessage() {
        UnlockStrings unlockStrings;
        DigitalKeyStrings digitalKeyStrings = this.resortConfigurationHelper.getDigitalKeyStrings();
        if (digitalKeyStrings == null || (unlockStrings = digitalKeyStrings.getUnlockStrings()) == null) {
            return null;
        }
        return unlockStrings.getErrorWrongAccess();
    }

    public final boolean isUnlockSuccessful(@Nullable byte[] payload) {
        return containsData(payload) && isDoorUnlocked(payload);
    }

    public final int parseResult(@NotNull String resultString) {
        Intrinsics.checkNotNullParameter(resultString, "resultString");
        try {
            return Integer.parseInt(resultString, CharsKt.checkRadix(16));
        } catch (NumberFormatException e) {
            e.getMessage();
            return 0;
        }
    }

    @NotNull
    public final String partialResult(@Nullable byte[] payload, int location, int length) {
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
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (strSubstring.length() > 0) {
            resultFormat = resultFormat.fromInt(Integer.parseInt(strSubstring));
        }
        if (resultFormat.getReaderResultValue() != 1) {
            return "-1";
        }
        String strSubstring2 = strOpeningStatusPayloadAsString.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }
}
