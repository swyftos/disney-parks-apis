package androidx.webkit;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface NavigationListener {
    default void onFirstContentfulPaint(Page page, long j) {
    }

    default void onNavigationCompleted(Navigation navigation) {
    }

    default void onNavigationRedirected(Navigation navigation) {
    }

    default void onNavigationStarted(Navigation navigation) {
    }

    default void onPageDeleted(Page page) {
    }

    default void onPageDomContentLoadedEvent(Page page) {
    }

    default void onPageLoadEvent(Page page) {
    }
}
