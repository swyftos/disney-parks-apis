package p001qg0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lqg0/d;", "Lqg0/r;", "", "eolAsNewLine", "<init>", "(Z)V", "a", "Z", "()Z", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean eolAsNewLine;

    public d(boolean z) {
        this.eolAsNewLine = z;
    }

    @Override // p001qg0.r
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getEolAsNewLine() {
        return this.eolAsNewLine;
    }

    public /* synthetic */ d(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
