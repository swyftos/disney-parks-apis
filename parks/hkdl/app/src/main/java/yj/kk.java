package yj;

import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class kk {

    public static final class a extends kk {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        public final String toString() {
            return "Res(stringRes=" + this.a + ')';
        }
    }

    public static final class b extends kk {
        public final SpannableString a;

        public b(SpannableString spannableString) {
            Intrinsics.checkNotNullParameter(spannableString, "charSequence");
            this.a = spannableString;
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
            return "Text(charSequence=" + ((Object) this.a) + ')';
        }
    }
}
