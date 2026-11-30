package com.coroutines.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/EmulatorData;", "", "()V", "emulatorName", "", "getEmulatorName", "()Ljava/lang/String;", "emulatorScore", "", "getEmulatorScore", "()I", "setEmulatorScore", "(I)V", "emulatorType", "Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "getEmulatorType", "()Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "setEmulatorType", "(Lcom/inmobile/sse/models/EmulatorData$EmulatorType;)V", "EmulatorType", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmulatorData {

    /* JADX INFO: renamed from: Ѡ04600460ѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f717046004600460 = 1;

    /* JADX INFO: renamed from: Ѡ0460ѠѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f71804600460 = 59;

    /* JADX INFO: renamed from: ѠѠ0460ѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f71904600460 = 0;

    /* JADX INFO: renamed from: ѠѠѠ0460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int f72004600460 = 2;
    private int emulatorScore;

    @Nullable
    private EmulatorType emulatorType;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "ANDROID_STUDIO", "BLUE_STACKS", "NOX_PLAYER", "GENYMOTION", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EmulatorType {
        ANDROID_STUDIO("android_studio"),
        BLUE_STACKS("blue_stacks"),
        NOX_PLAYER("nox_player"),
        GENYMOTION("genymotion");


        @NotNull
        private String type;

        static {
            int iM11200460046004600460 = ((m11200460046004600460() + m112304600460()) * m11200460046004600460()) % m1121046004600460();
            m1122046004600460();
            int iM11200460046004600461 = m11200460046004600460();
            int iM112304600460 = (iM11200460046004600461 * (m112304600460() + iM11200460046004600461)) % m1121046004600460();
        }

        EmulatorType(String str) {
            this.type = str;
        }

        public static EmulatorType valueOf(String str) {
            int iM11200460046004600460 = ((m11200460046004600460() + m112304600460()) * m11200460046004600460()) % m1121046004600460();
            m1122046004600460();
            return (EmulatorType) θπθθθθθ.ППП041F041F041F041F(EmulatorType.class, str);
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EmulatorType[] valuesCustom() {
            int iM11200460046004600460 = m11200460046004600460();
            int iM112304600460 = (iM11200460046004600460 * (m112304600460() + iM11200460046004600460)) % m1121046004600460();
            return (EmulatorType[]) values().clone();
        }

        /* JADX INFO: renamed from: Ѡ046004600460Ѡ0460Ѡ, reason: contains not printable characters */
        public static int m11200460046004600460() {
            return 3;
        }

        /* JADX INFO: renamed from: Ѡ0460ѠѠ04600460Ѡ, reason: contains not printable characters */
        public static int m1121046004600460() {
            return 2;
        }

        /* JADX INFO: renamed from: ѠѠ0460Ѡ04600460Ѡ, reason: contains not printable characters */
        public static int m1122046004600460() {
            return 0;
        }

        /* JADX INFO: renamed from: ѠѠѠѠ04600460Ѡ, reason: contains not printable characters */
        public static int m112304600460() {
            return 1;
        }

        @NotNull
        public final String getType() {
            int iM11200460046004600460 = m11200460046004600460();
            int iM112304600460 = (iM11200460046004600460 * (m112304600460() + iM11200460046004600460)) % m1121046004600460();
            int iM11200460046004600461 = m11200460046004600460();
            int iM112304600461 = (iM11200460046004600461 * (m112304600460() + iM11200460046004600461)) % m1121046004600460();
            return this.type;
        }

        public final void setType(@NotNull String str) {
            int iM11200460046004600460 = ((m11200460046004600460() + m112304600460()) * m11200460046004600460()) % m1121046004600460();
            m1122046004600460();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            int iM11200460046004600461 = m11200460046004600460();
            int iM112304600460 = (iM11200460046004600461 * (m112304600460() + iM11200460046004600461)) % m1121046004600460();
            this.type = str;
        }
    }

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int m1118046004600460() {
        return 96;
    }

    /* JADX INFO: renamed from: ѠѠ04600460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int m1119046004600460() {
        return 2;
    }

    @Nullable
    public final String getEmulatorName() {
        EmulatorType emulatorType = this.emulatorType;
        if (((m1118046004600460() + f717046004600460) * m1118046004600460()) % f72004600460 != f71904600460) {
            f71804600460 = m1118046004600460();
            f71904600460 = 16;
        }
        if (emulatorType == null) {
            return null;
        }
        String type = emulatorType.getType();
        int i = f71804600460;
        if ((i * (f717046004600460 + i)) % f72004600460 != 0) {
            f71804600460 = 53;
            f71904600460 = 25;
        }
        return type;
    }

    public final int getEmulatorScore() {
        int i = f71804600460;
        if (((f717046004600460 + i) * i) % f72004600460 != f71904600460) {
            if (((m1118046004600460() + f717046004600460) * m1118046004600460()) % f72004600460 != f71904600460) {
                f71804600460 = m1118046004600460();
                f71904600460 = 30;
            }
            f71804600460 = 84;
            f71904600460 = 92;
        }
        return this.emulatorScore;
    }

    @Nullable
    public final EmulatorType getEmulatorType() {
        int i = f71804600460;
        int i2 = f717046004600460;
        if (((i + i2) * i) % f72004600460 != 0) {
            if (((i2 + i) * i) % m1119046004600460() != f71904600460) {
                f71804600460 = m1118046004600460();
                f71904600460 = 52;
            }
            f71804600460 = m1118046004600460();
            f71904600460 = 11;
        }
        return this.emulatorType;
    }

    public final void setEmulatorScore(int i) {
        this.emulatorScore = i;
    }

    public final void setEmulatorType(@Nullable EmulatorType emulatorType) {
        this.emulatorType = emulatorType;
        int i = f71804600460;
        if ((i * (f717046004600460 + i)) % f72004600460 != 0) {
            f71804600460 = m1118046004600460();
            f71904600460 = m1118046004600460();
        }
    }
}
