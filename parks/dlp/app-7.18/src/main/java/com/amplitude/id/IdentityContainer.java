package com.amplitude.id;

import com.amplitude.android.migration.DatabaseConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/amplitude/id/IdentityContainer;", "", "configuration", "Lcom/amplitude/id/IdentityConfiguration;", "(Lcom/amplitude/id/IdentityConfiguration;)V", "getConfiguration", "()Lcom/amplitude/id/IdentityConfiguration;", "identityManager", "Lcom/amplitude/id/IdentityManager;", "getIdentityManager", "()Lcom/amplitude/id/IdentityManager;", "Companion", DatabaseConstants.ID_FIELD}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentityContainer {
    private final IdentityConfiguration configuration;
    private final IdentityManager identityManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Object instancesLock = new Object();
    private static final Map instances = new LinkedHashMap();

    public /* synthetic */ IdentityContainer(IdentityConfiguration identityConfiguration, DefaultConstructorMarker defaultConstructorMarker) {
        this(identityConfiguration);
    }

    @JvmStatic
    public static final void clearInstanceCache() {
        INSTANCE.clearInstanceCache();
    }

    @JvmStatic
    @NotNull
    public static final IdentityContainer getInstance(@NotNull IdentityConfiguration identityConfiguration) {
        return INSTANCE.getInstance(identityConfiguration);
    }

    private IdentityContainer(IdentityConfiguration identityConfiguration) {
        this.configuration = identityConfiguration;
        this.identityManager = new IdentityManagerImpl(identityConfiguration.getIdentityStorageProvider().getIdentityStorage(identityConfiguration));
    }

    @NotNull
    public final IdentityConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final IdentityManager getIdentityManager() {
        return this.identityManager;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amplitude/id/IdentityContainer$Companion;", "", "()V", "instances", "", "", "Lcom/amplitude/id/IdentityContainer;", "instancesLock", "clearInstanceCache", "", "getInstance", "configuration", "Lcom/amplitude/id/IdentityConfiguration;", DatabaseConstants.ID_FIELD}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityContainer.kt\ncom/amplitude/id/IdentityContainer$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,37:1\n361#2,7:38\n*S KotlinDebug\n*F\n+ 1 IdentityContainer.kt\ncom/amplitude/id/IdentityContainer$Companion\n*L\n20#1:38,7\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final IdentityContainer getInstance(@NotNull IdentityConfiguration configuration) {
            IdentityContainer identityContainer;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            synchronized (IdentityContainer.instancesLock) {
                try {
                    Map map = IdentityContainer.instances;
                    String instanceName = configuration.getInstanceName();
                    Object identityContainer2 = map.get(instanceName);
                    if (identityContainer2 == null) {
                        identityContainer2 = new IdentityContainer(configuration, null);
                        map.put(instanceName, identityContainer2);
                    }
                    identityContainer = (IdentityContainer) identityContainer2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return identityContainer;
        }

        @JvmStatic
        public final void clearInstanceCache() {
            IdentityContainer.instances.clear();
        }
    }
}
