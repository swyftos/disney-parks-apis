package p047q6;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldNamingPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class c implements p047q6.d {
    public static final c a;
    public static final c b;
    public static final c c;
    public static final c d;
    public static final c e;
    public static final c f;
    public static final c g;
    private static final /* synthetic */ c[] h;

    /* JADX INFO: compiled from: FieldNamingPolicy.java */
    final enum a extends c {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // p047q6.d
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        a = aVar;
        c cVar = new c("UPPER_CAMEL_CASE", 1) { // from class: q6.c.b
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.g(field.getName());
            }
        };
        b = cVar;
        c cVar2 = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: q6.c.c
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.g(c.b(field.getName(), ' '));
            }
        };
        c = cVar2;
        c cVar3 = new c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: q6.c.d
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.b(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        d = cVar3;
        c cVar4 = new c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: q6.c.e
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.b(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        e = cVar4;
        c cVar5 = new c("LOWER_CASE_WITH_DASHES", 5) { // from class: q6.c.f
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.b(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f = cVar5;
        c cVar6 = new c("LOWER_CASE_WITH_DOTS", 6) { // from class: q6.c.g
            {
                a aVar2 = null;
            }

            @Override // p047q6.d
            public String a(Field field) {
                return c.b(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        g = cVar6;
        h = new c[]{aVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    private c(String str, int i) {
        super(str, i);
    }

    static String b(String str, char c2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String g(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) h.clone();
    }

    /* synthetic */ c(String str, int i, a aVar) {
        this(str, i);
    }
}
