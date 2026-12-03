package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f5782a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f5783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    IResultReceiver f5784c;

    class MyResultReceiver extends IResultReceiver.Stub {
        MyResultReceiver() {
        }

        @Override // android.support.v4.os.IResultReceiver
        public void H(int i5, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f5783b;
            if (handler != null) {
                handler.post(resultReceiver.new b(i5, bundle));
            } else {
                resultReceiver.a(i5, bundle);
            }
        }
    }

    class a implements Parcelable.Creator<ResultReceiver> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i5) {
            return new ResultReceiver[i5];
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f5786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f5787b;

        b(int i5, Bundle bundle) {
            this.f5786a = i5;
            this.f5787b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f5786a, this.f5787b);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f5784c = IResultReceiver.Stub.G(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        synchronized (this) {
            try {
                if (this.f5784c == null) {
                    this.f5784c = new MyResultReceiver();
                }
                parcel.writeStrongBinder(this.f5784c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i5, Bundle bundle) {
    }
}
