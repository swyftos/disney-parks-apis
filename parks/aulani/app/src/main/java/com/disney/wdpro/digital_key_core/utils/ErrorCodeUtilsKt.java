package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.disney.wdpro.digital_key_core.R;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorCodeUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"getError", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "Lcom/assaabloy/mobilekeys/api/MobileKeysApiErrorCode;", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "Lcom/assaabloy/mobilekeys/api/ble/OpeningStatus;", "getNoLocalKeysErrorMessage", "", "applicationContext", "Landroid/content/Context;", "digital-key-core_release"}, k = 2, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ErrorCodeUtilsKt {

    /* JADX INFO: compiled from: ErrorCodeUtils.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MobileKeysApiErrorCode.values().length];
            try {
                iArr[MobileKeysApiErrorCode.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MobileKeysApiErrorCode.SDK_BUSY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MobileKeysApiErrorCode.DEVICE_NOT_ELIGIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MobileKeysApiErrorCode.SDK_INCOMPATIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MobileKeysApiErrorCode.SERVER_UNREACHABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MobileKeysApiErrorCode.DEVICE_SETUP_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MobileKeysApiErrorCode.INVALID_INVITATION_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OpeningStatus.values().length];
            try {
                iArr2[OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[OpeningStatus.TIMED_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[OpeningStatus.OUT_OF_RANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[OpeningStatus.BUSY.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[OpeningStatus.MOTION_NOT_SUPPORTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[OpeningStatus.TAP_NOT_SUPPORTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[OpeningStatus.REJECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[OpeningStatus.READER_ANTI_PASSBACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[OpeningStatus.READER_FAILURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final Error getError(MobileKeysApiErrorCode mobileKeysApiErrorCode) {
        Intrinsics.checkNotNullParameter(mobileKeysApiErrorCode, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[mobileKeysApiErrorCode.ordinal()]) {
            case 1:
                return new Error("A99", false, null, 4, null);
            case 2:
                return new Error("A107", true, null, 4, null);
            case 3:
                return new Error("A401", true, null, 4, null);
            case 4:
                return new Error("A700", false, null, 4, null);
            case 5:
                return new Error("A701", false, null, 4, null);
            case 6:
                return new Error("A702", true, null, 4, null);
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                return new Error("A703", true, null, 4, null);
            case 8:
                return new Error("A901", true, null, 4, null);
            default:
                return new Error("A99", false, null, 4, null);
        }
    }

    public static final Error getError(OpeningStatus openingStatus) {
        switch (openingStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$1[openingStatus.ordinal()]) {
            case 1:
                return new Error("A1", true, null, 4, null);
            case 2:
                return new Error("A2", true, null, 4, null);
            case 3:
                return new Error("A3", true, null, 4, null);
            case 4:
                return new Error("A4", true, null, 4, null);
            case 5:
                return new Error("A5", true, null, 4, null);
            case 6:
                return new Error("A6", true, null, 4, null);
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                return new Error("A7", true, null, 4, null);
            case 8:
                return new Error("A8", false, Integer.valueOf(R.string.wrong_room_error_text));
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return new Error("A9", true, null, 4, null);
            default:
                return new Error("A99", false, null, 4, null);
        }
    }

    public static final Error getError(MobileKeysException mobileKeysException) {
        MobileKeysApiErrorCode errorCode;
        Error error;
        return (mobileKeysException == null || (errorCode = mobileKeysException.getErrorCode()) == null || (error = getError(errorCode)) == null) ? getError(MobileKeysApiErrorCode.INTERNAL_ERROR) : error;
    }

    public static final String getNoLocalKeysErrorMessage(MobileKeysException mobileKeysException, Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        if ((mobileKeysException != null ? mobileKeysException.getErrorCode() : null) != null) {
            String string = context.getString(R.string.dk_error_message_additional_info, mobileKeysException.getErrorCode(), mobileKeysException.getCauseMessage());
            Intrinsics.checkNotNullExpressionValue(string, "{\n        applicationCon…seMessage\n        )\n    }");
            return string;
        }
        String string2 = context.getString(R.string.dk_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "{\n        applicationCon…g.dk_error_message)\n    }");
        return string2;
    }
}
