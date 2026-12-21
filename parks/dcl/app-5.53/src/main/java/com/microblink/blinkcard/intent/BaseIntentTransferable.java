package com.microblink.blinkcard.intent;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.MicroblinkSDK;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.microblink.blinkcard.secured.IIIIIIIlII;
import com.microblink.blinkcard.secured.lIIlIIlIll;
import com.microblink.blinkcard.secured.lIllIIIlll;
import com.microblink.blinkcard.secured.lllIIlllII;
import com.newrelic.agent.android.api.v1.Defaults;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseIntentTransferable<T extends BaseIntentTransferable<T>> implements MBIntentTransferable {
    private String llIIlIlIIl;

    protected abstract String IlIllIlIIl();

    @Override // com.microblink.blinkcard.intent.MBIntentTransferable
    public void clearSavedState() {
        IntentDataTransferMode intentDataTransferMode;
        String str = this.llIIlIlIIl;
        if (str == null || (intentDataTransferMode = MicroblinkSDK.getIntentDataTransferMode()) == IntentDataTransferMode.STANDARD) {
            return;
        }
        lllIIlllII llliillliiLlIIlIlIIl = lllIIlllII.llIIlIlIIl();
        Context applicationContext = MicroblinkSDK.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = intentDataTransferMode == IntentDataTransferMode.PERSISTED_OPTIMISED;
        llliillliiLlIIlIlIIl.IlIllIlIIl.remove(str);
        if (z) {
            llliillliiLlIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new lIllIIIlll(llliillliiLlIIlIlIIl, applicationContext, str));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.microblink.blinkcard.intent.MBIntentTransferable
    public final boolean existsInIntent(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra(IlIllIlIIl());
        if (stringExtra == null || ((str = this.llIIlIlIIl) != null && !stringExtra.equals(str))) {
            stringExtra = null;
        }
        return stringExtra != null;
    }

    protected abstract Parcelable.Creator llIIlIlIIl();

    protected void llIIlIlIIl(Parcel parcel) {
        this.llIIlIlIIl = parcel.readString();
    }

    protected abstract void llIIlIlIIl(BaseIntentTransferable baseIntentTransferable);

    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.intent.MBIntentTransferable
    public final void loadFromIntent(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra(IlIllIlIIl());
        byte[] bArr = null;
        MBIntentTransferable mBIntentTransferable = null;
        bArr = null;
        if (stringExtra == null || ((str = this.llIIlIlIIl) != null && !stringExtra.equals(str))) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            throw new IllegalStateException("Expected intent transferable object does not exist in the intent!");
        }
        Parcelable.Creator creatorLlIIlIlIIl = llIIlIlIIl();
        IntentDataTransferMode intentDataTransferMode = MicroblinkSDK.getIntentDataTransferMode();
        if (intentDataTransferMode == IntentDataTransferMode.STANDARD) {
            byte[] byteArrayExtra = intent.getByteArrayExtra(stringExtra);
            if (byteArrayExtra != null) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
                parcelObtain.setDataPosition(0);
                mBIntentTransferable = (MBIntentTransferable) creatorLlIIlIlIIl.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
        } else {
            lllIIlllII llliillliiLlIIlIlIIl = lllIIlllII.llIIlIlIIl();
            Context applicationContext = MicroblinkSDK.getApplicationContext();
            if (applicationContext == null) {
                throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
            }
            Object[] objArr = intentDataTransferMode == IntentDataTransferMode.PERSISTED_OPTIMISED;
            llliillliiLlIIlIlIIl.getClass();
            try {
                MBIntentTransferable mBIntentTransferable2 = (MBIntentTransferable) llliillliiLlIIlIlIIl.IlIllIlIIl.get(stringExtra);
                boolean zIsEmpty = true ^ llliillliiLlIIlIlIIl.IlIllIlIIl.isEmpty();
                llliillliiLlIIlIlIIl.IlIllIlIIl.remove(stringExtra);
                if (objArr == true) {
                    if (mBIntentTransferable2 == null) {
                        File file = new File(applicationContext.getFilesDir(), "microblink_intent_data/".concat(stringExtra));
                        if (file.exists()) {
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr2 = new byte[Defaults.RESPONSE_BODY_LIMIT];
                                while (true) {
                                    int i = bufferedInputStream.read(bArr2);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr2, 0, i);
                                    }
                                }
                                byteArrayOutputStream.flush();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedInputStream.close();
                                byteArrayOutputStream.close();
                                bArr = byteArray;
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (bArr != null) {
                            Parcel parcelObtain2 = Parcel.obtain();
                            parcelObtain2.unmarshall(bArr, 0, bArr.length);
                            parcelObtain2.setDataPosition(0);
                            mBIntentTransferable = (MBIntentTransferable) creatorLlIIlIlIIl.createFromParcel(parcelObtain2);
                            parcelObtain2.recycle();
                        } else {
                            mBIntentTransferable = mBIntentTransferable2;
                        }
                    } else {
                        mBIntentTransferable = mBIntentTransferable2;
                    }
                    llliillliiLlIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new IIIIIIIlII(llliillliiLlIIlIlIIl, applicationContext, zIsEmpty, stringExtra));
                } else {
                    mBIntentTransferable = mBIntentTransferable2;
                }
            } catch (ClassCastException unused) {
                throw new IllegalStateException("Previously stored transferable data is of unexpected type!");
            }
        }
        BaseIntentTransferable baseIntentTransferable = (BaseIntentTransferable) mBIntentTransferable;
        if (baseIntentTransferable == null) {
            throw new IllegalStateException("Intent transferable object cannot be loaded.");
        }
        this.llIIlIlIIl = baseIntentTransferable.llIIlIlIIl;
        llIIlIlIIl(baseIntentTransferable);
    }

    @Override // com.microblink.blinkcard.intent.MBIntentTransferable
    public void saveState() {
        IntentDataTransferMode intentDataTransferMode;
        String str = this.llIIlIlIIl;
        if (str == null || (intentDataTransferMode = MicroblinkSDK.getIntentDataTransferMode()) == IntentDataTransferMode.STANDARD) {
            return;
        }
        lllIIlllII llliillliiLlIIlIlIIl = lllIIlllII.llIIlIlIIl();
        Context applicationContext = MicroblinkSDK.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = intentDataTransferMode == IntentDataTransferMode.PERSISTED_OPTIMISED;
        llliillliiLlIIlIlIIl.IlIllIlIIl.put(str, this);
        if (z) {
            llliillliiLlIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new lIIlIIlIll(applicationContext, str, this));
        }
    }

    @Override // com.microblink.blinkcard.intent.MBIntentTransferable
    public void saveToIntent(Intent intent) {
        if (this.llIIlIlIIl == null) {
            this.llIIlIlIIl = UUID.randomUUID().toString();
        }
        intent.putExtra(IlIllIlIIl(), this.llIIlIlIIl);
        String str = this.llIIlIlIIl;
        IntentDataTransferMode intentDataTransferMode = MicroblinkSDK.getIntentDataTransferMode();
        if (intentDataTransferMode == IntentDataTransferMode.STANDARD) {
            Parcel parcelObtain = Parcel.obtain();
            writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 65536) {
                throw new IllegalStateException("Data cannot be saved to intent because its size exceeds intent limit!");
            }
            intent.putExtra(str, bArrMarshall);
            return;
        }
        lllIIlllII llliillliiLlIIlIlIIl = lllIIlllII.llIIlIlIIl();
        Context applicationContext = MicroblinkSDK.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = intentDataTransferMode == IntentDataTransferMode.PERSISTED_OPTIMISED;
        llliillliiLlIIlIlIIl.IlIllIlIIl.put(str, this);
        if (z) {
            llliillliiLlIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new lIIlIIlIll(applicationContext, str, this));
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.llIIlIlIIl);
    }
}
