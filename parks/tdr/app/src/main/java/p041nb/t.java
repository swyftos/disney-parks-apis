package p041nb;

import Ka.a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.m;
import p028jb.n;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p038mb.E;
import p038mb.s;
import p038mb.v;
import p038mb.w;

/* JADX INFO: compiled from: JsonNamesMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0012\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0013\u001a-\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\",\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"&\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040#0\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010!¨\u0006&"}, d2 = {"Ljb/f;", "Lmb/b;", "json", "", "", "", "b", "(Ljb/f;Lmb/b;)Ljava/util/Map;", "descriptor", "e", "(Lmb/b;Ljb/f;)Ljava/util/Map;", "index", "h", "(Ljb/f;Lmb/b;I)Ljava/lang/String;", "Lmb/w;", "n", "(Ljb/f;Lmb/b;)Lmb/w;", "name", "l", "(Ljb/f;Lmb/b;Ljava/lang/String;)I", "", "d", "(Lmb/b;Ljb/f;)Z", "i", "suffix", "j", "(Ljb/f;Lmb/b;Ljava/lang/String;Ljava/lang/String;)I", "m", "(Ljb/f;Lmb/b;)Z", "Lnb/n$a;", "a", "Lnb/n$a;", "g", "()Lnb/n$a;", "JsonDeserializationNamesKey", "", "getJsonSerializationNamesKey", "JsonSerializationNamesKey", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t {
    private static final n.a<Map<String, Integer>> a = new n.a<>();
    private static final n.a<String[]> b = new n.a<>();

    private static final Map<String, Integer> b(f fVar, AbstractC1415b abstractC1415b) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(abstractC1415b, fVar);
        n(fVar, abstractC1415b);
        int elementsCount = fVar.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            List<Annotation> listF = fVar.f(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof v) {
                    arrayList.add(obj);
                }
            }
            v vVar = (v) C1321q.Q0(arrayList);
            if (vVar != null && (strArrNames = vVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        C1346t.e(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, fVar, lowerCase2, i);
                }
            }
            if (zD) {
                lowerCase = fVar.e(i).toLowerCase(Locale.ROOT);
                C1346t.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, fVar, lowerCase, i);
            }
        }
        return linkedHashMap.isEmpty() ? M.h() : linkedHashMap;
    }

    private static final void c(Map<String, Integer> map, f fVar, String str, int i) {
        String str2 = C1346t.a(fVar.getKind(), m.b.a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + fVar.e(i) + " is already one of the names for " + str2 + ' ' + fVar.e(((Number) M.i(map, str)).intValue()) + " in " + fVar);
    }

    private static final boolean d(AbstractC1415b abstractC1415b, f fVar) {
        return abstractC1415b.getConfiguration().getDecodeEnumsCaseInsensitive() && C1346t.a(fVar.getKind(), m.b.a);
    }

    public static final Map<String, Integer> e(final AbstractC1415b abstractC1415b, final f descriptor) {
        C1346t.f(abstractC1415b, "<this>");
        C1346t.f(descriptor, "descriptor");
        return (Map) E.a(abstractC1415b).b(descriptor, a, new a() { // from class: nb.s
            @Override // Ka.a
            public final Object invoke() {
                return t.f(descriptor, abstractC1415b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(f fVar, AbstractC1415b abstractC1415b) {
        return b(fVar, abstractC1415b);
    }

    public static final n.a<Map<String, Integer>> g() {
        return a;
    }

    public static final String h(f fVar, AbstractC1415b json, int i) {
        C1346t.f(fVar, "<this>");
        C1346t.f(json, "json");
        n(fVar, json);
        return fVar.e(i);
    }

    public static final int i(f fVar, AbstractC1415b json, String name) {
        C1346t.f(fVar, "<this>");
        C1346t.f(json, "json");
        C1346t.f(name, "name");
        if (d(json, fVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            C1346t.e(lowerCase, "toLowerCase(...)");
            return l(fVar, json, lowerCase);
        }
        n(fVar, json);
        int iC = fVar.c(name);
        return (iC == -3 && json.getConfiguration().getUseAlternativeNames()) ? l(fVar, json, name) : iC;
    }

    public static final int j(f fVar, AbstractC1415b json, String name, String suffix) {
        C1346t.f(fVar, "<this>");
        C1346t.f(json, "json");
        C1346t.f(name, "name");
        C1346t.f(suffix, "suffix");
        int i = i(fVar, json, name);
        if (i != -3) {
            return i;
        }
        throw new SerializationException(fVar.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static /* synthetic */ int k(f fVar, AbstractC1415b abstractC1415b, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return j(fVar, abstractC1415b, str, str2);
    }

    private static final int l(f fVar, AbstractC1415b abstractC1415b, String str) {
        Integer num = e(abstractC1415b, fVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final boolean m(f fVar, AbstractC1415b json) {
        C1346t.f(fVar, "<this>");
        C1346t.f(json, "json");
        if (json.getConfiguration().getIgnoreUnknownKeys()) {
            return true;
        }
        List<Annotation> annotations = fVar.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof s) {
                return true;
            }
        }
        return false;
    }

    public static final w n(f fVar, AbstractC1415b json) {
        C1346t.f(fVar, "<this>");
        C1346t.f(json, "json");
        if (C1346t.a(fVar.getKind(), n.a.a)) {
            json.getConfiguration().l();
        }
        return null;
    }
}
