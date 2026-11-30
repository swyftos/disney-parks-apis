package com.salesforce.android.smi.network.data.domain.prechat.choicelist;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfigurationJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "listOfChoiceListAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValueDependency;", "listOfChoiceListValueDependencyAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<ChoiceListConfiguration> {

    @NotNull
    private final h<List<ChoiceList>> listOfChoiceListAdapter;

    @NotNull
    private final h<List<ChoiceListValueDependency>> listOfChoiceListValueDependencyAdapter;

    @NotNull
    private final m.a options;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"choiceList", "choiceListValueDependencies"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<List<ChoiceList>> hVarF = vVar.f(z.j(List.class, new Type[]{ChoiceList.class}), SetsKt.emptySet(), "choiceList");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.listOfChoiceListAdapter = hVarF;
        h<List<ChoiceListValueDependency>> hVarF2 = vVar.f(z.j(List.class, new Type[]{ChoiceListValueDependency.class}), SetsKt.emptySet(), "choiceListValueDependencies");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.listOfChoiceListValueDependencyAdapter = hVarF2;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(45);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ChoiceListConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ChoiceListConfiguration m352fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        List list = null;
        List list2 = null;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                list = (List) this.listOfChoiceListAdapter.fromJson(reader);
                if (list == null) {
                    j jVarX = c.x("choiceList", "choiceList", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1 && (list2 = (List) this.listOfChoiceListValueDependencyAdapter.fromJson(reader)) == null) {
                j jVarX2 = c.x("choiceListValueDependencies", "choiceListValueDependencies", reader);
                Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                throw jVarX2;
            }
        }
        reader.u();
        if (list == null) {
            j jVarO = c.o("choiceList", "choiceList", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
            throw jVarO;
        }
        if (list2 != null) {
            return new ChoiceListConfiguration(list, list2);
        }
        j jVarO2 = c.o("choiceListValueDependencies", "choiceListValueDependencies", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
        throw jVarO2;
    }

    public void toJson(@NotNull s writer, @Nullable ChoiceListConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("choiceList");
        this.listOfChoiceListAdapter.toJson(writer, value_.getChoiceList());
        writer.Q("choiceListValueDependencies");
        this.listOfChoiceListValueDependencyAdapter.toJson(writer, value_.getChoiceListValueDependencies());
        writer.H();
    }
}
