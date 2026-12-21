package com.apptentive.android.sdk.storage;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class OverrideSerialVersionUIDObjectInputStream extends ObjectInputStream {
    OverrideSerialVersionUIDObjectInputStream(InputStream inputStream) throws IOException {
        super(inputStream);
    }

    @Override // java.io.ObjectInputStream
    protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
        ObjectStreamClass classDescriptor = super.readClassDescriptor();
        try {
            ObjectStreamClass objectStreamClassLookup = ObjectStreamClass.lookup(Class.forName(classDescriptor.getName()));
            if (objectStreamClassLookup != null) {
                long serialVersionUID = objectStreamClassLookup.getSerialVersionUID();
                long serialVersionUID2 = classDescriptor.getSerialVersionUID();
                if (serialVersionUID2 != serialVersionUID) {
                    Log.w(LogTags.UTIL, "Overriding serialized '%s' version mismatch:\n\tlocal serialVersionUID = %s\n\tstream serialVersionUID = %s", new Object[]{classDescriptor.getName(), Long.valueOf(serialVersionUID), Long.valueOf(serialVersionUID2)});
                    return objectStreamClassLookup;
                }
            }
            return classDescriptor;
        } catch (ClassNotFoundException unused) {
            Log.w(LogTags.UTIL, "No local class for: %s ", new Object[]{classDescriptor.getName()});
            return classDescriptor;
        }
    }
}
