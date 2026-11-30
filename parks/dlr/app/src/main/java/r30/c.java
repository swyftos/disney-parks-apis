package r30;

import com.disney.wdpro.dash.couchbase.session_sync.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lr30/c;", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "Lr30/d;", "filterConfig", "<init>", "(Lr30/d;)V", "", "Lr30/b;", "rules", "Lr30/a;", "b", "(Ljava/util/List;)Ljava/util/List;", "", "documentId", "", "a", "(Ljava/lang/String;)Z", "Lr30/d;", "excludeMatchers", "Ljava/util/List;", "includeMatchers", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSessionSyncFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionSyncFilter.kt\ncom/disney/wdpro/park/couchbase/session_sync/SessionSyncFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n1761#2,3:151\n1761#2,3:154\n*S KotlinDebug\n*F\n+ 1 SessionSyncFilter.kt\ncom/disney/wdpro/park/couchbase/session_sync/SessionSyncFilter\n*L\n88#1:151,3\n91#1:154,3\n*E\n"})
public final class c implements k {
    public static final int $stable = 8;

    @NotNull
    private final List<a> excludeMatchers;

    @Nullable
    private final SessionSyncFilterConfig filterConfig;

    @NotNull
    private final List<a> includeMatchers;

    public c(@Nullable SessionSyncFilterConfig sessionSyncFilterConfig) {
        this.filterConfig = sessionSyncFilterConfig;
        List<Rule> listA = sessionSyncFilterConfig != null ? sessionSyncFilterConfig.a() : null;
        this.excludeMatchers = b(listA == null ? CollectionsKt.emptyList() : listA);
        List<Rule> listB = sessionSyncFilterConfig != null ? sessionSyncFilterConfig.b() : null;
        this.includeMatchers = b(listB == null ? CollectionsKt.emptyList() : listB);
    }

    private final List<a> b(List<Rule> rules) {
        ArrayList arrayList = new ArrayList(rules.size());
        for (Rule rule : rules) {
            a aVarA = e.a(rule.getDocId());
            if (aVarA != null) {
                arrayList.add(aVarA);
            } else {
                rule.getDocId();
            }
        }
        return arrayList;
    }

    public boolean a(@NotNull String documentId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        if (documentId.length() == 0) {
            return false;
        }
        SessionSyncFilterConfig sessionSyncFilterConfig = this.filterConfig;
        if (sessionSyncFilterConfig == null) {
            return true;
        }
        List<a> list = this.excludeMatchers;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((a) it.next()).a(documentId)) {
                    return false;
                }
            }
        }
        if (sessionSyncFilterConfig.b().isEmpty() || this.includeMatchers.isEmpty()) {
            return true;
        }
        List<a> list2 = this.includeMatchers;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (((a) it2.next()).a(documentId)) {
                return true;
            }
        }
        return false;
    }
}
