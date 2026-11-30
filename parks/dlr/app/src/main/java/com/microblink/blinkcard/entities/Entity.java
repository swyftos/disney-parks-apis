package com.microblink.blinkcard.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity.Result;
import com.microblink.blinkcard.entities.recognizers.Recognizer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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

        protected abstract byte[] f();

        protected final void finalize() throws Throwable {
            super.finalize();
            if (this.b == null) {
                c(this.a);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            byte[] bArrF = f();
            if (bArrF == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(bArrF.length);
                parcel.writeByteArray(bArrF);
            }
        }
    }

    protected Entity(long j, Recognizer.Result result) {
        this.a = j;
        this.b = result;
        result.b = this;
    }

    protected static native long nativeGetNativeResultContext(long j);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract Entity clone();

    public abstract void c(Entity entity);

    public final long d() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final T e() {
        return this.b;
    }

    protected abstract void f(long j);

    protected final void finalize() throws Throwable {
        super.finalize();
        f(this.a);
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
        char c = this.b.h() == Recognizer.Result.a.Empty ? (char) 1 : (char) 0;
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
