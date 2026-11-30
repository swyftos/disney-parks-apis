package com.google.common.base;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes34.dex */
public abstract class d {
    public static final d LOWER_CAMEL;
    public static final d LOWER_UNDERSCORE;
    public static final d UPPER_CAMEL;
    public static final d UPPER_UNDERSCORE;
    private final com.google.common.base.e wordBoundary;
    private final String wordSeparator;
    public static final d LOWER_HYPHEN = new a("LOWER_HYPHEN", 0, com.google.common.base.e.j('-'), CheckoutConstants.MINUS_SIGN);
    private static final /* synthetic */ d[] $VALUES = $values();

    final enum a extends d {
        a(String str, int i, com.google.common.base.e eVar, String str2) {
            super(str, i, eVar, str2, null);
        }

        @Override // com.google.common.base.d
        String convert(d dVar, String str) {
            if (dVar == d.LOWER_UNDERSCORE) {
                return str.replace('-', '_');
            }
            return dVar == d.UPPER_UNDERSCORE ? com.google.common.base.c.h(str.replace('-', '_')) : super.convert(dVar, str);
        }

        @Override // com.google.common.base.d
        String normalizeWord(String str) {
            return com.google.common.base.c.f(str);
        }
    }

    private static final class f extends g<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        private final d b;
        private final d c;

        f(d dVar, d dVar2) {
            this.b = (d) s.s(dVar);
            this.c = (d) s.s(dVar2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String c(String str) {
            return this.b.to(this.c, str);
        }

        @Override // com.google.common.base.k
        public boolean equals(Object obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (this.b.equals(fVar.b) && this.c.equals(fVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.c.hashCode() ^ this.b.hashCode();
        }

        public String toString() {
            return this.b + ".converterTo(" + this.c + ")";
        }
    }

    private static /* synthetic */ d[] $values() {
        return new d[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    static {
        String str = "_";
        LOWER_UNDERSCORE = new d("LOWER_UNDERSCORE", 1, com.google.common.base.e.j('_'), str) { // from class: com.google.common.base.d.b
            {
                a aVar = null;
            }

            @Override // com.google.common.base.d
            String convert(d dVar, String str2) {
                if (dVar == d.LOWER_HYPHEN) {
                    return str2.replace('_', '-');
                }
                return dVar == d.UPPER_UNDERSCORE ? com.google.common.base.c.h(str2) : super.convert(dVar, str2);
            }

            @Override // com.google.common.base.d
            String normalizeWord(String str2) {
                return com.google.common.base.c.f(str2);
            }
        };
        String str2 = "";
        LOWER_CAMEL = new d("LOWER_CAMEL", 2, com.google.common.base.e.g('A', 'Z'), str2) { // from class: com.google.common.base.d.c
            {
                a aVar = null;
            }

            @Override // com.google.common.base.d
            String normalizeFirstWord(String str3) {
                return com.google.common.base.c.f(str3);
            }

            @Override // com.google.common.base.d
            String normalizeWord(String str3) {
                return d.firstCharOnlyToUpper(str3);
            }
        };
        UPPER_CAMEL = new d("UPPER_CAMEL", 3, com.google.common.base.e.g('A', 'Z'), str2) { // from class: com.google.common.base.d.d
            {
                a aVar = null;
            }

            @Override // com.google.common.base.d
            String normalizeWord(String str3) {
                return d.firstCharOnlyToUpper(str3);
            }
        };
        UPPER_UNDERSCORE = new d("UPPER_UNDERSCORE", 4, com.google.common.base.e.j('_'), str) { // from class: com.google.common.base.d.e
            {
                a aVar = null;
            }

            @Override // com.google.common.base.d
            String convert(d dVar, String str3) {
                if (dVar == d.LOWER_HYPHEN) {
                    return com.google.common.base.c.f(str3.replace('_', '-'));
                }
                return dVar == d.LOWER_UNDERSCORE ? com.google.common.base.c.f(str3) : super.convert(dVar, str3);
            }

            @Override // com.google.common.base.d
            String normalizeWord(String str3) {
                return com.google.common.base.c.h(str3);
            }
        };
    }

    /* synthetic */ d(String str, int i, com.google.common.base.e eVar, String str2, a aVar) {
        this(str, i, eVar, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return com.google.common.base.c.g(str.charAt(0)) + com.google.common.base.c.f(str.substring(1));
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    String convert(d dVar, String str) {
        StringBuilder sb = null;
        int length = 0;
        int i = -1;
        while (true) {
            i = this.wordBoundary.i(str, i + 1);
            if (i == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(str.length() + (dVar.wordSeparator.length() * 4));
                sb.append(dVar.normalizeFirstWord(str.substring(length, i)));
            } else {
                Objects.requireNonNull(sb);
                sb.append(dVar.normalizeWord(str.substring(length, i)));
            }
            sb.append(dVar.wordSeparator);
            length = this.wordSeparator.length() + i;
        }
        if (length == 0) {
            return dVar.normalizeFirstWord(str);
        }
        Objects.requireNonNull(sb);
        sb.append(dVar.normalizeWord(str.substring(length)));
        return sb.toString();
    }

    public g<String, String> converterTo(d dVar) {
        return new f(this, dVar);
    }

    String normalizeFirstWord(String str) {
        return normalizeWord(str);
    }

    abstract String normalizeWord(String str);

    public final String to(d dVar, String str) {
        s.s(dVar);
        s.s(str);
        return dVar == this ? str : convert(dVar, str);
    }

    private d(String str, int i, com.google.common.base.e eVar, String str2) {
        super(str, i);
        this.wordBoundary = eVar;
        this.wordSeparator = str2;
    }
}
