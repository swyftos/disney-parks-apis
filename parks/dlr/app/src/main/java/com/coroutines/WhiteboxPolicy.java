package com.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
        public static int f2960401040104010401 = 1;

        /* JADX INFO: renamed from: Ё0401ЁЁЁ04010401, reason: contains not printable characters */
        public static int f297040104010401 = 55;

        /* JADX INFO: renamed from: ЁЁ0401ЁЁ04010401, reason: contains not printable characters */
        public static int f298040104010401 = 0;

        /* JADX INFO: renamed from: ЁЁЁ0401Ё04010401, reason: contains not printable characters */
        public static int f299040104010401 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: Ё0401Ё0401Ё04010401, reason: contains not printable characters */
        public static int m7140401040104010401() {
            return 77;
        }

        /* JADX INFO: renamed from: ЁЁ04010401Ё04010401, reason: contains not printable characters */
        public static int m7150401040104010401() {
            return 1;
        }

        @NotNull
        public final String toString(@NotNull WhiteboxPolicy p) {
            Intrinsics.checkNotNullParameter(p, "p");
            int i = f297040104010401;
            if (((f2960401040104010401 + i) * i) % f299040104010401 != f298040104010401) {
                int iM7140401040104010401 = m7140401040104010401();
                if ((iM7140401040104010401 * (m7150401040104010401() + iM7140401040104010401)) % f299040104010401 != 0) {
                    f297040104010401 = 20;
                    f298040104010401 = 40;
                }
                f297040104010401 = 22;
                f298040104010401 = m7140401040104010401();
            }
            return p.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int iM7110401040104010401 = m7110401040104010401();
        int iM7120401040104010401 = (iM7110401040104010401 * (m7120401040104010401() + iM7110401040104010401)) % m71004010401040104010401();
        int iM7110401040104010402 = ((m7110401040104010401() + m7120401040104010401()) * m7110401040104010401()) % m71004010401040104010401();
        m71304010401();
        INSTANCE = new Companion(null);
    }

    WhiteboxPolicy(String str) {
        this.value = str;
    }

    public static WhiteboxPolicy valueOf(String str) {
        int iM7110401040104010401 = m7110401040104010401();
        int iM7120401040104010401 = (iM7110401040104010401 * (m7120401040104010401() + iM7110401040104010401)) % m71004010401040104010401();
        int iM7110401040104010402 = m7110401040104010401();
        int iM7120401040104010402 = (iM7110401040104010402 * (m7120401040104010401() + iM7110401040104010402)) % m71004010401040104010401();
        return (WhiteboxPolicy) θπθθθθθ.ППП041F041F041F041F(WhiteboxPolicy.class, str);
    }

    /* JADX INFO: renamed from: Ё0401040104010401Ё0401, reason: contains not printable characters */
    public static int m71004010401040104010401() {
        return 2;
    }

    /* JADX INFO: renamed from: Ё0401Ё04010401Ё0401, reason: contains not printable characters */
    public static int m7110401040104010401() {
        return 89;
    }

    /* JADX INFO: renamed from: ЁЁ040104010401Ё0401, reason: contains not printable characters */
    public static int m7120401040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: ЁЁЁЁЁ04010401, reason: contains not printable characters */
    public static int m71304010401() {
        return 0;
    }

    @NotNull
    public final String getValue() {
        String str = this.value;
        int iM7110401040104010401 = m7110401040104010401();
        if ((iM7110401040104010401 * (m7120401040104010401() + iM7110401040104010401)) % m71004010401040104010401() != 0) {
            int iM7110401040104010402 = ((m7110401040104010401() + m7120401040104010401()) * m7110401040104010401()) % m71004010401040104010401();
            m71304010401();
        }
        return str;
    }
}
