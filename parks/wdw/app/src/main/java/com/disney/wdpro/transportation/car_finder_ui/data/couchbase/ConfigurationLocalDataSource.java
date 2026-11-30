package com.disney.wdpro.transportation.car_finder_ui.data.couchbase;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.base.BaseCouchDataSource;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ConfigurationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationLocalDataSource;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/base/BaseCouchDataSource;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel;", "getConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nConfigurationLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigurationLocalDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationLocalDataSource\n+ 2 BaseCouchDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/base/BaseCouchDataSource\n*L\n1#1,22:1\n12#2,8:23\n*S KotlinDebug\n*F\n+ 1 ConfigurationLocalDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationLocalDataSource\n*L\n15#1:23,8\n*E\n"})
public final class ConfigurationLocalDataSource extends BaseCouchDataSource implements ConfigurationRepository {

    @NotNull
    private static final String DOC_ID = "transportation-config";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationLocalDataSource(@NotNull w wVar, @NotNull i iVar) {
        super(wVar, iVar);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository
    @Nullable
    public Object getConfiguration(@NotNull Continuation<? super ConfigurationModel> continuation) {
        g document = getDatabase().getDocument(getDatabase().getDocumentMetaId(DOC_ID, getChannel()), ConfigurationModel.class, (b0) null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (ConfigurationModel) CollectionsKt.firstOrNull(document);
    }
}
