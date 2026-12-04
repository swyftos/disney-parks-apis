package p075y9;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;
import p066w8.d;
import p070x8.J1;

/* JADX INFO: compiled from: MessageDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class s {
    public static void a(MessageDetailActivity messageDetailActivity, J1 j1) {
        messageDetailActivity.actionCreator = j1;
    }

    public static void b(MessageDetailActivity messageDetailActivity, d dVar) {
        messageDetailActivity.dispatcher = dVar;
    }

    public static void c(MessageDetailActivity messageDetailActivity, MessageDetailScreenStore messageDetailScreenStore) {
        messageDetailActivity.store = messageDetailScreenStore;
    }
}
