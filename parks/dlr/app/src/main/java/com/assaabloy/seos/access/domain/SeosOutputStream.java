package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SeosOutputStream {
    private FluentOutputStream output = new FluentOutputStream();

    public int size() {
        return this.output.size();
    }

    public byte[] toByteArray() {
        return this.output.toByteArray();
    }

    public void writeSeosObject(WritableSeosObject writableSeosObject) throws IOException {
        byte[] bArrSeosData = writableSeosObject.seosData();
        if (writableSeosObject.writeEmpty() || (bArrSeosData != null && bArrSeosData.length > 0)) {
            if (bArrSeosData == null) {
                bArrSeosData = new byte[0];
            }
            this.output.write(writableSeosObject.seosTag().toBytes()).writeLength(bArrSeosData.length).write(bArrSeosData);
        }
    }
}
