package wg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class i<DataType, ResourceType, Transcode> {
    private final Class<DataType> a;
    private final List<? extends ug.k<DataType, ResourceType>> b;
    private final ih.e<ResourceType, Transcode> c;
    private final t4.g<List<Throwable>> d;
    private final String e;

    interface a<ResourceType> {
        v<ResourceType> a(v<ResourceType> vVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ug.k<DataType, ResourceType>> list, ih.e<ResourceType, Transcode> eVar, t4.g<List<Throwable>> gVar) {
        this.a = cls;
        this.b = list;
        this.c = eVar;
        this.d = gVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, ug.i iVar) throws q {
        List<Throwable> list = (List) ph.k.e((List) this.d.a());
        try {
            return c(eVar, i, i2, iVar, list);
        } finally {
            this.d.b(list);
        }
    }

    private v<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, ug.i iVar, List<Throwable> list) throws q {
        int size = this.b.size();
        v<ResourceType> vVarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            ug.k<DataType, ResourceType> kVar = this.b.get(i3);
            try {
                if (kVar.a(eVar.a(), iVar)) {
                    vVarB = kVar.b(eVar.a(), i, i2, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    LogInstrumentation.v("DecodePath", "Failed to decode data for " + kVar, e);
                }
                list.add(e);
            }
            if (vVarB != null) {
                break;
            }
        }
        if (vVarB != null) {
            return vVarB;
        }
        throw new q(this.e, new ArrayList(list));
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, ug.i iVar, a<ResourceType> aVar) throws q {
        return this.c.a(aVar.a(b(eVar, i, i2, iVar)), iVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
