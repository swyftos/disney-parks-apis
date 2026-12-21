package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MessageListScreenModule_ProvideMessageListScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3677b3 implements p022b7.d<MessageListScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3668a3 f38113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MessageListActivity> f38114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38115c;

    public C3677b3(C3668a3 c3668a3, p139k7.b<MessageListActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38113a = c3668a3;
        this.f38114b = bVar;
        this.f38115c = bVar2;
    }

    public static C3677b3 a(C3668a3 c3668a3, p139k7.b<MessageListActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3677b3(c3668a3, bVar, bVar2);
    }

    public static MessageListScreenStore c(C3668a3 c3668a3, MessageListActivity messageListActivity, androidx.lifecycle.K.b bVar) {
        return (MessageListScreenStore) p022b7.g.e(c3668a3.a(messageListActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageListScreenStore get() {
        return c(this.f38113a, this.f38114b.get(), this.f38115c.get());
    }
}
