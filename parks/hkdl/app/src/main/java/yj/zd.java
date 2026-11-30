package yj;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class zd extends l6 {

    public static final class a extends zd {
        public final View a;

        public a(View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // yj.zd
        public final View a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "LongHorizontal(scrollContainer=" + this.a + ')';
        }
    }

    public static final class b extends zd {
        public final View a;

        public b(View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // yj.zd
        public final View a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "LongVertical(scrollContainer=" + this.a + ')';
        }
    }

    public static final class c extends zd {
        public final View a;

        public c(View view) {
            Intrinsics.checkNotNullParameter(view, "scrollContainer");
            this.a = view;
        }

        @Override // yj.zd
        public final View a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "LongVerticalHorizontal(scrollContainer=" + this.a + ')';
        }
    }

    public abstract View a();
}
