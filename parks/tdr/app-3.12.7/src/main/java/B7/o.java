package B7;

import Ua.s;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TimberHttpLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u0011"}, d2 = {"LB7/o;", "LDb/a$b;", "", "tag", "<init>", "(Ljava/lang/String;)V", "message", "Lza/G;", "a", "c", "Ljava/lang/String;", "Lm6/e;", "d", "Lza/k;", "()Lm6/e;", "prettyGson", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements Db.a.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p337za.k prettyGson;

    public o(String tag) {
        C4448t.f(tag, "tag");
        this.tag = tag;
        this.prettyGson = p337za.l.a(new Ka.a() { // from class: B7.n
            @Override // Ka.a
            public final Object invoke() {
                return o.d();
            }
        });
    }

    private final p165m6.e c() {
        Object value = this.prettyGson.getValue();
        C4448t.e(value, "getValue(...)");
        return (p165m6.e) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p165m6.e d() {
        return new p165m6.f().h().b();
    }

    @Override // Db.a.b
    public void a(String message) {
        C4448t.f(message, "message");
        try {
            String string = s.d1(message).toString();
            if (s.N(string, "{", false, 2, null) || s.N(string, "[", false, 2, null)) {
                message = c().t(p165m6.n.c(message));
            }
        } catch (Exception unused) {
        }
        if (message.length() <= 3900) {
            jc.a.INSTANCE.h(this.tag).a(message, new Object[0]);
            return;
        }
        int i10 = 0;
        while (i10 < message.length()) {
            int i11 = i10 + 3900;
            int iE = Pa.f.e(i11, message.length());
            C4448t.c(message);
            String strSubstring = message.substring(i10, iE);
            C4448t.e(strSubstring, "substring(...)");
            jc.a.INSTANCE.h(this.tag).a(strSubstring, new Object[0]);
            i10 = i11;
        }
    }

    public /* synthetic */ o(String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "OkHttp" : str);
    }
}
