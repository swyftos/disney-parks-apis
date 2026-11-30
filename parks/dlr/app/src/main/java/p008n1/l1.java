package p008n1;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Ln1/l1;", "", "", "key", "objectKey", "location", "nodes", "index", "<init>", "(ILjava/lang/Object;III)V", "a", "I", "()I", "b", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "c", "e", "getIndex", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object objectKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int location;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int nodes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int index;

    public l1(int i6, @Nullable Object obj, int i7, int i8, int i9) {
        this.key = i6;
        this.objectKey = obj;
        this.location = i7;
        this.nodes = i8;
        this.index = i9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getNodes() {
        return this.nodes;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getObjectKey() {
        return this.objectKey;
    }
}
