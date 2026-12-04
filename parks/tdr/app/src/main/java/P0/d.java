package P0;

import K0.InterfaceC0402i;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface d extends InterfaceC0402i {

    /* JADX INFO: compiled from: DataSource.java */
    public interface a {
        d a();
    }

    void close() throws IOException;

    void d(o oVar);

    default Map<String, List<String>> f() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    long h(g gVar) throws IOException;
}
