package com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditionsJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditionsJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "", "booleanAdapter", "Lcom/squareup/moshi/h;", "nullableBooleanAdapter", "nullableStringAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<TermsAndConditions> {

    @NotNull
    private final h<Boolean> booleanAdapter;

    @NotNull
    private final h<Boolean> nullableBooleanAdapter;

    @NotNull
    private final h<String> nullableStringAdapter;

    @NotNull
    private final m.a options;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"isTermsAndConditionsEnabled", "isTermsAndConditionsRequired", "label", "isChecked"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<Boolean> hVarF = vVar.f(Boolean.TYPE, SetsKt.emptySet(), "isTermsAndConditionsEnabled");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.booleanAdapter = hVarF;
        h<Boolean> hVarF2 = vVar.f(Boolean.class, SetsKt.emptySet(), "isTermsAndConditionsRequired");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.nullableBooleanAdapter = hVarF2;
        h<String> hVarF3 = vVar.f(String.class, SetsKt.emptySet(), "label");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.nullableStringAdapter = hVarF3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("GeneratedJsonAdapter(");
        sb.append("TermsAndConditions");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public TermsAndConditions m356fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        Boolean bool3 = null;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                bool = (Boolean) this.booleanAdapter.fromJson(reader);
                if (bool == null) {
                    j jVarX = c.x("isTermsAndConditionsEnabled", "isTermsAndConditionsEnabled", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                bool2 = (Boolean) this.nullableBooleanAdapter.fromJson(reader);
            } else if (iK0 == 2) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
            } else if (iK0 == 3 && (bool3 = (Boolean) this.booleanAdapter.fromJson(reader)) == null) {
                j jVarX2 = c.x("isChecked", "isChecked", reader);
                Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                throw jVarX2;
            }
        }
        reader.u();
        if (bool != null) {
            TermsAndConditions termsAndConditions = new TermsAndConditions(bool.booleanValue(), bool2, str);
            termsAndConditions.setChecked(bool3 != null ? bool3.booleanValue() : termsAndConditions.isChecked());
            return termsAndConditions;
        }
        j jVarO = c.o("isTermsAndConditionsEnabled", "isTermsAndConditionsEnabled", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
        throw jVarO;
    }

    public void toJson(@NotNull s writer, @Nullable TermsAndConditions value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("isTermsAndConditionsEnabled");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isTermsAndConditionsEnabled()));
        writer.Q("isTermsAndConditionsRequired");
        this.nullableBooleanAdapter.toJson(writer, value_.isTermsAndConditionsRequired());
        writer.Q("label");
        this.nullableStringAdapter.toJson(writer, value_.getLabel());
        writer.Q("isChecked");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isChecked()));
        writer.H();
    }
}
