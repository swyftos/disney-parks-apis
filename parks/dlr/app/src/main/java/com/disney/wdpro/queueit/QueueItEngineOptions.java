package com.disney.wdpro.queueit;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class QueueItEngineOptions implements Parcelable {
    public static final Parcelable.Creator<QueueItEngineOptions> CREATOR = new a();
    private boolean disableBackButtonFromWR;
    private String webViewUserAgent;

    class a implements Parcelable.Creator<QueueItEngineOptions> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QueueItEngineOptions createFromParcel(Parcel parcel) {
            return new QueueItEngineOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public QueueItEngineOptions[] newArray(int i) {
            return new QueueItEngineOptions[i];
        }
    }

    public QueueItEngineOptions() {
    }

    public static QueueItEngineOptions a() {
        return new QueueItEngineOptions(true, "");
    }

    public String b() {
        return this.webViewUserAgent;
    }

    public boolean c() {
        return this.disableBackButtonFromWR;
    }

    public void d(boolean z) {
        this.disableBackButtonFromWR = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.disableBackButtonFromWR ? 1 : 0);
        parcel.writeString(this.webViewUserAgent);
    }

    public QueueItEngineOptions(boolean z, String str) {
        this.disableBackButtonFromWR = z;
        this.webViewUserAgent = str;
    }

    protected QueueItEngineOptions(Parcel parcel) {
        this.disableBackButtonFromWR = parcel.readInt() != 0;
        this.webViewUserAgent = parcel.readString();
    }
}
