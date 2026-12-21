package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2607l {

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.l$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f26751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f26752b;

        /* synthetic */ a(Object obj, N n10) {
            C2608m.l(obj);
            this.f26752b = obj;
            this.f26751a = new ArrayList();
        }

        public a a(String str, Object obj) {
            C2608m.l(str);
            this.f26751a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f26752b.getClass().getSimpleName());
            sb2.append('{');
            int size = this.f26751a.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) this.f26751a.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
