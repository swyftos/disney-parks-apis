package co.ujet.android.clean.presentation.email;

import android.text.TextUtils;
import co.ujet.android.UjetEventType;
import co.ujet.android.app.common.MenuData;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.email.usecase.SendEmail;
import co.ujet.android.clean.domain.enduser.usecase.GetEndUser;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.common.util.StringUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EmailPresenter implements EmailContract.Presenter {
    public final int A;
    public final String B;
    public final String C;
    public final List D = Arrays.asList(MediaFile.Status.Selected, MediaFile.Status.Pending);
    public final UjetContext a;
    public final EmailContract.View b;
    public final UseCaseHandler c;
    public final ChooseLanguage d;
    public final GetEndUser e;
    public final GetSelectedMenu f;
    public final GetMenuPath g;
    public final GetMenus h;
    public final UploadRepository i;
    public final LocalRepository j;
    public final SendEmail k;
    public final DeflectedEventManager l;
    public Menu m;
    public int n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final boolean y;
    public final int z;

    public EmailPresenter(UjetContext ujetContext, EmailContract.View view, UseCaseHandler useCaseHandler, GetSelectedMenu getSelectedMenu, GetMenuPath getMenuPath, GetMenus getMenus, ChooseLanguage chooseLanguage, GetEndUser getEndUser, UploadRepository uploadRepository, LocalRepository localRepository, SendEmail sendEmail, DeflectedEventManager deflectedEventManager, String str, String str2, boolean z) {
        this.a = ujetContext;
        this.b = view;
        this.c = useCaseHandler;
        this.f = getSelectedMenu;
        this.g = getMenuPath;
        this.h = getMenus;
        this.d = chooseLanguage;
        this.e = getEndUser;
        this.i = uploadRepository;
        this.j = localRepository;
        this.k = sendEmail;
        this.l = deflectedEventManager;
        this.B = str;
        this.C = str2;
        this.y = z;
        localRepository.setEmailSent(false);
        this.z = uploadRepository.a(MediaFile.Type.Photo);
        this.A = uploadRepository.a(MediaFile.Type.Video);
    }

    public final void a() {
        this.i.b();
        if (this.w) {
            if (this.b.isActive()) {
                this.b.r((this.u && this.v) || this.y);
            }
            this.w = false;
        } else if (this.b.isActive()) {
            this.b.t();
            this.b.finish();
        }
        f();
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.i.a(MediaFile.Status.Selected));
        arrayList.addAll(this.i.a(MediaFile.Status.Pending));
        return arrayList;
    }

    public final int c() {
        return b().size();
    }

    public final boolean d() {
        if (!SmartActionManager.o) {
            int iA = this.i.a(MediaFile.Type.Photo);
            int iA2 = this.i.a(MediaFile.Type.Video);
            if (iA < this.z || iA2 < this.A) {
                return false;
            }
        }
        return this.q && this.r;
    }

    public final void e() {
        boolean z = true;
        this.w = true;
        if (this.b.isActive()) {
            if (this.b.A0() || this.x) {
                this.b.c(true, false);
                return;
            }
            EmailContract.View view = this.b;
            if ((!this.u || !this.v) && !this.y) {
                z = false;
            }
            view.r(z);
            f();
        }
    }

    public final void f() {
        RateRepository rateRepository = this.j.getRateRepository();
        if (rateRepository.a.getBoolean("co.ujet.android.rate.possible", false)) {
            if (rateRepository.c() == null || rateRepository.c().getSurveyEnabled() == null || !rateRepository.c().getSurveyEnabled().booleanValue()) {
                if (rateRepository.b()) {
                    this.b.j();
                }
            } else {
                rateRepository.c(false);
                rateRepository.d();
                this.b.b();
            }
        }
    }

    public final void g() {
        h();
        if (!this.t) {
            this.c.a(this.e, new GetEndUser.RequestValues(), new UseCase.UseCaseCallback<GetEndUser.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.2
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetEndUser.ResponseValue responseValue = (GetEndUser.ResponseValue) obj;
                    EmailPresenter emailPresenter = EmailPresenter.this;
                    emailPresenter.t = true;
                    if (emailPresenter.b.isActive()) {
                        String strD = responseValue.a.d();
                        if (strD.startsWith("Mobile User - ")) {
                            strD = null;
                        }
                        if (!TextUtils.isEmpty(strD)) {
                            EmailPresenter.this.b.i(strD);
                        }
                        String strB = responseValue.a.b();
                        if (!TextUtils.isEmpty(strB)) {
                            EmailPresenter.this.b.m(strB);
                            EmailPresenter emailPresenter2 = EmailPresenter.this;
                            emailPresenter2.getClass();
                            emailPresenter2.q = !TextUtils.isEmpty(strB) && StringUtil.a(strB);
                            EmailPresenter.this.b.a(Boolean.FALSE);
                        }
                        EmailPresenter emailPresenter3 = EmailPresenter.this;
                        emailPresenter3.b.g(emailPresenter3.d());
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                }
            });
        }
        if (!this.s) {
            this.c.a(this.f, new GetSelectedMenu.RequestValues(this.a.c), new EmptyUseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.3
                @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    String instructionMessage;
                    EmailPresenter emailPresenter = EmailPresenter.this;
                    emailPresenter.s = true;
                    Menu menu = ((GetSelectedMenu.ResponseValue) obj).a;
                    emailPresenter.m = menu;
                    emailPresenter.n = menu.getId();
                    Channels channels = EmailPresenter.this.m.getChannels();
                    EmailPresenter.this.u = channels.a(null).size() == 1 && !Configuration.Companion.a().m;
                    EmailChannel emailChannel = channels.getEmailChannel();
                    if (EmailPresenter.this.b.isActive() && emailChannel != null && (instructionMessage = emailChannel.getInstructionMessage()) != null) {
                        EmailPresenter.this.b.D(instructionMessage);
                    }
                    final EmailPresenter emailPresenter2 = EmailPresenter.this;
                    emailPresenter2.c.a(emailPresenter2.g, new GetMenuPath.RequestValues(emailPresenter2.m.getId(), emailPresenter2.a.c), new UseCase.UseCaseCallback<GetMenuPath.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.4
                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj2) {
                            EmailPresenter emailPresenter3 = EmailPresenter.this;
                            emailPresenter3.p = ((GetMenuPath.ResponseValue) obj2).a;
                            if (emailPresenter3.b.isActive()) {
                                EmailPresenter emailPresenter4 = EmailPresenter.this;
                                EmailContract.View view = emailPresenter4.b;
                                UjetEventType ujetEventType = UjetEventType.EmailClicked;
                                MenuData menuData = new MenuData(String.valueOf(emailPresenter4.n), emailPresenter4.m.getName(), emailPresenter4.p, emailPresenter4.a.c);
                                boolean z = EmailPresenter.this.b().size() > 0;
                                HashMap map = new HashMap();
                                EventNotificationDataHelper.a(map);
                                map.put("menu_name", menuData.b);
                                map.put("menu_id", menuData.a);
                                map.put("menu_path", menuData.c);
                                if (!TextUtils.isEmpty(menuData.d)) {
                                    map.put("menu_key", menuData.d);
                                }
                                map.put("event_name", ujetEventType.getValue());
                                if (ujetEventType == UjetEventType.EmailSubmitted) {
                                    map.put("has_attachments", Boolean.valueOf(z));
                                }
                                view.a(map);
                            }
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                        }
                    });
                    PreSessionSmartActionSetting preSessionSmartActionSettingB = EmailPresenter.this.m.getSdkMenuSetting().b();
                    if (preSessionSmartActionSettingB != null) {
                        EmailPresenter emailPresenter3 = EmailPresenter.this;
                        emailPresenter3.x = preSessionSmartActionSettingB.a(emailPresenter3.m, channels.getEmailChannel());
                    }
                }
            });
        }
        this.c.a(this.d, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.5
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                EmailPresenter.this.o = ((ChooseLanguage.ResponseValue) obj).a;
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
        this.c.b(this.h, new GetMenus.RequestValues(false, this.a.c, true), new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.6
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                EmailPresenter emailPresenter = EmailPresenter.this;
                boolean z = false;
                if (responseValue.b) {
                    Menu[] menuArr = responseValue.a;
                    if (menuArr.length > 0 && menuArr[0].isLeafMenu()) {
                        z = true;
                    }
                }
                emailPresenter.v = z;
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
    }

    public final void h() {
        if (this.b.isActive()) {
            if (b().size() > 0) {
                UploadRepository uploadRepository = this.i;
                uploadRepository.getClass();
                MediaFile.Status status = MediaFile.Status.Selected;
                List listListOf = CollectionsKt.listOf(new MediaFile.Status[]{status, MediaFile.Status.Pending});
                uploadRepository.c();
                boolean z = 5 <= uploadRepository.a(listListOf).size();
                Logger.b("is full : %s", Boolean.valueOf(z));
                if (z) {
                    this.b.D(false);
                } else {
                    UploadRepository uploadRepository2 = this.i;
                    uploadRepository2.getClass();
                    Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                    List listListOf2 = CollectionsKt.listOf(status);
                    uploadRepository2.c();
                    Logger.b("media number : %d", Integer.valueOf(uploadRepository2.a(listListOf2).size()));
                    this.b.D(true);
                }
            } else {
                this.b.D(true);
            }
        }
        if (this.b.isActive()) {
            this.b.a(FileUtil.getFileSizeInMB(this.i.b(this.D)), FileUtil.getFileSizeInMB(this.i.c(this.D)), b().size());
            this.b.H();
        }
    }
}
