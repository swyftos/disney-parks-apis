package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/snap/camerakit/internal/x75;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "text", Utils.Str.EMPTY_STRING, "start", "end", "keyboardType", "returnKeyType", Utils.Str.EMPTY_STRING, "enablePreview", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Z)V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "I", "e", "()I", "c", "d", "Z", "()Z", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class x75 {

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
    @ip0("keyboardType")
    private final String keyboardType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @ip0("returnKeyType")
    private final String returnKeyType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @ip0("enablePreview")
    private final boolean enablePreview;

    public x75(String str, int i, int i2, String str2, String str3, boolean z) {
        vc0.j(str, "text");
        vc0.j(str2, "keyboardType");
        vc0.j(str3, "returnKeyType");
        this.text = str;
        this.start = i;
        this.end = i2;
        this.keyboardType = str2;
        this.returnKeyType = str3;
        this.enablePreview = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnablePreview() {
        return this.enablePreview;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKeyboardType() {
        return this.keyboardType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getReturnKeyType() {
        return this.returnKeyType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x75)) {
            return false;
        }
        x75 x75Var = (x75) obj;
        return vc0.f(this.text, x75Var.text) && this.start == x75Var.start && this.end == x75Var.end && vc0.f(this.keyboardType, x75Var.keyboardType) && vc0.f(this.returnKeyType, x75Var.returnKeyType) && this.enablePreview == x75Var.enablePreview;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iA = c21.a(this.returnKeyType, c21.a(this.keyboardType, xn2.a(this.end, xn2.a(this.start, this.text.hashCode() * 31, 31), 31), 31), 31);
        boolean z = this.enablePreview;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iA + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonRequestKeyboardParams(text=");
        sb.append(this.text);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", keyboardType=");
        sb.append(this.keyboardType);
        sb.append(", returnKeyType=");
        sb.append(this.returnKeyType);
        sb.append(", enablePreview=");
        return t42.a(sb, this.enablePreview, ')');
    }
}
