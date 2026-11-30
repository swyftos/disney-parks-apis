package com.microblink.blinkcard.entities.recognizers;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.image.highres.HighResImageWrapper;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class HighResImagesBundle extends BaseIntentTransferable<HighResImagesBundle> {
    public static final Parcelable.Creator<HighResImagesBundle> CREATOR = new a();
    private ArrayList b;

    public class a implements Parcelable.Creator<HighResImagesBundle> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HighResImagesBundle createFromParcel(Parcel parcel) {
            return new HighResImagesBundle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HighResImagesBundle[] newArray(int i) {
            return new HighResImagesBundle[i];
        }
    }

    public HighResImagesBundle() {
        this.b = new ArrayList();
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final String a() {
        return "com.microblink.blinkcard.intent.constants.HighResImages.id";
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final Parcelable.Creator c() {
        return CREATOR;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final void e(BaseIntentTransferable baseIntentTransferable) {
        this.b = ((HighResImagesBundle) baseIntentTransferable).b;
    }

    public void j(HighResImageWrapper highResImageWrapper) {
        this.b.add(highResImageWrapper);
    }

    public void k() {
        this.b.clear();
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelableArray((HighResImageWrapper[]) this.b.toArray(new HighResImageWrapper[0]), i);
    }

    HighResImagesBundle(Parcel parcel) {
        this.b = new ArrayList();
        super.d(parcel);
        Parcelable[] parcelableArray = parcel.readParcelableArray(HighResImageWrapper.class.getClassLoader());
        this.b = new ArrayList();
        for (Parcelable parcelable : parcelableArray) {
            this.b.add((HighResImageWrapper) parcelable);
        }
    }
}
