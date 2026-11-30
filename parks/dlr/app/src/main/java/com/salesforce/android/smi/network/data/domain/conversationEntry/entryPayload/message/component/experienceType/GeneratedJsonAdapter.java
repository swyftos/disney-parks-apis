package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse_ExperienceTypeChoicesResponseSelectionJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R,\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse_ExperienceTypeChoicesResponseSelectionJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeChoicesResponseSelection;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeChoicesResponseSelection;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeChoicesResponseSelection;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "", "", "", "listOfMapOfStringAnyAdapter", "Lcom/squareup/moshi/h;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection> {

    @NotNull
    private final h<List<Map<String, Object>>> listOfMapOfStringAnyAdapter;

    @NotNull
    private final m.a options;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"selectedValues"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<List<Map<String, Object>>> hVarF = vVar.f(z.j(List.class, new Type[]{z.j(Map.class, new Type[]{String.class, Object.class})}), SetsKt.emptySet(), "selectedValues");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.listOfMapOfStringAnyAdapter = hVarF;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(90);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection m320fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        List list = null;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0 && (list = (List) this.listOfMapOfStringAnyAdapter.fromJson(reader)) == null) {
                j jVarX = c.x("selectedValues", "selectedValues", reader);
                Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                throw jVarX;
            }
        }
        reader.u();
        if (list != null) {
            return new ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection(list);
        }
        j jVarO = c.o("selectedValues", "selectedValues", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
        throw jVarO;
    }

    public void toJson(@NotNull s writer, @Nullable ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("selectedValues");
        this.listOfMapOfStringAnyAdapter.toJson(writer, value_.getSelectedValues());
        writer.H();
    }
}
