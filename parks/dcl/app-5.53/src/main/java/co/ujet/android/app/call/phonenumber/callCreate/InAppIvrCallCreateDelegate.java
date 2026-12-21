package co.ujet.android.app.call.phonenumber.callCreate;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetTokenCallback;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputContract;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.inappivrcall.usecase.InformInAppIvrCall;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.common.util.PhoneUtil;
import co.ujet.android.data.UjetContext;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/phonenumber/callCreate/InAppIvrCallCreateDelegate;", "Lco/ujet/android/app/call/phonenumber/callCreate/CallCreateDelegate;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InAppIvrCallCreateDelegate implements CallCreateDelegate {
    public final Context a;
    public final UjetContext b;
    public final UseCaseHandler c;
    public final GetCompany d;
    public final GetSelectedMenuId e;
    public final InformInAppIvrCall f;
    public final ChooseLanguage g;
    public final PhoneNumberInputContract.View h;
    public final String i;
    public String j;
    public boolean k;
    public String l;
    public boolean m;
    public int n;
    public String o;
    public boolean p;
    public String q;
    public Map r;

    public InAppIvrCallCreateDelegate(FragmentActivity fragmentActivity, UjetContext ujetContext, UseCaseHandler useCaseHandler, GetCompany getCompany, GetSelectedMenuId getSelectedMenuId, InformInAppIvrCall informInAppIvrCall, ChooseLanguage chooseLanguage, PhoneNumberInputContract.View view, String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getSelectedMenuId, "getSelectedMenuId");
        Intrinsics.checkNotNullParameter(informInAppIvrCall, "informInAppIvrCall");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragmentActivity;
        this.b = ujetContext;
        this.c = useCaseHandler;
        this.d = getCompany;
        this.e = getSelectedMenuId;
        this.f = informInAppIvrCall;
        this.g = chooseLanguage;
        this.h = view;
        this.i = str;
    }

    @Override // co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate
    public final void a(String str, String str2, Date date) {
        this.l = str;
        this.m = true;
        if (str2 != null && str2.length() != 0) {
            this.j = str2;
        }
        if (this.k) {
            b();
        }
    }

    public final void b() {
        if (this.m && this.k) {
            String str = this.j;
            if (str == null || str.length() == 0) {
                PhoneNumberInputContract.View view = this.h;
                String string = this.a.getString(R.string.ujet_error_request);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(string.ujet_error_request)");
                view.a(null, string, null, null);
                return;
            }
            String str2 = this.l;
            if (str2 != null && str2.length() != 0) {
                this.c.a(this.e, new GetSelectedMenuId.RequestValues(this.b.c), new UseCase.UseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate$getCachedMenuId$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                        Intrinsics.checkNotNullParameter(responseValue, "response");
                        InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                        inAppIvrCallCreateDelegate.n = responseValue.a;
                        inAppIvrCallCreateDelegate.c();
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                        PhoneNumberInputContract.View view2 = inAppIvrCallCreateDelegate.h;
                        String string2 = inAppIvrCallCreateDelegate.a.getString(R.string.ujet_error_request);
                        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(string.ujet_error_request)");
                        view2.a(null, string2, null, null);
                    }
                });
                this.c.a(this.g, new ChooseLanguage.RequestValues(), new EmptyUseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate$getPreferredLanguage$1
                    @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                        Intrinsics.checkNotNullParameter(responseValue, "response");
                        InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                        String str3 = responseValue.a;
                        Intrinsics.checkNotNullExpressionValue(str3, "response.languageCode");
                        inAppIvrCallCreateDelegate.o = str3;
                        inAppIvrCallCreateDelegate.c();
                    }
                });
                UjetInternal.getUjetRequestListener().onSignPayloadRequest(new HashMap(), UjetPayloadType.CustomData, new UjetTokenCallback() { // from class: co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate$requestSignedCustomData$1
                    @Override // co.ujet.android.UjetTokenCallback
                    public final void onError() {
                        InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                        inAppIvrCallCreateDelegate.p = true;
                        inAppIvrCallCreateDelegate.q = null;
                        UjetCustomData ujetCustomData = inAppIvrCallCreateDelegate.b.e;
                        if (ujetCustomData != null) {
                            inAppIvrCallCreateDelegate.r = ujetCustomData.getData();
                        }
                        inAppIvrCallCreateDelegate.c();
                    }

                    @Override // co.ujet.android.UjetTokenCallback
                    public final void onToken(String str3) {
                        InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                        inAppIvrCallCreateDelegate.p = true;
                        inAppIvrCallCreateDelegate.q = str3;
                        UjetCustomData ujetCustomData = inAppIvrCallCreateDelegate.b.e;
                        if (ujetCustomData != null) {
                            inAppIvrCallCreateDelegate.r = ujetCustomData.getData();
                        }
                        inAppIvrCallCreateDelegate.c();
                    }
                });
            } else {
                DeflectedEventManager deflectedEventManagerE = Injection.e(this.a);
                String str3 = this.j;
                if (str3 != null) {
                    deflectedEventManagerE.f(str3, this.i);
                }
                this.h.finish();
                PhoneUtil.a(this.a, this.j);
            }
        }
    }

    public final void c() {
        String str = this.o;
        if (str == null || !this.p) {
            return;
        }
        InformInAppIvrCall.RequestValues requestValues = new InformInAppIvrCall.RequestValues(this.l, str, this.n, this.q, this.r);
        Intrinsics.checkNotNullExpressionValue(requestValues, "requestValues");
        this.c.a(this.f, requestValues, new UseCase.UseCaseCallback<InformInAppIvrCall.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate$informInAppIvrCall$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                Intrinsics.checkNotNullParameter((InformInAppIvrCall.ResponseValue) obj, "response");
                InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                DeflectedEventManager deflectedEventManagerE = Injection.e(inAppIvrCallCreateDelegate.a);
                String str2 = inAppIvrCallCreateDelegate.j;
                if (str2 != null) {
                    deflectedEventManagerE.f(str2, inAppIvrCallCreateDelegate.i);
                }
                inAppIvrCallCreateDelegate.h.finish();
                PhoneUtil.a(inAppIvrCallCreateDelegate.a, inAppIvrCallCreateDelegate.j);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                PhoneNumberInputContract.View view = inAppIvrCallCreateDelegate.h;
                String string = inAppIvrCallCreateDelegate.a.getString(R.string.ujet_error_request);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(string.ujet_error_request)");
                view.a(null, string, null, null);
            }
        });
    }

    @Override // co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate
    public final void a() {
        String str = this.b.b;
        this.j = str;
        boolean z = str == null || str.length() == 0;
        this.k = !z;
        if (z) {
            this.c.a(this.d, new GetCompany.RequestValues(false), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.callCreate.InAppIvrCallCreateDelegate$getIvrPhoneNumberFromCompany$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    this.a.j = responseValue.a.g();
                    InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                    inAppIvrCallCreateDelegate.k = true;
                    inAppIvrCallCreateDelegate.b();
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    this.a.j = Configuration.Companion.a().d;
                    InAppIvrCallCreateDelegate inAppIvrCallCreateDelegate = this.a;
                    inAppIvrCallCreateDelegate.k = true;
                    inAppIvrCallCreateDelegate.b();
                }
            });
        } else {
            b();
        }
    }
}
