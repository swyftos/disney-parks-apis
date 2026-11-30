package sf0;

import com.microblink.blinkcard.entities.recognizers.Recognizer;
import xg0.o4;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class g {
    private int a;
    private ch0.a b;
    private Recognizer.Result.a c;
    private final o4 d = o4.a();

    public void a(ch0.a aVar) {
        if (aVar != this.b) {
            this.d.c("sessionFlow-detectionStatus", Integer.toString(aVar.ordinal()));
        }
        this.b = aVar;
    }

    public void b(int i) {
        if (i != this.a) {
            this.d.c("sessionFlow-processingStatus", Integer.toString(i));
        }
        this.a = i;
    }

    public void c(Recognizer.Result.a aVar) {
        if (aVar != this.c) {
            this.d.c("sessionFlow-recognizerState", Integer.toString(aVar.ordinal()));
        }
        this.c = aVar;
    }
}
