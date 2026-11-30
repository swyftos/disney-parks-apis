package ud;

import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class j0 {
    private boolean a = false;
    private final Set<b> b = new androidx.collection.b();
    private final Map<String, ie.i> c = new HashMap();
    private final Comparator<t4.e<String, Float>> d = new a();

    class a implements Comparator<t4.e<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(t4.e<String, Float> eVar, t4.e<String, Float> eVar2) {
            float fFloatValue = ((Float) eVar.b).floatValue();
            float fFloatValue2 = ((Float) eVar2.b).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public interface b {
        void a(float f);
    }

    public void a(String str, float f) {
        if (this.a) {
            ie.i iVar = this.c.get(str);
            if (iVar == null) {
                iVar = new ie.i();
                this.c.put(str, iVar);
            }
            iVar.a(f);
            if (str.equals("__container")) {
                Iterator<b> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().a(f);
                }
            }
        }
    }

    void b(boolean z) {
        this.a = z;
    }
}
