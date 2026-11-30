package k1;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import rb.SuccessResult;
import rb.k;
import rb.l;
import u2.h;
import vb.b;
import vb.d;
import vb.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\b\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lbb/e$c;", "previous", "current", "Lu2/h;", "contentScale", "Lbb/k;", "a", "(Lbb/e$c;Lbb/e$c;Lu2/h;)Lbb/k;", "bb/g$a", "Lbb/g$a;", "FakeTransitionTarget", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.android.kt\ncoil3/compose/AsyncImagePainter_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class g {
    private static final a a = new a();

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"bb/g$a", "Lvb/e;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "drawable", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements e {
        a() {
        }

        @Override // vb.e
        public Drawable b() {
            return null;
        }

        @Override // vb.e
        public View getView() {
            throw new UnsupportedOperationException();
        }
    }

    public static final k a(e.c cVar, e.c cVar2, h hVar) {
        l result;
        if (!(cVar2 instanceof e.c.Success)) {
            if (cVar2 instanceof e.c.Error) {
                result = ((e.c.Error) cVar2).getResult();
            }
            return null;
        }
        result = ((e.c.Success) cVar2).getResult();
        d dVarA = k.s(result.getRequest()).a(a, result);
        if (dVarA instanceof b) {
            i2.d painter = cVar instanceof e.c.Loading ? cVar.getPainter() : null;
            i2.d painter2 = cVar2.getPainter();
            Duration.Companion companion = Duration.Companion;
            b bVar = (b) dVarA;
            return new k(painter, painter2, hVar, DurationKt.toDuration(bVar.getDurationMillis(), DurationUnit.MILLISECONDS), null, ((result instanceof SuccessResult) && ((SuccessResult) result).getIsPlaceholderCached()) ? false : true, bVar.getPreferExactIntrinsicSize(), 16, null);
        }
        return null;
    }
}
