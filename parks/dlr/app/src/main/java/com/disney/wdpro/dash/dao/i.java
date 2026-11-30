package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Query;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002By\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012:\b\u0002\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010(RF\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dash/dao/i;", "T", "Lyn/g;", "", "docId", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lkotlin/Function2;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "database", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/i;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/dash/util/d;)V", "Lcom/disney/wdpro/dash/g;", "c", "()Lcom/disney/wdpro/dash/g;", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "a", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/i;", "Ljava/lang/Class;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/dash/dash_secure/e;", "Lkotlin/jvm/functions/Function2;", "Lcom/disney/wdpro/dash/util/d;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class i<T> implements yn.g<T> {

    @NotNull
    private final com.disney.wdpro.dash.util.d cbAuthStorage;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final DashSecureConfig dashSecureConfig;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.m dbManager;

    @NotNull
    private final String docId;

    @Nullable
    private final Function2<com.disney.wdpro.dash.couchbase.w, String, Query> query;

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull String str, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull Class<T> cls, @NotNull com.disney.wdpro.dash.couchbase.m mVar, @NotNull DashSecureConfig dashSecureConfig, @Nullable Function2<? super com.disney.wdpro.dash.couchbase.w, ? super String, ? extends Query> function2, @NotNull com.disney.wdpro.dash.util.d dVar) {
        Intrinsics.checkNotNullParameter(str, "docId");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        this.docId = str;
        this.channel = iVar;
        this.clazz = cls;
        this.dbManager = mVar;
        this.dashSecureConfig = dashSecureConfig;
        this.query = function2;
        this.cbAuthStorage = dVar;
    }

    @NotNull
    public String a() {
        return e(this.docId);
    }

    @Nullable
    public final com.disney.wdpro.dash.couchbase.w b() {
        return this.dbManager.e(this.dashSecureConfig.getDatabaseName());
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> c() {
        return d(this.docId);
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> d(@NotNull String docId) {
        com.disney.wdpro.dash.g<T> document;
        Intrinsics.checkNotNullParameter(docId, "docId");
        com.disney.wdpro.dash.couchbase.w wVarB = b();
        if (!this.cbAuthStorage.b().get()) {
            return null;
        }
        if (wVarB == null) {
            Objects.toString(wVarB);
            return null;
        }
        String strE = e(docId);
        Function2<com.disney.wdpro.dash.couchbase.w, String, Query> function2 = this.query;
        if (function2 != null) {
            document = new com.disney.wdpro.dash.couchbase.g<>((Query) function2.invoke(wVarB, strE), this.clazz, null, null, 12, null);
        } else {
            document = wVarB.getDocument(strE, this.clazz, null);
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        }
        wVarB.I();
        return document;
    }

    @NotNull
    public String e(@NotNull String docId) {
        Intrinsics.checkNotNullParameter(docId, "docId");
        com.disney.wdpro.dash.couchbase.w wVarB = b();
        String strA = this.cbAuthStorage.a();
        if (wVarB != null && strA != null) {
            String strL = wVarB.L(strA, docId, this.channel);
            Intrinsics.checkNotNull(strL);
            return strL;
        }
        String str = "DASH-SECURE: CBDashSecurePrivateDao: DocumentMetaId error: database: " + wVarB + ", swId: " + strA;
        new Throwable(str);
        return str;
    }
}
