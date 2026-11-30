package cy;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.c;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e<a> {
    private final j<FragmentManager> fragmentManagerProvider;
    private final j<c> navigatorProvider;

    private b(j<c> jVar, j<FragmentManager> jVar2) {
        this.navigatorProvider = jVar;
        this.fragmentManagerProvider = jVar2;
    }

    public static b a(j<c> jVar, j<FragmentManager> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(c cVar, FragmentManager fragmentManager) {
        return new a(cVar, fragmentManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((c) this.navigatorProvider.get(), (FragmentManager) this.fragmentManagerProvider.get());
    }
}
