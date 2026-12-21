package co.ujet.android.app.call.regionCode;

import co.ujet.android.data.LocalRepository;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodePresenter;", "Lco/ujet/android/app/call/regionCode/RegionCodeContract$Presenter;", "CountryFactory", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nRegionCodePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionCodePresenter.kt\nco/ujet/android/app/call/regionCode/RegionCodePresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n1863#2,2:110\n*S KotlinDebug\n*F\n+ 1 RegionCodePresenter.kt\nco/ujet/android/app/call/regionCode/RegionCodePresenter\n*L\n87#1:110,2\n*E\n"})
public final class RegionCodePresenter implements RegionCodeContract.Presenter {
    public final RegionCodeContract.View a;
    public final ArrayList b;
    public final ArrayList c;
    public final PhoneNumberUtil d;
    public boolean e;
    public String f;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodePresenter$CountryFactory;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class CountryFactory {
        public final String a;
        public final Locale b;
        public final /* synthetic */ RegionCodePresenter c;

        public CountryFactory(RegionCodePresenter regionCodePresenter, String str) {
            Intrinsics.checkNotNullParameter(str, "language");
            this.c = regionCodePresenter;
            this.a = str;
            this.b = new Locale(str, "");
        }
    }

    public RegionCodePresenter(LocalRepository localRepository, RegionCodeContract.View view) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance();
        this.d = phoneNumberUtil;
        String country = Locale.getDefault().getCountry();
        String userPreferredLanguage = localRepository.getUserPreferredLanguage();
        Intrinsics.checkNotNullExpressionValue(userPreferredLanguage, "language");
        CountryFactory countryFactory = new CountryFactory(this, userPreferredLanguage);
        ArrayList arrayList = new ArrayList();
        Country country2 = null;
        for (String str : phoneNumberUtil.getSupportedRegions()) {
            Intrinsics.checkNotNullExpressionValue(str, "region");
            Intrinsics.checkNotNullParameter(str, "region");
            String strValueOf = String.valueOf(countryFactory.c.d.getCountryCodeForRegion(str));
            String displayCountry = new Locale(countryFactory.a, str).getDisplayCountry(countryFactory.b);
            Intrinsics.checkNotNullExpressionValue(displayCountry, "countryName");
            arrayList.add(new Country(strValueOf, str, displayCountry));
            if (Intrinsics.areEqual(str, country)) {
                Intrinsics.checkNotNullParameter(str, "region");
                String strValueOf2 = String.valueOf(countryFactory.c.d.getCountryCodeForRegion(str));
                String displayCountry2 = new Locale(countryFactory.a, str).getDisplayCountry(countryFactory.b);
                Intrinsics.checkNotNullExpressionValue(displayCountry2, "countryName");
                country2 = new Country(strValueOf2, str, displayCountry2);
            }
        }
        Collections.sort(arrayList, new Comparator<Country>() { // from class: co.ujet.android.app.call.regionCode.RegionCodePresenter$updateSupportedCountries$1
            public final Collator a = Collator.getInstance(Locale.US);

            @Override // java.util.Comparator
            public final int compare(Country country3, Country country4) {
                Country country5 = country3;
                Country country6 = country4;
                return this.a.compare(country5 != null ? country5.b : null, country6 != null ? country6.b : null);
            }
        });
        this.c = new ArrayList(arrayList);
        if (country2 != null) {
            arrayList.add(0, country2);
            arrayList.add(1, null);
        }
        this.b = arrayList;
    }

    public final void a(Country country) {
        Intrinsics.checkNotNullParameter(country, "country");
        if (this.a.isActive()) {
            this.a.A(country.a);
            this.a.a();
        }
    }

    public final void a(String str) {
        List<Country> listFilterNotNull;
        this.f = str;
        if (this.e) {
            if (str == null || str.length() == 0) {
                if (this.a.isActive()) {
                    RegionCodeContract.View view = this.a;
                    ArrayList arrayList = this.b;
                    if (arrayList == null) {
                        return;
                    }
                    view.a(arrayList);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strReplace = new Regex("\\s").replace(lowerCase, "");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = this.c;
            if (arrayList3 != null && (listFilterNotNull = CollectionsKt.filterNotNull(arrayList3)) != null) {
                for (Country country : listFilterNotNull) {
                    if (country.d == null) {
                        String str2 = country.b;
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        String lowerCase2 = str2.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        country.d = lowerCase2;
                        country.d = lowerCase2 != null ? new Regex("\\s").replace(lowerCase2, "") : null;
                    }
                    String str3 = country.d;
                    if (str3 == null) {
                        str3 = country.b;
                    }
                    if (StringsKt.contains$default(str3, strReplace, false, 2, (Object) null)) {
                        arrayList2.add(country);
                    }
                }
            }
            if (this.a.isActive()) {
                this.a.a(arrayList2);
            }
        }
    }

    public final void a() {
        this.e = true;
        String str = this.f;
        if (str != null) {
            a(str);
            return;
        }
        if (this.a.isActive()) {
            RegionCodeContract.View view = this.a;
            ArrayList arrayList = this.c;
            if (arrayList == null) {
                return;
            }
            view.a(arrayList);
        }
    }
}
