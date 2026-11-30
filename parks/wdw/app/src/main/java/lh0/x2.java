package lh0;

import android.content.Context;
import android.os.Parcel;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class x2 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ BaseIntentTransferable c;

    public x2(Context context, String str, BaseIntentTransferable baseIntentTransferable) {
        this.a = context;
        this.b = str;
        this.c = baseIntentTransferable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = new File(this.a.getFilesDir(), "microblink_intent_data");
        file.mkdirs();
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, this.b)));
            Parcel parcelObtain = Parcel.obtain();
            this.c.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            bufferedOutputStream.write(bArrMarshall);
            bufferedOutputStream.close();
        } catch (IOException unused) {
            com.microblink.blinkcard.util.b.l(this, "Error while storing intent transferable data.", new Object[0]);
        }
    }
}
