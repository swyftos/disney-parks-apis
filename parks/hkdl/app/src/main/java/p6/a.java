package p6;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import androidx.media3.exoplayer.i2;
import com.google.common.base.p;
import e6.f;
import e6.g;
import e6.h;
import java.io.IOException;
import java.nio.ByteBuffer;
import x5.v;
import x5.w;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends h<f, d, c> implements p6.b {
    private final Context o;
    private final int p;

    /* JADX INFO: renamed from: p6.a$a, reason: collision with other inner class name */
    class C0230a extends d {
        C0230a() {
        }

        public void r() {
            a.this.t(this);
        }
    }

    public static final class b implements p6.b.a {
        private final Context a;
        private int b = -1;

        public b(Context context) {
            this.a = (Context) p.s(context);
        }

        @Override // p6.b.a
        public int a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str == null || !v.q(str)) {
                return i2.H(0);
            }
            return t0.H0(aVar.o) ? i2.H(4) : i2.H(1);
        }

        @Override // p6.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this.a, this.b, null);
        }
    }

    /* synthetic */ a(Context context, int i, C0230a c0230a) {
        this(context, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c l(f fVar, d dVar, boolean z) {
        ByteBuffer byteBuffer = (ByteBuffer) p.s(fVar.d);
        p.y(byteBuffer.hasArray());
        p.d(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.p;
            if (iMax == -1) {
                Context context = this.o;
                if (context != null) {
                    Point pointW = t0.W(context);
                    int i = pointW.x;
                    int i2 = pointW.y;
                    androidx.media3.common.a aVar = fVar.b;
                    if (aVar != null) {
                        int i3 = aVar.N;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = aVar.O;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            dVar.e = c6.c.a(byteBuffer.array(), byteBuffer.remaining(), (BitmapFactory.Options) null, iMax);
            ((g) dVar).b = fVar.f;
            return null;
        } catch (w e) {
            return new c("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new c(e2);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [p6.c] */
    @Override // p6.b
    public /* bridge */ /* synthetic */ d a() {
        return (d) super.o();
    }

    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    protected f i() {
        return new f(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public d j() {
        return new C0230a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public c k(Throwable th2) {
        return new c("Unexpected decode error", th2);
    }

    private a(Context context, int i) {
        super(new f[1], new d[1]);
        this.o = context;
        this.p = i;
    }
}
