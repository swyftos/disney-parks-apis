package p029c1;

import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.b;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: ProjectionRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f23017j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f23018k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f23019l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f23020m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f23021n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f23023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f23024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f23025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23030i;

    /* JADX INFO: compiled from: ProjectionRenderer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f23032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f23033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f23034d;

        public a(e.b bVar) {
            this.f23031a = bVar.a();
            this.f23032b = GlUtil.e(bVar.f23015c);
            this.f23033c = GlUtil.e(bVar.f23016d);
            int i10 = bVar.f23014b;
            if (i10 == 1) {
                this.f23034d = 5;
            } else if (i10 != 2) {
                this.f23034d = 4;
            } else {
                this.f23034d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.a aVar = eVar.f23008a;
        e.a aVar2 = eVar.f23009b;
        return aVar.b() == 1 && aVar.a(0).f23013a == 0 && aVar2.b() == 1 && aVar2.a(0).f23013a == 0;
    }

    public void a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f23024c : this.f23023b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f23022a;
        if (i11 == 1) {
            fArr2 = z10 ? f23019l : f23018k;
        } else if (i11 == 2) {
            fArr2 = z10 ? f23021n : f23020m;
        } else {
            fArr2 = f23017j;
        }
        GLES20.glUniformMatrix3fv(this.f23027f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f23026e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f23030i, 0);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f23028g, 3, 5126, false, 12, (Buffer) aVar.f23032b);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f23029h, 2, 5126, false, 8, (Buffer) aVar.f23033c);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f23034d, 0, aVar.f23031a);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void b() {
        try {
            b bVar = new b("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f23025d = bVar;
            this.f23026e = bVar.j("uMvpMatrix");
            this.f23027f = this.f23025d.j("uTexMatrix");
            this.f23028g = this.f23025d.e("aPosition");
            this.f23029h = this.f23025d.e("aTexCoords");
            this.f23030i = this.f23025d.j("uTexture");
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f23022a = eVar.f23010c;
            a aVar = new a(eVar.f23008a.a(0));
            this.f23023b = aVar;
            if (!eVar.f23011d) {
                aVar = new a(eVar.f23009b.a(0));
            }
            this.f23024c = aVar;
        }
    }
}
