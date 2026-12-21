package androidx.test.espresso.base;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class NoopRunnableIdleNotifier implements IdleNotifier<Runnable> {
    NoopRunnableIdleNotifier() {
    }

    @Override // androidx.test.espresso.base.IdleNotifier
    public void cancelCallback() {
    }

    @Override // androidx.test.espresso.base.IdleNotifier
    public boolean isIdleNow() {
        return true;
    }

    @Override // androidx.test.espresso.base.IdleNotifier
    public void registerNotificationCallback(Runnable runnable) {
        runnable.run();
    }
}
