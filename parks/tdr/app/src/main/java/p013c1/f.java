package p013c1;

import N0.C0574a;
import Q0.g;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.b;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: VideoDecoderGLSurfaceView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends GLSurfaceView implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f13637b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13638a;

    /* JADX INFO: compiled from: VideoDecoderGLSurfaceView.java */
    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final float[] f13639k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f13640l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final float[] f13641m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String[] f13642n = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final FloatBuffer f13643o = GlUtil.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f13644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f13645b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f13646c = new int[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f13647d = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f13648e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicReference<g> f13649f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final FloatBuffer[] f13650g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private b f13651h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13652i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g f13653j;

        public a(GLSurfaceView gLSurfaceView) {
            this.f13644a = gLSurfaceView;
            for (int i5 = 0; i5 < 3; i5++) {
                int[] iArr = this.f13647d;
                this.f13648e[i5] = -1;
                iArr[i5] = -1;
            }
        }

        @RequiresNonNull({"program"})
        private void b() {
            try {
                GLES20.glGenTextures(3, this.f13645b, 0);
                for (int i5 = 0; i5 < 3; i5++) {
                    GLES20.glUniform1i(this.f13651h.j(f13642n[i5]), i5);
                    GLES20.glActiveTexture(33984 + i5);
                    GlUtil.a(3553, this.f13645b[i5], 9729);
                }
                GlUtil.b();
            } catch (GlUtil.GlException e5) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e5);
            }
        }

        public void a(g gVar) {
            g andSet = this.f13649f.getAndSet(gVar);
            if (andSet != null) {
                andSet.s();
            }
            this.f13644a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            g andSet = this.f13649f.getAndSet(null);
            if (andSet == null && this.f13653j == null) {
                return;
            }
            if (andSet != null) {
                g gVar = this.f13653j;
                if (gVar != null) {
                    gVar.s();
                }
                this.f13653j = andSet;
            }
            g gVar2 = (g) C0574a.e(this.f13653j);
            float[] fArr = f13640l;
            int i5 = gVar2.f3764i;
            if (i5 == 1) {
                fArr = f13639k;
            } else if (i5 == 3) {
                fArr = f13641m;
            }
            GLES20.glUniformMatrix3fv(this.f13652i, 1, false, fArr, 0);
            int[] iArr = (int[]) C0574a.e(gVar2.f3763h);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) C0574a.e(gVar2.f3762g);
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = gVar2.f3761f;
                if (i6 != 0) {
                    i7 = (i7 + 1) / 2;
                }
                int i8 = i7;
                GLES20.glActiveTexture(33984 + i6);
                GLES20.glBindTexture(3553, this.f13645b[i6]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i6], i8, 0, 6409, 5121, byteBufferArr[i6]);
            }
            int i9 = gVar2.f3760e;
            int i10 = (i9 + 1) / 2;
            int[] iArr2 = {i9, i10, i10};
            for (int i11 = 0; i11 < 3; i11++) {
                if (this.f13647d[i11] != iArr2[i11] || this.f13648e[i11] != iArr[i11]) {
                    C0574a.g(iArr[i11] != 0);
                    float f5 = iArr2[i11] / iArr[i11];
                    this.f13650g[i11] = GlUtil.e(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f5, 0.0f, f5, 1.0f});
                    GLES20.glVertexAttribPointer(this.f13646c[i11], 2, 5126, false, 0, (Buffer) this.f13650g[i11]);
                    this.f13647d[i11] = iArr2[i11];
                    this.f13648e[i11] = iArr[i11];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e5) {
                Log.e("VideoDecoderGLSV", "Failed to draw a frame", e5);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i5, int i6) {
            GLES20.glViewport(0, 0, i5, i6);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                b bVar = new b("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f13651h = bVar;
                GLES20.glVertexAttribPointer(bVar.e("in_pos"), 2, 5126, false, 0, (Buffer) f13643o);
                this.f13646c[0] = this.f13651h.e("in_tc_y");
                this.f13646c[1] = this.f13651h.e("in_tc_u");
                this.f13646c[2] = this.f13651h.e("in_tc_v");
                this.f13652i = this.f13651h.j("mColorConversion");
                GlUtil.b();
                b();
                GlUtil.b();
            } catch (GlUtil.GlException e5) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e5);
            }
        }
    }

    public f(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(g gVar) {
        this.f13638a.a(gVar);
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f13638a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public g getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
