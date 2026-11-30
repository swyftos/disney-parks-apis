package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Database;
import com.couchbase.lite.Query;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017RF\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dash/dao/q;", "T", "Lyn/g;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "metaId", "Ljava/lang/Class;", "clazz", "Lkotlin/Function2;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "Lcom/couchbase/lite/Query;", "query", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/dash/g;", "b", "()Lcom/disney/wdpro/dash/g;", "a", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Ljava/lang/Class;", "Lkotlin/jvm/functions/Function2;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class q<T> implements yn.g<T> {

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final String metaId;

    @Nullable
    private final Function2<com.disney.wdpro.dash.couchbase.w, String, Query> query;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull String str, @NotNull Class<T> cls, @Nullable Function2<? super com.disney.wdpro.dash.couchbase.w, ? super String, ? extends Query> function2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "metaId");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.database = wVar;
        this.metaId = str;
        this.clazz = cls;
        this.query = function2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getMetaId() {
        return this.metaId;
    }

    @Nullable
    public com.disney.wdpro.dash.g<T> b() {
        com.disney.wdpro.dash.g<T> document;
        try {
            if (!this.database.T()) {
                Database databaseH = this.database.H();
                Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
                if (com.disney.wdpro.dash.util.f.b(databaseH)) {
                    Function2<com.disney.wdpro.dash.couchbase.w, String, Query> function2 = this.query;
                    if (function2 != null) {
                        document = new com.disney.wdpro.dash.couchbase.g<>((Query) function2.invoke(this.database, this.metaId), this.clazz, null, null, 12, null);
                    } else {
                        document = this.database.getDocument(this.metaId, this.clazz, null);
                        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
                    }
                    this.database.I();
                    return document;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
