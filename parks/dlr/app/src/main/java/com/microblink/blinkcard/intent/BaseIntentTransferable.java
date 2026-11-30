package com.microblink.blinkcard.intent;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.MicroblinkSDK;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.newrelic.agent.android.api.v1.Defaults;
import dg0.b;
import dg0.l5;
import dg0.s3;
import dg0.x2;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.UUID;
import nf0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class BaseIntentTransferable<T extends BaseIntentTransferable<T>> implements MBIntentTransferable {
    private String a;

    protected abstract String a();

    public void b() {
        a aVarB;
        String str = this.a;
        if (str == null || (aVarB = MicroblinkSDK.b()) == a.STANDARD) {
            return;
        }
        l5 l5VarA = l5.a();
        Context contextA = MicroblinkSDK.a();
        if (contextA == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = aVarB == a.PERSISTED_OPTIMISED;
        l5VarA.b.remove(str);
        if (z) {
            l5VarA.a.b(new s3(l5VarA, contextA, str));
        }
    }

    protected abstract Parcelable.Creator c();

    protected void d(Parcel parcel) {
        this.a = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected abstract void e(BaseIntentTransferable baseIntentTransferable);

    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra(a());
        byte[] bArr = null;
        MBIntentTransferable mBIntentTransferable = null;
        bArr = null;
        if (stringExtra == null || ((str = this.a) != null && !stringExtra.equals(str))) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            throw new IllegalStateException("Expected intent transferable object does not exist in the intent!");
        }
        Parcelable.Creator creatorC = c();
        a aVarB = MicroblinkSDK.b();
        if (aVarB == a.STANDARD) {
            byte[] byteArrayExtra = intent.getByteArrayExtra(stringExtra);
            if (byteArrayExtra != null) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
                parcelObtain.setDataPosition(0);
                mBIntentTransferable = (MBIntentTransferable) creatorC.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
        } else {
            l5 l5VarA = l5.a();
            Context contextA = MicroblinkSDK.a();
            if (contextA == null) {
                throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
            }
            Object[] objArr = aVarB == a.PERSISTED_OPTIMISED;
            l5VarA.getClass();
            try {
                MBIntentTransferable mBIntentTransferable2 = (MBIntentTransferable) l5VarA.b.get(stringExtra);
                boolean zIsEmpty = true ^ l5VarA.b.isEmpty();
                l5VarA.b.remove(stringExtra);
                if (objArr == true) {
                    if (mBIntentTransferable2 == null) {
                        File file = new File(contextA.getFilesDir(), "microblink_intent_data/".concat(stringExtra));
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
                            mBIntentTransferable = (MBIntentTransferable) creatorC.createFromParcel(parcelObtain2);
                            parcelObtain2.recycle();
                        } else {
                            mBIntentTransferable = mBIntentTransferable2;
                        }
                    } else {
                        mBIntentTransferable = mBIntentTransferable2;
                    }
                    l5VarA.a.b(new b(l5VarA, contextA, zIsEmpty, stringExtra));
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
        this.a = baseIntentTransferable.a;
        e(baseIntentTransferable);
    }

    public void g() {
        a aVarB;
        String str = this.a;
        if (str == null || (aVarB = MicroblinkSDK.b()) == a.STANDARD) {
            return;
        }
        l5 l5VarA = l5.a();
        Context contextA = MicroblinkSDK.a();
        if (contextA == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = aVarB == a.PERSISTED_OPTIMISED;
        l5VarA.b.put(str, this);
        if (z) {
            l5VarA.a.b(new x2(contextA, str, this));
        }
    }

    public void h(Intent intent) {
        if (this.a == null) {
            this.a = UUID.randomUUID().toString();
        }
        intent.putExtra(a(), this.a);
        String str = this.a;
        a aVarB = MicroblinkSDK.b();
        if (aVarB == a.STANDARD) {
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
        l5 l5VarA = l5.a();
        Context contextA = MicroblinkSDK.a();
        if (contextA == null) {
            throw new IllegalStateException("Application context has not been passed to the Microblink SDK. Please check whether you have set the license key for the Microblink SDK, where application context also has to be provided.");
        }
        boolean z = aVarB == a.PERSISTED_OPTIMISED;
        l5VarA.b.put(str, this);
        if (z) {
            l5VarA.a.b(new x2(contextA, str, this));
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
