package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "", "messageId", "", "time", "messageIdhistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getMessageIdhistory", "getTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HeaderDataAntiReplay {

    /* JADX INFO: renamed from: Ѡ04600460Ѡ0460Ѡ0460, reason: contains not printable characters */
    public static int f7290460046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ04600460Ѡ0460, reason: contains not printable characters */
    public static int f7300460046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ0460Ѡ0460Ѡ0460, reason: contains not printable characters */
    public static int f731046004600460 = 27;

    /* JADX INFO: renamed from: ѠѠѠ04600460Ѡ0460, reason: contains not printable characters */
    public static int f732046004600460 = 1;

    @SerializedName("messageId")
    @NotNull
    private final String messageId;

    @SerializedName("messageId-history")
    @NotNull
    private final String messageIdhistory;

    @SerializedName("time")
    @NotNull
    private final String time;

    public HeaderDataAntiReplay(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        Intrinsics.checkNotNullParameter(str2, "time");
        Intrinsics.checkNotNullParameter(str3, "messageIdhistory");
        this.messageId = str;
        this.time = str2;
        this.messageIdhistory = str3;
    }

    public static /* synthetic */ HeaderDataAntiReplay copy$default(HeaderDataAntiReplay headerDataAntiReplay, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = headerDataAntiReplay.messageId;
        }
        if ((i & 2) != 0) {
            str2 = headerDataAntiReplay.time;
        }
        if ((i & 4) != 0) {
            str3 = headerDataAntiReplay.messageIdhistory;
        }
        int i2 = f731046004600460;
        if (((f732046004600460 + i2) * i2) % f7300460046004600460 != f7290460046004600460) {
            f731046004600460 = 87;
            f7290460046004600460 = m11330460046004600460();
        }
        HeaderDataAntiReplay headerDataAntiReplayCopy = headerDataAntiReplay.copy(str, str2, str3);
        int i3 = f731046004600460;
        if (((f732046004600460 + i3) * i3) % m113404600460() != m113104600460046004600460()) {
            f731046004600460 = 75;
            f7290460046004600460 = 41;
        }
        return headerDataAntiReplayCopy;
    }

    /* JADX INFO: renamed from: Ѡ0460046004600460Ѡ0460, reason: contains not printable characters */
    public static int m113104600460046004600460() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠѠ04600460, reason: contains not printable characters */
    public static int m1132046004600460() {
        return 1;
    }

    /* JADX INFO: renamed from: ѠѠ046004600460Ѡ0460, reason: contains not printable characters */
    public static int m11330460046004600460() {
        return 52;
    }

    /* JADX INFO: renamed from: ѠѠѠѠѠ04600460, reason: contains not printable characters */
    public static int m113404600460() {
        return 2;
    }

    @NotNull
    public final String component1() {
        String str = this.messageId;
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % f7300460046004600460 != 0) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = m11330460046004600460();
        }
        if ((i * (f732046004600460 + i)) % f7300460046004600460 != 0) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = 64;
        }
        return str;
    }

    @NotNull
    public final String component2() {
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % f7300460046004600460 != m113104600460046004600460()) {
            f731046004600460 = 79;
            f7290460046004600460 = 89;
        }
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessageIdhistory() {
        return this.messageIdhistory;
    }

    @NotNull
    public final HeaderDataAntiReplay copy(@NotNull String messageId, @NotNull String time, @NotNull String messageIdhistory) {
        int i = f731046004600460;
        if ((i * (f732046004600460 + i)) % f7300460046004600460 != 0) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = m11330460046004600460();
        }
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(messageIdhistory, "messageIdhistory");
        if (((m11330460046004600460() + f732046004600460) * m11330460046004600460()) % f7300460046004600460 != f7290460046004600460) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = 52;
        }
        return new HeaderDataAntiReplay(messageId, time, messageIdhistory);
    }

    public boolean equals(@Nullable Object other) {
        int iM11330460046004600460 = m11330460046004600460();
        if ((iM11330460046004600460 * (f732046004600460 + iM11330460046004600460)) % f7300460046004600460 != 0) {
            f731046004600460 = 95;
            f7290460046004600460 = m11330460046004600460();
        }
        if (this != other) {
            if (!(other instanceof HeaderDataAntiReplay)) {
                return false;
            }
            HeaderDataAntiReplay headerDataAntiReplay = (HeaderDataAntiReplay) other;
            return Intrinsics.areEqual(this.messageId, headerDataAntiReplay.messageId) && Intrinsics.areEqual(this.time, headerDataAntiReplay.time) && Intrinsics.areEqual(this.messageIdhistory, headerDataAntiReplay.messageIdhistory);
        }
        int i = f731046004600460;
        if ((i * (m1132046004600460() + i)) % f7300460046004600460 != 0) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = 47;
        }
        return true;
    }

    @NotNull
    public final String getMessageId() {
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % f7300460046004600460 != f7290460046004600460) {
            f731046004600460 = 71;
            f7290460046004600460 = m11330460046004600460();
        }
        return this.messageId;
    }

    @NotNull
    public final String getMessageIdhistory() {
        String str = this.messageIdhistory;
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % m113404600460() != m113104600460046004600460()) {
            f731046004600460 = m11330460046004600460();
            f7290460046004600460 = 5;
        }
        return str;
    }

    @NotNull
    public final String getTime() {
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % f7300460046004600460 != f7290460046004600460) {
            f731046004600460 = m11330460046004600460();
            int iM11330460046004600460 = m11330460046004600460();
            f7290460046004600460 = iM11330460046004600460;
            int i2 = f731046004600460;
            if (((f732046004600460 + i2) * i2) % f7300460046004600460 != iM11330460046004600460) {
                f731046004600460 = m11330460046004600460();
                f7290460046004600460 = m11330460046004600460();
            }
        }
        return this.time;
    }

    public int hashCode() {
        int i = f731046004600460;
        if (((f732046004600460 + i) * i) % f7300460046004600460 != f7290460046004600460) {
            f731046004600460 = 22;
            f7290460046004600460 = 43;
        }
        int iHashCode = this.messageId.hashCode() * 31;
        String str = this.time;
        int i2 = f731046004600460;
        if (((f732046004600460 + i2) * i2) % m113404600460() != f7290460046004600460) {
            f731046004600460 = 6;
            f7290460046004600460 = 38;
        }
        return ((iHashCode + str.hashCode()) * 31) + this.messageIdhistory.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.messageId;
        String str2 = this.time;
        int iM1132046004600460 = (f731046004600460 + m1132046004600460()) * f731046004600460;
        int i = f7300460046004600460;
        if (iM1132046004600460 % i != f7290460046004600460) {
            f731046004600460 = 13;
            f7290460046004600460 = 8;
        }
        String str3 = this.messageIdhistory;
        int i2 = f731046004600460;
        if (((f732046004600460 + i2) * i2) % i != f7290460046004600460) {
            f731046004600460 = 58;
            f7290460046004600460 = 20;
        }
        return "HeaderDataAntiReplay(messageId=" + str + ", time=" + str2 + ", messageIdhistory=" + str3 + ")";
    }

    public /* synthetic */ HeaderDataAntiReplay(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "N/A" : str3);
    }
}
