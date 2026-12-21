package com.microblink.blinkcard.secured;

import android.content.Context;
import android.os.Parcel;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.microblink.blinkcard.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIlIIlIll implements Runnable {
    public final /* synthetic */ String IlIllIlIIl;
    public final /* synthetic */ BaseIntentTransferable IllIIIllII;
    public final /* synthetic */ Context llIIlIlIIl;

    public lIIlIIlIll(Context context, String str, BaseIntentTransferable baseIntentTransferable) {
        this.llIIlIlIIl = context;
        this.IlIllIlIIl = str;
        this.IllIIIllII = baseIntentTransferable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = new File(this.llIIlIlIIl.getFilesDir(), "microblink_intent_data");
        file.mkdirs();
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, this.IlIllIlIIl)));
            Parcel parcelObtain = Parcel.obtain();
            this.IllIIIllII.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            bufferedOutputStream.write(bArrMarshall);
            bufferedOutputStream.close();
        } catch (IOException unused) {
            Log.w(this, "Error while storing intent transferable data.", new Object[0]);
        }
    }
}
