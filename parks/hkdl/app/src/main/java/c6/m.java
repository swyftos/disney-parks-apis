package c6;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public final class m implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f10932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g.a f10933c;

    public m(Context context, String str) {
        this(context, str, (d0) null);
    }

    @Override // c6.g.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l createDataSource() {
        l lVar = new l(this.f10931a, this.f10933c.createDataSource());
        d0 d0Var = this.f10932b;
        if (d0Var != null) {
            lVar.addTransferListener(d0Var);
        }
        return lVar;
    }

    public m(Context context, String str, d0 d0Var) {
        this(context, d0Var, new n.b().g(str));
    }

    public m(Context context, d0 d0Var, g.a aVar) {
        this.f10931a = context.getApplicationContext();
        this.f10932b = d0Var;
        this.f10933c = aVar;
    }
}
