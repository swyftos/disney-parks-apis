package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes34.dex */
public final class b {
    private static final Logger a = Logger.getLogger(b.class.getName());
    private static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0030b {
        private static final /* synthetic */ EnumC0030b[] $VALUES;
        public static final EnumC0030b ALGORITHM_NOT_FIPS;
        public static final EnumC0030b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$a */
        final enum a extends EnumC0030b {
            a(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0030b
            public boolean isCompatible() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.b$b$b, reason: collision with other inner class name */
        final enum C0031b extends EnumC0030b {
            C0031b(String str, int i) {
                super(str, i);
            }

            @Override // com.google.crypto.tink.config.internal.b.EnumC0030b
            public boolean isCompatible() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C0031b c0031b = new C0031b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c0031b;
            $VALUES = new EnumC0030b[]{aVar, c0031b};
        }

        private EnumC0030b(String str, int i) {
            super(str, i);
        }

        public static EnumC0030b valueOf(String str) {
            return (EnumC0030b) Enum.valueOf(EnumC0030b.class, str);
        }

        public static EnumC0030b[] values() {
            return (EnumC0030b[]) $VALUES.clone();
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
