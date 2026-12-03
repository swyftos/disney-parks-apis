package p075y9;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import p066w8.d;
import p070x8.L1;

/* JADX INFO: compiled from: MessageListActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class w {
    public static void a(MessageListActivity messageListActivity, L1 l1) {
        messageListActivity.actionCreator = l1;
    }

    public static void b(MessageListActivity messageListActivity, d dVar) {
        messageListActivity.dispatcher = dVar;
    }

    public static void c(MessageListActivity messageListActivity, MessageListScreenStore messageListScreenStore) {
        messageListActivity.store = messageListScreenStore;
    }
}
