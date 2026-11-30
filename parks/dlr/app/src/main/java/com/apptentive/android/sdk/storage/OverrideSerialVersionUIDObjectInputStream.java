package com.apptentive.android.sdk.storage;

import fb.d;
import fb.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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
                    d.o(g.UTIL, "Overriding serialized '%s' version mismatch:\n\tlocal serialVersionUID = %s\n\tstream serialVersionUID = %s", classDescriptor.getName(), Long.valueOf(serialVersionUID), Long.valueOf(serialVersionUID2));
                    return objectStreamClassLookup;
                }
            }
            return classDescriptor;
        } catch (ClassNotFoundException unused) {
            d.o(g.UTIL, "No local class for: %s ", classDescriptor.getName());
            return classDescriptor;
        }
    }
}
