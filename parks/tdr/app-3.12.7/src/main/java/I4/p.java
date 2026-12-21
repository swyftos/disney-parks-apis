package I4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@NullMarked
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f2796c;

    private p(m mVar, boolean z10, i iVar, int i10) {
        this.f2796c = mVar;
        this.f2795b = z10;
        this.f2794a = iVar;
    }

    public static p c(i iVar) {
        return new p(new m(iVar), false, h.f2784b, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Iterator h(CharSequence charSequence) {
        return new l(this.f2796c, this, charSequence);
    }

    public final p b() {
        return new p(this.f2796c, true, this.f2794a, Integer.MAX_VALUE);
    }

    public final Iterable d(CharSequence charSequence) {
        return new n(this, charSequence);
    }

    public final List f(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itH = h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itH.hasNext()) {
            arrayList.add((String) itH.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
