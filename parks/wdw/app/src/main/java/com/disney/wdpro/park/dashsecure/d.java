package com.disney.wdpro.park.dashsecure;

import com.couchbase.lite.Collection;
import com.couchbase.lite.ConcurrencyControl;
import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.MutableDocument;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/park/dashsecure/d;", "T", "Lcom/disney/wdpro/dash/dao/i;", "", d40.a.DOC_ID_KEY, "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/i;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dash/util/d;)V", "", "", "value", "", "h", "(Ljava/util/Map;)Z", "g", "()Z", "map", "Lcom/couchbase/lite/MutableDocument;", "f", "(Ljava/util/Map;)Lcom/couchbase/lite/MutableDocument;", "Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/i;", "Ljava/lang/Class;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/dash/dash_secure/e;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDashSecurePrivateWritableDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDashSecurePrivateWritableDao.kt\ncom/disney/wdpro/park/dashsecure/CBDashSecurePrivateWritableDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1869#2,2:105\n*S KotlinDebug\n*F\n+ 1 CBDashSecurePrivateWritableDao.kt\ncom/disney/wdpro/park/dashsecure/CBDashSecurePrivateWritableDao\n*L\n56#1:105,2\n*E\n"})
public final class d<T> extends i<T> {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.e dashSecureConfig;

    @NotNull
    private final m dbManager;

    @NotNull
    private final String docId;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\u0001¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/dashsecure/d$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "", "", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends TypeReference<Map<String, ? extends Object>> {
        a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull Class<T> cls, @NotNull m mVar, @NotNull com.disney.wdpro.dash.dash_secure.e eVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.dash.util.d dVar) {
        super(str, iVar, cls, mVar, eVar, (Function2) null, dVar);
        Intrinsics.checkNotNullParameter(str, d40.a.DOC_ID_KEY);
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(eVar, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        this.docId = str;
        this.channel = iVar;
        this.clazz = cls;
        this.dbManager = mVar;
        this.dashSecureConfig = eVar;
        this.authenticationManager = authenticationManager;
    }

    @Nullable
    public final MutableDocument f(@NotNull Map<String, ? extends Object> map) {
        Database databaseH;
        Intrinsics.checkNotNullParameter(map, "map");
        w wVarB = b();
        if (wVarB == null || (databaseH = wVarB.H()) == null) {
            new IllegalStateException("no database");
            return null;
        }
        if (databaseH.getDocument(a()) != null) {
            new IllegalStateException("document exists");
            return null;
        }
        MutableDocument mutableDocument = new MutableDocument(a(), map);
        try {
            Collection defaultCollection = databaseH.getDefaultCollection();
            if (defaultCollection != null && defaultCollection.save(mutableDocument, ConcurrencyControl.LAST_WRITE_WINS)) {
                mutableDocument.toString();
                return mutableDocument;
            }
            throw new IllegalStateException("DASH-SECURE: createDocument: save document failed: " + a());
        } catch (Exception unused) {
            a();
            return null;
        }
    }

    public final boolean g() {
        Database databaseH;
        w wVarB = b();
        return ((wVarB == null || (databaseH = wVarB.H()) == null) ? null : databaseH.getDocument(a())) != null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public final boolean h(@NotNull Map<String, ? extends Object> value) {
        MutableDocument mutable;
        Intrinsics.checkNotNullParameter(value, "value");
        w wVarB = b();
        Database databaseH = wVarB != null ? wVarB.H() : null;
        ObjectMapper objectMapper = new ObjectMapper();
        String strA = a();
        if (databaseH != null) {
            try {
                Document document = databaseH.getDocument(strA);
                if (document != null) {
                    mutable = document.toMutable();
                } else {
                    mutable = null;
                }
            } catch (Exception unused) {
                this.dashSecureConfig.b();
                return false;
            }
        } else {
            mutable = null;
        }
        if (mutable != null) {
            Object objConvertValue = objectMapper.convertValue(value, new a());
            Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
            Map map = (Map) objConvertValue;
            for (String str : map.keySet()) {
                mutable.setValue(str, map.get(str));
            }
            Collection defaultCollection = databaseH.getDefaultCollection();
            Boolean boolValueOf = defaultCollection != null ? Boolean.valueOf(defaultCollection.save(mutable, ConcurrencyControl.LAST_WRITE_WINS)) : null;
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        throw new b("No document found: " + strA);
    }
}
