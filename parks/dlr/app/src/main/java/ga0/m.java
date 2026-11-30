package ga0;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class m extends j {
    final /* synthetic */ j b;
    final /* synthetic */ t c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, TaskCompletionSource taskCompletionSource, j jVar) {
        super(taskCompletionSource);
        this.c = tVar;
        this.b = jVar;
    }

    @Override // ga0.j
    public final void a() {
        t.m(this.c, this.b);
    }
}
