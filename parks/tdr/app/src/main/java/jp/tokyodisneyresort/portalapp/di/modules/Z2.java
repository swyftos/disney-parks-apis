package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;

/* JADX INFO: compiled from: MessageListScreenModule_ProvideMessageListScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z2 implements p015f7.d<MessageListScreenStore> {
    private final Y2 a;
    private final p042o7.b<MessageListActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public Z2(Y2 y2, p042o7.b<MessageListActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = y2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static Z2 a(Y2 y2, p042o7.b<MessageListActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new Z2(y2, bVar, bVar2);
    }

    public static MessageListScreenStore c(Y2 y2, MessageListActivity messageListActivity, androidx.lifecycle.K.b bVar) {
        return (MessageListScreenStore) p015f7.g.e(y2.a(messageListActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageListScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
