package io.flutter.plugins.camera;

/* JADX INFO: loaded from: classes31.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ Messages.VoidResult a;

    public /* synthetic */ e(Messages.VoidResult voidResult) {
        this.a = voidResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.success();
    }
}
