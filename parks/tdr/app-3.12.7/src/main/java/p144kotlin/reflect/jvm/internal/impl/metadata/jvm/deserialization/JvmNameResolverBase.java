package p144kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import Pa.f;
import Ua.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.IndexedValue;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p144kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class JvmNameResolverBase implements NameResolver {
    public static final Companion Companion = new Companion(null);
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f47307kotlin;
    private final Set<Integer> localNameIndices;
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    private final String[] strings;

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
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
        String strV0 = C4423q.v0(C4423q.n('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f47307kotlin = strV0;
        List<String> listN = C4423q.n(strV0 + "/Any", strV0 + "/Nothing", strV0 + "/Unit", strV0 + "/Throwable", strV0 + "/Number", strV0 + "/Byte", strV0 + "/Double", strV0 + "/Float", strV0 + "/Int", strV0 + "/Long", strV0 + "/Short", strV0 + "/Boolean", strV0 + "/Char", strV0 + "/CharSequence", strV0 + "/String", strV0 + "/Comparable", strV0 + "/Enum", strV0 + "/Array", strV0 + "/ByteArray", strV0 + "/DoubleArray", strV0 + "/FloatArray", strV0 + "/IntArray", strV0 + "/LongArray", strV0 + "/ShortArray", strV0 + "/BooleanArray", strV0 + "/CharArray", strV0 + "/Cloneable", strV0 + "/Annotation", strV0 + "/collections/Iterable", strV0 + "/collections/MutableIterable", strV0 + "/collections/Collection", strV0 + "/collections/MutableCollection", strV0 + "/collections/List", strV0 + "/collections/MutableList", strV0 + "/collections/Set", strV0 + "/collections/MutableSet", strV0 + "/collections/Map", strV0 + "/collections/MutableMap", strV0 + "/collections/Map.Entry", strV0 + "/collections/MutableMap.MutableEntry", strV0 + "/collections/Iterator", strV0 + "/collections/MutableIterator", strV0 + "/collections/ListIterator", strV0 + "/collections/MutableListIterator");
        PREDEFINED_STRINGS = listN;
        Iterable<IndexedValue> iterableI1 = C4423q.i1(listN);
        LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C4423q.v(iterableI1, 10)), 16));
        for (IndexedValue indexedValue : iterableI1) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        PREDEFINED_STRINGS_MAP = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set<Integer> localNameIndices, List<JvmProtoBuf.StringTableTypes.Record> records) {
        C4448t.f(strings, "strings");
        C4448t.f(localNameIndices, "localNameIndices");
        C4448t.f(records, "records");
        this.strings = strings;
        this.localNameIndices = localNameIndices;
        this.records = records;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getQualifiedClassName(int i10) {
        return getString(i10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i10) {
        String strSubstring;
        JvmProtoBuf.StringTableTypes.Record record = this.records.get(i10);
        if (record.hasString()) {
            strSubstring = record.getString();
        } else if (record.hasPredefinedIndex()) {
            List<String> list = PREDEFINED_STRINGS;
            int size = list.size();
            int predefinedIndex = record.getPredefinedIndex();
            if (predefinedIndex < 0 || predefinedIndex >= size) {
                strSubstring = this.strings[i10];
            } else {
                strSubstring = list.get(record.getPredefinedIndex());
            }
        } else {
            strSubstring = this.strings[i10];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            C4448t.c(substringIndexList);
            Integer num = substringIndexList.get(0);
            Integer num2 = substringIndexList.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                C4448t.c(strSubstring);
                C4448t.c(num);
                int iIntValue = num.intValue();
                C4448t.c(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                C4448t.e(strSubstring, "substring(...)");
            }
        }
        String strG = strSubstring;
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            C4448t.c(replaceCharList);
            Integer num3 = replaceCharList.get(0);
            Integer num4 = replaceCharList.get(1);
            C4448t.c(strG);
            strG = s.G(strG, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strG2 = strG;
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                C4448t.c(strG2);
                strG2 = s.G(strG2, '$', '.', false, 4, null);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strG2.length() >= 2) {
                    C4448t.c(strG2);
                    strG2 = strG2.substring(1, strG2.length() - 1);
                    C4448t.e(strG2, "substring(...)");
                }
                String str = strG2;
                C4448t.c(str);
                strG2 = s.G(str, '$', '.', false, 4, null);
            }
        }
        C4448t.c(strG2);
        return strG2;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean isLocalClassName(int i10) {
        return this.localNameIndices.contains(Integer.valueOf(i10));
    }
}
