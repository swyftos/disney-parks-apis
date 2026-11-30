package com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.base.BaseCouchDataSource;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.base.SelectAllDeserializer;
import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/OlciCopiesDataSource;", "Lcom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "getCopiesConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciCopiesDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciCopiesDataSource.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/OlciCopiesDataSource\n+ 2 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource\n+ 3 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/SelectAllDeserializer$Companion\n*L\n1#1,20:1\n15#2,8:21\n37#3:29\n*S KotlinDebug\n*F\n+ 1 OlciCopiesDataSource.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/OlciCopiesDataSource\n*L\n15#1:21,8\n15#1:29\n*E\n"})
public final class OlciCopiesDataSource extends BaseCouchDataSource implements OlciCopiesConfigurationRepository {

    @NotNull
    private static final String DOC_ID = "olci-strings";
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlciCopiesDataSource(@NotNull w wVar, @NotNull i iVar) {
        super(wVar, iVar);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository
    @Nullable
    public Object getCopiesConfiguration(@NotNull Continuation<? super CheckInStaticCopies> continuation) {
        g document = getDatabase().getDocument(getDatabase().getDocumentMetaId(DOC_ID, getChannel()), CheckInStaticCopies.class, new SelectAllDeserializer(CheckInStaticCopies.class));
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (CheckInStaticCopies) CollectionsKt.firstOrNull(document);
    }
}
