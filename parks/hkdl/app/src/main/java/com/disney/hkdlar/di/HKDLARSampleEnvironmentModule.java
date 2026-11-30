package com.disney.hkdlar.di;

import android.content.Context;
import ap.f;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule$SelectedEnvironment;", "environment", "<init>", "(Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule$SelectedEnvironment;)V", "Landroid/content/Context;", "context", "Lap/f;", "decryptionHandler", "Lcom/disney/wdpro/commons/settings/b;", "Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;", "provideSettings", "(Landroid/content/Context;Lap/f;)Lcom/disney/wdpro/commons/settings/b;", "appSettings", "provideEnvironmentModel", "(Lcom/disney/wdpro/commons/settings/b;)Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;", "Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "provideHKDLAREnvironment", "(Lcom/disney/hkdlar/di/HKDLAREnvironmentModel;)Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "retrofit", "Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "provideHKDLARAPI", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule$SelectedEnvironment;", "getEnvironment", "()Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule$SelectedEnvironment;", "SelectedEnvironment", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARSampleEnvironmentModule {
    private final SelectedEnvironment environment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/hkdlar/di/HKDLARSampleEnvironmentModule$SelectedEnvironment;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "latest", "stage", "production", "gusto_dev", "gusto_qa", "gusto_stage", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum SelectedEnvironment {
        latest,
        stage,
        production,
        gusto_dev,
        gusto_qa,
        gusto_stage;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SelectedEnvironment> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HKDLARSampleEnvironmentModule() {
        SelectedEnvironment selectedEnvironment = null;
        this(selectedEnvironment, 1, selectedEnvironment);
    }

    public final SelectedEnvironment getEnvironment() {
        return this.environment;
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
        secretConfigF.w(this.environment.name());
        String strB = decryptionHandler.b("ar_environments.bin");
        Intrinsics.checkNotNull(strB);
        return new b<>(context, secretConfigF, HKDLAREnvironmentModel.class, strB);
    }

    public HKDLARSampleEnvironmentModule(SelectedEnvironment selectedEnvironment) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "environment");
        this.environment = selectedEnvironment;
    }

    public /* synthetic */ HKDLARSampleEnvironmentModule(SelectedEnvironment selectedEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SelectedEnvironment.stage : selectedEnvironment);
    }
}
