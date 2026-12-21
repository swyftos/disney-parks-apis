package p310x9;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import p283v8.d;
import p296w8.W1;

/* JADX INFO: compiled from: MessageListActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class y {
    public static void a(MessageListActivity messageListActivity, W1 w10) {
        messageListActivity.actionCreator = w10;
    }

    public static void b(MessageListActivity messageListActivity, d dVar) {
        messageListActivity.dispatcher = dVar;
    }

    public static void c(MessageListActivity messageListActivity, MessageListScreenStore messageListScreenStore) {
        messageListActivity.store = messageListScreenStore;
    }
}
