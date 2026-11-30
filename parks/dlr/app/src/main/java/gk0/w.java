package gk0;

import android.annotation.SuppressLint;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.LensFacingCameraFilter;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lgk0/w;", "Landroidx/camera/core/impl/LensFacingCameraFilter;", Utils.Str.EMPTY_STRING, "lensFacing", "<init>", "(I)V", Utils.Str.EMPTY_STRING, "Landroidx/camera/core/CameraInfo;", "cameraInfos", "filter", "(Ljava/util/List;)Ljava/util/List;", "camera-kit-support-camerax_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SuppressLint({"RestrictedApi"})
final class w extends LensFacingCameraFilter {
    public w(int i) {
        super(i);
    }

    @NotNull
    public List<CameraInfo> filter(@NotNull List<? extends CameraInfo> cameraInfos) {
        Intrinsics.checkNotNullParameter(cameraInfos, "cameraInfos");
        List<CameraInfo> listFilter = super.filter(cameraInfos);
        Intrinsics.checkNotNullExpressionValue(listFilter, "super.filter(cameraInfos)");
        return listFilter.isEmpty() ? cameraInfos : listFilter;
    }
}
