package hp;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final /* synthetic */ class b implements ln0.b0, Serializable {
    @Override // ln0.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return d.e(objectMapper, map);
    }
}
