package p310x9;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;
import p283v8.d;
import p296w8.C5596t3;

/* JADX INFO: compiled from: NewsListActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class M {
    public static void a(NewsListActivity newsListActivity, d dVar) {
        newsListActivity.dispatcher = dVar;
    }

    public static void b(NewsListActivity newsListActivity, C5596t3 c5596t3) {
        newsListActivity.sharedActionCreator = c5596t3;
    }

    public static void c(NewsListActivity newsListActivity, NewsListScreenStore newsListScreenStore) {
        newsListActivity.sharedStore = newsListScreenStore;
    }
}
