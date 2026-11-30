package gf0;

import android.app.Application;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class c {
    private Application a;
    private jf0.a b;

    public e a() {
        ArrayList arrayList = new ArrayList();
        jf0.a aVar = this.b;
        if (aVar != null) {
            arrayList.add(new b(aVar));
        }
        Application application = this.a;
        if (application != null) {
            arrayList.add(new a(application));
        }
        arrayList.add(new f());
        int i = 0;
        while (i < arrayList.size() - 1) {
            d dVar = (d) arrayList.get(i);
            i++;
            dVar.g((d) arrayList.get(i));
        }
        return (e) arrayList.get(0);
    }

    public void b(Application application) {
        this.a = application;
    }

    public void c(jf0.a aVar) {
        this.b = aVar;
    }
}
