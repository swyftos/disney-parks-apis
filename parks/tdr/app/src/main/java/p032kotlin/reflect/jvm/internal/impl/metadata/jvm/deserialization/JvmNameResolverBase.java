package p032kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import Pa.f;
import Ua.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.IndexedValue;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p032kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class JvmNameResolverBase implements NameResolver {
    public static final Companion Companion = new Companion(null);
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f1kotlin;
    private final Set<Integer> localNameIndices;
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    private final String[] strings;

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        String strV0 = C1321q.v0(C1321q.n('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f1kotlin = strV0;
        List<String> listN = C1321q.n(strV0 + "/Any", strV0 + "/Nothing", strV0 + "/Unit", strV0 + "/Throwable", strV0 + "/Number", strV0 + "/Byte", strV0 + "/Double", strV0 + "/Float", strV0 + "/Int", strV0 + "/Long", strV0 + "/Short", strV0 + "/Boolean", strV0 + "/Char", strV0 + "/CharSequence", strV0 + "/String", strV0 + "/Comparable", strV0 + "/Enum", strV0 + "/Array", strV0 + "/ByteArray", strV0 + "/DoubleArray", strV0 + "/FloatArray", strV0 + "/IntArray", strV0 + "/LongArray", strV0 + "/ShortArray", strV0 + "/BooleanArray", strV0 + "/CharArray", strV0 + "/Cloneable", strV0 + "/Annotation", strV0 + "/collections/Iterable", strV0 + "/collections/MutableIterable", strV0 + "/collections/Collection", strV0 + "/collections/MutableCollection", strV0 + "/collections/List", strV0 + "/collections/MutableList", strV0 + "/collections/Set", strV0 + "/collections/MutableSet", strV0 + "/collections/Map", strV0 + "/collections/MutableMap", strV0 + "/collections/Map.Entry", strV0 + "/collections/MutableMap.MutableEntry", strV0 + "/collections/Iterator", strV0 + "/collections/MutableIterator", strV0 + "/collections/ListIterator", strV0 + "/collections/MutableListIterator");
        PREDEFINED_STRINGS = listN;
        Iterable<IndexedValue> iterableI1 = C1321q.i1(listN);
        LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C1321q.v(iterableI1, 10)), 16));
        for (IndexedValue indexedValue : iterableI1) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        PREDEFINED_STRINGS_MAP = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set<Integer> localNameIndices, List<JvmProtoBuf.StringTableTypes.Record> records) {
        C1346t.f(strings, "strings");
        C1346t.f(localNameIndices, "localNameIndices");
        C1346t.f(records, "records");
        this.strings = strings;
        this.localNameIndices = localNameIndices;
        this.records = records;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getQualifiedClassName(int i) {
        return getString(i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i) {
        String strSubstring;
        JvmProtoBuf.StringTableTypes.Record record = this.records.get(i);
        if (record.hasString()) {
            strSubstring = record.getString();
        } else if (record.hasPredefinedIndex()) {
            List<String> list = PREDEFINED_STRINGS;
            int size = list.size();
            int predefinedIndex = record.getPredefinedIndex();
            if (predefinedIndex < 0 || predefinedIndex >= size) {
                strSubstring = this.strings[i];
            } else {
                strSubstring = list.get(record.getPredefinedIndex());
            }
        } else {
            strSubstring = this.strings[i];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            C1346t.c(substringIndexList);
            Integer num = substringIndexList.get(0);
            Integer num2 = substringIndexList.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                C1346t.c(strSubstring);
                C1346t.c(num);
                int iIntValue = num.intValue();
                C1346t.c(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                C1346t.e(strSubstring, "substring(...)");
            }
        }
        String strG = strSubstring;
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            C1346t.c(replaceCharList);
            Integer num3 = replaceCharList.get(0);
            Integer num4 = replaceCharList.get(1);
            C1346t.c(strG);
            strG = s.G(strG, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strG2 = strG;
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                C1346t.c(strG2);
                strG2 = s.G(strG2, '$', '.', false, 4, null);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strG2.length() >= 2) {
                    C1346t.c(strG2);
                    strG2 = strG2.substring(1, strG2.length() - 1);
                    C1346t.e(strG2, "substring(...)");
                }
                String str = strG2;
                C1346t.c(str);
                strG2 = s.G(str, '$', '.', false, 4, null);
            }
        }
        C1346t.c(strG2);
        return strG2;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean isLocalClassName(int i) {
        return this.localNameIndices.contains(Integer.valueOf(i));
    }
}
