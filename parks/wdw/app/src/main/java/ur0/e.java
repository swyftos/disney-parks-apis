package ur0;

import org.jsoup.nodes.m;

/* JADX INFO: loaded from: classes10.dex */
public interface e {

    public enum a {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    a a(m mVar, int i);

    a b(m mVar, int i);
}
