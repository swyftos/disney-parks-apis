package gk0;

import android.graphics.Rect;
import android.util.Size;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gk0.x, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u001f"}, d2 = {"Lgk0/x;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "facingFront", "Landroid/util/Size;", "textureSize", "Landroid/graphics/Rect;", "textureCrop", Utils.Str.EMPTY_STRING, "rotationDegrees", "<init>", "(ZLandroid/util/Size;Landroid/graphics/Rect;I)V", Utils.Str.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Landroid/util/Size;", "d", "()Landroid/util/Size;", "c", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "I", "camera-kit-support-camerax_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class PreviewOutput {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean facingFront;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final Size textureSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final Rect textureCrop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int rotationDegrees;

    public PreviewOutput(boolean z, @NotNull Size textureSize, @Nullable Rect rect, int i) {
        Intrinsics.checkNotNullParameter(textureSize, "textureSize");
        this.facingFront = z;
        this.textureSize = textureSize;
        this.textureCrop = rect;
        this.rotationDegrees = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFacingFront() {
        return this.facingFront;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Rect getTextureCrop() {
        return this.textureCrop;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Size getTextureSize() {
        return this.textureSize;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewOutput)) {
            return false;
        }
        PreviewOutput previewOutput = (PreviewOutput) other;
        return this.facingFront == previewOutput.facingFront && Intrinsics.areEqual(this.textureSize, previewOutput.textureSize) && Intrinsics.areEqual(this.textureCrop, previewOutput.textureCrop) && this.rotationDegrees == previewOutput.rotationDegrees;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.facingFront;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + this.textureSize.hashCode()) * 31;
        Rect rect = this.textureCrop;
        return ((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + Integer.hashCode(this.rotationDegrees);
    }

    @NotNull
    public String toString() {
        return "PreviewOutput(facingFront=" + this.facingFront + ", textureSize=" + this.textureSize + ", textureCrop=" + this.textureCrop + ", rotationDegrees=" + this.rotationDegrees + ')';
    }
}
