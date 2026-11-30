package co.ujet.android.clean.presentation.menu;

import android.os.Bundle;
import co.ujet.android.app.channel.ChannelRouter;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent;
import co.ujet.android.clean.domain.menu.usecase.GetMenu;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventData;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.DeflectionToQueueSetting;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuContactOption;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ExternalDeflectionLinks;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.common.util.PreferredChannelUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.logger.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuPresenter;", "Lco/ujet/android/clean/presentation/menu/MenuContract$Presenter;", "Lco/ujet/android/app/channel/ChannelRouter$Delegate;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMenuPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPresenter.kt\nco/ujet/android/clean/presentation/menu/MenuPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,632:1\n808#2,11:633\n808#2,11:644\n1#3:655\n*S KotlinDebug\n*F\n+ 1 MenuPresenter.kt\nco/ujet/android/clean/presentation/menu/MenuPresenter\n*L\n208#1:633,11\n209#1:644,11\n*E\n"})
public final class MenuPresenter implements MenuContract.Presenter, ChannelRouter.Delegate {
    public final Configuration a;
    public final UjetContext b;
    public final LocalRepository c;
    public final MenuContract.View d;
    public final int e;
    public final boolean f;
    public boolean g;
    public final UseCaseHandler h;
    public final GetCompany i;
    public final GetMenu j;
    public final GetMenus k;
    public final GetSelectedMenu l;
    public final SaveSelectedMenu m;
    public final GetAudibleMessages n;
    public final DeflectedEventManager o;
    public final ChannelRouter p;
    public final Menu[] q;
    public final int r;
    public Menu s;
    public Menu[] t;
    public int u;
    public int v;
    public Company w;
    public boolean x;
    public boolean y;
    public double z;

