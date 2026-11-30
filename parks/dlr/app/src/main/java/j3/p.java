package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\t\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lj3/p;", "Lj3/e$a;", "<init>", "()V", "Lj3/q;", "a", "()Lj3/q;", "linkInteractionListener", "Lj3/c3;", "b", "()Lj3/c3;", "styles", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class p implements e.a {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lj3/p$a;", "Lj3/p;", "", "tag", "Lj3/c3;", "styles", "Lj3/q;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lj3/c3;Lj3/q;)V", "c", "(Ljava/lang/String;Lj3/c3;Lj3/q;)Lj3/p$a;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lj3/c3;", "()Lj3/c3;", "Lj3/q;", "()Lj3/q;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final String tag;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final c3 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final q linkInteractionListener;

        public /* synthetic */ a(String str, c3 c3Var, q qVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i6 & 2) != 0 ? null : c3Var, qVar);
        }

        public static /* synthetic */ a d(a aVar, String str, c3 c3Var, q qVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = aVar.tag;
            }
            if ((i6 & 2) != 0) {
                c3Var = aVar.getStyles();
            }
            if ((i6 & 4) != 0) {
                qVar = aVar.getLinkInteractionListener();
            }
            return aVar.c(str, c3Var, qVar);
        }

        @Override // j3.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public q getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // j3.p
        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public c3 getStyles() {
            return this.styles;
        }

        @NotNull
        public final a c(@NotNull String tag, @Nullable c3 styles, @Nullable q linkInteractionListener) {
            return new a(tag, styles, linkInteractionListener);
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public boolean equals(@Nullable Object other) {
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
            c3 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            q linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.tag + ')';
        }

        public a(@NotNull String str, @Nullable c3 c3Var, @Nullable q qVar) {
            super(null);
            this.tag = str;
            this.styles = c3Var;
            this.linkInteractionListener = qVar;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lj3/p$b;", "Lj3/p;", "", "url", "Lj3/c3;", "styles", "Lj3/q;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lj3/c3;Lj3/q;)V", "c", "(Ljava/lang/String;Lj3/c3;Lj3/q;)Lj3/p$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lj3/c3;", "()Lj3/c3;", "Lj3/q;", "()Lj3/q;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final String url;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final c3 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final q linkInteractionListener;

        public /* synthetic */ b(String str, c3 c3Var, q qVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i6 & 2) != 0 ? null : c3Var, (i6 & 4) != 0 ? null : qVar);
        }

        public static /* synthetic */ b d(b bVar, String str, c3 c3Var, q qVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = bVar.url;
            }
            if ((i6 & 2) != 0) {
                c3Var = bVar.getStyles();
            }
            if ((i6 & 4) != 0) {
                qVar = bVar.getLinkInteractionListener();
            }
            return bVar.c(str, c3Var, qVar);
        }

        @Override // j3.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public q getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // j3.p
        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public c3 getStyles() {
            return this.styles;
        }

        @NotNull
        public final b c(@NotNull String url, @Nullable c3 styles, @Nullable q linkInteractionListener) {
            return new b(url, styles, linkInteractionListener);
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(@Nullable Object other) {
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
            c3 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            q linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LinkAnnotation.Url(url=" + this.url + ')';
        }

        public b(@NotNull String str, @Nullable c3 c3Var, @Nullable q qVar) {
            super(null);
            this.url = str;
            this.styles = c3Var;
            this.linkInteractionListener = qVar;
        }
    }

    public /* synthetic */ p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract q getLinkInteractionListener();

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract c3 getStyles();

    private p() {
    }
}
