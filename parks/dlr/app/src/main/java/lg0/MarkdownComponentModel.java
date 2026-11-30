package lg0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.i0;

/* JADX INFO: renamed from: lg0.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, d2 = {"Llg0/d;", "", "", "content", "Lro0/a;", "node", "Lqg0/i0;", "typography", "Lum0/c;", "extra", "<init>", "(Ljava/lang/String;Lro0/a;Lqg0/i0;Lum0/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lro0/a;", "c", "()Lro0/a;", "Lqg0/i0;", "d", "()Lqg0/i0;", "Lum0/c;", "()Lum0/c;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MarkdownComponentModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final ro0.a node;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final i0 typography;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final um0.c<String, Object> extra;

    public MarkdownComponentModel(@NotNull String str, @NotNull ro0.a aVar, @NotNull i0 i0Var, @NotNull um0.c<String, ? extends Object> cVar) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(i0Var, "typography");
        Intrinsics.checkNotNullParameter(cVar, "extra");
        this.content = str;
        this.node = aVar;
        this.typography = i0Var;
        this.extra = cVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final um0.c<String, Object> b() {
        return this.extra;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ro0.a getNode() {
        return this.node;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final i0 getTypography() {
        return this.typography;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkdownComponentModel)) {
            return false;
        }
        MarkdownComponentModel markdownComponentModel = (MarkdownComponentModel) other;
        return Intrinsics.areEqual(this.content, markdownComponentModel.content) && Intrinsics.areEqual(this.node, markdownComponentModel.node) && Intrinsics.areEqual(this.typography, markdownComponentModel.typography) && Intrinsics.areEqual(this.extra, markdownComponentModel.extra);
    }

    public int hashCode() {
        return (((((this.content.hashCode() * 31) + this.node.hashCode()) * 31) + this.typography.hashCode()) * 31) + this.extra.hashCode();
    }

    @NotNull
    public String toString() {
        return "MarkdownComponentModel(content=" + this.content + ", node=" + this.node + ", typography=" + this.typography + ", extra=" + this.extra + ")";
    }

    public /* synthetic */ MarkdownComponentModel(String str, ro0.a aVar, i0 i0Var, um0.c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aVar, i0Var, (i & 8) != 0 ? um0.a.a() : cVar);
    }
}
