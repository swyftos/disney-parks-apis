package ee;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.b0;
import apptentive.com.android.feedback.model.payloads.Payload;
import ce.k;
import ce.l;
import ce.m;
import com.airbnb.lottie.p;
import de.q;
import de.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ud.e0;
import ud.j;
import xd.o;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i extends ee.b {
    private final StringBuilder E;
    private final RectF F;
    private final Matrix G;
    private final Paint H;
    private final Paint I;
    private final Map<be.d, List<wd.d>> J;
    private final b0<String> K;
    private final List<d> L;
    private final o M;
    private final p N;
    private final j O;
    private u P;
    private xd.a<Integer, Integer> Q;
    private xd.a<Integer, Integer> R;
    private xd.a<Integer, Integer> S;
    private xd.a<Integer, Integer> T;
    private xd.a<Float, Float> U;
    private xd.a<Float, Float> V;
    private xd.a<Float, Float> W;
    private xd.a<Float, Float> X;
    private xd.a<Integer, Integer> Y;
    private xd.a<Float, Float> Z;
    private xd.a<Typeface, Typeface> a0;
    private xd.a<Integer, Integer> b0;
    private xd.a<Integer, Integer> c0;
    private xd.a<Integer, Integer> d0;

    class a extends Paint {
        a(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    class b extends Paint {
        b(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[be.b.a.values().length];
            a = iArr;
            try {
                iArr[be.b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[be.b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[be.b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    i(p pVar, e eVar) {
        l lVar;
        l lVar2;
        ce.d dVar;
        l lVar3;
        ce.d dVar2;
        l lVar4;
        ce.d dVar3;
        m mVar;
        ce.d dVar4;
        m mVar2;
        ce.b bVar;
        m mVar3;
        ce.b bVar2;
        m mVar4;
        ce.a aVar;
        m mVar5;
        ce.a aVar2;
        super(pVar, eVar);
        this.E = new StringBuilder(2);
        this.F = new RectF();
        this.G = new Matrix();
        this.H = new a(1);
        this.I = new b(1);
        this.J = new HashMap();
        this.K = new b0<>();
        this.L = new ArrayList();
        this.P = u.INDEX;
        this.N = pVar;
        this.O = eVar.c();
        o oVarJ = eVar.t().j();
        this.M = oVarJ;
        oVarJ.a(this);
        j(oVarJ);
        k kVarU = eVar.u();
        if (kVarU != null && (mVar5 = kVarU.a) != null && (aVar2 = mVar5.a) != null) {
            xd.a<Integer, Integer> aVarJ = aVar2.j();
            this.Q = aVarJ;
            aVarJ.a(this);
            j(this.Q);
        }
        if (kVarU != null && (mVar4 = kVarU.a) != null && (aVar = mVar4.b) != null) {
            xd.a<Integer, Integer> aVarJ2 = aVar.j();
            this.S = aVarJ2;
            aVarJ2.a(this);
            j(this.S);
        }
        if (kVarU != null && (mVar3 = kVarU.a) != null && (bVar2 = mVar3.c) != null) {
            xd.d dVarJ = bVar2.j();
            this.U = dVarJ;
            dVarJ.a(this);
            j(this.U);
        }
        if (kVarU != null && (mVar2 = kVarU.a) != null && (bVar = mVar2.d) != null) {
            xd.d dVarJ2 = bVar.j();
            this.W = dVarJ2;
            dVarJ2.a(this);
            j(this.W);
        }
        if (kVarU != null && (mVar = kVarU.a) != null && (dVar4 = mVar.e) != null) {
            xd.a<Integer, Integer> aVarJ3 = dVar4.j();
            this.Y = aVarJ3;
            aVarJ3.a(this);
            j(this.Y);
        }
        if (kVarU != null && (lVar4 = kVarU.b) != null && (dVar3 = lVar4.a) != null) {
            xd.a<Integer, Integer> aVarJ4 = dVar3.j();
            this.b0 = aVarJ4;
            aVarJ4.a(this);
            j(this.b0);
        }
        if (kVarU != null && (lVar3 = kVarU.b) != null && (dVar2 = lVar3.b) != null) {
            xd.a<Integer, Integer> aVarJ5 = dVar2.j();
            this.c0 = aVarJ5;
            aVarJ5.a(this);
            j(this.c0);
        }
        if (kVarU != null && (lVar2 = kVarU.b) != null && (dVar = lVar2.c) != null) {
            xd.a<Integer, Integer> aVarJ6 = dVar.j();
            this.d0 = aVarJ6;
            aVarJ6.a(this);
            j(this.d0);
        }
        if (kVarU == null || (lVar = kVarU.b) == null) {
            return;
        }
        this.P = lVar.d;
    }

    private String P(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!e0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.K.c(j)) {
            return (String) this.K.d(j);
        }
        this.E.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.E.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.E.toString();
        this.K.j(j, string);
        return string;
    }

    private void Q(be.b bVar, int i, int i2) {
        xd.a<Integer, Integer> aVar = this.R;
        if (aVar != null) {
            this.H.setColor(aVar.h().intValue());
        } else if (this.Q == null || !d0(i2)) {
            this.H.setColor(bVar.h);
        } else {
            this.H.setColor(this.Q.h().intValue());
        }
        xd.a<Integer, Integer> aVar2 = this.T;
        if (aVar2 != null) {
            this.I.setColor(aVar2.h().intValue());
        } else if (this.S == null || !d0(i2)) {
            this.I.setColor(bVar.i);
        } else {
            this.I.setColor(this.S.h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.x.h() == null ? 100 : this.x.h().h().intValue();
        if (this.Y != null && d0(i2)) {
            iIntValue = this.Y.h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i) / 255.0f);
        this.H.setAlpha(iRound);
        this.I.setAlpha(iRound);
        xd.a<Float, Float> aVar3 = this.V;
        if (aVar3 != null) {
            this.I.setStrokeWidth(aVar3.h().floatValue());
        } else if (this.U == null || !d0(i2)) {
            this.I.setStrokeWidth(bVar.j * ie.l.e());
        } else {
            this.I.setStrokeWidth(this.U.h().floatValue());
        }
    }

    private void R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void S(be.d dVar, float f, be.b bVar, Canvas canvas, int i, int i2) {
        Q(bVar, i2, i);
        List<wd.d> listA0 = a0(dVar);
        for (int i3 = 0; i3 < listA0.size(); i3++) {
            Path path = listA0.get(i3).getPath();
            path.computeBounds(this.F, false);
            this.G.reset();
            this.G.preTranslate(0.0f, (-bVar.g) * ie.l.e());
            this.G.preScale(f, f);
            path.transform(this.G);
            if (bVar.k) {
                V(path, this.H, canvas);
                V(path, this.I, canvas);
            } else {
                V(path, this.I, canvas);
                V(path, this.H, canvas);
            }
        }
    }

    private void T(String str, be.b bVar, Canvas canvas, int i, int i2) {
        Q(bVar, i2, i);
        if (bVar.k) {
            R(str, this.H, canvas);
            R(str, this.I, canvas);
        } else {
            R(str, this.I, canvas);
            R(str, this.H, canvas);
        }
    }

    private void U(String str, be.b bVar, Canvas canvas, float f, int i, int i2) {
        int length = 0;
        while (length < str.length()) {
            String strP = this.P(str, length);
            i iVar = this;
            be.b bVar2 = bVar;
            iVar.T(strP, bVar2, canvas, i + length, i2);
            canvas.translate(iVar.H.measureText(strP) + f, 0.0f);
            length += strP.length();
            this = iVar;
            bVar = bVar2;
        }
    }

    private void V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void W(String str, be.b bVar, be.c cVar, Canvas canvas, float f, float f2, float f3, int i) {
        i iVar;
        be.b bVar2;
        Canvas canvas2;
        float f4;
        int i2;
        int i3 = 0;
        while (i3 < str.length()) {
            be.d dVar = (be.d) this.O.c().e(be.d.c(str.charAt(i3), cVar.a(), cVar.c()));
            if (dVar == null) {
                iVar = this;
                bVar2 = bVar;
                canvas2 = canvas;
                f4 = f2;
                i2 = i;
            } else {
                iVar = this;
                bVar2 = bVar;
                canvas2 = canvas;
                f4 = f2;
                i2 = i;
                iVar.S(dVar, f4, bVar2, canvas2, i3, i2);
                canvas2.translate((((float) dVar.b()) * f4 * ie.l.e()) + f3, 0.0f);
            }
            i3++;
            this = iVar;
            f2 = f4;
            bVar = bVar2;
            canvas = canvas2;
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    private void X(be.b bVar, be.c cVar, Canvas canvas, int i) {
        float fFloatValue;
        float fE;
        List<String> listB0;
        int size;
        int i2;
        int i3;
        int length;
        PointF pointF;
        float f;
        float f2;
        List<d> listG0;
        int i4;
        d dVar;
        float fMeasureText;
        float f3;
        int i5;
        i iVar = this;
        be.b bVar2 = bVar;
        be.c cVar2 = cVar;
        Typeface typefaceC0 = iVar.c0(cVar2);
        if (typefaceC0 == null) {
            return;
        }
        String str = bVar2.a;
        iVar.N.d0();
        iVar.H.setTypeface(typefaceC0);
        xd.a<Float, Float> aVar = iVar.Z;
        float fFloatValue2 = aVar != null ? aVar.h().floatValue() : bVar2.c;
        iVar.H.setTextSize(ie.l.e() * fFloatValue2);
        iVar.I.setTypeface(iVar.H.getTypeface());
        iVar.I.setTextSize(iVar.H.getTextSize());
        float f4 = bVar2.e / 10.0f;
        xd.a<Float, Float> aVar2 = iVar.X;
        if (aVar2 == null) {
            xd.a<Float, Float> aVar3 = iVar.W;
            if (aVar3 != null) {
                fFloatValue = aVar3.h().floatValue();
            }
            fE = ((f4 * ie.l.e()) * fFloatValue2) / 100.0f;
            listB0 = iVar.b0(str);
            size = listB0.size();
            i2 = -1;
            i3 = 0;
            length = 0;
            while (i3 < size) {
                String str2 = listB0.get(i3);
                pointF = bVar2.m;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                f2 = fE;
                listG0 = iVar.g0(str2, f, cVar2, 0.0f, f2, false);
                i4 = 0;
                while (i4 < listG0.size()) {
                    dVar = listG0.get(i4);
                    i2++;
                    canvas.save();
                    if (iVar.M != null && iVar.Z == null && iVar.X == null) {
                        fMeasureText = dVar.b;
                    } else {
                        fMeasureText = iVar.H.measureText(dVar.a);
                    }
                    if (iVar.f0(canvas, bVar2, i2, fMeasureText)) {
                        f3 = f2;
                        i5 = length;
                        iVar.U(dVar.a, bVar2, canvas, f3, i5, i);
                    } else {
                        f3 = f2;
                        i5 = length;
                    }
                    length = i5 + dVar.a.length();
                    canvas.restore();
                    i4++;
                    iVar = this;
                    bVar2 = bVar;
                    f2 = f3;
                }
                fE = f2;
                i3++;
                iVar = this;
                bVar2 = bVar;
                cVar2 = cVar;
            }
        }
        fFloatValue = aVar2.h().floatValue();
        f4 += fFloatValue;
        fE = ((f4 * ie.l.e()) * fFloatValue2) / 100.0f;
        listB0 = iVar.b0(str);
        size = listB0.size();
        i2 = -1;
        i3 = 0;
        length = 0;
        while (i3 < size) {
            String str3 = listB0.get(i3);
            pointF = bVar2.m;
            if (pointF == null) {
                f = 0.0f;
            } else {
                f = pointF.x;
            }
            f2 = fE;
            listG0 = iVar.g0(str3, f, cVar2, 0.0f, f2, false);
            i4 = 0;
            while (i4 < listG0.size()) {
                dVar = listG0.get(i4);
                i2++;
                canvas.save();
                if (iVar.M != null) {
                    fMeasureText = iVar.H.measureText(dVar.a);
                } else {
                    fMeasureText = iVar.H.measureText(dVar.a);
                }
                if (iVar.f0(canvas, bVar2, i2, fMeasureText)) {
                    f3 = f2;
                    i5 = length;
                    iVar.U(dVar.a, bVar2, canvas, f3, i5, i);
                } else {
                    f3 = f2;
                    i5 = length;
                }
                length = i5 + dVar.a.length();
                canvas.restore();
                i4++;
                iVar = this;
                bVar2 = bVar;
                f2 = f3;
            }
            fE = f2;
            i3++;
            iVar = this;
            bVar2 = bVar;
            cVar2 = cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    private void Y(be.b bVar, Matrix matrix, be.c cVar, Canvas canvas, int i) {
        float fFloatValue;
        float f;
        int i2;
        int i3;
        PointF pointF;
        float f2;
        List<d> listG0;
        int i4;
        d dVar;
        float f3;
        float f4;
        i iVar = this;
        be.b bVar2 = bVar;
        xd.a<Float, Float> aVar = iVar.Z;
        float fFloatValue2 = (aVar != null ? aVar.h().floatValue() : bVar2.c) / 100.0f;
        float fG = ie.l.g(matrix);
        List<String> listB0 = iVar.b0(bVar2.a);
        int size = listB0.size();
        float f5 = bVar2.e / 10.0f;
        xd.a<Float, Float> aVar2 = iVar.X;
        if (aVar2 == null) {
            xd.a<Float, Float> aVar3 = iVar.W;
            if (aVar3 != null) {
                fFloatValue = aVar3.h().floatValue();
            }
            f = f5;
            i2 = -1;
            i3 = 0;
            while (i3 < size) {
                String str = listB0.get(i3);
                pointF = bVar2.m;
                if (pointF == null) {
                    f2 = 0.0f;
                } else {
                    f2 = pointF.x;
                }
                listG0 = iVar.g0(str, f2, cVar, fFloatValue2, f, true);
                i4 = 0;
                while (i4 < listG0.size()) {
                    dVar = listG0.get(i4);
                    i2++;
                    canvas.save();
                    if (iVar.f0(canvas, bVar2, i2, dVar.b)) {
                        float f6 = fFloatValue2;
                        be.b bVar3 = bVar2;
                        f3 = f;
                        f4 = fG;
                        iVar.W(dVar.a, bVar3, cVar, canvas, f4, f6, f3, i);
                        fFloatValue2 = f6;
                    } else {
                        f3 = f;
                        f4 = fG;
                    }
                    canvas.restore();
                    i4++;
                    iVar = this;
                    fG = f4;
                    f = f3;
                    bVar2 = bVar;
                }
                i3++;
                iVar = this;
                f = f;
                bVar2 = bVar;
            }
        }
        fFloatValue = aVar2.h().floatValue();
        f5 += fFloatValue;
        f = f5;
        i2 = -1;
        i3 = 0;
        while (i3 < size) {
            String str2 = listB0.get(i3);
            pointF = bVar2.m;
            if (pointF == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF.x;
            }
            listG0 = iVar.g0(str2, f2, cVar, fFloatValue2, f, true);
            i4 = 0;
            while (i4 < listG0.size()) {
                dVar = listG0.get(i4);
                i2++;
                canvas.save();
                if (iVar.f0(canvas, bVar2, i2, dVar.b)) {
                    float f7 = fFloatValue2;
                    be.b bVar4 = bVar2;
                    f3 = f;
                    f4 = fG;
                    iVar.W(dVar.a, bVar4, cVar, canvas, f4, f7, f3, i);
                    fFloatValue2 = f7;
                } else {
                    f3 = f;
                    f4 = fG;
                }
                canvas.restore();
                i4++;
                iVar = this;
                fG = f4;
                f = f3;
                bVar2 = bVar;
            }
            i3++;
            iVar = this;
            f = f;
            bVar2 = bVar;
        }
    }

    private d Z(int i) {
        for (int size = this.L.size(); size < i; size++) {
            this.L.add(new d(null));
        }
        return this.L.get(i - 1);
    }

    private List<wd.d> a0(be.d dVar) {
        if (this.J.containsKey(dVar)) {
            return this.J.get(dVar);
        }
        List<q> listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new wd.d(this.N, this, listA.get(i), this.O));
        }
        this.J.put(dVar, arrayList);
        return arrayList;
    }

    private List<String> b0(String str) {
        return Arrays.asList(str.replaceAll(Payload.LINE_END, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private Typeface c0(be.c cVar) {
        Typeface typefaceH;
        xd.a<Typeface, Typeface> aVar = this.a0;
        if (aVar != null && (typefaceH = aVar.h()) != null) {
            return typefaceH;
        }
        Typeface typefaceE0 = this.N.e0(cVar);
        return typefaceE0 != null ? typefaceE0 : cVar.d();
    }

    private boolean d0(int i) {
        int length = this.M.h().a.length();
        xd.a<Integer, Integer> aVar = this.b0;
        if (aVar == null || this.c0 == null) {
            return true;
        }
        int iMin = Math.min(aVar.h().intValue(), this.c0.h().intValue());
        int iMax = Math.max(this.b0.h().intValue(), this.c0.h().intValue());
        xd.a<Integer, Integer> aVar2 = this.d0;
        if (aVar2 != null) {
            int iIntValue = aVar2.h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.P == u.INDEX) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    private boolean e0(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    private boolean f0(Canvas canvas, be.b bVar, int i, float f) {
        PointF pointF = bVar.l;
        PointF pointF2 = bVar.m;
        float fE = ie.l.e();
        float f2 = (i * bVar.f * fE) + (pointF == null ? 0.0f : (bVar.f * fE) + pointF.y);
        if (this.N.K() && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + bVar.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = c.a[bVar.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else if (i2 == 3) {
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
        return true;
    }

    private List<d> g0(String str, float f, be.c cVar, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                be.d dVar = (be.d) this.O.c().e(be.d.c(cCharAt, cVar.a(), cVar.c()));
                if (dVar != null) {
                    fMeasureText = ((float) dVar.b()) * f2 * ie.l.e();
                }
            } else {
                fMeasureText = this.H.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                d dVarZ = Z(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    dVarZ.c(strTrim, (f4 - f7) - ((strTrim.length() - strSubstring.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    dVarZ.c(strTrim2, ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            Z(i).c(str.substring(i2), f4);
        }
        return this.L.subList(0, i);
    }

    @Override // ee.b, wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.O.b().width(), this.O.b().height());
    }

    @Override // ee.b, be.f
    public <T> void h(T t, je.c<T> cVar) {
        super.h(t, cVar);
        if (t == e0.a) {
            xd.a<Integer, Integer> aVar = this.R;
            if (aVar != null) {
                H(aVar);
            }
            if (cVar == null) {
                this.R = null;
                return;
            }
            xd.q qVar = new xd.q(cVar);
            this.R = qVar;
            qVar.a(this);
            j(this.R);
            return;
        }
        if (t == e0.b) {
            xd.a<Integer, Integer> aVar2 = this.T;
            if (aVar2 != null) {
                H(aVar2);
            }
            if (cVar == null) {
                this.T = null;
                return;
            }
            xd.q qVar2 = new xd.q(cVar);
            this.T = qVar2;
            qVar2.a(this);
            j(this.T);
            return;
        }
        if (t == e0.s) {
            xd.a<Float, Float> aVar3 = this.V;
            if (aVar3 != null) {
                H(aVar3);
            }
            if (cVar == null) {
                this.V = null;
                return;
            }
            xd.q qVar3 = new xd.q(cVar);
            this.V = qVar3;
            qVar3.a(this);
            j(this.V);
            return;
        }
        if (t == e0.t) {
            xd.a<Float, Float> aVar4 = this.X;
            if (aVar4 != null) {
                H(aVar4);
            }
            if (cVar == null) {
                this.X = null;
                return;
            }
            xd.q qVar4 = new xd.q(cVar);
            this.X = qVar4;
            qVar4.a(this);
            j(this.X);
            return;
        }
        if (t == e0.F) {
            xd.a<Float, Float> aVar5 = this.Z;
            if (aVar5 != null) {
                H(aVar5);
            }
            if (cVar == null) {
                this.Z = null;
                return;
            }
            xd.q qVar5 = new xd.q(cVar);
            this.Z = qVar5;
            qVar5.a(this);
            j(this.Z);
            return;
        }
        if (t != e0.M) {
            if (t == e0.O) {
                this.M.s(cVar);
                return;
            }
            return;
        }
        xd.a<Typeface, Typeface> aVar6 = this.a0;
        if (aVar6 != null) {
            H(aVar6);
        }
        if (cVar == null) {
            this.a0 = null;
            return;
        }
        xd.q qVar6 = new xd.q(cVar);
        this.a0 = qVar6;
        qVar6.a(this);
        j(this.a0);
    }

    @Override // ee.b
    void u(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        Canvas canvas2;
        be.b bVarH = this.M.h();
        be.c cVar = this.O.g().get(bVarH.b);
        if (cVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        Q(bVarH, i, 0);
        if (this.N.b1()) {
            canvas2 = canvas;
            Y(bVarH, matrix, cVar, canvas2, i);
        } else {
            canvas2 = canvas;
            X(bVarH, cVar, canvas2, i);
        }
        canvas2.restore();
    }

    private static class d {
        private String a;
        private float b;

        private d() {
            this.a = "";
            this.b = 0.0f;
        }

        void c(String str, float f) {
            this.a = str;
            this.b = f;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}
