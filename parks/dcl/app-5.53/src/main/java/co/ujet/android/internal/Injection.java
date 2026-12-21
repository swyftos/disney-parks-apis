package co.ujet.android.internal;

import android.content.Context;
import co.ujet.android.UjetErrorCallback;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiRunner;
import co.ujet.android.api.lib.Authenticator;
import co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl;
import co.ujet.android.clean.data.audiblemessages.source.AudibleMessageLocalDataSource;
import co.ujet.android.clean.data.audiblemessages.source.AudibleMessageRemoteDataSource;
import co.ujet.android.clean.data.company.CompanyRepositoryImpl;
import co.ujet.android.clean.data.company.source.CompanyLocalDataSource;
import co.ujet.android.clean.data.company.source.CompanyRemoteDataSource;
import co.ujet.android.clean.data.deflectedevent.DeflectedEventRepositoryImpl;
import co.ujet.android.clean.data.device.DeviceRepositoryImpl;
import co.ujet.android.clean.data.enduser.EndUserRepositoryImpl;
import co.ujet.android.clean.data.inappivrcall.InAppIvrCallRepositoryImpl;
import co.ujet.android.clean.data.inappivrcall.source.InAppIvrCallLocalDataSource;
import co.ujet.android.clean.data.inappivrcall.source.InAppIvrCallRemoteDataSource;
import co.ujet.android.clean.data.menu.MenuRepositoryImpl;
import co.ujet.android.clean.data.menu.source.MenuLocalDataSource;
import co.ujet.android.clean.data.menu.source.MenuRemoteDataSource;
import co.ujet.android.clean.data.survey.SurveyRepositoryImpl;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent;
import co.ujet.android.clean.domain.device.usecase.GetPhoneNumber;
import co.ujet.android.clean.domain.enduser.usecase.SaveEndUser;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.presentation.UseCaseMainThreadExecutor;
import co.ujet.android.clean.presentation.UseCaseThreadPoolScheduler;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.clean.presentation.general.UjetErrorHandler;
import co.ujet.android.clean.util.AppExecutors;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.ui.style.UjetStyle;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/internal/Injection;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class Injection {
    public static final ApiManager a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configurationA = Configuration.Companion.a();
        AppExecutors appExecutorsA = a();
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        Configuration configurationA2 = Configuration.Companion.a();
        Uson uson2 = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson2, "getInstance()");
        AppExecutors appExecutorsA2 = a();
        Authenticator authenticatorC = c(context);
        UjetErrorHandler ujetErrorHandlerN = n(context);
        Intrinsics.checkNotNullParameter(configurationA2, "configuration");
        Intrinsics.checkNotNullParameter(uson2, "serializer");
        Intrinsics.checkNotNullParameter(appExecutorsA2, "appExecutors");
        Intrinsics.checkNotNullParameter(authenticatorC, "authenticator");
        Intrinsics.checkNotNullParameter(ujetErrorHandlerN, "ujetErrorHandler");
        ApiRunner apiRunner = ApiRunner.h;
        if (apiRunner == null) {
            apiRunner = new ApiRunner(configurationA2, uson2, appExecutorsA2, authenticatorC, ujetErrorHandlerN);
            ApiRunner.h = apiRunner;
        }
        Intrinsics.checkNotNullParameter(configurationA, "configuration");
        Intrinsics.checkNotNullParameter(appExecutorsA, "appExecutors");
        Intrinsics.checkNotNullParameter(uson, "serializer");
        Intrinsics.checkNotNullParameter(apiRunner, "apiRunner");
        ApiManager apiManager = ApiManager.e;
        if (apiManager != null) {
            return apiManager;
        }
        ApiManager apiManager2 = new ApiManager(configurationA, appExecutorsA, uson, apiRunner);
        ApiManager.e = apiManager2;
        return apiManager2;
    }

    public static AudibleMessageRepositoryImpl b(Context context) {
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = AudibleMessageLocalDataSource.c;
        AudibleMessageLocalDataSource audibleMessageLocalDataSource = weakReference != null ? (AudibleMessageLocalDataSource) weakReference.get() : null;
        if (audibleMessageLocalDataSource == null) {
            audibleMessageLocalDataSource = new AudibleMessageLocalDataSource(context, uson);
            AudibleMessageLocalDataSource.c = new WeakReference(audibleMessageLocalDataSource);
        }
        ApiManager apiManagerA = a(context);
        WeakReference weakReference2 = AudibleMessageRemoteDataSource.b;
        AudibleMessageRemoteDataSource audibleMessageRemoteDataSource = weakReference2 == null ? null : (AudibleMessageRemoteDataSource) weakReference2.get();
        if (audibleMessageRemoteDataSource == null) {
            audibleMessageRemoteDataSource = new AudibleMessageRemoteDataSource(apiManagerA);
            AudibleMessageRemoteDataSource.b = new WeakReference(audibleMessageRemoteDataSource);
        }
        WeakReference weakReference3 = AudibleMessageRepositoryImpl.d;
        AudibleMessageRepositoryImpl audibleMessageRepositoryImpl = weakReference3 != null ? (AudibleMessageRepositoryImpl) weakReference3.get() : null;
        if (audibleMessageRepositoryImpl == null) {
            audibleMessageRepositoryImpl = new AudibleMessageRepositoryImpl(audibleMessageLocalDataSource, audibleMessageRemoteDataSource);
            AudibleMessageRepositoryImpl.d = new WeakReference(audibleMessageRepositoryImpl);
        }
        Intrinsics.checkNotNullExpressionValue(audibleMessageRepositoryImpl, "getInstance(\n           …lient(context))\n        )");
        return audibleMessageRepositoryImpl;
    }

    public static final Authenticator c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configurationA = Configuration.Companion.a();
        AppExecutors appExecutorsA = a();
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        UseCaseHandler useCaseHandlerD = d();
        SaveEndUser saveEndUser = new SaveEndUser(g(context));
        Intrinsics.checkNotNullParameter(context, "context");
        GetPhoneNumber getPhoneNumber = new GetPhoneNumber(f(context));
        Intrinsics.checkNotNullParameter(configurationA, "configuration");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appExecutorsA, "appExecutors");
        Intrinsics.checkNotNullParameter(uson, "serializer");
        Intrinsics.checkNotNullParameter(useCaseHandlerD, "useCaseHandler");
        Intrinsics.checkNotNullParameter(saveEndUser, "saveEndUser");
        Intrinsics.checkNotNullParameter(getPhoneNumber, "getPhoneNumber");
        Authenticator authenticator = Authenticator.s;
        if (authenticator != null) {
            return authenticator;
        }
        Authenticator authenticator2 = new Authenticator(configurationA, context, appExecutorsA, uson, useCaseHandlerD, saveEndUser, getPhoneNumber);
        Authenticator.s = authenticator2;
        return authenticator2;
    }

    public static CompanyRepositoryImpl d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = CompanyLocalDataSource.d;
        CompanyLocalDataSource companyLocalDataSource = weakReference != null ? (CompanyLocalDataSource) weakReference.get() : null;
        if (companyLocalDataSource == null) {
            companyLocalDataSource = new CompanyLocalDataSource(context, uson);
            CompanyLocalDataSource.d = new WeakReference(companyLocalDataSource);
        }
        ApiManager apiManagerA = a(context);
        WeakReference weakReference2 = CompanyRemoteDataSource.b;
        CompanyRemoteDataSource companyRemoteDataSource = weakReference2 == null ? null : (CompanyRemoteDataSource) weakReference2.get();
        if (companyRemoteDataSource == null) {
            companyRemoteDataSource = new CompanyRemoteDataSource(apiManagerA);
            CompanyRemoteDataSource.b = new WeakReference(companyRemoteDataSource);
        }
        WeakReference weakReference3 = CompanyRepositoryImpl.d;
        CompanyRepositoryImpl companyRepositoryImpl = weakReference3 != null ? (CompanyRepositoryImpl) weakReference3.get() : null;
        if (companyRepositoryImpl == null) {
            companyRepositoryImpl = new CompanyRepositoryImpl(companyLocalDataSource, companyRemoteDataSource);
            CompanyRepositoryImpl.d = new WeakReference(companyRepositoryImpl);
        }
        Intrinsics.checkNotNullExpressionValue(companyRepositoryImpl, "getInstance(\n           …lient(context))\n        )");
        return companyRepositoryImpl;
    }

    public static final DeflectedEventManager e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UjetContext ujetContextM = m(context);
        UseCaseHandler useCaseHandlerD = d();
        ApiManager apiManagerA = a(context);
        if (DeflectedEventRepositoryImpl.b == null) {
            DeflectedEventRepositoryImpl.b = new DeflectedEventRepositoryImpl(apiManagerA);
        }
        DeflectedEventRepositoryImpl deflectedEventRepositoryImpl = DeflectedEventRepositoryImpl.b;
        Intrinsics.checkNotNullExpressionValue(deflectedEventRepositoryImpl, "getInstance(provideApiClient(context))");
        SendDeflectedEvent sendDeflectedEvent = new SendDeflectedEvent(deflectedEventRepositoryImpl);
        Intrinsics.checkNotNullParameter(context, "context");
        GetSelectedMenuId getSelectedMenuId = new GetSelectedMenuId(k(context));
        Intrinsics.checkNotNullParameter(context, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(i(context));
        Intrinsics.checkNotNullParameter(context, "context");
        GetCompany getCompany = new GetCompany(d(context));
        if (DeflectedEventManager.l == null) {
            DeflectedEventManager.l = new DeflectedEventManager(ujetContextM, useCaseHandlerD, sendDeflectedEvent, getSelectedMenuId, chooseLanguage, getCompany);
        }
        DeflectedEventManager deflectedEventManager = DeflectedEventManager.l;
        Intrinsics.checkNotNullExpressionValue(deflectedEventManager, "getInstance(\n           …ompany(context)\n        )");
        return deflectedEventManager;
    }

    public static DeviceRepositoryImpl f(Context context) {
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = DeviceRepositoryImpl.d;
        DeviceRepositoryImpl deviceRepositoryImpl = weakReference != null ? (DeviceRepositoryImpl) weakReference.get() : null;
        if (deviceRepositoryImpl == null) {
            deviceRepositoryImpl = new DeviceRepositoryImpl(context, uson);
            DeviceRepositoryImpl.d = new WeakReference(deviceRepositoryImpl);
        }
        Intrinsics.checkNotNullExpressionValue(deviceRepositoryImpl, "getInstance(context, provideSerializer())");
        return deviceRepositoryImpl;
    }

    public static EndUserRepositoryImpl g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        if (EndUserRepositoryImpl.c == null) {
            EndUserRepositoryImpl.c = new EndUserRepositoryImpl(context, uson);
        }
        EndUserRepositoryImpl endUserRepositoryImpl = EndUserRepositoryImpl.c;
        Intrinsics.checkNotNullExpressionValue(endUserRepositoryImpl, "getInstance(\n           …ideSerializer()\n        )");
        return endUserRepositoryImpl;
    }

    public static InAppIvrCallRepositoryImpl h(Context context) {
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = InAppIvrCallLocalDataSource.c;
        InAppIvrCallLocalDataSource inAppIvrCallLocalDataSource = weakReference != null ? (InAppIvrCallLocalDataSource) weakReference.get() : null;
        if (inAppIvrCallLocalDataSource == null) {
            inAppIvrCallLocalDataSource = new InAppIvrCallLocalDataSource(context, uson);
            InAppIvrCallLocalDataSource.c = new WeakReference(inAppIvrCallLocalDataSource);
        }
        ApiManager apiManagerA = a(context);
        WeakReference weakReference2 = InAppIvrCallRemoteDataSource.b;
        InAppIvrCallRemoteDataSource inAppIvrCallRemoteDataSource = weakReference2 == null ? null : (InAppIvrCallRemoteDataSource) weakReference2.get();
        if (inAppIvrCallRemoteDataSource == null) {
            inAppIvrCallRemoteDataSource = new InAppIvrCallRemoteDataSource(apiManagerA);
            InAppIvrCallRemoteDataSource.b = new WeakReference(inAppIvrCallRemoteDataSource);
        }
        WeakReference weakReference3 = InAppIvrCallRepositoryImpl.c;
        InAppIvrCallRepositoryImpl inAppIvrCallRepositoryImpl = weakReference3 != null ? (InAppIvrCallRepositoryImpl) weakReference3.get() : null;
        if (inAppIvrCallRepositoryImpl == null) {
            inAppIvrCallRepositoryImpl = new InAppIvrCallRepositoryImpl(inAppIvrCallLocalDataSource, inAppIvrCallRemoteDataSource);
            InAppIvrCallRepositoryImpl.c = new WeakReference(inAppIvrCallRepositoryImpl);
        }
        Intrinsics.checkNotNullExpressionValue(inAppIvrCallRepositoryImpl, "getInstance(\n           …lient(context))\n        )");
        return inAppIvrCallRepositoryImpl;
    }

    public static LanguageChooser i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale localeA = LocaleUtil.a(context);
        Configuration configurationA = Configuration.Companion.a();
        CompanyRepositoryImpl companyRepositoryImplD = d(context);
        EndUserRepositoryImpl endUserRepositoryImplG = g(context);
        DeviceRepositoryImpl deviceRepositoryImplF = f(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        return new LanguageChooser(localeA, configurationA, companyRepositoryImplD, endUserRepositoryImplG, deviceRepositoryImplF, localRepository);
    }

    public static final LocalRepository j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        return localRepository;
    }

    public static MenuRepositoryImpl k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = MenuLocalDataSource.d;
        MenuLocalDataSource menuLocalDataSource = weakReference != null ? (MenuLocalDataSource) weakReference.get() : null;
        if (menuLocalDataSource == null) {
            menuLocalDataSource = new MenuLocalDataSource(context, uson);
            MenuLocalDataSource.d = new WeakReference(menuLocalDataSource);
        }
        ApiManager apiManagerA = a(context);
        WeakReference weakReference2 = MenuRemoteDataSource.b;
        MenuRemoteDataSource menuRemoteDataSource = weakReference2 != null ? (MenuRemoteDataSource) weakReference2.get() : null;
        if (menuRemoteDataSource == null) {
            menuRemoteDataSource = new MenuRemoteDataSource(apiManagerA);
            MenuRemoteDataSource.b = new WeakReference(menuRemoteDataSource);
        }
        WeakReference weakReference3 = MenuRepositoryImpl.d;
        MenuRepositoryImpl menuRepositoryImpl = weakReference3 != null ? (MenuRepositoryImpl) weakReference3.get() : null;
        if (menuRepositoryImpl == null) {
            menuRepositoryImpl = new MenuRepositoryImpl(menuLocalDataSource, menuRemoteDataSource);
            MenuRepositoryImpl.d = new WeakReference(menuRepositoryImpl);
        }
        Intrinsics.checkNotNullExpressionValue(menuRepositoryImpl, "getInstance(\n           …lient(context))\n        )");
        return menuRepositoryImpl;
    }

    public static SurveyRepositoryImpl l(Context context) {
        ApiManager apiManagerA = a(context);
        Intrinsics.checkNotNullParameter(apiManagerA, "apiClient");
        if (SurveyRepositoryImpl.b == null) {
            SurveyRepositoryImpl.b = new SurveyRepositoryImpl(apiManagerA);
        }
        SurveyRepositoryImpl surveyRepositoryImpl = SurveyRepositoryImpl.b;
        Intrinsics.checkNotNull(surveyRepositoryImpl, "null cannot be cast to non-null type co.ujet.android.clean.data.survey.SurveyRepositoryImpl");
        return surveyRepositoryImpl;
    }

    public static final UjetContext m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (UjetContext.g == null) {
            UjetContext.g = new UjetContext(context);
        }
        UjetContext ujetContext = UjetContext.g;
        Intrinsics.checkNotNullExpressionValue(ujetContext, "getInstance(context)");
        return ujetContext;
    }

    public static UjetErrorHandler n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UjetErrorCallback ujetErrorCallback = UjetInternal.getUjetErrorCallback();
        UjetErrorListener ujetErrorListener = UjetInternal.getUjetErrorListener();
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        WeakReference weakReference = CompanyLocalDataSource.d;
        CompanyLocalDataSource companyLocalDataSource = weakReference != null ? (CompanyLocalDataSource) weakReference.get() : null;
        if (companyLocalDataSource == null) {
            companyLocalDataSource = new CompanyLocalDataSource(context, uson);
            CompanyLocalDataSource.d = new WeakReference(companyLocalDataSource);
        }
        return new UjetErrorHandler(ujetErrorCallback, ujetErrorListener, context, companyLocalDataSource);
    }

    public static final UjetStyle o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UjetStyle.INSTANCE.getInstance(context, (co.ujet.android.modulemanager.entrypoints.configuration.Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(co.ujet.android.modulemanager.entrypoints.configuration.Configuration.class));
    }

    public static final UploadRepository p(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference weakReference = UploadRepository.g;
        UploadRepository uploadRepository = weakReference != null ? (UploadRepository) weakReference.get() : null;
        if (uploadRepository != null) {
            return uploadRepository;
        }
        UploadRepository uploadRepository2 = new UploadRepository(context);
        UploadRepository.g = new WeakReference(uploadRepository2);
        return uploadRepository2;
    }

    public static final Configuration b() {
        return Configuration.Companion.a();
    }

    public static final UseCaseHandler d() {
        if (UseCaseHandler.c == null) {
            UseCaseHandler.c = new UseCaseHandler(new UseCaseThreadPoolScheduler(), new UseCaseMainThreadExecutor());
        }
        UseCaseHandler useCaseHandler = UseCaseHandler.c;
        Intrinsics.checkNotNullExpressionValue(useCaseHandler, "getInstance()");
        return useCaseHandler;
    }

    public static UjetEventNotificationManager c() {
        UjetEventNotificationManager ujetEventNotificationManager;
        UjetEventNotificationManager.Companion companion = UjetEventNotificationManager.e;
        UjetEventNotificationManager ujetEventNotificationManager2 = UjetEventNotificationManager.f;
        if (ujetEventNotificationManager2 != null) {
            return ujetEventNotificationManager2;
        }
        synchronized (companion) {
            ujetEventNotificationManager = UjetEventNotificationManager.f;
            if (ujetEventNotificationManager == null) {
                ujetEventNotificationManager = new UjetEventNotificationManager();
                UjetEventNotificationManager.f = ujetEventNotificationManager;
            }
        }
        return ujetEventNotificationManager;
    }

    public static final AppExecutors a() {
        if (AppExecutors.c == null) {
            AppExecutors.c = new AppExecutors();
        }
        AppExecutors appExecutors = AppExecutors.c;
        Intrinsics.checkNotNullExpressionValue(appExecutors, "getInstance()");
        return appExecutors;
    }
}
