package com.microblink.blinkcard.fragment.overlay;

import android.os.Parcelable;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkid.CombinedDataMatchResult;
import com.microblink.blinkcard.entities.recognizers.blinkid.CombinedRecognizer;
import com.microblink.blinkcard.entities.recognizers.blinkid.DataMatchState;
import com.microblink.blinkcard.entities.recognizers.framegrabber.FrameGrabberRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.image.CurrentImageListener;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class DocumentRecognizerManager {
    private CurrentImageListener IlIllIlIIl;
    private final HashMap IllIIIllII = new HashMap();
    private RecognizerBundle llIIlIlIIl;

    /* JADX INFO: compiled from: line */
    public interface ConcreteRecognizerExtractor {
        Recognizer<?> getConcreteRecognizer(Recognizer<?> recognizer);

        Class<?> getWrapperRecognizerClass();
    }

    public void addConcreteRecognizerExtractor(ConcreteRecognizerExtractor concreteRecognizerExtractor) {
        this.IllIIIllII.put(concreteRecognizerExtractor.getWrapperRecognizerClass(), concreteRecognizerExtractor);
    }

    public RecognizerBundle buildRecognizerBundle(DocumentSide documentSide) {
        RecognizerBundle recognizerBundle = new RecognizerBundle(getRecognizersFor(documentSide));
        recognizerBundle.setNumMsBeforeTimeout(getTimeoutMs());
        recognizerBundle.setAllowMultipleScanResultsOnSingleImage(this.llIIlIlIIl.shouldAllowMultipleScanResultsOnSingleImage());
        recognizerBundle.setFrameQualityEstimationMode(this.llIIlIlIIl.getFrameQualityEstimationMode());
        recognizerBundle.setRecognitionDebugMode(this.llIIlIlIIl.getRecognitionDebugMode());
        return recognizerBundle;
    }

    public boolean canScanDocument() {
        return this.llIIlIlIIl != null;
    }

    public void clearBundleState() {
        RecognizerBundle recognizerBundle = this.llIIlIlIIl;
        if (recognizerBundle != null) {
            recognizerBundle.clearSavedState();
        }
    }

    public Recognizer<?> getConcreteRecognizer(Recognizer recognizer) {
        if (recognizer instanceof SuccessFrameGrabberRecognizer) {
            return ((SuccessFrameGrabberRecognizer) recognizer).getSlaveRecognizer();
        }
        ConcreteRecognizerExtractor concreteRecognizerExtractor = (ConcreteRecognizerExtractor) this.IllIIIllII.get(recognizer.getClass());
        return concreteRecognizerExtractor != null ? concreteRecognizerExtractor.getConcreteRecognizer(recognizer) : recognizer;
    }

    public RecognizerBundle.RecognitionDebugMode getRecognitionDebugMode() {
        return this.llIIlIlIIl.getRecognitionDebugMode();
    }

    public List<Recognizer> getRecognizersFor(DocumentSide documentSide) {
        ArrayList arrayList = new ArrayList();
        if (documentSide == DocumentSide.FIRST_SIDE) {
            Collections.addAll(arrayList, this.llIIlIlIIl.getRecognizers());
        } else {
            Recognizer<Recognizer.Result>[] recognizers = this.llIIlIlIIl.getRecognizers();
            arrayList = new ArrayList();
            for (Recognizer<Recognizer.Result> recognizer : recognizers) {
                Parcelable concreteRecognizer = getConcreteRecognizer(recognizer);
                if ((concreteRecognizer instanceof CombinedRecognizer) && ((CombinedRecognizer) concreteRecognizer).getCombinedResult().isScanningFirstSideDone()) {
                    arrayList.add(recognizer);
                }
            }
        }
        if (this.IlIllIlIIl != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof FrameGrabberRecognizer) {
                    it.remove();
                    break;
                }
            }
            arrayList.add(new FrameGrabberRecognizer(this.IlIllIlIIl));
        }
        return arrayList;
    }

    public RecognitionSuccessType getScanSuccessType() {
        RecognizerBundle recognizerBundle = this.llIIlIlIIl;
        if (recognizerBundle == null) {
            return RecognitionSuccessType.SUCCESSFUL;
        }
        boolean z = false;
        for (Recognizer<Recognizer.Result> recognizer : recognizerBundle.getRecognizers()) {
            Recognizer.Result.State resultState = recognizer.getResult().getResultState();
            if (resultState == Recognizer.Result.State.Valid) {
                return RecognitionSuccessType.SUCCESSFUL;
            }
            if (resultState == Recognizer.Result.State.StageValid) {
                z = true;
            }
        }
        return z ? RecognitionSuccessType.STAGE_SUCCESSFUL : RecognitionSuccessType.PARTIAL;
    }

    public int getTimeoutMs() {
        return this.llIIlIlIIl.getNumMsBeforeTimeout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean hasInvalidDocumentDataMatch() {
        CombinedDataMatchResult combinedDataMatchResult = null;
        for (Recognizer<Recognizer.Result> recognizer : this.llIIlIlIIl.getRecognizers()) {
            Recognizer.Result result = (Recognizer.Result) getConcreteRecognizer(recognizer).getResult();
            Recognizer.Result.State resultState = result.getResultState();
            if (resultState == Recognizer.Result.State.Valid) {
                return (result instanceof CombinedDataMatchResult) && ((CombinedDataMatchResult) result).getDocumentDataMatch() == DataMatchState.Failed;
            }
            if (resultState != Recognizer.Result.State.Empty && (result instanceof CombinedDataMatchResult) && combinedDataMatchResult == null) {
                combinedDataMatchResult = (CombinedDataMatchResult) result;
            }
        }
        return combinedDataMatchResult != null && combinedDataMatchResult.getDocumentDataMatch() == DataMatchState.Failed;
    }

    public void saveBundleState() {
        RecognizerBundle recognizerBundle = this.llIIlIlIIl;
        if (recognizerBundle != null) {
            recognizerBundle.saveState();
        }
    }

    public void setup(RecognizerBundle recognizerBundle, CurrentImageListener currentImageListener) {
        this.llIIlIlIIl = recognizerBundle;
        this.IlIllIlIIl = currentImageListener;
    }
}
