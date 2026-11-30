package n1;

import android.graphics.drawable.Drawable;
import android.view.View;
import apptentive.com.android.feedback.Apptentive;
import cc.b;
import cc.d;
import cc.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;
import yb.SuccessResult;
import yb.j;
import yb.k;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\b\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lib/e$c;", "previous", "current", "Lx2/h;", "contentScale", "Lib/k;", "a", "(Lib/e$c;Lib/e$c;Lx2/h;)Lib/k;", "ib/g$a", "Lib/g$a;", "FakeTransitionTarget", "coil-compose-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.android.kt\ncoil3/compose/AsyncImagePainter_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class g {

    @NotNull
    private static final a a = new a();

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"ib/g$a", "Lcc/e;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Landroid/graphics/drawable/Drawable;", "a", "()Landroid/graphics/drawable/Drawable;", "drawable", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a implements e {
        a() {
        }

        @Override // cc.e
        public Drawable a() {
            return null;
        }

        @Override // cc.e
        public View getView() {
            throw new UnsupportedOperationException();
        }
    }

    @Nullable
    public static final k a(@NotNull e.c cVar, @NotNull e.c cVar2, @NotNull h hVar) {
        k result;
        if (!(cVar2 instanceof e.c.Success)) {
            if (cVar2 instanceof e.c.Error) {
                result = ((e.c.Error) cVar2).getResult();
            }
            return null;
        }
        result = ((e.c.Success) cVar2).getResult();
        d dVarA = j.p(result.getRequest()).a(a, result);
        if (dVarA instanceof b) {
            l2.d painter = cVar instanceof e.c.Loading ? cVar.getPainter() : null;
            l2.d painter2 = cVar2.getPainter();
            Duration.Companion companion = Duration.Companion;
            b bVar = (b) dVarA;
            return new k(painter, painter2, hVar, DurationKt.toDuration(bVar.getDurationMillis(), DurationUnit.MILLISECONDS), null, ((result instanceof SuccessResult) && ((SuccessResult) result).getIsPlaceholderCached()) ? false : true, bVar.getPreferExactIntrinsicSize(), 16, null);
        }
        return null;
    }
}
