package co.ujet.android.app.call.regionCode;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/regionCode/Country;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class Country {
    public final String a;
    public final String b;
    public final String c;
    public String d;

    public Country(String countryCode, String regionCode, String name) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(regionCode, "regionCode");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = regionCode;
        this.b = name;
        this.c = "+" + countryCode;
    }

    public final String a() {
        int iCodePointAt = Character.codePointAt(this.a, 0) - (-127397);
        int iCodePointAt2 = Character.codePointAt(this.a, 1) - (-127397);
        char[] chars = Character.toChars(iCodePointAt);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(firstLetter)");
        String str = new String(chars);
        char[] chars2 = Character.toChars(iCodePointAt2);
        Intrinsics.checkNotNullExpressionValue(chars2, "toChars(secondLetter)");
        return str + new String(chars2);
    }

    public final String b() {
        return a() + " " + this.b;
    }
}
