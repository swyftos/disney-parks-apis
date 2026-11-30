package com.disney.wdpro.ma.das.services.format;

import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/i18n/a;", "Lkotlin/Function0;", "Ljava/util/Locale;", "fallback", "toDisplayLocale", "(Lcom/disney/wdpro/commons/i18n/a;Lkotlin/jvm/functions/Function0;)Ljava/util/Locale;", "Lkotlin/ranges/IntRange;", "ISO_639_LENGTHS", "Lkotlin/ranges/IntRange;", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "isoCountries$delegate", "Lkotlin/Lazy;", "getIsoCountries", "()Ljava/util/Set;", "isoCountries", "ma-das-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocaleDisplayLocaleKt {

    @NotNull
    private static final IntRange ISO_639_LENGTHS = new IntRange(2, 3);

    @NotNull
    private static final Lazy isoCountries$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.services.format.a
        public final Object invoke() {
            return DisneyLocaleDisplayLocaleKt.isoCountries_delegate$lambda$0();
        }
    });

    private static final Set<String> getIsoCountries() {
        return (Set) isoCountries$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set isoCountries_delegate$lambda$0() {
        String[] iSOCountries = Locale.getISOCountries();
        Intrinsics.checkNotNullExpressionValue(iSOCountries, "getISOCountries(...)");
        return ArraysKt.toSet(iSOCountries);
    }

    @NotNull
    public static final Locale toDisplayLocale(@NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull Function0<Locale> function0) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(function0, "fallback");
        String strA = aVar.a();
        String str = _UrlKt.FRAGMENT_ENCODE_SET;
        if (strA == null) {
            strA = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(StringsKt.replace$default(StringsKt.trim(strA).toString(), '_', '-', false, 4, (Object) null));
        IntRange intRange = ISO_639_LENGTHS;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int length = localeForLanguageTag.getLanguage().length();
        if (first > length || length > last) {
            aVar.a();
            aVar.c();
            return (Locale) function0.invoke();
        }
        String country = localeForLanguageTag.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        if (country.length() > 0) {
            Intrinsics.checkNotNull(localeForLanguageTag);
            return localeForLanguageTag;
        }
        String strC = aVar.c();
        if (strC != null) {
            str = strC;
        }
        String string = StringsKt.trim(str).toString();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!getIsoCountries().contains(upperCase)) {
            Intrinsics.checkNotNull(localeForLanguageTag);
            return localeForLanguageTag;
        }
        Locale localeBuild = new Locale.Builder().setLocale(localeForLanguageTag).setRegion(upperCase).build();
        Intrinsics.checkNotNull(localeBuild);
        return localeBuild;
    }

    public static /* synthetic */ Locale toDisplayLocale$default(com.disney.wdpro.commons.i18n.a aVar, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.ma.das.services.format.b
                public final Object invoke() {
                    return Locale.getDefault();
                }
            };
        }
        return toDisplayLocale(aVar, function0);
    }
}
