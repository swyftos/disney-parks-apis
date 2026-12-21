package p016b1;

import M0.C1466a;
import P0.g;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends GLSurfaceView implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f22520b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f22521a;

    /* JADX INFO: compiled from: VideoDecoderGLSurfaceView.java */
    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final float[] f22522k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f22523l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final float[] f22524m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String[] f22525n = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final FloatBuffer f22526o = GlUtil.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f22527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f22528b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f22529c = new int[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f22530d = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f22531e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicReference<g> f22532f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final FloatBuffer[] f22533g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private b f22534h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22535i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g f22536j;

        public a(GLSurfaceView gLSurfaceView) {
            this.f22527a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f22530d;
                this.f22531e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        @RequiresNonNull({"program"})
        private void b() {
            try {
                GLES20.glGenTextures(3, this.f22528b, 0);
                for (int i10 = 0; i10 < 3; i10++) {
                    GLES20.glUniform1i(this.f22534h.j(f22525n[i10]), i10);
                    GLES20.glActiveTexture(33984 + i10);
                    GlUtil.a(3553, this.f22528b[i10], 9729);
                }
                GlUtil.b();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
            }
        }

        public void a(g gVar) {
            g andSet = this.f22532f.getAndSet(gVar);
            if (andSet != null) {
                andSet.s();
            }
            this.f22527a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            g andSet = this.f22532f.getAndSet(null);
            if (andSet == null && this.f22536j == null) {
                return;
            }
            if (andSet != null) {
                g gVar = this.f22536j;
                if (gVar != null) {
                    gVar.s();
                }
                this.f22536j = andSet;
            }
            g gVar2 = (g) C1466a.e(this.f22536j);
            float[] fArr = f22523l;
            int i10 = gVar2.f9703i;
            if (i10 == 1) {
                fArr = f22522k;
            } else if (i10 == 3) {
                fArr = f22524m;
            }
            GLES20.glUniformMatrix3fv(this.f22535i, 1, false, fArr, 0);
            int[] iArr = (int[]) C1466a.e(gVar2.f9702h);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) C1466a.e(gVar2.f9701g);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = gVar2.f9700f;
                if (i11 != 0) {
                    i12 = (i12 + 1) / 2;
                }
                int i13 = i12;
                GLES20.glActiveTexture(33984 + i11);
                GLES20.glBindTexture(3553, this.f22528b[i11]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i11], i13, 0, 6409, 5121, byteBufferArr[i11]);
            }
            int i14 = gVar2.f9699e;
            int i15 = (i14 + 1) / 2;
            int[] iArr2 = {i14, i15, i15};
            for (int i16 = 0; i16 < 3; i16++) {
                if (this.f22530d[i16] != iArr2[i16] || this.f22531e[i16] != iArr[i16]) {
                    C1466a.g(iArr[i16] != 0);
                    float f10 = iArr2[i16] / iArr[i16];
                    this.f22533g[i16] = GlUtil.e(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f10, 0.0f, f10, 1.0f});
                    GLES20.glVertexAttribPointer(this.f22529c[i16], 2, 5126, false, 0, (Buffer) this.f22533g[i16]);
                    this.f22530d[i16] = iArr2[i16];
                    this.f22531e[i16] = iArr[i16];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to draw a frame", e10);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                b bVar = new b("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f22534h = bVar;
                GLES20.glVertexAttribPointer(bVar.e("in_pos"), 2, 5126, false, 0, (Buffer) f22526o);
                this.f22529c[0] = this.f22534h.e("in_tc_y");
                this.f22529c[1] = this.f22534h.e("in_tc_u");
                this.f22529c[2] = this.f22534h.e("in_tc_v");
                this.f22535i = this.f22534h.j("mColorConversion");
                GlUtil.b();
                b();
                GlUtil.b();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e10);
            }
        }
    }

    public f(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(g gVar) {
        this.f22521a.a(gVar);
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f22521a = aVar;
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
