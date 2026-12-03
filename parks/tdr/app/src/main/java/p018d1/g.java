package p018d1;

import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.b;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: ProjectionRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f16805j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f16806k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f16807l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f16808m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f16809n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f16812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f16813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16818i;

    /* JADX INFO: compiled from: ProjectionRenderer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f16820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f16821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f16822d;

        public a(e.b bVar) {
            this.f16819a = bVar.a();
            this.f16820b = GlUtil.e(bVar.f16803c);
            this.f16821c = GlUtil.e(bVar.f16804d);
            int i5 = bVar.f16802b;
            if (i5 == 1) {
                this.f16822d = 5;
            } else if (i5 != 2) {
                this.f16822d = 4;
            } else {
                this.f16822d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.a aVar = eVar.f16796a;
        e.a aVar2 = eVar.f16797b;
        return aVar.b() == 1 && aVar.a(0).f16801a == 0 && aVar2.b() == 1 && aVar2.a(0).f16801a == 0;
    }

    public void a(int i5, float[] fArr, boolean z4) {
        float[] fArr2;
        a aVar = z4 ? this.f16812c : this.f16811b;
        if (aVar == null) {
            return;
        }
        int i6 = this.f16810a;
        if (i6 == 1) {
            fArr2 = z4 ? f16807l : f16806k;
        } else if (i6 == 2) {
            fArr2 = z4 ? f16809n : f16808m;
        } else {
            fArr2 = f16805j;
        }
        GLES20.glUniformMatrix3fv(this.f16815f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f16814e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i5);
        GLES20.glUniform1i(this.f16818i, 0);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e5) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e5);
        }
        GLES20.glVertexAttribPointer(this.f16816g, 3, 5126, false, 12, (Buffer) aVar.f16820b);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e6) {
            Log.e("ProjectionRenderer", "Failed to load position data", e6);
        }
        GLES20.glVertexAttribPointer(this.f16817h, 2, 5126, false, 8, (Buffer) aVar.f16821c);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e7) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e7);
        }
        GLES20.glDrawArrays(aVar.f16822d, 0, aVar.f16819a);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e8) {
            Log.e("ProjectionRenderer", "Failed to render", e8);
        }
    }

    public void b() {
        try {
            b bVar = new b("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f16813d = bVar;
            this.f16814e = bVar.j("uMvpMatrix");
            this.f16815f = this.f16813d.j("uTexMatrix");
            this.f16816g = this.f16813d.e("aPosition");
            this.f16817h = this.f16813d.e("aTexCoords");
            this.f16818i = this.f16813d.j("uTexture");
        } catch (GlUtil.GlException e5) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e5);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f16810a = eVar.f16798c;
            a aVar = new a(eVar.f16796a.a(0));
            this.f16811b = aVar;
            if (!eVar.f16799d) {
                aVar = new a(eVar.f16797b.a(0));
            }
            this.f16812c = aVar;
        }
    }
}
