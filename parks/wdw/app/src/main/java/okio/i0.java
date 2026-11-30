package okio;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Lokio/i0;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "vacantIndex", "Lokio/c;", "node", _UrlKt.FRAGMENT_ENCODE_SET, "d", "(ILokio/c;)V", "c", "b", "()Lokio/c;", "a", "(Lokio/c;)V", "e", "I", "size", _UrlKt.FRAGMENT_ENCODE_SET, "[Lokio/c;", "array", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/PriorityQueue\n*L\n1#1,504:1\n499#1,3:505\n499#1,3:508\n499#1,3:511\n499#1,3:514\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/PriorityQueue\n*L\n408#1:505,3\n441#1:508,3\n474#1:511,3\n484#1:514,3\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    public int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public c[] array = new c[8];

    private final void c(int vacantIndex, c node) {
        c cVar;
        while (true) {
            int i = vacantIndex << 1;
            int i2 = i + 1;
            int i3 = this.size;
            if (i2 > i3) {
                if (i > i3) {
                    break;
                }
                cVar = this.array[i];
                Intrinsics.checkNotNull(cVar);
            } else {
                cVar = this.array[i];
                Intrinsics.checkNotNull(cVar);
                c cVar2 = this.array[i2];
                Intrinsics.checkNotNull(cVar2);
                if (Intrinsics.compare(0L, cVar2.getTimeoutNanos() - cVar.getTimeoutNanos()) >= 0) {
                    cVar = cVar2;
                }
            }
            if (Intrinsics.compare(0L, cVar.getTimeoutNanos() - node.getTimeoutNanos()) <= 0) {
                break;
            }
            int i4 = cVar.index;
            cVar.index = vacantIndex;
            this.array[vacantIndex] = cVar;
            vacantIndex = i4;
        }
        this.array[vacantIndex] = node;
        node.index = vacantIndex;
    }

    private final void d(int vacantIndex, c node) {
        while (true) {
            int i = vacantIndex >> 1;
            if (i == 0) {
                break;
            }
            c cVar = this.array[i];
            Intrinsics.checkNotNull(cVar);
            if (Intrinsics.compare(0L, node.getTimeoutNanos() - cVar.getTimeoutNanos()) <= 0) {
                break;
            }
            cVar.index = vacantIndex;
            this.array[vacantIndex] = cVar;
            vacantIndex = i;
        }
        this.array[vacantIndex] = node;
        node.index = vacantIndex;
    }

    public final void a(@NotNull c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i = this.size + 1;
        this.size = i;
        c[] cVarArr = this.array;
        if (i == cVarArr.length) {
            c[] cVarArr2 = new c[i * 2];
            ArraysKt.copyInto$default(cVarArr, cVarArr2, 0, 0, 0, 14, (Object) null);
            this.array = cVarArr2;
        }
        d(i, node);
    }

    @Nullable
    public final c b() {
        return this.array[1];
    }

    public final void e(@NotNull c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i = node.index;
        if (i == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i2 = this.size;
        c cVar = this.array[i2];
        Intrinsics.checkNotNull(cVar);
        node.index = -1;
        this.array[i2] = null;
        this.size = i2 - 1;
        if (node == cVar) {
            return;
        }
        int iCompare = Intrinsics.compare(0L, cVar.getTimeoutNanos() - node.getTimeoutNanos());
        if (iCompare == 0) {
            this.array[i] = cVar;
            cVar.index = i;
        } else if (iCompare < 0) {
            c(i, cVar);
        } else {
            d(i, cVar);
        }
    }
}
