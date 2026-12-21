package p310x9;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import p283v8.d;
import p296w8.C5590s3;

/* JADX INFO: compiled from: NewsDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class H {
    public static void a(NewsDetailActivity newsDetailActivity, C5590s3 c5590s3) {
        newsDetailActivity.actionCreator = c5590s3;
    }

    public static void b(NewsDetailActivity newsDetailActivity, d dVar) {
        newsDetailActivity.dispatcher = dVar;
    }

    public static void c(NewsDetailActivity newsDetailActivity, NewsDetailScreenStore newsDetailScreenStore) {
        newsDetailActivity.store = newsDetailScreenStore;
    }
}
