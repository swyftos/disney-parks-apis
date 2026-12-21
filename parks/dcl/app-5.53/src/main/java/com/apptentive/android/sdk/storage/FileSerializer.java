package com.apptentive.android.sdk.storage;

import androidx.core.util.AtomicFile;
import com.apptentive.android.sdk.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class FileSerializer implements Serializer {
    private final File file;

    public FileSerializer(File file) {
        if (file == null) {
            throw new IllegalArgumentException("'file' is null");
        }
        this.file = file;
    }

    @Override // com.apptentive.android.sdk.storage.Serializer
    public void serialize(Object obj) throws SerializerException {
        FileOutputStream fileOutputStreamStartWrite;
        this.file.getParentFile().mkdirs();
        AtomicFile atomicFile = new AtomicFile(this.file);
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                serialize(fileOutputStreamStartWrite, obj);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e) {
                e = e;
                atomicFile.failWrite(fileOutputStreamStartWrite);
                throw new SerializerException(e);
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStreamStartWrite = null;
        }
    }

    @Override // com.apptentive.android.sdk.storage.Serializer
    public Object deserialize() throws SerializerException {
        return deserialize(this.file);
    }

    protected void serialize(FileOutputStream fileOutputStream, Object obj) throws Exception {
        ObjectOutputStream objectOutputStream;
        Throwable th;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                Util.ensureClosed(objectOutputStream);
            } catch (Throwable th2) {
                th = th2;
                Util.ensureClosed(objectOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            objectOutputStream = null;
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    protected Object deserialize(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e;
        try {
            try {
                fileInputStream = new FileInputStream((File) file);
                try {
                    OverrideSerialVersionUIDObjectInputStream overrideSerialVersionUIDObjectInputStream = new OverrideSerialVersionUIDObjectInputStream(fileInputStream);
                    try {
                        Object object = overrideSerialVersionUIDObjectInputStream.readObject();
                        Util.ensureClosed(fileInputStream);
                        Util.ensureClosed(overrideSerialVersionUIDObjectInputStream);
                        return object;
                    } catch (Exception e2) {
                        e = e2;
                        throw new SerializerException(e);
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th2) {
                    file = 0;
                    th = th2;
                    Util.ensureClosed(fileInputStream);
                    Util.ensureClosed(file);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            file = 0;
        }
    }
}
