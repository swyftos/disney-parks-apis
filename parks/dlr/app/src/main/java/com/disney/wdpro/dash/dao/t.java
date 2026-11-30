package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.LinkToAccountModule;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dash/dao/t;", "Lyn/i;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "d", "()Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Config;", "getConfiguration", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$Config;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "b", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$StylesConfig;", "a", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$StylesConfig;", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "c", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBExperienceDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBExperienceDAO.kt\ncom/disney/wdpro/dash/dao/CBExperienceDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,96:1\n1#2:97\n23#3:98\n*S KotlinDebug\n*F\n+ 1 CBExperienceDAO.kt\ncom/disney/wdpro/dash/dao/CBExperienceDAO\n*L\n93#1:98\n*E\n"})
public final class t implements yn.i {

    @NotNull
    public static final String CONFIG_PROPERTY = "config";

    @NotNull
    public static final String CTAS_PROPERTY = "ctas";

    @NotNull
    public static final String DOC_ID = "experience-config";

    @NotNull
    public static final String LINK_TO_ACCOUNT_ID = "linktoaccount";

    @NotNull
    public static final String STRING_PROPERTY = "strings";

    @NotNull
    public static final String STYLES_PROPERTY = "styles";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    public t(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Nullable
    public ExperienceInfo.StylesConfig a() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new ExperienceInfo.StylesConfig();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(STYLES_PROPERTY)}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ExperienceInfo experienceInfo = (ExperienceInfo) CollectionsKt.lastOrNull(new com.disney.wdpro.dash.couchbase.g(where, ExperienceInfo.class, null, null, 12, null));
        if (experienceInfo != null) {
            return experienceInfo.getStylesSection();
        }
        return null;
    }

    @Nullable
    public ExperienceInfo.Ctas b() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new ExperienceInfo.Ctas();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(CTAS_PROPERTY)}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ExperienceInfo experienceInfo = (ExperienceInfo) CollectionsKt.lastOrNull(new com.disney.wdpro.dash.couchbase.g(where, ExperienceInfo.class, null, null, 12, null));
        if (experienceInfo != null) {
            return experienceInfo.getCtasSection();
        }
        return null;
    }

    @NotNull
    public com.disney.wdpro.dash.g<LinkToAccountModule> c() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(LINK_TO_ACCOUNT_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, LinkToAccountModule.class, new com.disney.wdpro.dash.util.j(LinkToAccountModule.class), null, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public com.disney.wdpro.dash.g<ExperienceInfo> d() {
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        if (wVar.T()) {
            wVar = null;
        } else {
            Database databaseH = wVar.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            if (!com.disney.wdpro.dash.util.f.b(databaseH)) {
                wVar = null;
            }
        }
        if (wVar != null) {
            Database databaseH2 = wVar.H();
            Intrinsics.checkNotNullExpressionValue(databaseH2, "getDatabase(...)");
            Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH2);
            if (collectionA != null) {
                Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(STRING_PROPERTY), SelectResult.property(CONFIG_PROPERTY), SelectResult.property(CTAS_PROPERTY), SelectResult.property(STYLES_PROPERTY)}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(wVar.getDocumentMetaId(DOC_ID, this.channel))));
                Intrinsics.checkNotNullExpressionValue(where, "where(...)");
                return new com.disney.wdpro.dash.couchbase.g(where, ExperienceInfo.class, null, null, 12, null);
            }
        }
        return null;
    }

    @Nullable
    public ExperienceInfo.Config getConfiguration() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new ExperienceInfo.Config();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(CONFIG_PROPERTY)}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ExperienceInfo experienceInfo = (ExperienceInfo) CollectionsKt.lastOrNull(new com.disney.wdpro.dash.couchbase.g(where, ExperienceInfo.class, null, null, 12, null));
        if (experienceInfo != null) {
            return experienceInfo.getConfigSection();
        }
        return null;
    }
}
