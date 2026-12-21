package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b9\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R&\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R&\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b)\u0010&\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014R&\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010&\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010\u0014¨\u0006C"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/StateInfo;", "Ljava/io/Serializable;", "startTime", "", "startTimeLabel", "endTime", "endTimeLabel", "title", "location", "description1", "description2", "gradientId", "ashoreTime", "aboardTime", "joinStartTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartTime", "()Ljava/lang/String;", "setStartTime", "(Ljava/lang/String;)V", "getStartTimeLabel", "setStartTimeLabel", "getEndTime", "setEndTime", "getEndTimeLabel", "setEndTimeLabel", "getTitle", "setTitle", "getLocation", "setLocation", "getDescription1", "setDescription1", "getDescription2", "setDescription2", "getGradientId", "setGradientId", "getAshoreTime$annotations", "()V", "getAshoreTime", "setAshoreTime", "getAboardTime$annotations", "getAboardTime", "setAboardTime", "getJoinStartTime$annotations", "getJoinStartTime", "setJoinStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class StateInfo implements Serializable {
    private String aboardTime;
    private String ashoreTime;
    private String description1;
    private String description2;
    private String endTime;
    private String endTimeLabel;
    private String gradientId;
    private String joinStartTime;
    private String location;
    private String startTime;
    private String startTimeLabel;
    private String title;

    public StateInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ StateInfo copy$default(StateInfo stateInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stateInfo.startTime;
        }
        if ((i & 2) != 0) {
            str2 = stateInfo.startTimeLabel;
        }
        if ((i & 4) != 0) {
            str3 = stateInfo.endTime;
        }
        if ((i & 8) != 0) {
            str4 = stateInfo.endTimeLabel;
        }
        if ((i & 16) != 0) {
            str5 = stateInfo.title;
        }
        if ((i & 32) != 0) {
            str6 = stateInfo.location;
        }
        if ((i & 64) != 0) {
            str7 = stateInfo.description1;
        }
        if ((i & 128) != 0) {
            str8 = stateInfo.description2;
        }
        if ((i & 256) != 0) {
            str9 = stateInfo.gradientId;
        }
        if ((i & 512) != 0) {
            str10 = stateInfo.ashoreTime;
        }
        if ((i & 1024) != 0) {
            str11 = stateInfo.aboardTime;
        }
        if ((i & 2048) != 0) {
            str12 = stateInfo.joinStartTime;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return stateInfo.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    @Deprecated(message = "This data point is no longer in use after Release 4.1.0")
    public static /* synthetic */ void getAboardTime$annotations() {
    }

    @Deprecated(message = "This data point is no longer in use after Release 4.1.0")
    public static /* synthetic */ void getAshoreTime$annotations() {
    }

    @Deprecated(message = "This data point is no longer in use after Release 4.1.0")
    public static /* synthetic */ void getJoinStartTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAshoreTime() {
        return this.ashoreTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAboardTime() {
        return this.aboardTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getJoinStartTime() {
        return this.joinStartTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartTimeLabel() {
        return this.startTimeLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndTimeLabel() {
        return this.endTimeLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription2() {
        return this.description2;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGradientId() {
        return this.gradientId;
    }

    public final StateInfo copy(String startTime, String startTimeLabel, String endTime, String endTimeLabel, String title, String location, String description1, String description2, String gradientId, String ashoreTime, String aboardTime, String joinStartTime) {
        return new StateInfo(startTime, startTimeLabel, endTime, endTimeLabel, title, location, description1, description2, gradientId, ashoreTime, aboardTime, joinStartTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateInfo)) {
            return false;
        }
        StateInfo stateInfo = (StateInfo) other;
        return Intrinsics.areEqual(this.startTime, stateInfo.startTime) && Intrinsics.areEqual(this.startTimeLabel, stateInfo.startTimeLabel) && Intrinsics.areEqual(this.endTime, stateInfo.endTime) && Intrinsics.areEqual(this.endTimeLabel, stateInfo.endTimeLabel) && Intrinsics.areEqual(this.title, stateInfo.title) && Intrinsics.areEqual(this.location, stateInfo.location) && Intrinsics.areEqual(this.description1, stateInfo.description1) && Intrinsics.areEqual(this.description2, stateInfo.description2) && Intrinsics.areEqual(this.gradientId, stateInfo.gradientId) && Intrinsics.areEqual(this.ashoreTime, stateInfo.ashoreTime) && Intrinsics.areEqual(this.aboardTime, stateInfo.aboardTime) && Intrinsics.areEqual(this.joinStartTime, stateInfo.joinStartTime);
    }

    public int hashCode() {
        String str = this.startTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startTimeLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endTimeLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.location;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.description1;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.description2;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.gradientId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ashoreTime;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.aboardTime;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.joinStartTime;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "StateInfo(startTime=" + this.startTime + ", startTimeLabel=" + this.startTimeLabel + ", endTime=" + this.endTime + ", endTimeLabel=" + this.endTimeLabel + ", title=" + this.title + ", location=" + this.location + ", description1=" + this.description1 + ", description2=" + this.description2 + ", gradientId=" + this.gradientId + ", ashoreTime=" + this.ashoreTime + ", aboardTime=" + this.aboardTime + ", joinStartTime=" + this.joinStartTime + ")";
    }

    public StateInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.startTime = str;
        this.startTimeLabel = str2;
        this.endTime = str3;
        this.endTimeLabel = str4;
        this.title = str5;
        this.location = str6;
        this.description1 = str7;
        this.description2 = str8;
        this.gradientId = str9;
        this.ashoreTime = str10;
        this.aboardTime = str11;
        this.joinStartTime = str12;
    }

    public /* synthetic */ StateInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12);
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final String getStartTimeLabel() {
        return this.startTimeLabel;
    }

    public final void setStartTimeLabel(String str) {
        this.startTimeLabel = str;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final String getEndTimeLabel() {
        return this.endTimeLabel;
    }

    public final void setEndTimeLabel(String str) {
        this.endTimeLabel = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getLocation() {
        return this.location;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final String getDescription1() {
        return this.description1;
    }

    public final void setDescription1(String str) {
        this.description1 = str;
    }

    public final String getDescription2() {
        return this.description2;
    }

    public final void setDescription2(String str) {
        this.description2 = str;
    }

    public final String getGradientId() {
        return this.gradientId;
    }

    public final void setGradientId(String str) {
        this.gradientId = str;
    }

    public final String getAshoreTime() {
        return this.ashoreTime;
    }

    public final void setAshoreTime(String str) {
        this.ashoreTime = str;
    }

    public final String getAboardTime() {
        return this.aboardTime;
    }

    public final void setAboardTime(String str) {
        this.aboardTime = str;
    }

    public final String getJoinStartTime() {
        return this.joinStartTime;
    }

    public final void setJoinStartTime(String str) {
        this.joinStartTime = str;
    }
}
