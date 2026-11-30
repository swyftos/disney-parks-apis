package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.error;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.error.ErrorDetailsJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetailsJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "listOfStringAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<ErrorDetails> {
    private final JsonAdapter<List<String>> listOfStringAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"errorCode", "errorMessages"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "errorCode");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<List<String>> jsonAdapterF2 = qVar.f(s.j(List.class, new Type[]{String.class}), SetsKt.emptySet(), "errorMessages");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.listOfStringAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(34);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ErrorDetails");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ErrorDetails m76fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        String str = null;
        List list = null;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    f fVarX = a.x("errorCode", "errorCode", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1 && (list = (List) this.listOfStringAdapter.fromJson(reader)) == null) {
                f fVarX2 = a.x("errorMessages", "errorMessages", reader);
                Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                throw fVarX2;
            }
        }
        reader.i();
        if (str == null) {
            f fVarO = a.o("errorCode", "errorCode", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        if (list != null) {
            return new ErrorDetails(str, list);
        }
        f fVarO2 = a.o("errorMessages", "errorMessages", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, ErrorDetails value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("errorCode");
        this.stringAdapter.toJson(writer, value_.getErrorCode());
        writer.B("errorMessages");
        this.listOfStringAdapter.toJson(writer, value_.getErrorMessages());
        writer.q();
    }
}
