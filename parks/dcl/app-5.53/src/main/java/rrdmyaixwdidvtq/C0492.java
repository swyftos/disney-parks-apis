package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕϕϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J-\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/serialization/adapters/InterfaceSerializer;", "T", "", "Lcom/google/gson/JsonSerializer;", "()V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0492<T> implements JsonSerializer<T> {

    /* JADX INFO: renamed from: Џ040F040F040FЏ040F040F, reason: contains not printable characters */
    public static int f2006040F040F040F040F040F = 2;

    /* JADX INFO: renamed from: Џ040FЏ040FЏ040F040F, reason: contains not printable characters */
    public static int f2007040F040F040F040F = 99;

    /* JADX INFO: renamed from: ЏЏ040F040FЏ040F040F, reason: contains not printable characters */
    public static int f2008040F040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏЏЏ040F040F040F, reason: contains not printable characters */
    public static int m4015040F040F040F() {
        return 69;
    }

    public JsonElement serialize(T src, Type typeOfSrc, JsonSerializationContext context) {
        if (src != null && context != null) {
            int i = f2007040F040F040F040F;
            if ((i * (f2008040F040F040F040F + i)) % f2006040F040F040F040F040F != 0) {
                f2007040F040F040F040F = m4015040F040F040F();
                f2008040F040F040F040F = 73;
            }
            if (typeOfSrc != null) {
                return context.serialize(src, src.getClass());
            }
        }
        return JsonNull.INSTANCE;
    }
}
