package p277v2;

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
import p173n2.j;
import p212q2.n;
import p212q2.p;
import p238s2.d;
import p251t2.k;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends p277v2.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final RectF f57279A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Matrix f57280B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Paint f57281C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Paint f57282D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Map<d, List<p199p2.d>> f57283E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final S.h<String> f57284F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final n f57285G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final com.airbnb.lottie.a f57286H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final p173n2.d f57287I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p212q2.a<Integer, Integer> f57288J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private p212q2.a<Integer, Integer> f57289K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private p212q2.a<Integer, Integer> f57290L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private p212q2.a<Integer, Integer> f57291M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p212q2.a<Float, Float> f57292N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private p212q2.a<Float, Float> f57293O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p212q2.a<Float, Float> f57294P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p212q2.a<Float, Float> f57295Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p212q2.a<Float, Float> f57296R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p212q2.a<Float, Float> f57297S;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final StringBuilder f57298z;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57301a;

        static {
            int[] iArr = new int[s2.b.a.values().length];
            f57301a = iArr;
            try {
                iArr[s2.b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57301a[s2.b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57301a[s2.b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    h(com.airbnb.lottie.a aVar, d dVar) {
        p251t2.b bVar;
        p251t2.b bVar2;
        p251t2.a aVar2;
        p251t2.a aVar3;
        super(aVar, dVar);
        this.f57298z = new StringBuilder(2);
        this.f57279A = new RectF();
        this.f57280B = new Matrix();
        this.f57281C = new a(1);
        this.f57282D = new b(1);
        this.f57283E = new HashMap();
        this.f57284F = new S.h<>();
        this.f57286H = aVar;
        this.f57287I = dVar.a();
        n nVarA = dVar.q().a();
        this.f57285G = nVarA;
        nVarA.a(this);
        i(nVarA);
        k kVarR = dVar.r();
        if (kVarR != null && (aVar3 = kVarR.f51801a) != null) {
            p212q2.a<Integer, Integer> aVarA = aVar3.a();
            this.f57288J = aVarA;
            aVarA.a(this);
            i(this.f57288J);
        }
        if (kVarR != null && (aVar2 = kVarR.f51802b) != null) {
            p212q2.a<Integer, Integer> aVarA2 = aVar2.a();
            this.f57290L = aVarA2;
            aVarA2.a(this);
            i(this.f57290L);
        }
        if (kVarR != null && (bVar2 = kVarR.f51803c) != null) {
            p212q2.a<Float, Float> aVarA3 = bVar2.a();
            this.f57292N = aVarA3;
            aVarA3.a(this);
            i(this.f57292N);
        }
        if (kVarR == null || (bVar = kVarR.f51804d) == null) {
            return;
        }
        p212q2.a<Float, Float> aVarA4 = bVar.a();
        this.f57294P = aVarA4;
        aVarA4.a(this);
        i(this.f57294P);
    }

    private void K(s2.b.a aVar, Canvas canvas, float f10) {
        int i10 = c.f57301a[aVar.ordinal()];
        if (i10 == 2) {
            canvas.translate(-f10, 0.0f);
        } else {
            if (i10 != 3) {
                return;
            }
            canvas.translate((-f10) / 2.0f, 0.0f);
        }
    }

    private String L(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!X(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f57284F.e(j10)) {
            return this.f57284F.f(j10);
        }
        this.f57298z.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f57298z.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f57298z.toString();
        this.f57284F.l(j10, string);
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

    private void N(d dVar, Matrix matrix, float f10, p238s2.b bVar, Canvas canvas) {
        List<p199p2.d> listU = U(dVar);
        for (int i10 = 0; i10 < listU.size(); i10++) {
            Path path = listU.get(i10).getPath();
            path.computeBounds(this.f57279A, false);
            this.f57280B.set(matrix);
            this.f57280B.preTranslate(0.0f, (-bVar.f51304g) * p329z2.h.e());
            this.f57280B.preScale(f10, f10);
            path.transform(this.f57280B);
            if (bVar.f51308k) {
                Q(path, this.f57281C, canvas);
                Q(path, this.f57282D, canvas);
            } else {
                Q(path, this.f57282D, canvas);
                Q(path, this.f57281C, canvas);
            }
        }
    }

    private void O(String str, p238s2.b bVar, Canvas canvas) {
        if (bVar.f51308k) {
            M(str, this.f57281C, canvas);
            M(str, this.f57282D, canvas);
        } else {
            M(str, this.f57282D, canvas);
            M(str, this.f57281C, canvas);
        }
    }

    private void P(String str, p238s2.b bVar, Canvas canvas, float f10) {
        int length = 0;
        while (length < str.length()) {
            String strL = L(str, length);
            length += strL.length();
            O(strL, bVar, canvas);
            canvas.translate(this.f57281C.measureText(strL) + f10, 0.0f);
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

    private void R(String str, p238s2.b bVar, Matrix matrix, p238s2.c cVar, Canvas canvas, float f10, float f11) {
        h hVar;
        p238s2.b bVar2;
        Matrix matrix2;
        Canvas canvas2;
        float f12;
        float fFloatValue;
        int i10 = 0;
        while (i10 < str.length()) {
            d dVarG = this.f57287I.c().g(d.c(str.charAt(i10), cVar.a(), cVar.c()));
            if (dVarG == null) {
                hVar = this;
                bVar2 = bVar;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
            } else {
                hVar = this;
                bVar2 = bVar;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
                hVar.N(dVarG, matrix2, f12, bVar2, canvas2);
                float fB = ((float) dVarG.b()) * f12 * p329z2.h.e() * f10;
                float f13 = bVar2.f51302e / 10.0f;
                p212q2.a<Float, Float> aVar = hVar.f57295Q;
                if (aVar != null) {
                    fFloatValue = aVar.h().floatValue();
                } else {
                    p212q2.a<Float, Float> aVar2 = hVar.f57294P;
                    if (aVar2 != null) {
                        fFloatValue = aVar2.h().floatValue();
                    }
                    canvas2.translate(fB + (f13 * f10), 0.0f);
                }
                f13 += fFloatValue;
                canvas2.translate(fB + (f13 * f10), 0.0f);
            }
            i10++;
            this = hVar;
            matrix = matrix2;
            f11 = f12;
            bVar = bVar2;
            canvas = canvas2;
        }
    }

    private void S(p238s2.b bVar, Matrix matrix, p238s2.c cVar, Canvas canvas) {
        float fFloatValue;
        p212q2.a<Float, Float> aVar = this.f57297S;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            p212q2.a<Float, Float> aVar2 = this.f57296R;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : bVar.f51300c;
        }
        float f10 = fFloatValue / 100.0f;
        float fG = p329z2.h.g(matrix);
        String str = bVar.f51298a;
        float fE = bVar.f51303f * p329z2.h.e();
        List<String> listW = W(str);
        int size = listW.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = listW.get(i10);
            float fV = V(str2, cVar, f10, fG);
            canvas.save();
            K(bVar.f51301d, canvas, fV);
            canvas.translate(0.0f, (i10 * fE) - (((size - 1) * fE) / 2.0f));
            R(str2, bVar, matrix, cVar, canvas, fG, f10);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a1 A[LOOP:0: B:20:0x009f->B:21:0x00a1, LOOP_END] */
    private void T(p238s2.b bVar, p238s2.c cVar, Matrix matrix, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float fE;
        List<String> listW;
        int size;
        int i10;
        p329z2.h.g(matrix);
        Typeface typefaceG = this.f57286H.G(cVar.a(), cVar.c());
        if (typefaceG == null) {
            return;
        }
        String str = bVar.f51298a;
        this.f57286H.F();
        this.f57281C.setTypeface(typefaceG);
        p212q2.a<Float, Float> aVar = this.f57297S;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            p212q2.a<Float, Float> aVar2 = this.f57296R;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : bVar.f51300c;
        }
        this.f57281C.setTextSize(p329z2.h.e() * fFloatValue);
        this.f57282D.setTypeface(this.f57281C.getTypeface());
        this.f57282D.setTextSize(this.f57281C.getTextSize());
        float fE2 = bVar.f51303f * p329z2.h.e();
        float f10 = bVar.f51302e / 10.0f;
        p212q2.a<Float, Float> aVar3 = this.f57295Q;
        if (aVar3 == null) {
            p212q2.a<Float, Float> aVar4 = this.f57294P;
            if (aVar4 != null) {
                fFloatValue2 = aVar4.h().floatValue();
            }
            fE = ((f10 * p329z2.h.e()) * fFloatValue) / 100.0f;
            listW = W(str);
            size = listW.size();
            for (i10 = 0; i10 < size; i10++) {
                String str2 = listW.get(i10);
                float fMeasureText = this.f57282D.measureText(str2) + ((str2.length() - 1) * fE);
                canvas.save();
                K(bVar.f51301d, canvas, fMeasureText);
                canvas.translate(0.0f, (i10 * fE2) - (((size - 1) * fE2) / 2.0f));
                P(str2, bVar, canvas, fE);
                canvas.restore();
            }
        }
        fFloatValue2 = aVar3.h().floatValue();
        f10 += fFloatValue2;
        fE = ((f10 * p329z2.h.e()) * fFloatValue) / 100.0f;
        listW = W(str);
        size = listW.size();
        while (i10 < size) {
            String str3 = listW.get(i10);
            float fMeasureText2 = this.f57282D.measureText(str3) + ((str3.length() - 1) * fE);
            canvas.save();
            K(bVar.f51301d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i10 * fE2) - (((size - 1) * fE2) / 2.0f));
            P(str3, bVar, canvas, fE);
            canvas.restore();
        }
    }

    private List<p199p2.d> U(d dVar) {
        if (this.f57283E.containsKey(dVar)) {
            return this.f57283E.get(dVar);
        }
        List<p264u2.n> listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new p199p2.d(this.f57286H, this, listA.get(i10)));
        }
        this.f57283E.put(dVar, arrayList);
        return arrayList;
    }

    private float V(String str, p238s2.c cVar, float f10, float f11) {
        float fB = 0.0f;
        for (int i10 = 0; i10 < str.length(); i10++) {
            d dVarG = this.f57287I.c().g(d.c(str.charAt(i10), cVar.a(), cVar.c()));
            if (dVarG != null) {
                fB = (float) (((double) fB) + (dVarG.b() * ((double) f10) * ((double) p329z2.h.e()) * ((double) f11)));
            }
        }
        return fB;
    }

    private List<String> W(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private boolean X(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 19;
    }

    @Override // p277v2.a, p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48787a) {
            p212q2.a<Integer, Integer> aVar = this.f57289K;
            if (aVar != null) {
                C(aVar);
            }
            if (cVar == null) {
                this.f57289K = null;
                return;
            }
            p pVar = new p(cVar);
            this.f57289K = pVar;
            pVar.a(this);
            i(this.f57289K);
            return;
        }
        if (t10 == j.f48788b) {
            p212q2.a<Integer, Integer> aVar2 = this.f57291M;
            if (aVar2 != null) {
                C(aVar2);
            }
            if (cVar == null) {
                this.f57291M = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.f57291M = pVar2;
            pVar2.a(this);
            i(this.f57291M);
            return;
        }
        if (t10 == j.f48803q) {
            p212q2.a<Float, Float> aVar3 = this.f57293O;
            if (aVar3 != null) {
                C(aVar3);
            }
            if (cVar == null) {
                this.f57293O = null;
                return;
            }
            p pVar3 = new p(cVar);
            this.f57293O = pVar3;
            pVar3.a(this);
            i(this.f57293O);
            return;
        }
        if (t10 == j.f48804r) {
            p212q2.a<Float, Float> aVar4 = this.f57295Q;
            if (aVar4 != null) {
                C(aVar4);
            }
            if (cVar == null) {
                this.f57295Q = null;
                return;
            }
            p pVar4 = new p(cVar);
            this.f57295Q = pVar4;
            pVar4.a(this);
            i(this.f57295Q);
            return;
        }
        if (t10 == j.f48784D) {
            p212q2.a<Float, Float> aVar5 = this.f57297S;
            if (aVar5 != null) {
                C(aVar5);
            }
            if (cVar == null) {
                this.f57297S = null;
                return;
            }
            p pVar5 = new p(cVar);
            this.f57297S = pVar5;
            pVar5.a(this);
            i(this.f57297S);
        }
    }

    @Override // p277v2.a, p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.f57287I.b().width(), this.f57287I.b().height());
    }

    @Override // p277v2.a
    void t(Canvas canvas, Matrix matrix, int i10) {
        canvas.save();
        if (!this.f57286H.m0()) {
            canvas.concat(matrix);
        }
        p238s2.b bVarH = this.f57285G.h();
        p238s2.c cVar = this.f57287I.g().get(bVarH.f51299b);
        if (cVar == null) {
            canvas.restore();
            return;
        }
        p212q2.a<Integer, Integer> aVar = this.f57289K;
        if (aVar != null) {
            this.f57281C.setColor(aVar.h().intValue());
        } else {
            p212q2.a<Integer, Integer> aVar2 = this.f57288J;
            if (aVar2 != null) {
                this.f57281C.setColor(aVar2.h().intValue());
            } else {
                this.f57281C.setColor(bVarH.f51305h);
            }
        }
        p212q2.a<Integer, Integer> aVar3 = this.f57291M;
        if (aVar3 != null) {
            this.f57282D.setColor(aVar3.h().intValue());
        } else {
            p212q2.a<Integer, Integer> aVar4 = this.f57290L;
            if (aVar4 != null) {
                this.f57282D.setColor(aVar4.h().intValue());
            } else {
                this.f57282D.setColor(bVarH.f51306i);
            }
        }
        int iIntValue = ((this.f57218v.h() == null ? 100 : this.f57218v.h().h().intValue()) * 255) / 100;
        this.f57281C.setAlpha(iIntValue);
        this.f57282D.setAlpha(iIntValue);
        p212q2.a<Float, Float> aVar5 = this.f57293O;
        if (aVar5 != null) {
            this.f57282D.setStrokeWidth(aVar5.h().floatValue());
        } else {
            p212q2.a<Float, Float> aVar6 = this.f57292N;
            if (aVar6 != null) {
                this.f57282D.setStrokeWidth(aVar6.h().floatValue());
            } else {
                this.f57282D.setStrokeWidth(bVarH.f51307j * p329z2.h.e() * p329z2.h.g(matrix));
            }
        }
        if (this.f57286H.m0()) {
            S(bVarH, matrix, cVar, canvas);
        } else {
            T(bVarH, cVar, matrix, canvas);
        }
        canvas.restore();
    }
}
