package E7;

import Ua.s;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: TimberHttpLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u0011"}, d2 = {"LE7/o;", "LDb/a$b;", "", "tag", "<init>", "(Ljava/lang/String;)V", "message", "Lza/G;", "a", "c", "Ljava/lang/String;", "Lq6/e;", "d", "Lza/k;", "()Lq6/e;", "prettyGson", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements Db.a.b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final za.k prettyGson;

    public o(String str) {
        t.f(str, "tag");
        this.tag = str;
        this.prettyGson = za.l.a(new Ka.a() { // from class: E7.n
            public final Object invoke() {
                return o.d();
            }
        });
    }

    private final p047q6.e c() {
        Object value = this.prettyGson.getValue();
        t.e(value, "getValue(...)");
        return (p047q6.e) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p047q6.e d() {
        return new p047q6.f().h().b();
    }

    public void a(String message) {
        t.f(message, "message");
        try {
            String string = s.d1(message).toString();
            if (s.N(string, "{", false, 2, (Object) null) || s.N(string, "[", false, 2, (Object) null)) {
                message = c().s(p047q6.n.c(message));
            }
        } catch (Exception unused) {
        }
        if (message.length() <= 3900) {
            jc.a.a.f(this.tag).a(message, new Object[0]);
            return;
        }
        int i = 0;
        while (i < message.length()) {
            int i2 = i + 3900;
            int iE = Pa.f.e(i2, message.length());
            t.c(message);
            String strSubstring = message.substring(i, iE);
            t.e(strSubstring, "substring(...)");
            jc.a.a.f(this.tag).a(strSubstring, new Object[0]);
            i = i2;
        }
    }

    public /* synthetic */ o(String str, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "OkHttp" : str);
    }
}
