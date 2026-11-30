package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b {
    private static final Logger a = Logger.getLogger(b.class.getName());
    private static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0027b {
        private static final /* synthetic */ EnumC0027b[] $VALUES;
        public static final EnumC0027b ALGORITHM_NOT_FIPS;
        public static final EnumC0027b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$a */
        final enum a extends EnumC0027b {
            a(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0027b
            public boolean isCompatible() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$b, reason: collision with other inner class name */
        final enum C0028b extends EnumC0027b {
            C0028b(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0027b
            public boolean isCompatible() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C0028b c0028b = new C0028b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c0028b;
            $VALUES = new EnumC0027b[]{aVar, c0028b};
        }

        private EnumC0027b(String str, int i) {
            super(str, i);
        }

        public static EnumC0027b valueOf(String str) {
            return (EnumC0027b) Enum.valueOf(EnumC0027b.class, str);
        }

        public static EnumC0027b[] values() {
            return (EnumC0027b[]) $VALUES.clone();
        }

        public abstract boolean isCompatible();
    }

    private b() {
    }

    static Boolean a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        return com.google.crypto.tink.config.internal.a.a() || b.get();
    }
}
