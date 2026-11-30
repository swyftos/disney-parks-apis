package com.coroutines.sse.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/EmulatorData;", "", "()V", "emulatorName", "", "getEmulatorName", "()Ljava/lang/String;", "emulatorScore", "", "getEmulatorScore", "()I", "setEmulatorScore", "(I)V", "emulatorType", "Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "getEmulatorType", "()Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "setEmulatorType", "(Lcom/inmobile/sse/models/EmulatorData$EmulatorType;)V", "EmulatorType", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmulatorData {

    /* JADX INFO: renamed from: Ѡ04600460ѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f748046004600460 = 1;

    /* JADX INFO: renamed from: Ѡ0460ѠѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f74904600460 = 59;

    /* JADX INFO: renamed from: ѠѠ0460ѠѠ0460Ѡ, reason: contains not printable characters */
    public static int f75004600460 = 0;

    /* JADX INFO: renamed from: ѠѠѠ0460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int f75104600460 = 2;
    private int emulatorScore;

    @Nullable
    private EmulatorType emulatorType;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/models/EmulatorData$EmulatorType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "ANDROID_STUDIO", "BLUE_STACKS", "NOX_PLAYER", "GENYMOTION", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EmulatorType {
        ANDROID_STUDIO("android_studio"),
        BLUE_STACKS("blue_stacks"),
        NOX_PLAYER("nox_player"),
        GENYMOTION("genymotion");


        @NotNull
        private String type;

        static {
            int iM12220460046004600460 = ((m12220460046004600460() + m122504600460()) * m12220460046004600460()) % m1223046004600460();
            m1224046004600460();
            int iM12220460046004600461 = m12220460046004600460();
            int iM122504600460 = (iM12220460046004600461 * (m122504600460() + iM12220460046004600461)) % m1223046004600460();
        }

        EmulatorType(String str) {
            this.type = str;
        }

        public static EmulatorType valueOf(String str) {
            int iM12220460046004600460 = ((m12220460046004600460() + m122504600460()) * m12220460046004600460()) % m1223046004600460();
            m1224046004600460();
            return (EmulatorType) θπθθθθθ.ППП041F041F041F041F(EmulatorType.class, str);
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EmulatorType[] valuesCustom() {
            int iM12220460046004600460 = m12220460046004600460();
            int iM122504600460 = (iM12220460046004600460 * (m122504600460() + iM12220460046004600460)) % m1223046004600460();
            return (EmulatorType[]) values().clone();
        }

        /* JADX INFO: renamed from: Ѡ046004600460Ѡ0460Ѡ, reason: contains not printable characters */
        public static int m12220460046004600460() {
            return 3;
        }

        /* JADX INFO: renamed from: Ѡ0460ѠѠ04600460Ѡ, reason: contains not printable characters */
        public static int m1223046004600460() {
            return 2;
        }

        /* JADX INFO: renamed from: ѠѠ0460Ѡ04600460Ѡ, reason: contains not printable characters */
        public static int m1224046004600460() {
            return 0;
        }

        /* JADX INFO: renamed from: ѠѠѠѠ04600460Ѡ, reason: contains not printable characters */
        public static int m122504600460() {
            return 1;
        }

        @NotNull
        public final String getType() {
            int iM12220460046004600460 = m12220460046004600460();
            int iM122504600460 = (iM12220460046004600460 * (m122504600460() + iM12220460046004600460)) % m1223046004600460();
            int iM12220460046004600461 = m12220460046004600460();
            int iM122504600461 = (iM12220460046004600461 * (m122504600460() + iM12220460046004600461)) % m1223046004600460();
            return this.type;
        }

        public final void setType(@NotNull String str) {
            int iM12220460046004600460 = ((m12220460046004600460() + m122504600460()) * m12220460046004600460()) % m1223046004600460();
            m1224046004600460();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            int iM12220460046004600461 = m12220460046004600460();
            int iM122504600460 = (iM12220460046004600461 * (m122504600460() + iM12220460046004600461)) % m1223046004600460();
            this.type = str;
        }
    }

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int m1220046004600460() {
        return 96;
    }

    /* JADX INFO: renamed from: ѠѠ04600460Ѡ0460Ѡ, reason: contains not printable characters */
    public static int m1221046004600460() {
        return 2;
    }

    @Nullable
    public final String getEmulatorName() {
        EmulatorType emulatorType = this.emulatorType;
        if (((m1220046004600460() + f748046004600460) * m1220046004600460()) % f75104600460 != f75004600460) {
            f74904600460 = m1220046004600460();
            f75004600460 = 16;
        }
        if (emulatorType == null) {
            return null;
        }
        String type = emulatorType.getType();
        int i = f74904600460;
        if ((i * (f748046004600460 + i)) % f75104600460 != 0) {
            f74904600460 = 53;
            f75004600460 = 25;
        }
        return type;
    }

    public final int getEmulatorScore() {
        int i = f74904600460;
        if (((f748046004600460 + i) * i) % f75104600460 != f75004600460) {
            if (((m1220046004600460() + f748046004600460) * m1220046004600460()) % f75104600460 != f75004600460) {
                f74904600460 = m1220046004600460();
                f75004600460 = 30;
            }
            f74904600460 = 84;
            f75004600460 = 92;
        }
        return this.emulatorScore;
    }

    @Nullable
    public final EmulatorType getEmulatorType() {
        int i = f74904600460;
        int i2 = f748046004600460;
        if (((i + i2) * i) % f75104600460 != 0) {
            if (((i2 + i) * i) % m1221046004600460() != f75004600460) {
                f74904600460 = m1220046004600460();
                f75004600460 = 52;
            }
            f74904600460 = m1220046004600460();
            f75004600460 = 11;
        }
        return this.emulatorType;
    }

    public final void setEmulatorScore(int i) {
        this.emulatorScore = i;
    }

    public final void setEmulatorType(@Nullable EmulatorType emulatorType) {
        this.emulatorType = emulatorType;
        int i = f74904600460;
        if ((i * (f748046004600460 + i)) % f75104600460 != 0) {
            f74904600460 = m1220046004600460();
            f75004600460 = m1220046004600460();
        }
    }
}
