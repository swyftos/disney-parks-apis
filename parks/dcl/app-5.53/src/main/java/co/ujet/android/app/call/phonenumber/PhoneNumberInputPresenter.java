package co.ujet.android.app.call.phonenumber;

import android.content.Context;
import android.text.Editable;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate;
import co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate;
import co.ujet.android.app.call.phonenumber.callCreate.ScheduledCallCreateDelegate;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.device.usecase.GetPhoneNumber;
import co.ujet.android.clean.domain.device.usecase.SavePhoneNumber;
import co.ujet.android.clean.domain.enduser.usecase.GetEndUser;
import co.ujet.android.clean.domain.inappivrcall.usecase.InformInAppIvrCall;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.device.PhoneNumber;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.libs.logger.Logger;
import com.google.i18n.phonenumbers.AsYouTypeFormatter;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/phonenumber/PhoneNumberInputPresenter;", "Lco/ujet/android/app/call/phonenumber/PhoneNumberInputContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhoneNumberInputPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneNumberInputPresenter.kt\nco/ujet/android/app/call/phonenumber/PhoneNumberInputPresenter\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,420:1\n434#2:421\n507#2,5:422\n*S KotlinDebug\n*F\n+ 1 PhoneNumberInputPresenter.kt\nco/ujet/android/app/call/phonenumber/PhoneNumberInputPresenter\n*L\n313#1:421\n313#1:422,5\n*E\n"})
public final class PhoneNumberInputPresenter implements PhoneNumberInputContract.Presenter {
    public final Context a;
    public final UjetContext b;
    public final LocalRepository c;
    public final CallCreateType d;
    public final String e;
    public final Date f;
    public final PhoneNumberInputContract.View g;
    public final UseCaseHandler h;
    public final SavePhoneNumber i;
    public final GetPhoneNumber j;
    public final GetSelectedMenu k;
    public final GetEndUser l;
    public final CallCreateDelegate m;
    public String n;
    public String o;
    public String p;
    public String q;
    public Integer r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public PhoneNumber w;
    public final PhoneNumberUtil x;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CallCreateType.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PhoneNumberInputPresenter(FragmentActivity fragmentActivity, UjetContext ujetContext, LocalRepository localRepository, ApiManager apiManager, CallCreateType callCreateType, String str, String str2, Date date, PhoneNumberInputContract.View view, UseCaseHandler useCaseHandler, SavePhoneNumber savePhoneNumber, GetPhoneNumber getPhoneNumber, GetCompany getCompany, GetSelectedMenuId getSelectedMenuId, GetSelectedMenu getSelectedMenu, GetEndUser getEndUser, ChooseLanguage chooseLanguage, InformInAppIvrCall informInAppIvrCall) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(callCreateType, "callCreateType");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(savePhoneNumber, "savePhoneNumber");
        Intrinsics.checkNotNullParameter(getPhoneNumber, "getPhoneNumber");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getSelectedMenuId, "getSelectedMenuId");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        Intrinsics.checkNotNullParameter(getEndUser, "getEndUser");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(informInAppIvrCall, "informInAppIvrCall");
        this.a = fragmentActivity;
        this.b = ujetContext;
        this.c = localRepository;
        this.d = callCreateType;
        this.e = str;
        this.f = date;
        this.g = view;
        this.h = useCaseHandler;
        this.i = savePhoneNumber;
        this.j = getPhoneNumber;
        this.k = getSelectedMenu;
        this.l = getEndUser;
        this.x = PhoneNumberUtil.getInstance();
        int iOrdinal = callCreateType.ordinal();
        this.m = iOrdinal != 1 ? iOrdinal != 2 ? null : new InAppIvrCallCreateDelegate(fragmentActivity, ujetContext, useCaseHandler, getCompany, getSelectedMenuId, informInAppIvrCall, chooseLanguage, view, str2) : new ScheduledCallCreateDelegate(fragmentActivity, ujetContext, apiManager, localRepository, view, useCaseHandler, chooseLanguage, getSelectedMenuId, str2);
    }

    public final void a() {
        String str;
        PhoneNumber phoneNumber;
        String str2;
        PhoneNumber phoneNumber2 = this.w;
        if (phoneNumber2 != null && (str2 = this.n) != null && Intrinsics.areEqual(str2, phoneNumber2.c())) {
            PhoneNumber phoneNumber3 = this.w;
            this.p = phoneNumber3 != null ? phoneNumber3.b() : null;
            this.o = String.valueOf(PhoneNumberUtil.getInstance().getCountryCodeForRegion(this.n));
        }
        if (this.n == null && (phoneNumber = this.w) != null) {
            this.n = phoneNumber.c();
            PhoneNumber phoneNumber4 = this.w;
            this.p = phoneNumber4 != null ? phoneNumber4.b() : null;
            this.o = String.valueOf(PhoneNumberUtil.getInstance().getCountryCodeForRegion(this.n));
        }
        String str3 = this.p;
        if ((str3 == null || str3.length() == 0) && (str = this.s) != null && str.length() != 0) {
            this.p = this.s;
        }
        String str4 = this.n;
        if (str4 == null || str4.length() == 0) {
            String country = Locale.getDefault().getCountry();
            this.n = country;
            if (country == null || country.length() == 0) {
                this.n = Locale.US.getCountry();
            }
            this.o = String.valueOf(PhoneNumberUtil.getInstance().getCountryCodeForRegion(this.n));
        }
        String str5 = this.o;
        if (str5 != null && str5.length() != 0 && this.g.isActive()) {
            this.g.p("+" + this.o);
        }
        b();
        try {
            String str6 = this.x.format(this.x.parse(this.p, this.n), PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL);
            Intrinsics.checkNotNullExpressionValue(str6, "phoneNumberUtil.format(_…oneNumber, INTERNATIONAL)");
            this.p = new Regex("[- ]").replaceFirst(StringsKt.replace$default(str6, "+" + this.o, "", false, 4, (Object) null), "");
        } catch (NumberParseException unused) {
        }
        String str7 = this.p;
        String str8 = str7 != null ? str7 : "";
        if (this.g.isActive()) {
            this.g.x(str8);
        }
        try {
            PhoneNumberUtil phoneNumberUtil = this.x;
            boolean zIsValidNumber = phoneNumberUtil.isValidNumber(phoneNumberUtil.parse(str8, this.n));
            if (this.g.isActive()) {
                this.g.b(zIsValidNumber);
            }
        } catch (NumberParseException unused2) {
        }
    }

    public final void b() {
        PhoneNumberUtil.PhoneNumberType phoneNumberType = PhoneNumberUtil.PhoneNumberType.MOBILE;
        if (Intrinsics.areEqual(this.n, "TA")) {
            phoneNumberType = PhoneNumberUtil.PhoneNumberType.FIXED_LINE;
        }
        String str = this.x.format(this.x.getExampleNumberForType(this.n, phoneNumberType), PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL);
        Intrinsics.checkNotNullExpressionValue(str, "fullPhoneNumber");
        String strReplaceFirst = new Regex("[- ]").replaceFirst(StringsKt.replace$default(str, "+" + this.o, "", false, 4, (Object) null), "");
        StringBuilder sb = new StringBuilder();
        int length = strReplaceFirst.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strReplaceFirst.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.r = Integer.valueOf(string.length());
        if (this.g.isActive()) {
            this.g.J(strReplaceFirst);
        }
    }

    public final void c() {
        RateRepository rateRepository = this.c.getRateRepository();
        if (rateRepository.a.getBoolean("co.ujet.android.rate.possible", false)) {
            Communication communicationC = rateRepository.c();
            if (communicationC != null ? Intrinsics.areEqual(communicationC.getSurveyEnabled(), Boolean.TRUE) : false) {
                rateRepository.c(false);
                rateRepository.d();
                this.g.b();
            } else if (rateRepository.b()) {
                this.g.j();
            }
        }
    }

    public final void d() {
        CallCreateDelegate callCreateDelegate = this.m;
        if (callCreateDelegate != null) {
            callCreateDelegate.a();
            this.h.a(this.l, new GetEndUser.RequestValues(), new UseCase.UseCaseCallback<GetEndUser.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputPresenter$getEndUserDetails$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetEndUser.ResponseValue responseValue = (GetEndUser.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    this.a.s = responseValue.a.e();
                    PhoneNumberInputPresenter phoneNumberInputPresenter = this.a;
                    phoneNumberInputPresenter.t = true;
                    if (phoneNumberInputPresenter.u) {
                        phoneNumberInputPresenter.a();
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    PhoneNumberInputPresenter phoneNumberInputPresenter = this.a;
                    phoneNumberInputPresenter.t = true;
                    if (phoneNumberInputPresenter.u) {
                        phoneNumberInputPresenter.a();
                    }
                }
            });
            this.h.b(this.j, new GetPhoneNumber.RequestValues(), new UseCase.UseCaseCallback<GetPhoneNumber.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputPresenter$getSavedPhoneNumber$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetPhoneNumber.ResponseValue responseValue = (GetPhoneNumber.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    PhoneNumberInputPresenter phoneNumberInputPresenter = this.a;
                    phoneNumberInputPresenter.w = responseValue.a;
                    phoneNumberInputPresenter.u = true;
                    if (phoneNumberInputPresenter.t) {
                        phoneNumberInputPresenter.a();
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    PhoneNumberInputPresenter phoneNumberInputPresenter = this.a;
                    phoneNumberInputPresenter.u = true;
                    if (phoneNumberInputPresenter.t) {
                        phoneNumberInputPresenter.a();
                    }
                }
            });
            this.h.b(this.k, new GetSelectedMenu.RequestValues(this.b.c), new EmptyUseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputPresenter$getRecordingPermitted$1
                @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    boolean zAreEqual;
                    GetSelectedMenu.ResponseValue responseValue = (GetSelectedMenu.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    String recordingOption = responseValue.a.getRecordingOption();
                    if (recordingOption == null || recordingOption.length() == 0) {
                        this.a.v = false;
                        zAreEqual = false;
                    } else {
                        this.a.v = Intrinsics.areEqual("record_ask_user", recordingOption);
                        zAreEqual = Intrinsics.areEqual("record_always", recordingOption);
                    }
                    if (this.a.g.isActive()) {
                        this.a.g.n(zAreEqual);
                    }
                }

                @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    PhoneNumberInputPresenter phoneNumberInputPresenter = this.a;
                    phoneNumberInputPresenter.v = false;
                    if (phoneNumberInputPresenter.g.isActive()) {
                        this.a.g.n(false);
                    }
                }
            });
            return;
        }
        Logger.f("Invalid call create type: %s", this.d);
        if (this.g.isActive()) {
            this.g.finish();
            c();
        }
    }

    public final void a(Editable editable) {
        int length;
        int i;
        Intrinsics.checkNotNullParameter(editable, "phoneNumber");
        String string = editable.toString();
        String strReplaceFirst = "";
        String strReplace = new Regex("[-+()\\s]").replace(string, "");
        if (strReplace.length() != 0) {
            AsYouTypeFormatter asYouTypeFormatter = this.x.getAsYouTypeFormatter(this.o);
            asYouTypeFormatter.inputDigit('+');
            String str = this.o;
            if (str != null) {
                length = str.length();
                i = 0;
            } else {
                length = 0;
                i = 0;
            }
            while (i < length) {
                String str2 = this.o;
                if (str2 == null) {
                    return;
                }
                asYouTypeFormatter.inputDigit(str2.charAt(i));
                i++;
            }
            int length2 = strReplace.length();
            String strInputDigit = "";
            for (int i2 = 0; i2 < length2; i2++) {
                strInputDigit = asYouTypeFormatter.inputDigit(strReplace.charAt(i2));
                Intrinsics.checkNotNullExpressionValue(strInputDigit, "asYouTypeFormatter.inputDigit(element)");
            }
            strReplaceFirst = new Regex("[- ]").replaceFirst(StringsKt.replace$default(strInputDigit, "+" + this.o, "", false, 4, (Object) null), "");
        }
        this.p = strReplaceFirst;
        if (!Intrinsics.areEqual(this.p, string)) {
            editable.replace(0, editable.length(), this.p);
        }
        try {
            PhoneNumberUtil phoneNumberUtil = this.x;
            boolean zIsValidNumber = phoneNumberUtil.isValidNumber(phoneNumberUtil.parse(this.p, this.n));
            if (this.g.isActive()) {
                this.g.b(zIsValidNumber);
                int length3 = strReplace.length();
                String str3 = this.q;
                if (str3 == null) {
                    return;
                }
                int length4 = str3.length();
                Integer num = this.r;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (!zIsValidNumber && length3 >= iIntValue && length3 >= length4) {
                        this.g.z1();
                    }
                }
            }
        } catch (NumberParseException unused) {
            this.g.z1();
        }
        this.q = strReplace;
    }

    public final void a(String str, String str2, String str3) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strA = a.a(new Object[]{str, str2}, 2, "+%s %s", "format(...)");
        CallCreateDelegate callCreateDelegate = this.m;
        if (callCreateDelegate != null) {
            callCreateDelegate.a(strA, str3, this.f);
        }
    }
}
