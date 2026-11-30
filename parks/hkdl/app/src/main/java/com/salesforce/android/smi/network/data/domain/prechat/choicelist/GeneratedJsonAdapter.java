package com.salesforce.android.smi.network.data.domain.prechat.choicelist;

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

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfigurationJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "listOfChoiceListAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValueDependency;", "listOfChoiceListValueDependencyAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<ChoiceListConfiguration> {
    private final JsonAdapter<List<ChoiceList>> listOfChoiceListAdapter;
    private final JsonAdapter<List<ChoiceListValueDependency>> listOfChoiceListValueDependencyAdapter;
    private final i.a options;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"choiceList", "choiceListValueDependencies"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<List<ChoiceList>> jsonAdapterF = qVar.f(s.j(List.class, new Type[]{ChoiceList.class}), SetsKt.emptySet(), "choiceList");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.listOfChoiceListAdapter = jsonAdapterF;
        JsonAdapter<List<ChoiceListValueDependency>> jsonAdapterF2 = qVar.f(s.j(List.class, new Type[]{ChoiceListValueDependency.class}), SetsKt.emptySet(), "choiceListValueDependencies");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.listOfChoiceListValueDependencyAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(45);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ChoiceListConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ChoiceListConfiguration m109fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        List list = null;
        List list2 = null;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                list = (List) this.listOfChoiceListAdapter.fromJson(reader);
                if (list == null) {
                    f fVarX = a.x("choiceList", "choiceList", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1 && (list2 = (List) this.listOfChoiceListValueDependencyAdapter.fromJson(reader)) == null) {
                f fVarX2 = a.x("choiceListValueDependencies", "choiceListValueDependencies", reader);
                Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                throw fVarX2;
            }
        }
        reader.i();
        if (list == null) {
            f fVarO = a.o("choiceList", "choiceList", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        if (list2 != null) {
            return new ChoiceListConfiguration(list, list2);
        }
        f fVarO2 = a.o("choiceListValueDependencies", "choiceListValueDependencies", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, ChoiceListConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("choiceList");
        this.listOfChoiceListAdapter.toJson(writer, value_.getChoiceList());
        writer.B("choiceListValueDependencies");
        this.listOfChoiceListValueDependencyAdapter.toJson(writer, value_.getChoiceListValueDependencies());
        writer.q();
    }
}
