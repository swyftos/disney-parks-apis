package E7;

import io.realm.W;
import java.io.IOException;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p165m6.v;

/* JADX INFO: compiled from: RealmStringListTypeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LE7/e;", "Lm6/v;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "<init>", "()V", "Lr6/c;", "out", "value", "Lza/G;", "f", "(Lr6/c;Lio/realm/W;)V", "Lr6/a;", "in", "e", "(Lr6/a;)Lio/realm/W;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends v<W<RealmString>> {
    @Override // p165m6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public W<RealmString> b(p229r6.a in) throws IOException {
        C4448t.f(in, "in");
        W<RealmString> w10 = new W<>();
        in.a();
        while (in.S()) {
            String strL0 = in.L0();
            C4448t.e(strL0, "nextString(...)");
            w10.add(new RealmString(strL0));
        }
        in.D();
        return w10;
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(p229r6.c out, W<RealmString> value) throws IOException {
        C4448t.f(out, "out");
        C4448t.f(value, "value");
        out.h();
        Iterator<RealmString> it = value.iterator();
        while (it.hasNext()) {
            out.W0(it.next().Fn());
        }
        out.D();
    }
}
