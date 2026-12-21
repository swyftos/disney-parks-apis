package com.apptentive.android.sdk.serialization;

import com.apptentive.android.sdk.Encryption;
import com.apptentive.android.sdk.util.Util;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class ObjectSerialization {
    public static <T extends SerializableObject> T deserialize(File file, Class<T> cls) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                DataInputStream dataInputStream = new DataInputStream(fileInputStream2);
                try {
                    Constructor<T> declaredConstructor = cls.getDeclaredConstructor(DataInput.class);
                    declaredConstructor.setAccessible(true);
                    T tNewInstance = declaredConstructor.newInstance(dataInputStream);
                    Util.ensureClosed(fileInputStream2);
                    return tNewInstance;
                } catch (Exception e) {
                    throw new IOException("Unable to instantiate class: " + cls, e);
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                Util.ensureClosed(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static <T extends SerializableObject> T deserialize(File file, Class<T> cls, Encryption encryption) throws Throwable {
        try {
            byte[] bArrDecrypt = encryption.decrypt(Util.readBytes(file));
            ByteArrayInputStream byteArrayInputStream = null;
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrDecrypt);
                try {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream2);
                    Constructor<T> declaredConstructor = cls.getDeclaredConstructor(DataInput.class);
                    declaredConstructor.setAccessible(true);
                    T tNewInstance = declaredConstructor.newInstance(dataInputStream);
                    Util.ensureClosed(byteArrayInputStream2);
                    return tNewInstance;
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    Util.ensureClosed(byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            throw new IOException("Unable to instantiate class: " + cls, e);
        }
    }
}
