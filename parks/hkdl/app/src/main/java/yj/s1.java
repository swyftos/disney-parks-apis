package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class s1 {

    public static final class a extends s1 {
        public static final a a = new a();
    }

    public static final class b extends s1 {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.a == ((b) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        public final String toString() {
            return "Icon(iconRes=" + this.a + ')';
        }
    }

    public static final class c extends s1 {
        public final int a;

        public c(int i) {
            this.a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.a == ((c) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        public final String toString() {
            return "Linear(progress=" + this.a + ')';
        }
    }
}
