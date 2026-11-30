package com.disney.wdpro.opp.dine.common.data.config;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderInformation;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO;", "Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderConfigurationRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/opp/dine/common/data/config/model/MobileOrderInformation;", "getMobileOrderConfiguration", "()Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "SelectAllDeserializer", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMobileOrderConfigDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMobileOrderConfigDAO.kt\ncom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO\n+ 2 CBMobileOrderConfigDAO.kt\ncom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO$SelectAllDeserializer$Companion\n*L\n1#1,70:1\n55#2:71\n*S KotlinDebug\n*F\n+ 1 CBMobileOrderConfigDAO.kt\ncom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO\n*L\n34#1:71\n*E\n"})
public final class CBMobileOrderConfigDAO implements MobileOrderConfigurationRepository {

    @NotNull
    private static final String DOC_ID = "mobile-order-config";

    @NotNull
    private final i channel;

    @NotNull
    private final w database;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0011\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0011B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO$SelectAllDeserializer;", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/Class;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", ServicesConstants.VALUE, "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/Class;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class SelectAllDeserializer<T> implements b0<T> {

        @NotNull
        private final Class<T> clazz;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/CBMobileOrderConfigDAO$SelectAllDeserializer$Companion;", "", "<init>", "()V", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "create$opp_dine_ui_release", "()Lcom/disney/wdpro/dash/couchbase/b0;", "create", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ <T> b0<T> create$opp_dine_ui_release() {
                Intrinsics.reifiedOperationMarker(4, "T");
                return new SelectAllDeserializer(Object.class);
            }

            private Companion() {
            }
        }

        public SelectAllDeserializer(@NotNull Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            this.clazz = cls;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003b  */
        @NotNull
        public List<T> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, ? extends Object> value) {
            List<T> listEmptyList;
            Collection<? extends Object> collectionValues;
            Object objFirst = (value == null || (collectionValues = value.values()) == null) ? null : CollectionsKt.first(collectionValues);
            Map map = objFirst instanceof Map ? (Map) objFirst : null;
            if (map != null) {
                if (objectMapper != null) {
                    objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    objectMapper.registerModule(new KotlinModule());
                    objectMapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
                    listEmptyList = CollectionsKt.listOf(objectMapper.convertValue(map, this.clazz));
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList != null) {
                    return listEmptyList;
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    public CBMobileOrderConfigDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository
    @NotNull
    public g<MobileOrderInformation> getMobileOrderConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, MobileOrderInformation.class, new SelectAllDeserializer(MobileOrderInformation.class), (Long) null, 8, (DefaultConstructorMarker) null);
    }
}
