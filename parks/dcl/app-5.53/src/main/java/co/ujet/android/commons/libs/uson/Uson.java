package co.ujet.android.commons.libs.uson;

import java.lang.ref.SoftReference;
import java.lang.reflect.Type;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Uson implements Serializer {
    private static SoftReference<Uson> reference;
    private final TypeConverters typeConverters = new TypeConverters(new ClassMetadataCache());

    public static Uson getInstance() {
        SoftReference<Uson> softReference = reference;
        Uson uson = softReference != null ? softReference.get() : null;
        if (uson != null) {
            return uson;
        }
        Uson uson2 = new Uson();
        reference = new SoftReference<>(uson2);
        return uson2;
    }

    @Override // co.ujet.android.commons.libs.uson.Serializer
    public String serialize(Object obj) {
        return toJson(obj);
    }

    @Override // co.ujet.android.commons.libs.uson.Serializer
    public <T> String serialize(Object obj, Class<T> cls) {
        return toJson(obj, cls);
    }

    @Override // co.ujet.android.commons.libs.uson.Serializer
    public <T> String serialize(T t, TypeToken<T> typeToken) {
        return toJson(t, typeToken);
    }

    @Override // co.ujet.android.commons.libs.uson.Serializer
    public <T> T deserialize(String str, Class<T> cls) {
        return (T) fromJson(str, (Class) cls);
    }

    @Override // co.ujet.android.commons.libs.uson.Serializer
    public <T> T deserialize(String str, TypeToken<T> typeToken) {
        return (T) fromJson(str, (TypeToken) typeToken);
    }

    public <T> T fromJson(String str, Class<T> cls) throws UsonException {
        return (T) fromJson(str, (TypeToken) new TypeToken<>(cls));
    }

    public <T> T fromJson(String str, TypeToken<T> typeToken) {
        return (T) fromJson((Object) str, (TypeToken) typeToken);
    }

    private <T> T fromJson(Object obj, TypeToken<T> typeToken) throws UsonException {
        if (obj == null) {
            return null;
        }
        return this.typeConverters.getConverter(typeToken).convert(obj);
    }

    public String toJson(Object obj) throws UsonException {
        return toJson(obj, (TypeToken<Object>) new TypeToken(obj.getClass()));
    }

    public <T> String toJson(Object obj, Class<T> cls) throws UsonException {
        return toJson(obj, new TypeToken<>(cls));
    }

    public <T> String toJson(T t, TypeToken<T> typeToken) throws UsonException {
        if (t == null) {
            return JSONObject.NULL.toString();
        }
        JSONStringer jSONStringer = new JSONStringer();
        this.typeConverters.getConverter(typeToken).toJson(t, jSONStringer);
        return jSONStringer.toString();
    }

    public <T> Object fromJson(String str, Type type) {
        return this.typeConverters.getConverter(new TypeToken<>(type)).convert(str);
    }
}
