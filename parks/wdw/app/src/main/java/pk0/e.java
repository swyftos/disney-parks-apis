package pk0;

import a0.e0;
import a0.l;
import androidx.compose.animation.f;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.bouncycastle.asn1.x509.DisplayText;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000eJ!\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lpk0/e;", "", "<init>", "()V", "", "duration", "Landroidx/compose/animation/h;", "c", "(I)Landroidx/compose/animation/h;", "Landroidx/compose/animation/j;", "e", "(I)Landroidx/compose/animation/j;", "delayMillis", "i", "(II)Landroidx/compose/animation/h;", "k", "(II)Landroidx/compose/animation/j;", "delay", "g", "m", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(int i) {
        return i;
    }

    public static /* synthetic */ h h(e eVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = PipesIterator.DEFAULT_QUEUE_SIZE;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return eVar.g(i, i2);
    }

    public static /* synthetic */ h j(e eVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = DisplayText.DISPLAY_TEXT_MAXIMUM_SIZE;
        }
        if ((i3 & 2) != 0) {
            i2 = i / 2;
        }
        return eVar.i(i, i2);
    }

    public static /* synthetic */ j l(e eVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 100;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return eVar.k(i, i2);
    }

    public static /* synthetic */ j n(e eVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 2000;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return eVar.m(i, i2);
    }

    @NotNull
    public final h c(int duration) {
        return f.A(l.l(duration, 0, (e0) null, 6, (Object) null), new Function1() { // from class: pk0.c
            public final Object invoke(Object obj) {
                return Integer.valueOf(e.d(((Integer) obj).intValue()));
            }
        });
    }

    @NotNull
    public final j e(int duration) {
        return f.F(l.l(duration, 0, (e0) null, 6, (Object) null), new Function1() { // from class: pk0.d
            public final Object invoke(Object obj) {
                return Integer.valueOf(e.f(((Integer) obj).intValue()));
            }
        });
    }

    @NotNull
    public final h g(int duration, int delay) {
        int i = (int) (((double) delay) * 0.5d);
        return f.m(l.l(duration, i, (e0) null, 4, (Object) null), b2.e.a.l(), false, (Function1) null, 12, (Object) null).c(f.o(l.l(duration, i, (e0) null, 4, (Object) null), 0.0f, 2, (Object) null));
    }

    @NotNull
    public final h i(int duration, int delayMillis) {
        return f.o(l.l(duration, delayMillis, (e0) null, 4, (Object) null), 0.0f, 2, (Object) null);
    }

    @NotNull
    public final j k(int duration, int delayMillis) {
        return f.q(l.l(duration, delayMillis, (e0) null, 4, (Object) null), 0.0f, 2, (Object) null);
    }

    @NotNull
    public final j m(int duration, int delay) {
        return f.y(l.l(duration, delay, (e0) null, 4, (Object) null), b2.e.a.l(), false, (Function1) null, 12, (Object) null).c(f.q(l.l(duration, delay, (e0) null, 4, (Object) null), 0.0f, 2, (Object) null));
    }
}
