package com.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/inmobile/WhiteboxPolicy;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ROOT", "ROOT_HIDDEN", "MALWARE", "GPS", "WIFI", "ROOTCLOAK", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum WhiteboxPolicy {
    ROOT("ROOT"),
    ROOT_HIDDEN("ROOT_HIDDEN"),
    MALWARE("MALWARE"),
    GPS("GPS"),
    WIFI("WIFI"),
    ROOTCLOAK("ROOTCLOAK");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/WhiteboxPolicy$Companion;", "", "()V", "toString", "", "p", "Lcom/inmobile/WhiteboxPolicy;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ё04010401ЁЁ04010401, reason: contains not printable characters */
        public static int f3270401040104010401 = 1;

        /* JADX INFO: renamed from: Ё0401ЁЁЁ04010401, reason: contains not printable characters */
        public static int f328040104010401 = 55;

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ04010401, reason: contains not printable characters */
        public static int f329040104010401 = 0;

        /* JADX INFO: renamed from: ЁЁЁ0401Ё04010401, reason: contains not printable characters */
        public static int f330040104010401 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: Ё0401Ё0401Ё04010401, reason: contains not printable characters */
        public static int m8160401040104010401() {
            return 77;
        }

        /* JADX INFO: renamed from: ЁЁ04010401Ё04010401, reason: contains not printable characters */
        public static int m8170401040104010401() {
            return 1;
        }

        @NotNull
        public final String toString(@NotNull WhiteboxPolicy p) {
            Intrinsics.checkNotNullParameter(p, "p");
            int i = f328040104010401;
            if (((f3270401040104010401 + i) * i) % f330040104010401 != f329040104010401) {
                int iM8160401040104010401 = m8160401040104010401();
                if ((iM8160401040104010401 * (m8170401040104010401() + iM8160401040104010401)) % f330040104010401 != 0) {
                    f328040104010401 = 20;
                    f329040104010401 = 40;
                }
                f328040104010401 = 22;
                f329040104010401 = m8160401040104010401();
            }
            return p.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int iM8130401040104010401 = m8130401040104010401();
        int iM8140401040104010401 = (iM8130401040104010401 * (m8140401040104010401() + iM8130401040104010401)) % m81204010401040104010401();
        int iM8130401040104010402 = ((m8130401040104010401() + m8140401040104010401()) * m8130401040104010401()) % m81204010401040104010401();
        m81504010401();
        INSTANCE = new Companion(null);
    }

    WhiteboxPolicy(String str) {
        this.value = str;
    }

    public static WhiteboxPolicy valueOf(String str) {
        int iM8130401040104010401 = m8130401040104010401();
        int iM8140401040104010401 = (iM8130401040104010401 * (m8140401040104010401() + iM8130401040104010401)) % m81204010401040104010401();
        int iM8130401040104010402 = m8130401040104010401();
        int iM8140401040104010402 = (iM8130401040104010402 * (m8140401040104010401() + iM8130401040104010402)) % m81204010401040104010401();
        return (WhiteboxPolicy) θπθθθθθ.ППП041F041F041F041F(WhiteboxPolicy.class, str);
    }

    /* JADX INFO: renamed from: Ё0401040104010401Ё0401, reason: contains not printable characters */
    public static int m81204010401040104010401() {
        return 2;
    }

    /* JADX INFO: renamed from: Ё0401Ё04010401Ё0401, reason: contains not printable characters */
    public static int m8130401040104010401() {
        return 89;
    }

    /* JADX INFO: renamed from: ЁЁ040104010401Ё0401, reason: contains not printable characters */
    public static int m8140401040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: ЁЁЁЁЁ04010401, reason: contains not printable characters */
    public static int m81504010401() {
        return 0;
    }

    @NotNull
    public final String getValue() {
        String str = this.value;
        int iM8130401040104010401 = m8130401040104010401();
        if ((iM8130401040104010401 * (m8140401040104010401() + iM8130401040104010401)) % m81204010401040104010401() != 0) {
            int iM8130401040104010402 = ((m8130401040104010401() + m8140401040104010401()) * m8130401040104010401()) % m81204010401040104010401();
            m81504010401();
        }
        return str;
    }
}
