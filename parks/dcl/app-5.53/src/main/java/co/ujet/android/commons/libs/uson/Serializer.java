package co.ujet.android.commons.libs.uson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface Serializer {
    <T> T deserialize(String str, TypeToken<T> typeToken);

    <T> T deserialize(String str, Class<T> cls);

    String serialize(Object obj);

    <T> String serialize(T t, TypeToken<T> typeToken);

    <T> String serialize(Object obj, Class<T> cls);
}
