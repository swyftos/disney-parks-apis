package com.disney.wdpro.photopasslib.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.SparseArray;
import com.disney.wdpro.photopasslib.download.DownloadMediaWorker;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.FaceDetector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J,\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\u0017\u001a\u00020\u0006R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/FaceDetectionHelper;", "", "<init>", "()V", "faceBottoms", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getFaceBottoms", "()Ljava/util/ArrayList;", "setFaceBottoms", "(Ljava/util/ArrayList;)V", "findFaceCenters", "", "Landroid/graphics/PointF;", "bitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "findTotalFaceCenter", "Lkotlin/Pair;", "getCroppedThumbnailWithFaces", "totalFaceCenter", "thumbnailHeightRatio", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FaceDetectionHelper {
    public static final float MIN_FACE_SIZE = 0.05f;

    @NotNull
    private ArrayList<Integer> faceBottoms = new ArrayList<>();
    public static final int $stable = 8;

    private final Collection<PointF> findFaceCenters(Bitmap bitmap, Context context) {
        FaceDetector faceDetectorBuild = new FaceDetector.Builder(context).setMinFaceSize(0.05f).setMode(1).setTrackingEnabled(false).build();
        Intrinsics.checkNotNullExpressionValue(faceDetectorBuild, "build(...)");
        if (!faceDetectorBuild.isOperational()) {
            List list = Collections.EMPTY_LIST;
            Intrinsics.checkNotNullExpressionValue(list, "emptyList(...)");
            return list;
        }
        SparseArray sparseArrayDetect = faceDetectorBuild.detect(new Frame.Builder().setBitmap(bitmap).build());
        Intrinsics.checkNotNullExpressionValue(sparseArrayDetect, "detect(...)");
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        int size = sparseArrayDetect.size();
        for (int i = 0; i < size; i++) {
            Object obj = sparseArrayDetect.get(sparseArrayDetect.keyAt(i));
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Face face = (Face) obj;
            arrayList.add(new PointF(face.getPosition().x + (face.getWidth() / 2.0f), face.getPosition().y + (face.getHeight() / 2.0f)));
            arrayList2.add(Integer.valueOf((int) (face.getPosition().y + face.getHeight())));
        }
        this.faceBottoms = arrayList2;
        faceDetectorBuild.release();
        return arrayList;
    }

    @NotNull
    public final Pair<PointF, Integer> findTotalFaceCenter(@NotNull Bitmap bitmap, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        Collection<PointF> collectionFindFaceCenters = findFaceCenters(bitmap, context);
        float f = 0.0f;
        if (collectionFindFaceCenters.isEmpty()) {
            return new Pair<>(new PointF(0.0f, 0.0f), 0);
        }
        float f2 = 0.0f;
        for (PointF pointF : collectionFindFaceCenters) {
            f += pointF.x;
            f2 += pointF.y;
        }
        PointF pointF2 = new PointF(f / collectionFindFaceCenters.size(), f2 / collectionFindFaceCenters.size());
        Integer num = (Integer) CollectionsKt.maxOrNull(this.faceBottoms);
        return new Pair<>(pointF2, Integer.valueOf(num != null ? num.intValue() : 0));
    }

    @NotNull
    public final Bitmap getCroppedThumbnailWithFaces(@NotNull Bitmap bitmap, @NotNull Pair<? extends PointF, Integer> totalFaceCenter, int thumbnailHeightRatio) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(totalFaceCenter, "totalFaceCenter");
        if (Intrinsics.areEqual(totalFaceCenter.getFirst(), DownloadMediaWorker.INSTANCE.getNOTIFICATION_ZERO_FACE_DETECTED())) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight());
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        PointF pointF = (PointF) totalFaceCenter.getFirst();
        if (pointF != null) {
            int i = ((int) pointF.y) / thumbnailHeightRatio;
            int height = bitmap.getHeight() / 2;
            if (height + i > bitmap.getHeight()) {
                height = bitmap.getHeight() / 4;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, i, bitmap.getWidth(), height);
            if (bitmapCreateBitmap2 != null) {
                return bitmapCreateBitmap2;
            }
        }
        return bitmap;
    }

    @NotNull
    public final ArrayList<Integer> getFaceBottoms() {
        return this.faceBottoms;
    }

    public final void setFaceBottoms(@NotNull ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.faceBottoms = arrayList;
    }
}
