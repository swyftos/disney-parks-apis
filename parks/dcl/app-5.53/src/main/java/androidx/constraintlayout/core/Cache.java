package androidx.constraintlayout.core;

import apptentive.com.android.encryption.KeyResolver23;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Cache {
    Pools$Pool<ArrayRow> arrayRowPool;
    SolverVariable[] mIndexedVariables;
    Pools$Pool<ArrayRow> optimizedArrayRowPool;
    Pools$Pool<SolverVariable> solverVariablePool;

    public Cache() {
        final int i = KeyResolver23.KEY_LENGTH;
        this.optimizedArrayRowPool = new Pools$Pool<T>(i) { // from class: androidx.constraintlayout.core.Pools$SimplePool
            private final Object[] mPool;
            private int mPoolSize;

            {
                if (i <= 0) {
                    throw new IllegalArgumentException("The max pool size must be > 0");
                }
                this.mPool = new Object[i];
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public T acquire() {
                int i2 = this.mPoolSize;
                if (i2 <= 0) {
                    return null;
                }
                int i3 = i2 - 1;
                Object[] objArr = this.mPool;
                T t = (T) objArr[i3];
                objArr[i3] = null;
                this.mPoolSize = i2 - 1;
                return t;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public boolean release(T t) {
                int i2 = this.mPoolSize;
                Object[] objArr = this.mPool;
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = t;
                this.mPoolSize = i2 + 1;
                return true;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public void releaseAll(T[] tArr, int i2) {
                if (i2 > tArr.length) {
                    i2 = tArr.length;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    T t = tArr[i3];
                    int i4 = this.mPoolSize;
                    Object[] objArr = this.mPool;
                    if (i4 < objArr.length) {
                        objArr[i4] = t;
                        this.mPoolSize = i4 + 1;
                    }
                }
            }
        };
        this.arrayRowPool = new Pools$Pool<T>(i) { // from class: androidx.constraintlayout.core.Pools$SimplePool
            private final Object[] mPool;
            private int mPoolSize;

            {
                if (i <= 0) {
                    throw new IllegalArgumentException("The max pool size must be > 0");
                }
                this.mPool = new Object[i];
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public T acquire() {
                int i2 = this.mPoolSize;
                if (i2 <= 0) {
                    return null;
                }
                int i3 = i2 - 1;
                Object[] objArr = this.mPool;
                T t = (T) objArr[i3];
                objArr[i3] = null;
                this.mPoolSize = i2 - 1;
                return t;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public boolean release(T t) {
                int i2 = this.mPoolSize;
                Object[] objArr = this.mPool;
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = t;
                this.mPoolSize = i2 + 1;
                return true;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public void releaseAll(T[] tArr, int i2) {
                if (i2 > tArr.length) {
                    i2 = tArr.length;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    T t = tArr[i3];
                    int i4 = this.mPoolSize;
                    Object[] objArr = this.mPool;
                    if (i4 < objArr.length) {
                        objArr[i4] = t;
                        this.mPoolSize = i4 + 1;
                    }
                }
            }
        };
        this.solverVariablePool = new Pools$Pool<T>(i) { // from class: androidx.constraintlayout.core.Pools$SimplePool
            private final Object[] mPool;
            private int mPoolSize;

            {
                if (i <= 0) {
                    throw new IllegalArgumentException("The max pool size must be > 0");
                }
                this.mPool = new Object[i];
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public T acquire() {
                int i2 = this.mPoolSize;
                if (i2 <= 0) {
                    return null;
                }
                int i3 = i2 - 1;
                Object[] objArr = this.mPool;
                T t = (T) objArr[i3];
                objArr[i3] = null;
                this.mPoolSize = i2 - 1;
                return t;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public boolean release(T t) {
                int i2 = this.mPoolSize;
                Object[] objArr = this.mPool;
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = t;
                this.mPoolSize = i2 + 1;
                return true;
            }

            @Override // androidx.constraintlayout.core.Pools$Pool
            public void releaseAll(T[] tArr, int i2) {
                if (i2 > tArr.length) {
                    i2 = tArr.length;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    T t = tArr[i3];
                    int i4 = this.mPoolSize;
                    Object[] objArr = this.mPool;
                    if (i4 < objArr.length) {
                        objArr[i4] = t;
                        this.mPoolSize = i4 + 1;
                    }
                }
            }
        };
        this.mIndexedVariables = new SolverVariable[32];
    }
}
