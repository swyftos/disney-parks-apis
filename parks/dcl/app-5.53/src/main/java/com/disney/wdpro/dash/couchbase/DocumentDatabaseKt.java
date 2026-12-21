package com.disney.wdpro.dash.couchbase;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dash.ResultList;
import com.disney.wdpro.dash.util.CBUtilsKt;
import com.disney.wdpro.dash.util.CollectionExtKt;
import com.disney.wdpro.dash.util.SelectAllDeserializer;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DocumentDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lcom/disney/wdpro/dash/couchbase/Database;", "", FeatureFlag.ID, "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;", "deserializer", "Lcom/disney/wdpro/dash/Result;", "getDocumentKt", "(Lcom/disney/wdpro/dash/couchbase/Database;Ljava/lang/String;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;)Lcom/disney/wdpro/dash/Result;", "dash-android_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDocumentDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n34#1,4:74\n1#2:78\n*S KotlinDebug\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n44#1:74,4\n*E\n"})
public final class DocumentDatabaseKt {
    public static final <T> Result<T> getDocumentKt(Database database, String str, Class<T> cls, DocumentDeserializer<T> documentDeserializer) {
        Object objM1381constructorimpl;
        Intrinsics.checkNotNullParameter(database, "<this>");
        Intrinsics.checkNotNullParameter(str, FeatureFlag.ID);
        Intrinsics.checkNotNullParameter(cls, "clazz");
        com.couchbase.lite.Database database2 = database.getDatabase();
        if (database2 == null) {
            ResultList resultList = new ResultList();
            resultList.setSuccess(false);
            return resultList;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            Collection safeCollection = CollectionExtKt.getSafeCollection(database2);
            if (CBUtilsKt.isOpenForOperations(database2) && safeCollection != null) {
                Where where = QueryBuilder.select(SelectResult.all()).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(str)));
                Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.all(…o(Expression.string(id)))");
                if (documentDeserializer == null) {
                    documentDeserializer = new SelectAllDeserializer<>(cls);
                }
                objM1381constructorimpl = kotlin.Result.m1381constructorimpl(new CBResultList(where, null, documentDeserializer, null));
                Throwable thM1384exceptionOrNullimpl = kotlin.Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
                if (thM1384exceptionOrNullimpl != null) {
                    DLog.e(1, thM1384exceptionOrNullimpl, "DASH - Error trying to getDocument, DB is corrupted", new Object[0]);
                    new ResultList().setSuccess(false);
                }
                ResultList resultList2 = new ResultList();
                resultList2.setSuccess(false);
                if (kotlin.Result.m1387isFailureimpl(objM1381constructorimpl)) {
                    objM1381constructorimpl = resultList2;
                }
                return (Result) objM1381constructorimpl;
            }
            ResultList resultList3 = new ResultList();
            resultList3.setSuccess(false);
            return resultList3;
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM1381constructorimpl = kotlin.Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }
}
