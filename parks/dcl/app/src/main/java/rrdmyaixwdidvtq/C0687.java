package rrdmyaixwdidvtq;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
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
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰΰΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter;", "Lcom/google/gson/TypeAdapterFactory;", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Lcom/google/gson/TypeAdapter;", "T", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGsonSerializableAsNullConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n13579#2:52\n1282#2,2:53\n12744#2,2:55\n13580#2:57\n3792#2:58\n4307#2:59\n4098#2,11:60\n4308#2:71\n4098#2,11:75\n1549#3:72\n1620#3,2:73\n1622#3:86\n*S KotlinDebug\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter\n*L\n16#1:52\n18#1:53,2\n20#1:55,2\n16#1:57\n26#1:58\n26#1:59\n27#1:60,11\n26#1:71\n29#1:75,11\n28#1:72\n28#1:73,2\n28#1:86\n*E\n"})
public final class C0687 implements TypeAdapterFactory {

    /* JADX INFO: renamed from: Џ040F040FЏ040FЏ040F, reason: contains not printable characters */
    public static int f4514040F040F040F040F = 2;

    /* JADX INFO: renamed from: Џ040FЏЏ040FЏ040F, reason: contains not printable characters */
    public static int f4515040F040F040F = 0;

    /* JADX INFO: renamed from: ЏЏ040FЏ040FЏ040F, reason: contains not printable characters */
    public static int f4516040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏЏЏ040FЏ040F, reason: contains not printable characters */
    public static int f4517040F040F = 3;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰΰΰΰϕ$ϕΰΰΰΰΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012R5\u0010\u0002\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00018\u00008\u0000 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R5\u0010\u0006\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00070\u0007 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"com/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4", "Lcom/google/gson/TypeAdapter;", "delegateAdapter", "kotlin.jvm.PlatformType", "getDelegateAdapter", "()Lcom/google/gson/TypeAdapter;", "elementAdapter", "Lcom/google/gson/JsonElement;", "getElementAdapter", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGsonSerializableAsNullConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n766#2:52\n857#2,2:53\n1855#2,2:55\n*S KotlinDebug\n*F\n+ 1 GsonSerializableAsNullConverter.kt\ncom/inmobile/sse/serialization/adapters/GsonSerializableAsNullConverter$create$4\n*L\n41#1:52\n41#1:53,2\n41#1:55,2\n*E\n"})
    public static final class C0688<T> extends TypeAdapter<T> {

        /* JADX INFO: renamed from: Џ040FЏЏЏ040F040F, reason: contains not printable characters */
        public static int f4518040F040F040F = 2;

        /* JADX INFO: renamed from: ЏЏ040F040F040FЏ040F, reason: contains not printable characters */
        public static int f4519040F040F040F040F = 96;

        /* JADX INFO: renamed from: ЏЏ040FЏЏ040F040F, reason: contains not printable characters */
        public static int f4520040F040F040F = 0;

        /* JADX INFO: renamed from: ЏЏЏЏЏ040F040F, reason: contains not printable characters */
        public static int f4521040F040F = 1;

        /* JADX INFO: renamed from: О041E041EОООО, reason: contains not printable characters */
        public final /* synthetic */ List<String> f4522041E041E;

        /* JADX INFO: renamed from: О041EООООО, reason: contains not printable characters */
        private final TypeAdapter<T> f4523041E;

        /* JADX INFO: renamed from: ОО041EОООО, reason: contains not printable characters */
        private final TypeAdapter<JsonElement> f4524041E;

        public C0688(Gson gson, C0687 c0687, TypeToken<T> typeToken, List<String> list) {
            this.f4522041E041E = list;
            this.f4523041E = gson.getDelegateAdapter(c0687, typeToken);
            this.f4524041E = gson.getAdapter(JsonElement.class);
        }

        /* JADX INFO: renamed from: Џ040F040FЏЏ040F040F, reason: contains not printable characters */
        public static int m11126040F040F040F040F() {
            return 1;
        }

