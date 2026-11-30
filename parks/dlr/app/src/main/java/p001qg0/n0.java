package p001qg0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lqg0/n0;", "", "Lqg0/l0;", "a", "()Lqg0/l0;", "referenceLinkHandler", "b", "c", "Lqg0/n0$a;", "Lqg0/n0$b;", "Lqg0/n0$c;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface n0 {

    /* JADX INFO: renamed from: qg0.n0$a, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lqg0/n0$a;", "Lqg0/n0;", "", "result", "Lqg0/l0;", "referenceLinkHandler", "<init>", "(Ljava/lang/Throwable;Lqg0/l0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "getResult", "()Ljava/lang/Throwable;", "b", "Lqg0/l0;", "()Lqg0/l0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error implements n0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final Throwable result;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final l0 referenceLinkHandler;

        public Error(@NotNull Throwable th, @NotNull l0 l0Var) {
            Intrinsics.checkNotNullParameter(th, "result");
            Intrinsics.checkNotNullParameter(l0Var, "referenceLinkHandler");
            this.result = th;
            this.referenceLinkHandler = l0Var;
        }

        @Override // p001qg0.n0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public l0 getReferenceLinkHandler() {
            return this.referenceLinkHandler;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.result, error.result) && Intrinsics.areEqual(this.referenceLinkHandler, error.referenceLinkHandler);
        }

        public int hashCode() {
            return (this.result.hashCode() * 31) + this.referenceLinkHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(result=" + this.result + ", referenceLinkHandler=" + this.referenceLinkHandler + ")";
        }
    }

    /* JADX INFO: renamed from: qg0.n0$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lqg0/n0$b;", "Lqg0/n0;", "Lqg0/l0;", "referenceLinkHandler", "<init>", "(Lqg0/l0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lqg0/l0;", "()Lqg0/l0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading implements n0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final l0 referenceLinkHandler;

        public Loading(@NotNull l0 l0Var) {
            Intrinsics.checkNotNullParameter(l0Var, "referenceLinkHandler");
            this.referenceLinkHandler = l0Var;
        }

        @Override // p001qg0.n0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public l0 getReferenceLinkHandler() {
            return this.referenceLinkHandler;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.referenceLinkHandler, ((Loading) other).referenceLinkHandler);
        }

        public int hashCode() {
            return this.referenceLinkHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(referenceLinkHandler=" + this.referenceLinkHandler + ")";
        }
    }

    /* JADX INFO: renamed from: qg0.n0$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, d2 = {"Lqg0/n0$c;", "Lqg0/n0;", "Lro0/a;", "node", "", "content", "", "linksLookedUp", "Lqg0/l0;", "referenceLinkHandler", "<init>", "(Lro0/a;Ljava/lang/String;ZLqg0/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lro0/a;", "d", "()Lro0/a;", "b", "Ljava/lang/String;", "c", "Z", "()Z", "Lqg0/l0;", "()Lqg0/l0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success implements n0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final a node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String content;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean linksLookedUp;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        private final l0 referenceLinkHandler;

        public Success(@NotNull a aVar, @NotNull String str, boolean z, @NotNull l0 l0Var) {
            Intrinsics.checkNotNullParameter(aVar, "node");
            Intrinsics.checkNotNullParameter(str, "content");
            Intrinsics.checkNotNullParameter(l0Var, "referenceLinkHandler");
            this.node = aVar;
            this.content = str;
            this.linksLookedUp = z;
            this.referenceLinkHandler = l0Var;
        }

        @Override // p001qg0.n0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public l0 getReferenceLinkHandler() {
            return this.referenceLinkHandler;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLinksLookedUp() {
            return this.linksLookedUp;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final a getNode() {
            return this.node;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.node, success.node) && Intrinsics.areEqual(this.content, success.content) && this.linksLookedUp == success.linksLookedUp && Intrinsics.areEqual(this.referenceLinkHandler, success.referenceLinkHandler);
        }

        public int hashCode() {
            return (((((this.node.hashCode() * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.linksLookedUp)) * 31) + this.referenceLinkHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(node=" + this.node + ", content=" + this.content + ", linksLookedUp=" + this.linksLookedUp + ", referenceLinkHandler=" + this.referenceLinkHandler + ")";
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    l0 getReferenceLinkHandler();
}
