package co.ujet.android.activity;

import co.ujet.android.UjetPreferredChannel;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.inappivrcall.usecase.InvalidateInAppIvrCallArgs;
import co.ujet.android.clean.domain.inappivrcall.usecase.SaveInAppIvrCallArgs;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.FaqSetting;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuContactOption;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/activity/UjetActivityPresenter;", "Lco/ujet/android/activity/UjetActivityContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetActivityPresenter implements UjetActivityContract.Presenter {
    public final UjetContext a;
    public final LocalRepository b;
    public final UseCaseHandler c;
    public final SaveInAppIvrCallArgs d;
    public final InvalidateInAppIvrCallArgs e;
    public final GetMenus f;
    public final UjetActivityContract.View g;
    public Integer h;
    public Boolean i;
    public Boolean j;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CallType.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public UjetActivityPresenter(UjetActivityContract.View view, UjetContext ujetContext, LocalRepository localRepository, UseCaseHandler useCaseHandler, SaveInAppIvrCallArgs saveInAppIvrCallArgs, InvalidateInAppIvrCallArgs invalidateInAppIvrCallArgs, GetMenus getMenus, Integer num, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(saveInAppIvrCallArgs, "saveInAppIvrCallArgs");
        Intrinsics.checkNotNullParameter(invalidateInAppIvrCallArgs, "invalidateInAppIvrCallArgs");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        this.a = ujetContext;
        this.b = localRepository;
        this.c = useCaseHandler;
        this.d = saveInAppIvrCallArgs;
        this.e = invalidateInAppIvrCallArgs;
        this.f = getMenus;
        Object objCheckNotNull = Preconditions.checkNotNull(view);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(view)");
        this.g = (UjetActivityContract.View) objCheckNotNull;
        if (num != null && bool != null) {
            int iIntValue = num.intValue();
            boolean zBooleanValue = bool.booleanValue();
            this.h = num;
            useCaseHandler.a(saveInAppIvrCallArgs, new SaveInAppIvrCallArgs.RequestValues(new InAppIvrCallArgs(iIntValue, zBooleanValue)));
        }
        this.i = bool2;
        this.j = bool3;
    }

    public final void a(Call call) {
        if (this.g.isActive()) {
            CallType callTypeV = call.v();
            if (callTypeV == null) {
                Logger.f("Can't restore the communication due to the unexpected call type " + call, new Object[0]);
                d();
                return;
            }
            int iOrdinal = callTypeV.ordinal();
            if (iOrdinal == 0) {
                this.g.d(call.getId());
                if (!callTypeV.a()) {
                    return;
                }
            } else {
                if (iOrdinal == 1) {
                    if (call.u() == CallStatus.Connecting || call.u() == CallStatus.Connected || call.u() == CallStatus.VaAssigned || call.u() == CallStatus.VaConnected) {
                        this.g.d(call.getId());
                        return;
                    } else {
                        this.g.Z1();
                        return;
                    }
                }
                if (!callTypeV.a()) {
                    Logger.f("Can't restore the communication so start new session", new Object[0]);
                    d();
                    return;
                }
            }
            this.g.H1();
        }
    }

    public final void b() {
        if (this.g.isActive() && this.g.isEmpty()) {
            c();
        }
    }

    public final void c() {
        CallType callTypeV;
        if (this.b.isOngoingPsa()) {
            this.g.c2();
            return;
        }
        if (this.g.w0()) {
            this.g.a0();
            return;
        }
        Boolean bool = this.j;
        if (bool != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.g.L(false);
            this.j = Boolean.FALSE;
            return;
        }
        if (this.g.F1()) {
            this.g.X1();
            return;
        }
        if (this.g.t1()) {
            Call call = this.b.getCall();
            if (call != null && (callTypeV = call.v()) != null && callTypeV.a() && call.B()) {
                Logger.b("Resume in-app ivr call", new Object[0]);
                if (this.g.isActive()) {
                    this.g.H1();
                    return;
                }
                return;
            }
            if (a()) {
                return;
            }
            if (this.g.isActive()) {
                this.g.k1();
                this.g.e2();
            }
            d();
            return;
        }
        if (this.h != null) {
            this.g.H1();
            return;
        }
        if (a()) {
            return;
        }
        Call call2 = this.b.getCall();
        if (call2 == null || call2.v() != CallType.Scheduled) {
            if (this.g.a2()) {
                d();
                return;
            }
            return;
        }
        Call call3 = this.b.getCall();
        if (call3 != null && call3.B()) {
            a(call3);
            Logger.b("Resume the call %d", Integer.valueOf(call3.getId()));
        } else {
            if (a()) {
                return;
            }
            d();
        }
    }

    public final void d() {
        FaqSetting faqSettingE;
        String str;
        Logger.e("Start a new session", new Object[0]);
        Company company = this.b.getCompany();
        boolean z = (company == null || company.e() == null || (faqSettingE = company.e()) == null || !faqSettingE.b() || ((str = this.a.c) != null && str.length() != 0)) ? false : true;
        this.b.clearSessionData();
        this.c.a(this.e, new InvalidateInAppIvrCallArgs.RequestValues());
        if (this.g.isActive()) {
            if (this.a.c != null) {
                if (this.g.isActive()) {
                    this.c.b(this.f, new GetMenus.RequestValues(false, this.a.c, true), new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.activity.UjetActivityPresenter$getCachedRootMenus$1

                        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] a;

                            static {
                                int[] iArr = new int[UjetPreferredChannel.values().length];
                                try {
                                    iArr[UjetPreferredChannel.UjetPreferredChannelChat.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[UjetPreferredChannel.UjetPreferredChannelCall.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                a = iArr;
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:35:0x007c  */
                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            UjetActivityPresenter ujetActivityPresenter;
                            ChannelType channelType;
                            GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                            if (responseValue != null) {
                                if (responseValue.b) {
                                    Menu[] menuArr = responseValue.a;
                                    Intrinsics.checkNotNullExpressionValue(menuArr, "menus");
                                    if (menuArr.length == 0) {
                                        ujetActivityPresenter = this.a;
                                    } else {
                                        Menu menu = menuArr[0];
                                        if (menu.getRedirect() != null) {
                                            UjetActivityContract.View view = this.a.g;
                                            MenuContactOption redirect = menu.getRedirect();
                                            Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
                                            if (redirect.e()) {
                                                channelType = ChannelType.ChannelRedirectionWebsite;
                                            } else if (redirect.d()) {
                                                channelType = ChannelType.ChannelRedirectionPhoneCall;
                                            } else if (redirect.c()) {
                                                channelType = ChannelType.ChannelRedirectionMessage;
                                            } else {
                                                channelType = redirect.f() ? ChannelType.ChannelRedirectionVoiceMail : ChannelType.ChannelNone;
                                            }
                                            view.b(channelType);
                                            return;
                                        }
                                        if (menu.isLeafMenu()) {
                                            Channels channels = menu.getChannels();
                                            Intrinsics.checkNotNullExpressionValue(channels, "dapMenu.channels");
                                            if (channels.a(null).size() > 0) {
                                                this.a.g.N0();
                                                return;
                                            }
                                            ujetActivityPresenter = this.a;
                                        } else {
                                            ujetActivityPresenter = this.a;
                                        }
                                    }
                                } else {
                                    ujetActivityPresenter = this.a;
                                }
                            } else {
                                ujetActivityPresenter = this.a;
                            }
                            ujetActivityPresenter.g.L(false);
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                            UjetPreferredChannel ujetPreferredChannel = this.a.a.f;
                            int i = ujetPreferredChannel == null ? -1 : WhenMappings.a[ujetPreferredChannel.ordinal()];
                            if (i == 1) {
                                this.a.g.H0();
                                return;
                            }
                            if (i != 2) {
                                this.a.g.L(false);
                            } else if (this.a.g.W1()) {
                                this.a.g.Y0();
                            } else {
                                this.a.g.W();
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Boolean bool = this.i;
            if (bool != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                this.g.B1();
                return;
            }
            if (!this.a.a.getBoolean("skip_splash", false)) {
                this.g.B();
            } else if (z) {
                this.g.q();
            } else {
                this.g.L(true);
            }
        }
    }

    public final boolean a() {
        RateRepository rateRepository = this.b.getRateRepository();
        if (rateRepository.a.getBoolean("co.ujet.android.survey.unanswered", false)) {
            if (this.g.isActive()) {
                this.g.b();
            }
            Logger.e("Resume survey screen", new Object[0]);
            return true;
        }
        if (!rateRepository.b()) {
            rateRepository.a();
            return false;
        }
        if (this.g.isActive()) {
            this.g.O0();
        }
        Logger.e("Resume rating", new Object[0]);
        return true;
    }
}
