package p165m6;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldNamingPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class c implements p165m6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f47816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f47817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f47818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f47819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f47820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f47821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f47822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ c[] f47823h;

    /* JADX INFO: compiled from: FieldNamingPolicy.java */
    final enum a extends c {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p165m6.d
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f47816a = aVar;
        c cVar = new c("UPPER_CAMEL_CASE", 1) { // from class: m6.c.b
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.g(field.getName());
            }
        };
        f47817b = cVar;
        c cVar2 = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: m6.c.c
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.g(c.b(field.getName(), ' '));
            }
        };
        f47818c = cVar2;
        c cVar3 = new c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: m6.c.d
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.b(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f47819d = cVar3;
        c cVar4 = new c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: m6.c.e
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.b(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f47820e = cVar4;
        c cVar5 = new c("LOWER_CASE_WITH_DASHES", 5) { // from class: m6.c.f
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.b(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f47821f = cVar5;
        c cVar6 = new c("LOWER_CASE_WITH_DOTS", 6) { // from class: m6.c.g
            {
                a aVar2 = null;
            }

            @Override // p165m6.d
            public String a(Field field) {
                return c.b(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f47822g = cVar6;
        f47823h = new c[]{aVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    private c(String str, int i10) {
        super(str, i10);
    }

    static String b(String str, char c10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c10);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    static String g(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i10 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
            }
        }
        return str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f47823h.clone();
    }

    /* synthetic */ c(String str, int i10, a aVar) {
        this(str, i10);
    }
}
