package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/internal/ji;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "keyboardOpen", "<init>", "(Z)V", "a", "Z", "getKeyboardOpen", "()Z", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class ji {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @ip0("keyboardOpen")
    private final boolean keyboardOpen;

    public ji(boolean z) {
        this.keyboardOpen = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ji) && this.keyboardOpen == ((ji) obj).keyboardOpen;
    }

    public final int hashCode() {
        boolean z = this.keyboardOpen;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return t42.a(new StringBuilder("JsonUpdateKeyboardState(keyboardOpen="), this.keyboardOpen, ')');
    }
}
