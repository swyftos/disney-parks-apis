package O0;

import J0.InterfaceC0890i;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface d extends InterfaceC0890i {

    /* JADX INFO: compiled from: DataSource.java */
    public interface a {
        d a();
    }

    void close() throws IOException;

    default Map<String, List<String>> e() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    void h(o oVar);

    long i(g gVar) throws IOException;
}
