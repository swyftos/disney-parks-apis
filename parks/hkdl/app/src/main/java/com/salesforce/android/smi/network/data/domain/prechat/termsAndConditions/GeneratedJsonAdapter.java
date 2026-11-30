package com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditionsJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditionsJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "", "booleanAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableBooleanAdapter", "nullableStringAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<TermsAndConditions> {
    private final JsonAdapter<Boolean> booleanAdapter;
    private final JsonAdapter<Boolean> nullableBooleanAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final i.a options;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"isTermsAndConditionsEnabled", "isTermsAndConditionsRequired", "label", "isChecked"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<Boolean> jsonAdapterF = qVar.f(Boolean.TYPE, SetsKt.emptySet(), "isTermsAndConditionsEnabled");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.booleanAdapter = jsonAdapterF;
        JsonAdapter<Boolean> jsonAdapterF2 = qVar.f(Boolean.class, SetsKt.emptySet(), "isTermsAndConditionsRequired");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.nullableBooleanAdapter = jsonAdapterF2;
        JsonAdapter<String> jsonAdapterF3 = qVar.f(String.class, SetsKt.emptySet(), "label");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterF3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("GeneratedJsonAdapter(");
        sb.append("TermsAndConditions");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public TermsAndConditions m113fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        Boolean bool3 = null;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                bool = (Boolean) this.booleanAdapter.fromJson(reader);
                if (bool == null) {
                    f fVarX = a.x("isTermsAndConditionsEnabled", "isTermsAndConditionsEnabled", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                bool2 = (Boolean) this.nullableBooleanAdapter.fromJson(reader);
            } else if (iX == 2) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
            } else if (iX == 3 && (bool3 = (Boolean) this.booleanAdapter.fromJson(reader)) == null) {
                f fVarX2 = a.x("isChecked", "isChecked", reader);
                Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                throw fVarX2;
            }
        }
        reader.i();
        if (bool != null) {
            TermsAndConditions termsAndConditions = new TermsAndConditions(bool.booleanValue(), bool2, str);
            termsAndConditions.setChecked(bool3 != null ? bool3.booleanValue() : termsAndConditions.isChecked());
            return termsAndConditions;
        }
        f fVarO = a.o("isTermsAndConditionsEnabled", "isTermsAndConditionsEnabled", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
        throw fVarO;
    }

    public void toJson(o writer, TermsAndConditions value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("isTermsAndConditionsEnabled");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isTermsAndConditionsEnabled()));
        writer.B("isTermsAndConditionsRequired");
        this.nullableBooleanAdapter.toJson(writer, value_.isTermsAndConditionsRequired());
        writer.B("label");
        this.nullableStringAdapter.toJson(writer, value_.getLabel());
        writer.B("isChecked");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isChecked()));
        writer.q();
    }
}
