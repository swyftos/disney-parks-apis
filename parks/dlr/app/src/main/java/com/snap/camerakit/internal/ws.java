package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/snap/camerakit/internal/ws;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "text", Utils.Str.EMPTY_STRING, "start", "end", Utils.Str.EMPTY_STRING, "done", "shouldNotify", "<init>", "(Ljava/lang/String;IIZZ)V", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "b", "I", "getStart", "()I", "c", "getEnd", "d", "Z", "getDone", "()Z", "e", "getShouldNotify", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class ws {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @ip0("text")
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @ip0("start")
    private final int start;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @ip0("end")
    private final int end;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @ip0("done")
    private final boolean done;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @ip0("shouldNotify")
    private final boolean shouldNotify;

    public ws(String str, int i, int i2, boolean z, boolean z2) {
        vc0.j(str, "text");
        this.text = str;
        this.start = i;
        this.end = i2;
        this.done = z;
        this.shouldNotify = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws)) {
            return false;
        }
        ws wsVar = (ws) obj;
        return vc0.f(this.text, wsVar.text) && this.start == wsVar.start && this.end == wsVar.end && this.done == wsVar.done && this.shouldNotify == wsVar.shouldNotify;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iA = xn2.a(this.end, xn2.a(this.start, this.text.hashCode() * 31, 31), 31);
        boolean z = this.done;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iA + r2) * 31;
        boolean z2 = this.shouldNotify;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonUpdateText(text=");
        sb.append(this.text);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", done=");
        sb.append(this.done);
        sb.append(", shouldNotify=");
        return t42.a(sb, this.shouldNotify, ')');
    }
}
