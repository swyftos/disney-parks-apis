package com.microblink.blinkcard.entities.recognizers;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class RecognizerBundle extends BaseIntentTransferable<RecognizerBundle> {
    public static final Parcelable.Creator<RecognizerBundle> CREATOR = new a();
    private c b;
    private boolean c;
    private int d;
    private b e;
    private Recognizer[] f;

    public class a implements Parcelable.Creator<RecognizerBundle> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecognizerBundle createFromParcel(Parcel parcel) {
            return new RecognizerBundle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecognizerBundle[] newArray(int i) {
            return new RecognizerBundle[i];
        }
    }

    public enum b {
        AUTOMATIC,
        ALWAYS_ON,
        ALWAYS_OFF
    }

    public enum c {
        RECOGNITION,
        RECOGNITION_TEST,
        DETECTION_TEST
    }

    public RecognizerBundle(Recognizer... recognizerArr) {
        this.b = c.RECOGNITION;
        this.c = false;
        this.d = 0;
        this.e = b.AUTOMATIC;
        this.f = recognizerArr;
        for (Recognizer recognizer : recognizerArr) {
            if (recognizer == null) {
                throw new IllegalArgumentException("It is not allowed to pass null recognizer to RecognizerBundle.");
            }
        }
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final String a() {
        return "com.microblink.blinkcard.intent.constants.RecognizerBundle.id";
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final Parcelable.Creator c() {
        return CREATOR;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final void e(BaseIntentTransferable baseIntentTransferable) {
        RecognizerBundle recognizerBundle = (RecognizerBundle) baseIntentTransferable;
        this.b = recognizerBundle.b;
        this.c = recognizerBundle.c;
        this.d = recognizerBundle.d;
        this.e = recognizerBundle.e;
        Recognizer[] recognizerArr = this.f;
        int i = 0;
        if (recognizerArr.length == 0) {
            this.f = new Recognizer[recognizerBundle.f.length];
            while (true) {
                Recognizer[] recognizerArr2 = this.f;
                if (i >= recognizerArr2.length) {
                    return;
                }
                recognizerArr2[i] = recognizerBundle.f[i];
                i++;
            }
        } else {
            if (recognizerBundle.f.length != recognizerArr.length) {
                throw new IllegalStateException("Incompatible RecognizerBundle loaded.");
            }
            while (true) {
                Recognizer[] recognizerArr3 = this.f;
                if (i >= recognizerArr3.length) {
                    return;
                }
                recognizerArr3[i].b(recognizerBundle.f[i]);
                i++;
            }
        }
    }

    public boolean equals(Object obj) {
        RecognizerBundle recognizerBundle;
        return obj != null && (obj instanceof RecognizerBundle) && this == (recognizerBundle = (RecognizerBundle) obj) && this.f == recognizerBundle.f;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    public void i(Intent intent) {
        Recognizer[] recognizerArr = this.f;
        if (recognizerArr == null || recognizerArr.length == 0) {
            throw new IllegalStateException("Unable to save bundle without recognizers!");
        }
        super.i(intent);
    }

    public b j() {
        return this.e;
    }

    public int k() {
        return this.d;
    }

    public c l() {
        return this.b;
    }

    public Recognizer<Recognizer.Result>[] m() {
        return this.f;
    }

    public void n(boolean z) {
        this.c = z;
    }

    public void o(b bVar) {
        this.e = bVar;
    }

    public void p(int i) {
        this.d = i;
    }

    public void r(c cVar) {
        this.b = cVar;
    }

    public boolean s() {
        return this.c;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Recognizer[] recognizerArr = this.f;
        if (recognizerArr == null || recognizerArr.length <= 0) {
            throw new IllegalStateException("Unable to parcelize bundle without recognizers!");
        }
        parcel.writeParcelableArray(recognizerArr, 0);
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.b.ordinal());
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e.ordinal());
    }

    public RecognizerBundle(List<Recognizer> list) {
        this.b = c.RECOGNITION;
        this.c = false;
        this.d = 0;
        this.e = b.AUTOMATIC;
        Recognizer[] recognizerArr = (Recognizer[]) list.toArray(new Recognizer[list.size()]);
        this.f = recognizerArr;
        for (Recognizer recognizer : recognizerArr) {
            if (recognizer == null) {
                throw new IllegalArgumentException("It is not allowed to pass null recognizer to RecognizerBundle.");
            }
        }
    }

    RecognizerBundle(Parcel parcel) {
        this.b = c.RECOGNITION;
        this.c = false;
        this.d = 0;
        this.e = b.AUTOMATIC;
        Parcelable[] parcelableArray = parcel.readParcelableArray(RecognizerBundle.class.getClassLoader());
        this.f = new Recognizer[parcelableArray.length];
        int i = 0;
        while (true) {
            Recognizer[] recognizerArr = this.f;
            if (i >= recognizerArr.length) {
                break;
            }
            recognizerArr[i] = (Recognizer) parcelableArray[i];
            i++;
        }
        super.d(parcel);
        this.b = c.values()[parcel.readInt()];
        this.c = parcel.readByte() == 1;
        this.d = parcel.readInt();
        this.e = b.values()[parcel.readInt()];
    }
}
