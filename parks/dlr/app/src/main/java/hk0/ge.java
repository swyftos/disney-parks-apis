package hk0;

import android.view.Surface;
import com.snap.camerakit.ImageProcessor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ge extends ImageProcessor.c.a {
    public final Surface c;
    public final ImageProcessor.c.f d;
    public final int e;
    public final Function0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(Surface surface, ImageProcessor.c.f purpose, int i, Function0 frameTimestampProvider) {
        super(surface, purpose);
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(frameTimestampProvider, "frameTimestampProvider");
        this.c = surface;
        this.d = purpose;
        this.e = i;
        this.f = frameTimestampProvider;
    }

    public final ImageProcessor.c.d a() {
        t tVar = (t) qd.a.acquire();
        if (tVar == null) {
            tVar = new t();
        }
        tVar.a = ((Number) this.f.invoke()).longValue();
        return tVar;
    }

    public final Surface b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge)) {
            return false;
        }
        ge geVar = (ge) obj;
        return Intrinsics.areEqual(this.c, geVar.c) && this.d == geVar.d && this.e == geVar.e && Intrinsics.areEqual(this.f, geVar.f);
    }

    public final ImageProcessor.c.f getPurpose() {
        return this.d;
    }

    public final int getRotationDegrees() {
        return this.e;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((Integer.hashCode(this.e) + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Output.BackedBySurface(surface=" + this.c + ", purpose=" + this.d + ')';
    }
}
