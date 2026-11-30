package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jq0.e1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰΰΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "gson", "Lcom/google/gson/Gson;", ServicesConstants.TYPE, "Lcom/google/gson/reflect/TypeToken;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGsonSerializableAsNullConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n13579#2:52\n1282#2,2:53\n12744#2,2:55\n13580#2:57\n3792#2:58\n4307#2:59\n4098#2,11:60\n4308#2:71\n4098#2,11:75\n1549#3:72\n1620#3,2:73\n1622#3:86\n*S KotlinDebug\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter\n*L\n16#1:52\n18#1:53,2\n20#1:55,2\n16#1:57\n26#1:58\n26#1:59\n27#1:60,11\n26#1:71\n29#1:75,11\n28#1:72\n28#1:73,2\n28#1:86\n*E\n"})
public final class C0076 implements TypeAdapterFactory {
    public static int a = 3;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰΰΰΰϕ$ϕΰΰΰΰΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012R5\u0010\u0002\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00018\u00008\u0000 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R5\u0010\u0006\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00070\u0007 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"com/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4", "Lcom/google/gson/TypeAdapter;", "delegateAdapter", "kotlin.jvm.PlatformType", "getDelegateAdapter", "()Lcom/google/gson/TypeAdapter;", "elementAdapter", "Lcom/google/gson/JsonElement;", "getElementAdapter", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", ServicesConstants.VALUE, "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGsonSerializableAsNullConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n766#2:52\n857#2,2:53\n1855#2,2:55\n*S KotlinDebug\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4\n*L\n41#1:52\n41#1:53,2\n41#1:55,2\n*E\n"})
    public static final class C0077<T> extends TypeAdapter<T> {
        public static int d = 96;
        public static int e = 1;
        public static int f = 2;
        public static int g;
        private final TypeAdapter<T> a;
        private final TypeAdapter<JsonElement> b;
        public final /* synthetic */ List<String> c;

        public C0077(Gson gson, C0076 c0076, TypeToken<T> typeToken, List<String> list) {
            this.c = list;
            this.a = gson.getDelegateAdapter(c0076, typeToken);
            this.b = gson.getAdapter(JsonElement.class);
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 65;
        }

        public T read(@Nullable JsonReader reader) {
            T t = (T) this.a.read(reader);
            int i = d;
            if (((e + i) * i) % f != g) {
                d = b();
                g = 15;
            }
            int i2 = d;
            if ((i2 * (e + i2)) % f != 0) {
                d = b();
                g = 60;
            }
            return t;
        }

        public void write(@NotNull JsonWriter writer, T value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            JsonObject asJsonObject = this.a.toJsonTree(value).getAsJsonObject();
            boolean serializeNulls = writer.getSerializeNulls();
            writer.setSerializeNulls(true);
            List<String> list = this.c;
            ArrayList arrayList = new ArrayList();
            for (T t : list) {
                if (asJsonObject.get((String) t) instanceof JsonNull) {
                    int i = d;
                    if (((e + i) * i) % f != g) {
                        d = b();
                        g = b();
                    }
                    arrayList.add(t);
                }
            }
            if (((d + a()) * d) % f != g) {
                d = b();
                g = b();
            }
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                asJsonObject.remove((String) it.next());
            }
            this.b.write(writer, asJsonObject);
            writer.setSerializeNulls(serializeNulls);
        }
    }

    public static int a() {
        return 81;
    }

    public static int b() {
        return 2;
    }

    @Nullable
    public <T> TypeAdapter<T> create(@NotNull Gson gson, @NotNull TypeToken<T> type) {
        String name;
        Annotation annotation;
        String name2;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
        Field[] declaredFields = type.getRawType().getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "declaredFields");
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Field field = declaredFields[i];
            Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "annotations");
            int length2 = declaredAnnotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    annotation = null;
                    break;
                }
                annotation = declaredAnnotations[i2];
                boolean z = annotation instanceof SerializedName;
                int i3 = a;
                if ((i3 * (i3 + c)) % b() != 0) {
                    a = 31;
                    b = 50;
                }
                if (z) {
                    break;
                }
                i2++;
            }
            SerializedName serializedName = annotation instanceof SerializedName ? (SerializedName) annotation : null;
            if (serializedName == null || (name2 = serializedName.value()) == null) {
                name2 = field.getName();
            }
            int length3 = declaredAnnotations.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length3) {
                    Intrinsics.checkNotNullExpressionValue(name2, "name");
                    arrayList2.add(name2);
                    break;
                }
                if (declaredAnnotations[i4] instanceof e1) {
                    Intrinsics.checkNotNullExpressionValue(name2, "name");
                    arrayList.add(name2);
                    break;
                }
                i4++;
            }
            i++;
        }
        ArrayList<Field> arrayList3 = new ArrayList();
        for (Field field2 : declaredFields) {
            Annotation[] declaredAnnotations2 = field2.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(declaredAnnotations2, "it.declaredAnnotations");
            ArrayList arrayList4 = new ArrayList();
            for (Annotation annotation2 : declaredAnnotations2) {
                if (annotation2 instanceof e1) {
                    arrayList4.add(annotation2);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList3.add(field2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Field field3 : arrayList3) {
            Annotation[] declaredAnnotations3 = field3.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(declaredAnnotations3, "it.declaredAnnotations");
            ArrayList arrayList6 = new ArrayList();
            for (Annotation annotation3 : declaredAnnotations3) {
                if (annotation3 instanceof SerializedName) {
                    arrayList6.add(annotation3);
                }
            }
            SerializedName serializedName2 = (SerializedName) CollectionsKt.firstOrNull(arrayList6);
            if (serializedName2 == null || (name = serializedName2.value()) == null) {
                name = field3.getName();
            }
            arrayList5.add(name);
            int i5 = a;
            if ((i5 * (c + i5)) % d != 0) {
                a = 74;
                b = a();
            }
            int i6 = a;
            if (((c + i6) * i6) % d != b) {
                a = 95;
                b = 62;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C0077 c0077 = new C0077(gson, this, type, arrayList2);
        int i7 = a;
        if ((i7 * (c + i7)) % b() != 0) {
            a = a();
            b = 20;
        }
        return c0077;
    }
}
