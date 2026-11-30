package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.base.BaseCouchDataSource;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.base.SelectAllDeserializer;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeConfigurationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingDataSource;", "Lcom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeConfigurationModel;", "getConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodingDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodingDataSource.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingDataSource\n+ 2 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource\n+ 3 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/SelectAllDeserializer$Companion\n*L\n1#1,23:1\n15#2,8:24\n37#3:32\n*S KotlinDebug\n*F\n+ 1 SelfEncodingDataSource.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingDataSource\n*L\n16#1:24,8\n16#1:32\n*E\n"})
public final class SelfEncodingDataSource extends BaseCouchDataSource implements SelfEncodingConfigurationRepository {

    @NotNull
    private static final String DOC_ID = "self-encode-config";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfEncodingDataSource(@NotNull w wVar, @NotNull i iVar) {
        super(wVar, iVar);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository
    @Nullable
    public Object getConfiguration(@NotNull Continuation<? super SelfEncodeConfigurationModel> continuation) {
        g document = getDatabase().getDocument(getDatabase().getDocumentMetaId(DOC_ID, getChannel()), SelfEncodeConfigurationModel.class, new SelectAllDeserializer(SelfEncodeConfigurationModel.class));
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (SelfEncodeConfigurationModel) CollectionsKt.firstOrNull(document);
    }
}
