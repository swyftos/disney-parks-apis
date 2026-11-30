package com.apptentive.android.sdk.serialization;

import java.io.DataOutput;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public interface SerializableObject {
    void writeExternal(DataOutput dataOutput) throws IOException;
}
