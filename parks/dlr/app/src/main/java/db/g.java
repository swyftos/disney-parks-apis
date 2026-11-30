package db;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0011*\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0011*\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001f\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aS\u0010#\u001a\u00020\u0003\"\b\b\u0000\u0010!*\u00020\u001e\"\u0004\b\u0001\u0010\u0011*\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0007¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d*\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010&\u001aK\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(\"\b\b\u0000\u0010!*\u00020\u001e\"\u0004\b\u0001\u0010\u0011*\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ldb/f;", "", "value", "", "j", "(Ldb/f;Ljava/lang/String;)V", "Ldb/d;", "d", "(Ldb/d;)Ljava/lang/String;", "", "i", "(Ldb/f;Ljava/lang/Double;)V", "c", "(Ldb/d;)Ljava/lang/Double;", "", "f", "(Ldb/f;Ljava/lang/Enum;)V", "Value", "", "obj", "Ldb/k;", "valueEncoder", "k", "(Ldb/f;Ljava/util/Set;Ldb/k;)V", "Ldb/j;", "valueDecoder", "", "e", "(Ldb/d;Ldb/j;)Ljava/util/Set;", "", "", "g", "(Ldb/f;Ljava/util/Map;)V", "Key", "keyEncoder", "h", "(Ldb/f;Ljava/util/Map;Ldb/k;Ldb/k;)V", "a", "(Ldb/d;)Ljava/util/Map;", "keyDecoder", "", "b", "(Ldb/d;Ldb/j;Ldb/j;)Ljava/util/Map;", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class g {
    @NotNull
    public static final Map<String, Object> a(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return b(dVar, i.a, a.a);
    }

    @NotNull
    public static final <Key, Value> Map<Key, Value> b(@NotNull d dVar, @NotNull j<? extends Key> jVar, @NotNull j<? extends Value> jVar2) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(jVar, "keyDecoder");
        Intrinsics.checkNotNullParameter(jVar2, "valueDecoder");
        int iDecodeInt = dVar.decodeInt();
        if (iDecodeInt == 0) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < iDecodeInt; i++) {
            linkedHashMap.put(jVar.decode(dVar), jVar2.decode(dVar));
        }
        return linkedHashMap;
    }

    @Nullable
    public static final Double c(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar.decodeBoolean()) {
            return Double.valueOf(dVar.decodeDouble());
        }
        return null;
    }

    @Nullable
    public static final String d(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar.decodeBoolean()) {
            return dVar.decodeString();
        }
        return null;
    }

    @NotNull
    public static final <Value> Set<Value> e(@NotNull d dVar, @NotNull j<? extends Value> jVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(jVar, "valueDecoder");
        int iDecodeInt = dVar.decodeInt();
        if (iDecodeInt == 0) {
            return new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < iDecodeInt; i++) {
            linkedHashSet.add(jVar.decode(dVar));
        }
        return linkedHashSet;
    }

    public static final void f(@NotNull f fVar, @NotNull Enum<?> r2) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(r2, "value");
        fVar.encodeInt(r2.ordinal());
    }

    public static final void g(@NotNull f fVar, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "obj");
        h(fVar, map, i.a, a.a);
    }

    public static final <Key, Value> void h(@NotNull f fVar, @NotNull Map<Key, ? extends Value> map, @NotNull k<? super Key> kVar, @NotNull k<? super Value> kVar2) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "obj");
        Intrinsics.checkNotNullParameter(kVar, "keyEncoder");
        Intrinsics.checkNotNullParameter(kVar2, "valueEncoder");
        fVar.encodeInt(map.size());
        for (Map.Entry<Key, ? extends Value> entry : map.entrySet()) {
            Object key = entry.getKey();
            Value value = entry.getValue();
            kVar.encode(fVar, key);
            kVar2.encode(fVar, value);
        }
    }

    public static final void i(@NotNull f fVar, @Nullable Double d) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        fVar.encodeBoolean(d != null);
        if (d != null) {
            fVar.encodeDouble(d.doubleValue());
        }
    }

    public static final void j(@NotNull f fVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        fVar.encodeBoolean(str != null);
        if (str != null) {
            fVar.encodeString(str);
        }
    }

    public static final <Value> void k(@NotNull f fVar, @NotNull Set<? extends Value> set, @NotNull k<? super Value> kVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(set, "obj");
        Intrinsics.checkNotNullParameter(kVar, "valueEncoder");
        fVar.encodeInt(set.size());
        Iterator<? extends Value> it = set.iterator();
        while (it.hasNext()) {
            kVar.encode(fVar, it.next());
        }
    }
}
