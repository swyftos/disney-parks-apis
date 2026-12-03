package H7;

import io.realm.W;
import java.io.IOException;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p047q6.v;

/* JADX INFO: compiled from: RealmStringListTypeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LH7/e;", "Lq6/v;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "<init>", "()V", "Lv6/c;", "out", "value", "Lza/G;", "f", "(Lv6/c;Lio/realm/W;)V", "Lv6/a;", "in", "e", "(Lv6/a;)Lio/realm/W;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends v<W<RealmString>> {
    @Override // p047q6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public W<RealmString> b(p064v6.a in) throws IOException {
        t.f(in, "in");
        W<RealmString> w = new W<>();
        in.a();
        while (in.R()) {
            String strL0 = in.L0();
            t.e(strL0, "nextString(...)");
            w.add(new RealmString(strL0));
        }
        in.E();
        return w;
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(p064v6.c out, W<RealmString> value) throws IOException {
        t.f(out, "out");
        t.f(value, "value");
        out.h();
        Iterator<RealmString> it = value.iterator();
        while (it.hasNext()) {
            out.W0(it.next().Zm());
        }
        out.E();
    }
}
