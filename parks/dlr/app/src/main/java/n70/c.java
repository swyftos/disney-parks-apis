package n70;

import android.text.SpannableString;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class c {
    private String accessibilityFormattedPrice;
    private String accessibilitySuffix;
    private int boxBackground;
    private String categoryName;
    private SpannableString legendFormattedPrice;
    private String priceValue;

    public static class a {
        private String accessibilityFormattedPrice;
        private String accessibilitySuffix;
        private int boxBackground;
        private String categoryName;
        private SpannableString legendFormattedPrice;
        private String priceValue;

        public a g(String str) {
            this.accessibilityFormattedPrice = str;
            return this;
        }

        public a h(String str) {
            this.accessibilitySuffix = str;
            return this;
        }

        public c i() {
            return new c(this);
        }

        public a j(String str) {
            this.categoryName = str;
            return this;
        }

        public a k(SpannableString spannableString) {
            this.legendFormattedPrice = spannableString;
            return this;
        }

        public a l(int i) {
            this.boxBackground = i;
            return this;
        }
    }

    public String a() {
        String str = this.accessibilityFormattedPrice;
        if (str != null) {
            return str;
        }
        SpannableString spannableStringE = e();
        if (spannableStringE != null) {
            return spannableStringE.toString();
        }
        return null;
    }

    public String b() {
        return this.accessibilitySuffix;
    }

    public int c() {
        return this.boxBackground;
    }

    public String d() {
        return this.categoryName;
    }

    public SpannableString e() {
        SpannableString spannableString = this.legendFormattedPrice;
        if (spannableString != null) {
            return spannableString;
        }
        if (this.priceValue != null) {
            return new SpannableString(this.priceValue);
        }
        return null;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str2 = this.categoryName;
        return (str2 == null || str2.equals(cVar.categoryName)) && ((str = this.priceValue) == null || str.equals(cVar.priceValue));
    }

    public String f() {
        return this.priceValue;
    }

    public int hashCode() {
        return Objects.hash(this.categoryName, this.priceValue);
    }

    private c() {
    }

    private c(a aVar) {
        this.categoryName = aVar.categoryName;
        this.priceValue = aVar.priceValue;
        this.legendFormattedPrice = aVar.legendFormattedPrice;
        this.accessibilityFormattedPrice = aVar.accessibilityFormattedPrice;
        this.accessibilitySuffix = aVar.accessibilitySuffix;
        this.boxBackground = aVar.boxBackground;
    }
}
