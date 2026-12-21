package co.ujet.android.app.channel;

import android.os.Bundle;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt$executeImmediate$3;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.clean.entity.company.AfterHoursSetting;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.Channels;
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
import co.ujet.android.clean.entity.menu.setting.AfterHoursMenuSetting;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.PreferredChannelUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.model.WaitTimes;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/channel/ChannelPresenter;", "Lco/ujet/android/app/channel/ChannelContract$Presenter;", "Lco/ujet/android/app/channel/ChannelRouter$Delegate;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChannelPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelPresenter.kt\nco/ujet/android/app/channel/ChannelPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,583:1\n1#2:584\n*E\n"})
public final class ChannelPresenter implements ChannelContract.Presenter, ChannelRouter.Delegate {
    public final Configuration a;
    public final UjetContext b;
    public final LocalRepository c;
    public final ApiManager d;
    public final ChannelContract.View e;
    public final UseCaseHandler f;
    public final GetCompany g;
    public final GetMenus h;
    public final GetMenuPath i;
    public final GetSelectedMenu j;
    public final GetAudibleMessages k;
    public final SaveSelectedMenu l;
    public final LoadingStateInteractor m;
    public boolean n;
    public final ChannelRouter o;
    public boolean p;
    public Menu q;
    public Company r;
    public boolean s;
    public boolean t;
    public boolean u;
    public double v;
    public ChannelType w;

    public ChannelPresenter(Configuration configuration, UjetContext ujetContext, LocalRepository localRepository, ApiManager apiManager, ChannelContract.View view, UseCaseHandler useCaseHandler, GetCompany getCompany, GetMenus getMenus, GetMenuPath getMenuPath, GetSelectedMenu getSelectedMenu, GetAudibleMessages getAudibleMessages, SaveSelectedMenu saveSelectedMenu, LoadingStateInteractor loadingStateInteractor, boolean z, ChannelRouter channelRouter) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        Intrinsics.checkNotNullParameter(getMenuPath, "getMenuPath");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        Intrinsics.checkNotNullParameter(saveSelectedMenu, "saveSelectedMenu");
        Intrinsics.checkNotNullParameter(loadingStateInteractor, "loadingStateInteractor");
        Intrinsics.checkNotNullParameter(channelRouter, "channelRouter");
        this.a = configuration;
        this.b = ujetContext;
        this.c = localRepository;
        this.d = apiManager;
        this.e = view;
        this.f = useCaseHandler;
        this.g = getCompany;
        this.h = getMenus;
        this.i = getMenuPath;
        this.j = getSelectedMenu;
        this.k = getAudibleMessages;
        this.l = saveSelectedMenu;
        this.m = loadingStateInteractor;
        this.n = z;
        this.o = channelRouter;
        this.v = 0.85d;
        this.w = ChannelType.ChannelNone;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0112, code lost:
    
