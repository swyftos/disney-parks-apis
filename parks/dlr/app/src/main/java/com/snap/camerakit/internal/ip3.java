package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.RecordingState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ip3 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ ga4 e;
    public final /* synthetic */ hi4 f;
    public final /* synthetic */ nu3 g;

    public ip3(gb2 gb2Var, ga4 ga4Var, hi4 hi4Var, nu3 nu3Var) {
        this.d = gb2Var;
        this.e = ga4Var;
        this.f = hi4Var;
        this.g = nu3Var;
        gb2Var.getClass();
        this.b = ec6.a;
        this.c = gb2Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return d(obj);
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return this.d.i ? wj3.m(qe3.a) : wj3.o(new ea2(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:103:0x026e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0277  */
    /* JADX WARN: Code duplicated, block: B:106:0x0279  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:110:0x0283  */
    /* JADX WARN: Code duplicated, block: B:113:0x0287  */
    /* JADX WARN: Code duplicated, block: B:114:0x0290 A[PHI: r10
  0x0290: PHI (r10v15 com.snap.camerakit.internal.vz2) = (r10v14 com.snap.camerakit.internal.vz2), (r10v26 com.snap.camerakit.internal.vz2) binds: [B:102:0x026c, B:113:0x0287] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0317  */
    /* JADX WARN: Code duplicated, block: B:120:0x031e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0323  */
    /* JADX WARN: Code duplicated, block: B:123:0x0325  */
    /* JADX WARN: Code duplicated, block: B:125:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0331  */
    /* JADX WARN: Code duplicated, block: B:128:0x0334  */
    /* JADX WARN: Code duplicated, block: B:130:0x0337  */
    /* JADX WARN: Code duplicated, block: B:131:0x033a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0340  */
    /* JADX WARN: Code duplicated, block: B:134:0x0343  */
    /* JADX WARN: Code duplicated, block: B:135:0x0346  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x020e  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0230  */
    /* JADX WARN: Code duplicated, block: B:93:0x023b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0246  */
    /* JADX WARN: Code duplicated, block: B:96:0x0248  */
    /* JADX WARN: Code duplicated, block: B:98:0x0252  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01e5, please report this as an issue */
    public final l65 d(Object obj) {
        l65 kw4Var;
        int i;
        o00 o00VarB;
        y56 y56Var;
        Bitmap bitmap;
        boolean zBooleanValue;
        vz2 vz2VarE;
        Bitmap bitmap2;
        int i2;
        LSCoreManagerWrapper.BitmapProcessingStatus bitmapProcessingStatusProcessBitmap;
        int i3;
        boolean z;
        boolean z2;
        int iD;
        Matrix matrix;
        int i4;
        gb2 gb2Var = this.d;
        l65 l65Var = qe3.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z3 = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z3) {
            kw4Var = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            n43 n43Var = (n43) obj;
            vz2 vz2VarA = nm4.a(n43Var);
            vz2 vz2VarE2 = n43Var.e();
            if (vz2VarE2 != null) {
                if ((n43Var.f() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) ^ (n43Var.d() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0)) {
                    vz2VarE2 = new vz2(vz2VarE2.b, vz2VarE2.a);
                }
            } else {
                vz2VarE2 = new vz2(n43Var.b().e, n43Var.b().f);
                if (n43Var.a()) {
                    vz2VarE2 = (vz2) this.g.a(vz2VarE2);
                }
            }
            if (n43Var.e() != null) {
                vz2 vz2VarA2 = nm4.a(n43Var);
                int i5 = vz2VarA2.a;
                i = 2;
                int i6 = vz2VarE2.b;
                long j = i6;
                long j2 = ((long) i5) * j;
                int i7 = vz2VarA2.b;
                if (j2 != ((long) i7) * j) {
                    float f = (i5 / i7) / (vz2VarE2.a / i6);
                    float fMin = Math.min(1 / f, 1.0f);
                    float fMin2 = Math.min(f, 1.0f);
                    float f2 = vz2VarA2.a * fMin;
                    if (Float.isNaN(f2)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    int iRound = Math.round(f2);
                    float f3 = vz2VarA2.b * fMin2;
                    if (Float.isNaN(f3)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    int iRound2 = Math.round(f3);
                    int i8 = (vz2VarA2.a - iRound) / 2;
                    int i9 = (vz2VarA2.b - iRound2) / 2;
                    o00VarB = new o00(i8, i9, iRound + i8, iRound2 + i9);
                } else {
                    o00VarB = new o00(0, 0, vz2VarA2.a, vz2VarA2.b);
                }
            } else {
                i = 2;
                o00VarB = n43Var.b();
            }
            if (n43Var instanceof fk2) {
                if (lSCoreManagerWrapper.hasLens()) {
                    this.e.getClass();
                    int i10 = vz2VarA.a;
                    int i11 = vz2VarA.b;
                    int i12 = i10 * i11;
                    int i13 = vz2VarE2.a;
                    int i14 = vz2VarE2.b;
                    if (i12 == i13 * i14 && i14 * i10 == i13 * i11 && o00VarB.a <= 0 && o00VarB.b <= 0 && i10 == o00VarB.e && i11 == o00VarB.f) {
                        y56Var = new y56(((fk2) n43Var).a, Boolean.FALSE);
                    } else {
                        y56Var = new y56(this.e.a(((fk2) n43Var).a, o00VarB, vz2VarE2), Boolean.TRUE);
                    }
                } else {
                    y56Var = new y56(((fk2) n43Var).a, Boolean.FALSE);
                }
            } else {
                if (!(n43Var instanceof ou2)) {
                    throw new vh3();
                }
                if (lSCoreManagerWrapper.hasLens()) {
                    ga4 ga4Var = this.e;
                    Bitmap bitmapA = (Bitmap) ga4Var.b.a(((ou2) n43Var).a);
                    int width = bitmapA.getWidth();
                    int height = bitmapA.getHeight();
                    int i15 = width * height;
                    int i16 = vz2VarE2.a;
                    int i17 = vz2VarE2.b;
                    if (i15 != i16 * i17 || width * i17 != i16 * height || o00VarB.a > 0 || o00VarB.b > 0 || width != o00VarB.e || height != o00VarB.f) {
                        bitmapA = ga4Var.a(bitmapA, o00VarB, vz2VarE2);
                    }
                    y56Var = new y56(bitmapA, Boolean.TRUE);
                } else {
                    y56Var = new y56(this.e.b.a(((ou2) n43Var).a), Boolean.FALSE);
                }
                bitmap = (Bitmap) y56Var.a;
                zBooleanValue = ((Boolean) y56Var.b).booleanValue();
                if (lSCoreManagerWrapper.hasLens()) {
                    vz2VarE = n43Var.e();
                    if (vz2VarE != null) {
                        vz2VarE2 = vz2VarE;
                    } else {
                        if (n43Var.f() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (n43Var.d() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z ^ z2) {
                            vz2VarE = new vz2(vz2VarE2.b, vz2VarE2.a);
                            vz2VarE2 = vz2VarE;
                        }
                    }
                    fu0.a.a("DefaultImageProcessor", "Process image " + vz2VarA.a + " x " + vz2VarA.b + " rotation " + n43Var.f() + " crop" + n43Var.b() + " to output " + vz2VarE2.a + " x " + vz2VarE2.b, new Object[0]);
                    hi4 hi4Var = this.f;
                    Integer numValueOf = Integer.valueOf(vz2VarE2.a);
                    Integer numValueOf2 = Integer.valueOf(vz2VarE2.b);
                    Bitmap.Config config = bitmap.getConfig();
                    vc0.i(config, "source.config");
                    bitmap2 = (Bitmap) hi4Var.b(numValueOf, numValueOf2, config);
                    lSCoreManagerWrapper.setRecordingState(RecordingState.PHOTO);
                    i2 = i;
                    bitmapProcessingStatusProcessBitmap = lSCoreManagerWrapper.processBitmap(bitmap, bitmap2, n43Var.g(), n43Var.f(), n43Var.c(), n43Var.d(), false);
                    if (zBooleanValue) {
                        bitmap.recycle();
                    }
                    if (bitmapProcessingStatusProcessBitmap != LSCoreManagerWrapper.BitmapProcessingStatus.SUCCESS) {
                        bitmap2.recycle();
                    }
                    if (bitmapProcessingStatusProcessBitmap == null) {
                        i3 = -1;
                    } else {
                        i3 = cq1.a[bitmapProcessingStatusProcessBitmap.ordinal()];
                    }
                    if (i3 != 1) {
                        kw4Var = new kw4(bitmap2);
                    } else if (i3 != i2) {
                        kw4Var = ia4.a;
                    } else if (i3 != 3) {
                        kw4Var = kp3.a;
                    } else {
                        if (i3 == 4) {
                            throw new vh3();
                        }
                        kw4Var = rz3.a;
                    }
                } else {
                    fu0.a.a("DefaultImageProcessor", "Process image " + vz2VarA.a + " x " + vz2VarA.b + " with no effect applied.", new Object[0]);
                    if (n43Var.c()) {
                        iD = ((n43Var.f() - n43Var.d()) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
                    } else {
                        iD = (n43Var.d() + n43Var.f()) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
                    }
                    if (iD == 0 || n43Var.c()) {
                        matrix = new Matrix();
                        if (n43Var.c()) {
                            matrix.postScale(-1.0f, 1.0f);
                            if (iD % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                                i4 = 0;
                            } else {
                                i4 = n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
                            }
                            matrix.postRotate((i4 + iD) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER);
                        } else {
                            matrix.postRotate(iD);
                        }
                        bitmap = (Bitmap) this.e.a.a(bitmap, matrix);
                    }
                    kw4Var = new kw4(bitmap);
                }
            }
            bitmap = (Bitmap) y56Var.a;
            zBooleanValue = ((Boolean) y56Var.b).booleanValue();
            if (lSCoreManagerWrapper.hasLens()) {
                fu0.a.a("DefaultImageProcessor", "Process image " + vz2VarA.a + " x " + vz2VarA.b + " with no effect applied.", new Object[0]);
                if (n43Var.c()) {
                    iD = ((n43Var.f() - n43Var.d()) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
                } else {
                    iD = (n43Var.d() + n43Var.f()) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
                }
                if (iD == 0) {
                    matrix = new Matrix();
                    if (n43Var.c()) {
                        matrix.postScale(-1.0f, 1.0f);
                        if (iD % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                            i4 = 0;
                        } else {
                            i4 = n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
                        }
                        matrix.postRotate((i4 + iD) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER);
                    } else {
                        matrix.postRotate(iD);
                    }
                    bitmap = (Bitmap) this.e.a.a(bitmap, matrix);
                } else {
                    matrix = new Matrix();
                    if (n43Var.c()) {
                        matrix.postScale(-1.0f, 1.0f);
                        if (iD % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                            i4 = 0;
                        } else {
                            i4 = n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
                        }
                        matrix.postRotate((i4 + iD) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER);
                    } else {
                        matrix.postRotate(iD);
                    }
                    bitmap = (Bitmap) this.e.a.a(bitmap, matrix);
                }
                kw4Var = new kw4(bitmap);
            } else {
                vz2VarE = n43Var.e();
                if (vz2VarE != null) {
                    vz2VarE2 = vz2VarE;
                } else {
                    if (n43Var.f() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (n43Var.d() % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z ^ z2) {
                        vz2VarE = new vz2(vz2VarE2.b, vz2VarE2.a);
                        vz2VarE2 = vz2VarE;
                    }
                }
                fu0.a.a("DefaultImageProcessor", "Process image " + vz2VarA.a + " x " + vz2VarA.b + " rotation " + n43Var.f() + " crop" + n43Var.b() + " to output " + vz2VarE2.a + " x " + vz2VarE2.b, new Object[0]);
                hi4 hi4Var2 = this.f;
                Integer numValueOf3 = Integer.valueOf(vz2VarE2.a);
                Integer numValueOf4 = Integer.valueOf(vz2VarE2.b);
                Bitmap.Config config2 = bitmap.getConfig();
                vc0.i(config2, "source.config");
                bitmap2 = (Bitmap) hi4Var2.b(numValueOf3, numValueOf4, config2);
                lSCoreManagerWrapper.setRecordingState(RecordingState.PHOTO);
                i2 = i;
                bitmapProcessingStatusProcessBitmap = lSCoreManagerWrapper.processBitmap(bitmap, bitmap2, n43Var.g(), n43Var.f(), n43Var.c(), n43Var.d(), false);
                if (zBooleanValue) {
                    bitmap.recycle();
                }
                if (bitmapProcessingStatusProcessBitmap != LSCoreManagerWrapper.BitmapProcessingStatus.SUCCESS) {
                    bitmap2.recycle();
                }
                if (bitmapProcessingStatusProcessBitmap == null) {
                    i3 = -1;
                } else {
                    i3 = cq1.a[bitmapProcessingStatusProcessBitmap.ordinal()];
                }
                if (i3 != 1) {
                    kw4Var = new kw4(bitmap2);
                } else if (i3 != i2) {
                    kw4Var = ia4.a;
                } else if (i3 != 3) {
                    kw4Var = kp3.a;
                } else {
                    if (i3 == 4) {
                        throw new vh3();
                    }
                    kw4Var = rz3.a;
                }
            }
        }
        if (kw4Var != null) {
            l65Var = kw4Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return l65Var;
    }

    public final String toString() {
        return "Operation[name: DefaultImageProcessor#process, defaultValue: " + qe3.a + ", trace: true]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new mu2(this)).v0(new oe3(j, timeUnit, this));
    }
}
