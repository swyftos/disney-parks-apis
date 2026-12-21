package co.ujet.android.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.IBinder;
import androidx.lifecycle.LifecycleService;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.api.ApiManager;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/UjetCommunicationService;", "Landroidx/lifecycle/LifecycleService;", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUjetCommunicationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetCommunicationService.kt\nco/ujet/android/service/UjetCommunicationService\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n13346#2,2:123\n13346#2,2:125\n*S KotlinDebug\n*F\n+ 1 UjetCommunicationService.kt\nco/ujet/android/service/UjetCommunicationService\n*L\n98#1:123,2\n110#1:125,2\n*E\n"})
public abstract class UjetCommunicationService extends LifecycleService {
    public ApiManager a;
    public UjetContext b;
    public LocalRepository c;
    public UploadRepository d;
    public Locale e;
    public final UjetCommunicationService$broadcastReceiver$1 f = new BroadcastReceiver() { // from class: co.ujet.android.service.UjetCommunicationService$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            if (Intrinsics.areEqual("co.ujet.broadcast.close_sdk", action)) {
                this.a.j();
            } else if (Intrinsics.areEqual("co.ujet.broadcast.end_communication", action)) {
                this.a.i();
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetCommunicationService ujetCommunicationService, String str) {
        Intrinsics.checkNotNullParameter(ujetCommunicationService, "this$0");
        LocaleUtil.a((Context) ujetCommunicationService, str);
    }

    public final ApiManager b() {
        ApiManager apiManager = this.a;
        if (apiManager != null) {
            return apiManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        return null;
    }

    public final LocalRepository e() {
        LocalRepository localRepository = this.c;
        if (localRepository != null) {
            return localRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("localRepository");
        return null;
    }

    public final UjetContext h() {
        UjetContext ujetContext = this.b;
        if (ujetContext != null) {
            return ujetContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ujetContext");
        return null;
    }

    public abstract void i();

    public abstract void j();

    public final IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return new UjetBinder(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        ApiManager apiManagerA = Injection.a(this);
        Intrinsics.checkNotNullParameter(apiManagerA, "<set-?>");
        this.a = apiManagerA;
        UjetContext ujetContextM = Injection.m(this);
        Intrinsics.checkNotNullParameter(ujetContextM, "<set-?>");
        this.b = ujetContextM;
        Intrinsics.checkNotNullParameter(this, "context");
        LocalRepository localRepository = LocalRepository.getInstance(this, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        Intrinsics.checkNotNullParameter(localRepository, "<set-?>");
        this.c = localRepository;
        UploadRepository uploadRepositoryP = Injection.p(this);
        Intrinsics.checkNotNullParameter(uploadRepositoryP, "<set-?>");
        this.d = uploadRepositoryP;
        Locale localeA = LocaleUtil.a(this);
        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(this)");
        this.e = localeA;
        Injection.i(this).a(new LanguageChooser.Callback() { // from class: co.ujet.android.service.UjetCommunicationService$$ExternalSyntheticLambda0
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                UjetCommunicationService.a(this.f$0, str);
            }
        });
        UjetInternal.INSTANCE.setCommunicationService(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("co.ujet.broadcast.close_sdk");
        intentFilter.addAction("co.ujet.broadcast.end_communication");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f, intentFilter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f);
        UploadRepository uploadRepository = this.d;
        Locale locale = null;
        if (uploadRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository = null;
        }
        uploadRepository.b();
        UjetInternal.INSTANCE.setCommunicationService(null);
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir != null && externalFilesDir.exists() && externalFilesDir.isDirectory() && (fileArrListFiles2 = externalFilesDir.listFiles()) != null) {
            for (File file : fileArrListFiles2) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (StringsKt.startsWith$default(name, "ujet_photo_", false, 2, (Object) null)) {
                    boolean zDelete = file.delete();
                    Object[] objArr = {file.getName()};
                    if (zDelete) {
                        Logger.b("%s was deleted", objArr);
                    } else {
                        Logger.b("File to delete %s", objArr);
                    }
                }
            }
        }
        File externalFilesDir2 = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (externalFilesDir2 != null && externalFilesDir2.exists() && externalFilesDir2.isDirectory() && (fileArrListFiles = externalFilesDir2.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name2 = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                if (StringsKt.startsWith$default(name2, "ujet_video_", false, 2, (Object) null)) {
                    boolean zDelete2 = file2.delete();
                    Object[] objArr2 = {file2.getName()};
                    if (zDelete2) {
                        Logger.b("%s was deleted", objArr2);
                    } else {
                        Logger.b("File to delete %s", objArr2);
                    }
                }
            }
        }
        Locale locale2 = this.e;
        if (locale2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originLocale");
        } else {
            locale = locale2;
        }
        LocaleUtil.a((Context) this, locale);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onUnbind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return super/*android.app.Service*/.onUnbind(intent);
    }
}
