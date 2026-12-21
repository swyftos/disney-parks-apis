package co.ujet.android.commons.libs.uson;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class ClassMetadataCache {
    private HashMap<Class, ClassMetadata> classMetadataMap = new HashMap<>();

    public synchronized ClassMetadata get(Class cls) {
        ClassMetadata classMetadata;
        String serializedName;
        classMetadata = this.classMetadataMap.get(cls);
        if (classMetadata == null) {
            classMetadata = new ClassMetadata();
            for (Field field : cls.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers) && (serializedName = getSerializedName(field)) != null) {
                    if (!field.isAccessible()) {
                        try {
                            field.setAccessible(true);
                            classMetadata.add(field, serializedName);
                        } catch (SecurityException unused) {
                        }
                    } else {
                        classMetadata.add(field, serializedName);
                    }
                }
            }
            this.classMetadataMap.put(cls, classMetadata);
        }
        return classMetadata;
    }

    private String getSerializedName(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName != null) {
            return serializedName.value();
        }
        return null;
    }
}
