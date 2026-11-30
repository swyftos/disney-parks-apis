package am0;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes31.dex */
public final class zh implements Callable {
    public final /* synthetic */ String a;

    public zh(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Integer.valueOf(yh.a.a(this.a));
    }
}