        if (r5.size() == 1) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ArrayList arrayList, boolean z) {
        ChannelType channelType;
        if (this.e.isActive() && !this.e.a(this.v) && this.t) {
            a(arrayList);
        }
        this.e.a(arrayList, this.n, this.p, z);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Channel channel = (Channel) it.next();
            if (channel.getIsEnabled()) {
                if (channel instanceof EmailChannel) {
                    channelType = ChannelType.ChannelEmail;
                } else if (channel instanceof ChatChannel) {
                    channelType = ChannelType.ChannelChat;
                } else if (channel instanceof InstantCallChannel) {
                    channelType = ChannelType.ChannelCall;
                } else if (channel instanceof PstnCallChannel) {
                    channelType = ChannelType.ChannelPstnCall;
                } else if (channel instanceof ScheduledCallChannel) {
                    channelType = ChannelType.ChannelScheduleCall;
                } else if (channel instanceof VoicemailChannel) {
                    channelType = ChannelType.ChannelVoiceMail;
                } else {
                    channelType = channel instanceof ExternalDeflectionLinks ? ChannelType.ChannelExternalDeflectionLinks : ChannelType.ChannelNone;
                }
                this.w = channelType;
            }
        }
        if (arrayList.size() > 1) {
            this.w = ChannelType.ChannelNone;
        }
        if (arrayList.size() == 1) {
            Channel channel2 = (Channel) arrayList.get(0);
            if (this.b.c == null || this.p) {
                if (!this.a.m) {
                    if (channel2 instanceof ExternalDeflectionLinks) {
                        List listH = ((ExternalDeflectionLinks) channel2).h();
                        if (listH != null) {
                        }
                    } else if ((channel2 instanceof InstantCallChannel) && c()) {
                        this.e.y();
                        return;
                    }
                    a(channel2);
                    return;
                }
            } else if (!this.a.m) {
                if (!(channel2 instanceof ExternalDeflectionLinks)) {
                    if (channel2 instanceof InstantCallChannel) {
                        a(ChannelType.ChannelCall);
                        return;
                    }
                    if (channel2 instanceof ChatChannel) {
                        a(ChannelType.ChannelChat);
                        return;
                    }
                    if (channel2 instanceof EmailChannel) {
                        a(ChannelType.ChannelEmail);
                        return;
                    }
                    if (channel2 instanceof PstnCallChannel) {
                        a(ChannelType.ChannelPstnCall);
                        return;
                    }
                    if (channel2 instanceof VoicemailChannel) {
                        a(ChannelType.ChannelVoiceMail);
                        return;
                    }
                    if (channel2 instanceof ScheduledCallChannel) {
                        a(ChannelType.ChannelScheduleCall);
                        return;
                    }
                    a(channel2);
                    return;
                }
                List listH2 = ((ExternalDeflectionLinks) channel2).h();
                Integer numValueOf = listH2 != null ? Integer.valueOf(listH2.size()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    a(ChannelType.ChannelExternalDeflectionLinks);
                    return;
                }
            }
        }
        e();
    }

    public final void b() {
        UseCaseHandler useCaseHandler = this.f;
        GetMenuPath getMenuPath = this.i;
        Menu menu = this.q;
        GetMenuPath.RequestValues requestValues = new GetMenuPath.RequestValues(menu != null ? menu.getId() : Integer.MIN_VALUE, this.b.c);
        Function1<GetMenuPath.ResponseValue, Unit> function1 = new Function1<GetMenuPath.ResponseValue, Unit>() { // from class: co.ujet.android.app.channel.ChannelPresenter$displayMenuPath$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                ChannelContract.View view = this.a.e;
                view.a(view.F(((GetMenuPath.ResponseValue) obj).a), this.a.w);
                return Unit.INSTANCE;
            }
        };
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.app.channel.ChannelPresenter$displayMenuPath$2
            {
                super(0);
            }

            public final Object invoke() {
                ChannelPresenter channelPresenter = this.a;
                ChannelContract.View view = channelPresenter.e;
                Menu menu2 = channelPresenter.q;
                view.a(view.F(menu2 != null ? menu2.getName() : null), this.a.w);
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
        Intrinsics.checkNotNullParameter(getMenuPath, "useCase");
        Intrinsics.checkNotNullParameter(requestValues, "requestValue");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        Intrinsics.checkNotNullParameter(function0, "onError");
        useCaseHandler.b(getMenuPath, requestValues, new UseCaseHandlerKtxKt$executeImmediate$3(function1, function0));
    }

    public final boolean c() {
        return (this.t || !this.e.isActive() || this.e.a(this.v)) ? false : true;
    }

    public final void d() {
        double dDoubleValue;
        Unit unit;
        Channels channels;
        ArrayList arrayListA;
        Double dValueOf;
        Logger.b("presenter start", new Object[0]);
        this.f.b(this.g, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$getCachedCompany$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                ChannelPresenter channelPresenter = this.a;
                Company company = responseValue.a;
                channelPresenter.r = company;
                company.getClass();
                this.a.t = responseValue.a.l();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.r = null;
            }
        });
        if (this.t) {
            Company company = this.r;
            if (company == null || (dValueOf = company.d()) == null) {
                dValueOf = Double.valueOf(this.a.k);
            }
            dDoubleValue = dValueOf.doubleValue();
        } else {
            dDoubleValue = 0.85d;
        }
        this.v = dDoubleValue;
        Logger.d("Fallback number sensitivity is [%.2f]", Double.valueOf(dDoubleValue));
        Menu menu = this.q;
        if (menu != null) {
            a(menu.getChannels().a(this.r), true);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f.b(this.j, new GetSelectedMenu.RequestValues(this.b.c), new UseCase.UseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$getSelectedMenuAndUpdateView$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetSelectedMenu.ResponseValue responseValue = (GetSelectedMenu.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    ChannelPresenter channelPresenter = this.a;
                    Menu menu2 = responseValue.a;
                    channelPresenter.q = menu2;
                    channelPresenter.a(menu2);
                    ChannelPresenter channelPresenter2 = this.a;
                    String recordingOption = responseValue.a.getRecordingOption();
                    channelPresenter2.getClass();
                    if (recordingOption != null && recordingOption.length() != 0) {
                        Intrinsics.areEqual("record_ask_user", recordingOption);
                    }
                    this.a.a(responseValue.a.getChannels().a(this.a.r), false);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    this.a.getClass();
                    if (this.a.e.isActive()) {
                        this.a.e.p();
                        this.a.e.e();
                    }
                }
            });
        }
        if (this.n) {
            GetMenus.RequestValues requestValues = new GetMenus.RequestValues(true, this.b.c, false);
            Intrinsics.checkNotNullExpressionValue(requestValues, "createForceUpdated(\n    …sKey, MenuFilter.VISIBLE)");
            this.f.a(this.h, requestValues, new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$getRootMenus$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    ChannelPresenter channelPresenter;
                    GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    this.a.p = true;
                    Menu[] menuArr = responseValue.a;
                    Intrinsics.checkNotNullExpressionValue(menuArr, "menus");
                    if (!(menuArr.length == 0)) {
                        Menu menu2 = menuArr[0];
                        ChannelPresenter channelPresenter2 = this.a;
                        if (channelPresenter2.s) {
                            channelPresenter2.m.a(responseValue);
                            this.a.s = false;
                        } else if (responseValue.b) {
                            if (menu2.getRedirect() != null) {
                                ChannelPresenter channelPresenter3 = this.a;
                                Intrinsics.checkNotNullExpressionValue(menu2, "dapMenu");
                                MenuContactOption redirect = menu2.getRedirect();
                                Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
                                channelPresenter3.o.a(menu2, redirect);
                            } else if (menu2.isLeafMenu()) {
                                this.a.getClass();
                                ArrayList arrayListA2 = menu2.getChannels().a(this.a.r);
                                if (!arrayListA2.isEmpty()) {
                                    ChannelPresenter channelPresenter4 = this.a;
                                    channelPresenter4.q = menu2;
                                    if (channelPresenter4.e.isActive()) {
                                        ChannelPresenter channelPresenter5 = this.a;
                                        if (!channelPresenter5.e.a(channelPresenter5.v) && this.a.t) {
                                            ChannelPresenter.a(arrayListA2);
                                        }
                                    }
                                    Channel channelA = PreferredChannelUtil.a(arrayListA2, this.a.b.f);
                                    if (channelA != null) {
                                        this.a.a(channelA);
                                    } else {
                                        this.a.a(arrayListA2, false);
                                        final ChannelPresenter channelPresenter6 = this.a;
                                        channelPresenter6.f.b(channelPresenter6.l, new SaveSelectedMenu.RequestValues(menu2.getId(), channelPresenter6.b.c), new UseCase.UseCaseCallback<SaveSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$saveSelectedMenu$1
                                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                            public final void a(Object obj2) {
                                                Intrinsics.checkNotNullParameter((SaveSelectedMenu.ResponseValue) obj2, "response");
                                            }

                                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                            public final void onError() {
                                                if (channelPresenter6.e.isActive()) {
                                                    channelPresenter6.e.p();
                                                    channelPresenter6.e.e();
                                                }
                                            }
                                        });
                                    }
                                } else if (this.a.e.isActive()) {
                                    this.a.e.g();
                                }
                            } else if (this.a.e.isActive()) {
                                channelPresenter = this.a;
                                channelPresenter.e.e();
                            }
                        } else if (channelPresenter2.e.isActive()) {
                            channelPresenter = this.a;
                            channelPresenter.e.e();
                        }
                    } else if (this.a.e.isActive()) {
                        channelPresenter = this.a;
                        channelPresenter.e.e();
                    }
                    this.a.n = false;
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (this.a.e.isActive()) {
                        this.a.e.g();
                    }
                }
            });
            this.f.a(this.g, new GetCompany.RequestValues(true), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$getCompanyForceUpdated$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    double dDoubleValue2;
                    GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    Company company2 = responseValue.a;
                    ChannelPresenter channelPresenter = this.a;
                    company2.getClass();
                    channelPresenter.getClass();
                    this.a.t = company2.l();
                    ChannelPresenter channelPresenter2 = this.a;
                    Intrinsics.checkNotNullExpressionValue(company2, "company");
                    if (channelPresenter2.t) {
                        Double d = company2.d();
                        if (d == null) {
                            d = Double.valueOf(channelPresenter2.a.k);
                        }
                        dDoubleValue2 = d.doubleValue();
                    } else {
                        dDoubleValue2 = 0.85d;
                    }
                    channelPresenter2.v = dDoubleValue2;
                    Logger.d("Fallback number sensitivity after updating cache is [%.2f]", Double.valueOf(dDoubleValue2));
                    this.a.r = company2;
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (this.a.e.isActive()) {
                        this.a.e.g();
                        this.a.e.finish();
                    }
                }
            });
            return;
        }
        Menu menu2 = this.q;
        if (menu2 == null || (channels = menu2.getChannels()) == null || (arrayListA = channels.a(this.r)) == null) {
            return;
        }
        if (this.e.isActive() && !this.e.a(this.v) && this.t) {
            a(arrayListA);
        }
        Channel channelA = PreferredChannelUtil.a(arrayListA, this.b.f);
        if (channelA != null) {
            a(channelA);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [co.ujet.android.app.channel.ChannelPresenter$updateWaitTimesAndMenuPath$1] */
    public final void e() {
        AfterHoursMenuSetting afterHoursMenuSetting;
        AfterHoursMenuSetting.Message messageA;
        Channels channels;
        if (this.e.isActive()) {
            this.e.o(-1);
            this.e.q(-1);
        }
        Menu menu = this.q;
        Integer numValueOf = menu != null ? Integer.valueOf(menu.getId()) : null;
        String userPreferredLanguage = this.c.getUserPreferredLanguage();
        Logger.b("displayWaitingTime menu id [%d] for language [%s]", numValueOf, userPreferredLanguage);
        ApiManager apiManager = this.d;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MIN_VALUE;
        Intrinsics.checkNotNullExpressionValue(userPreferredLanguage, "language");
        apiManager.a(iIntValue, userPreferredLanguage, new ApiCallback<WaitTimes>() { // from class: co.ujet.android.app.channel.ChannelPresenter$updateWaitTimes$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "displayWaitingTime error", new Object[0]);
                if (this.a.e.isActive()) {
                    this.a.e.q(86400);
                    this.a.e.o(86400);
                }
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                WaitTimes waitTimes = (WaitTimes) apiResponse.c;
                int i = apiResponse.a;
                if (i == 200 && waitTimes != null) {
                    int iA = waitTimes.a();
                    this.a.c.getChatRepository().a(iA);
                    int iB = waitTimes.b();
                    this.a.c.getCallRepository().a(iB);
                    if (this.a.e.isActive()) {
                        this.a.e.q(iA);
                        this.a.e.o(iB);
                        return;
                    }
                    return;
                }
                Logger.f("displayWaitingTime error with code [%d]", Integer.valueOf(i));
                if (this.a.e.isActive()) {
                    this.a.e.q(86400);
                    this.a.e.o(86400);
                }
            }
        });
        Menu menu2 = this.q;
        boolean zD = false;
        boolean zD2 = (menu2 == null || (channels = menu2.getChannels()) == null) ? false : channels.d();
        Menu menu3 = this.q;
        if (menu3 != null && (afterHoursMenuSetting = menu3.getAfterHoursMenuSetting()) != null && (messageA = afterHoursMenuSetting.a()) != null) {
            zD = messageA.d();
        }
        if (!zD2 || !zD) {
            b();
            return;
        }
        final ?? r0 = new TaskCallback<Company>() { // from class: co.ujet.android.app.channel.ChannelPresenter$updateWaitTimesAndMenuPath$1
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                this.a.b();
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(Company company) {
                AfterHoursMenuSetting afterHoursMenuSetting2;
                AfterHoursSetting afterHoursSettingA;
                Company company2 = company;
                if (!((company2 == null || (afterHoursSettingA = company2.a()) == null) ? false : afterHoursSettingA.a())) {
                    this.a.b();
                    return;
                }
                final ChannelPresenter channelPresenter = this.a;
                Menu menu4 = channelPresenter.q;
                AfterHoursMenuSetting.Message messageA2 = (menu4 == null || (afterHoursMenuSetting2 = menu4.getAfterHoursMenuSetting()) == null) ? null : afterHoursMenuSetting2.a();
                if (messageA2 == null || !messageA2.c()) {
                    channelPresenter.f.b(channelPresenter.k, new GetAudibleMessages.RequestValues(false), new UseCase.UseCaseCallback<GetAudibleMessages.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$displayAfterHoursMessage$1
                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            AudibleMessages.AudibleMessage audibleMessageB;
                            AudibleMessages.AudibleMessage audibleMessageA;
                            GetAudibleMessages.ResponseValue responseValue = (GetAudibleMessages.ResponseValue) obj;
                            Intrinsics.checkNotNullParameter(responseValue, "response");
                            AudibleMessages audibleMessages = responseValue.a;
                            String strB = null;
                            String strB2 = (audibleMessages.a() == null || (audibleMessageA = audibleMessages.a()) == null) ? null : audibleMessageA.b();
                            if (audibleMessages.b() != null && (audibleMessageB = audibleMessages.b()) != null) {
                                strB = audibleMessageB.b();
                            }
                            if (channelPresenter.e.isActive()) {
                                channelPresenter.e.a(strB2, strB);
                            }
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                            channelPresenter.b();
                        }
                    });
                } else if (channelPresenter.e.isActive()) {
                    channelPresenter.e.a(messageA2.a(), messageA2.b());
                }
            }
        };
        Company company = this.r;
        if (company != null) {
            r0.onTaskSuccess(company);
        } else {
            this.f.b(this.g, new GetCompany.RequestValues(true), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelPresenter$getCompany$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    ChannelPresenter channelPresenter = this.a;
                    Company company2 = responseValue.a;
                    channelPresenter.r = company2;
                    r0.onTaskSuccess(company2);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    r0.onTaskFailure();
                }
            });
        }
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        this.e.a(str, bundle);
    }

    public final void a(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        a(this.q);
        Menu menu = this.q;
        String recordingOption = menu != null ? menu.getRecordingOption() : null;
        if (recordingOption != null && recordingOption.length() != 0) {
            Intrinsics.areEqual("record_ask_user", recordingOption);
        }
        Menu menu2 = this.q;
        if (menu2 != null) {
            this.o.a(menu2, channel, this.r);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final void a(Menu menu) {
        boolean z;
        if (menu != null) {
            z = menu.getChannels().a(this.r).size() == 1 && !this.a.m;
        }
        this.u = z;
    }

    public final void a(ChannelType channelType) {
        if (this.e.isActive()) {
            this.e.a(channelType);
            this.s = true;
        }
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a() {
        d();
    }

    public static void a(ArrayList arrayList) {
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
        arrayList.remove(instantCallChannel);
        if (pstnCallChannel == null) {
            arrayList.add(new PstnCallChannel(instantCallChannel));
        } else {
            pstnCallChannel.a(true);
        }
        Logger.d("VoIP call is substituted because of bad network", new Object[0]);
    }
}