    public MenuPresenter(Configuration configuration, UjetContext ujetContext, LocalRepository localRepository, MenuContract.View view, int i, boolean z, boolean z2, UseCaseHandler useCaseHandler, GetCompany getCompany, GetMenu getMenu, GetMenus getMenus, GetSelectedMenu getSelectedMenu, SaveSelectedMenu saveSelectedMenu, GetAudibleMessages getAudibleMessages, DeflectedEventManager deflectedEventManager, ChannelRouter channelRouter, Menu[] cachedCurrentMenus, int i2) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getMenu, "getMenu");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        Intrinsics.checkNotNullParameter(saveSelectedMenu, "saveSelectedMenu");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        Intrinsics.checkNotNullParameter(deflectedEventManager, "deflectedEventManager");
        Intrinsics.checkNotNullParameter(channelRouter, "channelRouter");
        Intrinsics.checkNotNullParameter(cachedCurrentMenus, "cachedCurrentMenus");
        this.a = configuration;
        this.b = ujetContext;
        this.c = localRepository;
        this.d = view;
        this.e = i;
        this.f = z;
        this.g = z2;
        this.h = useCaseHandler;
        this.i = getCompany;
        this.j = getMenu;
        this.k = getMenus;
        this.l = getSelectedMenu;
        this.m = saveSelectedMenu;
        this.n = getAudibleMessages;
        this.o = deflectedEventManager;
        this.p = channelRouter;
        this.q = cachedCurrentMenus;
        this.r = i2;
        this.z = 0.85d;
    }

    public final void a(boolean z) {
        Menu[] menuArr = this.t;
        if ((menuArr != null ? menuArr.length : 0) == 0) {
            this.d.K0();
        } else {
            if (menuArr == null) {
                return;
            }
            a(menuArr, z);
            if (this.d.isActive()) {
                this.d.F(true);
            }
        }
    }

    public final void b() {
        if (this.t != null) {
            a(true);
            c();
            return;
        }
        if (this.d.isActive()) {
            this.d.E();
        }
        int i = this.e;
        if (i != 0) {
            this.h.b(this.j, new GetMenu.RequestValues(i, this.b.c, false), new UseCase.UseCaseCallback<GetMenu.ResponseValue>() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$displayChildMenus$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    Menu[] children;
                    GetMenu.ResponseValue response = (GetMenu.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(response, "response");
                    MenuPresenter menuPresenter = this.a;
                    menuPresenter.s = response.a;
                    menuPresenter.c();
                    MenuPresenter menuPresenter2 = this.a;
                    Menu menu = menuPresenter2.s;
                    if (menu == null || (children = menu.getChildren()) == null) {
                        return;
                    }
                    menuPresenter2.t = children;
                    menuPresenter2.a(false);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (this.a.d.isActive()) {
                        this.a.d.p();
                        this.a.d.e();
                    }
                }
            });
        } else {
            this.h.b(this.k, new GetMenus.RequestValues(false, this.b.c, true), new UseCase.UseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$displayCachedRootMenus$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetMenus.ResponseValue response = (GetMenus.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(response, "response");
                    MenuPresenter menuPresenter = this.a;
                    menuPresenter.getClass();
                    Menu[] menuArr = response.a;
                    Intrinsics.checkNotNullExpressionValue(menuArr, "response.menus");
                    if (!(menuArr.length == 0)) {
                        Menu dapMenu = response.a[0];
                        if (response.b) {
                            dapMenu.isLeafMenu();
                        }
                        if (response.b) {
                            Menu[] children = dapMenu.getChildren();
                            Intrinsics.checkNotNullExpressionValue(children, "dapMenu.children");
                            if (children.length == 0) {
                                Menu[] menuArr2 = response.a;
                                Intrinsics.checkNotNullExpressionValue(menuArr2, "response.menus");
                                menuPresenter.a(menuArr2, false);
                            } else {
                                Menu[] children2 = dapMenu.getChildren();
                                Intrinsics.checkNotNullExpressionValue(children2, "dapMenu.children");
                                menuPresenter.a(children2, false);
                            }
                        } else {
                            Menu[] menuArr3 = response.a;
                            if (menuArr3.length > 1) {
                                Intrinsics.checkNotNullExpressionValue(menuArr3, "response.menus");
                                menuPresenter.a(menuArr3, false);
                            } else if (dapMenu.getRedirect() != null) {
                                Intrinsics.checkNotNullExpressionValue(dapMenu, "dapMenu");
                                MenuContactOption redirect = dapMenu.getRedirect();
                                Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
                                menuPresenter.p.a(dapMenu, redirect);
                            } else {
                                ArrayList arrayListA = dapMenu.getChannels().a(menuPresenter.w);
                                if (menuPresenter.d.isActive() && !menuPresenter.d.a(menuPresenter.z) && menuPresenter.y) {
                                    MenuPresenter.a(arrayListA);
                                }
                                if (arrayListA.size() == 1) {
                                    Intrinsics.checkNotNullExpressionValue(dapMenu, "dapMenu");
                                    menuPresenter.a(dapMenu, false);
                                } else if (arrayListA.size() == 0) {
                                    Menu[] menuArr4 = response.a;
                                    Intrinsics.checkNotNullExpressionValue(menuArr4, "response.menus");
                                    menuPresenter.a(menuArr4, false);
                                } else {
                                    Channel channelA = PreferredChannelUtil.a(arrayListA, menuPresenter.b.f);
                                    if (channelA != null) {
                                        MenuPresenter.a(dapMenu.getRecordingOption());
                                        ChannelRouter channelRouter = menuPresenter.p;
                                        Intrinsics.checkNotNullExpressionValue(dapMenu, "dapMenu");
                                        channelRouter.a(dapMenu, channelA, menuPresenter.w);
                                    } else {
                                        MenuContract.View view = menuPresenter.d;
                                        dapMenu.getId();
                                        view.O1();
                                    }
                                }
                            }
                        }
                    }
                    if (menuPresenter.d.isActive()) {
                        menuPresenter.d.F(false);
                    }
                    GetMenus.RequestValues requestValues = new GetMenus.RequestValues(true, menuPresenter.b.c, false);
                    Intrinsics.checkNotNullExpressionValue(requestValues, "createForceUpdated(ujetC…sKey, MenuFilter.VISIBLE)");
                    menuPresenter.h.a(menuPresenter.k, requestValues, new MenuPresenter$displayRootMenus$1(menuPresenter));
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    MenuPresenter menuPresenter = this.a;
                    GetMenus.RequestValues requestValues = new GetMenus.RequestValues(true, menuPresenter.b.c, false);
                    Intrinsics.checkNotNullExpressionValue(requestValues, "createForceUpdated(ujetC…sKey, MenuFilter.VISIBLE)");
                    menuPresenter.h.a(menuPresenter.k, requestValues, new MenuPresenter$displayRootMenus$1(menuPresenter));
                }
            });
            c();
        }
    }

    public final void c(Menu menu) {
        Channels channels;
        ArrayList arrayListA;
        if (menu == null || (channels = menu.getChannels()) == null || (arrayListA = channels.a(this.w)) == null || arrayListA.size() != 1) {
            return;
        }
        boolean z = this.a.m;
    }

    public final void d() {
        if (this.d.isActive()) {
            this.h.b(this.i, new GetCompany.RequestValues(true, 0), new EmptyUseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$getCachedCompany$1
                @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    double dDoubleValue;
                    GetCompany.ResponseValue response = (GetCompany.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Company company = response.a;
                    MenuPresenter menuPresenter = this.a;
                    company.getClass();
                    menuPresenter.getClass();
                    this.a.y = company.l();
                    MenuPresenter menuPresenter2 = this.a;
                    if (menuPresenter2.y) {
                        Double d = company.d();
                        if (d == null) {
                            d = Double.valueOf(menuPresenter2.a.k);
                        }
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = 0.85d;
                    }
                    menuPresenter2.z = dDoubleValue;
                    Logger.d("Fallback number sensitivity is [%.2f]", Double.valueOf(dDoubleValue));
                    MenuPresenter menuPresenter3 = this.a;
                    Intrinsics.checkNotNullExpressionValue(company, "company");
                    menuPresenter3.w = company;
                    menuPresenter3.c.setCompany(company);
                }
            });
            this.h.b(this.l, new GetSelectedMenu.RequestValues(this.b.c), new UseCase.UseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$getCachedSelectedMenu$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    GetSelectedMenu.ResponseValue response = (GetSelectedMenu.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.a.c(response.a);
                    MenuPresenter menuPresenter = this.a;
                    String recordingOption = response.a.getRecordingOption();
                    menuPresenter.getClass();
                    MenuPresenter.a(recordingOption);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    this.a.getClass();
                }
            });
            int i = this.r;
            if (i > 0) {
                this.u = i;
                MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MenuPresenter.a(this.f$0);
                    }
                }, 200L);
            } else {
                Menu[] menuArr = this.q;
                if (menuArr.length == 0) {
                    b();
                } else {
                    this.t = menuArr;
                    a(false);
                }
            }
            if (this.b.a.getBoolean("skip_splash", false) && this.f && !this.x) {
                this.h.a(this.i, new GetCompany.RequestValues(true), new MenuPresenter$getCompanyForceUpdated$1(this));
            }
            if (this.g) {
                this.h.a(this.n, new GetAudibleMessages.RequestValues(true));
                this.g = false;
            }
        }
    }

    public final void a(Menu[] menuArr, boolean z) {
        if (this.d.isActive()) {
            this.d.a(menuArr, z ? this.v : this.u);
        }
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a(String requestKey, Bundle result) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        this.d.a(requestKey, result);
    }

    public final void c() {
        if (this.d.isActive()) {
            Menu menu = this.s;
            if (menu == null) {
                this.d.u();
                return;
            }
            String name = menu.getName();
            if (name != null) {
                this.d.l(name);
            }
        }
    }

    public static final void c(MenuPresenter this$0, Menu selectedMenu) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedMenu, "$selectedMenu");
        if (this$0.d.isActive()) {
            this$0.d.h();
            MenuContract.View view = this$0.d;
            selectedMenu.getId();
            view.O1();
        }
    }

    public final void a(final Menu menu) {
        if (menu.getRedirect() != null) {
            a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MenuPresenter.a(this.f$0, menu);
                }
            });
            return;
        }
        if (!menu.isLeafMenu()) {
            Menu[] children = menu.getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "dapMenu.children");
            this.t = children;
            a(false);
            return;
        }
        final ArrayList arrayListA = menu.getChannels().a(this.w);
        if (arrayListA.size() == 0) {
            if (this.d.isActive()) {
                this.d.K0();
            }
        } else if (arrayListA.size() == 1) {
            a(menu, true);
        } else {
            a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    MenuPresenter.a(this.f$0, arrayListA, menu);
                }
            });
        }
    }

    public static final void a(MenuPresenter this$0, Menu dapMenu) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dapMenu, "$dapMenu");
        if (this$0.d.isActive()) {
            this$0.d.h();
        }
        MenuContactOption redirect = dapMenu.getRedirect();
        Intrinsics.checkNotNullExpressionValue(redirect, "dapMenu.redirect");
        this$0.p.a(dapMenu, redirect);
    }

    public static final void a(MenuPresenter this$0, List channelList, Menu dapMenu) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(channelList, "$channelList");
        Intrinsics.checkNotNullParameter(dapMenu, "$dapMenu");
        if (this$0.d.isActive() && !this$0.d.a(this$0.z) && this$0.y) {
            a(channelList);
        }
        Channel channelA = PreferredChannelUtil.a(channelList, this$0.b.f);
        if (channelA != null) {
            a(dapMenu.getRecordingOption());
            this$0.p.a(dapMenu, channelA, this$0.w);
        } else if (this$0.d.isActive()) {
            this$0.d.h();
            MenuContract.View view = this$0.d;
            dapMenu.getId();
            view.O1();
        }
    }

    public final void a(Menu menu, boolean z) {
        ArrayList arrayListA = menu.getChannels().a(this.w);
        if (arrayListA.isEmpty()) {
            return;
        }
        if (this.d.isActive() && !this.d.a(this.z) && this.y) {
            a(arrayListA);
        }
        Channel channel = (Channel) CollectionsKt.first((List) arrayListA);
        if (channel instanceof ExternalDeflectionLinks) {
            List links = ((ExternalDeflectionLinks) channel).getLinks();
            if (links == null || links.isEmpty()) {
                return;
            }
            if (links.size() != 1) {
                MenuContract.View view = this.d;
                menu.getId();
                view.O1();
                return;
            }
        }
        b(menu, z);
    }

    public final void b(final Menu menu) {
        a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MenuPresenter.b(this.f$0, menu);
            }
        });
    }

    public static final void b(MenuPresenter this$0, Menu selectedMenu) {
        int iB;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedMenu, "$selectedMenu");
        if (this$0.d.isActive()) {
            this$0.c(selectedMenu);
            a(selectedMenu.getRecordingOption());
            DeflectionToQueueSetting[] queueDeflection = selectedMenu.getQueueDeflection();
            if (queueDeflection != null && queueDeflection.length != 0) {
                int length = queueDeflection.length;
                for (int i = 0; i < length; i++) {
                    if (i == queueDeflection.length - 1) {
                        iB = selectedMenu.getId();
                    } else {
                        int i2 = i + 1;
                        iB = i2 < queueDeflection.length ? queueDeflection[i2].b() : 0;
                    }
                    String strA = queueDeflection[i].a();
                    Intrinsics.checkNotNullExpressionValue(strA, "deflectionToQueueSettings[i].deflectionType");
                    int iB2 = queueDeflection[i].b();
                    DeflectedEventManager deflectedEventManager = this$0.o;
                    deflectedEventManager.a();
                    String str = deflectedEventManager.h;
                    if (str != null && iB2 > 0 && iB > 0) {
                        deflectedEventManager.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.b(str, iB2, iB, strA))));
                    }
                }
            }
            if (selectedMenu.getRedirect() != null) {
                MenuContactOption redirect = selectedMenu.getRedirect();
                Intrinsics.checkNotNullExpressionValue(redirect, "selectedMenu.redirect");
                this$0.p.a(selectedMenu, redirect);
                return;
            }
            if (!selectedMenu.isLeafMenu()) {
                this$0.d.c(selectedMenu.getId());
                return;
            }
            ArrayList arrayListA = selectedMenu.getChannels().a(this$0.w);
            if (arrayListA.size() == 1) {
                this$0.a(selectedMenu, false);
                return;
            }
            if (this$0.d.isActive() && !this$0.d.a(this$0.z) && this$0.y) {
                a(arrayListA);
            }
            Channel channelA = PreferredChannelUtil.a(arrayListA, this$0.b.f);
            if (channelA != null) {
                a(selectedMenu.getRecordingOption());
                this$0.p.a(selectedMenu, channelA, this$0.w);
            } else {
                MenuContract.View view = this$0.d;
                selectedMenu.getId();
                view.O1();
            }
        }
    }

    public final void a(Menu menu, final Runnable runnable) {
        this.h.b(this.m, new SaveSelectedMenu.RequestValues(menu.getId(), this.b.c), new UseCase.UseCaseCallback<SaveSelectedMenu.ResponseValue>() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$saveSelectedMenu$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                SaveSelectedMenu.ResponseValue response = (SaveSelectedMenu.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                runnable.run();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                runnable.run();
            }
        });
    }

    public static void a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Intrinsics.areEqual("record_ask_user", str);
    }

    public static final void a(MenuPresenter this$0, Menu selectedMenu, List channelList) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedMenu, "$selectedMenu");
        Intrinsics.checkNotNullParameter(channelList, "$channelList");
        selectedMenu.isLeafMenu();
        this$0.getClass();
        this$0.c(selectedMenu);
        a(selectedMenu.getRecordingOption());
        this$0.p.a(selectedMenu, (Channel) channelList.get(0), this$0.w);
    }

    public static final void a(MenuPresenter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.t = this$0.q;
        this$0.a(false);
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a() {
        d();
    }

    public static void a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof InstantCallChannel) {
                arrayList.add(obj);
            }
        }
        InstantCallChannel instantCallChannel = (InstantCallChannel) CollectionsKt.firstOrNull((List) arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof PstnCallChannel) {
                arrayList2.add(obj2);
            }
        }
        PstnCallChannel pstnCallChannel = (PstnCallChannel) CollectionsKt.firstOrNull((List) arrayList2);
        if (instantCallChannel == null) {
            return;
        }
        instantCallChannel.a(false);
        list.remove(instantCallChannel);
        if (pstnCallChannel == null) {
            list.add(new PstnCallChannel(instantCallChannel));
        } else {
            pstnCallChannel.a(true);
        }
        Logger.d("VoIP call is substituted because of bad network", new Object[0]);
    }

    public final void b(final Menu menu, boolean z) {
        final ArrayList arrayListA = menu.getChannels().a(this.w);
        Channel channelA = PreferredChannelUtil.a(arrayListA, this.b.f);
        if (z) {
            if (channelA != null) {
                a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        MenuPresenter.a(this.f$0, menu, arrayListA);
                    }
                });
                return;
            } else if (this.a.m) {
                a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        MenuPresenter.c(this.f$0, menu);
                    }
                });
                return;
            } else {
                a(menu, new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuPresenter$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        MenuPresenter.b(this.f$0, menu, arrayListA);
                    }
                });
                return;
            }
        }
        if (channelA != null || !this.a.m) {
            c(menu);
            a(menu.getRecordingOption());
            this.p.a(menu, (Channel) arrayListA.get(0), this.w);
        } else {
            MenuContract.View view = this.d;
            menu.getId();
            view.O1();
        }
    }

    public static final void b(MenuPresenter this$0, Menu selectedMenu, List channelList) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedMenu, "$selectedMenu");
        Intrinsics.checkNotNullParameter(channelList, "$channelList");
        selectedMenu.isLeafMenu();
        this$0.getClass();
        this$0.c(selectedMenu);
        a(selectedMenu.getRecordingOption());
        this$0.p.a(selectedMenu, (Channel) channelList.get(0), this$0.w);
    }
}
