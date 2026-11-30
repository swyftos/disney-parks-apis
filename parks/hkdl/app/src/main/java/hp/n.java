package hp;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final /* synthetic */ class n implements ln0.b0, Serializable {
    public final /* synthetic */ p a;

    public /* synthetic */ n(p pVar) {
        this.a = pVar;
    }

    @Override // ln0.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return p.o(this.a, objectMapper, map);
    }
}
