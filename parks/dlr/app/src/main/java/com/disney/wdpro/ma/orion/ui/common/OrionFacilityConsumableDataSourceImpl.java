package com.disney.wdpro.ma.orion.ui.common;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSourceImpl;", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)V", "consume", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "put", "", ServicesConstants.VALUE, "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFacilityConsumableDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFacilityConsumableDataSource.kt\ncom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSourceImpl\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,51:1\n41#2,12:52\n*S KotlinDebug\n*F\n+ 1 OrionFacilityConsumableDataSource.kt\ncom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSourceImpl\n*L\n38#1:52,12\n*E\n"})
public final class OrionFacilityConsumableDataSourceImpl implements OrionFacilityConsumableDataSource {

    @NotNull
    private static final String KEY = "FACILITY_CONSUMABLE_KEY";

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public OrionFacilityConsumableDataSourceImpl(@OrionPreferences @NotNull SharedPreferences sharedPreferences, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource
    @Nullable
    public synchronized OrionFacilityInfo consume() {
        OrionFacilityInfo orionFacilityInfo;
        try {
            String strConsume = OrionFacilityConsumableDataSourceKt.consume(this.sharedPreferences, KEY);
            if (strConsume != null) {
                Gson gson = this.gson;
                orionFacilityInfo = (OrionFacilityInfo) (gson == null ? gson.fromJson(strConsume, OrionFacilityInfo.class) : GsonInstrumentation.fromJson(gson, strConsume, OrionFacilityInfo.class));
            } else {
                orionFacilityInfo = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return orionFacilityInfo;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource
    public synchronized void put(@NotNull OrionFacilityInfo value) {
        try {
            Intrinsics.checkNotNullParameter(value, ServicesConstants.VALUE);
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            Gson gson = this.gson;
            editorEdit.putString(KEY, gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value));
            editorEdit.apply();
        } catch (Throwable th) {
            throw th;
        }
    }
}
