package x70;

import android.text.SpannableString;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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

        public c g() {
            return new c(this);
        }

        public a h(String str) {
            this.categoryName = str;
            return this;
        }
    }

    public String a() {
        String str = this.accessibilityFormattedPrice;
        if (str != null) {
            return str;
        }
        SpannableString spannableStringD = d();
        if (spannableStringD != null) {
            return spannableStringD.toString();
        }
        return null;
    }

    public String b() {
        return this.accessibilitySuffix;
    }

    public String c() {
        return this.categoryName;
    }

    public SpannableString d() {
        SpannableString spannableString = this.legendFormattedPrice;
        if (spannableString != null) {
            return spannableString;
        }
        if (this.priceValue != null) {
            return new SpannableString(this.priceValue);
        }
        return null;
    }

    public String e() {
        return this.priceValue;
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
