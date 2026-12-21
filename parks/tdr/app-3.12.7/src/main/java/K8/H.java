package K8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.GlideException;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FacilitySmallIconView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001b\u0010!\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017¨\u0006\""}, d2 = {"LK8/H;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lj9/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "LL7/N;", "parkType", "noImageRes", "Lza/G;", "K", "(Ljava/lang/String;LL7/N;I)V", "Landroid/widget/ImageView;", "y", "Lza/k;", "getFrameView", "()Landroid/widget/ImageView;", "frameView", "z", "getBackgroundView", "backgroundView", "A", "getSymbolView", "symbolView", "B", "getIconView", "iconView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class H extends ConstraintLayout implements p128j9.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final p337za.k symbolView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final p337za.k iconView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k frameView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k backgroundView;

    /* JADX INFO: compiled from: FacilitySmallIconView.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J=\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"K8/H$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "resource", "", "model", "LN3/i;", "target", "Lw3/a;", "dataSource", "", "isFirstResource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements M3.h<Drawable> {
        a() {
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, N3.i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            H.this.getIconView().setVisibility(0);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, N3.i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            H.this.getIconView().setVisibility(8);
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final ImageView getBackgroundView() {
        return (ImageView) this.backgroundView.getValue();
    }

    private final ImageView getFrameView() {
        return (ImageView) this.frameView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIconView() {
        return (ImageView) this.iconView.getValue();
    }

    private final ImageView getSymbolView() {
        return (ImageView) this.symbolView.getValue();
    }

    public int I(L7.N n10) {
        return j9.f.a.a(this, n10);
    }

    public int J(L7.N n10) {
        return j9.f.a.b(this, n10);
    }

    public void K(String url, L7.N parkType, int noImageRes) {
        getFrameView().setImageResource(I(parkType));
        getBackgroundView().setImageResource(J(parkType));
        getSymbolView().setImageResource(noImageRes);
        p311xa.K.b(getIconView(), url, 0, new a(), false, 2, null);
    }

    public /* synthetic */ H(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.frameView = C4382l.e(this, R$id.image_frame);
        this.backgroundView = C4382l.e(this, R$id.image_background);
        this.symbolView = C4382l.e(this, R$id.image_symbol);
        this.iconView = C4382l.e(this, R$id.image_icon);
        View.inflate(context, R$layout.custom_facility_small_icon, this);
    }
}
