package com.microblink.blinkcard.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity.Result;
import com.microblink.blinkcard.entities.recognizers.Recognizer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class Entity<T extends Result> implements Parcelable {
    private final long a;
    private final Recognizer.Result b;

    public static abstract class Result implements Parcelable {
        private final long a;
        protected Entity b = null;

        protected Result(long j) {
            this.a = j;
        }

        public final long b() {
            return this.a;
        }

        protected abstract void c(long j);

        protected final void d(Parcel parcel) {
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArr = new byte[i];
                parcel.readByteArray(bArr);
                e(bArr);
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        protected abstract void e(byte[] bArr);

        protected final void finalize() throws Throwable {
            super.finalize();
            if (this.b == null) {
                c(this.a);
            }
        }

        protected abstract byte[] g();

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            byte[] bArrG = g();
            if (bArrG == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(bArrG.length);
                parcel.writeByteArray(bArrG);
            }
        }
    }

    protected Entity(long j, Recognizer.Result result) {
        this.a = j;
        this.b = result;
        result.b = this;
    }

    protected static native long nativeGetNativeResultContext(long j);

    public abstract void b(Entity entity);

    public final long c() {
        return this.a;
    }

    public final T d() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected abstract void e(long j);

    protected final void finalize() throws Throwable {
        super.finalize();
        e(this.a);
    }

    protected void g(Parcel parcel) {
        int i = parcel.readInt();
        if (i > 0) {
            byte[] bArr = new byte[i];
            parcel.readByteArray(bArr);
            h(bArr);
        }
        if (parcel.readByte() != 0) {
            Recognizer.Result result = this.b;
            int i2 = parcel.readInt();
            if (i2 > 0) {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                result.e(bArr2);
            }
        }
    }

    protected abstract void h(byte[] bArr);

    protected abstract byte[] i();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte[] bArrI = i();
        if (bArrI != null) {
            parcel.writeInt(bArrI.length);
            parcel.writeByteArray(bArrI);
        } else {
            parcel.writeInt(0);
        }
        char c = this.b.i() == Recognizer.Result.a.Empty ? (char) 1 : (char) 0;
        parcel.writeByte(c ^ 1 ? (byte) 1 : (byte) 0);
        if (c == 0) {
            this.b.writeToParcel(parcel, i);
        }
    }

    protected Entity(long j, Recognizer.Result result, Parcel parcel) {
        this.a = j;
        this.b = result;
        result.b = this;
        g(parcel);
    }
}
