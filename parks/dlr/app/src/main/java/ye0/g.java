package ye0;

import com.microblink.blinkcard.entities.recognizers.Recognizer;
import dg0.p4;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class g {
    private int a;
    private ig0.a b;
    private Recognizer.Result.a c;
    private final p4 d = p4.a();

    public void a(ig0.a aVar) {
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
