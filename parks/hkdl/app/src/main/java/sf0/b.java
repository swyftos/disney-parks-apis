package sf0;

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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b {
    private RecognizerBundle a;
    private CurrentImageListener b;
    private final HashMap c = new HashMap();

    public interface a {
        Recognizer<?> a(Recognizer<?> recognizer);
    }

    public RecognizerBundle a(c cVar) {
        RecognizerBundle recognizerBundle = new RecognizerBundle(e(cVar));
        recognizerBundle.p(g());
        recognizerBundle.n(this.a.s());
        recognizerBundle.o(this.a.j());
        recognizerBundle.r(this.a.l());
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
        return this.a.l();
    }

    public List<Recognizer> e(c cVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar == c.FIRST_SIDE) {
            Collections.addAll(arrayList, this.a.m());
        } else {
            Recognizer<Recognizer.Result>[] recognizerArrM = this.a.m();
            arrayList = new ArrayList();
            for (Recognizer<Recognizer.Result> recognizer : recognizerArrM) {
                Parcelable parcelableC = c(recognizer);
                if ((parcelableC instanceof qf0.a) && ((qf0.a) parcelableC).a().a()) {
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

    public tg0.b f() {
        RecognizerBundle recognizerBundle = this.a;
        if (recognizerBundle == null) {
            return tg0.b.SUCCESSFUL;
        }
        boolean z = false;
        for (Recognizer<Recognizer.Result> recognizer : recognizerBundle.m()) {
            Recognizer.Result.a aVarI = recognizer.d().i();
            if (aVarI == Recognizer.Result.a.Valid) {
                return tg0.b.SUCCESSFUL;
            }
            if (aVarI == Recognizer.Result.a.StageValid) {
                z = true;
            }
        }
        return z ? tg0.b.STAGE_SUCCESSFUL : tg0.b.PARTIAL;
    }

    public int g() {
        return this.a.k();
    }

    public void h() {
        RecognizerBundle recognizerBundle = this.a;
        if (recognizerBundle != null) {
            recognizerBundle.h();
        }
    }

    public void i(RecognizerBundle recognizerBundle, CurrentImageListener currentImageListener) {
        this.a = recognizerBundle;
        this.b = currentImageListener;
    }
}
