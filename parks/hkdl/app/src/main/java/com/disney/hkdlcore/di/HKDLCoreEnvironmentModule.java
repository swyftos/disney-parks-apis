package com.disney.hkdlcore.di;

import android.content.Context;
import ap.f;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.settings.b;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "context", "Lap/f;", "decryptionHandler", "Lcom/disney/hkdlcore/di/CoreEnvironmentInstanceCreator;", "coreEnvironmentInstanceCreator", "Lcom/disney/wdpro/commons/settings/b;", "Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;", "provideSettings", "(Landroid/content/Context;Lap/f;Lcom/disney/hkdlcore/di/CoreEnvironmentInstanceCreator;)Lcom/disney/wdpro/commons/settings/b;", "appSettings", "provideEnvironmentModel", "(Lcom/disney/wdpro/commons/settings/b;)Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;", "environment", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "provideHKDLCoreEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "SelectedEnvironment", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCoreEnvironmentModule {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModule$SelectedEnvironment;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "latest", "stage", "production", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    public final HKDLCoreEnvironmentModel provideEnvironmentModel(b<HKDLCoreEnvironmentModel> appSettings) {
        Intrinsics.checkNotNullParameter(appSettings, "appSettings");
        return (HKDLCoreEnvironmentModel) appSettings.e();
    }

    @Singleton
    public final HKDLCoreEnvironmentProvider provideHKDLCoreEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final b<HKDLCoreEnvironmentModel> provideSettings(Context context, f decryptionHandler, CoreEnvironmentInstanceCreator coreEnvironmentInstanceCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Intrinsics.checkNotNullParameter(coreEnvironmentInstanceCreator, "coreEnvironmentInstanceCreator");
        SecretConfig secretConfigF = new SecretConfig(context, (String) null, 2, (DefaultConstructorMarker) null).f();
        String strB = decryptionHandler.b("core_environments.bin");
        Intrinsics.checkNotNull(strB);
        return new b<>(context, secretConfigF, HKDLCoreEnvironmentModel.class, coreEnvironmentInstanceCreator, strB);
    }
}
