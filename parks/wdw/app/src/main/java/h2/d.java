package h2;

import android.graphics.Canvas;
import androidx.compose.ui.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.v;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ti.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0016R\u0016\u0010%\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u0004\u0018\u00010&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00000*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010-¨\u00065"}, d2 = {"Lfi/d;", "Lti/b;", "Landroid/graphics/Canvas;", "canvas", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Landroid/graphics/Canvas;)Z", "Lh2/g;", "getBounds", "()Lh2/g;", "bounds", "i", "innerBounds", "o", "outerBounds", ResidentOffersDataFactory.EMPTY_STRING, "h", "()F", "posZ", "m", "viewAlpha", "isVisible", "()Z", "Lg3/v;", "g", "()Lg3/v;", "semanticsNode", "Lx2/v;", "n", "()Lx2/v;", "layoutInfo", "k", "isClickable", "f", "isExcludedFromGesture", "a", "()Ljava/lang/Boolean;", "isMasked", ResidentOffersDataFactory.EMPTY_STRING, "b", "()Ljava/lang/Integer;", "bgColor", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/compose/ui/e$c;", "e", "()Ljava/util/List;", "modifierNodes", "Loi/e;", "j", "()Loi/e;", "modifiersSummary", "getChildren", "children", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface d extends b {
    @Nullable
    Boolean a();

    @Nullable
    Integer b();

    @NotNull
    List<e.c> e();

    boolean f();

    @Nullable
    v g();

    @NotNull
    g getBounds();

    @Override // ti.b
    @NotNull
    List<d> getChildren();

    float h();

    @NotNull
    g i();

    boolean isVisible();

    @NotNull
    z2.e j();

    boolean k();

    boolean l(Canvas canvas);

    float m();

    @NotNull
    x2.v n();

    @NotNull
    g o();
}
