package p075y9;

import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import p066w8.d;
import p070x8.S2;

/* JADX INFO: compiled from: NewsDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class E {
    public static void a(NewsDetailActivity newsDetailActivity, S2 s2) {
        newsDetailActivity.actionCreator = s2;
    }

    public static void b(NewsDetailActivity newsDetailActivity, d dVar) {
        newsDetailActivity.dispatcher = dVar;
    }

    public static void c(NewsDetailActivity newsDetailActivity, NewsDetailScreenStore newsDetailScreenStore) {
        newsDetailActivity.store = newsDetailScreenStore;
    }
}
