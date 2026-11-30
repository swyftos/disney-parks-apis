package org.mozilla.javascript;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ContextListener extends ContextFactory.Listener {
    void contextEntered(Context context);

    void contextExited(Context context);
}
