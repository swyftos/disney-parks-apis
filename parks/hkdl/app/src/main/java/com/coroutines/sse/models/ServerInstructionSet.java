package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet;", MMEConstants.EMPTY, "settings", "Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", "license", "Lcom/inmobile/sse/models/ServerInstructionSet$License;", "(Lcom/inmobile/sse/models/ServerInstructionSet$Settings;Lcom/inmobile/sse/models/ServerInstructionSet$License;)V", "getLicense", "()Lcom/inmobile/sse/models/ServerInstructionSet$License;", "getSettings", "()Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "License", "ReplayDetection", "Settings", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class ServerInstructionSet {

    /* JADX INFO: renamed from: р04400440р04400440р, reason: contains not printable characters */
    public static int f8030440044004400440 = 0;

    /* JADX INFO: renamed from: р0440р044004400440р, reason: contains not printable characters */
    public static int f8040440044004400440 = 2;

    /* JADX INFO: renamed from: рр0440р04400440р, reason: contains not printable characters */
    public static int f805044004400440 = 52;

    /* JADX INFO: renamed from: ррр044004400440р, reason: contains not printable characters */
    public static int f806044004400440 = 1;
    private final License license;
    private final Settings settings;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$License;", MMEConstants.EMPTY, "entitlements", MMEConstants.EMPTY, MMEConstants.EMPTY, "expirationDate", MMEConstants.EMPTY, "(Ljava/util/List;J)V", "getEntitlements", "()Ljava/util/List;", "getExpirationDate", "()J", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class License {

        /* JADX INFO: renamed from: р04400440ррр0440, reason: contains not printable characters */
        public static int f807044004400440 = 2;

        /* JADX INFO: renamed from: р0440рррр0440, reason: contains not printable characters */
        public static int f80804400440 = 77;

        /* JADX INFO: renamed from: рр04400440рр0440, reason: contains not printable characters */
        public static int f809044004400440 = 0;

        /* JADX INFO: renamed from: рр0440ррр0440, reason: contains not printable characters */
        public static int f81004400440 = 1;
        private final List<String> entitlements;

        @SerializedName("expiration_date")
        private final long expirationDate;

        public License(List<String> list, long j) {
            Intrinsics.checkNotNullParameter(list, "entitlements");
            this.entitlements = list;
            this.expirationDate = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ License copy$default(License license, List list, long j, int i, Object obj) {
            int i2 = f80804400440;
            if (((f81004400440 + i2) * i2) % f807044004400440 != f809044004400440) {
                int iM88704400440 = m88704400440();
                f80804400440 = iM88704400440;
                f809044004400440 = 2;
                if (((f81004400440 + iM88704400440) * iM88704400440) % f807044004400440 != m886044004400440()) {
                    f80804400440 = m88704400440();
                    f809044004400440 = m88704400440();
                }
            }
            if ((i & 1) != 0) {
                list = license.entitlements;
            }
            if ((i & 2) != 0) {
                j = license.expirationDate;
            }
            return license.copy(list, j);
        }

        /* JADX INFO: renamed from: р044004400440рр0440, reason: contains not printable characters */
        public static int m8850440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: р0440р0440рр0440, reason: contains not printable characters */
        public static int m886044004400440() {
            return 0;
        }

        /* JADX INFO: renamed from: ррр0440рр0440, reason: contains not printable characters */
        public static int m88704400440() {
            return 47;
        }

        public final List<String> component1() {
            int i = f80804400440;
            if ((i * (f81004400440 + i)) % f807044004400440 != 0) {
                f80804400440 = 58;
                f809044004400440 = 39;
            }
            return this.entitlements;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpirationDate() {
            return this.expirationDate;
        }

        public final License copy(List<String> entitlements, long expirationDate) {
            Intrinsics.checkNotNullParameter(entitlements, "entitlements");
            return new License(entitlements, expirationDate);
        }

        public boolean equals(Object other) {
            int i = f80804400440;
            if (((f81004400440 + i) * i) % f807044004400440 != f809044004400440) {
                f80804400440 = 32;
                f809044004400440 = m88704400440();
            }
            if (this == other) {
                return true;
            }
            boolean z = other instanceof License;
            if (((m88704400440() + f81004400440) * m88704400440()) % f807044004400440 != m886044004400440()) {
                f80804400440 = m88704400440();
                f809044004400440 = 72;
            }
            if (!z) {
                return false;
            }
            License license = (License) other;
            return Intrinsics.areEqual(this.entitlements, license.entitlements) && this.expirationDate == license.expirationDate;
        }

        public final List<String> getEntitlements() {
            List<String> list = this.entitlements;
            int i = f80804400440;
            int i2 = f81004400440;
            if (((i + i2) * i) % f807044004400440 != m886044004400440()) {
                f80804400440 = m88704400440();
                f81004400440 = 50;
            }
            if ((i * (i2 + i)) % f807044004400440 != 0) {
                f80804400440 = 96;
                f81004400440 = m88704400440();
            }
            return list;
        }

        public final long getExpirationDate() {
            int i = f80804400440;
            int i2 = f81004400440;
            int i3 = i + i2;
            if (((i2 + i) * i) % f807044004400440 != f809044004400440) {
                f80804400440 = m88704400440();
                f809044004400440 = m88704400440();
            }
            if ((i3 * f80804400440) % f807044004400440 != m886044004400440()) {
                f80804400440 = 21;
                f81004400440 = 51;
            }
            return this.expirationDate;
        }

        public int hashCode() {
            int iM88704400440 = m88704400440();
            int iM8850440044004400440 = iM88704400440 * (m8850440044004400440() + iM88704400440);
            int i = f807044004400440;
            if (iM8850440044004400440 % i != 0) {
                f80804400440 = 85;
                f809044004400440 = 76;
            }
            int i2 = f80804400440;
            if ((i2 * (f81004400440 + i2)) % i != 0) {
                f80804400440 = m88704400440();
                f809044004400440 = m88704400440();
            }
            return (this.entitlements.hashCode() * 31) + Long.hashCode(this.expirationDate);
        }

        public String toString() {
            List<String> list = this.entitlements;
            int i = f80804400440;
            if ((i * (f81004400440 + i)) % f807044004400440 != 0) {
                f80804400440 = 16;
                f809044004400440 = m88704400440();
            }
            return "License(entitlements=" + list + ", expirationDate=" + this.expirationDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", MMEConstants.EMPTY, "status", MMEConstants.EMPTY, "thresholdTime", MMEConstants.EMPTY, "(Ljava/lang/String;J)V", "getStatus", "()Ljava/lang/String;", "getThresholdTime", "()J", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class ReplayDetection {

        /* JADX INFO: renamed from: р04400440р0440р0440, reason: contains not printable characters */
        public static int f8110440044004400440 = 2;

        /* JADX INFO: renamed from: р0440рр0440р0440, reason: contains not printable characters */
        public static int f812044004400440 = 0;

        /* JADX INFO: renamed from: рр0440р0440р0440, reason: contains not printable characters */
        public static int f813044004400440 = 1;

        /* JADX INFO: renamed from: рррр0440р0440, reason: contains not printable characters */
        public static int f81404400440 = 80;
        private final String status;

        @SerializedName("threshold_time")
        private final long thresholdTime;

        public ReplayDetection(String str, long j) {
            Intrinsics.checkNotNullParameter(str, "status");
            this.status = str;
            this.thresholdTime = j;
        }

        public static /* synthetic */ ReplayDetection copy$default(ReplayDetection replayDetection, String str, long j, int i, Object obj) {
            int i2 = f81404400440;
            if ((i2 * (f813044004400440 + i2)) % f8110440044004400440 != 0) {
                f81404400440 = 24;
                f812044004400440 = 11;
            }
            if ((i & 1) != 0) {
                str = replayDetection.status;
            }
            if ((i & 2) != 0) {
                j = replayDetection.thresholdTime;
            }
            return replayDetection.copy(str, j);
        }

        /* JADX INFO: renamed from: р0440р04400440р0440, reason: contains not printable characters */
        public static int m8880440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: рр044004400440р0440, reason: contains not printable characters */
        public static int m8890440044004400440() {
            return 0;
        }

        /* JADX INFO: renamed from: ррр04400440р0440, reason: contains not printable characters */
        public static int m890044004400440() {
            return 42;
        }

        public final String component1() {
            int i = f81404400440;
            if (((f813044004400440 + i) * i) % f8110440044004400440 != f812044004400440) {
                f81404400440 = 21;
                f812044004400440 = m890044004400440();
                int iM890044004400440 = m890044004400440();
                if ((iM890044004400440 * (f813044004400440 + iM890044004400440)) % f8110440044004400440 != 0) {
                    f81404400440 = 63;
                    f812044004400440 = m890044004400440();
                }
            }
            return this.status;
        }

        public final long component2() {
            long j = this.thresholdTime;
            int i = f81404400440;
            if (((f813044004400440 + i) * i) % f8110440044004400440 != f812044004400440) {
                f81404400440 = m890044004400440();
                f812044004400440 = m890044004400440();
                int iM890044004400440 = m890044004400440();
                if ((iM890044004400440 * (f813044004400440 + iM890044004400440)) % f8110440044004400440 != 0) {
                    f81404400440 = m890044004400440();
                    f812044004400440 = 44;
                }
            }
            return j;
        }

        public final ReplayDetection copy(String status, long thresholdTime) {
            Intrinsics.checkNotNullParameter(status, "status");
            ReplayDetection replayDetection = new ReplayDetection(status, thresholdTime);
            int iM8880440044004400440 = f81404400440 + m8880440044004400440();
            int i = f81404400440;
            if ((iM8880440044004400440 * i) % f8110440044004400440 != f812044004400440) {
                if (((i + m8880440044004400440()) * f81404400440) % f8110440044004400440 != m8890440044004400440()) {
                    f81404400440 = 37;
                    f812044004400440 = m890044004400440();
                }
                f81404400440 = 50;
                f812044004400440 = 16;
            }
            return replayDetection;
        }

        public boolean equals(Object other) {
            int i = f81404400440;
            if (((f813044004400440 + i) * i) % f8110440044004400440 != m8890440044004400440()) {
                f81404400440 = 53;
                f812044004400440 = m890044004400440();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReplayDetection)) {
                return false;
            }
            int i2 = f81404400440;
            if ((i2 * (f813044004400440 + i2)) % f8110440044004400440 != 0) {
                f81404400440 = m890044004400440();
                f812044004400440 = 48;
            }
            ReplayDetection replayDetection = (ReplayDetection) other;
            return Intrinsics.areEqual(this.status, replayDetection.status) && this.thresholdTime == replayDetection.thresholdTime;
        }

        public final String getStatus() {
            String str = this.status;
            int i = f81404400440;
            if (((f813044004400440 + i) * i) % f8110440044004400440 != f812044004400440) {
                f81404400440 = m890044004400440();
                int iM890044004400440 = m890044004400440();
                int i2 = f81404400440;
                if ((i2 * (f813044004400440 + i2)) % f8110440044004400440 != 0) {
                    f81404400440 = 68;
                    f812044004400440 = m890044004400440();
                }
                f812044004400440 = iM890044004400440;
            }
            return str;
        }

        public final long getThresholdTime() {
            return this.thresholdTime;
        }

        public int hashCode() {
            int iHashCode = (this.status.hashCode() * 31) + Long.hashCode(this.thresholdTime);
            int iM890044004400440 = m890044004400440();
            if ((iM890044004400440 * (f813044004400440 + iM890044004400440)) % f8110440044004400440 != 0) {
                f81404400440 = m890044004400440();
                f812044004400440 = m890044004400440();
            }
            return iHashCode;
        }

        public String toString() {
            String str = this.status;
            int i = f81404400440;
            if (((f813044004400440 + i) * i) % f8110440044004400440 != f812044004400440) {
                f81404400440 = 78;
                f812044004400440 = m890044004400440();
            }
            String str2 = "ReplayDetection(status=" + str + ", thresholdTime=" + this.thresholdTime + ")";
            if (((f81404400440 + m8880440044004400440()) * f81404400440) % f8110440044004400440 != f812044004400440) {
                f81404400440 = 63;
                f812044004400440 = m890044004400440();
            }
            return str2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", MMEConstants.EMPTY, "disabledLogs", MMEConstants.EMPTY, MMEConstants.EMPTY, "replayDetection", "Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", "sdkDebugLoggingStateEnabled", MMEConstants.EMPTY, "(Ljava/util/List;Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;Z)V", "getDisabledLogs", "()Ljava/util/List;", "getReplayDetection", "()Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", "getSdkDebugLoggingStateEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class Settings {

        /* JADX INFO: renamed from: р04400440рр04400440, reason: contains not printable characters */
        public static int f8150440044004400440 = 72;

        /* JADX INFO: renamed from: р0440ррр04400440, reason: contains not printable characters */
        public static int f816044004400440 = 1;

        /* JADX INFO: renamed from: рр0440рр04400440, reason: contains not printable characters */
        public static int f817044004400440 = 2;

        /* JADX INFO: renamed from: ррр0440р04400440, reason: contains not printable characters */
        public static int f818044004400440;

        @SerializedName("disabled_logs")
        private final List<String> disabledLogs;

        @SerializedName("replay_detection")
        private final ReplayDetection replayDetection;

        @SerializedName("sdk_debug_logging_state_enabled")
        private final boolean sdkDebugLoggingStateEnabled;

        public Settings(List<String> list, ReplayDetection replayDetection, boolean z) {
            Intrinsics.checkNotNullParameter(list, "disabledLogs");
            Intrinsics.checkNotNullParameter(replayDetection, "replayDetection");
            this.disabledLogs = list;
            this.replayDetection = replayDetection;
            this.sdkDebugLoggingStateEnabled = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Settings copy$default(Settings settings, List list, ReplayDetection replayDetection, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = settings.disabledLogs;
            }
            if ((i & 2) != 0) {
                replayDetection = settings.replayDetection;
            }
            if ((i & 4) != 0) {
                z = settings.sdkDebugLoggingStateEnabled;
            }
            return settings.copy(list, replayDetection, z);
        }

        /* JADX INFO: renamed from: р0440044004400440р0440, reason: contains not printable characters */
        public static int m89104400440044004400440() {
            return 6;
        }

        /* JADX INFO: renamed from: р0440р0440р04400440, reason: contains not printable characters */
        public static int m8920440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: рр04400440р04400440, reason: contains not printable characters */
        public static int m8930440044004400440() {
            return 2;
        }

        /* JADX INFO: renamed from: ррррр04400440, reason: contains not printable characters */
        public static int m89404400440() {
            return 0;
        }

        public final List<String> component1() {
            if (((m89104400440044004400440() + f816044004400440) * m89104400440044004400440()) % f817044004400440 != f818044004400440) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = 0;
            }
            return this.disabledLogs;
        }

        public final ReplayDetection component2() {
            ReplayDetection replayDetection = this.replayDetection;
            int iM89104400440044004400440 = m89104400440044004400440();
            int i = f816044004400440;
            int i2 = iM89104400440044004400440 * (iM89104400440044004400440 + i);
            int i3 = f817044004400440;
            int i4 = f8150440044004400440;
            if ((i4 * (i + i4)) % i3 != 0) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = 28;
            }
            if (i2 % i3 != 0) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = 59;
            }
            return replayDetection;
        }

        public final boolean component3() {
            boolean z = this.sdkDebugLoggingStateEnabled;
            if (((m89104400440044004400440() + f816044004400440) * m89104400440044004400440()) % f817044004400440 != f818044004400440) {
                f8150440044004400440 = 58;
                f818044004400440 = 36;
            }
            return z;
        }

        public final Settings copy(List<String> disabledLogs, ReplayDetection replayDetection, boolean sdkDebugLoggingStateEnabled) {
            Intrinsics.checkNotNullParameter(disabledLogs, "disabledLogs");
            Intrinsics.checkNotNullParameter(replayDetection, "replayDetection");
            Settings settings = new Settings(disabledLogs, replayDetection, sdkDebugLoggingStateEnabled);
            int iM89104400440044004400440 = m89104400440044004400440();
            if ((iM89104400440044004400440 * (f816044004400440 + iM89104400440044004400440)) % f817044004400440 != 0) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = m89104400440044004400440();
            }
            return settings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                if (((m89104400440044004400440() + f816044004400440) * m89104400440044004400440()) % f817044004400440 != f818044004400440) {
                    f8150440044004400440 = 88;
                    f818044004400440 = 57;
                }
                return true;
            }
            if (other instanceof Settings) {
                Settings settings = (Settings) other;
                return Intrinsics.areEqual(this.disabledLogs, settings.disabledLogs) && Intrinsics.areEqual(this.replayDetection, settings.replayDetection) && this.sdkDebugLoggingStateEnabled == settings.sdkDebugLoggingStateEnabled;
            }
            if (((m89104400440044004400440() + f816044004400440) * m89104400440044004400440()) % m8930440044004400440() != f818044004400440) {
                f8150440044004400440 = 4;
                f818044004400440 = m89104400440044004400440();
            }
            return false;
        }

        public final List<String> getDisabledLogs() {
            int i = f8150440044004400440;
            if (((f816044004400440 + i) * i) % f817044004400440 != f818044004400440) {
                f8150440044004400440 = 8;
                f818044004400440 = m89104400440044004400440();
            }
            List<String> list = this.disabledLogs;
            if (((m89104400440044004400440() + f816044004400440) * m89104400440044004400440()) % f817044004400440 != m89404400440()) {
                f816044004400440 = m89104400440044004400440();
            }
            return list;
        }

        public final ReplayDetection getReplayDetection() {
            int i = f8150440044004400440;
            if (((f816044004400440 + i) * i) % f817044004400440 != f818044004400440) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = m89104400440044004400440();
            }
            ReplayDetection replayDetection = this.replayDetection;
            int i2 = f8150440044004400440;
            if ((i2 * (f816044004400440 + i2)) % f817044004400440 != 0) {
                f8150440044004400440 = 29;
                f818044004400440 = m89104400440044004400440();
            }
            return replayDetection;
        }

        public final boolean getSdkDebugLoggingStateEnabled() {
            boolean z = this.sdkDebugLoggingStateEnabled;
            int i = f8150440044004400440;
            int iM8920440044004400440 = i * (m8920440044004400440() + i);
            int i2 = f8150440044004400440;
            if (((f816044004400440 + i2) * i2) % f817044004400440 != f818044004400440) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = 64;
            }
            if (iM8920440044004400440 % m8930440044004400440() != 0) {
                f8150440044004400440 = 66;
                f818044004400440 = m89104400440044004400440();
            }
            return z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        public int hashCode() {
            int iHashCode = (this.disabledLogs.hashCode() * 31) + this.replayDetection.hashCode();
            int i = f8150440044004400440;
            if ((i * (f816044004400440 + i)) % f817044004400440 != 0) {
                f8150440044004400440 = 34;
                f818044004400440 = m89104400440044004400440();
            }
            int i2 = iHashCode * 31;
            boolean z = this.sdkDebugLoggingStateEnabled;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            ?? r0 = i2 + r3;
            int i3 = f8150440044004400440;
            if ((i3 * (f816044004400440 + i3)) % f817044004400440 != 0) {
                f8150440044004400440 = m89104400440044004400440();
                f818044004400440 = 46;
            }
            return r0;
        }

        public String toString() {
            int i = f8150440044004400440;
            if ((i * (f816044004400440 + i)) % f817044004400440 != 0) {
                f8150440044004400440 = 75;
                f818044004400440 = 72;
            }
            return "Settings(disabledLogs=" + this.disabledLogs + ", replayDetection=" + this.replayDetection + ", sdkDebugLoggingStateEnabled=" + this.sdkDebugLoggingStateEnabled + ")";
        }
    }

    public ServerInstructionSet(Settings settings, License license) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(license, "license");
        this.settings = settings;
        this.license = license;
    }

    public static /* synthetic */ ServerInstructionSet copy$default(ServerInstructionSet serverInstructionSet, Settings settings, License license, int i, Object obj) {
        if ((i & 1) != 0) {
            settings = serverInstructionSet.settings;
        }
        int i2 = f805044004400440;
        int i3 = f806044004400440;
        if (((i2 + i3) * i2) % m88204400440044004400440() != 0) {
            f805044004400440 = 28;
            f8030440044004400440 = 61;
        }
        if (((i2 + i3) * f805044004400440) % f8040440044004400440 != f8030440044004400440) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 62;
        }
        if ((i & 2) != 0) {
            license = serverInstructionSet.license;
        }
        return serverInstructionSet.copy(settings, license);
    }

    /* JADX INFO: renamed from: р04400440044004400440р, reason: contains not printable characters */
    public static int m88204400440044004400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рр0440044004400440р, reason: contains not printable characters */
    public static int m8830440044004400440() {
        return 89;
    }

    /* JADX INFO: renamed from: рррррр0440, reason: contains not printable characters */
    public static int m8840440() {
        return 1;
    }

    public final Settings component1() {
        int i = f805044004400440;
        if (((f806044004400440 + i) * i) % m88204400440044004400440() != f8030440044004400440) {
            f805044004400440 = 29;
            f8030440044004400440 = m8830440044004400440();
        }
        return this.settings;
    }

    public final License component2() {
        int iM8840440 = (f805044004400440 + m8840440()) * f805044004400440;
        int i = f8040440044004400440;
        if (iM8840440 % i != f8030440044004400440) {
            f805044004400440 = 11;
            f8030440044004400440 = 77;
        }
        License license = this.license;
        int i2 = f805044004400440;
        if ((i2 * (f806044004400440 + i2)) % i != 0) {
            f805044004400440 = 42;
            f8030440044004400440 = 77;
        }
        return license;
    }

    public final ServerInstructionSet copy(Settings settings, License license) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(license, "license");
        ServerInstructionSet serverInstructionSet = new ServerInstructionSet(settings, license);
        int i = f805044004400440;
        if ((i * (f806044004400440 + i)) % m88204400440044004400440() != 0) {
            int i2 = f805044004400440;
            if (((f806044004400440 + i2) * i2) % f8040440044004400440 != f8030440044004400440) {
                f805044004400440 = 42;
                f8030440044004400440 = m8830440044004400440();
            }
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = m8830440044004400440();
        }
        return serverInstructionSet;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerInstructionSet)) {
            return false;
        }
        ServerInstructionSet serverInstructionSet = (ServerInstructionSet) other;
        if (Intrinsics.areEqual(this.settings, serverInstructionSet.settings)) {
            return Intrinsics.areEqual(this.license, serverInstructionSet.license);
        }
        int i = f805044004400440;
        int i2 = f806044004400440 + i;
        int iM8840440 = (m8840440() + i) * i;
        int i3 = f8040440044004400440;
        if (iM8840440 % i3 != 0) {
            f805044004400440 = 73;
            f8030440044004400440 = 17;
        }
        if ((i2 * i) % i3 != f8030440044004400440) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 46;
        }
        return false;
    }

    public final License getLicense() {
        return this.license;
    }

    public final Settings getSettings() {
        int i = f805044004400440;
        int i2 = f806044004400440;
        int i3 = (i + i2) * i;
        int i4 = f8040440044004400440;
        if (i3 % i4 != f8030440044004400440) {
            f805044004400440 = 15;
            f8030440044004400440 = 98;
        }
        Settings settings = this.settings;
        int i5 = f805044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = m8830440044004400440();
        }
        return settings;
    }

    public int hashCode() {
        int iHashCode = this.settings.hashCode();
        int i = f805044004400440;
        if ((i * (f806044004400440 + i)) % f8040440044004400440 != 0) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 76;
        }
        int i2 = iHashCode * 31;
        License license = this.license;
        int i3 = f805044004400440;
        if ((i3 * (f806044004400440 + i3)) % f8040440044004400440 != 0) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 3;
        }
        return i2 + license.hashCode();
    }

    public String toString() {
        Settings settings = this.settings;
        int i = f805044004400440;
        if (((f806044004400440 + i) * i) % f8040440044004400440 != 0) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 40;
        }
        if (((i + f806044004400440) * f805044004400440) % f8040440044004400440 != f8030440044004400440) {
            f805044004400440 = m8830440044004400440();
            f8030440044004400440 = 79;
        }
        return "ServerInstructionSet(settings=" + settings + ", license=" + this.license + ")";
    }
}
