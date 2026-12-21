package com.microblink.blinkcard.entities.recognizers;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import java.util.List;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RecognizerBundle extends BaseIntentTransferable<RecognizerBundle> {
    public static final Parcelable.Creator<RecognizerBundle> CREATOR = new Parcelable.Creator<RecognizerBundle>() { // from class: com.microblink.blinkcard.entities.recognizers.RecognizerBundle.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecognizerBundle createFromParcel(Parcel parcel) {
            return new RecognizerBundle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecognizerBundle[] newArray(int i) {
            return new RecognizerBundle[i];
        }
    };
    public static final int TIMEOUT_INFINITY = 0;
    private RecognitionDebugMode IlIllIlIIl;
    private FrameQualityEstimationMode IllIIIIllI;
    private boolean IllIIIllII;
    private Recognizer[] lIlIIIIlIl;
    private int llIIIlllll;

    /* JADX INFO: compiled from: line */
    public enum FrameQualityEstimationMode {
        AUTOMATIC,
        ALWAYS_ON,
        ALWAYS_OFF
    }

    /* JADX INFO: compiled from: line */
    public enum RecognitionDebugMode {
        RECOGNITION,
        RECOGNITION_TEST,
        DETECTION_TEST
    }

    public RecognizerBundle(Recognizer... recognizerArr) {
        this.IlIllIlIIl = RecognitionDebugMode.RECOGNITION;
        this.IllIIIllII = false;
        this.llIIIlllll = 0;
        this.IllIIIIllI = FrameQualityEstimationMode.AUTOMATIC;
        this.lIlIIIIlIl = recognizerArr;
        for (Recognizer recognizer : recognizerArr) {
            if (recognizer == null) {
                throw new IllegalArgumentException("It is not allowed to pass null recognizer to RecognizerBundle.");
            }
        }
    }

    public static final RecognizerBundle createFromIntent(Intent intent) {
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        if (!recognizerBundle.existsInIntent(intent)) {
            return null;
        }
        recognizerBundle.loadFromIntent(intent);
        return recognizerBundle;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final String IlIllIlIIl() {
        return "com.microblink.blinkcard.intent.constants.RecognizerBundle.id";
    }

    public boolean equals(Object obj) {
        RecognizerBundle recognizerBundle;
        return obj != null && (obj instanceof RecognizerBundle) && this == (recognizerBundle = (RecognizerBundle) obj) && this.lIlIIIIlIl == recognizerBundle.lIlIIIIlIl;
    }

    public FrameQualityEstimationMode getFrameQualityEstimationMode() {
        return this.IllIIIIllI;
    }

    public int getNumMsBeforeTimeout() {
        return this.llIIIlllll;
    }

    public RecognitionDebugMode getRecognitionDebugMode() {
        return this.IlIllIlIIl;
    }

    public Recognizer<Recognizer.Result>[] getRecognizers() {
        return this.lIlIIIIlIl;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final void llIIlIlIIl(BaseIntentTransferable baseIntentTransferable) {
        RecognizerBundle recognizerBundle = (RecognizerBundle) baseIntentTransferable;
        this.IlIllIlIIl = recognizerBundle.IlIllIlIIl;
        this.IllIIIllII = recognizerBundle.IllIIIllII;
        this.llIIIlllll = recognizerBundle.llIIIlllll;
        this.IllIIIIllI = recognizerBundle.IllIIIIllI;
        Recognizer[] recognizerArr = this.lIlIIIIlIl;
        int i = 0;
        if (recognizerArr.length == 0) {
            this.lIlIIIIlIl = new Recognizer[recognizerBundle.lIlIIIIlIl.length];
            while (true) {
                Recognizer[] recognizerArr2 = this.lIlIIIIlIl;
                if (i >= recognizerArr2.length) {
                    return;
                }
                recognizerArr2[i] = recognizerBundle.lIlIIIIlIl[i];
                i++;
            }
        } else {
            if (recognizerBundle.lIlIIIIlIl.length != recognizerArr.length) {
                throw new IllegalStateException("Incompatible RecognizerBundle loaded.");
            }
            while (true) {
                Recognizer[] recognizerArr3 = this.lIlIIIIlIl;
                if (i >= recognizerArr3.length) {
                    return;
                }
                recognizerArr3[i].consumeResultFrom(recognizerBundle.lIlIIIIlIl[i]);
                i++;
            }
        }
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, com.microblink.blinkcard.intent.MBIntentTransferable
    public void saveToIntent(Intent intent) {
        Recognizer[] recognizerArr = this.lIlIIIIlIl;
        if (recognizerArr == null || recognizerArr.length == 0) {
            throw new IllegalStateException("Unable to save bundle without recognizers!");
        }
        super.saveToIntent(intent);
    }

    public void setAllowMultipleScanResultsOnSingleImage(boolean z) {
        this.IllIIIllII = z;
    }

    public void setFrameQualityEstimationMode(FrameQualityEstimationMode frameQualityEstimationMode) {
        this.IllIIIIllI = frameQualityEstimationMode;
    }

    public void setNumMsBeforeTimeout(int i) {
        this.llIIIlllll = i;
    }

    public void setRecognitionDebugMode(RecognitionDebugMode recognitionDebugMode) {
        this.IlIllIlIIl = recognitionDebugMode;
    }

    public boolean shouldAllowMultipleScanResultsOnSingleImage() {
        return this.IllIIIllII;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Recognizer[] recognizerArr = this.lIlIIIIlIl;
        if (recognizerArr == null || recognizerArr.length <= 0) {
            throw new IllegalStateException("Unable to parcelize bundle without recognizers!");
        }
        parcel.writeParcelableArray(recognizerArr, 0);
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.IlIllIlIIl.ordinal());
        parcel.writeByte(this.IllIIIllII ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.llIIIlllll);
        parcel.writeInt(this.IllIIIIllI.ordinal());
    }

    public RecognizerBundle(List<Recognizer> list) {
        this.IlIllIlIIl = RecognitionDebugMode.RECOGNITION;
        this.IllIIIllII = false;
        this.llIIIlllll = 0;
        this.IllIIIIllI = FrameQualityEstimationMode.AUTOMATIC;
        Recognizer[] recognizerArr = (Recognizer[]) list.toArray(new Recognizer[list.size()]);
        this.lIlIIIIlIl = recognizerArr;
        for (Recognizer recognizer : recognizerArr) {
            if (recognizer == null) {
                throw new IllegalArgumentException("It is not allowed to pass null recognizer to RecognizerBundle.");
            }
        }
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final Parcelable.Creator llIIlIlIIl() {
        return CREATOR;
    }

    RecognizerBundle(Parcel parcel) {
        this.IlIllIlIIl = RecognitionDebugMode.RECOGNITION;
        this.IllIIIllII = false;
        this.llIIIlllll = 0;
        this.IllIIIIllI = FrameQualityEstimationMode.AUTOMATIC;
        Parcelable[] parcelableArray = parcel.readParcelableArray(RecognizerBundle.class.getClassLoader());
        this.lIlIIIIlIl = new Recognizer[parcelableArray.length];
        int i = 0;
        while (true) {
            Recognizer[] recognizerArr = this.lIlIIIIlIl;
            if (i >= recognizerArr.length) {
                break;
            }
            recognizerArr[i] = (Recognizer) parcelableArray[i];
            i++;
        }
        super.llIIlIlIIl(parcel);
        this.IlIllIlIIl = RecognitionDebugMode.values()[parcel.readInt()];
        this.IllIIIllII = parcel.readByte() == 1;
        this.llIIIlllll = parcel.readInt();
        this.IllIIIIllI = FrameQualityEstimationMode.values()[parcel.readInt()];
    }
}
