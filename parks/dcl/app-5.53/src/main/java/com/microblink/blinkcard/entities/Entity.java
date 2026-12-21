package com.microblink.blinkcard.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity.Result;
import com.microblink.blinkcard.entities.recognizers.Recognizer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class Entity<T extends Result> implements Parcelable {
    private final Recognizer.Result IlIllIlIIl;
    private final long llIIlIlIIl;

    /* JADX INFO: compiled from: line */
    public static abstract class Result implements Parcelable {
        protected Entity IlIllIlIIl = null;
        private final long llIIlIlIIl;

        protected Result(long j) {
            this.llIIlIlIIl = j;
        }

        @Override // 
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract Result mo1010clone();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        protected final void finalize() throws Throwable {
            super.finalize();
            if (this.IlIllIlIIl == null) {
                llIIlIlIIl(this.llIIlIlIIl);
            }
        }

        public final long getNativeContext() {
            return this.llIIlIlIIl;
        }

        protected abstract void llIIlIlIIl(long j);

        protected final void llIIlIlIIl(Parcel parcel) {
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArr = new byte[i];
                parcel.readByteArray(bArr);
                llIIlIlIIl(bArr);
            }
        }

        protected abstract void llIIlIlIIl(byte[] bArr);

        protected abstract byte[] llIIlIlIIl();

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            byte[] bArrLlIIlIlIIl = llIIlIlIIl();
            if (bArrLlIIlIlIIl == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(bArrLlIIlIlIIl.length);
                parcel.writeByteArray(bArrLlIIlIlIIl);
            }
        }
    }

    protected Entity(long j, Recognizer.Result result) {
        this.llIIlIlIIl = j;
        this.IlIllIlIIl = result;
        result.IlIllIlIIl = this;
    }

    protected static native long nativeGetNativeResultContext(long j);

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract Entity mo1009clone();

    public abstract void consumeResultFrom(Entity entity);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        llIIlIlIIl(this.llIIlIlIIl);
    }

    public final long getNativeContext() {
        return this.llIIlIlIIl;
    }

    public final T getResult() {
        return this.IlIllIlIIl;
    }

    protected abstract void llIIlIlIIl(long j);

    protected void llIIlIlIIl(Parcel parcel) {
        int i = parcel.readInt();
        if (i > 0) {
            byte[] bArr = new byte[i];
            parcel.readByteArray(bArr);
            llIIlIlIIl(bArr);
        }
        if (parcel.readByte() != 0) {
            Recognizer.Result result = this.IlIllIlIIl;
            int i2 = parcel.readInt();
            if (i2 > 0) {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                result.llIIlIlIIl(bArr2);
            }
        }
    }

    protected abstract void llIIlIlIIl(byte[] bArr);

    protected abstract byte[] llIIlIlIIl();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte[] bArrLlIIlIlIIl = llIIlIlIIl();
        if (bArrLlIIlIlIIl != null) {
            parcel.writeInt(bArrLlIIlIlIIl.length);
            parcel.writeByteArray(bArrLlIIlIlIIl);
        } else {
            parcel.writeInt(0);
        }
        char c = this.IlIllIlIIl.getResultState() == Recognizer.Result.State.Empty ? (char) 1 : (char) 0;
        parcel.writeByte(c ^ 1 ? (byte) 1 : (byte) 0);
        if (c == 0) {
            this.IlIllIlIIl.writeToParcel(parcel, i);
        }
    }

    protected Entity(long j, Recognizer.Result result, Parcel parcel) {
        this.llIIlIlIIl = j;
        this.IlIllIlIIl = result;
        result.IlIllIlIIl = this;
        llIIlIlIIl(parcel);
    }
}
