package hq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\t\u0010\u000fR.\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0010\u0010\u0016¨\u0006\u0018"}, d2 = {"Lhq0/c;", "Lhq0/a;", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "startOffset", "endOffset", "<init>", "(Lgq0/a;II)V", "a", "Lgq0/a;", "getType", "()Lgq0/a;", "b", "I", "()I", "c", "<set-?>", "d", "Lhq0/a;", "getParent", "()Lhq0/a;", "(Lhq0/a;)V", "parent", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public abstract class c implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final gq0.a type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int startOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int endOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private a parent;

    public c(@NotNull gq0.a aVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(aVar, EADetailsManagerImpl.TYPE);
        this.type = aVar;
        this.startOffset = i;
        this.endOffset = i2;
    }

    @Override // hq0.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getEndOffset() {
        return this.endOffset;
    }

    @Override // hq0.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getStartOffset() {
        return this.startOffset;
    }

    public final void c(@Nullable a aVar) {
        this.parent = aVar;
    }

    @Override // hq0.a
    @Nullable
    public final a getParent() {
        return this.parent;
    }

    @Override // hq0.a
    @NotNull
    public gq0.a getType() {
        return this.type;
    }
}
