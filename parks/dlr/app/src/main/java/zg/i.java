package zg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class i<DataType, ResourceType, Transcode> {
    private final Class<DataType> a;
    private final List<? extends xg.j<DataType, ResourceType>> b;
    private final lh.e<ResourceType, Transcode> c;
    private final x4.g<List<Throwable>> d;
    private final String e;

    interface a<ResourceType> {
        v<ResourceType> a(v<ResourceType> vVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends xg.j<DataType, ResourceType>> list, lh.e<ResourceType, Transcode> eVar, x4.g<List<Throwable>> gVar) {
        this.a = cls;
        this.b = list;
        this.c = eVar;
        this.d = gVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, xg.h hVar) throws q {
        List<Throwable> list = (List) sh.k.d(this.d.acquire());
        try {
            return c(eVar, i, i2, hVar, list);
        } finally {
            this.d.a(list);
        }
    }

    private v<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, xg.h hVar, List<Throwable> list) throws q {
        int size = this.b.size();
        v<ResourceType> vVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            xg.j<DataType, ResourceType> jVar = this.b.get(i3);
            try {
                if (jVar.b(eVar.a(), hVar)) {
                    vVarA = jVar.a(eVar.a(), i, i2, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    LogInstrumentation.v("DecodePath", "Failed to decode data for " + jVar, e);
                }
                list.add(e);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.e, new ArrayList(list));
    }

    public v<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, xg.h hVar, a<ResourceType> aVar) throws q {
        return this.c.a(aVar.a(b(eVar, i, i2, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
