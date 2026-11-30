package t6;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.exoplayer.i2;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.s;
import e6.v;
import e6.w;
import h6.q0;
import java.io.IOException;
import java.nio.ByteBuffer;
import k6.f;
import k6.h;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends h<f, d, c> implements t6.b {
    private final Context o;
    private final int p;

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    class C0308a extends d {
        C0308a() {
        }

        @Override // k6.g
        public void l() {
            a.this.p(this);
        }
    }

    public static final class b implements t6.b.a {
        private final Context a;
        private int b = -1;

        public b(Context context) {
            this.a = (Context) s.s(context);
        }

        @Override // t6.b.a
        public int a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str == null || !v.q(str)) {
                return i2.create(0);
            }
            return q0.H0(aVar.o) ? i2.create(4) : i2.create(1);
        }

        @Override // t6.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this.a, this.b, null);
        }
    }

    /* synthetic */ a(Context context, int i, C0308a c0308a) {
        this(context, i);
    }

    @Override // k6.h, k6.d
    public /* bridge */ /* synthetic */ d dequeueOutputBuffer() throws c {
        return (d) super.dequeueOutputBuffer();
    }

    @Override // k6.h
    protected f e() {
        return new f(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public d f() {
        return new C0308a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public c g(Throwable th2) {
        return new c("Unexpected decode error", th2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public c h(f fVar, d dVar, boolean z) {
        ByteBuffer byteBuffer = (ByteBuffer) s.s(fVar.d);
        s.y(byteBuffer.hasArray());
        s.d(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.p;
            if (iMax == -1) {
                Context context = this.o;
                if (context != null) {
                    Point pointW = q0.W(context);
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
                    iMax = RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                }
            }
            dVar.e = j6.c.a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            dVar.b = fVar.f;
            return null;
        } catch (w e) {
            return new c("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new c(e2);
        }
    }

    private a(Context context, int i) {
        super(new f[1], new d[1]);
        this.o = context;
        this.p = i;
    }
}
