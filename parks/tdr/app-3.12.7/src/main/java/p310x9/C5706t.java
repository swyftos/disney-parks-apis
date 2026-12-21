package p310x9;

import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;
import p283v8.d;
import p296w8.U1;

/* JADX INFO: renamed from: x9.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MessageDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5706t {
    public static void a(MessageDetailActivity messageDetailActivity, U1 u10) {
        messageDetailActivity.actionCreator = u10;
    }

    public static void b(MessageDetailActivity messageDetailActivity, d dVar) {
        messageDetailActivity.dispatcher = dVar;
    }

    public static void c(MessageDetailActivity messageDetailActivity, MessageDetailScreenStore messageDetailScreenStore) {
        messageDetailActivity.store = messageDetailScreenStore;
    }
}
