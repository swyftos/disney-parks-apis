package h1;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lh1/s;", "", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface s {
    static /* synthetic */ void b(s sVar, float f6, float f7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if ((i6 & 2) != 0) {
            f7 = 0.0f;
        }
        sVar.a(f6, f7);
    }

    void a(float newOffset, float lastKnownVelocity);
}
