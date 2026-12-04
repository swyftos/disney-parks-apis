package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;

/* JADX INFO: compiled from: MessageDetailScreenModule_ProvideMessageDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W2 implements p015f7.d<MessageDetailScreenStore> {
    private final V2 a;
    private final p042o7.b<MessageDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public W2(V2 v2, p042o7.b<MessageDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = v2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static W2 a(V2 v2, p042o7.b<MessageDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new W2(v2, bVar, bVar2);
    }

    public static MessageDetailScreenStore c(V2 v2, MessageDetailActivity messageDetailActivity, androidx.lifecycle.K.b bVar) {
        return (MessageDetailScreenStore) p015f7.g.e(v2.a(messageDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageDetailScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
