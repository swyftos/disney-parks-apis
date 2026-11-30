package ye0;

import android.os.Parcelable;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.framegrabber.FrameGrabberRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.image.CurrentImageListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class b {
    private RecognizerBundle a;
    private CurrentImageListener b;
    private final HashMap c = new HashMap();

    public interface a {
        Recognizer<?> a(Recognizer<?> recognizer);
    }

    public RecognizerBundle a(c cVar) {
        RecognizerBundle recognizerBundle = new RecognizerBundle(e(cVar));
        recognizerBundle.o(g());
        recognizerBundle.m(this.a.r());
        recognizerBundle.n(this.a.i());
        recognizerBundle.p(this.a.k());
        return recognizerBundle;
    }

    public void b() {
        RecognizerBundle recognizerBundle = this.a;
        if (recognizerBundle != null) {
            recognizerBundle.b();
        }
    }

    public Recognizer<?> c(Recognizer recognizer) {
        if (recognizer instanceof SuccessFrameGrabberRecognizer) {
            return ((SuccessFrameGrabberRecognizer) recognizer).n();
        }
        a aVar = (a) this.c.get(recognizer.getClass());
        return aVar != null ? aVar.a(recognizer) : recognizer;
    }

    public RecognizerBundle.c d() {
        return this.a.k();
    }

    public List<Recognizer> e(c cVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar == c.FIRST_SIDE) {
            Collections.addAll(arrayList, this.a.l());
        } else {
            Recognizer<Recognizer.Result>[] recognizerArrL = this.a.l();
            arrayList = new ArrayList();
            for (Recognizer<Recognizer.Result> recognizer : recognizerArrL) {
                Parcelable parcelableC = c(recognizer);
                if ((parcelableC instanceof we0.a) && ((we0.a) parcelableC).a().a()) {
                    arrayList.add(recognizer);
                }
            }
        }
        if (this.b != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof FrameGrabberRecognizer) {
                    it.remove();
                    break;
                }
            }
            arrayList.add(new FrameGrabberRecognizer(this.b));
        }
        return arrayList;
    }

    public zf0.b f() {
        RecognizerBundle recognizerBundle = this.a;
        if (recognizerBundle == null) {
            return zf0.b.SUCCESSFUL;
        }
        boolean z = false;
        for (Recognizer<Recognizer.Result> recognizer : recognizerBundle.l()) {
            Recognizer.Result.a aVarH = recognizer.e().h();
            if (aVarH == Recognizer.Result.a.Valid) {
                return zf0.b.SUCCESSFUL;
            }
            if (aVarH == Recognizer.Result.a.StageValid) {
                z = true;
            }
        }
        return z ? zf0.b.STAGE_SUCCESSFUL : zf0.b.PARTIAL;
    }

    public int g() {
        return this.a.j();
    }

    public void h() {
        RecognizerBundle recognizerBundle = this.a;
        if (recognizerBundle != null) {
            recognizerBundle.g();
        }
    }

    public void i(RecognizerBundle recognizerBundle, CurrentImageListener currentImageListener) {
        this.a = recognizerBundle;
        this.b = currentImageListener;
    }
}
