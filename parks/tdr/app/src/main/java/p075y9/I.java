package p075y9;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;
import p066w8.d;
import p070x8.T2;

/* JADX INFO: compiled from: NewsListActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class I {
    public static void a(NewsListActivity newsListActivity, d dVar) {
        newsListActivity.dispatcher = dVar;
    }

    public static void b(NewsListActivity newsListActivity, T2 t2) {
        newsListActivity.sharedActionCreator = t2;
    }

    public static void c(NewsListActivity newsListActivity, NewsListScreenStore newsListScreenStore) {
        newsListActivity.sharedStore = newsListScreenStore;
    }
}
