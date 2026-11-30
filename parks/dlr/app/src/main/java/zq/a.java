package zq;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yq.c;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lzq/a;", "Lyr/l;", "T", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lyq/c;)V", "document", StringUtils.EMPTY, "a", "(Lyr/l;)V", "Lyq/c;", "getExternalDeeplinkCache", "()Lyq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a<T extends l> implements MagicAccessDynamicDataChangeListener<T> {

    @NotNull
    private final c externalDeeplinkCache;

    @Inject
    public a(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.externalDeeplinkCache = cVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onRefresh(@NotNull T document) {
        Intrinsics.checkNotNullParameter(document, "document");
        this.externalDeeplinkCache.b(document);
    }
}
