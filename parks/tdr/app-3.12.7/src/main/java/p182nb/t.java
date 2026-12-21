package p182nb;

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
import p130jb.f;
import p130jb.m;
import p130jb.n;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;
import p170mb.E;
import p170mb.s;
import p170mb.v;
import p170mb.w;

/* JADX INFO: compiled from: JsonNamesMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0012\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0013\u001a-\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\",\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"&\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040#0\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010!¨\u0006&"}, d2 = {"Ljb/f;", "Lmb/b;", "json", "", "", "", "b", "(Ljb/f;Lmb/b;)Ljava/util/Map;", "descriptor", "e", "(Lmb/b;Ljb/f;)Ljava/util/Map;", "index", "h", "(Ljb/f;Lmb/b;I)Ljava/lang/String;", "Lmb/w;", "n", "(Ljb/f;Lmb/b;)Lmb/w;", "name", "l", "(Ljb/f;Lmb/b;Ljava/lang/String;)I", "", "d", "(Lmb/b;Ljb/f;)Z", "i", "suffix", "j", "(Ljb/f;Lmb/b;Ljava/lang/String;Ljava/lang/String;)I", "m", "(Ljb/f;Lmb/b;)Z", "Lnb/n$a;", "a", "Lnb/n$a;", "g", "()Lnb/n$a;", "JsonDeserializationNamesKey", "", "getJsonSerializationNamesKey", "JsonSerializationNamesKey", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n.a<Map<String, Integer>> f49167a = new n.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n.a<String[]> f49168b = new n.a<>();

    private static final Map<String, Integer> b(f fVar, AbstractC4557b abstractC4557b) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(abstractC4557b, fVar);
        n(fVar, abstractC4557b);
        int elementsCount = fVar.getElementsCount();
        for (int i10 = 0; i10 < elementsCount; i10++) {
            List<Annotation> listF = fVar.f(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof v) {
                    arrayList.add(obj);
                }
            }
            v vVar = (v) C4423q.Q0(arrayList);
            if (vVar != null && (strArrNames = vVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        C4448t.e(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, fVar, lowerCase2, i10);
                }
            }
            if (zD) {
                lowerCase = fVar.e(i10).toLowerCase(Locale.ROOT);
                C4448t.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, fVar, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? M.h() : linkedHashMap;
    }

    private static final void c(Map<String, Integer> map, f fVar, String str, int i10) {
        String str2 = C4448t.a(fVar.getKind(), m.b.f37702a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + fVar.e(i10) + " is already one of the names for " + str2 + ' ' + fVar.e(((Number) M.i(map, str)).intValue()) + " in " + fVar);
    }

    private static final boolean d(AbstractC4557b abstractC4557b, f fVar) {
        return abstractC4557b.getConfiguration().getDecodeEnumsCaseInsensitive() && C4448t.a(fVar.getKind(), m.b.f37702a);
    }

    public static final Map<String, Integer> e(final AbstractC4557b abstractC4557b, final f descriptor) {
        C4448t.f(abstractC4557b, "<this>");
        C4448t.f(descriptor, "descriptor");
        return (Map) E.a(abstractC4557b).b(descriptor, f49167a, new a() { // from class: nb.s
            @Override // Ka.a
            public final Object invoke() {
                return t.f(descriptor, abstractC4557b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(f fVar, AbstractC4557b abstractC4557b) {
        return b(fVar, abstractC4557b);
    }

    public static final n.a<Map<String, Integer>> g() {
        return f49167a;
    }

    public static final String h(f fVar, AbstractC4557b json, int i10) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
        n(fVar, json);
        return fVar.e(i10);
    }

    public static final int i(f fVar, AbstractC4557b json, String name) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
        C4448t.f(name, "name");
        if (d(json, fVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            C4448t.e(lowerCase, "toLowerCase(...)");
            return l(fVar, json, lowerCase);
        }
        n(fVar, json);
        int iC = fVar.c(name);
        return (iC == -3 && json.getConfiguration().getUseAlternativeNames()) ? l(fVar, json, name) : iC;
    }

    public static final int j(f fVar, AbstractC4557b json, String name, String suffix) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
        C4448t.f(name, "name");
        C4448t.f(suffix, "suffix");
        int i10 = i(fVar, json, name);
        if (i10 != -3) {
            return i10;
        }
        throw new SerializationException(fVar.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static /* synthetic */ int k(f fVar, AbstractC4557b abstractC4557b, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return j(fVar, abstractC4557b, str, str2);
    }

    private static final int l(f fVar, AbstractC4557b abstractC4557b, String str) {
        Integer num = e(abstractC4557b, fVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final boolean m(f fVar, AbstractC4557b json) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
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

    public static final w n(f fVar, AbstractC4557b json) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
        if (C4448t.a(fVar.getKind(), n.a.f37703a)) {
            json.getConfiguration().l();
        }
        return null;
    }
}
