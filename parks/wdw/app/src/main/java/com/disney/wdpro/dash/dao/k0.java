package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.From;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.disney.wdpro.facility.model.BusStopInformation;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0002\u0019\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dash/dao/k0;", "Loo/c0;", "", "appAbbreviation", "databaseName", "version", "Lcom/disney/wdpro/dash/couchbase/w$c;", "databaseBuilder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/w$c;)V", "", "g", "()V", "resortId", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/i;", "i", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/couchbase/i;", "Loo/c0$a;", "callback", "a", "(Ljava/lang/String;Loo/c0$a;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/BusStopInformation;", "b", "()Lcom/disney/wdpro/dash/g;", "close", "Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w$c;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/w$g;", "initListener", "Lcom/disney/wdpro/dash/couchbase/w$g;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k0 implements oo.c0 {

    @NotNull
    private static final String CLEAN_ID_MATCH = ";entityType=resort";

    @NotNull
    private static final SelectResult.As DESTINATIONS_PROPERTY;

    @NotNull
    private static final String DOCUMENT_SEPARATOR = ".";

    @NotNull
    private final String appAbbreviation;

    @Nullable
    private com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w.c databaseBuilder;

    @NotNull
    private final String databaseName;

    @Nullable
    private com.disney.wdpro.dash.couchbase.w.g initListener;

    @NotNull
    private final String version;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/dao/k0$a;", "", "", "appAbbreviation", "Lcom/disney/wdpro/dash/couchbase/w$c;", "databaseBuilder", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/w$c;)V", "Lcom/disney/wdpro/dash/dao/k0;", "a", "()Lcom/disney/wdpro/dash/dao/k0;", "Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w$c;", "dbName", "version", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        @NotNull
        private final String appAbbreviation;

        @NotNull
        private final com.disney.wdpro.dash.couchbase.w.c databaseBuilder;

        @NotNull
        private String dbName;

        @NotNull
        private String version;

        public a(@NotNull String str, @NotNull com.disney.wdpro.dash.couchbase.w.c cVar) {
            Intrinsics.checkNotNullParameter(str, "appAbbreviation");
            Intrinsics.checkNotNullParameter(cVar, "databaseBuilder");
            this.appAbbreviation = str;
            this.databaseBuilder = cVar;
            this.dbName = "arrivals";
            this.version = "1_0";
        }

        @NotNull
        public final k0 a() {
            return new k0(this.appAbbreviation, this.dbName, this.version, this.databaseBuilder, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/dash/dao/k0$c", "Lcom/disney/wdpro/dash/couchbase/i;", "", "getName", "()Ljava/lang/String;", "getCompleteName", "", "isMultiLanguage", "()Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements com.disney.wdpro.dash.couchbase.i {
        final /* synthetic */ String $resortId;

        c(String str) {
            this.$resortId = str;
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public String getCompleteName() {
            return CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{k0.this.appAbbreviation, k0.this.databaseName, this.$resortId, k0.this.version}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public String getName() {
            return CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{k0.this.appAbbreviation, k0.this.databaseName, this.$resortId}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public boolean isMultiLanguage() {
            return false;
        }
    }

    static {
        SelectResult.As asProperty = SelectResult.property("destinations");
        Intrinsics.checkNotNullExpressionValue(asProperty, "property(...)");
        DESTINATIONS_PROPERTY = asProperty;
    }

    public /* synthetic */ k0(String str, String str2, String str3, com.disney.wdpro.dash.couchbase.w.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, cVar);
    }

    private final void g() {
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        if (wVar != null) {
            com.disney.wdpro.dash.couchbase.w.g gVar = this.initListener;
            if (gVar != null) {
                wVar.i0(gVar);
            }
            wVar.m0();
        }
    }

    private final String h(String resortId) {
        return StringsKt.replace$default(resortId, CLEAN_ID_MATCH, "", false, 4, (Object) null);
    }

    private final com.disney.wdpro.dash.couchbase.i i(String resortId) {
        return new c(resortId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(oo.c0.a aVar, k0 k0Var, com.disney.wdpro.dash.couchbase.w.f fVar) {
        if (fVar != null) {
            if (com.disney.wdpro.dash.couchbase.w.f.READY == fVar || com.disney.wdpro.dash.couchbase.w.f.OFFLINE == fVar || com.disney.wdpro.dash.couchbase.w.f.STOPPED == fVar) {
                aVar.a();
                com.disney.wdpro.dash.couchbase.w wVar = k0Var.database;
                if (wVar != null) {
                    wVar.i0(k0Var.initListener);
                }
                k0Var.initListener = null;
            }
        }
    }

    public void a(@NotNull String resortId, @NotNull final oo.c0.a callback) {
        Intrinsics.checkNotNullParameter(resortId, "resortId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.disney.wdpro.dash.couchbase.i iVarI = i(resortId);
        g();
        this.database = this.databaseBuilder.B(CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{this.databaseName, h(resortId), this.version}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).z(CollectionsKt.listOf(iVarI)).y();
        com.disney.wdpro.dash.couchbase.w.g gVar = new com.disney.wdpro.dash.couchbase.w.g() { // from class: com.disney.wdpro.dash.dao.j0
            @Override // com.disney.wdpro.dash.couchbase.w.g
            public final void a(com.disney.wdpro.dash.couchbase.w.f fVar) {
                k0.j(callback, this, fVar);
            }
        };
        this.initListener = gVar;
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        if (wVar != null) {
            wVar.w(gVar);
            wVar.l0();
        }
    }

    @NotNull
    public com.disney.wdpro.dash.g<BusStopInformation> b() {
        Database databaseH;
        Collection defaultCollection;
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        if (wVar == null || (databaseH = wVar.H()) == null || (defaultCollection = databaseH.getDefaultCollection()) == null) {
            return new com.disney.wdpro.dash.h();
        }
        From from = QueryBuilder.select(new SelectResult[]{SelectResult.property("id"), DESTINATIONS_PROPERTY}).from(DataSource.collection(defaultCollection));
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        return new com.disney.wdpro.dash.couchbase.g(from, BusStopInformation.class, null, null, 12, null);
    }

    public void close() {
        g();
    }

    private k0(String str, String str2, String str3, com.disney.wdpro.dash.couchbase.w.c cVar) {
        this.appAbbreviation = str;
        this.databaseName = str2;
        this.version = str3;
        this.databaseBuilder = cVar;
    }
}
