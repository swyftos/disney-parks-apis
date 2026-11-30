package hp;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final /* synthetic */ class o implements ln0.b0, Serializable {
    public final /* synthetic */ p a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o(p pVar, boolean z, boolean z2) {
        this.a = pVar;
        this.b = z;
        this.c = z2;
    }

    @Override // ln0.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return p.k(this.a, this.b, this.c, objectMapper, map);
    }
}
