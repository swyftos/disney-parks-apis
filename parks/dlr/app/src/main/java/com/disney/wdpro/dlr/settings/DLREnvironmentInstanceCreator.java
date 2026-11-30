package com.disney.wdpro.dlr.settings;

import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/settings/DLREnvironmentInstanceCreator;", "Lcom/google/gson/InstanceCreator;", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/commons/i18n/a;)V", "Ljava/lang/reflect/Type;", "type", "createInstance", "(Ljava/lang/reflect/Type;)Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DLREnvironmentInstanceCreator implements InstanceCreator<DLREnvironment> {

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @Inject
    public DLREnvironmentInstanceCreator(@NotNull com.disney.wdpro.commons.i18n.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.disneyLocale = aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: createInstance, reason: merged with bridge method [inline-methods] */
    public DLREnvironment m260createInstance(@Nullable Type type) {
        return new DLREnvironment(this.disneyLocale);
    }
}
