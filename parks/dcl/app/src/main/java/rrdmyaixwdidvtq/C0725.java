package rrdmyaixwdidvtq;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕϕϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J-\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/serialization/adapters/InterfaceSerializer;", "T", "", "Lcom/google/gson/JsonSerializer;", "()V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0725<T> implements JsonSerializer<T> {

    /* JADX INFO: renamed from: Џ040F040F040FЏ040F040F, reason: contains not printable characters */
    public static int f4669040F040F040F040F040F = 2;

    /* JADX INFO: renamed from: Џ040FЏ040FЏ040F040F, reason: contains not printable characters */
    public static int f4670040F040F040F040F = 99;

    /* JADX INFO: renamed from: ЏЏ040F040FЏ040F040F, reason: contains not printable characters */
    public static int f4671040F040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏЏЏ040F040F040F, reason: contains not printable characters */
    public static int m11345040F040F040F() {
        return 69;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(T src, Type typeOfSrc, JsonSerializationContext context) {
        if (src != null && context != null) {
            int i = f4670040F040F040F040F;
            if ((i * (f4671040F040F040F040F + i)) % f4669040F040F040F040F040F != 0) {
                f4670040F040F040F040F = m11345040F040F040F();
                f4671040F040F040F040F = 73;
            }
            if (typeOfSrc != null) {
                return context.serialize(src, src.getClass());
            }
        }
        return JsonNull.INSTANCE;
    }
}
