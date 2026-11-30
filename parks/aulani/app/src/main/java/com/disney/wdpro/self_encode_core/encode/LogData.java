package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import com.disney.wdpro.self_encode_core.extensions.MapKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001>B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u008e\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0007HÖ\u0001J0\u00109\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010:j\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001`;2\b\b\u0002\u0010<\u001a\u00020\u000bJ\t\u0010=\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016¨\u0006?"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/LogData;", "", "event", "Lcom/disney/wdpro/self_encode_core/encode/LogEvents;", "errorCode", "Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;", "statusCode", "", "trackInfo", "Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;", "commandResponse", "", "mUid", LogData.EXCEPTION_TYPE, "errorMessage", LogData.WRITE_STATUS, SelfEncodeEventsKt.ENCODE_STATUS_ATTRIBUTE, "Lcom/disney/wdpro/self_encode_core/encode/EncodeStatus;", "errorType", "Lcom/disney/wdpro/self_encode_core/encode/ErrorType;", "(Lcom/disney/wdpro/self_encode_core/encode/LogEvents;Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;Ljava/lang/Integer;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/EncodeStatus;Lcom/disney/wdpro/self_encode_core/encode/ErrorType;)V", "getCommandResponse", "()Ljava/lang/String;", "getEncodeStatus", "()Lcom/disney/wdpro/self_encode_core/encode/EncodeStatus;", "getErrorCode", "()Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;", "getErrorMessage", "getErrorType", "()Lcom/disney/wdpro/self_encode_core/encode/ErrorType;", "getEvent", "()Lcom/disney/wdpro/self_encode_core/encode/LogEvents;", "getExceptionType", "getMUid", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTrackInfo", "()Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;", "getWriteStatus", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/disney/wdpro/self_encode_core/encode/LogEvents;Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;Ljava/lang/Integer;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/EncodeStatus;Lcom/disney/wdpro/self_encode_core/encode/ErrorType;)Lcom/disney/wdpro/self_encode_core/encode/LogData;", "equals", "", "other", "hashCode", "toMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "nullReplaceValue", "toString", "Companion", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class LogData {
    private static final String BITS_FIELD = "{bits}";
    private static final String COMMAND_RESPONSE_CODE = "commandResponseCode";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DIVERSIFIED_KEY = "diversifiedKey";
    private static final String EMPTY_STRING = "";
    private static final String ENCODE_STATUS = "status";
    private static final String ERROR_CODE = "errorCode";
    private static final String ERROR_MSG = "errorMessage";
    public static final String ERROR_TYPE = "errorType";
    private static final String EXCEPTION_TYPE = "exceptionType";
    private static final String MUID = "muid";
    private static final String REPLACE_VALUE = "-";
    private static final String RFID_KEY = "rfidData";
    private static final String WRITE_STATUS = "writeStatus";
    private final String commandResponse;
    private final EncodeStatus encodeStatus;
    private final ErrorCode errorCode;
    private final String errorMessage;
    private final ErrorType errorType;
    private final LogEvents event;
    private final String exceptionType;
    private final String mUid;
    private final Integer statusCode;
    private final TrackInfo trackInfo;
    private final String writeStatus;

    public static /* synthetic */ LogData copy$default(LogData logData, LogEvents logEvents, ErrorCode errorCode, Integer num, TrackInfo trackInfo, String str, String str2, String str3, String str4, String str5, EncodeStatus encodeStatus, ErrorType errorType, int i, Object obj) {
        if ((i & 1) != 0) {
            logEvents = logData.event;
        }
        if ((i & 2) != 0) {
            errorCode = logData.errorCode;
        }
        if ((i & 4) != 0) {
            num = logData.statusCode;
        }
        if ((i & 8) != 0) {
            trackInfo = logData.trackInfo;
        }
        if ((i & 16) != 0) {
            str = logData.commandResponse;
        }
        if ((i & 32) != 0) {
            str2 = logData.mUid;
        }
        if ((i & 64) != 0) {
            str3 = logData.exceptionType;
        }
        if ((i & 128) != 0) {
            str4 = logData.errorMessage;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            str5 = logData.writeStatus;
        }
        if ((i & 512) != 0) {
            encodeStatus = logData.encodeStatus;
        }
        if ((i & 1024) != 0) {
            errorType = logData.errorType;
        }
        EncodeStatus encodeStatus2 = encodeStatus;
        ErrorType errorType2 = errorType;
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        String str10 = str;
        Integer num2 = num;
        return logData.copy(logEvents, errorCode, num2, trackInfo, str10, str8, str9, str6, str7, encodeStatus2, errorType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LogEvents getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EncodeStatus getEncodeStatus() {
        return this.encodeStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TrackInfo getTrackInfo() {
        return this.trackInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCommandResponse() {
        return this.commandResponse;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMUid() {
        return this.mUid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWriteStatus() {
        return this.writeStatus;
    }

    public final LogData copy(LogEvents event, ErrorCode errorCode, Integer statusCode, TrackInfo trackInfo, String commandResponse, String mUid, String exceptionType, String errorMessage, String writeStatus, EncodeStatus encodeStatus, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return new LogData(event, errorCode, statusCode, trackInfo, commandResponse, mUid, exceptionType, errorMessage, writeStatus, encodeStatus, errorType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogData)) {
            return false;
        }
        LogData logData = (LogData) other;
        return this.event == logData.event && this.errorCode == logData.errorCode && Intrinsics.areEqual(this.statusCode, logData.statusCode) && Intrinsics.areEqual(this.trackInfo, logData.trackInfo) && Intrinsics.areEqual(this.commandResponse, logData.commandResponse) && Intrinsics.areEqual(this.mUid, logData.mUid) && Intrinsics.areEqual(this.exceptionType, logData.exceptionType) && Intrinsics.areEqual(this.errorMessage, logData.errorMessage) && Intrinsics.areEqual(this.writeStatus, logData.writeStatus) && this.encodeStatus == logData.encodeStatus && this.errorType == logData.errorType;
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.errorCode.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TrackInfo trackInfo = this.trackInfo;
        int iHashCode3 = (iHashCode2 + (trackInfo == null ? 0 : trackInfo.hashCode())) * 31;
        String str = this.commandResponse;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mUid;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.exceptionType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.writeStatus;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EncodeStatus encodeStatus = this.encodeStatus;
        int iHashCode9 = (iHashCode8 + (encodeStatus == null ? 0 : encodeStatus.hashCode())) * 31;
        ErrorType errorType = this.errorType;
        return iHashCode9 + (errorType != null ? errorType.hashCode() : 0);
    }

    public String toString() {
        return "LogData(event=" + this.event + ", errorCode=" + this.errorCode + ", statusCode=" + this.statusCode + ", trackInfo=" + this.trackInfo + ", commandResponse=" + this.commandResponse + ", mUid=" + this.mUid + ", exceptionType=" + this.exceptionType + ", errorMessage=" + this.errorMessage + ", writeStatus=" + this.writeStatus + ", encodeStatus=" + this.encodeStatus + ", errorType=" + this.errorType + ")";
    }

    public LogData(LogEvents logEvents, ErrorCode errorCode, Integer num, TrackInfo trackInfo, String str, String str2, String str3, String str4, String str5, EncodeStatus encodeStatus, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(logEvents, "event");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.event = logEvents;
        this.errorCode = errorCode;
        this.statusCode = num;
        this.trackInfo = trackInfo;
        this.commandResponse = str;
        this.mUid = str2;
        this.exceptionType = str3;
        this.errorMessage = str4;
        this.writeStatus = str5;
        this.encodeStatus = encodeStatus;
        this.errorType = errorType;
    }

    public /* synthetic */ LogData(LogEvents logEvents, ErrorCode errorCode, Integer num, TrackInfo trackInfo, String str, String str2, String str3, String str4, String str5, EncodeStatus encodeStatus, ErrorType errorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(logEvents, errorCode, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : trackInfo, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : str5, (i & 512) != 0 ? null : encodeStatus, (i & 1024) != 0 ? null : errorType);
    }

    public final LogEvents getEvent() {
        return this.event;
    }

    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final TrackInfo getTrackInfo() {
        return this.trackInfo;
    }

    public final String getCommandResponse() {
        return this.commandResponse;
    }

    public final String getMUid() {
        return this.mUid;
    }

    public final String getExceptionType() {
        return this.exceptionType;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getWriteStatus() {
        return this.writeStatus;
    }

    public final EncodeStatus getEncodeStatus() {
        return this.encodeStatus;
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    public static /* synthetic */ HashMap toMap$default(LogData logData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = REPLACE_VALUE;
        }
        return logData.toMap(str);
    }

    public final HashMap<String, Object> toMap(String nullReplaceValue) {
        String code;
        Intrinsics.checkNotNullParameter(nullReplaceValue, "nullReplaceValue");
        HashMap map = new HashMap();
        ErrorCode errorCode = this.errorCode;
        HashMap map2 = map;
        if (Intrinsics.areEqual(errorCode.getCode(), ErrorCode.RX.getCode())) {
            code = errorCode.getCode() + this.statusCode;
        } else {
            code = errorCode.getCode();
        }
        map2.put("errorCode", code);
        String desc = errorCode.getDesc();
        String str = this.commandResponse;
        if (str == null) {
            str = "";
        }
        map2.put("errorMessage", StringsKt.replace$default(desc, BITS_FIELD, str, false, 4, (Object) null));
        TrackInfo trackInfo = this.trackInfo;
        map2.put(DIVERSIFIED_KEY, trackInfo != null ? trackInfo.getDiversifiedKey() : null);
        map2.put(RFID_KEY, trackInfo != null ? trackInfo.getRfidData() : null);
        EncodeStatus encodeStatus = this.encodeStatus;
        if (encodeStatus != null) {
            map2.put("status", encodeStatus);
        }
        ErrorType errorType = this.errorType;
        if (errorType != null) {
            map2.put("errorType", errorType);
        }
        map2.put(COMMAND_RESPONSE_CODE, this.commandResponse);
        map2.put(MUID, this.mUid);
        map2.put(EXCEPTION_TYPE, this.exceptionType);
        map2.put(WRITE_STATUS, this.writeStatus);
        return MapKt.replaceNullsWith(map, nullReplaceValue);
    }

    /* JADX INFO: compiled from: Models.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/LogData$Companion;", "", "()V", "BITS_FIELD", "", "COMMAND_RESPONSE_CODE", "DIVERSIFIED_KEY", "EMPTY_STRING", "ENCODE_STATUS", "ERROR_CODE", "ERROR_MSG", "ERROR_TYPE", "EXCEPTION_TYPE", "MUID", "REPLACE_VALUE", "RFID_KEY", "WRITE_STATUS", "incompatibleNfcTag", "Lcom/disney/wdpro/self_encode_core/encode/LogData;", "nfcDisable", "noActivity", "noNfcTag", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LogData noActivity() {
            return new LogData(LogEvents.CUSTOM, ErrorCode.NoActivity, null, null, null, null, null, null, null, null, null, 2044, null);
        }

        public final LogData nfcDisable() {
            return new LogData(LogEvents.CUSTOM, ErrorCode.NfcDisable, null, null, null, null, null, null, null, null, null, 2044, null);
        }

        public final LogData noNfcTag() {
            return new LogData(LogEvents.SELECT, ErrorCode.NoNfcTagResponse, null, null, null, null, null, null, null, null, null, 2044, null);
        }

        public final LogData incompatibleNfcTag() {
            return new LogData(LogEvents.SELECT, ErrorCode.IncompatibleNfcTag, null, null, null, null, null, null, null, null, null, 2044, null);
        }
    }
}
