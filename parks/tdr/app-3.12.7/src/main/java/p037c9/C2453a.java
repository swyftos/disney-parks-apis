package p037c9;

import M7.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.J1;
import p311xa.C5750w;
import p311xa.f1;

/* JADX INFO: renamed from: c9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassAvailableView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lc9/a;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LM7/a;", "value", "y", "LM7/a;", "getFacilityBase", "()LM7/a;", "setFacilityBase", "(LM7/a;)V", "facilityBase", "Lt7/J1;", "z", "Lt7/J1;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2453a extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private a facilityBase;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final J1 binding;

    public /* synthetic */ C2453a(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final a getFacilityBase() {
        return this.facilityBase;
    }

    public final void setFacilityBase(a aVar) {
        this.facilityBase = aVar;
        if (aVar != null) {
            this.binding.f52244w.K(aVar.Hh(), aVar.getParkType(), C5750w.i(aVar));
        }
        TextView name = this.binding.f52245x;
        C4448t.e(name, "name");
        f1.j(name, aVar != null ? aVar.getName() : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2453a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        J1 j1D = J1.D(LayoutInflater.from(context), this, true);
        C4448t.e(j1D, "inflate(...)");
        this.binding = j1D;
    }
}
