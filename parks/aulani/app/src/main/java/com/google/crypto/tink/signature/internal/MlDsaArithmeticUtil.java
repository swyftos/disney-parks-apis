package com.google.crypto.tink.signature.internal;

import java.lang.reflect.Array;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final class MlDsaArithmeticUtil {
    private MlDsaArithmeticUtil() {
    }

    static final class MatrixTq {
        final RingTq[][] matrix;

        MatrixTq(int k, int l) throws GeneralSecurityException {
            if ((k != 6 || l != 5) && (k != 8 || l != 7)) {
                throw new GeneralSecurityException("Wrong size of the ML-DSA matrix: k=" + k + ", l=" + l);
            }
            this.matrix = (RingTq[][]) Array.newInstance((Class<?>) RingTq.class, k, l);
            for (int i = 0; i < k; i++) {
                for (int i2 = 0; i2 < l; i2++) {
                    this.matrix[i][i2] = new RingTq();
                }
            }
        }

        VectorTq multiplyVector(VectorTq other) throws GeneralSecurityException {
            if (this.matrix[0].length != other.vector.length) {
                throw new GeneralSecurityException("Invalid parameters for matrix multiplication: matrix size (" + this.matrix.length + ", " + this.matrix[0].length + "), vector size " + other.vector.length);
            }
            VectorTq vectorTq = new VectorTq(this.matrix.length);
            for (int i = 0; i < this.matrix.length; i++) {
                for (int i2 = 0; i2 < other.vector.length; i2++) {
                    vectorTq.vector[i] = vectorTq.vector[i].plus(this.matrix[i][i2].multiply(other.vector[i2]));
                }
            }
            return vectorTq;
        }
    }

    static final class VectorTq {
        final RingTq[] vector;

        VectorTq(int l) {
            this.vector = new RingTq[l];
            for (int i = 0; i < l; i++) {
                this.vector[i] = new RingTq();
            }
        }
    }

    static final class RingTq {
        final RingZq[] vector = new RingZq[256];

        RingTq() {
            for (int i = 0; i < 256; i++) {
                this.vector[i] = new RingZq(0);
            }
        }

        static RingTq copyFromPolynomial(PolyRq polynomial) {
            RingTq ringTq = new RingTq();
            System.arraycopy(polynomial.polynomial, 0, ringTq.vector, 0, 256);
            return ringTq;
        }

        RingTq plus(RingTq other) {
            RingTq ringTq = new RingTq();
            for (int i = 0; i < 256; i++) {
                ringTq.vector[i] = this.vector[i].plus(other.vector[i]);
            }
            return ringTq;
        }

        RingTq multiply(RingTq other) {
            RingTq ringTq = new RingTq();
            for (int i = 0; i < 256; i++) {
                ringTq.vector[i] = this.vector[i].multiply(other.vector[i]);
            }
            return ringTq;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o instanceof RingTq) {
                return Arrays.equals(this.vector, ((RingTq) o).vector);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.vector);
        }
    }

    static final class VectorRqPair {
        VectorRq s1;
        VectorRq s2;

        VectorRqPair(int l1, int l2) {
            this.s1 = new VectorRq(l1);
            this.s2 = new VectorRq(l2);
        }
    }

    static final class VectorRq {
        final PolyRq[] vector;

        VectorRq(int l) {
            this.vector = new PolyRq[l];
            for (int i = 0; i < l; i++) {
                this.vector[i] = new PolyRq();
            }
        }
    }

    static final class PolyRqPair {
        final PolyRq t0Bold;
        final PolyRq t1Bold;

        PolyRqPair(PolyRq t1Bold, PolyRq t0Bold) {
            this.t1Bold = t1Bold;
            this.t0Bold = t0Bold;
        }
    }

    static final class PolyRq {
        final RingZq[] polynomial = new RingZq[256];

        static PolyRq copyFromVector(RingTq vector) {
            PolyRq polyRq = new PolyRq();
            System.arraycopy(vector.vector, 0, polyRq.polynomial, 0, 256);
            return polyRq;
        }

        PolyRq() {
            for (int i = 0; i < 256; i++) {
                this.polynomial[i] = new RingZq(0);
            }
        }

        PolyRq plus(PolyRq other) {
            PolyRq polyRq = new PolyRq();
            for (int i = 0; i < 256; i++) {
                polyRq.polynomial[i] = this.polynomial[i].plus(other.polynomial[i]);
            }
            return polyRq;
        }

        PolyRqPair power2Round() {
            PolyRq polyRq = new PolyRq();
            PolyRq polyRq2 = new PolyRq();
            for (int i = 0; i < 256; i++) {
                RingZqPair ringZqPairPower2Round = this.polynomial[i].power2Round();
                polyRq.polynomial[i] = ringZqPairPower2Round.r1;
                polyRq2.polynomial[i] = ringZqPairPower2Round.r0;
            }
            return new PolyRqPair(polyRq, polyRq2);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o instanceof PolyRq) {
                return Arrays.equals(this.polynomial, ((PolyRq) o).polynomial);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.polynomial);
        }
    }

    static final class RingZqPair {
        final RingZq r0;
        final RingZq r1;

        RingZqPair(int r1, int r0) {
            this.r1 = new RingZq(r1);
            this.r0 = new RingZq(r0);
        }
    }

    static final class RingZq {
        static final RingZq INVALID = new RingZq(-1);
        static final int Q = 8380417;
        final int r;

        RingZq(int r) {
            RingZq ringZq;
            if ((r < 0 || r >= Q) && (ringZq = INVALID) != null) {
                this.r = ringZq.r;
            } else {
                this.r = r;
            }
        }

        RingZq plus(RingZq other) {
            return new RingZq((this.r + other.r) % Q);
        }

        RingZq minus(RingZq other) {
            return new RingZq(((this.r - other.r) + Q) % Q);
        }

        RingZq multiply(RingZq other) {
            return new RingZq((int) ((((long) this.r) * ((long) other.r)) % 8380417));
        }

        RingZq negative() {
            return new RingZq((Q - this.r) % Q);
        }

        RingZqPair power2Round() {
            int i = this.r % Q;
            int i2 = (((i + 4095) & 8191) - (-8376322)) % Q;
            return new RingZqPair((((i - i2) + Q) % Q) >> 13, i2);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            return (o instanceof RingZq) && this.r == ((RingZq) o).r;
        }

        public int hashCode() {
            return Integer.hashCode(this.r);
        }
    }
}
