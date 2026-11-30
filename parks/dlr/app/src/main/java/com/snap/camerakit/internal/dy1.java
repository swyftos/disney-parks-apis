package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dy1 {
    public static final my5 h = new jq();
    public Integer a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public h91 g = h91.f;

    public final int a(int i) {
        return this.g.a(i).a(-1);
    }

    public final int b(long j) {
        h91 h91Var = this.g;
        long j2 = this.d;
        h91Var.getClass();
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i = h91Var.d;
            while (i < h91Var.a) {
                if (h91Var.a(i).a == Long.MIN_VALUE || h91Var.a(i).a > j) {
                    kz0 kz0VarA = h91Var.a(i);
                    if (kz0VarA.b == -1 || kz0VarA.a(-1) < kz0VarA.b) {
                        break;
                    }
                }
                i++;
            }
            if (i < h91Var.a) {
                return i;
            }
        }
        return -1;
    }

    public final long c(int i, int i2) {
        kz0 kz0VarA = this.g.a(i);
        if (kz0VarA.b != -1) {
            return kz0VarA.e[i2];
        }
        return -9223372036854775807L;
    }

    public final dy1 d(Integer num, Object obj, int i, long j, long j2, h91 h91Var, boolean z) {
        this.a = num;
        this.b = obj;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.g = h91Var;
        this.f = z;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dy1.class.equals(obj.getClass())) {
            dy1 dy1Var = (dy1) obj;
            if (up3.p(this.a, dy1Var.a) && up3.p(this.b, dy1Var.b) && this.c == dy1Var.c && this.d == dy1Var.d && this.e == dy1Var.e && this.f == dy1Var.f && up3.p(this.g, dy1Var.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) + n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER) * 31;
        Object obj = this.b;
        int iHashCode2 = (((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return this.g.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
