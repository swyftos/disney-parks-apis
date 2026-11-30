package com.coroutines.sse.models;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet;", "", "settings", "Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", "license", "Lcom/inmobile/sse/models/ServerInstructionSet$License;", "(Lcom/inmobile/sse/models/ServerInstructionSet$Settings;Lcom/inmobile/sse/models/ServerInstructionSet$License;)V", "getLicense", "()Lcom/inmobile/sse/models/ServerInstructionSet$License;", "getSettings", "()Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "License", "ReplayDetection", "Settings", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ServerInstructionSet {

    /* JADX INFO: renamed from: р04400440р04400440р, reason: contains not printable characters */
    public static int f8440440044004400440 = 0;

    /* JADX INFO: renamed from: р0440р044004400440р, reason: contains not printable characters */
    public static int f8450440044004400440 = 2;

    /* JADX INFO: renamed from: рр0440р04400440р, reason: contains not printable characters */
    public static int f846044004400440 = 52;

    /* JADX INFO: renamed from: ррр044004400440р, reason: contains not printable characters */
    public static int f847044004400440 = 1;

    @NotNull
    private final License license;

    @NotNull
    private final Settings settings;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$License;", "", "entitlements", "", "", "expirationDate", "", "(Ljava/util/List;J)V", "getEntitlements", "()Ljava/util/List;", "getExpirationDate", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class License {

        /* JADX INFO: renamed from: р04400440ррр0440, reason: contains not printable characters */
        public static int f848044004400440 = 2;

        /* JADX INFO: renamed from: р0440рррр0440, reason: contains not printable characters */
        public static int f84904400440 = 77;

        /* JADX INFO: renamed from: рр04400440рр0440, reason: contains not printable characters */
        public static int f850044004400440 = 0;

        /* JADX INFO: renamed from: рр0440ррр0440, reason: contains not printable characters */
        public static int f85104400440 = 1;

        @NotNull
        private final List<String> entitlements;

        @SerializedName("expiration_date")
        private final long expirationDate;

        public License(@NotNull List<String> list, long j) {
            Intrinsics.checkNotNullParameter(list, "entitlements");
            this.entitlements = list;
            this.expirationDate = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ License copy$default(License license, List list, long j, int i, Object obj) {
            int i2 = f84904400440;
            if (((f85104400440 + i2) * i2) % f848044004400440 != f850044004400440) {
                int iM132504400440 = m132504400440();
                f84904400440 = iM132504400440;
                f850044004400440 = 2;
                if (((f85104400440 + iM132504400440) * iM132504400440) % f848044004400440 != m1324044004400440()) {
                    f84904400440 = m132504400440();
                    f850044004400440 = m132504400440();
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
        public static int m13230440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: р0440р0440рр0440, reason: contains not printable characters */
        public static int m1324044004400440() {
            return 0;
        }

        /* JADX INFO: renamed from: ррр0440рр0440, reason: contains not printable characters */
        public static int m132504400440() {
            return 47;
        }

        @NotNull
        public final List<String> component1() {
            int i = f84904400440;
            if ((i * (f85104400440 + i)) % f848044004400440 != 0) {
                f84904400440 = 58;
                f850044004400440 = 39;
            }
            return this.entitlements;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpirationDate() {
            return this.expirationDate;
        }

        @NotNull
        public final License copy(@NotNull List<String> entitlements, long expirationDate) {
            Intrinsics.checkNotNullParameter(entitlements, "entitlements");
            return new License(entitlements, expirationDate);
        }

        public boolean equals(@Nullable Object other) {
            int i = f84904400440;
            if (((f85104400440 + i) * i) % f848044004400440 != f850044004400440) {
                f84904400440 = 32;
                f850044004400440 = m132504400440();
            }
            if (this == other) {
                return true;
            }
            boolean z = other instanceof License;
            if (((m132504400440() + f85104400440) * m132504400440()) % f848044004400440 != m1324044004400440()) {
                f84904400440 = m132504400440();
                f850044004400440 = 72;
            }
            if (!z) {
                return false;
            }
            License license = (License) other;
            return Intrinsics.areEqual(this.entitlements, license.entitlements) && this.expirationDate == license.expirationDate;
        }

        @NotNull
        public final List<String> getEntitlements() {
            List<String> list = this.entitlements;
            int i = f84904400440;
            int i2 = f85104400440;
            if (((i + i2) * i) % f848044004400440 != m1324044004400440()) {
                f84904400440 = m132504400440();
                f85104400440 = 50;
            }
            if ((i * (i2 + i)) % f848044004400440 != 0) {
                f84904400440 = 96;
                f85104400440 = m132504400440();
            }
            return list;
        }

        public final long getExpirationDate() {
            int i = f84904400440;
            int i2 = f85104400440;
            int i3 = i + i2;
            if (((i2 + i) * i) % f848044004400440 != f850044004400440) {
                f84904400440 = m132504400440();
                f850044004400440 = m132504400440();
            }
            if ((i3 * f84904400440) % f848044004400440 != m1324044004400440()) {
                f84904400440 = 21;
                f85104400440 = 51;
            }
            return this.expirationDate;
        }

        public int hashCode() {
            int iM132504400440 = m132504400440();
            int iM13230440044004400440 = iM132504400440 * (m13230440044004400440() + iM132504400440);
            int i = f848044004400440;
            if (iM13230440044004400440 % i != 0) {
                f84904400440 = 85;
                f850044004400440 = 76;
            }
            int i2 = f84904400440;
            if ((i2 * (f85104400440 + i2)) % i != 0) {
                f84904400440 = m132504400440();
                f850044004400440 = m132504400440();
            }
            return (this.entitlements.hashCode() * 31) + Long.hashCode(this.expirationDate);
        }

        @NotNull
        public String toString() {
            List<String> list = this.entitlements;
            int i = f84904400440;
            if ((i * (f85104400440 + i)) % f848044004400440 != 0) {
                f84904400440 = 16;
                f850044004400440 = m132504400440();
            }
            return "License(entitlements=" + list + ", expirationDate=" + this.expirationDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", "", SelfEncodeViewModel.ENCODE_STATUS, "", "thresholdTime", "", "(Ljava/lang/String;J)V", "getStatus", "()Ljava/lang/String;", "getThresholdTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ReplayDetection {

        /* JADX INFO: renamed from: р04400440р0440р0440, reason: contains not printable characters */
        public static int f8520440044004400440 = 2;

        /* JADX INFO: renamed from: р0440рр0440р0440, reason: contains not printable characters */
        public static int f853044004400440 = 0;

        /* JADX INFO: renamed from: рр0440р0440р0440, reason: contains not printable characters */
        public static int f854044004400440 = 1;

        /* JADX INFO: renamed from: рррр0440р0440, reason: contains not printable characters */
        public static int f85504400440 = 80;

        @NotNull
        private final String status;

        @SerializedName("threshold_time")
        private final long thresholdTime;

        public ReplayDetection(@NotNull String str, long j) {
            Intrinsics.checkNotNullParameter(str, SelfEncodeViewModel.ENCODE_STATUS);
            this.status = str;
            this.thresholdTime = j;
        }

        public static /* synthetic */ ReplayDetection copy$default(ReplayDetection replayDetection, String str, long j, int i, Object obj) {
            int i2 = f85504400440;
            if ((i2 * (f854044004400440 + i2)) % f8520440044004400440 != 0) {
                f85504400440 = 24;
                f853044004400440 = 11;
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
        public static int m13260440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: рр044004400440р0440, reason: contains not printable characters */
        public static int m13270440044004400440() {
            return 0;
        }

        /* JADX INFO: renamed from: ррр04400440р0440, reason: contains not printable characters */
        public static int m1328044004400440() {
            return 42;
        }

        @NotNull
        public final String component1() {
            int i = f85504400440;
            if (((f854044004400440 + i) * i) % f8520440044004400440 != f853044004400440) {
                f85504400440 = 21;
                f853044004400440 = m1328044004400440();
                int iM1328044004400440 = m1328044004400440();
                if ((iM1328044004400440 * (f854044004400440 + iM1328044004400440)) % f8520440044004400440 != 0) {
                    f85504400440 = 63;
                    f853044004400440 = m1328044004400440();
                }
            }
            return this.status;
        }

        public final long component2() {
            long j = this.thresholdTime;
            int i = f85504400440;
            if (((f854044004400440 + i) * i) % f8520440044004400440 != f853044004400440) {
                f85504400440 = m1328044004400440();
                f853044004400440 = m1328044004400440();
                int iM1328044004400440 = m1328044004400440();
                if ((iM1328044004400440 * (f854044004400440 + iM1328044004400440)) % f8520440044004400440 != 0) {
                    f85504400440 = m1328044004400440();
                    f853044004400440 = 44;
                }
            }
            return j;
        }

        @NotNull
        public final ReplayDetection copy(@NotNull String status, long thresholdTime) {
            Intrinsics.checkNotNullParameter(status, SelfEncodeViewModel.ENCODE_STATUS);
            ReplayDetection replayDetection = new ReplayDetection(status, thresholdTime);
            int iM13260440044004400440 = f85504400440 + m13260440044004400440();
            int i = f85504400440;
            if ((iM13260440044004400440 * i) % f8520440044004400440 != f853044004400440) {
                if (((i + m13260440044004400440()) * f85504400440) % f8520440044004400440 != m13270440044004400440()) {
                    f85504400440 = 37;
                    f853044004400440 = m1328044004400440();
                }
                f85504400440 = 50;
                f853044004400440 = 16;
            }
            return replayDetection;
        }

        public boolean equals(@Nullable Object other) {
            int i = f85504400440;
            if (((f854044004400440 + i) * i) % f8520440044004400440 != m13270440044004400440()) {
                f85504400440 = 53;
                f853044004400440 = m1328044004400440();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReplayDetection)) {
                return false;
            }
            int i2 = f85504400440;
            if ((i2 * (f854044004400440 + i2)) % f8520440044004400440 != 0) {
                f85504400440 = m1328044004400440();
                f853044004400440 = 48;
            }
            ReplayDetection replayDetection = (ReplayDetection) other;
            return Intrinsics.areEqual(this.status, replayDetection.status) && this.thresholdTime == replayDetection.thresholdTime;
        }

        @NotNull
        public final String getStatus() {
            String str = this.status;
            int i = f85504400440;
            if (((f854044004400440 + i) * i) % f8520440044004400440 != f853044004400440) {
                f85504400440 = m1328044004400440();
                int iM1328044004400440 = m1328044004400440();
                int i2 = f85504400440;
                if ((i2 * (f854044004400440 + i2)) % f8520440044004400440 != 0) {
                    f85504400440 = 68;
                    f853044004400440 = m1328044004400440();
                }
                f853044004400440 = iM1328044004400440;
            }
            return str;
        }

        public final long getThresholdTime() {
            return this.thresholdTime;
        }

        public int hashCode() {
            int iHashCode = (this.status.hashCode() * 31) + Long.hashCode(this.thresholdTime);
            int iM1328044004400440 = m1328044004400440();
            if ((iM1328044004400440 * (f854044004400440 + iM1328044004400440)) % f8520440044004400440 != 0) {
                f85504400440 = m1328044004400440();
                f853044004400440 = m1328044004400440();
            }
            return iHashCode;
        }

        @NotNull
        public String toString() {
            String str = this.status;
            int i = f85504400440;
            if (((f854044004400440 + i) * i) % f8520440044004400440 != f853044004400440) {
                f85504400440 = 78;
                f853044004400440 = m1328044004400440();
            }
            String str2 = "ReplayDetection(status=" + str + ", thresholdTime=" + this.thresholdTime + ")";
            if (((f85504400440 + m13260440044004400440()) * f85504400440) % f8520440044004400440 != f853044004400440) {
                f85504400440 = 63;
                f853044004400440 = m1328044004400440();
            }
            return str2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/ServerInstructionSet$Settings;", "", "disabledLogs", "", "", "replayDetection", "Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", "sdkDebugLoggingStateEnabled", "", "(Ljava/util/List;Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;Z)V", "getDisabledLogs", "()Ljava/util/List;", "getReplayDetection", "()Lcom/inmobile/sse/models/ServerInstructionSet$ReplayDetection;", "getSdkDebugLoggingStateEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Settings {

        /* JADX INFO: renamed from: р04400440рр04400440, reason: contains not printable characters */
        public static int f8560440044004400440 = 72;

        /* JADX INFO: renamed from: р0440ррр04400440, reason: contains not printable characters */
        public static int f857044004400440 = 1;

        /* JADX INFO: renamed from: рр0440рр04400440, reason: contains not printable characters */
        public static int f858044004400440 = 2;

        /* JADX INFO: renamed from: ррр0440р04400440, reason: contains not printable characters */
        public static int f859044004400440;

        @SerializedName("disabled_logs")
        @NotNull
        private final List<String> disabledLogs;

        @SerializedName("replay_detection")
        @NotNull
        private final ReplayDetection replayDetection;

        @SerializedName("sdk_debug_logging_state_enabled")
        private final boolean sdkDebugLoggingStateEnabled;

        public Settings(@NotNull List<String> list, @NotNull ReplayDetection replayDetection, boolean z) {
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
        public static int m132904400440044004400440() {
            return 6;
        }

        /* JADX INFO: renamed from: р0440р0440р04400440, reason: contains not printable characters */
        public static int m13300440044004400440() {
            return 1;
        }

        /* JADX INFO: renamed from: рр04400440р04400440, reason: contains not printable characters */
        public static int m13310440044004400440() {
            return 2;
        }

        /* JADX INFO: renamed from: ррррр04400440, reason: contains not printable characters */
        public static int m133204400440() {
            return 0;
        }

        @NotNull
        public final List<String> component1() {
            if (((m132904400440044004400440() + f857044004400440) * m132904400440044004400440()) % f858044004400440 != f859044004400440) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = 0;
            }
            return this.disabledLogs;
        }

        @NotNull
        public final ReplayDetection component2() {
            ReplayDetection replayDetection = this.replayDetection;
            int iM132904400440044004400440 = m132904400440044004400440();
            int i = f857044004400440;
            int i2 = iM132904400440044004400440 * (iM132904400440044004400440 + i);
            int i3 = f858044004400440;
            int i4 = f8560440044004400440;
            if ((i4 * (i + i4)) % i3 != 0) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = 28;
            }
            if (i2 % i3 != 0) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = 59;
            }
            return replayDetection;
        }

        public final boolean component3() {
            boolean z = this.sdkDebugLoggingStateEnabled;
            if (((m132904400440044004400440() + f857044004400440) * m132904400440044004400440()) % f858044004400440 != f859044004400440) {
                f8560440044004400440 = 58;
                f859044004400440 = 36;
            }
            return z;
        }

        @NotNull
        public final Settings copy(@NotNull List<String> disabledLogs, @NotNull ReplayDetection replayDetection, boolean sdkDebugLoggingStateEnabled) {
            Intrinsics.checkNotNullParameter(disabledLogs, "disabledLogs");
            Intrinsics.checkNotNullParameter(replayDetection, "replayDetection");
            Settings settings = new Settings(disabledLogs, replayDetection, sdkDebugLoggingStateEnabled);
            int iM132904400440044004400440 = m132904400440044004400440();
            if ((iM132904400440044004400440 * (f857044004400440 + iM132904400440044004400440)) % f858044004400440 != 0) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = m132904400440044004400440();
            }
            return settings;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                if (((m132904400440044004400440() + f857044004400440) * m132904400440044004400440()) % f858044004400440 != f859044004400440) {
                    f8560440044004400440 = 88;
                    f859044004400440 = 57;
                }
                return true;
            }
            if (other instanceof Settings) {
                Settings settings = (Settings) other;
                return Intrinsics.areEqual(this.disabledLogs, settings.disabledLogs) && Intrinsics.areEqual(this.replayDetection, settings.replayDetection) && this.sdkDebugLoggingStateEnabled == settings.sdkDebugLoggingStateEnabled;
            }
            if (((m132904400440044004400440() + f857044004400440) * m132904400440044004400440()) % m13310440044004400440() != f859044004400440) {
                f8560440044004400440 = 4;
                f859044004400440 = m132904400440044004400440();
            }
            return false;
        }

        @NotNull
        public final List<String> getDisabledLogs() {
            int i = f8560440044004400440;
            if (((f857044004400440 + i) * i) % f858044004400440 != f859044004400440) {
                f8560440044004400440 = 8;
                f859044004400440 = m132904400440044004400440();
            }
            List<String> list = this.disabledLogs;
            if (((m132904400440044004400440() + f857044004400440) * m132904400440044004400440()) % f858044004400440 != m133204400440()) {
                f857044004400440 = m132904400440044004400440();
            }
            return list;
        }

        @NotNull
        public final ReplayDetection getReplayDetection() {
            int i = f8560440044004400440;
            if (((f857044004400440 + i) * i) % f858044004400440 != f859044004400440) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = m132904400440044004400440();
            }
            ReplayDetection replayDetection = this.replayDetection;
            int i2 = f8560440044004400440;
            if ((i2 * (f857044004400440 + i2)) % f858044004400440 != 0) {
                f8560440044004400440 = 29;
                f859044004400440 = m132904400440044004400440();
            }
            return replayDetection;
        }

        public final boolean getSdkDebugLoggingStateEnabled() {
            boolean z = this.sdkDebugLoggingStateEnabled;
            int i = f8560440044004400440;
            int iM13300440044004400440 = i * (m13300440044004400440() + i);
            int i2 = f8560440044004400440;
            if (((f857044004400440 + i2) * i2) % f858044004400440 != f859044004400440) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = 64;
            }
            if (iM13300440044004400440 % m13310440044004400440() != 0) {
                f8560440044004400440 = 66;
                f859044004400440 = m132904400440044004400440();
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
            int i = f8560440044004400440;
            if ((i * (f857044004400440 + i)) % f858044004400440 != 0) {
                f8560440044004400440 = 34;
                f859044004400440 = m132904400440044004400440();
            }
            int i2 = iHashCode * 31;
            boolean z = this.sdkDebugLoggingStateEnabled;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            ?? r0 = i2 + r3;
            int i3 = f8560440044004400440;
            if ((i3 * (f857044004400440 + i3)) % f858044004400440 != 0) {
                f8560440044004400440 = m132904400440044004400440();
                f859044004400440 = 46;
            }
            return r0;
        }

        @NotNull
        public String toString() {
            int i = f8560440044004400440;
            if ((i * (f857044004400440 + i)) % f858044004400440 != 0) {
                f8560440044004400440 = 75;
                f859044004400440 = 72;
            }
            return "Settings(disabledLogs=" + this.disabledLogs + ", replayDetection=" + this.replayDetection + ", sdkDebugLoggingStateEnabled=" + this.sdkDebugLoggingStateEnabled + ")";
        }
    }

    public ServerInstructionSet(@NotNull Settings settings, @NotNull License license) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(license, "license");
        this.settings = settings;
        this.license = license;
    }

    public static /* synthetic */ ServerInstructionSet copy$default(ServerInstructionSet serverInstructionSet, Settings settings, License license, int i, Object obj) {
        if ((i & 1) != 0) {
            settings = serverInstructionSet.settings;
        }
        int i2 = f846044004400440;
        int i3 = f847044004400440;
        if (((i2 + i3) * i2) % m132004400440044004400440() != 0) {
            f846044004400440 = 28;
            f8440440044004400440 = 61;
        }
        if (((i2 + i3) * f846044004400440) % f8450440044004400440 != f8440440044004400440) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 62;
        }
        if ((i & 2) != 0) {
            license = serverInstructionSet.license;
        }
        return serverInstructionSet.copy(settings, license);
    }

    /* JADX INFO: renamed from: р04400440044004400440р, reason: contains not printable characters */
    public static int m132004400440044004400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рр0440044004400440р, reason: contains not printable characters */
    public static int m13210440044004400440() {
        return 89;
    }

    /* JADX INFO: renamed from: рррррр0440, reason: contains not printable characters */
    public static int m13220440() {
        return 1;
    }

    @NotNull
    public final Settings component1() {
        int i = f846044004400440;
        if (((f847044004400440 + i) * i) % m132004400440044004400440() != f8440440044004400440) {
            f846044004400440 = 29;
            f8440440044004400440 = m13210440044004400440();
        }
        return this.settings;
    }

    @NotNull
    public final License component2() {
        int iM13220440 = (f846044004400440 + m13220440()) * f846044004400440;
        int i = f8450440044004400440;
        if (iM13220440 % i != f8440440044004400440) {
            f846044004400440 = 11;
            f8440440044004400440 = 77;
        }
        License license = this.license;
        int i2 = f846044004400440;
        if ((i2 * (f847044004400440 + i2)) % i != 0) {
            f846044004400440 = 42;
            f8440440044004400440 = 77;
        }
        return license;
    }

    @NotNull
    public final ServerInstructionSet copy(@NotNull Settings settings, @NotNull License license) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(license, "license");
        ServerInstructionSet serverInstructionSet = new ServerInstructionSet(settings, license);
        int i = f846044004400440;
        if ((i * (f847044004400440 + i)) % m132004400440044004400440() != 0) {
            int i2 = f846044004400440;
            if (((f847044004400440 + i2) * i2) % f8450440044004400440 != f8440440044004400440) {
                f846044004400440 = 42;
                f8440440044004400440 = m13210440044004400440();
            }
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = m13210440044004400440();
        }
        return serverInstructionSet;
    }

    public boolean equals(@Nullable Object other) {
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
        int i = f846044004400440;
        int i2 = f847044004400440 + i;
        int iM13220440 = (m13220440() + i) * i;
        int i3 = f8450440044004400440;
        if (iM13220440 % i3 != 0) {
            f846044004400440 = 73;
            f8440440044004400440 = 17;
        }
        if ((i2 * i) % i3 != f8440440044004400440) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 46;
        }
        return false;
    }

    @NotNull
    public final License getLicense() {
        return this.license;
    }

    @NotNull
    public final Settings getSettings() {
        int i = f846044004400440;
        int i2 = f847044004400440;
        int i3 = (i + i2) * i;
        int i4 = f8450440044004400440;
        if (i3 % i4 != f8440440044004400440) {
            f846044004400440 = 15;
            f8440440044004400440 = 98;
        }
        Settings settings = this.settings;
        int i5 = f846044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = m13210440044004400440();
        }
        return settings;
    }

    public int hashCode() {
        int iHashCode = this.settings.hashCode();
        int i = f846044004400440;
        if ((i * (f847044004400440 + i)) % f8450440044004400440 != 0) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 76;
        }
        int i2 = iHashCode * 31;
        License license = this.license;
        int i3 = f846044004400440;
        if ((i3 * (f847044004400440 + i3)) % f8450440044004400440 != 0) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 3;
        }
        return i2 + license.hashCode();
    }

    @NotNull
    public String toString() {
        Settings settings = this.settings;
        int i = f846044004400440;
        if (((f847044004400440 + i) * i) % f8450440044004400440 != 0) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 40;
        }
        if (((i + f847044004400440) * f846044004400440) % f8450440044004400440 != f8440440044004400440) {
            f846044004400440 = m13210440044004400440();
            f8440440044004400440 = 79;
        }
        return "ServerInstructionSet(settings=" + settings + ", license=" + this.license + ")";
    }
}
