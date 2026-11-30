package okio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006#"}, d2 = {"Lokio/l0;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "data", _UrlKt.FRAGMENT_ENCODE_SET, "pos", "limit", _UrlKt.FRAGMENT_ENCODE_SET, "shared", "owner", "([BIIZZ)V", "d", "()Lokio/l0;", "f", "b", "segment", "c", "(Lokio/l0;)Lokio/l0;", "byteCount", "e", "(I)Lokio/l0;", _UrlKt.FRAGMENT_ENCODE_SET, "a", "sink", "g", "(Lokio/l0;I)V", "[B", "I", "Z", "Lokio/l0;", "next", "prev", "h", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    public int pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @JvmField
    public int limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public l0 next;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public l0 prev;

    public l0() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void a() {
        int i;
        l0 l0Var = this.prev;
        if (l0Var == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(l0Var);
        if (l0Var.owner) {
            int i2 = this.limit - this.pos;
            l0 l0Var2 = this.prev;
            Intrinsics.checkNotNull(l0Var2);
            int i3 = 8192 - l0Var2.limit;
            l0 l0Var3 = this.prev;
            Intrinsics.checkNotNull(l0Var3);
            if (l0Var3.shared) {
                i = 0;
            } else {
                l0 l0Var4 = this.prev;
                Intrinsics.checkNotNull(l0Var4);
                i = l0Var4.pos;
            }
            if (i2 > i3 + i) {
                return;
            }
            l0 l0Var5 = this.prev;
            Intrinsics.checkNotNull(l0Var5);
            g(l0Var5, i2);
            b();
            m0.b(this);
        }
    }

    @Nullable
    public final l0 b() {
        l0 l0Var = this.next;
        if (l0Var == this) {
            l0Var = null;
        }
        l0 l0Var2 = this.prev;
        Intrinsics.checkNotNull(l0Var2);
        l0Var2.next = this.next;
        l0 l0Var3 = this.next;
        Intrinsics.checkNotNull(l0Var3);
        l0Var3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return l0Var;
    }

    @NotNull
    public final l0 c(@NotNull l0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        l0 l0Var = this.next;
        Intrinsics.checkNotNull(l0Var);
        l0Var.prev = segment;
        this.next = segment;
        return segment;
    }

    @NotNull
    public final l0 d() {
        this.shared = true;
        return new l0(this.data, this.pos, this.limit, true, false);
    }

    @NotNull
    public final l0 e(int byteCount) {
        l0 l0VarC;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            l0VarC = d();
        } else {
            l0VarC = m0.c();
            byte[] bArr = this.data;
            byte[] bArr2 = l0VarC.data;
            int i = this.pos;
            ArraysKt.copyInto$default(bArr, bArr2, 0, i, i + byteCount, 2, (Object) null);
        }
        l0VarC.limit = l0VarC.pos + byteCount;
        this.pos += byteCount;
        l0 l0Var = this.prev;
        Intrinsics.checkNotNull(l0Var);
        l0Var.c(l0VarC);
        return l0VarC;
    }

    @NotNull
    public final l0 f() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new l0(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void g(@NotNull l0 sink, int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i = sink.limit;
        if (i + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i2 = sink.pos;
            if ((i + byteCount) - i2 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            ArraysKt.copyInto$default(bArr, bArr, 0, i2, i, 2, (Object) null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i3 = sink.limit;
        int i4 = this.pos;
        ArraysKt.copyInto(bArr2, bArr3, i3, i4, i4 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public l0(@NotNull byte[] bArr, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.data = bArr;
        this.pos = i;
        this.limit = i2;
        this.shared = z;
        this.owner = z2;
    }
}
