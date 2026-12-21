package co.ujet.android.clean.presentation.deflectedevent;

import android.text.TextUtils;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventData;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.UjetContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DeflectedEventManager {
    public static DeflectedEventManager l;
    public final UseCaseHandler a;
    public final SendDeflectedEvent b;
    public final UjetContext c;
    public final GetSelectedMenuId d;
    public final ChooseLanguage e;
    public final GetCompany f;
    public int g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;

    public DeflectedEventManager(UjetContext ujetContext, UseCaseHandler useCaseHandler, SendDeflectedEvent sendDeflectedEvent, GetSelectedMenuId getSelectedMenuId, ChooseLanguage chooseLanguage, GetCompany getCompany) {
        this.c = ujetContext;
        this.a = useCaseHandler;
        this.b = sendDeflectedEvent;
        this.d = getSelectedMenuId;
        this.e = chooseLanguage;
        this.f = getCompany;
        a();
    }

    public final void a() {
        this.i = false;
        this.a.b(this.f, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.7
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                DeflectedEventManager.this.j = responseValue.a.i();
                DeflectedEventManager.this.k = responseValue.a.j();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                final DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                deflectedEventManager.a.a(deflectedEventManager.f, new GetCompany.RequestValues(true), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.8
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        DeflectedEventManager.this.j = ((GetCompany.ResponseValue) obj).a.i();
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                    }
                });
            }
        });
        this.a.b(this.d, new GetSelectedMenuId.RequestValues(this.c.c), new UseCase.UseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.9
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                DeflectedEventManager.this.g = ((GetSelectedMenuId.ResponseValue) obj).a;
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
        this.a.b(this.e, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.10
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                DeflectedEventManager.this.h = ((ChooseLanguage.ResponseValue) obj).a;
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
    }

    public final void b(String str, String str2) {
        a();
        if (this.h == null || this.g <= 0) {
            return;
        }
        a(!TextUtils.isEmpty(str2) ? new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(this.g, this.h, str, str2))) : new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(this.h, this.g, "manual_redirection", str))));
    }

    public final void c(String str, String str2) {
        final SendDeflectedEvent.RequestValues requestValues = new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.b(this.h, this.g, str, str2, this.k)));
        if (this.i) {
            a(requestValues);
        } else {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.2
                @Override // java.lang.Runnable
                public final void run() {
                    DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                    if (deflectedEventManager.i) {
                        deflectedEventManager.a(requestValues);
                    }
                }
            }, 1000L);
        }
    }

    public final void d(String str, String str2) {
        int i;
        a();
        String str3 = this.h;
        if (str3 == null || (i = this.g) <= 0) {
            return;
        }
        a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.b(str3, i, str, str2))));
    }

    public final void e(String str, String str2) {
        final SendDeflectedEvent.RequestValues requestValues = new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.c(this.h, this.g, str, str2)));
        if (!TextUtils.isEmpty(str2) && str2.equals("after_hours")) {
            a();
            a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.c(this.h, this.g, str, str2))));
        } else if (this.i) {
            a(requestValues);
        } else {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.1
                @Override // java.lang.Runnable
                public final void run() {
                    DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                    if (deflectedEventManager.i) {
                        deflectedEventManager.a(requestValues);
                    }
                }
            }, 1000L);
        }
    }

    public final void f(String str, String str2) {
        final SendDeflectedEvent.RequestValues requestValues = new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.d(this.h, this.g, str, str2)));
        if (this.i) {
            a(requestValues);
        } else {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.4
                @Override // java.lang.Runnable
                public final void run() {
                    DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                    if (deflectedEventManager.i) {
                        deflectedEventManager.a(requestValues);
                    }
                }
            }, 1000L);
        }
    }

    public final void b(int i, String str) {
        final SendDeflectedEvent.RequestValues requestValues = new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.c(this.h, this.g, i, str)));
        if (this.i) {
            a(requestValues);
        } else {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.3
                @Override // java.lang.Runnable
                public final void run() {
                    DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                    if (deflectedEventManager.i) {
                        deflectedEventManager.a(requestValues);
                    }
                }
            }, 1000L);
        }
    }

    public final void a(int i, String str) {
        final SendDeflectedEvent.RequestValues requestValues = new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(this.h, this.g, i, str)));
        if (this.i) {
            a(requestValues);
        } else {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.5
                @Override // java.lang.Runnable
                public final void run() {
                    DeflectedEventManager deflectedEventManager = DeflectedEventManager.this;
                    if (deflectedEventManager.i) {
                        deflectedEventManager.a(requestValues);
                    }
                }
            }, 1000L);
        }
    }

    public final void a(String str, String str2) {
        int i;
        a();
        String str3 = this.h;
        if (str3 == null || (i = this.g) <= 0) {
            return;
        }
        a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str3, i, str, str2))));
    }

    public final void a(String str, String str2, String str3) {
        int i;
        a();
        String str4 = this.h;
        if (str4 == null || (i = this.g) <= 0) {
            return;
        }
        a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str4, i, str, str2, str3))));
    }

    public final void a(SendDeflectedEvent.RequestValues requestValues) {
        if (this.j) {
            this.a.a(this.b, requestValues, new UseCase.UseCaseCallback<SendDeflectedEvent.ResponseValue>() { // from class: co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager.6
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    DeflectedEventManager.this.i = true;
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    DeflectedEventManager.this.i = true;
                }
            });
        }
    }
}
