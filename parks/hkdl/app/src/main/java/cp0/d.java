package cp0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\r\u001a\u00020\f2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcp0/d;", "Lap0/d;", "Lyo0/e$a;", "<init>", "()V", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lcp0/d$b;", "openingInfo", "Lyo0/g;", "productionHolder", "", "c", "(Lyo0/c$a;Lcp0/d$b;Lyo0/g;)V", "stateInfo", "", "Lap0/b;", "a", "(Lyo0/c$a;Lyo0/g;Lyo0/e$a;)Ljava/util/List;", "Lzo0/b;", "constraints", "", "b", "(Lyo0/c$a;Lzo0/b;)Z", "d", "(Lyo0/c$a;Lzo0/b;)Lcp0/d$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class d implements ap0.d<yo0.e.a> {
    private static final Regex c = new Regex("^ {0,3}(~~~+|```+)([^`]*)$");

    /* JADX INFO: renamed from: cp0.d$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0084\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcp0/d$b;", "", "", "delimiter", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    protected static final /* data */ class OpeningInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String delimiter;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String info;

        public OpeningInfo(String delimiter, String info) {
            Intrinsics.checkNotNullParameter(delimiter, "delimiter");
            Intrinsics.checkNotNullParameter(info, "info");
            this.delimiter = delimiter;
            this.info = info;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDelimiter() {
            return this.delimiter;
        }

        public final String c() {
            return this.info;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpeningInfo)) {
                return false;
            }
            OpeningInfo openingInfo = (OpeningInfo) other;
            return Intrinsics.areEqual(this.delimiter, openingInfo.delimiter) && Intrinsics.areEqual(this.info, openingInfo.info);
        }

        public int hashCode() {
            return (this.delimiter.hashCode() * 31) + this.info.hashCode();
        }

        public String toString() {
            return "OpeningInfo(delimiter=" + this.delimiter + ", info=" + this.info + ')';
        }
    }

    private final void c(yo0.c.a pos, OpeningInfo openingInfo, yo0.g productionHolder) {
        int iG = pos.g() - openingInfo.getInfo().length();
        productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(pos.getGlobalPos(), iG), no0.e.F)));
        if (openingInfo.c().length() > 0) {
            productionHolder.b(CollectionsKt.listOf(new dp0.f.Node(new IntRange(iG, pos.g()), no0.e.E)));
        }
    }

    @Override // ap0.d
    public List<ap0.b> a(yo0.c.a pos, yo0.g productionHolder, yo0.e.a stateInfo) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        OpeningInfo openingInfoD = d(pos, stateInfo.getCurrentConstraints());
        if (openingInfoD == null) {
            return CollectionsKt.emptyList();
        }
        c(pos, openingInfoD, productionHolder);
        return CollectionsKt.listOf(new bp0.d(stateInfo.getCurrentConstraints(), productionHolder, openingInfoD.getDelimiter()));
    }

    @Override // ap0.d
    public boolean b(yo0.c.a pos, zo0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return d(pos, constraints) != null;
    }

    protected OpeningInfo d(yo0.c.a pos, zo0.b constraints) {
        MatchResult matchResultFind$default;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        if (!ap0.d.INSTANCE.a(pos, constraints) || (matchResultFind$default = Regex.find$default(c, pos.d(), 0, 2, null)) == null) {
            return null;
        }
        MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
        String value = matchGroup != null ? matchGroup.getValue() : null;
        Intrinsics.checkNotNull(value);
        MatchGroup matchGroup2 = matchResultFind$default.getGroups().get(2);
        String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
        Intrinsics.checkNotNull(value2);
        return new OpeningInfo(value, value2);
    }
}
