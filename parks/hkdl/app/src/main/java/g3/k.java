package g3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\t\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lg3/k;", "Lg3/e$a;", "<init>", "()V", "Lg3/l;", "a", "()Lg3/l;", "linkInteractionListener", "Lg3/v2;", "b", "()Lg3/v2;", "styles", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class k implements e.a {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lg3/k$a;", "Lg3/k;", "", "tag", "Lg3/v2;", "styles", "Lg3/l;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lg3/v2;Lg3/l;)V", "c", "(Ljava/lang/String;Lg3/v2;Lg3/l;)Lg3/k$a;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lg3/v2;", "()Lg3/v2;", "Lg3/l;", "()Lg3/l;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tag;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final v2 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final l linkInteractionListener;

        public a(String str, v2 v2Var, l lVar) {
            super(null);
            this.tag = str;
            this.styles = v2Var;
            this.linkInteractionListener = lVar;
        }

        public static /* synthetic */ a d(a aVar, String str, v2 v2Var, l lVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = aVar.tag;
            }
            if ((i6 & 2) != 0) {
                v2Var = aVar.getStyles();
            }
            if ((i6 & 4) != 0) {
                lVar = aVar.getLinkInteractionListener();
            }
            return aVar.c(str, v2Var, lVar);
        }

        @Override // g3.k
        /* JADX INFO: renamed from: a, reason: from getter */
        public l getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // g3.k
        /* JADX INFO: renamed from: b, reason: from getter */
        public v2 getStyles() {
            return this.styles;
        }

        public final a c(String tag, v2 styles, l linkInteractionListener) {
            return new a(tag, styles, linkInteractionListener);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.tag, aVar.tag) && Intrinsics.areEqual(getStyles(), aVar.getStyles()) && Intrinsics.areEqual(getLinkInteractionListener(), aVar.getLinkInteractionListener());
        }

        public int hashCode() {
            int iHashCode = this.tag.hashCode() * 31;
            v2 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            l linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.tag + ')';
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lg3/k$b;", "Lg3/k;", "", "url", "Lg3/v2;", "styles", "Lg3/l;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lg3/v2;Lg3/l;)V", "c", "(Ljava/lang/String;Lg3/v2;Lg3/l;)Lg3/k$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lg3/v2;", "()Lg3/v2;", "Lg3/l;", "()Lg3/l;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String url;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final v2 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final l linkInteractionListener;

        public /* synthetic */ b(String str, v2 v2Var, l lVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i6 & 2) != 0 ? null : v2Var, (i6 & 4) != 0 ? null : lVar);
        }

        public static /* synthetic */ b d(b bVar, String str, v2 v2Var, l lVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = bVar.url;
            }
            if ((i6 & 2) != 0) {
                v2Var = bVar.getStyles();
            }
            if ((i6 & 4) != 0) {
                lVar = bVar.getLinkInteractionListener();
            }
            return bVar.c(str, v2Var, lVar);
        }

        @Override // g3.k
        /* JADX INFO: renamed from: a, reason: from getter */
        public l getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // g3.k
        /* JADX INFO: renamed from: b, reason: from getter */
        public v2 getStyles() {
            return this.styles;
        }

        public final b c(String url, v2 styles, l linkInteractionListener) {
            return new b(url, styles, linkInteractionListener);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.url, bVar.url) && Intrinsics.areEqual(getStyles(), bVar.getStyles()) && Intrinsics.areEqual(getLinkInteractionListener(), bVar.getLinkInteractionListener());
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            v2 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            l linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.url + ')';
        }

        public b(String str, v2 v2Var, l lVar) {
            super(null);
            this.url = str;
            this.styles = v2Var;
            this.linkInteractionListener = lVar;
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract l getLinkInteractionListener();

    /* JADX INFO: renamed from: b */
    public abstract v2 getStyles();

    private k() {
    }
}
