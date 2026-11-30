package com.disney.hkdlar.di.interfaces;

import android.content.Context;
import ap.f;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.di.HKDLAREnvironmentModel;
import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.settings.b;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironmentModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "context", "Lap/f;", "decryptionHandler", "Lcom/disney/wdpro/commons/settings/b;", "Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;", "provideSettings", "(Landroid/content/Context;Lap/f;)Lcom/disney/wdpro/commons/settings/b;", "appSettings", "provideEnvironmentModel", "(Lcom/disney/wdpro/commons/settings/b;)Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;", "environment", "Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "provideHKDLAREnvironment", "(Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;)Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "retrofit", "Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "provideHKDLARAPI", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "SelectedEnvironment", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLAREnvironmentModule {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironmentModule$SelectedEnvironment;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "latest", "stage", "production", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum SelectedEnvironment {
        latest,
        stage,
        production;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SelectedEnvironment> getEntries() {
            return $ENTRIES;
        }
    }

    @Singleton
    public final HKDLAREnvironmentModel provideEnvironmentModel(b<HKDLAREnvironmentModel> appSettings) {
        Intrinsics.checkNotNullParameter(appSettings, "appSettings");
        return (HKDLAREnvironmentModel) appSettings.e();
    }

    @Singleton
    public final HKDLARHttpAPI provideHKDLARAPI(HKDLRetrofitManager retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = HKDLRetrofitManager.uds$default(retrofit, null, 1, null).create(HKDLARHttpAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (HKDLARHttpAPI) objCreate;
    }

    @Singleton
    public final HKDLAREnvironment provideHKDLAREnvironment(HKDLAREnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final b<HKDLAREnvironmentModel> provideSettings(Context context, f decryptionHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        SecretConfig secretConfigF = new SecretConfig(context, (String) null, 2, (DefaultConstructorMarker) null).f();
        String strB = decryptionHandler.b("ar_environments.bin");
        Intrinsics.checkNotNull(strB);
        return new b<>(context, secretConfigF, HKDLAREnvironmentModel.class, strB);
    }
}
