package com.inmobile;

import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/inmobile/WhiteboxPolicy;", "", EventKeys.VALUE_KEY, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ROOT", "ROOT_HIDDEN", "MALWARE", "GPS", "WIFI", "ROOTCLOAK", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum WhiteboxPolicy {
    ROOT("ROOT"),
    ROOT_HIDDEN("ROOT_HIDDEN"),
    MALWARE("MALWARE"),
    GPS("GPS"),
    WIFI("WIFI"),
    ROOTCLOAK("ROOTCLOAK");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/WhiteboxPolicy$Companion;", "", "()V", "toString", "", "p", "Lcom/inmobile/WhiteboxPolicy;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ё04010401ЁЁ04010401, reason: contains not printable characters */
        public static int f2860401040104010401 = 1;

        /* JADX INFO: renamed from: Ё0401ЁЁЁ04010401, reason: contains not printable characters */
        public static int f287040104010401 = 55;

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ04010401, reason: contains not printable characters */
        public static int f288040104010401 = 0;

        /* JADX INFO: renamed from: ЁЁЁ0401Ё04010401, reason: contains not printable characters */
        public static int f289040104010401 = 2;

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Ё0401Ё0401Ё04010401, reason: contains not printable characters */
        public static int m4050401040104010401() {
            return 77;
        }

        /* JADX INFO: renamed from: ЁЁ04010401Ё04010401, reason: contains not printable characters */
        public static int m4060401040104010401() {
            return 1;
        }

        public final String toString(WhiteboxPolicy p) {
            Intrinsics.checkNotNullParameter(p, "p");
            int i = f287040104010401;
            if (((f2860401040104010401 + i) * i) % f289040104010401 != f288040104010401) {
                int iM4050401040104010401 = m4050401040104010401();
                if ((iM4050401040104010401 * (m4060401040104010401() + iM4050401040104010401)) % f289040104010401 != 0) {
                    f287040104010401 = 20;
                    f288040104010401 = 40;
                }
                f287040104010401 = 22;
                f288040104010401 = m4050401040104010401();
            }
            return p.getValue();
        }
    }

    static {
        int iM4020401040104010401 = m4020401040104010401();
        int iM4030401040104010401 = (iM4020401040104010401 * (m4030401040104010401() + iM4020401040104010401)) % m40104010401040104010401();
        int iM4020401040104010402 = ((m4020401040104010401() + m4030401040104010401()) * m4020401040104010401()) % m40104010401040104010401();
        m40404010401();
        INSTANCE = new Companion(null);
    }

    WhiteboxPolicy(String str) {
        this.value = str;
    }

    public static WhiteboxPolicy valueOf(String str) {
        int iM4020401040104010401 = m4020401040104010401();
        int iM4030401040104010401 = (iM4020401040104010401 * (m4030401040104010401() + iM4020401040104010401)) % m40104010401040104010401();
        int iM4020401040104010402 = m4020401040104010401();
        int iM4030401040104010402 = (iM4020401040104010402 * (m4030401040104010401() + iM4020401040104010402)) % m40104010401040104010401();
        return (WhiteboxPolicy) θπθθθθθ.ППП041F041F041F041F(WhiteboxPolicy.class, str);
    }

    /* JADX INFO: renamed from: Ё0401040104010401Ё0401, reason: contains not printable characters */
    public static int m40104010401040104010401() {
        return 2;
    }

    /* JADX INFO: renamed from: Ё0401Ё04010401Ё0401, reason: contains not printable characters */
    public static int m4020401040104010401() {
        return 89;
    }

    /* JADX INFO: renamed from: ЁЁ040104010401Ё0401, reason: contains not printable characters */
    public static int m4030401040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: ЁЁЁЁЁ04010401, reason: contains not printable characters */
    public static int m40404010401() {
        return 0;
    }

    public final String getValue() {
        String str = this.value;
        int iM4020401040104010401 = m4020401040104010401();
        if ((iM4020401040104010401 * (m4030401040104010401() + iM4020401040104010401)) % m40104010401040104010401() != 0) {
            int iM4020401040104010402 = ((m4020401040104010401() + m4030401040104010401()) * m4020401040104010401()) % m40104010401040104010401();
            m40404010401();
        }
        return str;
    }
}
