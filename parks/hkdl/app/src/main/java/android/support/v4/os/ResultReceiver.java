package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f799a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f800b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    android.support.v4.os.a f801c;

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
        public ResultReceiver[] newArray(int i6) {
            return new ResultReceiver[i6];
        }
    }

    class b extends android.support.v4.os.a.AbstractBinderC0011a {
        b() {
        }

        @Override // android.support.v4.os.a
        public void j(int i6, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f800b;
            if (handler != null) {
                handler.post(resultReceiver.new c(i6, bundle));
            } else {
                resultReceiver.a(i6, bundle);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f804b;

        c(int i6, Bundle bundle) {
            this.f803a = i6;
            this.f804b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f803a, this.f804b);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f801c = android.support.v4.os.a.AbstractBinderC0011a.Y(parcel.readStrongBinder());
    }

    protected void a(int i6, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f801c == null) {
                    this.f801c = new b();
                }
                parcel.writeStrongBinder(this.f801c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
