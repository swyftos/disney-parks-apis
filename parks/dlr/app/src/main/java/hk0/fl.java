package hk0;

import com.snap.camerakit.internal.n36;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fl implements fq0.a {
    public static final int a = Math.max(1, Integer.getInteger("rx3.buffer-size", n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER).intValue());

    public final void a(fq0.b bVar) {
        if (bVar instanceof fp) {
            try {
                b((fp) bVar);
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
        Objects.requireNonNull(bVar, "subscriber is null");
        try {
            b(new um(bVar));
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th2) {
            gd.a(th2);
            w.f(th2);
            NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException2.initCause(th2);
            throw nullPointerException2;
        }
    }

    public abstract void b(fq0.b bVar);
}
