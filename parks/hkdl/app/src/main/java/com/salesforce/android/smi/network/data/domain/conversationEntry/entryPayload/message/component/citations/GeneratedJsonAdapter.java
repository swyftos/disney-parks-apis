package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;", "citedReferenceAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;", "nullableCitedDetailsAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCitationJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CitationJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<Citation> {
    private final JsonAdapter<CitedReference> citedReferenceAdapter;
    private volatile Constructor<Citation> constructorRef;
    private final JsonAdapter<CitedDetails> nullableCitedDetailsAdapter;
    private final i.a options;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"citedReference", "citedDetails"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<CitedReference> jsonAdapterF = qVar.f(CitedReference.class, SetsKt.emptySet(), "citedReference");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.citedReferenceAdapter = jsonAdapterF;
        JsonAdapter<CitedDetails> jsonAdapterF2 = qVar.f(CitedDetails.class, SetsKt.emptySet(), "citedDetails");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.nullableCitedDetailsAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("GeneratedJsonAdapter(");
        sb.append("Citation");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public Citation m72fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        CitedReference citedReference = null;
        CitedDetails citedDetails = null;
        int i = -1;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                citedReference = (CitedReference) this.citedReferenceAdapter.fromJson(reader);
                if (citedReference == null) {
                    f fVarX = a.x("citedReference", "citedReference", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                citedDetails = (CitedDetails) this.nullableCitedDetailsAdapter.fromJson(reader);
                i = -3;
            }
        }
        reader.i();
        if (i == -3) {
            if (citedReference != null) {
                return new Citation(citedReference, citedDetails);
            }
            f fVarO = a.o("citedReference", "citedReference", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        Constructor<Citation> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = Citation.class.getDeclaredConstructor(CitedReference.class, CitedDetails.class, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (citedReference != null) {
            Citation citationNewInstance = declaredConstructor.newInstance(citedReference, citedDetails, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(citationNewInstance, "newInstance(...)");
            return citationNewInstance;
        }
        f fVarO2 = a.o("citedReference", "citedReference", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, Citation value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("citedReference");
        this.citedReferenceAdapter.toJson(writer, value_.getCitedReference());
        writer.B("citedDetails");
        this.nullableCitedDetailsAdapter.toJson(writer, value_.getCitedDetails());
        writer.q();
    }
}
