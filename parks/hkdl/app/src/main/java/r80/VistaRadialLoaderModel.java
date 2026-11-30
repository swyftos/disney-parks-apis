package r80;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r80.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001'B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b,\u0010+¨\u0006."}, d2 = {"Lr80/g;", "", "", "asset", "Lr80/i;", "textModel", "Lr80/h;", "size", "Lr80/f;", "labelPosition", "Lr80/d;", "animationType", "Lkotlin/Function0;", "", "onStart", "onStop", "<init>", "(Ljava/lang/String;Lr80/i;Lr80/h;Lr80/f;Lr80/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lr80/i;", "g", "()Lr80/i;", "Lr80/h;", "f", "()Lr80/h;", "Lr80/f;", "c", "()Lr80/f;", "Lr80/d;", "a", "()Lr80/d;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "e", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VistaRadialLoaderModel {
    public static final int $stable = 0;
    private final d animationType;
    private final String asset;
    private final f labelPosition;
    private final Function0<Unit> onStart;
    private final Function0<Unit> onStop;
    private final h size;
    private final VistaRadialLoaderTextModel textModel;

    public VistaRadialLoaderModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d getAnimationType() {
        return this.animationType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAsset() {
        return this.asset;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final f getLabelPosition() {
        return this.labelPosition;
    }

    public final Function0<Unit> d() {
        return this.onStart;
    }

    public final Function0<Unit> e() {
        return this.onStop;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VistaRadialLoaderModel)) {
            return false;
        }
        VistaRadialLoaderModel vistaRadialLoaderModel = (VistaRadialLoaderModel) other;
        return Intrinsics.areEqual(this.asset, vistaRadialLoaderModel.asset) && Intrinsics.areEqual(this.textModel, vistaRadialLoaderModel.textModel) && this.size == vistaRadialLoaderModel.size && this.labelPosition == vistaRadialLoaderModel.labelPosition && this.animationType == vistaRadialLoaderModel.animationType && Intrinsics.areEqual(this.onStart, vistaRadialLoaderModel.onStart) && Intrinsics.areEqual(this.onStop, vistaRadialLoaderModel.onStop);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final h getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final VistaRadialLoaderTextModel getTextModel() {
        return this.textModel;
    }

    public int hashCode() {
        int iHashCode = this.asset.hashCode() * 31;
        VistaRadialLoaderTextModel vistaRadialLoaderTextModel = this.textModel;
        int iHashCode2 = (((((((iHashCode + (vistaRadialLoaderTextModel == null ? 0 : vistaRadialLoaderTextModel.hashCode())) * 31) + this.size.hashCode()) * 31) + this.labelPosition.hashCode()) * 31) + this.animationType.hashCode()) * 31;
        Function0<Unit> function0 = this.onStart;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function1 = this.onStop;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "VistaRadialLoaderModel(asset=" + this.asset + ", textModel=" + this.textModel + ", size=" + this.size + ", labelPosition=" + this.labelPosition + ", animationType=" + this.animationType + ", onStart=" + this.onStart + ", onStop=" + this.onStop + ")";
    }

    public VistaRadialLoaderModel(String str, VistaRadialLoaderTextModel vistaRadialLoaderTextModel, h hVar, f fVar, d dVar, Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "asset");
        Intrinsics.checkNotNullParameter(hVar, "size");
        Intrinsics.checkNotNullParameter(fVar, "labelPosition");
        Intrinsics.checkNotNullParameter(dVar, "animationType");
        this.asset = str;
        this.textModel = vistaRadialLoaderTextModel;
        this.size = hVar;
        this.labelPosition = fVar;
        this.animationType = dVar;
        this.onStart = function0;
        this.onStop = function1;
    }

    public /* synthetic */ VistaRadialLoaderModel(String str, VistaRadialLoaderTextModel vistaRadialLoaderTextModel, h hVar, f fVar, d dVar, Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "genie_loader.json" : str, (i & 2) != 0 ? null : vistaRadialLoaderTextModel, (i & 4) != 0 ? h.LARGE : hVar, (i & 8) != 0 ? f.STACKED : fVar, (i & 16) != 0 ? d.LOTTIE : dVar, (i & 32) != 0 ? null : function0, (i & 64) != 0 ? null : function1);
    }
}
