package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b {
    private static final Logger a = Logger.getLogger(b.class.getName());
    private static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0025b {
        private static final /* synthetic */ EnumC0025b[] $VALUES;
        public static final EnumC0025b ALGORITHM_NOT_FIPS;
        public static final EnumC0025b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$a */
        final enum a extends EnumC0025b {
            a(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0025b
            public boolean isCompatible() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$b, reason: collision with other inner class name */
        final enum C0026b extends EnumC0025b {
            C0026b(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0025b
            public boolean isCompatible() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C0026b c0026b = new C0026b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c0026b;
            $VALUES = new EnumC0025b[]{aVar, c0026b};
        }

        private EnumC0025b(String str, int i) {
            super(str, i);
        }

        public static EnumC0025b valueOf(String str) {
            return (EnumC0025b) Enum.valueOf(EnumC0025b.class, str);
        }

        public static EnumC0025b[] values() {
            return (EnumC0025b[]) $VALUES.clone();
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
