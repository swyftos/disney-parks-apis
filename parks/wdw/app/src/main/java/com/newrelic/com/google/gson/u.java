package com.newrelic.com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u {
    private static final /* synthetic */ u[] $VALUES;
    public static final u DEFAULT;
    public static final u STRING;

    final enum a extends u {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.newrelic.com.google.gson.u
        public k serialize(Long l) {
            return l == null ? m.a : new q(l);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        DEFAULT = aVar;
        u uVar = new u("STRING", 1) { // from class: com.newrelic.com.google.gson.u.b
            {
                a aVar2 = null;
            }

            @Override // com.newrelic.com.google.gson.u
            public k serialize(Long l) {
                return l == null ? m.a : new q(l.toString());
            }
        };
        STRING = uVar;
        $VALUES = new u[]{aVar, uVar};
    }

    private u(String str, int i) {
        super(str, i);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    public abstract k serialize(Long l);

    /* synthetic */ u(String str, int i, a aVar) {
        this(str, i);
    }
}
