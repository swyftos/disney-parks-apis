package p005g1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lg1/pe;", "", "<init>", "()V", "b", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class pe {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg1/pe$a;", "Lg1/pe;", "Ly1/e$b;", "alignment", "Ly1/e$b;", "a", "()Ly1/e$b;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends pe {
        public final e.b a() {
            throw null;
        }
    }

    public /* synthetic */ pe(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private pe() {
    }

    /* JADX INFO: renamed from: g1.pe$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, d2 = {"Lg1/pe$b;", "Lg1/pe;", "", "alwaysMinimize", "Ly1/e$b;", "minimizedAlignment", "expandedAlignment", "<init>", "(ZLy1/e$b;Ly1/e$b;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "()Z", "b", "Ly1/e$b;", "c", "()Ly1/e$b;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Attached extends pe {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean alwaysMinimize;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final e.b minimizedAlignment;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final e.b expandedAlignment;

        public /* synthetic */ Attached(boolean z6, e.b bVar, e.b bVar2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? e.INSTANCE.k() : bVar, (i6 & 4) != 0 ? e.INSTANCE.k() : bVar2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAlwaysMinimize() {
            return this.alwaysMinimize;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e.b getExpandedAlignment() {
            return this.expandedAlignment;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final e.b getMinimizedAlignment() {
            return this.minimizedAlignment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attached)) {
                return false;
            }
            Attached attached = (Attached) other;
            return this.alwaysMinimize == attached.alwaysMinimize && Intrinsics.areEqual(this.minimizedAlignment, attached.minimizedAlignment) && Intrinsics.areEqual(this.expandedAlignment, attached.expandedAlignment);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.alwaysMinimize) * 31) + this.minimizedAlignment.hashCode()) * 31) + this.expandedAlignment.hashCode();
        }

        public String toString() {
            return "Attached(alwaysMinimize=" + this.alwaysMinimize + ", minimizedAlignment=" + this.minimizedAlignment + ", expandedAlignment=" + this.expandedAlignment + ')';
        }

        public Attached(boolean z6, e.b bVar, e.b bVar2) {
            super(null);
            this.alwaysMinimize = z6;
            this.minimizedAlignment = bVar;
            this.expandedAlignment = bVar2;
        }
    }
}
