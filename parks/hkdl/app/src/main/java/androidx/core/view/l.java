package androidx.core.view;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l f7574b = new l("", 0, 0, 1.0f, 0, 0, 0, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f7575a;

    private interface a {
    }

    private static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f7577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f7580e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f7581f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7582g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f7583h;

        b(String str, int i6, int i7, float f6, int i8, int i9, int i10, float f7) {
            this.f7576a = str;
            this.f7578c = i6;
            this.f7579d = i7;
            this.f7577b = f6;
            this.f7580e = i8;
            this.f7581f = i9;
            this.f7582g = i10;
            this.f7583h = f7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f7576a, bVar.f7576a) && this.f7578c == bVar.f7578c && this.f7579d == bVar.f7579d && this.f7577b == bVar.f7577b && this.f7580e == bVar.f7580e && this.f7581f == bVar.f7581f && this.f7582g == bVar.f7582g && this.f7583h == bVar.f7583h;
        }

        public int hashCode() {
            return Objects.hash(this.f7576a, Integer.valueOf(this.f7578c), Integer.valueOf(this.f7579d), Float.valueOf(this.f7577b), Integer.valueOf(this.f7580e), Integer.valueOf(this.f7581f), Integer.valueOf(this.f7582g), Float.valueOf(this.f7583h));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("DisplayShapeCompat{ spec=");
            String str = this.f7576a;
            sb.append(str != null ? Integer.valueOf(str.hashCode()) : "null");
            sb.append(" displayWidth=");
            sb.append(this.f7578c);
            sb.append(" displayHeight=");
            sb.append(this.f7579d);
            sb.append(" physicalPixelDisplaySizeRatio=");
            sb.append(this.f7577b);
            sb.append(" rotation=");
            sb.append(this.f7580e);
            sb.append(" offsetX=");
            sb.append(this.f7581f);
            sb.append(" offsetY=");
            sb.append(this.f7582g);
            sb.append(" scale=");
            sb.append(this.f7583h);
            sb.append("}");
            return sb.toString();
        }
    }

    private l(String str, int i6, int i7, float f6, int i8, int i9, int i10, float f7) {
        this.f7575a = new b(str, i6, i7, f6, i8, i9, i10, f7);
    }

    public static l a(int i6, int i7, boolean z6, int i8, int i9, int i10, int i11) {
        return new l(b(i6, i7, z6, i8, i9, i10, i11), i6, i7, 1.0f, 0, 0, 0, 1.0f);
    }

    private static String b(int i6, int i7, boolean z6, int i8, int i9, int i10, int i11) {
        if (z6) {
            int i12 = i6 / 2;
            int i13 = i7 / 2;
            return "M0," + i13 + " A" + i12 + "," + i13 + " 0 1,1 " + i6 + "," + i13 + " A" + i12 + "," + i13 + " 0 1,1 0," + i13 + " Z";
        }
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(i6 / 2, i7 / 2);
        int iMin2 = Math.min(iMin, i8);
        int iMin3 = Math.min(iMin, i9);
        int iMin4 = Math.min(iMin, i10);
        int iMin5 = Math.min(iMin, i11);
        sb.append("M ");
        sb.append(iMin2);
        sb.append(",0");
        sb.append(" L ");
        sb.append(i6 - iMin3);
        sb.append(",0");
        if (iMin3 > 0) {
            sb.append(" A ");
            sb.append(iMin3);
            sb.append(",");
            sb.append(iMin3);
            sb.append(" 0 0,1 ");
            sb.append(i6);
            sb.append(",");
            sb.append(iMin3);
        }
        sb.append(" L ");
        sb.append(i6);
        sb.append(",");
        sb.append(i7 - iMin4);
        if (iMin4 > 0) {
            sb.append(" A ");
            sb.append(iMin4);
            sb.append(",");
            sb.append(iMin4);
            sb.append(" 0 0,1 ");
            sb.append(i6 - iMin4);
            sb.append(",");
            sb.append(i7);
        }
        sb.append(" L ");
        sb.append(iMin5);
        sb.append(",");
        sb.append(i7);
        if (iMin5 > 0) {
            sb.append(" A ");
            sb.append(iMin5);
            sb.append(",");
            sb.append(iMin5);
            sb.append(" 0 0,1 ");
            sb.append(0);
            sb.append(",");
            sb.append(i7 - iMin5);
        }
        if (iMin2 > 0) {
            sb.append(" L ");
            sb.append(0);
            sb.append(",");
            sb.append(iMin2);
            sb.append(" A ");
            sb.append(iMin2);
            sb.append(",");
            sb.append(iMin2);
            sb.append(" 0 0,1 ");
            sb.append(iMin2);
            sb.append(",");
            sb.append(0);
        }
        sb.append(" Z");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return Objects.equals(this.f7575a, ((l) obj).f7575a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f7575a);
    }

    public String toString() {
        return this.f7575a.toString();
    }
}