        /* JADX INFO: renamed from: ЏЏЏ040FЏ040F040F, reason: contains not printable characters */
        public static int m11127040F040F040F() {
            return 65;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public T read2(JsonReader reader) throws IOException {
            T t = this.f4523041E.read2(reader);
            int i = f4519040F040F040F040F;
            if (((f4521040F040F + i) * i) % f4518040F040F040F != f4520040F040F040F) {
                f4519040F040F040F040F = m11127040F040F040F();
                f4520040F040F040F = 15;
            }
            int i2 = f4519040F040F040F040F;
            if ((i2 * (f4521040F040F + i2)) % f4518040F040F040F != 0) {
                f4519040F040F040F040F = m11127040F040F040F();
                f4520040F040F040F = 60;
            }
            return t;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, T value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            JsonObject asJsonObject = this.f4523041E.toJsonTree(value).getAsJsonObject();
            boolean serializeNulls = writer.getSerializeNulls();
            writer.setSerializeNulls(true);
            List<String> list = this.f4522041E041E;
            ArrayList arrayList = new ArrayList();
            for (T t : list) {
                if (asJsonObject.get((String) t) instanceof JsonNull) {
                    int i = f4519040F040F040F040F;
                    if (((f4521040F040F + i) * i) % f4518040F040F040F != f4520040F040F040F) {
                        f4519040F040F040F040F = m11127040F040F040F();
                        f4520040F040F040F = m11127040F040F040F();
                    }
                    arrayList.add(t);
                }
            }
            if (((f4519040F040F040F040F + m11126040F040F040F040F()) * f4519040F040F040F040F) % f4518040F040F040F != f4520040F040F040F) {
                f4519040F040F040F040F = m11127040F040F040F();
                f4520040F040F040F = m11127040F040F040F();
            }
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                asJsonObject.remove((String) it.next());
            }
            this.f4524041E.write(writer, asJsonObject);
            writer.setSerializeNulls(serializeNulls);
        }
    }

    /* JADX INFO: renamed from: Џ040FЏ040F040FЏ040F, reason: contains not printable characters */
    public static int m11124040F040F040F040F() {
        return 81;
    }

    /* JADX INFO: renamed from: ЏЏЏ040F040FЏ040F, reason: contains not printable characters */
    public static int m11125040F040F040F() {
        return 2;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        String name;
        Annotation annotation;
        String name2;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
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
            Annotation[] annotations = field.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "annotations");
            int length2 = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    annotation = null;
                    break;
                }
                annotation = annotations[i2];
                boolean z = annotation instanceof SerializedName;
                int i3 = f4517040F040F;
                if ((i3 * (i3 + f4516040F040F040F)) % m11125040F040F040F() != 0) {
                    f4517040F040F = 31;
                    f4515040F040F040F = 50;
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
            int length3 = annotations.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length3) {
                    Intrinsics.checkNotNullExpressionValue(name2, "name");
                    arrayList2.add(name2);
                    break;
                }
                if (annotations[i4] instanceof InterfaceC0684) {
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
            Annotation[] declaredAnnotations = field2.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "it.declaredAnnotations");
            ArrayList arrayList4 = new ArrayList();
            for (Annotation annotation2 : declaredAnnotations) {
                if (annotation2 instanceof InterfaceC0684) {
                    arrayList4.add(annotation2);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList3.add(field2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Field field3 : arrayList3) {
            Annotation[] declaredAnnotations2 = field3.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(declaredAnnotations2, "it.declaredAnnotations");
            ArrayList arrayList6 = new ArrayList();
            for (Annotation annotation3 : declaredAnnotations2) {
                if (annotation3 instanceof SerializedName) {
                    arrayList6.add(annotation3);
                }
            }
            SerializedName serializedName2 = (SerializedName) CollectionsKt.firstOrNull((List) arrayList6);
            if (serializedName2 == null || (name = serializedName2.value()) == null) {
                name = field3.getName();
            }
            arrayList5.add(name);
            int i5 = f4517040F040F;
            if ((i5 * (f4516040F040F040F + i5)) % f4514040F040F040F040F != 0) {
                f4517040F040F = 74;
                f4515040F040F040F = m11124040F040F040F040F();
            }
            int i6 = f4517040F040F;
            if (((f4516040F040F040F + i6) * i6) % f4514040F040F040F040F != f4515040F040F040F) {
                f4517040F040F = 95;
                f4515040F040F040F = 62;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C0688 c0688 = new C0688(gson, this, type, arrayList2);
        int i7 = f4517040F040F;
        if ((i7 * (f4516040F040F040F + i7)) % m11125040F040F040F() != 0) {
            f4517040F040F = m11124040F040F040F040F();
            f4515040F040F040F = 20;
        }
        return c0688;
    }
}
