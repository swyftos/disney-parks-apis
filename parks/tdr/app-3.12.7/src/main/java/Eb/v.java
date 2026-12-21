package Eb;

import com.disney.id.android.Guest;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0017B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"LEb/v;", "", "<init>", "()V", "", Guest.DATA, "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()LEb/v;", "b", "segment", "c", "(LEb/v;)LEb/v;", "byteCount", "e", "(I)LEb/v;", "Lza/G;", "a", "sink", "f", "(LEb/v;I)V", "[B", "I", "Z", "LEb/v;", "next", "g", "prev", "h", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int pos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int limit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public v next;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public v prev;

    public v() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void a() {
        int i10;
        v vVar = this.prev;
        if (vVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        C4448t.c(vVar);
        if (vVar.owner) {
            int i11 = this.limit - this.pos;
            v vVar2 = this.prev;
            C4448t.c(vVar2);
            int i12 = 8192 - vVar2.limit;
            v vVar3 = this.prev;
            C4448t.c(vVar3);
            if (vVar3.shared) {
                i10 = 0;
            } else {
                v vVar4 = this.prev;
                C4448t.c(vVar4);
                i10 = vVar4.pos;
            }
            if (i11 > i12 + i10) {
                return;
            }
            v vVar5 = this.prev;
            C4448t.c(vVar5);
            f(vVar5, i11);
            b();
            w.b(this);
        }
    }

    public final v b() {
        v vVar = this.next;
        if (vVar == this) {
            vVar = null;
        }
        v vVar2 = this.prev;
        C4448t.c(vVar2);
        vVar2.next = this.next;
        v vVar3 = this.next;
        C4448t.c(vVar3);
        vVar3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return vVar;
    }

    public final v c(v segment) {
        C4448t.f(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        v vVar = this.next;
        C4448t.c(vVar);
        vVar.prev = segment;
        this.next = segment;
        return segment;
    }

    public final v d() {
        this.shared = true;
        return new v(this.data, this.pos, this.limit, true, false);
    }

    public final v e(int byteCount) {
        v vVarC;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            vVarC = d();
        } else {
            vVarC = w.c();
            byte[] bArr = this.data;
            byte[] bArr2 = vVarC.data;
            int i10 = this.pos;
            C4416j.i(bArr, bArr2, 0, i10, i10 + byteCount, 2, null);
        }
        vVarC.limit = vVarC.pos + byteCount;
        this.pos += byteCount;
        v vVar = this.prev;
        C4448t.c(vVar);
        vVar.c(vVarC);
        return vVarC;
    }

    public final void f(v sink, int byteCount) {
        C4448t.f(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i10 = sink.limit;
        if (i10 + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.pos;
            if ((i10 + byteCount) - i11 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            C4416j.i(bArr, bArr, 0, i11, i10, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i12 = sink.limit;
        int i13 = this.pos;
        C4416j.e(bArr2, bArr3, i12, i13, i13 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public v(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        C4448t.f(data, "data");
        this.data = data;
        this.pos = i10;
        this.limit = i11;
        this.shared = z10;
        this.owner = z11;
    }
}
