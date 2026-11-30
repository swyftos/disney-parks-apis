package cb0;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m extends j {
    final /* synthetic */ j b;
    final /* synthetic */ t c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, TaskCompletionSource taskCompletionSource, j jVar) {
        super(taskCompletionSource);
        this.c = tVar;
        this.b = jVar;
    }

    @Override // cb0.j
    public final void a() {
        t.m(this.c, this.b);
    }
}
