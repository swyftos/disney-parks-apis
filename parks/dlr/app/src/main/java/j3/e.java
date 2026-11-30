package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.l0;
import p001qg0.q;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u000e\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljg0/e;", "Ljg0/b;", "Lj3/c3;", "linkTextSpanStyle", "Lj3/p2;", "codeSpanStyle", "Lqg0/q;", "annotator", "Lqg0/l0;", "referenceLinkHandler", "Lj3/q;", "linkInteractionListener", "<init>", "(Lj3/c3;Lj3/p2;Lqg0/q;Lqg0/l0;Lj3/q;)V", "a", "Lj3/c3;", "e", "()Lj3/c3;", "b", "Lj3/p2;", "d", "()Lj3/p2;", "c", "Lqg0/q;", "()Lqg0/q;", "Lqg0/l0;", "()Lqg0/l0;", "Lj3/q;", "()Lj3/q;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c3 linkTextSpanStyle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final p2 codeSpanStyle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final q annotator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final l0 referenceLinkHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final q linkInteractionListener;

    public e(@NotNull c3 c3Var, @NotNull p2 p2Var, @NotNull q qVar, @Nullable l0 l0Var, @Nullable q qVar2) {
        Intrinsics.checkNotNullParameter(c3Var, "linkTextSpanStyle");
        Intrinsics.checkNotNullParameter(p2Var, "codeSpanStyle");
        Intrinsics.checkNotNullParameter(qVar, "annotator");
        this.linkTextSpanStyle = c3Var;
        this.codeSpanStyle = p2Var;
        this.annotator = qVar;
        this.referenceLinkHandler = l0Var;
        this.linkInteractionListener = qVar2;
    }

    @Override // j3.b
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public l0 getReferenceLinkHandler() {
        return this.referenceLinkHandler;
    }

    @Override // j3.b
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public q getAnnotator() {
        return this.annotator;
    }

    @Override // j3.b
    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public q getLinkInteractionListener() {
        return this.linkInteractionListener;
    }

    @Override // j3.b
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public p2 getCodeSpanStyle() {
        return this.codeSpanStyle;
    }

    @Override // j3.b
    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public c3 getLinkTextSpanStyle() {
        return this.linkTextSpanStyle;
    }
}
