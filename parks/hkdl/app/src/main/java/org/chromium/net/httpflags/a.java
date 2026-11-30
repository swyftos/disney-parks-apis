package org.chromium.net.httpflags;

import com.google.protobuf.h;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {

    /* JADX INFO: renamed from: org.chromium.net.httpflags.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0085a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.b.a.values().length];
            a = iArr;
            try {
                iArr[c.b.a.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.b.a.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.b.a.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.b.a.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.b.a.BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static final class b {
        public String a;
        public String b;

        private b() {
        }
    }

    private static void a(String str, c.b bVar, Map<String, BaseFeatureOverrides.FeatureState.a> map) {
        b bVarE = e(str);
        if (bVarE == null) {
            return;
        }
        BaseFeatureOverrides.FeatureState.a aVarH = map.get(bVarE.a);
        if (aVarH == null) {
            aVarH = BaseFeatureOverrides.FeatureState.h();
            map.put(bVarE.a, aVarH);
        }
        String str2 = bVarE.b;
        if (str2 == null) {
            c(bVar, aVarH);
        } else {
            b(str2, bVar, aVarH);
        }
    }

    private static void b(String str, c.b bVar, BaseFeatureOverrides.FeatureState.a aVar) {
        h hVarF;
        c.b.a aVarI = bVar.i();
        int i = C0085a.a[aVarI.ordinal()];
        if (i == 1) {
            hVarF = h.f(bVar.d() ? "true" : "false", StandardCharsets.UTF_8);
        } else if (i == 2) {
            hVarF = h.f(Long.toString(bVar.g(), 10), StandardCharsets.UTF_8);
        } else if (i == 3) {
            hVarF = h.f(Float.toString(bVar.f()), StandardCharsets.UTF_8);
        } else if (i == 4) {
            hVarF = h.f(bVar.h(), StandardCharsets.UTF_8);
        } else {
            if (i != 5) {
                throw new UnsupportedOperationException("Unsupported HTTP flag value type for base::Feature param `" + str + "`: " + String.valueOf(aVarI));
            }
            hVarF = bVar.e();
        }
        aVar.t(str, hVarF);
    }

    private static void c(c.b bVar, BaseFeatureOverrides.FeatureState.a aVar) {
        c.b.a aVarI = bVar.i();
        if (aVarI == c.b.a.BOOL) {
            aVar.u(bVar.d());
            return;
        }
        throw new IllegalArgumentException("HTTP flag has type " + String.valueOf(aVarI) + ", but only boolean flags are supported as base::Feature overrides");
    }

    public static BaseFeatureOverrides d(c cVar) {
        HashMap map = new HashMap();
        for (Map.Entry<String, c.b> entry : cVar.b().entrySet()) {
            try {
                a(entry.getKey(), entry.getValue(), map);
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Could not parse HTTP flag `" + entry.getKey() + "` as a base::Feature override", e);
            }
        }
        BaseFeatureOverrides.b bVarE = BaseFeatureOverrides.e();
        for (Map.Entry entry2 : map.entrySet()) {
            bVarE.t((String) entry2.getKey(), (BaseFeatureOverrides.FeatureState) ((BaseFeatureOverrides.FeatureState.a) entry2.getValue()).g());
        }
        return (BaseFeatureOverrides) bVarE.g();
    }

    private static b e(String str) {
        if (!str.startsWith("ChromiumBaseFeature_")) {
            return null;
        }
        String strSubstring = str.substring(20);
        b bVar = new b();
        int iIndexOf = strSubstring.indexOf("_PARAM_");
        if (iIndexOf < 0) {
            bVar.a = strSubstring;
            return bVar;
        }
        bVar.a = strSubstring.substring(0, iIndexOf);
        bVar.b = strSubstring.substring(iIndexOf + 7);
        return bVar;
    }
}
