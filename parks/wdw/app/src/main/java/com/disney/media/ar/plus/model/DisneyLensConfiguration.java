package com.disney.media.ar.plus.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yk.a;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 22\u00020\u0001:\u0001\u0014Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b!\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010\u0018R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\"\u0010 \"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010,R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b-\u0010 R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "enableCameraFlipGesture", "enableCarousel", C4Constants.LogDomain.DEFAULT, "Lcom/disney/media/ar/plus/model/DisneyLens;", "carouselLens", C4Constants.LogDomain.DEFAULT, "maxNumberOfLens", "cameraFacingFront", "flashMode", "startActionManager", "Lyk/a;", "lensesGroupId", "Lyk/b;", "photoPassARParkApp", "<init>", "(ZZLjava/util/List;IZIZLyk/a;Lyk/b;)V", C4Constants.LogDomain.DEFAULT, "a", "()V", "b", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Z", "e", "()Z", "f", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "I", "i", "setCameraFacingFront", "(Z)V", "g", "setFlashMode", "(I)V", "getStartActionManager", "h", "Lyk/a;", "()Lyk/a;", "Lyk/b;", "j", "()Lyk/b;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DisneyLensConfiguration implements Parcelable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean enableCameraFlipGesture;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean enableCarousel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<DisneyLens> carouselLens;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int maxNumberOfLens;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean cameraFacingFront;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int flashMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean startActionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final a lensesGroupId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final yk.b photoPassARParkApp;

    @NotNull
    public static final Parcelable.Creator<DisneyLensConfiguration> CREATOR = new b();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements Parcelable.Creator<DisneyLensConfiguration> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisneyLensConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(DisneyLens.CREATOR.createFromParcel(parcel));
            }
            return new DisneyLensConfiguration(z, z2, arrayList, parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, a.valueOf(parcel.readString()), yk.b.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DisneyLensConfiguration[] newArray(int i) {
            return new DisneyLensConfiguration[i];
        }
    }

    public DisneyLensConfiguration() {
        this(false, false, null, 0, false, 0, false, null, null, 511, null);
    }

    public final void a() {
        this.cameraFacingFront = !this.cameraFacingFront;
    }

    public final void b() {
        this.flashMode = this.flashMode == 2 ? 1 : 2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCameraFacingFront() {
        return this.cameraFacingFront;
    }

    @NotNull
    public final List<DisneyLens> d() {
        return this.carouselLens;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getEnableCameraFlipGesture() {
        return this.enableCameraFlipGesture;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getEnableCarousel() {
        return this.enableCarousel;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getFlashMode() {
        return this.flashMode;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final a getLensesGroupId() {
        return this.lensesGroupId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getMaxNumberOfLens() {
        return this.maxNumberOfLens;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final yk.b getPhotoPassARParkApp() {
        return this.photoPassARParkApp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enableCameraFlipGesture ? 1 : 0);
        dest.writeInt(this.enableCarousel ? 1 : 0);
        List<DisneyLens> list = this.carouselLens;
        dest.writeInt(list.size());
        Iterator<DisneyLens> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.maxNumberOfLens);
        dest.writeInt(this.cameraFacingFront ? 1 : 0);
        dest.writeInt(this.flashMode);
        dest.writeInt(this.startActionManager ? 1 : 0);
        dest.writeString(this.lensesGroupId.name());
        dest.writeString(this.photoPassARParkApp.name());
    }

    public DisneyLensConfiguration(boolean z, boolean z2, @NotNull List<DisneyLens> list, int i, boolean z3, int i2, boolean z4, @NotNull a aVar, @NotNull yk.b bVar) {
        Intrinsics.checkNotNullParameter(list, "carouselLens");
        Intrinsics.checkNotNullParameter(aVar, "lensesGroupId");
        Intrinsics.checkNotNullParameter(bVar, "photoPassARParkApp");
        this.enableCameraFlipGesture = z;
        this.enableCarousel = z2;
        this.carouselLens = list;
        this.maxNumberOfLens = i;
        this.cameraFacingFront = z3;
        this.flashMode = i2;
        this.startActionManager = z4;
        this.lensesGroupId = aVar;
        this.photoPassARParkApp = bVar;
    }

    public /* synthetic */ DisneyLensConfiguration(boolean z, boolean z2, List list, int i, boolean z3, int i2, boolean z4, a aVar, yk.b bVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? 2 : i2, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? a.PROD_LENS_GROUP : aVar, (i3 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? yk.b.UNSUPPORTED : bVar);
    }
}
