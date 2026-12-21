package co.ujet.android.clean.entity.menu.channel;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/VoiceCallChannel;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "<init>", "()V", "", "isScheduleEnabled", "Ljava/lang/Boolean;", "m", "()Ljava/lang/Boolean;", "isInstantEnabled", "k", "", "phoneNumber", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "voicemailReason", "j", "deflectionType", "g", "recordingOption", "i", "voicemailEnabled", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VoiceCallChannel extends Channel {

    @SerializedName("schedule_deflection_type")
    private final String deflectionType;

    @SerializedName("instant_enabled")
    private final Boolean isInstantEnabled;

    @SerializedName("schedule_enabled")
    private final Boolean isScheduleEnabled;

    @SerializedName("phone_number")
    private final String phoneNumber;

    @SerializedName("recording_option")
    private final String recordingOption;

    @SerializedName("voicemail_enabled")
    private final Boolean voicemailEnabled;

    @SerializedName("voicemail_reason")
    private final String voicemailReason;

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDeflectionType() {
        return this.deflectionType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getRecordingOption() {
        return this.recordingOption;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getVoicemailReason() {
        return this.voicemailReason;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getIsInstantEnabled() {
        return this.isInstantEnabled;
    }

    public final boolean l() {
        String str = this.phoneNumber;
        return !(str == null || str.length() == 0);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsScheduleEnabled() {
        return this.isScheduleEnabled;
    }

    public final boolean n() {
        String str = this.voicemailReason;
        return !(str == null || str.length() == 0);
    }
}
