package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDineAssetManager {
    private final Context context;

    @Inject
    public OppDineAssetManager(Context context) {
        this.context = context;
    }

    public String getFileDataAsString(String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = this.context.getAssets().open(str);
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                String str2 = new String(bArr);
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
                return str2;
            } catch (IOException unused2) {
                if (inputStreamOpen == null) {
                    return null;
                }
                try {
                    inputStreamOpen.close();
                    return null;
                } catch (IOException unused3) {
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
