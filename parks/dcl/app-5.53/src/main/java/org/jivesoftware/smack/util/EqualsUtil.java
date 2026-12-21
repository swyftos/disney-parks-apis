package org.jivesoftware.smack.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class EqualsUtil {

    @FunctionalInterface
    public interface EqualsComperator<T> {
        void compare(Builder builder, T t);
    }

    private EqualsUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean equals(T t, Object obj, EqualsComperator<T> equalsComperator) {
        if (obj == null) {
            return false;
        }
        if (t == obj) {
            return true;
        }
        Class<?> cls = t.getClass();
        if (cls != obj.getClass() || t.hashCode() != obj.hashCode()) {
            return false;
        }
        Builder builder = new Builder();
        equalsComperator.compare(builder, cls.cast(obj));
        return builder.isEquals;
    }

    public static final class Builder {
        private boolean isEquals;

        private Builder() {
            this.isEquals = true;
        }

        private void nullSafeCompare(Object obj, Object obj2, Runnable runnable) {
            if (this.isEquals && obj != obj2) {
                if (obj == null || obj2 == null) {
                    this.isEquals = false;
                } else {
                    runnable.run();
                }
            }
        }

        public <O> Builder append(O o, O o2) {
            if (!this.isEquals || o == o2) {
                return this;
            }
            if (o == null || o2 == null) {
                this.isEquals = false;
                return this;
            }
            this.isEquals = o.equals(o2);
            return this;
        }

        public Builder append(boolean z, boolean z2) {
            if (!this.isEquals) {
                return this;
            }
            this.isEquals = z == z2;
            return this;
        }

        public Builder append(final boolean[] zArr, final boolean[] zArr2) {
            nullSafeCompare(zArr, zArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.m744$r8$lambda$6APXmS3KwQ6vpH2PYBtMga1ZU(this.f$0, zArr, zArr2);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: $r8$lambda$6APXmS3-KwQ6v-pH2PYBtMga1ZU, reason: not valid java name */
        public static /* synthetic */ void m744$r8$lambda$6APXmS3KwQ6vpH2PYBtMga1ZU(Builder builder, boolean[] zArr, boolean[] zArr2) {
            builder.getClass();
            if (zArr.length != zArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < zArr.length && builder.isEquals; i++) {
                builder.append(zArr[i], zArr2[i]);
            }
        }

        public Builder append(byte b, byte b2) {
            if (!this.isEquals) {
                return this;
            }
            this.isEquals = b == b2;
            return this;
        }

        public Builder append(final byte[] bArr, final byte[] bArr2) {
            nullSafeCompare(bArr, bArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.m743$r8$lambda$bRlfiPu5yr4okc8NGPMxoKPxmc(this.f$0, bArr, bArr2);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: $r8$lambda$-bRlfiPu5yr4okc8NGPMxoKPxmc, reason: not valid java name */
        public static /* synthetic */ void m743$r8$lambda$bRlfiPu5yr4okc8NGPMxoKPxmc(Builder builder, byte[] bArr, byte[] bArr2) {
            builder.getClass();
            if (bArr.length != bArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < bArr.length && builder.isEquals; i++) {
                builder.append(bArr[i], bArr2[i]);
            }
        }

        public Builder append(char c, char c2) {
            if (!this.isEquals) {
                return this;
            }
            this.isEquals = c == c2;
            return this;
        }

        public Builder append(final char[] cArr, final char[] cArr2) {
            nullSafeCompare(cArr, cArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.$r8$lambda$b2MmKTquHAzixsrkPNbAyNboluk(this.f$0, cArr, cArr2);
                }
            });
            return this;
        }

        public static /* synthetic */ void $r8$lambda$b2MmKTquHAzixsrkPNbAyNboluk(Builder builder, char[] cArr, char[] cArr2) {
            builder.getClass();
            if (cArr.length != cArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < cArr.length && builder.isEquals; i++) {
                builder.append(cArr[i], cArr2[i]);
            }
        }

        public Builder append(double d, double d2) {
            return !this.isEquals ? this : append(Double.doubleToLongBits(d), Double.doubleToLongBits(d2));
        }

        public Builder append(final double[] dArr, final double[] dArr2) {
            nullSafeCompare(dArr, dArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.$r8$lambda$VHgxLefisecRyJvzz0C7r7XFDUM(this.f$0, dArr, dArr2);
                }
            });
            return this;
        }

        public static /* synthetic */ void $r8$lambda$VHgxLefisecRyJvzz0C7r7XFDUM(Builder builder, double[] dArr, double[] dArr2) {
            builder.getClass();
            if (dArr.length != dArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < dArr.length && builder.isEquals; i++) {
                builder.append(dArr[i], dArr2[i]);
            }
        }

        public Builder append(float f, float f2) {
            return !this.isEquals ? this : append(Float.floatToIntBits(f), Float.floatToIntBits(f2));
        }

        public Builder append(final float[] fArr, final float[] fArr2) {
            nullSafeCompare(fArr, fArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.$r8$lambda$x1Yd7w5zEvZsPZAAvGcllFPKMnI(this.f$0, fArr, fArr2);
                }
            });
            return this;
        }

        public static /* synthetic */ void $r8$lambda$x1Yd7w5zEvZsPZAAvGcllFPKMnI(Builder builder, float[] fArr, float[] fArr2) {
            builder.getClass();
            if (fArr.length != fArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < fArr.length && builder.isEquals; i++) {
                builder.append(fArr[i], fArr2[i]);
            }
        }

        public Builder append(int i, int i2) {
            if (!this.isEquals) {
                return this;
            }
            this.isEquals = i == i2;
            return this;
        }

        public Builder append(final int[] iArr, final int[] iArr2) {
            nullSafeCompare(iArr, iArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.$r8$lambda$TNDsWlgCVJTMXIXq9ye8PWXgezw(this.f$0, iArr, iArr2);
                }
            });
            return this;
        }

        public static /* synthetic */ void $r8$lambda$TNDsWlgCVJTMXIXq9ye8PWXgezw(Builder builder, int[] iArr, int[] iArr2) {
            builder.getClass();
            if (iArr.length != iArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < iArr.length && builder.isEquals; i++) {
                builder.append(iArr[i], iArr2[i]);
            }
        }

        public Builder append(long j, long j2) {
            if (!this.isEquals) {
                return this;
            }
            this.isEquals = j == j2;
            return this;
        }

        public Builder append(final long[] jArr, final long[] jArr2) {
            nullSafeCompare(jArr, jArr2, new Runnable() { // from class: org.jivesoftware.smack.util.EqualsUtil$Builder$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    EqualsUtil.Builder.$r8$lambda$9simja28tn5jsyuB7XefXQtkBew(this.f$0, jArr, jArr2);
                }
            });
            return this;
        }

        public static /* synthetic */ void $r8$lambda$9simja28tn5jsyuB7XefXQtkBew(Builder builder, long[] jArr, long[] jArr2) {
            builder.getClass();
            if (jArr.length != jArr2.length) {
                builder.isEquals = false;
                return;
            }
            for (int i = 0; i < jArr.length && builder.isEquals; i++) {
                builder.append(jArr[i], jArr2[i]);
            }
        }
    }
}
