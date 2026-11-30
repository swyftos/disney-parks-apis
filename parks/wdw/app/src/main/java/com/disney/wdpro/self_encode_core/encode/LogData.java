package com.disney.wdpro.self_encode_core.encode;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.i, reason: from toString */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u0000 12\u00020\u0001:\u0001 Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00142\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b-\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b.\u0010\u0018R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b/\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b0\u0010\u0018¨\u00062"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/i;", "", "Lcom/disney/wdpro/self_encode_core/encode/j;", "event", "Lcom/disney/wdpro/self_encode_core/encode/h;", LogData.ERROR_CODE, "", "statusCode", "Lcom/disney/wdpro/self_encode_core/encode/l;", "trackInfo", "", "commandResponse", "mUid", LogData.EXCEPTION_TYPE, LogData.ERROR_MSG, LogData.WRITE_STATUS, "<init>", "(Lcom/disney/wdpro/self_encode_core/encode/j;Lcom/disney/wdpro/self_encode_core/encode/h;Ljava/lang/Integer;Lcom/disney/wdpro/self_encode_core/encode/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nullReplaceValue", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "(Ljava/lang/String;)Ljava/util/HashMap;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/self_encode_core/encode/j;", "a", "()Lcom/disney/wdpro/self_encode_core/encode/j;", "Lcom/disney/wdpro/self_encode_core/encode/h;", "getErrorCode", "()Lcom/disney/wdpro/self_encode_core/encode/h;", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/self_encode_core/encode/l;", "getTrackInfo", "()Lcom/disney/wdpro/self_encode_core/encode/l;", "Ljava/lang/String;", "getCommandResponse", "getMUid", "b", "getErrorMessage", "getWriteStatus", "Companion", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LogData {

    @NotNull
    private static final String BITS_FIELD = "{bits}";

    @NotNull
    private static final String COMMAND_RESPONSE_CODE = "commandResponseCode";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DIVERSIFIED_KEY = "diversifiedKey";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String ERROR_CODE = "errorCode";

    @NotNull
    private static final String ERROR_MSG = "errorMessage";

    @NotNull
    private static final String EXCEPTION_TYPE = "exceptionType";

    @NotNull
    private static final String MUID = "muid";

    @NotNull
    private static final String REPLACE_VALUE = "-";

    @NotNull
    private static final String RFID_KEY = "rfidData";

    @NotNull
    private static final String WRITE_STATUS = "writeStatus";

    @Nullable
    private final String commandResponse;

    @NotNull
    private final h errorCode;

    @Nullable
    private final String errorMessage;

    @NotNull
    private final j event;

    @Nullable
    private final String exceptionType;

    @Nullable
    private final String mUid;

    @Nullable
    private final Integer statusCode;

    @Nullable
    private final TrackInfo trackInfo;

    @Nullable
    private final String writeStatus;

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/i$a;", "", "<init>", "()V", "Lcom/disney/wdpro/self_encode_core/encode/i;", "b", "()Lcom/disney/wdpro/self_encode_core/encode/i;", "c", "a", "", "DIVERSIFIED_KEY", "Ljava/lang/String;", "MUID", "RFID_KEY", "ERROR_MSG", "EXCEPTION_TYPE", "ERROR_CODE", "COMMAND_RESPONSE_CODE", "BITS_FIELD", "WRITE_STATUS", "REPLACE_VALUE", "EMPTY_STRING", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LogData a() {
            return new LogData(j.SELECT, h.IncompatibleNfcTag, null, null, null, null, null, null, null, 508, null);
        }

        @NotNull
        public final LogData b() {
            return new LogData(j.CUSTOM, h.NfcDisable, null, null, null, null, null, null, null, 508, null);
        }

        @NotNull
        public final LogData c() {
            return new LogData(j.SELECT, h.NoNfcTagResponse, null, null, null, null, null, null, null, 508, null);
        }

        private Companion() {
        }
    }

    public LogData(@NotNull j jVar, @NotNull h hVar, @Nullable Integer num, @Nullable TrackInfo trackInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(jVar, "event");
        Intrinsics.checkNotNullParameter(hVar, ERROR_CODE);
        this.event = jVar;
        this.errorCode = hVar;
        this.statusCode = num;
        this.trackInfo = trackInfo;
        this.commandResponse = str;
        this.mUid = str2;
        this.exceptionType = str3;
        this.errorMessage = str4;
        this.writeStatus = str5;
    }

    public static /* synthetic */ HashMap d(LogData logData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "-";
        }
        return logData.c(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getEvent() {
        return this.event;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    @NotNull
    public final HashMap<String, Object> c(@NotNull String nullReplaceValue) {
        String code;
        Intrinsics.checkNotNullParameter(nullReplaceValue, "nullReplaceValue");
        HashMap map = new HashMap();
        h hVar = this.errorCode;
        if (Intrinsics.areEqual(hVar.getCode(), h.RX.getCode())) {
            code = hVar.getCode() + this.statusCode;
        } else {
            code = hVar.getCode();
        }
        map.put(ERROR_CODE, code);
        String desc = hVar.getDesc();
        String str = this.commandResponse;
        if (str == null) {
            str = "";
        }
        map.put(ERROR_MSG, StringsKt.replace$default(desc, BITS_FIELD, str, false, 4, (Object) null));
        TrackInfo trackInfo = this.trackInfo;
        map.put(DIVERSIFIED_KEY, trackInfo != null ? trackInfo.getDiversifiedKey() : null);
        map.put(RFID_KEY, trackInfo != null ? trackInfo.getRfidData() : null);
        map.put(COMMAND_RESPONSE_CODE, this.commandResponse);
        map.put(MUID, this.mUid);
        map.put(EXCEPTION_TYPE, this.exceptionType);
        map.put(WRITE_STATUS, this.writeStatus);
        return z70.b.a(map, nullReplaceValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogData)) {
            return false;
        }
        LogData logData = (LogData) other;
        return this.event == logData.event && this.errorCode == logData.errorCode && Intrinsics.areEqual(this.statusCode, logData.statusCode) && Intrinsics.areEqual(this.trackInfo, logData.trackInfo) && Intrinsics.areEqual(this.commandResponse, logData.commandResponse) && Intrinsics.areEqual(this.mUid, logData.mUid) && Intrinsics.areEqual(this.exceptionType, logData.exceptionType) && Intrinsics.areEqual(this.errorMessage, logData.errorMessage) && Intrinsics.areEqual(this.writeStatus, logData.writeStatus);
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
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LogData(event=" + this.event + ", errorCode=" + this.errorCode + ", statusCode=" + this.statusCode + ", trackInfo=" + this.trackInfo + ", commandResponse=" + this.commandResponse + ", mUid=" + this.mUid + ", exceptionType=" + this.exceptionType + ", errorMessage=" + this.errorMessage + ", writeStatus=" + this.writeStatus + ")";
    }

    public /* synthetic */ LogData(j jVar, h hVar, Integer num, TrackInfo trackInfo, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, hVar, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : trackInfo, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5);
    }
}
