package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;

/* JADX INFO: compiled from: MessageDetailScreenModule_ProvideMessageDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y2 implements p022b7.d<MessageDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X2 f38064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MessageDetailActivity> f38065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38066c;

    public Y2(X2 x10, p139k7.b<MessageDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38064a = x10;
        this.f38065b = bVar;
        this.f38066c = bVar2;
    }

    public static Y2 a(X2 x10, p139k7.b<MessageDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new Y2(x10, bVar, bVar2);
    }

    public static MessageDetailScreenStore c(X2 x10, MessageDetailActivity messageDetailActivity, androidx.lifecycle.K.b bVar) {
        return (MessageDetailScreenStore) p022b7.g.e(x10.a(messageDetailActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageDetailScreenStore get() {
        return c(this.f38064a, this.f38065b.get(), this.f38066c.get());
    }
}
