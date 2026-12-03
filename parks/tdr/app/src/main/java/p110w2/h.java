package p110w2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p072o2.j;
import p087r2.n;
import p087r2.p;
import p097t2.d;
import p101u2.k;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends p110w2.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final RectF f21049A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Matrix f21050B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Paint f21051C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Paint f21052D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Map<d, List<p082q2.d>> f21053E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final S.h<String> f21054F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final n f21055G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final com.airbnb.lottie.a f21056H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final p072o2.d f21057I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p087r2.a<Integer, Integer> f21058J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private p087r2.a<Integer, Integer> f21059K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private p087r2.a<Integer, Integer> f21060L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private p087r2.a<Integer, Integer> f21061M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p087r2.a<Float, Float> f21062N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private p087r2.a<Float, Float> f21063O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p087r2.a<Float, Float> f21064P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p087r2.a<Float, Float> f21065Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p087r2.a<Float, Float> f21066R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p087r2.a<Float, Float> f21067S;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final StringBuilder f21068z;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i5) {
            super(i5);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i5) {
            super(i5);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21071a;

        static {
            int[] iArr = new int[t2.b.a.values().length];
            f21071a = iArr;
            try {
                iArr[t2.b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21071a[t2.b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21071a[t2.b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    h(com.airbnb.lottie.a aVar, d dVar) {
        p101u2.b bVar;
        p101u2.b bVar2;
        p101u2.a aVar2;
        p101u2.a aVar3;
        super(aVar, dVar);
        this.f21068z = new StringBuilder(2);
        this.f21049A = new RectF();
        this.f21050B = new Matrix();
        this.f21051C = new a(1);
        this.f21052D = new b(1);
        this.f21053E = new HashMap();
        this.f21054F = new S.h<>();
        this.f21056H = aVar;
        this.f21057I = dVar.a();
        n nVarA = dVar.q().a();
        this.f21055G = nVarA;
        nVarA.a(this);
        i(nVarA);
        k kVarR = dVar.r();
        if (kVarR != null && (aVar3 = kVarR.f20249a) != null) {
            p087r2.a<Integer, Integer> aVarA = aVar3.a();
            this.f21058J = aVarA;
            aVarA.a(this);
            i(this.f21058J);
        }
        if (kVarR != null && (aVar2 = kVarR.f20250b) != null) {
            p087r2.a<Integer, Integer> aVarA2 = aVar2.a();
            this.f21060L = aVarA2;
            aVarA2.a(this);
            i(this.f21060L);
        }
        if (kVarR != null && (bVar2 = kVarR.f20251c) != null) {
            p087r2.a<Float, Float> aVarA3 = bVar2.a();
            this.f21062N = aVarA3;
            aVarA3.a(this);
            i(this.f21062N);
        }
        if (kVarR == null || (bVar = kVarR.f20252d) == null) {
            return;
        }
        p087r2.a<Float, Float> aVarA4 = bVar.a();
        this.f21064P = aVarA4;
        aVarA4.a(this);
        i(this.f21064P);
    }

    private void K(t2.b.a aVar, Canvas canvas, float f5) {
        int i5 = c.f21071a[aVar.ordinal()];
        if (i5 == 2) {
            canvas.translate(-f5, 0.0f);
        } else {
            if (i5 != 3) {
                return;
            }
            canvas.translate((-f5) / 2.0f, 0.0f);
        }
    }

    private String L(String str, int i5) {
        int iCodePointAt = str.codePointAt(i5);
        int iCharCount = Character.charCount(iCodePointAt) + i5;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!X(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j5 = iCodePointAt;
        if (this.f21054F.e(j5)) {
            return this.f21054F.f(j5);
        }
        this.f21068z.setLength(0);
        while (i5 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i5);
            this.f21068z.appendCodePoint(iCodePointAt3);
            i5 += Character.charCount(iCodePointAt3);
        }
        String string = this.f21068z.toString();
        this.f21054F.l(j5, string);
        return string;
    }

    private void M(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void N(d dVar, Matrix matrix, float f5, p097t2.b bVar, Canvas canvas) {
        List<p082q2.d> listU = U(dVar);
        for (int i5 = 0; i5 < listU.size(); i5++) {
            Path path = listU.get(i5).getPath();
            path.computeBounds(this.f21049A, false);
            this.f21050B.set(matrix);
            this.f21050B.preTranslate(0.0f, (-bVar.f19863g) * A2.h.e());
            this.f21050B.preScale(f5, f5);
            path.transform(this.f21050B);
            if (bVar.f19867k) {
                Q(path, this.f21051C, canvas);
                Q(path, this.f21052D, canvas);
            } else {
                Q(path, this.f21052D, canvas);
                Q(path, this.f21051C, canvas);
            }
        }
    }

    private void O(String str, p097t2.b bVar, Canvas canvas) {
        if (bVar.f19867k) {
            M(str, this.f21051C, canvas);
            M(str, this.f21052D, canvas);
        } else {
            M(str, this.f21052D, canvas);
            M(str, this.f21051C, canvas);
        }
    }

    private void P(String str, p097t2.b bVar, Canvas canvas, float f5) {
        int length = 0;
        while (length < str.length()) {
            String strL = L(str, length);
            length += strL.length();
            O(strL, bVar, canvas);
            canvas.translate(this.f21051C.measureText(strL) + f5, 0.0f);
        }
    }

    private void Q(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void R(String str, p097t2.b bVar, Matrix matrix, p097t2.c cVar, Canvas canvas, float f5, float f6) {
        h hVar;
        p097t2.b bVar2;
        Matrix matrix2;
        Canvas canvas2;
        float f7;
        float fFloatValue;
        int i5 = 0;
        while (i5 < str.length()) {
            d dVarG = this.f21057I.c().g(d.c(str.charAt(i5), cVar.a(), cVar.c()));
            if (dVarG == null) {
                hVar = this;
                bVar2 = bVar;
                matrix2 = matrix;
                canvas2 = canvas;
                f7 = f6;
            } else {
                hVar = this;
                bVar2 = bVar;
                matrix2 = matrix;
                canvas2 = canvas;
                f7 = f6;
                hVar.N(dVarG, matrix2, f7, bVar2, canvas2);
                float fB = ((float) dVarG.b()) * f7 * A2.h.e() * f5;
                float f8 = bVar2.f19861e / 10.0f;
                p087r2.a<Float, Float> aVar = hVar.f21065Q;
                if (aVar != null) {
                    fFloatValue = aVar.h().floatValue();
                } else {
                    p087r2.a<Float, Float> aVar2 = hVar.f21064P;
                    if (aVar2 != null) {
                        fFloatValue = aVar2.h().floatValue();
                    }
                    canvas2.translate(fB + (f8 * f5), 0.0f);
                }
                f8 += fFloatValue;
                canvas2.translate(fB + (f8 * f5), 0.0f);
            }
            i5++;
            this = hVar;
            matrix = matrix2;
            f6 = f7;
            bVar = bVar2;
            canvas = canvas2;
        }
    }

    private void S(p097t2.b bVar, Matrix matrix, p097t2.c cVar, Canvas canvas) {
        float fFloatValue;
        p087r2.a<Float, Float> aVar = this.f21067S;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            p087r2.a<Float, Float> aVar2 = this.f21066R;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : bVar.f19859c;
        }
        float f5 = fFloatValue / 100.0f;
        float fG = A2.h.g(matrix);
        String str = bVar.f19857a;
        float fE = bVar.f19862f * A2.h.e();
        List<String> listW = W(str);
        int size = listW.size();
        for (int i5 = 0; i5 < size; i5++) {
            String str2 = listW.get(i5);
            float fV = V(str2, cVar, f5, fG);
            canvas.save();
            K(bVar.f19860d, canvas, fV);
            canvas.translate(0.0f, (i5 * fE) - (((size - 1) * fE) / 2.0f));
            R(str2, bVar, matrix, cVar, canvas, fG, f5);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a1 A[LOOP:0: B:20:0x009f->B:21:0x00a1, LOOP_END] */
    private void T(p097t2.b bVar, p097t2.c cVar, Matrix matrix, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float fE;
        List<String> listW;
        int size;
        int i5;
        A2.h.g(matrix);
        Typeface typefaceG = this.f21056H.G(cVar.a(), cVar.c());
        if (typefaceG == null) {
            return;
        }
        String str = bVar.f19857a;
        this.f21056H.F();
        this.f21051C.setTypeface(typefaceG);
        p087r2.a<Float, Float> aVar = this.f21067S;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            p087r2.a<Float, Float> aVar2 = this.f21066R;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : bVar.f19859c;
        }
        this.f21051C.setTextSize(A2.h.e() * fFloatValue);
        this.f21052D.setTypeface(this.f21051C.getTypeface());
        this.f21052D.setTextSize(this.f21051C.getTextSize());
        float fE2 = bVar.f19862f * A2.h.e();
        float f5 = bVar.f19861e / 10.0f;
        p087r2.a<Float, Float> aVar3 = this.f21065Q;
        if (aVar3 == null) {
            p087r2.a<Float, Float> aVar4 = this.f21064P;
            if (aVar4 != null) {
                fFloatValue2 = aVar4.h().floatValue();
            }
            fE = ((f5 * A2.h.e()) * fFloatValue) / 100.0f;
            listW = W(str);
            size = listW.size();
            for (i5 = 0; i5 < size; i5++) {
                String str2 = listW.get(i5);
                float fMeasureText = this.f21052D.measureText(str2) + ((str2.length() - 1) * fE);
                canvas.save();
                K(bVar.f19860d, canvas, fMeasureText);
                canvas.translate(0.0f, (i5 * fE2) - (((size - 1) * fE2) / 2.0f));
                P(str2, bVar, canvas, fE);
                canvas.restore();
            }
        }
        fFloatValue2 = aVar3.h().floatValue();
        f5 += fFloatValue2;
        fE = ((f5 * A2.h.e()) * fFloatValue) / 100.0f;
        listW = W(str);
        size = listW.size();
        while (i5 < size) {
            String str3 = listW.get(i5);
            float fMeasureText2 = this.f21052D.measureText(str3) + ((str3.length() - 1) * fE);
            canvas.save();
            K(bVar.f19860d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i5 * fE2) - (((size - 1) * fE2) / 2.0f));
            P(str3, bVar, canvas, fE);
            canvas.restore();
        }
    }

    private List<p082q2.d> U(d dVar) {
        if (this.f21053E.containsKey(dVar)) {
            return this.f21053E.get(dVar);
        }
        List<p106v2.n> listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new p082q2.d(this.f21056H, this, listA.get(i5)));
        }
        this.f21053E.put(dVar, arrayList);
        return arrayList;
    }

    private float V(String str, p097t2.c cVar, float f5, float f6) {
        float fB = 0.0f;
        for (int i5 = 0; i5 < str.length(); i5++) {
            d dVarG = this.f21057I.c().g(d.c(str.charAt(i5), cVar.a(), cVar.c()));
            if (dVarG != null) {
                fB = (float) (((double) fB) + (dVarG.b() * ((double) f5) * ((double) A2.h.e()) * ((double) f6)));
            }
        }
        return fB;
    }

    private List<String> W(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private boolean X(int i5) {
        return Character.getType(i5) == 16 || Character.getType(i5) == 27 || Character.getType(i5) == 6 || Character.getType(i5) == 28 || Character.getType(i5) == 19;
    }

    @Override // p110w2.a, p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19193a) {
            p087r2.a<Integer, Integer> aVar = this.f21059K;
            if (aVar != null) {
                C(aVar);
            }
            if (cVar == null) {
                this.f21059K = null;
                return;
            }
            p pVar = new p(cVar);
            this.f21059K = pVar;
            pVar.a(this);
            i(this.f21059K);
            return;
        }
        if (t5 == j.f19194b) {
            p087r2.a<Integer, Integer> aVar2 = this.f21061M;
            if (aVar2 != null) {
                C(aVar2);
            }
            if (cVar == null) {
                this.f21061M = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.f21061M = pVar2;
            pVar2.a(this);
            i(this.f21061M);
            return;
        }
        if (t5 == j.f19209q) {
            p087r2.a<Float, Float> aVar3 = this.f21063O;
            if (aVar3 != null) {
                C(aVar3);
            }
            if (cVar == null) {
                this.f21063O = null;
                return;
            }
            p pVar3 = new p(cVar);
            this.f21063O = pVar3;
            pVar3.a(this);
            i(this.f21063O);
            return;
        }
        if (t5 == j.f19210r) {
            p087r2.a<Float, Float> aVar4 = this.f21065Q;
            if (aVar4 != null) {
                C(aVar4);
            }
            if (cVar == null) {
                this.f21065Q = null;
                return;
            }
            p pVar4 = new p(cVar);
            this.f21065Q = pVar4;
            pVar4.a(this);
            i(this.f21065Q);
            return;
        }
        if (t5 == j.f19190D) {
            p087r2.a<Float, Float> aVar5 = this.f21067S;
            if (aVar5 != null) {
                C(aVar5);
            }
            if (cVar == null) {
                this.f21067S = null;
                return;
            }
            p pVar5 = new p(cVar);
            this.f21067S = pVar5;
            pVar5.a(this);
            i(this.f21067S);
        }
    }

    @Override // p110w2.a, p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        super.e(rectF, matrix, z4);
        rectF.set(0.0f, 0.0f, this.f21057I.b().width(), this.f21057I.b().height());
    }

    @Override // p110w2.a
    void t(Canvas canvas, Matrix matrix, int i5) {
        canvas.save();
        if (!this.f21056H.m0()) {
            canvas.concat(matrix);
        }
        p097t2.b bVarH = this.f21055G.h();
        p097t2.c cVar = this.f21057I.g().get(bVarH.f19858b);
        if (cVar == null) {
            canvas.restore();
            return;
        }
        p087r2.a<Integer, Integer> aVar = this.f21059K;
        if (aVar != null) {
            this.f21051C.setColor(aVar.h().intValue());
        } else {
            p087r2.a<Integer, Integer> aVar2 = this.f21058J;
            if (aVar2 != null) {
                this.f21051C.setColor(aVar2.h().intValue());
            } else {
                this.f21051C.setColor(bVarH.f19864h);
            }
        }
        p087r2.a<Integer, Integer> aVar3 = this.f21061M;
        if (aVar3 != null) {
            this.f21052D.setColor(aVar3.h().intValue());
        } else {
            p087r2.a<Integer, Integer> aVar4 = this.f21060L;
            if (aVar4 != null) {
                this.f21052D.setColor(aVar4.h().intValue());
            } else {
                this.f21052D.setColor(bVarH.f19865i);
            }
        }
        int iIntValue = ((this.f20988v.h() == null ? 100 : this.f20988v.h().h().intValue()) * 255) / 100;
        this.f21051C.setAlpha(iIntValue);
        this.f21052D.setAlpha(iIntValue);
        p087r2.a<Float, Float> aVar5 = this.f21063O;
        if (aVar5 != null) {
            this.f21052D.setStrokeWidth(aVar5.h().floatValue());
        } else {
            p087r2.a<Float, Float> aVar6 = this.f21062N;
            if (aVar6 != null) {
                this.f21052D.setStrokeWidth(aVar6.h().floatValue());
            } else {
                this.f21052D.setStrokeWidth(bVarH.f19866j * A2.h.e() * A2.h.g(matrix));
            }
        }
        if (this.f21056H.m0()) {
            S(bVarH, matrix, cVar, canvas);
        } else {
            T(bVarH, cVar, matrix, canvas);
        }
        canvas.restore();
    }
}
