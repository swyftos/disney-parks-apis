package co.ujet.android.app.loadingstate;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuContactOption;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.menu.channel.ExternalDeflectionLinks;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import co.ujet.android.clean.entity.menu.channel.ScheduledCallChannel;
import co.ujet.android.clean.entity.menu.channel.VoicemailChannel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.model.WaitTimes;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.UjetModule;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStatePresenter;", "Lco/ujet/android/app/loadingstate/LoadingStateContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLoadingStatePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingStatePresenter.kt\nco/ujet/android/app/loadingstate/LoadingStatePresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,598:1\n1#2:599\n*E\n"})
public final class LoadingStatePresenter implements LoadingStateContract.Presenter {
    public final Configuration a;
    public final LocalRepository b;
    public final ApiManager c;
    public final LoadingStateContract.View d;
    public final UjetContext e;
    public final UseCaseHandler f;
    public final GetCompany g;
    public final GetMenuPath h;
    public final GetMenus i;
    public final GetSelectedMenu j;
    public final DeflectedEventManager k;
    public final boolean l;
    public Company m;
    public Menu n;
    public double o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    public LoadingStatePresenter(Configuration configuration, LocalRepository localRepository, ApiManager apiManager, LoadingStateContract.View view, UjetContext ujetContext, UseCaseHandler useCaseHandler, GetCompany getCompany, GetMenuPath getMenuPath, GetMenus getMenus, GetSelectedMenu getSelectedMenu, DeflectedEventManager deflectedEventManager, boolean z) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getMenuPath, "getMenuPath");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        Intrinsics.checkNotNullParameter(deflectedEventManager, "deflectedEventManager");
        this.a = configuration;
        this.b = localRepository;
        this.c = apiManager;
        this.d = view;
        this.e = ujetContext;
        this.f = useCaseHandler;
        this.g = getCompany;
        this.h = getMenuPath;
        this.i = getMenus;
        this.j = getSelectedMenu;
        this.k = deflectedEventManager;
        this.l = z;
        this.o = 0.85d;
    }

    public final void a(int i, String str) {
        if (this.d.isActive()) {
            if (str != null) {
                this.d.a(i, str);
                this.d.f(i, str);
            } else if (this.r) {
                this.d.a(i, (String) null);
                this.d.m();
            } else {
                this.d.b("recording_permission_not_asked");
                this.d.f(i, (String) null);
            }
        }
    }

    public final void b(Menu menu) {
        if (this.d.isActive()) {
            if (!this.d.p1()) {
                this.d.J();
                return;
            }
            if (this.s) {
                this.d.a(ChannelType.ChannelCall, menu.getId());
                return;
            }
            int iA = this.b.getCallRepository().a();
            String userPreferredLanguage = this.b.getUserPreferredLanguage();
            if (iA == 0) {
                int id = menu.getId();
                ApiManager apiManager = this.c;
                Intrinsics.checkNotNullExpressionValue(userPreferredLanguage, "language");
                apiManager.a(id, userPreferredLanguage, new ApiCallback<WaitTimes>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$setExpectedCallWaitTime$1
                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, Throwable th) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(th, "throwable");
                        a(86400);
                    }

                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(apiResponse, "response");
                        WaitTimes waitTimes = (WaitTimes) apiResponse.c;
                        a((apiResponse.a != 200 || waitTimes == null) ? 86400 : waitTimes.b());
                    }

                    public final void a(int i) {
                        long jCoerceAtLeast = (((long) RangesKt.coerceAtLeast(30, i)) * 1000) + System.currentTimeMillis();
                        this.a.b.getCallRepository().a(i);
                        this.a.b.getCallRepository().b(jCoerceAtLeast);
                    }
                });
            } else {
                this.b.getCallRepository().b((((long) RangesKt.coerceAtLeast(30, iA)) * 1000) + System.currentTimeMillis());
            }
            Logger.b("start instant call", new Object[0]);
            a(menu.getId(), (String) null);
        }
    }

    public final void a(GetMenus.ResponseValue responseValue) {
        Intrinsics.checkNotNullParameter(responseValue, "response");
        if (responseValue.b) {
            Menu[] menuArr = responseValue.a;
            Intrinsics.checkNotNullExpressionValue(menuArr, "response.menus");
            if (!(menuArr.length == 0)) {
                Menu menu = responseValue.a[0];
                ArrayList arrayListA = menu.getChannels().a(this.m);
                this.n = menu;
                String recordingOption = menu.getRecordingOption();
                if (recordingOption != null) {
                    this.r = recordingOption.length() != 0 ? Intrinsics.areEqual("record_ask_user", recordingOption) : false;
                }
                if (menu.getRedirect() != null) {
                    Intrinsics.checkNotNullExpressionValue(menu, "dapMenu");
                    MenuContactOption redirect = menu.getRedirect();
                    Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
                    a(menu, redirect);
                    return;
                }
                if (menu.isLeafMenu()) {
                    if (arrayListA.isEmpty()) {
                        if (this.d.isActive()) {
                            this.d.g();
                            return;
                        }
                        return;
                    } else if (arrayListA.size() == 1) {
                        Intrinsics.checkNotNullExpressionValue(menu, "dapMenu");
                        a(menu);
                        return;
                    }
                }
            }
        }
        if (this.d.isActive()) {
            this.d.e();
        }
    }

    public final void a(Menu menu, MenuContactOption menuContactOption) {
        if (this.d.isActive()) {
            if (menuContactOption.e()) {
                this.k.b("url", menuContactOption.a());
                LoadingStateContract.View view = this.d;
                String strA = menuContactOption.a();
                Intrinsics.checkNotNullExpressionValue(strA, "redirection.data");
                view.B(strA);
                return;
            }
            if (menuContactOption.d()) {
                String strA2 = menuContactOption.a();
                if (strA2 == null || strA2.length() == 0) {
                    this.d.h(this.a.d);
                    return;
                } else {
                    this.d.h(menuContactOption.a());
                    return;
                }
            }
            if (menuContactOption.c()) {
                this.k.b("message", (String) null);
                LoadingStateContract.View view2 = this.d;
                String strA3 = menuContactOption.a();
                Intrinsics.checkNotNullExpressionValue(strA3, "redirection.data");
                view2.w(strA3);
                return;
            }
            if (menuContactOption.f()) {
                if (this.d.C0()) {
                    a(menu.getId(), "temporary_redirection");
                } else {
                    this.n = menu;
                    this.d.J0();
                }
            }
        }
    }

    public final void a(final Menu menu) {
        List listH;
        String recordingOption;
        boolean z = false;
        Channel channel = (Channel) menu.getChannels().a(this.m).get(0);
        if (this.a.m) {
            if (this.d.isActive()) {
                this.d.e();
                return;
            }
            return;
        }
        PreSessionSmartActionSetting preSessionSmartAction = menu.getSdkMenuSetting().getPreSessionSmartAction();
        if (preSessionSmartAction != null) {
            SmartActionManager.b(preSessionSmartAction);
            SmartActionManager.a(preSessionSmartAction);
            SmartActionManager.o = preSessionSmartAction.e();
            this.s = preSessionSmartAction.a(menu, channel);
        }
        Menu menu2 = this.n;
        if (menu2 != null && (recordingOption = menu2.getRecordingOption()) != null) {
            this.r = recordingOption.length() == 0 ? false : Intrinsics.areEqual("record_ask_user", recordingOption);
        }
        if (channel instanceof InstantCallChannel) {
            if (this.d.isActive()) {
                if (!this.d.c0()) {
                    Iterator it = EntryPointFactory.INSTANCE.provideEntryPoints(UjetModule.class).iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((UjetModule) it.next()).getModuleName(), Constants.TWILIO_CALL_MODULE)) {
                            this.d.P();
                            return;
                        }
                    }
                }
                if (this.d.a(this.o)) {
                    b(menu);
                    return;
                } else if (this.q) {
                    a(menu.getChannels().a(this.m));
                    return;
                } else {
                    this.d.y();
                    return;
                }
            }
            return;
        }
        if (channel instanceof VoicemailChannel) {
            int id = menu.getId();
            String str = ((VoicemailChannel) channel).a;
            if (this.d.isActive()) {
                if (this.d.p1()) {
                    a(id, str);
                    return;
                } else {
                    this.d.J();
                    return;
                }
            }
            return;
        }
        if (channel instanceof ChatChannel) {
            if (this.d.isActive()) {
                boolean z2 = this.s;
                LoadingStateContract.View view = this.d;
                if (z2) {
                    view.a(ChannelType.ChannelChat, menu.getId());
                    return;
                } else {
                    view.p(menu.getId());
                    return;
                }
            }
            return;
        }
        if (channel instanceof EmailChannel) {
            EmailChannel emailChannel = (EmailChannel) channel;
            if (this.d.isActive()) {
                final String email = emailChannel.getEmail();
                if (email == null || email.length() == 0) {
                    this.d.finish();
                    return;
                }
                final String strValueOf = emailChannel.g() != null ? String.valueOf(emailChannel.g()) : null;
                if (!this.p) {
                    if (this.d.s0()) {
                        this.f.b(this.h, new GetMenuPath.RequestValues(menu.getId(), this.e.c), new UseCase.UseCaseCallback<GetMenuPath.ResponseValue>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$showEmail$1
                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                            public final void a(Object obj) {
                                GetMenuPath.ResponseValue responseValue = (GetMenuPath.ResponseValue) obj;
                                Intrinsics.checkNotNullParameter(responseValue, "response");
                                LoadingStateContract.View view2 = this.a.d;
                                String str2 = email;
                                String str3 = responseValue.a;
                                Intrinsics.checkNotNullExpressionValue(str3, "response.path");
                                view2.a(str2, str3, strValueOf);
                            }

                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                            public final void onError() {
                                LoadingStateContract.View view2 = this.a.d;
                                String str2 = email;
                                String name = menu.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "menu.name");
                                view2.a(str2, name, strValueOf);
                            }
                        });
                        return;
                    } else {
                        this.d.S();
                        return;
                    }
                }
                if (this.s) {
                    this.d.f(email, strValueOf);
                    return;
                } else {
                    Logger.b("start enhanced email support", new Object[0]);
                    this.d.d(email, strValueOf);
                    return;
                }
            }
            return;
        }
        if (channel instanceof PstnCallChannel) {
            a((PstnCallChannel) channel);
            return;
        }
        if (channel instanceof ScheduledCallChannel) {
            String str2 = ((ScheduledCallChannel) channel).a;
            if (this.d.isActive()) {
                if (!this.d.p1()) {
                    this.d.J();
                    return;
                }
                LoadingStateContract.View view2 = this.d;
                if (menu.getChannels().a(this.m).size() == 1 && !this.a.m) {
                    z = true;
                }
                view2.b(z, str2);
                return;
            }
            return;
        }
        if (!(channel instanceof ExternalDeflectionLinks) || (listH = ((ExternalDeflectionLinks) channel).h()) == null || listH.isEmpty()) {
            return;
        }
        ExternalDeflectionLink externalDeflectionLink = (ExternalDeflectionLink) listH.get(0);
        boolean enabled = externalDeflectionLink.getEnabled();
        String deflectionType = externalDeflectionLink.getDeflectionType();
        String url = externalDeflectionLink.getUrl();
        if (this.d.isActive()) {
            if (!enabled || url == null || url.length() == 0) {
                this.d.e();
            } else {
                this.d.b(url, deflectionType);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final void a(final PstnCallChannel pstnCallChannel) {
        final boolean z;
        if (this.d.isActive()) {
            Logger.d("PSTN call selected", new Object[0]);
            Company company = this.m;
            if (company != null) {
                z = company.k();
            }
            String str = pstnCallChannel.a;
            if (str == null || str.length() == 0) {
                this.f.b(this.g, new GetCompany.RequestValues(false, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$showPhoneCall$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                        Intrinsics.checkNotNullParameter(responseValue, "response");
                        Company company2 = responseValue.a;
                        String strG = company2.g();
                        Intrinsics.checkNotNullExpressionValue(strG, "company.phoneNumber");
                        if (strG.length() > 0) {
                            this.a.d.a(company2.g(), z, pstnCallChannel.getDeflectionReason());
                        } else {
                            LoadingStatePresenter loadingStatePresenter = this.a;
                            loadingStatePresenter.d.a(loadingStatePresenter.a.d, z, pstnCallChannel.getDeflectionReason());
                        }
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        LoadingStatePresenter loadingStatePresenter = this.a;
                        loadingStatePresenter.d.a(loadingStatePresenter.a.d, z, pstnCallChannel.getDeflectionReason());
                    }
                });
            } else {
                this.d.a(pstnCallChannel.a, z, pstnCallChannel.getDeflectionReason());
            }
        }
    }

    public final void a() {
        double dDoubleValue;
        Double dValueOf;
        Logger.b("presenter start", new Object[0]);
        this.f.b(this.g, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$getCachedCompany$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                LoadingStatePresenter loadingStatePresenter = this.a;
                Company company = responseValue.a;
                loadingStatePresenter.m = company;
                boolean z = false;
                loadingStatePresenter.p = company != null && company.j();
                LoadingStatePresenter loadingStatePresenter2 = this.a;
                Company company2 = loadingStatePresenter2.m;
                if (company2 != null && company2.l()) {
                    z = true;
                }
                loadingStatePresenter2.q = z;
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.m = null;
            }
        });
        this.f.b(this.j, new GetSelectedMenu.RequestValues(this.e.c), new UseCase.UseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$getCachedSelectedMenu$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSelectedMenu.ResponseValue responseValue = (GetSelectedMenu.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                LoadingStatePresenter loadingStatePresenter = this.a;
                String recordingOption = responseValue.a.getRecordingOption();
                Intrinsics.checkNotNullExpressionValue(recordingOption, "response.menu.recordingOption");
                loadingStatePresenter.getClass();
                loadingStatePresenter.r = recordingOption.length() == 0 ? false : Intrinsics.areEqual("record_ask_user", recordingOption);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.r = false;
            }
        });
        if (this.q) {
            Company company = this.m;
            if (company == null || (dValueOf = company.d()) == null) {
                dValueOf = Double.valueOf(this.a.k);
            }
            dDoubleValue = dValueOf.doubleValue();
        } else {
            dDoubleValue = 0.85d;
        }
        this.o = dDoubleValue;
        Logger.d("Fallback number sensitivity is [%.2f]", Double.valueOf(dDoubleValue));
        if (this.l) {
            GetMenus.RequestValues requestValues = new GetMenus.RequestValues(true, this.e.c, false);
            Intrinsics.checkNotNullExpressionValue(requestValues, "createForceUpdated(ujetC…      MenuFilter.VISIBLE)");
            this.f.a(this.i, requestValues, new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.app.loadingstate.LoadingStatePresenter$getRootMenus$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    Menu menu = responseValue.a[0];
                    if (menu.getRedirect() == null) {
                        this.a.a(responseValue);
                        return;
                    }
                    LoadingStatePresenter loadingStatePresenter = this.a;
                    Intrinsics.checkNotNullExpressionValue(menu, "dapMenu");
                    MenuContactOption redirect = menu.getRedirect();
                    Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
                    loadingStatePresenter.a(menu, redirect);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (this.a.d.isActive()) {
                        this.a.d.g();
                    }
                }
            });
        }
    }

    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        InstantCallChannel instantCallChannel = null;
        PstnCallChannel pstnCallChannel = null;
        while (it.hasNext()) {
            Channel channel = (Channel) it.next();
            if (channel instanceof InstantCallChannel) {
                instantCallChannel = (InstantCallChannel) channel;
            }
            if (channel instanceof PstnCallChannel) {
                pstnCallChannel = (PstnCallChannel) channel;
            }
        }
        if (instantCallChannel == null) {
            return;
        }
        instantCallChannel.a(false);
        if (pstnCallChannel == null) {
            pstnCallChannel = new PstnCallChannel(instantCallChannel);
            arrayList.add(pstnCallChannel);
        } else {
            pstnCallChannel.a(true);
        }
        Logger.d("VoIP call is substituted because of bad network", new Object[0]);
        a(pstnCallChannel);
    }
}
