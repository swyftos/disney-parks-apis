package zk;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDSCALPController;
import com.disney.media.ar.plus.model.DisneyLens;
import com.snap.camerakit.lenses.LensesComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lzk/a;", C4Constants.LogDomain.DEFAULT, "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "lens", "Lcom/disney/media/ar/plus/model/DisneyLens;", "disneyLens", C4Constants.LogDomain.DEFAULT, OneIDSCALPController.USE_VERSION_DEFAULT, "<init>", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;Lcom/disney/media/ar/plus/model/DisneyLens;Z)V", "a", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "c", "()Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "b", "Lcom/disney/media/ar/plus/model/DisneyLens;", "()Lcom/disney/media/ar/plus/model/DisneyLens;", "Z", "()Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final LensesComponent.Lens lens;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final DisneyLens disneyLens;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean default;

    public a() {
        this(null, null, false, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDefault() {
        return this.default;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final DisneyLens getDisneyLens() {
        return this.disneyLens;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final LensesComponent.Lens getLens() {
        return this.lens;
    }

    public a(@Nullable LensesComponent.Lens lens, @Nullable DisneyLens disneyLens, boolean z) {
        this.lens = lens;
        this.disneyLens = disneyLens;
        this.default = z;
    }

    public /* synthetic */ a(LensesComponent.Lens lens, DisneyLens disneyLens, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : lens, (i & 2) != 0 ? null : disneyLens, (i & 4) != 0 ? false : z);
    }
}
